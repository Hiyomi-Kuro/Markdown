package h5;

import android.content.res.Resources;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final y4.p b(y4.p pVar, float f10) {
        l lVarF = f(f10);
        return pVar.d(new o(null, lVarF, lVarF, null, lVarF, lVarF, 9, null));
    }

    public static final y4.p c(y4.p pVar, float f10, float f11) {
        return pVar.d(new o(null, f(f10), f(f11), null, f(f10), f(f11), 9, null));
    }

    public static /* synthetic */ y4.p d(y4.p pVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = f3.i.m(0);
        }
        if ((i10 & 2) != 0) {
            f11 = f3.i.m(0);
        }
        return c(pVar, f10, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(List list, Resources resources) {
        float fM = f3.i.m(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fM = f3.i.m(fM + f3.i.m(resources.getDimension(((Number) it.next()).intValue()) / resources.getDisplayMetrics().density));
        }
        return fM;
    }

    private static final l f(float f10) {
        return new l(f10, null, 2, null);
    }
}
