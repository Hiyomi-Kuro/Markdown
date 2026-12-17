package p;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends s {
    public h0(int i10) {
        super(i10, null);
    }

    public final boolean d(long j10) {
        g(this.f15381b + 1);
        long[] jArr = this.f15380a;
        int i10 = this.f15381b;
        jArr[i10] = j10;
        this.f15381b = i10 + 1;
        return true;
    }

    public final boolean e(int i10, long[] jArr) {
        m9.t.e(jArr, "elements");
        if (i10 < 0 || i10 > this.f15381b) {
            q.d.c("");
        }
        if (jArr.length == 0) {
            return false;
        }
        g(this.f15381b + jArr.length);
        long[] jArr2 = this.f15380a;
        int i11 = this.f15381b;
        if (i10 != i11) {
            z8.n.j(jArr2, jArr2, jArr.length + i10, i10, i11);
        }
        z8.n.n(jArr, jArr2, i10, 0, 0, 12, null);
        this.f15381b += jArr.length;
        return true;
    }

    public final void f() {
        this.f15381b = 0;
    }

    public final void g(int i10) {
        long[] jArr = this.f15380a;
        if (jArr.length < i10) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i10, (jArr.length * 3) / 2));
            m9.t.d(jArrCopyOf, "copyOf(...)");
            this.f15380a = jArrCopyOf;
        }
    }

    public final long h(int i10) {
        if (i10 < 0 || i10 >= this.f15381b) {
            q.d.c("Index must be between 0 and size");
        }
        long[] jArr = this.f15380a;
        long j10 = jArr[i10];
        int i11 = this.f15381b;
        if (i10 != i11 - 1) {
            z8.n.j(jArr, jArr, i10, i10 + 1, i11);
        }
        this.f15381b--;
        return j10;
    }

    public final void i(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f15381b) || i11 < 0 || i11 > i12) {
            q.d.c("Index must be between 0 and size");
        }
        if (i11 < i10) {
            q.d.a("The end index must be < start index");
        }
        if (i11 != i10) {
            int i13 = this.f15381b;
            if (i11 < i13) {
                long[] jArr = this.f15380a;
                z8.n.j(jArr, jArr, i10, i11, i13);
            }
            this.f15381b -= i11 - i10;
        }
    }

    public /* synthetic */ h0(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? 16 : i10);
    }
}
