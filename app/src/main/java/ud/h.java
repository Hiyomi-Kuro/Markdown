package ud;

import c.j0;
import h2.d0;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import t0.i2;
import x0.g4;
import x0.k0;
import x0.l3;
import x0.r5;
import x0.y;
import y8.n0;
import z.i1;
import z.n1;
import z.p0;
import z.p1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public static final void e(k1.n nVar, final wd.a aVar, final l9.l lVar, final l9.a aVar2, final l9.a aVar3, x0.o oVar, final int i10, final int i11) {
        int i12;
        final k1.n nVar2;
        m9.t.e(aVar, "setupQuickActionState");
        m9.t.e(lVar, "onEdit");
        m9.t.e(aVar2, "onClickClose");
        m9.t.e(aVar3, "onClickDone");
        x0.o oVarP = oVar.p(-1593256754);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (oVarP.U(nVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= ((i10 & 64) == 0 ? oVarP.U(aVar) : oVarP.l(aVar)) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= oVarP.l(lVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if ((i10 & 3072) == 0) {
            i12 |= oVarP.l(aVar2) ? 2048 : Spliterator.IMMUTABLE;
        }
        if ((i10 & 24576) == 0) {
            i12 |= oVarP.l(aVar3) ? Spliterator.SUBSIZED : ConstantsKt.DEFAULT_BUFFER_SIZE;
        }
        if (oVarP.C((i12 & 9363) != 9362, i12 & 1)) {
            if (i13 != 0) {
                nVar = k1.n.f13140a;
            }
            if (y.L()) {
                y.U(-1593256754, i12, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.SetupQuickActionActivityView (SetupQuickActionActivityView.kt:28)");
            }
            final k1.n nVar3 = nVar;
            vd.c.b(false, false, f1.g.e(-1848163273, true, new l9.p() { // from class: ud.d
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return h.f(aVar2, aVar3, aVar, nVar3, lVar, (x0.o) obj, ((Integer) obj2).intValue());
                }
            }, oVarP, 54), oVarP, 384, 3);
            if (y.L()) {
                y.T();
            }
            nVar2 = nVar3;
        } else {
            oVarP.z();
            nVar2 = nVar;
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: ud.e
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return h.i(nVar2, aVar, lVar, aVar2, aVar3, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 f(final l9.a aVar, final l9.a aVar2, final wd.a aVar3, final k1.n nVar, final l9.l lVar, x0.o oVar, int i10) {
        if (oVar.C((i10 & 3) != 2, i10 & 1)) {
            if (y.L()) {
                y.U(-1848163273, i10, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.SetupQuickActionActivityView.<anonymous> (SetupQuickActionActivityView.kt:30)");
            }
            i2.f(null, f1.g.e(-1329348101, true, new l9.p() { // from class: ud.f
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return h.g(aVar, aVar2, aVar3, (x0.o) obj, ((Integer) obj2).intValue());
                }
            }, oVar, 54), null, null, null, 0, 0L, 0L, null, f1.g.e(-256598650, true, new l9.q() { // from class: ud.g
                @Override // l9.q
                public final Object l(Object obj, Object obj2, Object obj3) {
                    return h.h(nVar, aVar3, lVar, (p0) obj, (x0.o) obj2, ((Integer) obj3).intValue());
                }
            }, oVar, 54), oVar, 805306416, 509);
            if (y.L()) {
                y.T();
            }
        } else {
            oVar.z();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 g(l9.a aVar, l9.a aVar2, wd.a aVar3, x0.o oVar, int i10) {
        if (oVar.C((i10 & 3) != 2, i10 & 1)) {
            if (y.L()) {
                y.U(-1329348101, i10, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.SetupQuickActionActivityView.<anonymous>.<anonymous> (SetupQuickActionActivityView.kt:32)");
            }
            wd.a.b bVar = aVar3 instanceof wd.a.b ? (wd.a.b) aVar3 : null;
            x.g(null, aVar, aVar2, bVar != null ? bVar.b() : null, oVar, 0, 1);
            if (y.L()) {
                y.T();
            }
        } else {
            oVar.z();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 h(k1.n nVar, wd.a aVar, l9.l lVar, p0 p0Var, x0.o oVar, int i10) {
        x0.o oVar2;
        m9.t.e(p0Var, "it");
        if ((i10 & 6) == 0) {
            i10 |= oVar.U(p0Var) ? 4 : 2;
        }
        if (oVar.C((i10 & 19) != 18, i10 & 1)) {
            if (y.L()) {
                y.U(-256598650, i10, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.SetupQuickActionActivityView.<anonymous>.<anonymous> (SetupQuickActionActivityView.kt:39)");
            }
            k1.n nVarC = n1.c(androidx.compose.foundation.layout.g.k(androidx.compose.foundation.layout.l.c(nVar, 0.0f, 1, null), p0Var), p0Var);
            d0 d0VarI = z.j.i(k1.e.f13092a.m(), false);
            int iA = p.r.a(x0.i.b(oVar, 0));
            k0 k0VarG = oVar.G();
            k1.n nVarE = k1.k.e(oVar, nVarC);
            j2.g.a aVar2 = j2.g.f12423f;
            l9.a aVarA = aVar2.a();
            if (!j0.a(oVar.u())) {
                x0.i.d();
            }
            oVar.s();
            if (oVar.m()) {
                oVar.f(aVarA);
            } else {
                oVar.I();
            }
            x0.o oVarA = r5.a(oVar);
            r5.b(oVarA, d0VarI, aVar2.c());
            r5.b(oVarA, k0VarG, aVar2.e());
            l9.p pVarB = aVar2.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar2.d());
            z.o oVar3 = z.o.f24186a;
            if (aVar instanceof wd.a.b) {
                oVar.V(1611065784);
                q.l(n1.f(androidx.compose.foundation.layout.l.c(k1.n.f13140a, 0.0f, 1, null), p1.b(i1.f24121a, oVar, 6)), ((wd.a.b) aVar).b(), lVar, oVar, 0, 0);
                oVar2 = oVar;
                oVar2.K();
            } else {
                oVar2 = oVar;
                if (!m9.t.a(aVar, wd.a.C0382a.f22473a) && !(aVar instanceof wd.a.c)) {
                    oVar2.V(-2026242582);
                    oVar2.K();
                    throw new y8.t();
                }
                oVar2.V(-2026228580);
                sd.b.b(n1.f(androidx.compose.foundation.layout.l.c(k1.n.f13140a, 0.0f, 1, null), p1.b(i1.f24121a, oVar2, 6)), oVar2, 0);
                oVar2.K();
            }
            oVar2.R();
            if (y.L()) {
                y.T();
            }
        } else {
            oVar.z();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 i(k1.n nVar, wd.a aVar, l9.l lVar, l9.a aVar2, l9.a aVar3, int i10, int i11, x0.o oVar, int i12) {
        e(nVar, aVar, lVar, aVar2, aVar3, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }
}
