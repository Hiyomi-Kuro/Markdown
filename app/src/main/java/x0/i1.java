package x0;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f22635a = new int[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22636b;

    private final int[] i() {
        int[] iArr = this.f22635a;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
        m9.t.d(iArrCopyOf, "copyOf(...)");
        this.f22635a = iArrCopyOf;
        return iArrCopyOf;
    }

    public final void a() {
        this.f22636b = 0;
    }

    public final int b(int i10) {
        int[] iArr = this.f22635a;
        int iMin = Math.min(iArr.length, this.f22636b);
        for (int i11 = 0; i11 < iMin; i11++) {
            if (iArr[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public final int c() {
        return this.f22635a[this.f22636b - 1];
    }

    public final int d(int i10) {
        return this.f22635a[i10];
    }

    public final int e() {
        return this.f22635a[this.f22636b - 2];
    }

    public final int f(int i10) {
        int i11 = this.f22636b - 1;
        return i11 >= 0 ? this.f22635a[i11] : i10;
    }

    public final int g() {
        int[] iArr = this.f22635a;
        int i10 = this.f22636b - 1;
        this.f22636b = i10;
        return iArr[i10];
    }

    public final void h(int i10) {
        int[] iArrI = this.f22635a;
        if (this.f22636b >= iArrI.length) {
            iArrI = i();
        }
        int i11 = this.f22636b;
        this.f22636b = i11 + 1;
        iArrI[i11] = i10;
    }
}
