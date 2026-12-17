package ud;

import java.util.Spliterator;
import kotlin.uuid.Uuid;
import t0.k0;
import t0.k3;
import x0.g4;
import x0.l3;
import x0.y;
import y8.n0;
import z.b1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x {
    public static final void g(k1.n nVar, final l9.a aVar, final l9.a aVar2, final kd.b bVar, x0.o oVar, final int i10, final int i11) {
        k1.n nVar2;
        int i12;
        final k1.n nVar3;
        m9.t.e(aVar, "onClickClose");
        m9.t.e(aVar2, "onClickDone");
        x0.o oVarP = oVar.p(-1252465339);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            nVar2 = nVar;
        } else if ((i10 & 6) == 0) {
            nVar2 = nVar;
            i12 = (oVarP.U(nVar2) ? 4 : 2) | i10;
        } else {
            nVar2 = nVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= oVarP.l(aVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= oVarP.l(aVar2) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if ((i10 & 3072) == 0) {
            i12 |= ((i10 & 4096) == 0 ? oVarP.U(bVar) : oVarP.l(bVar)) ? 2048 : Spliterator.IMMUTABLE;
        }
        if (oVarP.C((i12 & 1171) != 1170, i12 & 1)) {
            k1.n nVar4 = i13 != 0 ? k1.n.f13140a : nVar2;
            if (y.L()) {
                y.U(-1252465339, i12, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.SetupQuickActionViewTopAppBar (SetupQuickActionViewTopAppBar.kt:23)");
            }
            int i14 = ((i12 << 3) & 112) | 3462;
            k1.n nVar5 = nVar4;
            t0.j.n(f1.g.e(404837633, true, new l9.p() { // from class: ud.r
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return x.h(bVar, (x0.o) obj, ((Integer) obj2).intValue());
                }
            }, oVarP, 54), nVar5, f1.g.e(891911359, true, new l9.p() { // from class: ud.s
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return x.i(aVar, (x0.o) obj, ((Integer) obj2).intValue());
                }
            }, oVarP, 54), f1.g.e(-1429274634, true, new l9.q() { // from class: ud.t
                @Override // l9.q
                public final Object l(Object obj, Object obj2, Object obj3) {
                    return x.k(aVar2, (b1) obj, (x0.o) obj2, ((Integer) obj3).intValue());
                }
            }, oVarP, 54), 0.0f, null, null, null, oVarP, i14, 240);
            if (y.L()) {
                y.T();
            }
            nVar3 = nVar5;
        } else {
            oVarP.z();
            nVar3 = nVar2;
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: ud.u
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return x.m(nVar3, aVar, aVar2, bVar, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 h(kd.b bVar, x0.o oVar, int i10) {
        if (oVar.C((i10 & 3) != 2, i10 & 1)) {
            if (y.L()) {
                y.U(404837633, i10, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.SetupQuickActionViewTopAppBar.<anonymous> (SetupQuickActionViewTopAppBar.kt:26)");
            }
            Integer numValueOf = bVar != null ? Integer.valueOf(md.a.b(bVar)) : null;
            if (numValueOf == null) {
                oVar.V(249819040);
                oVar.K();
            } else {
                oVar.V(249819041);
                k3.g(o2.f.a(numValueOf.intValue(), oVar, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, oVar, 0, 0, 262142);
                oVar.K();
            }
            if (y.L()) {
                y.T();
            }
        } else {
            oVar.z();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 i(final l9.a aVar, x0.o oVar, int i10) {
        if (oVar.C((i10 & 3) != 2, i10 & 1)) {
            if (y.L()) {
                y.U(891911359, i10, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.SetupQuickActionViewTopAppBar.<anonymous> (SetupQuickActionViewTopAppBar.kt:30)");
            }
            boolean zU = oVar.U(aVar);
            Object objG = oVar.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = new l9.a() { // from class: ud.v
                    @Override // l9.a
                    public final Object b() {
                        return x.j(aVar);
                    }
                };
                oVar.L(objG);
            }
            k0.c((l9.a) objG, null, false, null, null, null, c.f20579a.c(), oVar, 1572864, 62);
            if (y.L()) {
                y.T();
            }
        } else {
            oVar.z();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 j(l9.a aVar) {
        aVar.b();
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 k(final l9.a aVar, b1 b1Var, x0.o oVar, int i10) {
        m9.t.e(b1Var, "$this$TopAppBar");
        if (oVar.C((i10 & 17) != 16, i10 & 1)) {
            if (y.L()) {
                y.U(-1429274634, i10, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.SetupQuickActionViewTopAppBar.<anonymous> (SetupQuickActionViewTopAppBar.kt:40)");
            }
            boolean zU = oVar.U(aVar);
            Object objG = oVar.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = new l9.a() { // from class: ud.w
                    @Override // l9.a
                    public final Object b() {
                        return x.l(aVar);
                    }
                };
                oVar.L(objG);
            }
            k0.c((l9.a) objG, null, false, null, null, null, c.f20579a.d(), oVar, 1572864, 62);
            if (y.L()) {
                y.T();
            }
        } else {
            oVar.z();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 l(l9.a aVar) {
        aVar.b();
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 m(k1.n nVar, l9.a aVar, l9.a aVar2, kd.b bVar, int i10, int i11, x0.o oVar, int i12) {
        g(nVar, aVar, aVar2, bVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }
}
