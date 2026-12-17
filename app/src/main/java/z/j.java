package z;

import java.util.List;
import x0.g4;
import x0.l3;
import x0.r5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p.o0 f24123a = f(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p.o0 f24124b = f(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h2.d0 f24125c = new n(k1.e.f13092a.m(), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h2.d0 f24126d = a.f24127a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements h2.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24127a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 e(androidx.compose.ui.layout.s.a aVar) {
            return y8.n0.f23721a;
        }

        @Override // h2.d0
        public /* synthetic */ int b(h2.m mVar, List list, int i10) {
            return h2.c0.d(this, mVar, list, i10);
        }

        @Override // h2.d0
        public final h2.e0 c(androidx.compose.ui.layout.l lVar, List list, long j10) {
            return h2.f0.b(lVar, f3.b.n(j10), f3.b.m(j10), null, new l9.l() { // from class: z.i
                @Override // l9.l
                public final Object m(Object obj) {
                    return j.a.e((androidx.compose.ui.layout.s.a) obj);
                }
            }, 4, null);
        }

        @Override // h2.d0
        public /* synthetic */ int d(h2.m mVar, List list, int i10) {
            return h2.c0.c(this, mVar, list, i10);
        }

        @Override // h2.d0
        public /* synthetic */ int h(h2.m mVar, List list, int i10) {
            return h2.c0.a(this, mVar, list, i10);
        }

        @Override // h2.d0
        public /* synthetic */ int i(h2.m mVar, List list, int i10) {
            return h2.c0.b(this, mVar, list, i10);
        }
    }

    public static final void b(final k1.n nVar, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(-211209833);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.U(nVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (oVarP.C((i11 & 3) != 2, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(-211209833, i11, -1, "androidx.compose.foundation.layout.Box (Box.kt:232)");
            }
            h2.d0 d0Var = f24126d;
            int iA = p.r.a(x0.i.b(oVarP, 0));
            k1.n nVarE = k1.k.e(oVarP, nVar);
            x0.k0 k0VarG = oVarP.G();
            j2.g.a aVar = j2.g.f12423f;
            l9.a aVarA = aVar.a();
            if (!c.j0.a(oVarP.u())) {
                x0.i.d();
            }
            oVarP.s();
            if (oVarP.m()) {
                oVarP.f(aVarA);
            } else {
                oVarP.I();
            }
            x0.o oVarA = r5.a(oVarP);
            r5.b(oVarA, d0Var, aVar.c());
            r5.b(oVarA, k0VarG, aVar.e());
            r5.b(oVarA, nVarE, aVar.d());
            l9.p pVarB = aVar.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            oVarP.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: z.h
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return j.c(nVar, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 c(k1.n nVar, int i10, x0.o oVar, int i11) {
        b(nVar, oVar, l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    private static final p.o0 f(boolean z10) {
        p.o0 o0Var = new p.o0(9);
        k1.e.a aVar = k1.e.f13092a;
        o0Var.x(aVar.m(), new n(aVar.m(), z10));
        o0Var.x(aVar.k(), new n(aVar.k(), z10));
        o0Var.x(aVar.l(), new n(aVar.l(), z10));
        o0Var.x(aVar.g(), new n(aVar.g(), z10));
        o0Var.x(aVar.d(), new n(aVar.d(), z10));
        o0Var.x(aVar.e(), new n(aVar.e(), z10));
        o0Var.x(aVar.c(), new n(aVar.c(), z10));
        o0Var.x(aVar.a(), new n(aVar.a(), z10));
        o0Var.x(aVar.b(), new n(aVar.b(), z10));
        return o0Var;
    }

    private static final g g(h2.b0 b0Var) {
        b0Var.Y();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(h2.b0 b0Var) {
        g(b0Var);
        return false;
    }

    public static final h2.d0 i(k1.e eVar, boolean z10) {
        h2.d0 d0Var = (h2.d0) (z10 ? f24123a : f24124b).e(eVar);
        return d0Var == null ? new n(eVar, z10) : d0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(androidx.compose.ui.layout.s.a aVar, androidx.compose.ui.layout.s sVar, h2.b0 b0Var, f3.v vVar, int i10, int i11, k1.e eVar) {
        g(b0Var);
        androidx.compose.ui.layout.s.a.M(aVar, sVar, eVar.a(f3.t.c((((long) sVar.E0()) << 32) | (((long) sVar.w0()) & 4294967295L)), f3.t.c((((long) i10) << 32) | (((long) i11) & 4294967295L)), vVar), 0.0f, 2, null);
    }
}
