package w9;

import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l3 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a extends b implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final l9.a f22263q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private volatile SoftReference f22264r;

        public a(Object obj, l9.a aVar) {
            if (aVar == null) {
                g(0);
            }
            this.f22264r = null;
            this.f22263q = aVar;
            if (obj != null) {
                this.f22264r = new SoftReference(a(obj));
            }
        }

        private static /* synthetic */ void g(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }

        @Override // w9.l3.b, l9.a
        public Object b() {
            Object obj;
            SoftReference softReference = this.f22264r;
            if (softReference != null && (obj = softReference.get()) != null) {
                return f(obj);
            }
            Object objB = this.f22263q.b();
            this.f22264r = new SoftReference(a(objB));
            return objB;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class b {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final Object f22265p = new a();

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a {
            a() {
            }
        }

        protected Object a(Object obj) {
            return obj == null ? f22265p : obj;
        }

        public abstract Object b();

        public final Object c(Object obj, Object obj2) {
            return b();
        }

        protected Object f(Object obj) {
            if (obj == f22265p) {
                return null;
            }
            return obj;
        }
    }

    private static /* synthetic */ void a(int i10) {
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"));
    }

    public static a b(Object obj, l9.a aVar) {
        if (aVar == null) {
            a(0);
        }
        return new a(obj, aVar);
    }

    public static a c(l9.a aVar) {
        if (aVar == null) {
            a(1);
        }
        return b(null, aVar);
    }
}
