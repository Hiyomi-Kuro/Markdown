package td;

import android.content.Context;
import java.util.Spliterator;
import kotlin.uuid.Uuid;
import m9.t;
import x0.g4;
import x0.l3;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements z4.a {
        a() {
        }
    }

    public static final void j(final kd.b bVar, z4.a aVar, final y4.p pVar, x0.o oVar, final int i10, final int i11) {
        final y4.p effective = (i11 & 4) != 0 ? y4.p.f23596a : pVar;
        int i12;
        t.e(bVar, "quickAction");
        x0.o oVarP = oVar.p(799705171);
        if ((i10 & 6) == 0) {
            i12 = (((i10 & 8) == 0 ? oVarP.U(bVar) : oVarP.l(bVar)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= ((i11 & 2) == 0 && oVarP.l(aVar)) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= oVarP.U(effective) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if (oVarP.C((i12 & 147) != 146, i12 & 1)) {
            oVarP.o();
            if ((i10 & 1) == 0 || oVarP.H()) {
                if ((i11 & 2) != 0) {
                    aVar = new a();
                    i12 &= -113;
                }
                if (i13 != 0) {
                    /* default resolved at entry */
                }
            } else {
                oVarP.z();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
            }
            oVarP.T();
            if (y.L()) {
                y.U(799705171, i12, -1, "md.obsidian.entrypoints.ui.compose.glance.BaseQuickActionWidgetView (BaseQuickActionWidgetView.kt:40)");
            }
            c5.a.a(z4.b.a(effective, aVar), null, null, 0.0f, f1.g.e(-733041108, true, new l9.p() { // from class: td.a
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return j.k(effective, bVar, (x0.o) obj, ((Integer) obj2).intValue());
                }
            }, oVarP, 54), oVarP, 24576, 14);
            if (y.L()) {
                y.T();
            }
        } else {
            oVarP.z();
        }
        final z4.a aVar2 = aVar;
        final y4.p pVar2 = effective;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: td.b
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return j.m(bVar, aVar2, pVar2, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 k(y4.p pVar, final kd.b bVar, x0.o oVar, int i10) {
        if (oVar.C((i10 & 3) != 2, i10 & 1)) {
            if (y.L()) {
                y.U(-733041108, i10, -1, "md.obsidian.entrypoints.ui.compose.glance.BaseQuickActionWidgetView.<anonymous> (BaseQuickActionWidgetView.kt:42)");
            }
            long jK = ((f3.l) oVar.A(y4.h.d())).k();
            float f10 = 96;
            if (f3.i.l(f3.l.h(jK), f3.i.m(f10)) <= 0 || f3.i.l(f3.l.g(jK), f3.i.m(f10)) <= 0) {
                oVar.V(1881155336);
                h5.a.C0201a c0201a = h5.a.f11544c;
                h5.c.a(h5.s.b(pVar), c0201a.b(), c0201a.a(), f1.g.e(1881489403, true, new l9.q() { // from class: td.c
                    @Override // l9.q
                    public final Object l(Object obj, Object obj2, Object obj3) {
                        return j.l(bVar, (h5.d) obj, (x0.o) obj2, ((Integer) obj3).intValue());
                    }
                }, oVar, 54), oVar, 3072, 0);
                oVar.K();
            } else {
                oVar.V(1881429779);
                s(bVar, h5.n.b(pVar, f3.i.m(12)), oVar, 0, 0);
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
    public static final n0 l(kd.b bVar, h5.d dVar, x0.o oVar, int i10) {
        t.e(dVar, "$this$Column");
        if (y.L()) {
            y.U(1881489403, i10, -1, "md.obsidian.entrypoints.ui.compose.glance.BaseQuickActionWidgetView.<anonymous>.<anonymous> (BaseQuickActionWidgetView.kt:48)");
        }
        n(bVar, h5.s.e(y4.p.f23596a, f3.i.m(32)), oVar, 0, 0);
        if (y.L()) {
            y.T();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 m(kd.b bVar, z4.a aVar, y4.p pVar, int i10, int i11, x0.o oVar, int i12) {
        j(bVar, aVar, pVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }

    private static final void n(final kd.b bVar, final y4.p pVar, x0.o oVar, final int i10, final int i11) {
        final y4.p effective = (i11 & 2) != 0 ? y4.p.f23596a : pVar;
        int i12;
        x0.o oVarP = oVar.p(-103075402);
        if ((i10 & 6) == 0) {
            i12 = (((i10 & 8) == 0 ? oVarP.U(bVar) : oVarP.l(bVar)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= oVarP.U(effective) ? 32 : 16;
        }
        if (oVarP.C((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                /* default resolved at entry */
            }
            y4.p pVar2 = effective;
            if (y.L()) {
                y.U(-103075402, i12, -1, "md.obsidian.entrypoints.ui.compose.glance.BasicIconWidgetView (BaseQuickActionWidgetView.kt:114)");
            }
            y4.t.a(new y4.a(md.a.a(bVar)), ((Context) oVarP.A(y4.h.b())).getString(md.a.b(bVar)), pVar2, 0, y4.e.f23570b.a(y4.s.f23599a.a(oVarP, y4.s.f23600b).b()), oVarP, y4.a.f23566b | ((i12 << 3) & 896) | (y4.e.f23571c << 12), 8);
            if (y.L()) {
                y.T();
            }
            /* effective value retained */
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: td.d
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return j.o(bVar, effective, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 o(kd.b bVar, y4.p pVar, int i10, int i11, x0.o oVar, int i12) {
        n(bVar, pVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }

    private static final void p(y4.p pVar, x0.o oVar, final int i10, final int i11) {
        y4.p pVar2;
        int i12;
        x0.o oVarP = oVar.p(1509240701);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            pVar2 = pVar;
        } else if ((i10 & 6) == 0) {
            pVar2 = pVar;
            i12 = (oVarP.U(pVar2) ? 4 : 2) | i10;
        } else {
            pVar2 = pVar;
            i12 = i10;
        }
        if (oVarP.C((i12 & 3) != 2, i12 & 1)) {
            y4.p pVar3 = i13 != 0 ? y4.p.f23596a : pVar2;
            if (y.L()) {
                y.U(1509240701, i12, -1, "md.obsidian.entrypoints.ui.compose.glance.ExpandedIconWidgetLinesView (BaseQuickActionWidgetView.kt:79)");
            }
            long jK = ((f3.l) oVarP.A(y4.h.d())).k();
            float fH = f3.l.h(jK);
            float f10 = Uuid.SIZE_BITS;
            float fM = fH / f3.i.m(f10);
            final float fM2 = f3.i.m(f3.i.m(8) * Math.min(fM, f3.l.g(jK) / f3.i.m(f10)));
            float f11 = 4;
            final float fM3 = f3.i.m(f11);
            final float fM4 = f3.i.m(f11);
            final float fM5 = f3.i.m(f3.i.m(104) * fM);
            final m5.a aVarC = y4.s.f23599a.a(oVarP, y4.s.f23600b).c();
            h5.c.a(h5.n.d(pVar3, 0.0f, f3.i.m(12), 1, null), 0, h5.a.f11544c.d(), f1.g.e(1494254963, true, new l9.q() { // from class: td.h
                @Override // l9.q
                public final Object l(Object obj, Object obj2, Object obj3) {
                    return j.q(fM5, fM2, aVarC, fM3, fM4, (h5.d) obj, (x0.o) obj2, ((Integer) obj3).intValue());
                }
            }, oVarP, 54), oVarP, 3072, 2);
            if (y.L()) {
                y.T();
            }
            pVar2 = pVar3;
        } else {
            oVarP.z();
        }
        final y4.p captured = pVar2;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: td.i
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return j.r(captured, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 q(float f10, float f11, m5.a aVar, float f12, float f13, h5.d dVar, x0.o oVar, int i10) {
        t.e(dVar, "$this$Column");
        if (y.L()) {
            y.U(1494254963, i10, -1, "md.obsidian.entrypoints.ui.compose.glance.ExpandedIconWidgetLinesView.<anonymous> (BaseQuickActionWidgetView.kt:90)");
        }
        y4.p.a aVar2 = y4.p.f23596a;
        y4.p pVarB = a5.p.b(y4.c.a(h5.s.f(aVar2, f3.i.m(0.8f * f10), f11), aVar), f12);
        p pVar = p.f19647a;
        h5.b.a(pVarB, null, pVar.e(), oVar, 384, 2);
        h5.t.a(h5.s.d(aVar2, f13), oVar, 0, 0);
        h5.b.a(a5.p.b(y4.c.a(h5.s.f(aVar2, f3.i.m(0.6f * f10), f11), aVar), f12), null, pVar.d(), oVar, 384, 2);
        h5.t.a(h5.s.d(aVar2, f13), oVar, 0, 0);
        h5.b.a(a5.p.b(y4.c.a(h5.s.f(aVar2, f3.i.m(f10 * 0.7f), f11), aVar), f12), null, pVar.f(), oVar, 384, 2);
        if (y.L()) {
            y.T();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 r(y4.p pVar, int i10, int i11, x0.o oVar, int i12) {
        p(pVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }

    private static final void s(final kd.b bVar, final y4.p pVar, x0.o oVar, final int i10, final int i11) {
        final y4.p effective = (i11 & 2) != 0 ? y4.p.f23596a : pVar;
        int i12;
        x0.o oVarP = oVar.p(-955975011);
        if ((i10 & 6) == 0) {
            i12 = (((i10 & 8) == 0 ? oVarP.U(bVar) : oVarP.l(bVar)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= oVarP.U(effective) ? 32 : 16;
        }
        if (oVarP.C((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                /* default resolved at entry */
            }
            if (y.L()) {
                y.U(-955975011, i12, -1, "md.obsidian.entrypoints.ui.compose.glance.ExpandedIconWidgetView (BaseQuickActionWidgetView.kt:57)");
            }
            h5.c.a(h5.s.b(effective), 0, h5.a.f11544c.d(), f1.g.e(970007527, true, new l9.q() { // from class: td.e
                @Override // l9.q
                public final Object l(Object obj, Object obj2, Object obj3) {
                    return j.t(bVar, (h5.d) obj, (x0.o) obj2, ((Integer) obj3).intValue());
                }
            }, oVarP, 54), oVarP, 3072, 2);
            if (y.L()) {
                y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: td.f
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return j.v(bVar, effective, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 t(final kd.b bVar, h5.d dVar, x0.o oVar, int i10) {
        t.e(dVar, "$this$Column");
        if (y.L()) {
            y.U(970007527, i10, -1, "md.obsidian.entrypoints.ui.compose.glance.ExpandedIconWidgetView.<anonymous> (BaseQuickActionWidgetView.kt:59)");
        }
        String string = ((Context) oVar.A(y4.h.b())).getString(md.a.b(bVar));
        t.d(string, "getString(...)");
        l5.h.a(string, null, new l5.i(y4.s.f23599a.a(oVar, y4.s.f23600b).a(), null, l5.d.c(l5.d.f13800b.b()), null, null, null, null, 122, null), 0, oVar, 0, 10);
        if (f3.i.l(f3.l.g(((f3.l) oVar.A(y4.h.d())).k()), f3.i.m(Uuid.SIZE_BITS)) >= 0) {
            oVar.V(954515728);
            p(null, oVar, 0, 1);
        } else {
            oVar.V(952020507);
        }
        oVar.K();
        y4.p.a aVar = y4.p.f23596a;
        h5.t.a(dVar.a(aVar), oVar, 0, 0);
        h5.p.a(h5.n.b(h5.s.c(aVar), f3.i.m(5)), h5.a.f11544c.c(), 0, f1.g.e(815950339, true, new l9.q() { // from class: td.g
            @Override // l9.q
            public final Object l(Object obj, Object obj2, Object obj3) {
                return j.u(bVar, (h5.q) obj, (x0.o) obj2, ((Integer) obj3).intValue());
            }
        }, oVar, 54), oVar, 3072, 4);
        if (y.L()) {
            y.T();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 u(kd.b bVar, h5.q qVar, x0.o oVar, int i10) {
        t.e(qVar, "$this$Row");
        if (y.L()) {
            y.U(815950339, i10, -1, "md.obsidian.entrypoints.ui.compose.glance.ExpandedIconWidgetView.<anonymous>.<anonymous> (BaseQuickActionWidgetView.kt:73)");
        }
        n(bVar, h5.s.e(y4.p.f23596a, f3.i.m(24)), oVar, 0, 0);
        if (y.L()) {
            y.T();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 v(kd.b bVar, y4.p pVar, int i10, int i11, x0.o oVar, int i12) {
        s(bVar, pVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }
}
