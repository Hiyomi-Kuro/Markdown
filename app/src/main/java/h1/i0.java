package h1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f11401b = new int[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f1.y[] f11402c = new f1.y[16];

    private final int b(Object obj, int i10) {
        int i11 = this.f11400a - 1;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            int i14 = this.f11401b[i13];
            if (i14 < i10) {
                i12 = i13 + 1;
            } else {
                if (i14 <= i10) {
                    f1.y yVar = this.f11402c[i13];
                    return obj == (yVar != null ? yVar.get() : null) ? i13 : c(i13, obj, i10);
                }
                i11 = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    private final int c(int i10, Object obj, int i11) {
        int i12 = i10 - 1;
        while (true) {
            if (-1 >= i12 || this.f11401b[i12] != i11) {
                break;
            }
            f1.y yVar = this.f11402c[i12];
            if ((yVar != null ? yVar.get() : null) == obj) {
                return i12;
            }
            i12--;
        }
        int i13 = i10 + 1;
        int i14 = this.f11400a;
        while (i13 < i14) {
            if (this.f11401b[i13] != i11) {
                return -(i13 + 1);
            }
            f1.y yVar2 = this.f11402c[i13];
            if ((yVar2 != null ? yVar2.get() : null) == obj) {
                return i13;
            }
            i13++;
        }
        i13 = this.f11400a;
        return -(i13 + 1);
    }

    public final boolean a(Object obj) {
        int iB;
        int i10 = this.f11400a;
        int iA = f1.s.a(obj);
        if (i10 > 0) {
            iB = b(obj, iA);
            if (iB >= 0) {
                return false;
            }
        } else {
            iB = -1;
        }
        int i11 = -(iB + 1);
        f1.y[] yVarArr = this.f11402c;
        int length = yVarArr.length;
        if (i10 == length) {
            int i12 = length * 2;
            f1.y[] yVarArr2 = new f1.y[i12];
            int[] iArr = new int[i12];
            int i13 = i11 + 1;
            System.arraycopy(yVarArr, i11, yVarArr2, i13, i10 - i11);
            System.arraycopy(this.f11402c, 0, yVarArr2, 0, i11);
            z8.n.i(this.f11401b, iArr, i13, i11, i10);
            z8.n.m(this.f11401b, iArr, 0, 0, i11, 6, null);
            this.f11402c = yVarArr2;
            this.f11401b = iArr;
        } else {
            int i14 = i11 + 1;
            System.arraycopy(yVarArr, i11, yVarArr, i14, i10 - i11);
            int[] iArr2 = this.f11401b;
            z8.n.i(iArr2, iArr2, i14, i11, i10);
        }
        this.f11402c[i11] = new f1.y(obj);
        this.f11401b[i11] = iA;
        this.f11400a++;
        return true;
    }

    public final int[] d() {
        return this.f11401b;
    }

    public final int e() {
        return this.f11400a;
    }

    public final f1.y[] f() {
        return this.f11402c;
    }

    public final void g(int i10) {
        this.f11400a = i10;
    }
}
