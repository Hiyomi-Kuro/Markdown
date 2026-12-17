package t0;

import migration.probe.alias.__NativeAliasRootC;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.jvm.internal.IntCompanionObject;
import r.e;
import x0.a5;
import x0.g4;
import x0.n5;
import x0.r5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y implements o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f19067a = new y();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f19068a = new a();

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(d2.k0 k0Var, c9.e eVar) {
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ p2 f19069p;

        b(p2 p2Var) {
            this.f19069p = p2Var;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-1658896622, i10, -1, "androidx.compose.material3.DefaultSingleRowTopAppBarOverride.SingleRowTopAppBar.<anonymous> (AppBar.kt:2537)");
            }
            z.d.e eVarD = z.d.f24073a.d();
            k1.e.c cVarH = k1.e.f13092a.h();
            l9.q qVarA = this.f19069p.a();
            k1.n.a aVar = k1.n.f13140a;
            h2.d0 d0VarB = z.y0.b(eVarD, cVarH, oVar, 54);
            int iA = x0.i.a(oVar, 0);
            x0.k0 k0VarG = oVar.G();
            k1.n nVarE = k1.k.e(oVar, aVar);
            j2.g.a aVar2 = j2.g.f12423f;
            l9.a aVarA = aVar2.a();
            if (!__NativeAliasRootC.a(oVar.u())) {
                x0.i.d();
            }
            oVar.s();
            if (oVar.m()) {
                oVar.f(aVarA);
            } else {
                oVar.I();
            }
            x0.o oVarA = r5.a(oVar);
            r5.b(oVarA, d0VarB, aVar2.c());
            r5.b(oVarA, k0VarG, aVar2.e());
            l9.p pVarB = aVar2.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar2.d());
            qVarA.l(z.c1.f24072a, oVar, 6);
            oVar.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c implements l9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ p2 f19070p;

        c(p2 p2Var) {
            this.f19070p = p2Var;
        }

        public final long a() {
            this.f19070p.f();
            return this.f19070p.b().a(0.0f > 0.01f ? 1.0f : 0.0f);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            return r1.o1.g(a());
        }
    }

    private y() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float g(p2 p2Var) {
        p2Var.f();
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h() {
        return 1.0f;
    }

    public static y8.n0 b(y yVar, p2 p2Var, int i10, x0.o oVar, int i11) {
        return i(yVar, p2Var, i10, oVar, i11);
    }

    public static float c() {
        return h();
    }

    public static y8.n0 d(q2.b0 value) {
        return l(value);
    }

    public static y8.n0 e(n5 value, t1.g offset) {
        return k(value, offset);
    }

    public static float f(p2 value) {
        return g(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final y8.n0 i(y yVar, p2 p2Var, int i10, x0.o oVar, int i11) {
        yVar.a(p2Var, oVar, x0.l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    private static final long j(n5 n5Var) {
        return ((r1.o1) n5Var.getValue()).u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 k(n5 n5Var, t1.g gVar) {
        long jU = ((r1.o1) n5Var.getValue()).u();
        if (!r1.o1.m(jU, r1.o1.f17182b.e())) {
            t1.f.k(gVar, jU, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 l(q2.b0 b0Var) {
        q2.z.X(b0Var, true);
        return y8.n0.f23721a;
    }

    @Override // t0.o2
    public void a(final p2 p2Var, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(2137486921);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.U(p2Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (oVarP.C((i11 & 3) != 2, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(2137486921, i11, -1, "androidx.compose.material3.DefaultSingleRowTopAppBarOverride.SingleRowTopAppBar (AppBar.kt:2510)");
            }
            if (Float.isNaN(p2Var.c()) || (Float.floatToRawIntBits(p2Var.c()) & IntCompanionObject.MAX_VALUE) >= 2139095040) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            m3 m3VarB = p2Var.b();
            p2Var.f();
            boolean zU = oVarP.U(m3VarB) | oVarP.U(null);
            Object objG = oVarP.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = a5.c(new c(p2Var));
                oVarP.L(objG);
            }
            final n5 n5VarA = e.a(j((n5) objG), b1.b(w0.m.DefaultEffects, oVarP, 6), null, null, oVarP, 0, 12);
            f1.b bVarE = f1.g.e(-1658896622, true, new b(p2Var), oVarP, 54);
            p2Var.f();
            oVarP.V(690108113);
            oVarP.K();
            k1.n.a aVar = k1.n.f13140a;
            k1.n nVarE = p2Var.d().e(aVar);
            boolean zU2 = oVarP.U(n5VarA);
            Object objG2 = oVarP.g();
            if (zU2 || objG2 == x0.o.f22761a.a()) {
                objG2 = new t(n5VarA);
                oVarP.L(objG2);
            }
            k1.n nVarB = androidx.compose.ui.draw.b.b(nVarE, (l9.l) objG2);
            Object objG3 = oVarP.g();
            x0.o.a aVar2 = x0.o.f22761a;
            if (objG3 == aVar2.a()) {
                objG3 = new u();
                oVarP.L(objG3);
            }
            k1.n nVarD = q2.q.d(nVarB, false, (l9.l) objG3, 1, null);
            y8.n0 n0Var = y8.n0.f23721a;
            Object objG4 = oVarP.g();
            if (objG4 == aVar2.a()) {
                objG4 = a.f19068a;
                oVarP.L(objG4);
            }
            k1.n nVarC = d2.q0.c(nVarD, n0Var, (PointerInputEventHandler) objG4);
            h2.d0 d0VarI = z.j.i(k1.e.f13092a.m(), false);
            int iA = x0.i.a(oVarP, 0);
            x0.k0 k0VarG = oVarP.G();
            k1.n nVarE2 = k1.k.e(oVarP, nVarC);
            j2.g.a aVar3 = j2.g.f12423f;
            l9.a aVarA = aVar3.a();
            if (!__NativeAliasRootC.a(oVarP.u())) {
                x0.i.d();
            }
            oVarP.s();
            if (oVarP.m()) {
                oVarP.f(aVarA);
            } else {
                oVarP.I();
            }
            x0.o oVarA = r5.a(oVarP);
            r5.b(oVarA, d0VarI, aVar3.c());
            r5.b(oVarA, k0VarG, aVar3.e());
            l9.p pVarB = aVar3.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE2, aVar3.d());
            z.o oVar2 = z.o.f24186a;
            k1.n nVarB2 = o1.e.b(z.n1.f(aVar, p2Var.l()));
            k1.n nVarY = j.y(nVarB2, p2Var.f());
            boolean z10 = (i11 & 14) == 4;
            Object objG5 = oVarP.g();
            if (z10 || objG5 == aVar2.a()) {
                objG5 = new v(p2Var);
                oVarP.L(objG5);
            }
            u0.g gVar = (u0.g) objG5;
            long jC = p2Var.b().c();
            long jE = p2Var.b().e();
            long jB = p2Var.b().b();
            long jD = p2Var.b().d();
            l9.p pVarI = p2Var.i();
            t2.__NativeAlias_x2_2a5bd0 x2VarK = p2Var.k();
            l9.p pVarG = p2Var.g();
            t2.__NativeAlias_x2_2a5bd0 x2VarH = p2Var.h();
            z.d.f fVarC = z.d.f24073a.c();
            k1.e.b bVarJ = p2Var.j();
            l9.p pVarE = p2Var.e();
            float fC = p2Var.c();
            Object objG6 = oVarP.g();
            if (objG6 == aVar2.a()) {
                objG6 = new w();
                oVarP.L(objG6);
            }
            j.o(nVarY, gVar, jC, jE, jD, jB, pVarI, x2VarK, pVarG, x2VarH, (l9.a) objG6, fVarC, bVarJ, 0, false, pVarE, bVarE, fC, oVarP, 0, 1600566);
            oVarP = oVarP;
            oVarP.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new __NativeAlias_x_R969(this, p2Var, i10));
        }
    }
}
