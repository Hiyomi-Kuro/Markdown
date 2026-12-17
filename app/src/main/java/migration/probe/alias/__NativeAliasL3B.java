package migration.probe.alias;

import java.util.ArrayList;

// Javac-only bridge to the exact Smali owner Ll3/b; for calls from l3.f.
public final class __NativeAliasL3B {
    private __NativeAliasL3B() {
    }

    public static void bridge(l3.f owner, i3.d system, ArrayList children, int mode) {
        l3.b.b(owner, system, children, mode);
    }
}
