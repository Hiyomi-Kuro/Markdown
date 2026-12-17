package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface p1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public static /* synthetic */ q1 a(p1 p1Var, da.h hVar, u1 u1Var, ca.m mVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
            }
            if ((i10 & 2) != 0) {
                u1Var = null;
            }
            if ((i10 & 4) != 0) {
                mVar = null;
            }
            return p1Var.a(hVar, u1Var, mVar);
        }
    }

    q1 a(da.h hVar, u1 u1Var, ca.m mVar);
}
