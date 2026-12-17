package p;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.time.DurationKt;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends v0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15330h;

    public /* synthetic */ m0(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? 6 : i10);
    }

    private final int m(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 >>> 7;
        int i12 = i10 & 127;
        int i13 = this.f15403f;
        int i14 = i11 & i13;
        int i15 = 0;
        while (true) {
            long[] jArr = this.f15398a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = i12;
            int i18 = i12;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j13) >> 3)) & i13;
                if (m9.t.a(this.f15399b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int iN = n(i11);
                if (this.f15330h == 0 && ((this.f15398a[iN >> 3] >> ((iN & 7) << 3)) & 255) != 254) {
                    i();
                    iN = n(i11);
                }
                this.f15404g++;
                int i19 = this.f15330h;
                long[] jArr2 = this.f15398a;
                int i20 = iN >> 3;
                long j14 = jArr2[i20];
                int i21 = (iN & 7) << 3;
                this.f15330h = i19 - (((j14 >> i21) & 255) == 128 ? 1 : 0);
                int i22 = this.f15403f;
                long j15 = ((~(255 << i21)) & j14) | (j11 << i21);
                jArr2[i20] = j15;
                jArr2[(((iN - 7) & i22) + (i22 & 7)) >> 3] = j15;
                return iN;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
            i12 = i18;
        }
    }

    private final int n(int i10) {
        int i11 = this.f15403f;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f15398a;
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

    private final void o(int[] iArr) {
        long[] jArr = this.f15400c;
        int length = jArr.length;
        int i10 = 0;
        while (true) {
            int i11 = IntCompanionObject.MAX_VALUE;
            if (i10 >= length) {
                break;
            }
            long j10 = jArr[i10];
            int i12 = (int) ((j10 >> 31) & 2147483647L);
            int i13 = (int) (2147483647L & j10);
            long j11 = ((j10 & (-4611686018427387904L)) | ((long) (i12 == Integer.MAX_VALUE ? IntCompanionObject.MAX_VALUE : iArr[i12]))) << 31;
            if (i13 != Integer.MAX_VALUE) {
                i11 = iArr[i13];
            }
            jArr[i10] = j11 | ((long) i11);
            i10++;
        }
        int i14 = this.f15401d;
        if (i14 != Integer.MAX_VALUE) {
            this.f15401d = iArr[i14];
        }
        int i15 = this.f15402e;
        if (i15 != Integer.MAX_VALUE) {
            this.f15402e = iArr[i15];
        }
    }

    private final void p(long[] jArr) {
        long[] jArr2 = this.f15400c;
        int length = jArr2.length;
        int i10 = 0;
        while (true) {
            int i11 = IntCompanionObject.MAX_VALUE;
            if (i10 >= length) {
                break;
            }
            long j10 = jArr2[i10];
            int i12 = (int) ((j10 >> 31) & 2147483647L);
            int i13 = (int) (2147483647L & j10);
            long j11 = ((j10 & (-4611686018427387904L)) | ((long) (i12 == Integer.MAX_VALUE ? IntCompanionObject.MAX_VALUE : (int) (jArr[i12] & 4294967295L)))) << 31;
            if (i13 != Integer.MAX_VALUE) {
                i11 = (int) (4294967295L & jArr[i13]);
            }
            jArr2[i10] = ((long) i11) | j11;
            i10++;
        }
        int i14 = this.f15401d;
        if (i14 != Integer.MAX_VALUE) {
            this.f15401d = (int) (jArr[i14] & 4294967295L);
        }
        int i15 = this.f15402e;
        if (i15 != Integer.MAX_VALUE) {
            this.f15402e = (int) (jArr[i15] & 4294967295L);
        }
    }

    private final void q() {
        this.f15330h = z0.a(b()) - this.f15404g;
    }

    private final void r(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = z0.f15429a;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            z8.n.u(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f15398a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        q();
    }

    private final void s(int i10) {
        long[] jArrA;
        int iMax = i10 > 0 ? Math.max(7, z0.d(i10)) : 0;
        this.f15403f = iMax;
        r(iMax);
        this.f15399b = iMax == 0 ? __nativeprobe.QArrayBridge.emptyObjectValues() : new Object[iMax];
        if (iMax == 0) {
            jArrA = d1.a();
        } else {
            long[] jArr = new long[iMax];
            z8.n.u(jArr, DurationKt.MAX_MILLIS, 0, 0, 6, null);
            jArrA = jArr;
        }
        this.f15400c = jArrA;
    }

    public final void A(int i10) {
        long[] jArr = this.f15398a;
        Object[] objArr = this.f15399b;
        long[] jArr2 = this.f15400c;
        int i11 = this.f15403f;
        int[] iArr = new int[i11];
        s(i10);
        long[] jArr3 = this.f15398a;
        Object[] objArr2 = this.f15399b;
        long[] jArr4 = this.f15400c;
        int i12 = this.f15403f;
        int i13 = 0;
        while (i13 < i11) {
            if (((jArr[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i13];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i14 = iHashCode ^ (iHashCode << 16);
                int iN = n(i14 >>> 7);
                long j10 = i14 & 127;
                int i15 = iN >> 3;
                int i16 = (iN & 7) << 3;
                long j11 = (jArr3[i15] & (~(255 << i16))) | (j10 << i16);
                jArr3[i15] = j11;
                jArr3[(((iN - 7) & i12) + (i12 & 7)) >> 3] = j11;
                objArr2[iN] = obj;
                jArr4[iN] = jArr2[i13];
                iArr[i13] = iN;
            }
            i13++;
            jArr = jArr;
            objArr = objArr;
        }
        o(iArr);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[LOOP:0: B:5:0x0016->B:17:0x0054, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[EDGE_INSN: B:24:0x0057->B:18:0x0057 BREAK  A[LOOP:0: B:5:0x0016->B:17:0x0054], SYNTHETIC] */
    public final boolean B(Collection collection) {
        m9.t.e(collection, "elements");
        Object[] objArr = this.f15399b;
        int i10 = this.f15404g;
        long[] jArr = this.f15398a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i11 != length) {
                        break;
                    }
                    i11++;
                } else {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            int i14 = (i11 << 3) + i13;
                            if (!z8.u.V(collection, objArr[i14])) {
                                z(i14);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                    if (i11 != length) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return i10 != this.f15404g;
    }

    public final boolean g(Object obj) {
        int iC = c();
        int iM = m(obj);
        this.f15399b[iM] = obj;
        long[] jArr = this.f15400c;
        int i10 = this.f15401d;
        jArr[iM] = (((long) i10) & 2147483647L) | 4611686016279904256L;
        if (i10 != Integer.MAX_VALUE) {
            jArr[i10] = ((2147483647L & ((long) iM)) << 31) | (jArr[i10] & (-4611686016279904257L));
        }
        this.f15401d = iM;
        if (this.f15402e == Integer.MAX_VALUE) {
            this.f15402e = iM;
        }
        return c() != iC;
    }

    public final boolean h(Iterable iterable) {
        m9.t.e(iterable, "elements");
        int iC = c();
        v(iterable);
        return iC != c();
    }

    public final void i() {
        if (this.f15403f <= 8 || Long.compare(y8.h0.f(y8.h0.f(this.f15404g) * 32) ^ Long.MIN_VALUE, y8.h0.f(y8.h0.f(this.f15403f) * 25) ^ Long.MIN_VALUE) > 0) {
            A(z0.c(this.f15403f));
        } else {
            l();
        }
    }

    public final Set j() {
        return new n0(this);
    }

    public final void k() {
        this.f15404g = 0;
        long[] jArr = this.f15398a;
        if (jArr != z0.f15429a) {
            z8.n.u(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f15398a;
            int i10 = this.f15403f;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        z8.n.s(this.f15399b, null, 0, this.f15403f);
        z8.n.u(this.f15400c, DurationKt.MAX_MILLIS, 0, 0, 6, null);
        this.f15401d = IntCompanionObject.MAX_VALUE;
        this.f15402e = IntCompanionObject.MAX_VALUE;
        q();
    }

    public final void l() {
        int i10;
        long[] jArr = this.f15398a;
        if (jArr == null) {
            return;
        }
        int i11 = this.f15403f;
        Object[] objArr = this.f15399b;
        long[] jArr2 = this.f15400c;
        long[] jArr3 = new long[i11];
        long j10 = 9223372034707292159L;
        char c10 = 0;
        z8.n.r(jArr3, 9223372034707292159L, 0, i11);
        int i12 = (i11 + 7) >> 3;
        for (int i13 = 0; i13 < i12; i13++) {
            long j11 = jArr[i13] & (-9187201950435737472L);
            jArr[i13] = (-72340172838076674L) & ((~j11) + (j11 >>> 7));
        }
        int iU = z8.n.U(jArr);
        int i14 = iU - 1;
        jArr[i14] = (jArr[i14] & 72057594037927935L) | (-72057594037927936L);
        jArr[iU] = jArr[0];
        int i15 = 0;
        while (i15 != i11) {
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j12 = (jArr[i16] >> i17) & 255;
            if (j12 != 128 && j12 == 254) {
                Object obj = objArr[i15];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i18 = iHashCode ^ (iHashCode << 16);
                int i19 = i18 >>> 7;
                long j13 = j10;
                int iN = n(i19);
                int i20 = i19 & i11;
                if (((iN - i20) & i11) / 8 == ((i15 - i20) & i11) / 8) {
                    jArr[i16] = (((long) (i18 & 127)) << i17) | (jArr[i16] & (~(255 << i17)));
                    if (jArr3[i15] == j13) {
                        long j14 = i15;
                        jArr3[i15] = j14 | (j14 << 32);
                    }
                    jArr[jArr.length - 1] = jArr[c10];
                    i15++;
                    j10 = j13;
                } else {
                    int i21 = iN >> 3;
                    long j15 = jArr[i21];
                    int i22 = (iN & 7) << 3;
                    if (((j15 >> i22) & 255) == 128) {
                        int i23 = i15;
                        jArr[i21] = (j15 & (~(255 << i22))) | (((long) (i18 & 127)) << i22);
                        jArr[i16] = (jArr[i16] & (~(255 << i17))) | (128 << i17);
                        objArr[iN] = objArr[i23];
                        objArr[i23] = null;
                        jArr2[iN] = jArr2[i23];
                        jArr2[i23] = 4611686018427387903L;
                        int i24 = (int) ((jArr3[i23] >> 32) & 4294967295L);
                        if (i24 != Integer.MAX_VALUE) {
                            jArr3[i24] = (jArr3[i24] & (-4294967296L)) | ((long) iN);
                            jArr3[i23] = (jArr3[i23] & 4294967295L) | (-4294967296L);
                        } else {
                            jArr3[i23] = (((long) IntCompanionObject.MAX_VALUE) << 32) | ((long) iN);
                        }
                        i10 = i23;
                        jArr3[iN] = ((long) IntCompanionObject.MAX_VALUE) | (((long) i10) << 32);
                    } else {
                        jArr[i21] = (((long) (i18 & 127)) << i22) | (j15 & (~(255 << i22)));
                        Object obj2 = objArr[iN];
                        objArr[iN] = objArr[i15];
                        objArr[i15] = obj2;
                        long j16 = jArr2[iN];
                        jArr2[iN] = jArr2[i15];
                        jArr2[i15] = j16;
                        int i25 = (int) ((jArr3[i15] >> 32) & 4294967295L);
                        if (i25 != Integer.MAX_VALUE) {
                            long j17 = iN;
                            jArr3[i25] = (jArr3[i25] & (-4294967296L)) | j17;
                            jArr3[i15] = (jArr3[i15] & 4294967295L) | (j17 << 32);
                        } else {
                            long j18 = iN;
                            jArr3[i15] = j18 | (j18 << 32);
                            i25 = i15;
                        }
                        jArr3[iN] = (((long) i25) << 32) | ((long) i15);
                        i10 = i15 - 1;
                    }
                    jArr[jArr.length - 1] = jArr[0];
                    i15 = i10 + 1;
                    j10 = j13;
                    c10 = 0;
                }
            } else {
                i15++;
            }
        }
        q();
        p(jArr3);
    }

    public final void t(Iterable iterable) {
        m9.t.e(iterable, "elements");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            u(it.next());
        }
    }

    public final void u(Object obj) {
        int iNumberOfTrailingZeros;
        int i10 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f15403f;
        int i14 = i11 >>> 7;
        loop0: while (true) {
            int i15 = i14 & i13;
            long[] jArr = this.f15398a;
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i15) & i13;
                if (m9.t.a(this.f15399b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            } else {
                i10 += 8;
                i14 = i15 + i10;
            }
        }
        if (iNumberOfTrailingZeros >= 0) {
            z(iNumberOfTrailingZeros);
        }
    }

    public final void v(Iterable iterable) {
        m9.t.e(iterable, "elements");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            w(it.next());
        }
    }

    public final void w(Object obj) {
        int iM = m(obj);
        this.f15399b[iM] = obj;
        long[] jArr = this.f15400c;
        int i10 = this.f15401d;
        jArr[iM] = (((long) i10) & 2147483647L) | 4611686016279904256L;
        if (i10 != Integer.MAX_VALUE) {
            jArr[i10] = ((2147483647L & ((long) iM)) << 31) | (jArr[i10] & (-4611686016279904257L));
        }
        this.f15401d = iM;
        if (this.f15402e == Integer.MAX_VALUE) {
            this.f15402e = iM;
        }
    }

    public final boolean x(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f15403f;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f15398a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j10 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j11 = (((long) i11) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i13) & i12;
                if (m9.t.a(this.f15399b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
        boolean z10 = iNumberOfTrailingZeros >= 0;
        if (z10) {
            z(iNumberOfTrailingZeros);
        }
        return z10;
    }

    public final boolean y(Iterable iterable) {
        m9.t.e(iterable, "elements");
        int iC = c();
        t(iterable);
        return iC != c();
    }

    public final void z(int i10) {
        this.f15404g--;
        long[] jArr = this.f15398a;
        int i11 = this.f15403f;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.f15399b[i10] = null;
        long[] jArr2 = this.f15400c;
        long j11 = jArr2[i10];
        int i14 = (int) ((j11 >> 31) & 2147483647L);
        int i15 = (int) (j11 & 2147483647L);
        if (i14 != Integer.MAX_VALUE) {
            jArr2[i14] = (jArr2[i14] & (-2147483648L)) | (((long) i15) & 2147483647L);
        } else {
            this.f15401d = i15;
        }
        if (i15 != Integer.MAX_VALUE) {
            jArr2[i15] = ((((long) i14) & 2147483647L) << 31) | (jArr2[i15] & (-4611686016279904257L));
        } else {
            this.f15402e = i14;
        }
        jArr2[i10] = 4611686018427387903L;
    }

    public m0(int i10) {
        super(null);
        if (!(i10 >= 0)) {
            q.d.a("Capacity must be a positive value.");
        }
        s(z0.e(i10));
    }
}
