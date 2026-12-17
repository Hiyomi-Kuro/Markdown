package d0;

import x0.a5;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_e3_98c4c2 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8635a;

        static {
            int[] iArr = new int[w.o0.values().length];
            try {
                iArr[w.o0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w.o0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8635a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l3 f8636q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ x.l f8637r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ boolean f8638s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(l3 l3Var, x.l lVar, boolean z10) {
            super(1);
            this.f8636q = l3Var;
            this.f8637r = lVar;
            this.f8638s = z10;
        }

        public final void a(androidx.compose.ui.platform.y2 y2Var) {
            throw null;
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            androidx.appcompat.app.g0.a(obj);
            a(null);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l3 f8639p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f8640q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ x.l f8641r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements w.g1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ w.g1 f8642a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final n5 f8643b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final n5 f8644c;

            a(w.g1 g1Var, final l3 l3Var) {
                this.f8642a = g1Var;
                this.f8643b = a5.c(new l9.a() { // from class: d0.g3
                    @Override // l9.a
                    public final Object b() {
                        return Boolean.valueOf(__NativeAlias_e3_98c4c2.c.a.i(l3Var));
                    }
                });
                this.f8644c = a5.c(new l9.a() { // from class: d0.h3
                    @Override // l9.a
                    public final Object b() {
                        return Boolean.valueOf(__NativeAlias_e3_98c4c2.c.a.h(l3Var));
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean h(l3 l3Var) {
                return l3Var.h() > 0.0f;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean i(l3 l3Var) {
                return l3Var.h() < l3Var.g();
            }

            @Override // w.g1
            public boolean a() {
                return this.f8642a.a();
            }

            @Override // w.g1
            public Object b(u.a1 a1Var, l9.p pVar, c9.e eVar) {
                return this.f8642a.b(a1Var, pVar, eVar);
            }

            @Override // w.g1
            public boolean c() {
                return ((Boolean) this.f8644c.getValue()).booleanValue();
            }

            @Override // w.g1
            public boolean d() {
                return ((Boolean) this.f8643b.getValue()).booleanValue();
            }

            @Override // w.g1
            public float e(float f10) {
                return this.f8642a.e(f10);
            }
        }

        c(l3 l3Var, boolean z10, x.l lVar) {
            this.f8639p = l3Var;
            this.f8640q = z10;
            this.f8641r = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float f(l3 l3Var, float f10) {
            float fH = l3Var.h() + f10;
            if (fH > l3Var.g()) {
                f10 = l3Var.g() - l3Var.h();
            } else if (fH < 0.0f) {
                f10 = -l3Var.h();
            }
            l3Var.l(l3Var.h() + f10);
            return f10;
        }

        public final k1.n c(k1.n nVar, x0.o oVar, int i10) {
            oVar.V(805428266);
            if (x0.y.L()) {
                x0.y.U(805428266, i10, -1, "androidx.compose.foundation.text.textFieldScrollable.<anonymous> (TextFieldScroll.kt:71)");
            }
            boolean z10 = this.f8639p.j() == w.o0.Vertical || !(oVar.A(androidx.compose.ui.platform.c2.j()) == f3.v.Rtl);
            boolean zU = oVar.U(this.f8639p);
            final l3 l3Var = this.f8639p;
            Object objG = oVar.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: d0.f3
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return Float.valueOf(__NativeAlias_e3_98c4c2.c.f(l3Var, ((Float) obj).floatValue()));
                    }
                };
                oVar.L(objG);
            }
            w.g1 g1VarC = w.i1.c((l9.l) objG, oVar, 0);
            boolean zU2 = oVar.U(g1VarC) | oVar.U(this.f8639p);
            l3 l3Var2 = this.f8639p;
            Object objG2 = oVar.g();
            if (zU2 || objG2 == x0.o.f22761a.a()) {
                objG2 = new a(g1VarC, l3Var2);
                oVar.L(objG2);
            }
            k1.n nVarK = androidx.compose.foundation.gestures.a.k(k1.n.f13140a, (a) objG2, this.f8639p.j(), (16 & 4) != 0 ? true : this.f8640q && this.f8639p.g() != 0.0f, (16 & 8) != 0 ? false : z10, (16 & 16) != 0 ? null : null, (16 & 32) != 0 ? null : this.f8641r);
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return nVarK;
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return c((k1.n) obj, (x0.o) obj2, ((Number) obj3).intValue());
        }
    }

    public static final k1.n b(k1.n nVar, l3 l3Var, y2.w0 w0Var, y2.h1 h1Var, l9.a aVar) {
        k1.n a4Var;
        w.o0 o0VarJ = l3Var.j();
        int i10 = l3Var.i(w0Var.k());
        l3Var.m(w0Var.k());
        y2.f1 f1VarC = y3.c(h1Var, w0Var.i());
        int i11 = a.f8635a[o0VarJ.ordinal()];
        if (i11 == 1) {
            a4Var = new a4(l3Var, i10, f1VarC, aVar);
        } else {
            if (i11 != 2) {
                throw new y8.t();
            }
            a4Var = new c1(l3Var, i10, f1VarC, aVar);
        }
        return o1.e.b(nVar).e(a4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1.g c(f3.e eVar, int i10, y2.f1 f1Var, t2.s2 s2Var, boolean z10, int i11) {
        q1.g gVarA;
        if (s2Var == null || (gVarA = s2Var.e(f1Var.a().b(i10))) == null) {
            gVarA = q1.g.f16611e.a();
        }
        q1.g gVar = gVarA;
        int iB1 = eVar.b1(__NativeAlias_h2_98c4c2.a());
        return q1.g.d(gVar, z10 ? (i11 - gVar.h()) - iB1 : gVar.h(), 0.0f, z10 ? i11 - gVar.h() : iB1 + gVar.h(), 0.0f, 10, null);
    }

    public static final k1.n d(k1.n nVar, l3 l3Var, x.l lVar, boolean z10) {
        return k1.k.b(nVar, androidx.compose.ui.platform.__NativeProbePlatformX2.b() ? new b(l3Var, lVar, z10) : androidx.compose.ui.platform.__NativeProbePlatformX2.a(), new c(l3Var, z10, lVar));
    }
}
