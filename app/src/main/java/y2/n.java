package y2;

import t2.v2;
import t2.w2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final long a(long j10, long j11) {
        int iJ;
        int iL = v2.l(j10);
        int iK = v2.k(j10);
        if (v2.p(j11, j10)) {
            if (v2.d(j11, j10)) {
                iL = v2.l(j11);
                iK = iL;
            } else {
                if (v2.d(j10, j11)) {
                    iJ = v2.j(j11);
                    iK -= iJ;
                } else if (v2.e(j11, iL)) {
                    iL = v2.l(j11);
                    iJ = v2.j(j11);
                    iK -= iJ;
                } else {
                    iK = v2.l(j11);
                }
            }
        } else if (iK > v2.l(j11)) {
            iL -= v2.j(j11);
            iJ = v2.j(j11);
            iK -= iJ;
        }
        return w2.b(iL, iK);
    }
}
