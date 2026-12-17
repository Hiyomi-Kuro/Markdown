package j2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_o1_bf2635 implements __NativeAlias_u1_bf2635 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f12552q = new b(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f12553r = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final l9.l f12554s = a.f12556q;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final m1 f12555p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f12556q = new a();

        a() {
            super(1);
        }

        public final void a(__NativeAlias_o1_bf2635 o1Var) {
            if (o1Var.c0()) {
                o1Var.b().Y0();
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((__NativeAlias_o1_bf2635) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public final l9.l a() {
            return __NativeAlias_o1_bf2635.f12554s;
        }

        private b() {
        }
    }

    public __NativeAlias_o1_bf2635(m1 m1Var) {
        this.f12555p = m1Var;
    }

    public final m1 b() {
        return this.f12555p;
    }

    @Override // j2.u1
    public boolean c0() {
        return this.f12555p.B().I1();
    }
}
