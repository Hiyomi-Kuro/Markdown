package va;

import ca.l1;
import m9.t;
import yb.h2;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final a a(h2 h2Var, boolean z10, boolean z11, l1 l1Var) {
        t.e(h2Var, "<this>");
        return new a(h2Var, null, z11, z10, l1Var != null ? x0.c(l1Var) : null, null, 34, null);
    }

    public static /* synthetic */ a b(h2 h2Var, boolean z10, boolean z11, l1 l1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            l1Var = null;
        }
        return a(h2Var, z10, z11, l1Var);
    }
}
