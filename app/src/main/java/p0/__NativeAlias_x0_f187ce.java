package p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface __NativeAlias_x0_f187ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15747a = a.f15748a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f15748a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final __NativeAlias_x0_f187ce f15749b = new __NativeAlias_x0_f187ce() { // from class: p0.s0
            @Override // p0.x0
            public final r0 a(j1 j1Var) {
                return __NativeAlias_x0_f187ce.a.h(j1Var);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final __NativeAlias_x0_f187ce f15750c = new __NativeAlias_x0_f187ce() { // from class: p0.t0
            @Override // p0.x0
            public final r0 a(j1 j1Var) {
                return __NativeAlias_x0_f187ce.a.f(j1Var);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final __NativeAlias_x0_f187ce f15751d = new __NativeAlias_x0_f187ce() { // from class: p0.u0
            @Override // p0.x0
            public final r0 a(j1 j1Var) {
                return __NativeAlias_x0_f187ce.a.j(j1Var);
            }
        };

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final __NativeAlias_x0_f187ce f15752e = new __NativeAlias_x0_f187ce() { // from class: p0.v0
            @Override // p0.x0
            public final r0 a(j1 j1Var) {
                return __NativeAlias_x0_f187ce.a.i(j1Var);
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final __NativeAlias_x0_f187ce f15753f = new __NativeAlias_x0_f187ce() { // from class: p0.w0
            @Override // p0.x0
            public final r0 a(j1 j1Var) {
                return __NativeAlias_x0_f187ce.a.g(j1Var);
            }
        };

        /* JADX INFO: renamed from: p0.x0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0299a implements k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0299a f15754a = new C0299a();

            C0299a() {
            }

            @Override // p0.k
            public final long a(p0 p0Var, int i10) {
                return d0.x1.c(p0Var.c(), i10);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b implements k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f15755a = new b();

            b() {
            }

            @Override // p0.k
            public final long a(p0 p0Var, int i10) {
                return p0Var.k().C(i10);
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r0 f(j1 j1Var) {
            return a1.h(f15749b.a(j1Var), j1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r0 g(j1 j1Var) {
            r0.a aVarC;
            r0.a aVarL;
            r0.a aVarE;
            r0.a aVarC2;
            r0 r0VarC = j1Var.c();
            if (r0VarC == null) {
                return f15751d.a(j1Var);
            }
            if (j1Var.a()) {
                aVarC = r0VarC.e();
                aVarL = a1.l(j1Var, j1Var.j(), aVarC);
                aVarC2 = r0VarC.c();
                aVarE = aVarL;
            } else {
                aVarC = r0VarC.c();
                aVarL = a1.l(j1Var, j1Var.f(), aVarC);
                aVarE = r0VarC.e();
                aVarC2 = aVarL;
            }
            if (m9.t.a(aVarL, aVarC)) {
                return r0VarC;
            }
            return a1.h(new r0(aVarE, aVarC2, j1Var.h() == m.CROSSED || (j1Var.h() == m.COLLAPSED && aVarE.c() > aVarC2.c())), j1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r0 h(j1 j1Var) {
            return new r0(j1Var.j().a(j1Var.j().g()), j1Var.f().a(j1Var.f().e()), j1Var.h() == m.CROSSED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r0 i(j1 j1Var) {
            return a1.e(j1Var, C0299a.f15754a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r0 j(j1 j1Var) {
            return a1.e(j1Var, b.f15755a);
        }

        public final __NativeAlias_x0_f187ce k() {
            return f15753f;
        }

        public final __NativeAlias_x0_f187ce l() {
            return f15749b;
        }

        public final __NativeAlias_x0_f187ce m() {
            return f15752e;
        }

        public final __NativeAlias_x0_f187ce n() {
            return f15751d;
        }
    }

    r0 a(j1 j1Var);
}
