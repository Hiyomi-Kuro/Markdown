package y8;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static final Object a(Throwable th) {
        m9.t.e(th, "exception");
        return new x.b(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof x.b) {
            throw y.<RuntimeException>nativeRethrow(((x.b) obj).f23734p);
        }
    }
    @SuppressWarnings("unchecked")
    public static <E extends Throwable> RuntimeException nativeRethrow(Throwable failure) throws E {
        throw (E) failure;
    }

}
