package migration.probe.alias;

// Source-only type bridges for root-package Activity Result owners shadowed in Fragment sources.
public final class __NativeAliasRootActivityResult {
    private __NativeAliasRootActivityResult() {
    }

    public interface GA {
    }

    public interface FB {
    }

    public interface NA<T, R> {
        R apply(T value);
    }

    public interface FC {
        void a(Object value);

        void b(Object value, q3.c options);

        void c();
    }

    public abstract static class FCBase extends f.c {
    }

    public interface FE {
        FC l(String key, androidx.lifecycle.p owner, GA contract, FB callback);
    }

    public interface FF {
        FE l();
    }
}
