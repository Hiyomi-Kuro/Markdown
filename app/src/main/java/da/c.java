package da;

import ca.g1;
import java.util.Map;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface c {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public static gb.c a(c cVar) {
            ca.e eVarL = ob.e.l(cVar);
            if (eVarL != null) {
                if (ac.l.m(eVarL)) {
                    eVarL = null;
                }
                if (eVarL != null) {
                    return ob.e.k(eVarL);
                }
            }
            return null;
        }
    }

    Map a();

    gb.c e();

    r0 getType();

    g1 n();
}
