// Native (source-built) Markdown app module.
import java.io.File
import java.security.MessageDigest
import java.util.jar.JarEntry
import java.util.jar.JarOutputStream
import com.android.build.api.artifact.ScopedArtifact
import com.android.build.api.variant.ScopedArtifacts
import com.android.build.gradle.internal.publishing.AndroidArtifacts
import org.gradle.api.attributes.Attribute
import org.gradle.api.file.RegularFile
import org.gradle.api.file.Directory
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.provider.ListProperty
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.PathSensitive
import org.gradle.api.tasks.PathSensitivity
import org.gradle.api.tasks.TaskAction
import org.gradle.process.ExecOperations
import javax.inject.Inject

plugins {
    id("com.android.application")
}

// Isolated probe only. Default preserves the historical 3,000-diagnostic window;
// pass -PprobeMaxErrors=<n> for an explicitly capped, reproducible comparison run.
val probeMaxErrors = providers.gradleProperty("probeMaxErrors").orNull?.toIntOrNull() ?: 3000
require(probeMaxErrors > 0) { "probeMaxErrors must be positive: $probeMaxErrors" }

android {
    namespace = "com.android.markdown"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.android.markdown"
        minSdk = 22
        targetSdk = 35
        versionCode = 303
        versionName = "1.12.7"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        isCoreLibraryDesugaringEnabled = true
    }

    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
        resources {
            excludes += setOf(
                "META-INF/com/android/build/gradle/app-metadata.properties",
                "META-INF/version-control-info.textproto"
            )
        }
    }

    androidResources {
        additionalParameters += listOf(
            "--stable-ids",
            layout.projectDirectory.file("stableIds.txt").asFile.absolutePath
        )
    }
}

val jdkHome = File(System.getProperty("java.home"))
val jdkUnsupportedModule = jdkHome.resolve("jmods/jdk.unsupported.jmod")
val jdkUnsafeApiJar = layout.buildDirectory.file("generated/compile-only/jdk-unsafe-api.jar")

val pinnedCoordinates = file("abi/native-probe-dependencies.txt")
    .readLines()
    .map(String::trim)
    .filter(String::isNotEmpty)

val runtimeProviderClasspath = configurations.create("runtimeProviderClasspath") {
    isCanBeConsumed = false
    isCanBeResolved = true
    exclude(group = "com.android.tools", module = "desugar_jdk_libs")
    exclude(group = "com.android.tools", module = "desugar_jdk_libs_configuration")
}

dependencies {
    pinnedCoordinates.forEach {
        add("compileOnly", it)
        add("runtimeProviderClasspath", it)
    }
    add("compileOnly", files(jdkUnsafeApiJar))
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.5")
}

afterEvaluate {
    val runtimeAttributes = configurations.getByName("debugRuntimeClasspath").attributes
    runtimeProviderClasspath.attributes {
        runtimeAttributes.keySet().forEach { key ->
            @Suppress("UNCHECKED_CAST")
            val attribute = key as Attribute<Any>
            val value = runtimeAttributes.getAttribute(attribute)
            if (value != null) attribute(attribute, value)
        }
        attribute(AndroidArtifacts.ARTIFACT_TYPE, AndroidArtifacts.ArtifactType.CLASSES_JAR.type)
    }
}

val prepareJdkUnsafeApi = tasks.register("prepareJdkUnsafeApi") {
    inputs.file(jdkUnsupportedModule)
    outputs.file(jdkUnsafeApiJar)

    doLast {
        val jmodToolName = if (System.getProperty("os.name").startsWith("Windows")) "jmod.exe" else "jmod"
        val jmodTool = jdkHome.resolve("bin/$jmodToolName")
        val extractionDir = temporaryDir.resolve("jdk-unsupported")
        val process = ProcessBuilder(
            jmodTool.absolutePath,
            "extract",
            "--dir",
            extractionDir.absolutePath,
            jdkUnsupportedModule.absolutePath
        ).redirectErrorStream(true).start()
        val jmodOutput = process.inputStream.bufferedReader().use { it.readText() }
        val exitCode = process.waitFor()
        if (exitCode != 0) {
            throw GradleException("Could not extract jdk.unsupported.jmod ($exitCode): $jmodOutput")
        }

        val unsafeClass = extractionDir.resolve("classes/sun/misc/Unsafe.class")
        val sha256 = MessageDigest.getInstance("SHA-256")
            .digest(unsafeClass.readBytes())
            .joinToString("") { it.toInt().and(0xff).toString(16).padStart(2, '0') }
        if (sha256 != "dd16b5fd485067830c7667d235d9a5e38ac8cffa8e29c170b1d0b09467e860a1") {
            throw GradleException("Unexpected jdk.unsupported Unsafe.class SHA-256: $sha256")
        }

        val outputJar = jdkUnsafeApiJar.get().asFile
        outputJar.parentFile.mkdirs()
        JarOutputStream(outputJar.outputStream()).use { jar ->
            jar.putNextEntry(JarEntry("sun/misc/Unsafe.class"))
            unsafeClass.inputStream().use { it.copyTo(jar) }
            jar.closeEntry()
        }
    }
}

