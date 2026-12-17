package e2;

import d2.c0;
import java.util.Arrays;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f9536b = new long[2];

    private final long[] i(int i10) {
        long[] jArr = this.f9536b;
        long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i10, jArr.length * 2));
        t.d(jArrCopyOf, "copyOf(...)");
        this.f9536b = jArrCopyOf;
        return jArrCopyOf;
    }

    public final boolean a(long j10) {
        if (c(j10)) {
            return false;
        }
        j(this.f9535a, j10);
        return true;
    }

    public final void b() {
        this.f9535a = 0;
    }

    public final boolean c(long j10) {
        int i10 = this.f9535a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f9536b[i11] == j10) {
                return true;
            }
        }
        return false;
    }

    public final long d(int i10) {
        return c0.a(this.f9536b[i10]);
    }

    public final int e() {
        return this.f9535a;
    }

    public final boolean f() {
        return this.f9535a == 0;
    }

    public final boolean g(long j10) {
        int i10 = this.f9535a;
        int i11 = 0;
        while (i11 < i10) {
            if (j10 == this.f9536b[i11]) {
                int i12 = this.f9535a - 1;
                while (i11 < i12) {
                    long[] jArr = this.f9536b;
                    int i13 = i11 + 1;
                    jArr[i11] = jArr[i13];
                    i11 = i13;
                }
                this.f9535a--;
                return true;
            }
            i11++;
        }
        return false;
    }

    public final boolean h(int i10) {
        int i11 = this.f9535a;
        if (i10 >= i11) {
            return false;
        }
        int i12 = i11 - 1;
        while (i10 < i12) {
            long[] jArr = this.f9536b;
            int i13 = i10 + 1;
            jArr[i10] = jArr[i13];
            i10 = i13;
        }
        this.f9535a--;
        return true;
    }

    public final void j(int i10, long j10) {
        long[] jArrI = this.f9536b;
        if (i10 >= jArrI.length) {
            jArrI = i(i10 + 1);
        }
        jArrI[i10] = j10;
        if (i10 >= this.f9535a) {
            this.f9535a = i10 + 1;
        }
    }
}
