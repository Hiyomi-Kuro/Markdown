package p;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends k {
    public e0(int i10) {
        super(i10, null);
    }

    public final void h(int i10, int i11) {
        if (i10 < 0 || i10 > this.f15315b) {
            q.d.c("Index must be between 0 and size");
        }
        l(this.f15315b + 1);
        int[] iArr = this.f15314a;
        int i12 = this.f15315b;
        if (i10 != i12) {
            z8.n.i(iArr, iArr, i10 + 1, i10, i12);
        }
        iArr[i10] = i11;
        this.f15315b++;
    }

    public final boolean i(int i10) {
        l(this.f15315b + 1);
        int[] iArr = this.f15314a;
        int i11 = this.f15315b;
        iArr[i11] = i10;
        this.f15315b = i11 + 1;
        return true;
    }

    public final boolean j(int i10, int[] iArr) {
        m9.t.e(iArr, "elements");
        if (i10 < 0 || i10 > this.f15315b) {
            q.d.c("");
        }
        if (iArr.length == 0) {
            return false;
        }
        l(this.f15315b + iArr.length);
        int[] iArr2 = this.f15314a;
        int i11 = this.f15315b;
        if (i10 != i11) {
            z8.n.i(iArr2, iArr2, iArr.length + i10, i10, i11);
        }
        z8.n.m(iArr, iArr2, i10, 0, 0, 12, null);
        this.f15315b += iArr.length;
        return true;
    }

    public final void k() {
        this.f15315b = 0;
    }

    public final void l(int i10) {
        int[] iArr = this.f15314a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i10, (iArr.length * 3) / 2));
            m9.t.d(iArrCopyOf, "copyOf(...)");
            this.f15314a = iArrCopyOf;
        }
    }

    public final int m(int i10) {
        if (i10 < 0 || i10 >= this.f15315b) {
            q.d.c("Index must be between 0 and size");
        }
        int[] iArr = this.f15314a;
        int i11 = iArr[i10];
        int i12 = this.f15315b;
        if (i10 != i12 - 1) {
            z8.n.i(iArr, iArr, i10, i10 + 1, i12);
        }
        this.f15315b--;
        return i11;
    }

    public final void n(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f15315b) || i11 < 0 || i11 > i12) {
            q.d.c("Index must be between 0 and size");
        }
        if (i11 < i10) {
            q.d.a("The end index must be < start index");
        }
        if (i11 != i10) {
            int i13 = this.f15315b;
            if (i11 < i13) {
                int[] iArr = this.f15314a;
                z8.n.i(iArr, iArr, i10, i11, i13);
            }
            this.f15315b -= i11 - i10;
        }
    }

    public final int o(int i10, int i11) {
        if (i10 < 0 || i10 >= this.f15315b) {
            q.d.c("Index must be between 0 and size");
        }
        int[] iArr = this.f15314a;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    public final void p() {
        int i10 = this.f15315b;
        if (i10 == 0) {
            return;
        }
        z8.n.A(this.f15314a, 0, i10);
    }

    public /* synthetic */ e0(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? 16 : i10);
    }
}
