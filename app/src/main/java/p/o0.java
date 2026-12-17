package p;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends y0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15348f;

    public /* synthetic */ o0(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? 6 : i10);
    }

    private final int m(int i10) {
        int i11 = this.f15418d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f15415a;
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

    private final void o() {
        this.f15348f = z0.a(f()) - this.f15419e;
    }

    private final void p(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = z0.f15429a;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            z8.n.u(jArr2, -9187201950435737472L, 0, 0, 6, null);
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
            jArr = jArr2;
        }
        this.f15415a = jArr;
        o();
    }

    private final void q(int i10) {
        int iMax = i10 > 0 ? Math.max(7, z0.d(i10)) : 0;
        this.f15418d = iMax;
        p(iMax);
        this.f15416b = iMax == 0 ? __nativeprobe.QArrayBridge.emptyObjectValues() : new Object[iMax];
        this.f15417c = iMax == 0 ? __nativeprobe.QArrayBridge.emptyObjectValues() : new Object[iMax];
    }

    public final void j() {
        if (this.f15418d <= 8 || Long.compare(y8.h0.f(y8.h0.f(this.f15419e) * 32) ^ Long.MIN_VALUE, y8.h0.f(y8.h0.f(this.f15418d) * 25) ^ Long.MIN_VALUE) > 0) {
            w(z0.c(this.f15418d));
        } else {
            l();
        }
    }

    public final void k() {
        this.f15419e = 0;
        long[] jArr = this.f15415a;
        if (jArr != z0.f15429a) {
            z8.n.u(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f15415a;
            int i10 = this.f15418d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        z8.n.s(this.f15417c, null, 0, this.f15418d);
        z8.n.s(this.f15416b, null, 0, this.f15418d);
        o();
    }

    public final void l() {
        long[] jArr = this.f15415a;
        int i10 = this.f15418d;
        Object[] objArr = this.f15416b;
        Object[] objArr2 = this.f15417c;
        int i11 = (i10 + 7) >> 3;
        for (int i12 = 0; i12 < i11; i12++) {
            long j10 = jArr[i12] & (-9187201950435737472L);
            jArr[i12] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
        }
        int iU = z8.n.U(jArr);
        int i13 = iU - 1;
        jArr[i13] = (jArr[i13] & 72057594037927935L) | (-72057594037927936L);
        jArr[iU] = jArr[0];
        int i14 = 0;
        while (i14 != i10) {
            int i15 = i14 >> 3;
            int i16 = (i14 & 7) << 3;
            long j11 = (jArr[i15] >> i16) & 255;
            if (j11 != 128 && j11 == 254) {
                Object obj = objArr[i14];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i17 = iHashCode ^ (iHashCode << 16);
                int i18 = i17 >>> 7;
                int iM = m(i18);
                int i19 = i18 & i10;
                if (((iM - i19) & i10) / 8 == ((i14 - i19) & i10) / 8) {
                    jArr[i15] = (((long) (i17 & 127)) << i16) | ((~(255 << i16)) & jArr[i15]);
                    jArr[z8.n.U(jArr)] = jArr[0];
                } else {
                    int i20 = iM >> 3;
                    long j12 = jArr[i20];
                    int i21 = (iM & 7) << 3;
                    if (((j12 >> i21) & 255) == 128) {
                        jArr[i20] = (((long) (i17 & 127)) << i21) | (j12 & (~(255 << i21)));
                        jArr[i15] = (jArr[i15] & (~(255 << i16))) | (128 << i16);
                        objArr[iM] = objArr[i14];
                        objArr[i14] = null;
                        objArr2[iM] = objArr2[i14];
                        objArr2[i14] = null;
                    } else {
                        jArr[i20] = (((long) (i17 & 127)) << i21) | (j12 & (~(255 << i21)));
                        Object obj2 = objArr[iM];
                        objArr[iM] = objArr[i14];
                        objArr[i14] = obj2;
                        Object obj3 = objArr2[iM];
                        objArr2[iM] = objArr2[i14];
                        objArr2[i14] = obj3;
                        i14--;
                    }
                    jArr[z8.n.U(jArr)] = jArr[0];
                }
                i14++;
            } else {
                i14++;
            }
        }
        o();
    }

    public final int n(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 >>> 7;
        int i12 = i10 & 127;
        int i13 = this.f15418d;
        int i14 = i11 & i13;
        int i15 = 0;
        while (true) {
            long[] jArr = this.f15415a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = i12;
            int i18 = i12;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j13) >> 3)) & i13;
                if (m9.t.a(this.f15416b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int iM = m(i11);
                if (this.f15348f == 0 && ((this.f15415a[iM >> 3] >> ((iM & 7) << 3)) & 255) != 254) {
                    j();
                    iM = m(i11);
                }
                this.f15419e++;
                int i19 = this.f15348f;
                long[] jArr2 = this.f15415a;
                int i20 = iM >> 3;
                long j14 = jArr2[i20];
                int i21 = (iM & 7) << 3;
                this.f15348f = i19 - (((j14 >> i21) & 255) == 128 ? 1 : 0);
                int i22 = this.f15418d;
                long j15 = ((~(255 << i21)) & j14) | (j11 << i21);
                jArr2[i20] = j15;
                jArr2[(((iM - 7) & i22) + (i22 & 7)) >> 3] = j15;
                return ~iM;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
            i12 = i18;
        }
    }

    public final Object r(Object obj, Object obj2) {
        int iN = n(obj);
        if (iN < 0) {
            iN = ~iN;
        }
        Object[] objArr = this.f15417c;
        Object obj3 = objArr[iN];
        this.f15416b[iN] = obj;
        objArr[iN] = obj2;
        return obj3;
    }

    public final void s(Map map) {
        m9.t.e(map, "from");
        for (Object entryObject : map.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            x(entry.getKey(), entry.getValue());
        }
    }

    public final void t(y0 y0Var) {
        m9.t.e(y0Var, "from");
        Object[] objArr = y0Var.f15416b;
        Object[] objArr2 = y0Var.f15417c;
        long[] jArr = y0Var.f15415a;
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
                        int i13 = (i10 << 3) + i12;
                        x(objArr[i13], objArr2[i13]);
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

    public final Object u(Object obj) {
        int iNumberOfTrailingZeros;
        int i10 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f15418d;
        int i14 = i11 >>> 7;
        loop0: while (true) {
            int i15 = i14 & i13;
            long[] jArr = this.f15415a;
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i15) & i13;
                if (m9.t.a(this.f15416b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i10 += 8;
            i14 = i15 + i10;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return v(iNumberOfTrailingZeros);
        }
        return null;
    }

    public final Object v(int i10) {
        this.f15419e--;
        long[] jArr = this.f15415a;
        int i11 = this.f15418d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.f15416b[i10] = null;
        Object[] objArr = this.f15417c;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    public final void w(int i10) {
        int i11;
        long[] jArr = this.f15415a;
        Object[] objArr = this.f15416b;
        Object[] objArr2 = this.f15417c;
        int i12 = this.f15418d;
        q(i10);
        long[] jArr2 = this.f15415a;
        Object[] objArr3 = this.f15416b;
        Object[] objArr4 = this.f15417c;
        int i13 = this.f15418d;
        int i14 = 0;
        while (i14 < i12) {
            if (((jArr[i14 >> 3] >> ((i14 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i14];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i15 = iHashCode ^ (iHashCode << 16);
                int iM = m(i15 >>> 7);
                i11 = i14;
                long j10 = i15 & 127;
                int i16 = iM >> 3;
                int i17 = (iM & 7) << 3;
                long j11 = (j10 << i17) | (jArr2[i16] & (~(255 << i17)));
                jArr2[i16] = j11;
                jArr2[(((iM - 7) & i13) + (i13 & 7)) >> 3] = j11;
                objArr3[iM] = obj;
                objArr4[iM] = objArr2[i11];
            } else {
                i11 = i14;
            }
            i14 = i11 + 1;
        }
    }

    public final void x(Object obj, Object obj2) {
        int iN = n(obj);
        if (iN < 0) {
            iN = ~iN;
        }
        this.f15416b[iN] = obj;
        this.f15417c[iN] = obj2;
    }

    public o0(int i10) {
        super(null);
        if (!(i10 >= 0)) {
            q.d.a("Capacity must be a positive value.");
        }
        q(z0.e(i10));
    }
}