tasks.withType<org.gradle.api.tasks.compile.JavaCompile>().configureEach {
    if (name == "compileDebugJavaWithJavac") {
        exclude("**/com/google/android/material/internal/CheckableImageButton.java")
    }
    dependsOn(prepareJdkUnsafeApi)
    options.compilerArgs.addAll(listOf("-Xmaxerrs", probeMaxErrors.toString()))
}

tasks.register("dumpNativeCompileConfig") {
    doLast {
        val compile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac").get()
        println("compileTaskType=${compile.javaClass.name}")
        println("sourceCompatibility=${compile.sourceCompatibility}")
        println("targetCompatibility=${compile.targetCompatibility}")
        println("compilerArgs=${compile.options.compilerArgs}")
        println("compilerArgumentProviders=${compile.options.compilerArgumentProviders.flatMap { it.asArguments() }}")
        println("release=${compile.options.release.orNull}")
        println("bootstrapClasspath=${compile.options.bootstrapClasspath?.asPath}")
        println("classpathEntryCount=${compile.classpath.files.size}")
        println("classpathHasAndroidJar=${compile.classpath.files.any { it.name == "android.jar" }}")
    }
}

tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileComposeSourceProbe") {
    val appCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    source = fileTree(project.file("src/main/java/androidx/compose/ui/platform")) { include("i5.java") }
    classpath = appCompile.get().classpath
    destinationDirectory.set(layout.buildDirectory.dir("compose-source-sanity"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.compilerArgumentProviders.addAll(appCompile.get().options.compilerArgumentProviders)
}

// Every input is a newly compiled project class. The audited Python transform
// refuses unknown changed class hashes; it never reads Smali/DEX as class input.
abstract class RestoreNativeOwnerAbi @Inject constructor(
    private val execOperations: ExecOperations
) : DefaultTask() {
    @get:InputFiles @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val allJars: ListProperty<RegularFile>
    @get:InputFiles @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val allDirectories: ListProperty<Directory>
    @get:InputFile @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val recipe: RegularFileProperty
    @get:InputFiles @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val transformSources: org.gradle.api.file.ConfigurableFileCollection
    @get:OutputFile abstract val output: RegularFileProperty
    @get:OutputFile abstract val audit: RegularFileProperty

    @TaskAction fun restore() {
        val command = mutableListOf("python", transformSources.files.single { it.name == "transform_source_owner_abi.py" }.absolutePath,
            "--recipe", recipe.get().asFile.absolutePath, "--output", output.get().asFile.absolutePath,
            "--audit", audit.get().asFile.absolutePath)
        allJars.get().forEach { command.addAll(listOf("--jar", it.asFile.absolutePath)) }
        allDirectories.get().forEach { command.addAll(listOf("--directory", it.asFile.absolutePath)) }
        execOperations.exec { commandLine(command) }.assertNormalExitValue()
    }
}

abstract class MergeRuntimeClasses @Inject constructor(
    private val execOperations: ExecOperations
) : DefaultTask() {
    @get:InputFiles @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val allJars: ListProperty<RegularFile>
    @get:InputFiles @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val allDirectories: ListProperty<Directory>
    @get:InputFile @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val projectJar: RegularFileProperty
    @get:InputFiles @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val providerJars: org.gradle.api.file.ConfigurableFileCollection
    @get:InputFile @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val tool: RegularFileProperty
    @get:OutputFile abstract val output: RegularFileProperty
    @get:OutputFile abstract val audit: RegularFileProperty
    @get:OutputFile abstract val classAudit: RegularFileProperty

    @TaskAction fun merge() {
        val command = mutableListOf(
            "python", tool.get().asFile.absolutePath,
            "--project-jar", projectJar.get().asFile.absolutePath,
            "--output", output.get().asFile.absolutePath,
            "--audit", audit.get().asFile.absolutePath,
            "--class-audit", classAudit.get().asFile.absolutePath
        )
        allJars.get().forEach { command.addAll(listOf("--jar", it.asFile.absolutePath)) }
        allDirectories.get().forEach { command.addAll(listOf("--directory", it.asFile.absolutePath)) }
        providerJars.files.forEach {
            val option = if (it.isDirectory) "--directory" else "--jar"
            command.addAll(listOf(option, it.absolutePath))
        }
        execOperations.exec { commandLine(command) }.assertNormalExitValue()
    }
}

val ownerAbiTools = file("abi")
val ownerAbiTransformInputs = files(
    ownerAbiTools.resolve("transform_source_owner_abi.py"),
    ownerAbiTools.resolve("restore_r193_accessor_metadata.py"),
    ownerAbiTools.resolve("analyze_native_probe.py"),
    project.file("src/main/java/a9/b.java"), project.file("src/main/java/s9/f.java"),
    project.file("src/main/java/a4/j.java"), project.file("src/main/java/a4/e.java"))
// Declare every recipe-pinned source and Smali guard as an input so changes invalidate the ABI transform.
val recipeGuardInputs = providers.provider {
    val recipeFile = ownerAbiTools.resolve("source-owner-abi-recipe.json")
    val recipeData = groovy.json.JsonSlurper().parse(recipeFile) as Map<*, *>
    val sourceHashes = recipeData["sourceHashes"] as Map<*, *>
    sourceHashes.keys.map { rootProject.file(it.toString()) }
}
ownerAbiTransformInputs.from(recipeGuardInputs)
// R977 explicitly keeps the x2 owner and n1/e provider sources in the transform input graph.
ownerAbiTransformInputs.from(files(
    project.file("src/main/java/androidx/compose/ui/platform/__NativeProbePlatformX2.java"),
    project.file("src/main/java/n1/d.java"),
    project.file("src/main/java/n1/e.java"),
    project.file("src/main/java/j2/o2.java"),
    project.file("src/main/java/j2/__NativeAlias_n2_bf2635.java"),
    project.file("src/main/java/j2/k.java")))
// q-family source guards are inputs of the same mandatory project-class task.
// No original Smali body is a transform input or class provider.
ownerAbiTransformInputs.from(fileTree(project.file("src/main/java/ib")) { include("*.java") })
ownerAbiTransformInputs.from(project.file("src/main/java/bb/h.java"))
ownerAbiTransformInputs.from(project.file("src/main/java/bb/a.java"))
ownerAbiTransformInputs.from(project.file("src/main/java/bb/b.java"))
ownerAbiTransformInputs.from(project.file("src/main/java/bb/g.java"))
ownerAbiTransformInputs.from(project.file("src/main/java/bb/i.java"))
ownerAbiTransformInputs.from(project.file("src/main/java/bb/r.java"))
// R894 source guards and Smali evidence for the a1.f return-only ABI lowering.
ownerAbiTransformInputs.from(files(
    project.file("src/main/java/a1/f.java"),
    project.file("src/main/java/b1/c.java"),
    project.file("src/main/java/b1/f.java"),
    project.file("src/main/java/b1/l.java"),
    project.file("src/main/java/h1/b0.java")))

tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileA1ReturnOnlyAbi") {
    description = "Compile real a1.f owners and callers for a bounded return-only ABI audit."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/a1/b.java", "src/main/java/a1/d.java", "src/main/java/a1/f.java",
        "src/main/java/b1/c.java", "src/main/java/b1/f.java", "src/main/java/b1/l.java",
        "src/main/java/h1/b0.java", "src/main/java/z8/b.java", "src/main/java/z8/d.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(layout.buildDirectory.dir("native-owner-abi/a1-raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
}

