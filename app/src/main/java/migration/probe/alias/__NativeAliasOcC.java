package migration.probe.alias;

// Source-only access to oc.c.a(), shadowed by an inherited interface named c.
public final class __NativeAliasOcC {
    private __NativeAliasOcC() {
    }

    public static oc.b a() {
        return oc.c.a();
    }
}
