package sd;

import c.j0;
import h2.d0;
import j2.g;
import k1.e;
import k1.k;
import k1.n;
import m9.t;
import p.r;
import t0.__NativeAlias_w1_f503cc;
import x0.g4;
import x0.i;
import x0.k0;
import x0.l3;
import x0.o;
import x0.r5;
import x0.y;
import y8.n0;
import z.d;
import z.__NativeAlias_p_395df8;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final void b(final n nVar, o oVar, final int i10) {
        int i11;
        t.e(nVar, "modifier");
        o oVarP = oVar.p(1293191003);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.U(nVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (oVarP.C((i11 & 3) != 2, i11 & 1)) {
            if (y.L()) {
                y.U(1293191003, i11, -1, "md.obsidian.entrypoints.ui.compose.base.LoadingView (LoadingView.kt:11)");
            }
            d0 d0VarA = __NativeAlias_p_395df8.a(d.f24073a.c(), e.f13092a.f(), oVarP, 54);
            int iA = r.a(i.b(oVarP, 0));
            k0 k0VarG = oVarP.G();
            n nVarE = k.e(oVarP, nVar);
            g.a aVar = g.f12423f;
            l9.a aVarA = aVar.a();
            if (!j0.a(oVarP.u())) {
                i.d();
            }
            oVarP.s();
            if (oVarP.m()) {
                oVarP.f(aVarA);
            } else {
                oVarP.I();
            }
            o oVarA = r5.a(oVarP);
            r5.b(oVarA, d0VarA, aVar.c());
            r5.b(oVarA, k0VarG, aVar.e());
            l9.p pVarB = aVar.b();
            if (oVarA.m() || !t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar.d());
            z.t tVar = z.t.f24222a;
            __NativeAlias_w1_f503cc.e(androidx.compose.foundation.layout.g.o(n.f13140a, 0.0f, 0.0f, 3, null), 0L, 0.0f, 0L, 0, 0.0f, oVarP, 6, 62);
            oVarP.R();
            if (y.L()) {
                y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: sd.a
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return b.c(nVar, i10, (o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 c(n nVar, int i10, o oVar, int i11) {
        b(nVar, oVar, l3.a(i10 | 1));
        return n0.f23721a;
    }
}