androidComponents.onVariants(androidComponents.selector().withBuildType("debug")) { variant ->
    val task = tasks.register<RestoreNativeOwnerAbi>("${variant.name}RestoreNativeOwnerAbi") {
        recipe.set(ownerAbiTools.resolve("source-owner-abi-recipe.json"))
        transformSources.from(ownerAbiTransformInputs)
        audit.set(layout.buildDirectory.file("reports/native-owner-abi/${variant.name}.json"))
    }
    variant.artifacts.forScope(ScopedArtifacts.Scope.PROJECT).use(task).toTransform(
        ScopedArtifact.CLASSES, RestoreNativeOwnerAbi::allJars,
        RestoreNativeOwnerAbi::allDirectories, RestoreNativeOwnerAbi::output)
    val mergeTask = tasks.register<MergeRuntimeClasses>("${variant.name}MergeRuntimeClasses") {
        projectJar.set(task.flatMap { it.output })
        providerJars.from(runtimeProviderClasspath)
        tool.set(ownerAbiTools.resolve("filter_runtime_classes.py"))
        output.set(layout.buildDirectory.file("intermediates/runtime-classes/${variant.name}/classes.jar"))
        audit.set(layout.buildDirectory.file("reports/runtime-classes/${variant.name}.json"))
        classAudit.set(layout.buildDirectory.file("reports/runtime-classes/${variant.name}-classes.csv"))
    }
    variant.artifacts.forScope(ScopedArtifacts.Scope.ALL).use(mergeTask).toTransform(
        ScopedArtifact.CLASSES, MergeRuntimeClasses::allJars,
        MergeRuntimeClasses::allDirectories, MergeRuntimeClasses::output)
}

