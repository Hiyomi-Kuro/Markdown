package t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v2 f19023a = new v2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f19024b = f3.i.m(56);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f19025c = f3.i.m(280);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f19026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f19027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f19028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f19029g;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements r1.__NativeAlias_q1_5573e3, m9.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l9.a f19030a;

        a(l9.a aVar) {
            this.f19030a = aVar;
        }

        @Override // r1.q1
        public final /* synthetic */ long a() {
            return ((r1.o1) this.f19030a.b()).u();
        }

        @Override // m9.n
        public final y8.i c() {
            return this.f19030a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof r1.__NativeAlias_q1_5573e3) && (obj instanceof m9.n)) {
                return m9.t.a(c(), ((m9.n) obj).c());
            }
            return false;
        }

        public final int hashCode() {
            return c().hashCode();
        }
    }

    static {
        float fM = f3.i.m(1);
        f19026d = fM;
        float fM2 = f3.i.m(2);
        f19027e = fM2;
        f19028f = fM;
        f19029g = fM2;
    }

    private v2() {
    }

    public static /* synthetic */ z.p0 b(v2 v2Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = u0.c0.J();
        }
        if ((i10 & 2) != 0) {
            f11 = u0.c0.I();
        }
        if ((i10 & 4) != 0) {
            f12 = u0.c0.J();
        }
        if ((i10 & 8) != 0) {
            f13 = f3.i.m(0);
        }
        return v2Var.a(f10, f11, f12, f13);
    }

    public final z.p0 a(float f10, float f11, float f12, float f13) {
        return androidx.compose.foundation.layout.g.h(f10, f11, f12, f13);
    }
}
