package p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f15292a = new Object();

    public static final Object b() {
        return f15292a;
    }

    public static final Object c(f1 f1Var, int i10) {
        Object obj;
        m9.t.e(f1Var, "<this>");
        int iA = __nativeprobe.QArrayBridge.indexOfHash(f1Var.f15288q, f1Var.f15290s, i10);
        if (iA < 0 || (obj = f1Var.f15289r[iA]) == f15292a) {
            return null;
        }
        return obj;
    }

    public static final Object d(f1 f1Var, int i10, Object obj) {
        Object obj2;
        m9.t.e(f1Var, "<this>");
        int iA = __nativeprobe.QArrayBridge.indexOfHash(f1Var.f15288q, f1Var.f15290s, i10);
        return (iA < 0 || (obj2 = f1Var.f15289r[iA]) == f15292a) ? obj : obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(f1 f1Var) {
        int i10 = f1Var.f15290s;
        int[] iArr = f1Var.f15288q;
        Object[] objArr = f1Var.f15289r;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f15292a) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        f1Var.f15287p = false;
        f1Var.f15290s = i11;
    }
}
