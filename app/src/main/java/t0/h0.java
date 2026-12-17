package t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f18527a = new h0();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0343a f18528a = new C0343a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f18529b = d(0);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f18530c = d(1);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f18531d = d(2);

        /* JADX INFO: renamed from: t0.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0343a {
            public /* synthetic */ C0343a(m9.k kVar) {
                this();
            }

            public final int a() {
                return a.f18529b;
            }

            public final int b() {
                return a.f18530c;
            }

            public final int c() {
                return a.f18531d;
            }

            private C0343a() {
            }
        }

        private static int d(int i10) {
            return i10;
        }

        public static final boolean e(int i10, int i11) {
            return i10 == i11;
        }
    }

    private h0() {
    }

    public static /* synthetic */ long e(h0 h0Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = a.f18528a.b();
        }
        return h0Var.d(i10);
    }

    public final g0 a(m mVar, long j10) {
        g0 g0VarB = mVar.b();
        if (g0VarB != null) {
            return g0VarB;
        }
        r1.o1.a aVar = r1.o1.f17182b;
        g0 g0Var = new g0(aVar.d(), j10, aVar.d(), r1.o1.k(j10, w0.u.f21690a.a(), 0.0f, 0.0f, 0.0f, 14, null), null);
        mVar.Z(g0Var);
        return g0Var;
    }

    public final r1.v3 b(x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-377108005, i10, -1, "androidx.compose.material3.IconButtonDefaults.<get-standardShape> (IconButtonDefaults.kt:849)");
        }
        r1.v3 v3VarG = n2.g(w0.t.f21675a.b(), oVar, 6);
        if (x0.y.L()) {
            x0.y.T();
        }
        return v3VarG;
    }

    public final g0 c(x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-1037266503, i10, -1, "androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButtonDefaults.kt:42)");
        }
        long jU = ((r1.o1) oVar.A(__NativeAlias_s_f503cc.a())).u();
        g0 g0VarA = a(__NativeAlias_s0_f503cc.f18934a.a(oVar, 6), jU);
        if (!r1.o1.m(g0VarA.e(), jU)) {
            g0VarA = g0.d(g0VarA, 0L, jU, 0L, r1.o1.k(jU, w0.u.f21690a.a(), 0.0f, 0.0f, 0.0f, 14, null), 5, null);
        }
        if (x0.y.L()) {
            x0.y.T();
        }
        return g0VarA;
    }

    public final long d(int i10) {
        float fM;
        a.C0343a c0343a = a.f18528a;
        if (a.e(i10, c0343a.a())) {
            w0.t tVar = w0.t.f21675a;
            fM = f3.i.m(tVar.e() + tVar.f());
        } else if (a.e(i10, c0343a.b())) {
            w0.t tVar2 = w0.t.f21675a;
            fM = f3.i.m(tVar2.c() + tVar2.c());
        } else if (a.e(i10, c0343a.c())) {
            w0.t tVar3 = w0.t.f21675a;
            fM = f3.i.m(tVar3.g() + tVar3.h());
        } else {
            fM = f3.i.m(0);
        }
        w0.t tVar4 = w0.t.f21675a;
        return f3.j.a(f3.i.m(tVar4.d() + fM), tVar4.a());
    }
}
