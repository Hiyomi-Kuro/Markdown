package migration.probe.alias;

// Source-only access to root-package v2 types shadowed by t2.v2.
public final class __NativeAliasT2RootV2 {
    private __NativeAliasT2RootV2() {
    }

    public static long lineRange(Object lineInfo, int line) {
        v2.i resolvedLineInfo = (v2.i) lineInfo;
        return t2.w2.b(v2.h.b(resolvedLineInfo, line), v2.h.a(resolvedLineInfo, line));
    }
}
