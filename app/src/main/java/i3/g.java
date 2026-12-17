package i3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f11870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11871b;

    g(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f11870a = new Object[i10];
    }

    @Override // i3.f
    public boolean a(Object obj) {
        int i10 = this.f11871b;
        Object[] objArr = this.f11870a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = obj;
        this.f11871b = i10 + 1;
        return true;
    }

    @Override // i3.f
    public Object b() {
        int i10 = this.f11871b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f11870a;
        Object obj = objArr[i11];
        objArr[i11] = null;
        this.f11871b = i10 - 1;
        return obj;
    }

    @Override // i3.f
    public void c(Object[] objArr, int i10) {
        if (i10 > objArr.length) {
            i10 = objArr.length;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            int i12 = this.f11871b;
            Object[] objArr2 = this.f11870a;
            if (i12 < objArr2.length) {
                objArr2[i12] = obj;
                this.f11871b = i12 + 1;
            }
        }
    }
}
