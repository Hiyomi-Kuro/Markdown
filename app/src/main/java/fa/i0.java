package fa;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10373a = a.f10374a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f10374a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ca.g0 f10375b = new ca.g0("PackageViewDescriptorFactory");

        private a() {
        }

        public final ca.g0 a() {
            return f10375b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements i0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f10376b = new b();

        private b() {
        }

        @Override // fa.i0
        public ca.u0 a(f0 f0Var, gb.c cVar, xb.n nVar) {
            m9.t.e(f0Var, "module");
            m9.t.e(cVar, "fqName");
            m9.t.e(nVar, "storageManager");
            return new x(f0Var, cVar, nVar);
        }
    }

    ca.u0 a(f0 f0Var, gb.c cVar, xb.n nVar);
}
