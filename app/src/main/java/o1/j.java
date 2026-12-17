package o1;

import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import k1.n;
import r1.q3;
import r1.v3;
import r1.x2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final n a(n nVar, float f10, v3 v3Var, boolean z10, long j10, long j11) {
        return (f3.i.l(f10, f3.i.m((float) 0)) > 0 || z10) ? nVar.e(new ShadowGraphicsLayerElement(f10, v3Var, z10, j10, j11, null)) : nVar;
    }

    public static /* synthetic */ n b(n nVar, float f10, v3 v3Var, boolean z10, long j10, long j11, int i10, Object obj) {
        boolean z11;
        v3 v3VarA = (i10 & 2) != 0 ? q3.a() : v3Var;
        if ((i10 & 4) != 0) {
            z11 = false;
            if (f3.i.l(f10, f3.i.m(0)) > 0) {
                z11 = true;
            }
        } else {
            z11 = z10;
        }
        return a(nVar, f10, v3VarA, z11, (i10 & 8) != 0 ? x2.a() : j10, (i10 & 16) != 0 ? x2.a() : j11);
    }
}
