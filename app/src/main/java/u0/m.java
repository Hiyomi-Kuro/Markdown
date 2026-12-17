package u0;

import java.util.Spliterator;
import kotlin.uuid.Uuid;
import r1.o1;
import t0.k3;
import t2.__NativeAlias_x2_2a5bd0;
import x0.g4;
import x0.h3;
import x0.l3;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final void b(final long j10, final __NativeAlias_x2_2a5bd0 x2Var, final l9.p pVar, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(-684938728);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.j(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.U(x2Var) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= oVarP.l(pVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if (oVarP.C((i11 & 147) != 146, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(-684938728, i11, -1, "androidx.compose.material3.internal.ProvideContentColorTextStyle (ProvideContentColorTextStyle.kt:38)");
            }
            x0.j0.d(new h3[]{t0.__NativeAlias_s_f503cc.a().d(o1.g(j10)), k3.i().d(((__NativeAlias_x2_2a5bd0) oVarP.A(k3.i())).I(x2Var))}, pVar, oVarP, h3.f22623i | ((i11 >> 3) & 112));
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: u0.l
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return m.c(j10, x2Var, pVar, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 c(long j10, __NativeAlias_x2_2a5bd0 x2Var, l9.p pVar, int i10, x0.o oVar, int i11) {
        b(j10, x2Var, pVar, oVar, l3.a(i10 | 1));
        return n0.f23721a;
    }
}
