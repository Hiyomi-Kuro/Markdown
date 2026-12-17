package p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15311f;

    public /* synthetic */ i0(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? 6 : i10);
    }

    private final int i(long j10) {
        int iA = r.a(j10) * (-862048943);
        int i10 = iA ^ (iA << 16);
        int i11 = i10 >>> 7;
        int i12 = i10 & 127;
        int i13 = this.f15386d;
        int i14 = i11 & i13;
        int i15 = 0;
        while (true) {
            long[] jArr = this.f15383a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j11 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j12 = i12;
            int i18 = i15;
            long j13 = j11 ^ (j12 * 72340172838076673L);
            for (long j14 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L); j14 != 0; j14 &= j14 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j14) >> 3) + i14) & i13;
                if (this.f15384b[iNumberOfTrailingZeros] == j10) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j11) << 6) & j11 & (-9187201950435737472L)) != 0) {
                int iJ = j(i11);
                if (this.f15311f == 0 && ((this.f15383a[iJ >> 3] >> ((iJ & 7) << 3)) & 255) != 254) {
                    f();
                    iJ = j(i11);
                }
                this.f15387e++;
                int i19 = this.f15311f;
                long[] jArr2 = this.f15383a;
                int i20 = iJ >> 3;
                long j15 = jArr2[i20];
                int i21 = (iJ & 7) << 3;
                this.f15311f = i19 - (((j15 >> i21) & 255) == 128 ? 1 : 0);
                int i22 = this.f15386d;
                long j16 = ((~(255 << i21)) & j15) | (j12 << i21);
                jArr2[i20] = j16;
                jArr2[(((iJ - 7) & i22) + (i22 & 7)) >> 3] = j16;
                return iJ;
            }
            i15 = i18 + 8;
            i14 = (i14 + i15) & i13;
        }
    }

    private final int j(int i10) {
        int i11 = this.f15386d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f15383a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j10 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j11 = j10 & ((~j10) << 7) & (-9187201950435737472L);
            if (j11 != 0) {
                return (i12 + (Long.numberOfTrailingZeros(j11) >> 3)) & i11;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
    }

    private final void k() {
        this.f15311f = z0.a(c()) - this.f15387e;
    }

    private final void l(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = z0.f15429a;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            z8.n.u(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f15383a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        k();
    }

    private final void m(int i10) {
        int iMax = i10 > 0 ? Math.max(7, z0.d(i10)) : 0;
        this.f15386d = iMax;
        l(iMax);
        this.f15384b = new long[iMax];
        this.f15385c = new Object[iMax];
    }

    public final void f() {
        if (this.f15386d <= 8 || Long.compare(y8.h0.f(y8.h0.f(this.f15387e) * 32) ^ Long.MIN_VALUE, y8.h0.f(y8.h0.f(this.f15386d) * 25) ^ Long.MIN_VALUE) > 0) {
            p(z0.c(this.f15386d));
        } else {
            h();
        }
    }

    public final void g() {
        this.f15387e = 0;
        long[] jArr = this.f15383a;
        if (jArr != z0.f15429a) {
            z8.n.u(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f15383a;
            int i10 = this.f15386d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        z8.n.s(this.f15385c, null, 0, this.f15386d);
        k();
    }

    public final void h() {
        long[] jArr = this.f15383a;
        int i10 = this.f15386d;
        long[] jArr2 = this.f15384b;
        Object[] objArr = this.f15385c;
        int i11 = (i10 + 7) >> 3;
        for (int i12 = 0; i12 < i11; i12++) {
            long j10 = jArr[i12] & (-9187201950435737472L);
            jArr[i12] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
        }
        int iU = z8.n.U(jArr);
        int i13 = iU - 1;
        long j11 = 72057594037927935L;
        jArr[i13] = (jArr[i13] & 72057594037927935L) | (-72057594037927936L);
        jArr[iU] = jArr[0];
        int i14 = 0;
        while (i14 != i10) {
            int i15 = i14 >> 3;
            int i16 = (i14 & 7) << 3;
            long j12 = (jArr[i15] >> i16) & 255;
            if (j12 != 128 && j12 == 254) {
                int iA = r.a(jArr2[i14]) * (-862048943);
                int i17 = iA ^ (iA << 16);
                int i18 = i17 >>> 7;
                int iJ = j(i18);
                int i19 = i18 & i10;
                if (((iJ - i19) & i10) / 8 == ((i14 - i19) & i10) / 8) {
                    jArr[i15] = (((long) (i17 & 127)) << i16) | ((~(255 << i16)) & jArr[i15]);
                    jArr[z8.n.U(jArr)] = (jArr[0] & j11) | Long.MIN_VALUE;
                    i14++;
                } else {
                    int i20 = iJ >> 3;
                    long j13 = jArr[i20];
                    int i21 = (iJ & 7) << 3;
                    if (((j13 >> i21) & 255) == 128) {
                        jArr[i20] = (((long) (i17 & 127)) << i21) | (j13 & (~(255 << i21)));
                        jArr[i15] = (jArr[i15] & (~(255 << i16))) | (128 << i16);
                        jArr2[iJ] = jArr2[i14];
                        jArr2[i14] = 0;
                        objArr[iJ] = objArr[i14];
                        objArr[i14] = null;
                    } else {
                        jArr[i20] = (((long) (i17 & 127)) << i21) | (j13 & (~(255 << i21)));
                        long j14 = jArr2[iJ];
                        jArr2[iJ] = jArr2[i14];
                        jArr2[i14] = j14;
                        Object obj = objArr[iJ];
                        objArr[iJ] = objArr[i14];
                        objArr[i14] = obj;
                        i14--;
                    }
                    jArr[z8.n.U(jArr)] = (jArr[0] & j11) | Long.MIN_VALUE;
                    i14++;
                    j11 = j11;
                }
            } else {
                i14++;
            }
        }
        k();
    }

    public final Object n(long j10) {
        int iNumberOfTrailingZeros;
        int iA = r.a(j10) * (-862048943);
        int i10 = iA ^ (iA << 16);
        int i11 = i10 & 127;
        int i12 = this.f15386d;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f15383a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j11 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j12 = (((long) i11) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i13) & i12;
                if (this.f15384b[iNumberOfTrailingZeros] == j10) {
                    break loop0;
                }
            }
            if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return o(iNumberOfTrailingZeros);
        }
        return null;
    }

    public final Object o(int i10) {
        this.f15387e--;
        long[] jArr = this.f15383a;
        int i11 = this.f15386d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        Object[] objArr = this.f15385c;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    public final void p(int i10) {
        i0 i0Var = this;
        long[] jArr = i0Var.f15383a;
        long[] jArr2 = i0Var.f15384b;
        Object[] objArr = i0Var.f15385c;
        int i11 = i0Var.f15386d;
        m(i10);
        long[] jArr3 = i0Var.f15383a;
        long[] jArr4 = i0Var.f15384b;
        Object[] objArr2 = i0Var.f15385c;
        int i12 = i0Var.f15386d;
        int i13 = 0;
        while (i13 < i11) {
            if (((jArr[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                long j10 = jArr2[i13];
                int iA = r.a(j10) * (-862048943);
                int i14 = iA ^ (iA << 16);
                int iJ = i0Var.j(i14 >>> 7);
                long j11 = i14 & 127;
                int i15 = iJ >> 3;
                int i16 = (iJ & 7) << 3;
                long j12 = (jArr3[i15] & (~(255 << i16))) | (j11 << i16);
                jArr3[i15] = j12;
                jArr3[(((iJ - 7) & i12) + (i12 & 7)) >> 3] = j12;
                jArr4[iJ] = j10;
                objArr2[iJ] = objArr[i13];
            }
            i13++;
            i0Var = this;
            jArr = jArr;
        }
    }

    public final void q(long j10, Object obj) {
        int i10 = i(j10);
        this.f15384b[i10] = j10;
        this.f15385c[i10] = obj;
    }

    public i0(int i10) {
        super(null);
        if (!(i10 >= 0)) {
            q.d.a("Capacity must be a positive value.");
        }
        m(z0.e(i10));
    }
}
