package yb;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c1 extends l2 implements cc.k, cc.l {
    public c1() {
        super(null);
    }

    public abstract c1 a1(boolean z10);

    public abstract c1 b1(q1 q1Var);

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            sb2.append("[").append(jb.n.O(jb.n.f12997k, (da.c) it.next(), null, 2, null)).append("] ");
        }
        sb2.append(T0());
        if (!R0().isEmpty()) {
            try {
                z8.f0.h0(R0(), sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "<", (124 & 8) == 0 ? ">" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
            } catch (java.io.IOException failure) {
                throw c1.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }
        if (U0()) {
            sb2.append("?");
        }
        return sb2.toString();
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException __nativeRethrow$R967(Throwable failure) throws E {
        throw (E) failure;
    }
}
