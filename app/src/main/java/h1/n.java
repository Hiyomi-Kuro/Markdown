package h1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f11419a;

        public a(l lVar) {
            super(null);
            this.f11419a = lVar;
        }

        @Override // h1.n
        public void a() throws m {
            this.f11419a.d();
            throw new m(this.f11419a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f11420a = new b();

        private b() {
            super(null);
        }

        @Override // h1.n
        public void a() {
        }
    }

    public /* synthetic */ n(m9.k kVar) {
        this();
    }

    public abstract void a() throws m;

    private n() {
    }
}
