package h1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f11423b = r.b(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f11424c = new int[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f11425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11426e;

    public o() {
        int[] iArr = new int[16];
        int i10 = 0;
        while (i10 < 16) {
            int i11 = i10 + 1;
            iArr[i10] = i11;
            i10 = i11;
        }
        this.f11425d = iArr;
    }

    private final int b() {
        int length = this.f11425d.length;
        if (this.f11426e >= length) {
            int i10 = length * 2;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i11 + 1;
                iArr[i11] = i12;
                i11 = i12;
            }
            z8.n.m(this.f11425d, iArr, 0, 0, 0, 14, null);
            this.f11425d = iArr;
        }
        int i13 = this.f11426e;
        this.f11426e = this.f11425d[i13];
        return i13;
    }

    private final void c(int i10) {
        int length = this.f11423b.length;
        if (i10 <= length) {
            return;
        }
        int i11 = length * 2;
        long[] jArrB = r.b(i11);
        int[] iArr = new int[i11];
        z8.n.n(this.f11423b, jArrB, 0, 0, 0, 12, null);
        z8.n.m(this.f11424c, iArr, 0, 0, 0, 14, null);
        this.f11423b = jArrB;
        this.f11424c = iArr;
    }

    private final void d(int i10) {
        this.f11425d[i10] = this.f11426e;
        this.f11426e = i10;
    }

    private final void g(int i10) {
        long[] jArr = this.f11423b;
        int i11 = this.f11422a >> 1;
        while (i10 < i11) {
            int i12 = (i10 + 1) << 1;
            int i13 = i12 - 1;
            if (i12 >= this.f11422a || m9.t.h(jArr[i12], jArr[i13]) >= 0) {
                if (m9.t.h(jArr[i13], jArr[i10]) >= 0) {
                    return;
                }
                i(i13, i10);
                i10 = i13;
            } else {
                if (m9.t.h(jArr[i12], jArr[i10]) >= 0) {
                    return;
                }
                i(i12, i10);
                i10 = i12;
            }
        }
    }

    private final void h(int i10) {
        long[] jArr = this.f11423b;
        long j10 = jArr[i10];
        while (i10 > 0) {
            int i11 = ((i10 + 1) >> 1) - 1;
            if (m9.t.h(jArr[i11], j10) <= 0) {
                return;
            }
            i(i11, i10);
            i10 = i11;
        }
    }

    private final void i(int i10, int i11) {
        long[] jArr = this.f11423b;
        int[] iArr = this.f11424c;
        int[] iArr2 = this.f11425d;
        long j10 = jArr[i10];
        jArr[i10] = jArr[i11];
        jArr[i11] = j10;
        int i12 = iArr[i10];
        int i13 = iArr[i11];
        iArr[i10] = i13;
        iArr[i11] = i12;
        iArr2[i13] = i10;
        iArr2[i12] = i11;
    }

    public final int a(long j10) {
        c(this.f11422a + 1);
        int i10 = this.f11422a;
        this.f11422a = i10 + 1;
        int iB = b();
        this.f11423b[i10] = j10;
        this.f11424c[i10] = iB;
        this.f11425d[iB] = i10;
        h(i10);
        return iB;
    }

    public final long e(long j10) {
        return this.f11422a > 0 ? this.f11423b[0] : j10;
    }

    public final void f(int i10) {
        int i11 = this.f11425d[i10];
        i(i11, this.f11422a - 1);
        this.f11422a--;
        h(i11);
        g(i11);
        d(i10);
    }
}
