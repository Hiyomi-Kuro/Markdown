package migration.probe.alias;

/** Javac-only bridge to the root-package h3.b, hidden by r1.h3 in package r1. */
public final class __NativeAliasRootH3B {
    private __NativeAliasRootH3B() {
    }

    public static float a(float value) {
        return h3.b.a(value);
    }

    public static float b(float start, float end, float fraction) {
        return h3.b.b(start, end, fraction);
    }
}
