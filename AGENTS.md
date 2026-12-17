# AGENTS.md - Markdown 原生 Android 项目

本文件记录这个项目的实现过程、构建管线与维护约定。适用于仓库根目录及所有子目录。

## 1. 项目是什么

Markdown 是一个本地优先的 Markdown 笔记/知识库 Android 应用，界面与数据模型兼容 Obsidian（当前内核版本 1.12.7）。它最初以已发布的 APK 为行为基准，通过逐类恢复 Java 源码、再按原始 ABI 还原类名/方法签名的方式重建，现在是一个可以直接用 Gradle 构建的原生 Android 工程。

- 包名（applicationId）：`com.android.markdown`
- namespace：`com.android.markdown`
- versionCode / versionName：`303` / `1.12.7`
- minSdk 22，targetSdk 35，compileSdk 36.1
- 模块：仅 `:app`

## 2. 标准目录结构

```text
Markdown/
  app/
    build.gradle.kts          # 应用模块构建（含 ABI 还原与运行时类合并）
    abi/                      # 构建期代码生成工具（Python）
      source-owner-abi-recipe.json
      transform_source_owner_abi.py
      restore_r193_accessor_metadata.py
      analyze_native_probe.py
      filter_runtime_classes.py
      native-probe-dependencies.txt
    stableIds.txt             # AAPT2 稳定资源 ID 表
    src/main/
      AndroidManifest.xml
      java/                   # 全部 Java 源码（含 androidx/kotlinx 等恢复类）
      res/                    # Android 资源
      assets/                 # Obsidian Web 前端与 Capacitor 配置
      jniLibs/                # libfs.so / libdatastore_shared_counter.so / libandroidx.graphics.path.so
      resources/              # Java 资源（META-INF/services 等）
  gradle/                     # Gradle Wrapper
  build.gradle.kts
  settings.gradle.kts
  gradle.properties
  README.md
  AGENTS.md
  .gitignore                  # 只提交原生应用部分；.tmp/ 全部忽略
```

`.tmp/` 是工作区：历史 APK、旧迁移资料、提取出的原始 Smali、日志与构建证据都在里面，随时可删，绝不提交。

## 3. 构建管线

