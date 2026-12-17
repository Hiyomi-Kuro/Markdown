package j2;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i1 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(p.k0 k0Var, Map map) {
        if (k0Var == null || k0Var.f() != map.size()) {
            return false;
        }
        Object[] objArr = k0Var.f15376b;
        int[] iArr = k0Var.f15377c;
        long[] jArr = k0Var.f15375a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        loop0: while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = objArr[i13];
                        int i14 = iArr[i13];
                        Integer num = (Integer) map.get((h2.a) obj);
                        if (num == null || num.intValue() != i14) {
                            break loop0;
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return true;
                }
            }
            if (i10 == length) {
                return true;
            }
            i10++;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1.n.c d(k kVar, int i10, int i11) {
        k1.n.c cVarZ1 = kVar.B().z1();
        if (cVarZ1 == null || (cVarZ1.y1() & i10) == 0) {
            return null;
        }
        while (cVarZ1 != null) {
            int iD1 = cVarZ1.D1();
            if ((iD1 & i11) != 0) {
                return null;
            }
            if ((iD1 & i10) != 0) {
                return cVarZ1;
            }
            cVarZ1 = cVarZ1.z1();
        }
        return null;
    }
}
