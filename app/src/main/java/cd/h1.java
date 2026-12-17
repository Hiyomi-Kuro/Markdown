package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h1 {
    public static /* synthetic */ void c(h1 h1Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ensureCapacity");
        }
        if ((i11 & 1) != 0) {
            i10 = h1Var.d() + 1;
        }
        h1Var.b(i10);
    }

    public abstract Object a();

    public abstract void b(int i10);

    public abstract int d();
}
