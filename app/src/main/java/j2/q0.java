package j2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final k1.n.c b(k kVar) {
        int iA = __NativeAlias_j1_bf2635.a(4);
        int iA2 = __NativeAlias_j1_bf2635.a(2);
        k1.n.c cVarZ1 = kVar.B().z1();
        if (cVarZ1 == null || (cVarZ1.y1() & iA) == 0) {
            return null;
        }
        while (cVarZ1 != null && (cVarZ1.D1() & iA2) == 0) {
            if ((cVarZ1.D1() & iA) != 0) {
                return cVarZ1;
            }
            cVarZ1 = cVarZ1.z1();
        }
        return null;
    }
}