普通构建：

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.20.101-hotspot"
$env:ANDROID_HOME = "D:\AppData\Local\Android\Sdk"
.\gradlew.bat :app:assembleDebug
```

产物：`app/build/outputs/apk/debug/app-debug.apk`（debug 签名）。

本机需要：JDK 17、Android SDK（`local.properties` 指向 SDK）、Python 3（构建期 ABI 工具）。

Gradle 任务链（`assembleDebug`）：

1. `prepareJdkUnsafeApi` - 从当前 JDK 的 `jmods/jdk.unsupported.jmod` 提取 `sun/misc/Unsafe.class`，校验 SHA-256 后打成 compile-only jar。
2. `compileDebugJavaWithJavac` - 用 Java 17 编译 `app/src/main/java`（开启 core library desugaring，依赖见 `app/abi/native-probe-dependencies.txt`，均为 compileOnly）。排除 `com/google/android/material/internal/CheckableImageButton.java`（由运行时依赖提供）。
3. `debugRestoreNativeOwnerAbi` - 运行 `app/abi/transform_source_owner_abi.py`，按配方把编译出的 class 的 owner/成员名/描述符还原为原始 ABI。它只接受配方中登记的类哈希，拒绝未知改动。
4. `debugMergeRuntimeClasses` - 运行 `app/abi/filter_runtime_classes.py`，把运行时依赖 JAR 中的 class 合并进来（与项目类重名时以项目类为准）。
5. `dexBuilderDebug` → `mergeDexDebug` → `packageDebug` → `assembleDebug`。

资源：`androidResources.additionalParameters += --stable-ids app/stableIds.txt`，保证资源 ID 与原 APK 一致。`stableIds.txt` 的条目带 `com.android.markdown:` 前缀，改包名时必须同步改前缀，否则 AAPT2 会静默忽略整张表（曾因此导致启动崩溃）。

## 4. ABI 还原（app/abi）

恢复出的 Java 源码在语言层面无法表达原 DEX 的全部签名（同名方法不同返回类型、返回类型不协变、枚举 values() 数组、合成访问器等）。做法是：

- Javac 正常编译恢复源码；
- 构建期由 `transform_source_owner_abi.py` 对 class 字节做受限重命名/标志恢复；
- 配方 `source-owner-abi-recipe.json` 记录所有允许的变换、被钉扎的源码哈希、可接受的 class 哈希与逐条 guard。

配方里的 `sourceHashes` 会在变换开始时逐个校验：**任何被钉扎源码的改动都会让构建失败**，这是有意的保护。修改被钉扎源码后必须同步更新：

- `sourceHashes` 中该文件的哈希；
- 所有引用它的 guard 的 `sourceSha256`；
- 重新编译后，guard 的 `preTransformClassSha256` 与 `acceptedClassHashes` 中该类的条目。

历史上有专门的校准脚本做这件事（现在在 `.tmp/old-project/migration/tools/root_cause_analysis/` 里），核心原则是：只接受本次审查过的改动，不要批量放行未知哈希。

## 5. 源码来源与已知限制

- `app/src/main/java` 中的大量类是从原 APK 反编译恢复的（Obsidian 核心、AndroidX/KotlinX 等）。它们行为上与原应用一致的主路径已经验证，但不是官方源码。
- 类型族是混合的：一部分类保留混淆名（`c/j`、`f/f` 等，现以 `__NativeAlias_*` 形式存在），另一部分使用现代库的未混淆实现。跨族交互已做静态审计，但仍有未登记 alias。
- 存在少量反编译占位方法（`UnsupportedOperationException`/`TODO`），不要假设它们已实现。
- JADX 恢复的代码偶尔会**改变语句顺序或把赋值提升为字段初始化器**。已知的典型故障：字段初始化器调用实例方法，而该方法读取构造器稍后才赋值的字段 → 启动 NPE / `IllegalArgumentException`。修复方式是按原始 Smali 的顺序改回构造器内赋值。已修复的类：`b7/a`、`vc/f`、`d0/m3`、`j2/y0`、`j2/__NativeAlias_h1_bf2635`、`androidx/appcompat/view/menu/d`、`tc/q`。
- 原始 Smali 参考树在 `.tmp/smali/`（如未删除）。排查行为差异时它是唯一的行为基准：对照方法寄存器、分支和异常表，不要凭反编译外观猜。

## 6. 验证

静态：

- `:app:assembleDebug` 成功只代表能打包，不代表运行时等价。
- 可以在 `.tmp/work/r978/diag-crash/link-scan/` 找到基于 dexlib2 的只读 DEX 审计工具 `DexLinkScan.java`（`hierarchy` / `scan` / `audit-init-order` / `audit-kinds` / `who-implements` 等命令）。它验证链接解析、类链接不变量与构造器初始化顺序。

动态（MuMu 模拟器）：

```powershell
adb connect 127.0.0.1:16384
adb -s 127.0.0.1:16384 install -r app/build/outputs/apk/debug/app-debug.apk
adb -s 127.0.0.1:16384 logcat -c
adb -s 127.0.0.1:16384 shell am start -W -n com.android.markdown/md.obsidian.MainActivity
adb -s 127.0.0.1:16384 logcat -b crash -d
```

WebView 内容可用 Chrome DevTools 协议检查（debug 构建已开启 WebView 调试）：

```powershell
adb -s 127.0.0.1:16384 forward tcp:9222 localabstract:webview_devtools_remote_<pid>
# GET http://127.0.0.1:9222/json 取 webSocketDebuggerUrl，再用 Runtime.evaluate 执行 JS
```

## 7. 维护约定

- 修改 Java 源码后先增量构建；若配方 guard 报错，按第 4 节逐项更新，并记录为什么接受新哈希。
- 不要用 `git add .`：`.tmp/` 被忽略，但仓库历史里有旧的迁移索引，提交前检查 `git status`。
- 不要删除 `app/abi`、`app/stableIds.txt`、`app/src/main/resources` 与 `jniLibs`，它们是构建/运行所必需。
- 新的大文件/日志/实验输出一律放 `.tmp/`。
- 生产签名链不在本仓库的 debug 构建里；发布版需要接入正式 keystore。
