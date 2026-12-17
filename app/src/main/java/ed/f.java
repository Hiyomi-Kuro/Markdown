package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z8.m f9819a = new z8.m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9820b;

    protected final void a(char[] cArr) {
        m9.t.e(cArr, "array");
        synchronized (this) {
            try {
                if (this.f9820b + cArr.length < d.a()) {
                    this.f9820b += cArr.length;
                    this.f9819a.addLast(cArr);
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final char[] b(int i10) {
        char[] cArr;
        synchronized (this) {
            cArr = (char[]) this.f9819a.z();
            if (cArr != null) {
                this.f9820b -= cArr.length;
            } else {
                cArr = null;
            }
        }
        return cArr == null ? new char[i10] : cArr;
    }
}
