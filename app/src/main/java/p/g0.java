package p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15291e;

    public g0(int i10) {
        super(null);
        if (!(i10 >= 0)) {
            q.d.a("Capacity must be a positive value.");
        }
        o(z0.e(i10));
    }

    private final int k(int i10) {
        int i11 = (-862048943) * i10;
        int i12 = i11 ^ (i11 << 16);
        int i13 = i12 >>> 7;
        int i14 = i12 & 127;
        int i15 = this.f15346c;
        int i16 = i13 & i15;
        int i17 = 0;
        while (true) {
            long[] jArr = this.f15344a;
            int i18 = i16 >> 3;
            int i19 = (i16 & 7) << 3;
            long j10 = ((jArr[i18 + 1] << (64 - i19)) & ((-i19) >> 63)) | (jArr[i18] >>> i19);
            long j11 = i14;
            int i20 = i17;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int iNumberOfTrailingZeros = (i16 + (Long.numberOfTrailingZeros(j13) >> 3)) & i15;
                if (this.f15345b[iNumberOfTrailingZeros] == i10) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int iL = l(i13);
                if (this.f15291e == 0 && ((this.f15344a[iL >> 3] >> ((iL & 7) << 3)) & 255) != 254) {
                    h();
                    iL = l(i13);
                }
                this.f15347d++;
                int i21 = this.f15291e;
                long[] jArr2 = this.f15344a;
                int i22 = iL >> 3;
                long j14 = jArr2[i22];
                int i23 = (iL & 7) << 3;
                this.f15291e = i21 - (((j14 >> i23) & 255) == 128 ? 1 : 0);
                int i24 = this.f15346c;
                long j15 = ((~(255 << i23)) & j14) | (j11 << i23);
                jArr2[i22] = j15;
                jArr2[(((iL - 7) & i24) + (i24 & 7)) >> 3] = j15;
                return iL;
            }
            i17 = i20 + 8;
            i16 = (i16 + i17) & i15;
        }
    }

    private final int l(int i10) {
        int i11 = this.f15346c;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f15344a;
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

    private final void m() {
        this.f15291e = z0.a(b()) - this.f15347d;
    }

    private final void n(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = z0.f15429a;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            z8.n.u(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f15344a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        m();
    }

    private final void o(int i10) {
        int iMax = i10 > 0 ? Math.max(7, z0.d(i10)) : 0;
        this.f15346c = iMax;
        n(iMax);
        this.f15345b = new int[iMax];
    }

    private final void t(int i10) {
        this.f15347d--;
        long[] jArr = this.f15344a;
        int i11 = this.f15346c;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
    }

    public final boolean g(int i10) {
        int i11 = this.f15347d;
        this.f15345b[k(i10)] = i10;
        return this.f15347d != i11;
    }

    public final void h() {
        if (this.f15346c <= 8 || Long.compare(y8.h0.f(y8.h0.f(this.f15347d) * 32) ^ Long.MIN_VALUE, y8.h0.f(y8.h0.f(this.f15346c) * 25) ^ Long.MIN_VALUE) > 0) {
            u(z0.c(this.f15346c));
        } else {
            j();
        }
    }

    public final void i() {
        this.f15347d = 0;
        long[] jArr = this.f15344a;
        if (jArr != z0.f15429a) {
            z8.n.u(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f15344a;
            int i10 = this.f15346c;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        m();
    }

    public final void j() {
        long[] jArr = this.f15344a;
        int i10 = this.f15346c;
        int[] iArr = this.f15345b;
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
                int i17 = iArr[i14] * (-862048943);
                int i18 = i17 ^ (i17 << 16);
                int i19 = i18 >>> 7;
                int iL = l(i19);
                int i20 = i19 & i10;
                if (((iL - i20) & i10) / 8 == ((i14 - i20) & i10) / 8) {
                    jArr[i15] = (((long) (i18 & 127)) << i16) | ((~(255 << i16)) & jArr[i15]);
                    jArr[z8.n.U(jArr)] = (jArr[0] & j11) | Long.MIN_VALUE;
                    i14++;
                } else {
                    int i21 = iL >> 3;
                    long j13 = jArr[i21];
                    int i22 = (iL & 7) << 3;
                    if (((j13 >> i22) & 255) == 128) {
                        jArr[i21] = (((long) (i18 & 127)) << i22) | (j13 & (~(255 << i22)));
                        jArr[i15] = (jArr[i15] & (~(255 << i16))) | (128 << i16);
                        iArr[iL] = iArr[i14];
                        iArr[i14] = 0;
                    } else {
                        jArr[i21] = (((long) (i18 & 127)) << i22) | (j13 & (~(255 << i22)));
                        int i23 = iArr[iL];
                        iArr[iL] = iArr[i14];
                        iArr[i14] = i23;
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
        m();
    }

    public final void p(int i10) {
        int iNumberOfTrailingZeros;
        int i11 = (-862048943) * i10;
        int i12 = i11 ^ (i11 << 16);
        int i13 = i12 & 127;
        int i14 = this.f15346c;
        int i15 = (i12 >>> 7) & i14;
        int i16 = 0;
        loop0: while (true) {
            long[] jArr = this.f15344a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            long j10 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j11 = (((long) i13) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i15) & i14;
                if (this.f15345b[iNumberOfTrailingZeros] == i10) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            } else {
                i16 += 8;
                i15 = (i15 + i16) & i14;
            }
        }
        if (iNumberOfTrailingZeros >= 0) {
            t(iNumberOfTrailingZeros);
        }
    }

    public final void q(o oVar) {
        m9.t.e(oVar, "elements");
        int[] iArr = oVar.f15345b;
        long[] jArr = oVar.f15344a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        p(iArr[(i10 << 3) + i12]);
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final boolean r(int i10) {
        int iNumberOfTrailingZeros;
        int i11 = (-862048943) * i10;
        int i12 = i11 ^ (i11 << 16);
        int i13 = i12 & 127;
        int i14 = this.f15346c;
        int i15 = (i12 >>> 7) & i14;
        int i16 = 0;
        loop0: while (true) {
            long[] jArr = this.f15344a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            long j10 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j11 = (((long) i13) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i15) & i14;
                if (this.f15345b[iNumberOfTrailingZeros] == i10) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i16 += 8;
            i15 = (i15 + i16) & i14;
        }
        boolean z10 = iNumberOfTrailingZeros >= 0;
        if (z10) {
            t(iNumberOfTrailingZeros);
        }
        return z10;
    }

    public final boolean s(o oVar) {
        m9.t.e(oVar, "elements");
        int i10 = this.f15347d;
        q(oVar);
        return i10 != this.f15347d;
    }

    public final void u(int i10) {
        long[] jArr = this.f15344a;
        int[] iArr = this.f15345b;
        int i11 = this.f15346c;
        o(i10);
        long[] jArr2 = this.f15344a;
        int[] iArr2 = this.f15345b;
        int i12 = this.f15346c;
        for (int i13 = 0; i13 < i11; i13++) {
            if (((jArr[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                int i14 = iArr[i13];
                int i15 = (-862048943) * i14;
                int i16 = i15 ^ (i15 << 16);
                int iL = l(i16 >>> 7);
                long j10 = i16 & 127;
                int i17 = iL >> 3;
                int i18 = (iL & 7) << 3;
                long j11 = (jArr2[i17] & (~(255 << i18))) | (j10 << i18);
                jArr2[i17] = j11;
                jArr2[(((iL - 7) & i12) + (i12 & 7)) >> 3] = j11;
                iArr2[iL] = i14;
            }
        }
    }

    public /* synthetic */ g0(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? 6 : i10);
    }
}
