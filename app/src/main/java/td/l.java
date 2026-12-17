package td;

import x0.g4;
import x0.l3;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l {
    public static final void b(final y4.p pVar, x0.o oVar, final int i10, final int i11) {
        int i12;
        x0.o oVarP = oVar.p(-1253076438);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (oVarP.U(pVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        y4.p resolved = pVar;
        if (oVarP.C((i12 & 3) != 2, i12 & 1)) {
            if (i13 != 0) {
                resolved = y4.p.f23596a;
            }
            if (y.L()) {
                y.U(-1253076438, i12, -1, "md.obsidian.entrypoints.ui.compose.glance.BlankWidgetView (BlankWidgetView.kt:18)");
            }
            c5.a.a(resolved, null, null, 0.0f, s.f19651a.c(), oVarP, (i12 & 14) | 24576, 14);
            if (y.L()) {
                y.T();
            }
        } else {
            oVarP.z();
        }
        final y4.p captured = resolved;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: td.k
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return l.c(captured, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 c(y4.p pVar, int i10, int i11, x0.o oVar, int i12) {
        b(pVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }
}
