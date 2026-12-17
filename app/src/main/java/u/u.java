package u;

import x0.g4;
import x0.l3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    public static final void b(final k1.n nVar, final l9.l lVar, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(-932836462);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.U(nVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.l(lVar) ? 32 : 16;
        }
        if (oVarP.C((i11 & 19) != 18, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(-932836462, i11, -1, "androidx.compose.foundation.Canvas (Canvas.kt:40)");
            }
            z.d1.a(androidx.compose.ui.draw.b.b(nVar, lVar), oVarP, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: u.t
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return u.c(nVar, lVar, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 c(k1.n nVar, l9.l lVar, int i10, x0.o oVar, int i11) {
        b(nVar, lVar, oVar, l3.a(i10 | 1));
        return y8.n0.f23721a;
    }
}