tasks.register<RestoreNativeOwnerAbi>("validateEmittedCollectionOwnerAbi") {
    description = "Audit the pinned real emitted owner classes; does not accept failed dependency compilation."
    allJars.set(emptyList())
    val pinnedValidationInput = providers.gradleProperty("nativeOwnerAbiValidationInput")
        .map { layout.projectDirectory.dir(it) }
        .orElse(layout.buildDirectory.dir("native-owner-abi/raw"))
    allDirectories.set(listOf(pinnedValidationInput.get()))
    recipe.set(ownerAbiTools.resolve("source-owner-abi-recipe.json"))
    transformSources.from(ownerAbiTransformInputs)
    output.set(layout.buildDirectory.file("native-owner-abi/validated.jar"))
    audit.set(layout.buildDirectory.file("reports/native-owner-abi/validation.json"))
}

// ABI calibration compiles the SAME real owners/options with Gradle. It is a
// bounded validation task; it does not replace or bypass full app compilation.
tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileCollectionOwnerAbi") {
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files("src/main/java/a9/b.java", "src/main/java/z8/m.java", "src/main/java/s9/f.java", "src/main/java/a4/j.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(layout.buildDirectory.dir("native-owner-abi/raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
}

tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileQOwnerAbi") {
    description = "Bounded source q-family ABI calibration; full compile remains the acceptance gate."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(listOf("q", "p", "r", "x", "y", "j", "d", "o", "t", "u", "h", "i", "a", "f", "b", "g", "k", "v", "e", "c", "l")
        .map { "src/main/java/ib/$it.java" } + listOf("src/main/java/bb/h.java", "src/main/java/bb/a.java", "src/main/java/bb/b.java", "src/main/java/bb/g.java", "src/main/java/bb/i.java", "src/main/java/bb/r.java")))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(layout.buildDirectory.dir("native-q-owner-abi/raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    val qIsolatedSourcePath = layout.buildDirectory.dir("native-q-owner-abi/sourcepath")
    options.sourcepath = files(qIsolatedSourcePath)
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        qIsolatedSourcePath.get().asFile.mkdirs()
        println("Q_OWNER_SOURCE=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
    }
}

tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileQMarkerAbi") {
    description = "Compile the source-only synthetic marker class with the same resolved JavaCompile settings."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files("src/main/java/bb/a.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(layout.buildDirectory.dir("native-q-owner-abi/marker-raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
}

// R976 finite calibration of f1 and its directly required ABI/provider chain under the real debug Javac options.
tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR976F1AbiCalibration") {
    description = "Finite R976 owner ABI calibration; full compile remains the acceptance gate."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    val r976Sources = listOf(
        "src/main/java/j2/f1.java",
        "src/main/java/j2/n0.java",
        "src/main/java/j2/w0.java",
        "src/main/java/j2/__NativeAlias_h1_bf2635.java",
        "src/main/java/j2/j0.java",
        "src/main/java/q2/r.java",
        "src/main/java/q2/s.java",
        "src/main/java/androidx/compose/ui/focus/FocusOwnerImpl.java"
    )
    source(files(r976Sources))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/r976/shared/gradle-f1-calibration/classes"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R976_F1_ABI_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
        println("R976_F1_ABI_CLASSPATH_COUNT=" + classpath.files.size)
        println("R976_F1_ABI_CLASSPATH=" + classpath.files.sortedBy { it.absolutePath }.joinToString(";"))
        println("R976_F1_ABI_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}


// R976 finite calibration for restored platform x2 and the LayoutDirection owner under the real debug Javac options.
tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR976PlatformX2AbiCalibration") {
    description = "Finite R976 platform x2 ABI calibration; full compile remains the acceptance gate."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files("src/main/java/androidx/compose/ui/platform/__NativeProbePlatformX2.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/r976/shared/gradle-x2-calibration/classes"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R976_X2_ABI_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
        println("R976_X2_ABI_CLASSPATH_COUNT=" + classpath.files.size)
        println("R976_X2_ABI_CLASSPATH=" + classpath.files.sortedBy { it.absolutePath }.joinToString(";"))
        println("R976_X2_ABI_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}

tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR976LayoutDirectionAbiCalibration") {
    description = "Finite R976 AndroidComposeView LayoutDirection calibration; full compile remains the acceptance gate."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/androidx/compose/ui/platform/AndroidComposeView.java",
        "src/main/java/androidx/compose/ui/platform/c2.java",
        "src/main/java/androidx/compose/ui/layout/r.java",
        "src/main/java/androidx/compose/ui/focus/FocusOwnerImpl.java",
        "src/main/java/j2/__NativeAlias_t1_bf2635.java",
        "src/main/java/j2/__NativeAlias_q1_bf2635.java",
        "src/main/java/j2/__NativeAlias_r1_bf2635.java",
        "src/main/java/androidx/compose/ui/platform/__NativeAlias_y1_7ca6ee.java",
        "src/main/java/androidx/compose/ui/platform/__NativeAlias_z1_7ca6ee.java",
        "src/main/java/f3/v.java",
        "src/main/java/x0/g2.java",
        "src/main/java/x0/n5.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/r976/shared/gradle-layout-direction-calibration/classes-all-owners"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R976_LAYOUT_DIRECTION_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";" ) { it.relativeTo(project.projectDir).path })
        println("R976_LAYOUT_DIRECTION_CLASSPATH_COUNT=" + classpath.files.size)
        println("R976_LAYOUT_DIRECTION_CLASSPATH=" + classpath.files.sortedBy { it.absolutePath }.joinToString(";"))
        println("R976_LAYOUT_DIRECTION_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}


tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR976LayoutConsumerAbiCalibration") {
    description = "Finite R976 LayoutDirection consumer calibration; full compile remains the acceptance gate."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/androidx/compose/ui/platform/c2.java",
        "src/main/java/androidx/compose/ui/layout/r.java",
        "src/main/java/androidx/compose/ui/focus/FocusOwnerImpl.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/r976/shared/gradle-layout-consumer-calibration/classes"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R976_LAYOUT_CONSUMER_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";" ) { it.relativeTo(project.projectDir).path })
        println("R976_LAYOUT_CONSUMER_CLASSPATH_COUNT=" + classpath.files.size)
        println("R976_LAYOUT_CONSUMER_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}

tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR976LayoutStateOwnerAbiCalibration") {
    description = "Finite R976 LayoutDirection provider calibration; full compile remains the acceptance gate."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/j2/__NativeAlias_t1_bf2635.java",
        "src/main/java/j2/__NativeAlias_q1_bf2635.java",
        "src/main/java/j2/__NativeAlias_r1_bf2635.java",
        "src/main/java/androidx/compose/ui/platform/__NativeAlias_y1_7ca6ee.java",
        "src/main/java/androidx/compose/ui/platform/__NativeAlias_z1_7ca6ee.java",
        "src/main/java/f3/v.java",
        "src/main/java/x0/g2.java",
        "src/main/java/x0/n5.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/r976/shared/gradle-layout-state-calibration/classes"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R976_LAYOUT_STATE_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";" ) { it.relativeTo(project.projectDir).path })
        println("R976_LAYOUT_STATE_CLASSPATH_COUNT=" + classpath.files.size)
        println("R976_LAYOUT_STATE_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}


tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR976LayoutRemainingAbiCalibration") {
    description = "Finite R976 remaining LayoutDirection owners under actual debug Javac options."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/androidx/compose/ui/layout/r.java",
        "src/main/java/androidx/compose/ui/focus/FocusOwnerImpl.java",
        "src/main/java/j2/__NativeAlias_r1_bf2635.java",
        "src/main/java/x0/g2.java",
        "src/main/java/x0/n5.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/r976/shared/gradle-layout-remaining-calibration/classes"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R976_LAYOUT_REMAINING_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";" ) { it.relativeTo(project.projectDir).path })
        println("R976_LAYOUT_REMAINING_CLASSPATH_COUNT=" + classpath.files.size)
        println("R976_LAYOUT_REMAINING_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}


tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR976F1ProviderAbiCalibration") {
    description = "Finite R976 h1, j0, and w0 provider calibration under actual debug Javac options."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/j2/__NativeAlias_h1_bf2635.java",
        "src/main/java/j2/j0.java",
        "src/main/java/j2/w0.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/r976/shared/gradle-f1-provider-calibration/classes"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R976_F1_PROVIDER_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";" ) { it.relativeTo(project.projectDir).path })
        println("R976_F1_PROVIDER_CLASSPATH_COUNT=" + classpath.files.size)
        println("R976_F1_PROVIDER_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}


tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR976LayoutR1FocusAbiCalibration") {
    description = "Finite R976 LayoutDirection r1 provider and FocusOwnerImpl calibration under actual debug Javac options."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/j2/__NativeAlias_r1_bf2635.java",
        "src/main/java/androidx/compose/ui/focus/FocusOwnerImpl.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/r976/shared/gradle-layout-r1-focus-calibration/classes"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R976_LAYOUT_R1_FOCUS_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";" ) { it.relativeTo(project.projectDir).path })
        println("R976_LAYOUT_R1_FOCUS_CLASSPATH_COUNT=" + classpath.files.size)
        println("R976_LAYOUT_R1_FOCUS_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}


tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR977X0MutableStateAbiCalibration") {
    description = "Finite R977 x0 mutable state owner and covariant bridge calibration under actual debug Javac options."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/x0/a2.java",
        "src/main/java/x0/b2.java",
        "src/main/java/x0/c1.java",
        "src/main/java/x0/c2.java",
        "src/main/java/x0/d2.java",
        "src/main/java/x0/e2.java",
        "src/main/java/x0/f2.java",
        "src/main/java/x0/g2.java",
        "src/main/java/x0/j1.java",
        "src/main/java/x0/n5.java",
        "src/main/java/x0/s1.java",
        "src/main/java/x0/u4.java",
        "src/main/java/x0/v4.java",
        "src/main/java/x0/w4.java",
        "src/main/java/x0/__NativeAlias_j1_2c7c1a.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/abi-calibration/x0-mutable-state/r977-x0-mutable-state-owner-abi-chain-c1/raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R977_X0_MUTABLE_STATE_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
        println("R977_X0_MUTABLE_STATE_CLASSPATH_COUNT=" + classpath.files.size)
        println("R977_X0_MUTABLE_STATE_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}


tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR977YcJBridgeAbiCalibration") {
    description = "Finite R977 yc.j bridge owner calibration under actual debug Javac options."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/dd/b0.java",
        "src/main/java/dd/d.java",
        "src/main/java/dd/d0.java",
        "src/main/java/dd/p.java",
        "src/main/java/dd/u.java",
        "src/main/java/dd/y.java",
        "src/main/java/kd/a.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/abi-calibration/yc-j-bridge/raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R977_YC_J_BRIDGE_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
        println("R977_YC_J_BRIDGE_CLASSPATH_COUNT=" + classpath.files.size)
        println("R977_YC_J_BRIDGE_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}


tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR977N1EAbiCalibration") {
    description = "Finite R977 n1.e bridge, n1.d consumer, nested owner, and n2 alias calibration under actual debug Javac options."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/n1/e.java",
        "src/main/java/n1/d.java",
        "src/main/java/j2/o2.java",
        "src/main/java/j2/__NativeAlias_n2_bf2635.java",
        "src/main/java/j2/k.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/abi-calibration/n1-e/raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R977_N1E_ABI_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
        println("R977_N1E_ABI_CLASSPATH_COUNT=" + classpath.files.size)
        println("R977_N1E_ABI_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}

tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR977J2O2AbiCalibration") {
    description = "Finite R977 j2.o2 provider calibration under actual debug Javac options."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/j2/o2.java",
        "src/main/java/j2/__NativeAlias_n2_bf2635.java",
        "src/main/java/j2/k.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/abi-calibration/j2-o2/raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R977_J2O2_ABI_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
        println("R977_J2O2_ABI_CLASSPATH_COUNT=" + classpath.files.size)
        println("R977_J2O2_ABI_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}
tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR977N2AliasConsumersCalibration") {
    description = "Finite R977 compilation of every recovered source that names the n2 alias."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/androidx/compose/foundation/d.java",
        "src/main/java/androidx/compose/ui/layout/a0.java",
        "src/main/java/c2/d.java",
        "src/main/java/c2/e.java",
        "src/main/java/d2/g.java",
        "src/main/java/j0/a.java",
        "src/main/java/j0/e.java",
        "src/main/java/j2/__NativeAlias_k1.java",
        "src/main/java/j2/__NativeAlias_n2_bf2635.java",
        "src/main/java/j2/o2.java",
        "src/main/java/n1/d.java",
        "src/main/java/n1/e.java",
        "src/main/java/u/c.java",
        "src/main/java/u/k0.java",
        "src/main/java/u/l0.java",
        "src/main/java/u0/e.java",
        "src/main/java/w/v0.java",
    ))
    classpath = fullCompile.get().classpath
    val calibrationLabel = providers.gradleProperty("r977N2AliasLabel").orNull
    val calibrationOutput = if (calibrationLabel.isNullOrBlank()) {
        rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/abi-calibration/n2-alias/raw")
    } else {
        rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/abi-calibration/n2-alias/$calibrationLabel/raw")
    }
    destinationDirectory.set(calibrationOutput)
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R977_N2_ALIAS_LABEL=" + (calibrationLabel ?: "historical-default"))
        println("R977_N2_ALIAS_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
        println("R977_N2_ALIAS_CLASSPATH_COUNT=" + classpath.files.size)
        println("R977_N2_ALIAS_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}


tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR977CustomTabsServiceAbiCalibration") {
    description = "Finite R977 b/a and b/b callback-owner calibration under actual debug Javac options."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files("src/main/java/b/a.java", "src/main/java/b/b.java"))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/abi-calibration/customtabs-service/raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.addAll(listOf("-implicit:none", "-Xdiags:verbose"))
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R977_CUSTOMTABS_SERVICE_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
        println("R977_CUSTOMTABS_SERVICE_CLASSPATH_COUNT=" + classpath.files.size)
        println("R977_CUSTOMTABS_SERVICE_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}

tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR977LayoutDirectionOwnerAbiCalibration") {
    description = "R977 finite LayoutDirection owner and FocusOwnerImpl calibration under actual debug Javac options."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/androidx/compose/ui/platform/AndroidComposeView.java",
        "src/main/java/androidx/compose/ui/platform/c2.java",
        "src/main/java/androidx/compose/ui/layout/r.java",
        "src/main/java/androidx/compose/ui/focus/FocusOwnerImpl.java",
        "src/main/java/j2/__NativeAlias_t1_bf2635.java",
        "src/main/java/j2/__NativeAlias_q1_bf2635.java",
        "src/main/java/j2/__NativeAlias_r1_bf2635.java",
        "src/main/java/androidx/compose/ui/platform/__NativeAlias_y1_7ca6ee.java",
        "src/main/java/androidx/compose/ui/platform/__NativeAlias_z1_7ca6ee.java",
        "src/main/java/f3/v.java",
        "src/main/java/x0/g2.java",
        "src/main/java/x0/n5.java"))
    classpath = fullCompile.get().classpath
    val calibrationLabel = providers.gradleProperty("r977LayoutCalibrationLabel").getOrElse("r977-layout-direction-owners")
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/abi-calibration/layout-direction/$calibrationLabel/raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R977_LAYOUT_DIRECTION_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
        println("R977_LAYOUT_DIRECTION_CLASSPATH_COUNT=" + classpath.files.size)
        println("R977_LAYOUT_DIRECTION_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}


tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR977T1AliasConsumerAbiCalibration") {
    description = "R977 bounded Gradle calibration for every recovered source that references the t1 alias."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/i2/f.java",
        "src/main/java/j2/a1.java",
        "src/main/java/j2/a0.java",
        "src/main/java/j2/l.java",
        "src/main/java/j2/n0.java",
        "src/main/java/j2/r0.java",
        "src/main/java/j2/p2.java",
        "src/main/java/j2/s1.java",
        "src/main/java/j2/w0.java",
        "src/main/java/j2/y0.java",
        "src/main/java/j2/__NativeAlias_h1_bf2635.java",
        "src/main/java/j2/__NativeAlias_z0_bf2635.java",
        "src/main/java/j2/__NativeAlias_t1_bf2635.java",
        "src/main/java/p1/f.java",
        "src/main/java/androidx/compose/ui/platform/l3.java",
        "src/main/java/androidx/compose/ui/platform/c2.java",
        "src/main/java/androidx/compose/ui/platform/AndroidComposeView.java",
        "src/main/java/androidx/compose/ui/platform/a.java",
        "src/main/java/androidx/compose/ui/layout/t.java",
        "src/main/java/androidx/compose/ui/layout/r.java",
        "src/main/java/androidx/compose/ui/focus/FocusOwnerImpl.java"))
    classpath = fullCompile.get().classpath
    val calibrationLabel = providers.gradleProperty("r977T1AliasLabel").getOrElse("r977-t1-alias-consumers")
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/abi-calibration/layout-direction/t1-alias-consumers/$calibrationLabel/raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R977_T1_ALIAS_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
        println("R977_T1_ALIAS_CLASSPATH_COUNT=" + classpath.files.size)
        println("R977_T1_ALIAS_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}


tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR977FocusOwnerOnlyAbiCalibration") {
    description = "R977 isolated FocusOwnerImpl Javac calibration under the actual debug compiler classpath and options."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files("src/main/java/androidx/compose/ui/focus/FocusOwnerImpl.java"))
    classpath = fullCompile.get().classpath
    val calibrationLabel = providers.gradleProperty("r977FocusOwnerLabel").getOrElse("focus-owner-only")
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/abi-calibration/layout-direction/focus-owner/" + calibrationLabel + "/raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R977_FOCUS_OWNER_ONLY_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
        println("R977_FOCUS_OWNER_ONLY_CLASSPATH_COUNT=" + classpath.files.size)
        println("R977_FOCUS_OWNER_ONLY_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}

tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR977WHelperAliasConsumersAbiCalibration") {
    description = "R977 bounded Gradle calibration for consumers of the restored u/w boolean hash helper."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/u/__NativeAlias_w_51e698.java",
        "src/main/java/androidx/compose/foundation/MagnifierElement.java",
        "src/main/java/androidx/compose/foundation/ScrollingLayoutElement.java",
        "src/main/java/androidx/compose/foundation/layout/IntrinsicWidthElement.java",
        "src/main/java/androidx/compose/foundation/layout/LayoutWeightElement.java",
        "src/main/java/androidx/compose/foundation/layout/PaddingElement.java",
        "src/main/java/androidx/compose/foundation/layout/SizeElement.java",
        "src/main/java/androidx/compose/foundation/layout/WrapContentElement.java",
        "src/main/java/androidx/compose/foundation/text/input/internal/CoreTextFieldSemanticsModifier.java",
        "src/main/java/androidx/compose/ui/draw/PainterElement.java",
        "src/main/java/androidx/compose/ui/draw/ShadowGraphicsLayerElement.java",
        "src/main/java/androidx/compose/ui/input/pointer/PointerHoverIconModifierElement.java",
        "src/main/java/androidx/compose/ui/input/pointer/StylusHoverIconModifierElement.java",
        "src/main/java/androidx/compose/ui/window/m.java",
        "src/main/java/pa/g.java",
        "src/main/java/w1/d.java",
        "src/main/java/w1/h.java"))
    classpath = fullCompile.get().classpath
    val calibrationLabel = providers.gradleProperty("r977WHelperLabel").getOrElse("r977-w-helper-alias-consumers")
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/abi-calibration/w-helper/$calibrationLabel/raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R977_W_HELPER_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
        println("R977_W_HELPER_CLASSPATH_COUNT=" + classpath.files.size)
        println("R977_W_HELPER_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}

tasks.register<org.gradle.api.tasks.compile.JavaCompile>("compileR977EnumValuesAbiCalibration") {
    description = "Finite R977 enum helper ABI calibration for the Smali-backed values-array providers."
    val fullCompile = tasks.named<org.gradle.api.tasks.compile.JavaCompile>("compileDebugJavaWithJavac")
    dependsOn("generateDebugRFile")
    source(files(
        "src/main/java/androidx/compose/ui/window/n.java",
        "src/main/java/d0/d1.java",
        "src/main/java/d0/y0.java",
        "src/main/java/d0/z0.java",
        "src/main/java/dd/a.java",
        "src/main/java/ed/t0.java",
        "src/main/java/h2/n.java",
        "src/main/java/h2/o.java",
        "src/main/java/kd/g.java",
        "src/main/java/p0/m.java",
        "src/main/java/s/__NativeAlias_h1_a0f149.java",
        "src/main/java/s/h.java",
        "src/main/java/u/a1.java",
        "src/main/java/u0/h.java",
        "src/main/java/w/o0.java",
        "src/main/java/w0/y.java",
        "src/main/java/z/i0.java",
        "src/main/java/z/x.java"
    ))
    classpath = fullCompile.get().classpath
    destinationDirectory.set(rootProject.layout.projectDirectory.dir(".tmp/work/abi-calibration/abi-calibration/enum-values/r1/raw"))
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
    options.encoding = "UTF-8"
    options.isDebug = fullCompile.get().options.isDebug
    options.debugOptions.debugLevel = fullCompile.get().options.debugOptions.debugLevel
    options.sourcepath = files(project.file("src/main/java"))
    options.compilerArgs.add("-implicit:none")
    options.compilerArgumentProviders.addAll(fullCompile.get().options.compilerArgumentProviders)
    doFirst {
        println("R977_ENUM_VALUES_ABI_SOURCES=" + source.files.sortedBy { it.absolutePath }.joinToString(";") { it.relativeTo(project.projectDir).path })
        println("R977_ENUM_VALUES_ABI_CLASSPATH_COUNT=" + classpath.files.size)
        println("R977_ENUM_VALUES_ABI_COMPILER_ARGS=" + options.allCompilerArgs.joinToString(" "))
    }
}

