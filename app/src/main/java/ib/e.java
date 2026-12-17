package ib;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12033d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InputStream f12035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f12036g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f12040k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f12037h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12039j = IntCompanionObject.MAX_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f12041l = 64;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f12042m = 67108864;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f12030a = new byte[4096];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12032c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12034e = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12038i = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f12031b = false;

    private e(InputStream inputStream) {
        this.f12035f = inputStream;
    }

    public static int A(int i10, InputStream inputStream) throws IOException {
        if ((i10 & Uuid.SIZE_BITS) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw k.k();
            }
            i11 |= (i13 & 127) << i12;
            if ((i13 & Uuid.SIZE_BITS) == 0) {
                return i11;
            }
            i12 += 7;
        }
        while (i12 < 64) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw k.k();
            }
            if ((i14 & Uuid.SIZE_BITS) == 0) {
                return i11;
            }
            i12 += 7;
        }
        throw k.f();
    }

    private void M() {
        int i10 = this.f12032c + this.f12033d;
        this.f12032c = i10;
        int i11 = this.f12038i + i10;
        int i12 = this.f12039j;
        if (i11 <= i12) {
            this.f12033d = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f12033d = i13;
        this.f12032c = i10 - i13;
    }

    private void N(int i10) throws IOException {
        if (!S(i10)) {
            throw k.k();
        }
    }

    private void R(int i10) throws IOException {
        if (i10 < 0) {
            throw k.g();
        }
        int i11 = this.f12038i;
        int i12 = this.f12034e;
        int i13 = i11 + i12 + i10;
        int i14 = this.f12039j;
        if (i13 > i14) {
            Q((i14 - i11) - i12);
            throw k.k();
        }
        int i15 = this.f12032c;
        int i16 = i15 - i12;
        this.f12034e = i15;
        N(1);
        while (true) {
            int i17 = i10 - i16;
            int i18 = this.f12032c;
            if (i17 <= i18) {
                this.f12034e = i17;
                return;
            } else {
                i16 += i18;
                this.f12034e = i18;
                N(1);
            }
        }
    }

    private boolean S(int i10) throws IOException {
        int i11 = this.f12034e;
        int i12 = i11 + i10;
        int i13 = this.f12032c;
        if (i12 <= i13) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i10);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f12038i + i11 + i10 <= this.f12039j && this.f12035f != null) {
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f12030a;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f12038i += i11;
                this.f12032c -= i11;
                this.f12034e = 0;
            }
            InputStream inputStream = this.f12035f;
            byte[] bArr2 = this.f12030a;
            int i14 = this.f12032c;
            int i15 = inputStream.read(bArr2, i14, bArr2.length - i14);
            if (i15 == 0 || i15 < -1 || i15 > this.f12030a.length) {
                StringBuilder sb3 = new StringBuilder(102);
                sb3.append("InputStream#read(byte[]) returned invalid result: ");
                sb3.append(i15);
                sb3.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb3.toString());
            }
            if (i15 > 0) {
                this.f12032c += i15;
                if ((this.f12038i + i10) - this.f12042m > 0) {
                    throw k.j();
                }
                M();
                if (this.f12032c >= i10) {
                    return true;
                }
                return S(i10);
            }
        }
        return false;
    }

    public static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    private void d(int i10) throws IOException {
        if (this.f12032c - this.f12034e < i10) {
            N(i10);
        }
    }

    public static e g(InputStream inputStream) {
        return new e(inputStream);
    }

    private byte[] w(int i10) throws IOException {
        if (i10 <= 0) {
            if (i10 == 0) {
                return j.f12078a;
            }
            throw k.g();
        }
        int i11 = this.f12038i;
        int i12 = this.f12034e;
        int i13 = i11 + i12 + i10;
        int i14 = this.f12039j;
        if (i13 > i14) {
            Q((i14 - i11) - i12);
            throw k.k();
        }
        if (i10 < 4096) {
            byte[] bArr = new byte[i10];
            int i15 = this.f12032c - i12;
            System.arraycopy(this.f12030a, i12, bArr, 0, i15);
            this.f12034e = this.f12032c;
            int i16 = i10 - i15;
            d(i16);
            System.arraycopy(this.f12030a, 0, bArr, i15, i16);
            this.f12034e = i16;
            return bArr;
        }
        int i17 = this.f12032c;
        this.f12038i = i11 + i17;
        this.f12034e = 0;
        this.f12032c = 0;
        int length = i17 - i12;
        int i18 = i10 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i18 > 0) {
            int iMin = Math.min(i18, 4096);
            byte[] bArr2 = new byte[iMin];
            int i19 = 0;
            while (i19 < iMin) {
                InputStream inputStream = this.f12035f;
                int i20 = inputStream == null ? -1 : inputStream.read(bArr2, i19, iMin - i19);
                if (i20 == -1) {
                    throw k.k();
                }
                this.f12038i += i20;
                i19 += i20;
            }
            i18 -= iMin;
            arrayList.add(bArr2);
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(this.f12030a, i12, bArr3, 0, length);
        for (byte[] bArr4 : arrayList) {
            System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
            length += bArr4.length;
        }
        return bArr3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
    
        if (r2[r7] < 0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long B() throws IOException {
        int start = this.f12034e;
        int pos = start;
        if (this.f12032c == pos) return C();
        byte[] bytes = this.f12030a;
        int first = bytes[pos++];
        if (first >= 0) {
            this.f12034e = pos;
            return first;
        }
        if (this.f12032c - pos < 9) return C();
        long value = first ^ (bytes[pos++] << 7);
        if (value < 0) value ^= -128L;
        else {
            value ^= bytes[pos++] << 14;
            if (value >= 0) value ^= 16256L;
            else {
                value ^= bytes[pos++] << 21;
                if (value < 0) value ^= -2080896L;
                else {
                    value ^= ((long) bytes[pos++]) << 28;
                    if (value >= 0) value ^= 266354560L;
                    else {
                        value ^= ((long) bytes[pos++]) << 35;
                        if (value < 0) value ^= -34093383808L;
                        else {
                            value ^= ((long) bytes[pos++]) << 42;
                            if (value >= 0) value ^= 4363953127296L;
                            else {
                                value ^= ((long) bytes[pos++]) << 49;
                                if (value < 0) value ^= -558586000294016L;
                                else {
                                    value ^= ((long) bytes[pos++]) << 56;
                                    value ^= 71499008037633920L;
                                    if (value < 0 && bytes[pos++] < 0) return C();
                                }
                            }
                        }
                    }
                }
            }
        }
        this.f12034e = pos;
        return value;
    }

    long C() throws IOException {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            byte bV = v();
            j10 |= ((long) (bV & ByteCompanionObject.MAX_VALUE)) << i10;
            if ((bV & ByteCompanionObject.MIN_VALUE) == 0) {
                return j10;
            }
        }
        throw k.f();
    }

    public int D() throws IOException {
        return x();
    }

    public long E() throws IOException {
        return y();
    }

    public int F() throws IOException {
        return b(z());
    }

    public long G() throws IOException {
        return c(B());
    }

    public String H() throws IOException {
        int iZ = z();
        int i10 = this.f12032c;
        int i11 = this.f12034e;
        if (iZ > i10 - i11 || iZ <= 0) {
            return iZ == 0 ? "" : new String(w(iZ), "UTF-8");
        }
        String str = new String(this.f12030a, i11, iZ, "UTF-8");
        this.f12034e += iZ;
        return str;
    }

    public String I() throws IOException {
        byte[] bArrW;
        int iZ = z();
        int i10 = this.f12034e;
        if (iZ <= this.f12032c - i10 && iZ > 0) {
            bArrW = this.f12030a;
            this.f12034e = i10 + iZ;
        } else {
            if (iZ == 0) {
                return "";
            }
            bArrW = w(iZ);
            i10 = 0;
        }
        if (x.f(bArrW, i10, i10 + iZ)) {
            return new String(bArrW, i10, iZ, "UTF-8");
        }
        throw k.d();
    }

    public int J() throws IOException {
        if (f()) {
            this.f12036g = 0;
            return 0;
        }
        int iZ = z();
        this.f12036g = iZ;
        if (y.a(iZ) != 0) {
            return this.f12036g;
        }
        throw k.c();
    }

    public int K() throws IOException {
        return z();
    }

    public long L() throws IOException {
        return B();
    }

    public boolean O(int i10, f fVar) throws IOException {
        int iB = y.b(i10);
        if (iB == 0) {
            long jS = s();
            fVar.n0(i10);
            fVar.y0(jS);
            return true;
        }
        if (iB == 1) {
            long jY = y();
            fVar.n0(i10);
            fVar.U(jY);
            return true;
        }
        if (iB == 2) {
            d dVarK = k();
            fVar.n0(i10);
            fVar.O(dVarK);
            return true;
        }
        if (iB == 3) {
            fVar.n0(i10);
            P(fVar);
            int iC = y.c(y.a(i10), 4);
            a(iC);
            fVar.n0(iC);
            return true;
        }
        if (iB == 4) {
            return false;
        }
        if (iB != 5) {
            throw k.e();
        }
        int iX = x();
        fVar.n0(i10);
        fVar.T(iX);
        return true;
    }

    public void P(f fVar) throws IOException {
        int iJ;
        do {
            iJ = J();
            if (iJ == 0) {
                return;
            }
        } while (O(iJ, fVar));
    }

    public void Q(int i10) throws IOException {
        int i11 = this.f12032c;
        int i12 = this.f12034e;
        if (i10 > i11 - i12 || i10 < 0) {
            R(i10);
        } else {
            this.f12034e = i12 + i10;
        }
    }

    public void a(int i10) throws k {
        if (this.f12036g != i10) {
            throw k.b();
        }
    }

    public int e() {
        int i10 = this.f12039j;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - (this.f12038i + this.f12034e);
    }

    public boolean f() throws IOException {
        return this.f12034e == this.f12032c && !S(1);
    }

    public void h(int i10) {
        this.f12039j = i10;
        M();
    }

    public int i(int i10) throws k {
        if (i10 < 0) {
            throw k.g();
        }
        int i11 = i10 + this.f12038i + this.f12034e;
        int i12 = this.f12039j;
        if (i11 > i12) {
            throw k.k();
        }
        this.f12039j = i11;
        M();
        return i12;
    }

    public boolean j() throws IOException {
        return B() != 0;
    }

    public d k() throws IOException {
        int iZ = z();
        int i10 = this.f12032c;
        int i11 = this.f12034e;
        if (iZ > i10 - i11 || iZ <= 0) {
            return iZ == 0 ? d.f12023p : new o(w(iZ));
        }
        d cVar = (this.f12031b && this.f12037h) ? new c(this.f12030a, this.f12034e, iZ) : d.m(this.f12030a, i11, iZ);
        this.f12034e += iZ;
        return cVar;
    }

    public double l() throws IOException {
        return Double.longBitsToDouble(y());
    }

    public int m() throws IOException {
        return z();
    }

    public int n() throws IOException {
        return x();
    }

    public long o() throws IOException {
        return y();
    }

    public float p() throws IOException {
        return Float.intBitsToFloat(x());
    }

    public void q(int i10, p.a aVar, g gVar) throws IOException {
        int i11 = this.f12040k;
        if (i11 >= this.f12041l) {
            throw k.h();
        }
        this.f12040k = i11 + 1;
        aVar.h(this, gVar);
        a(y.c(i10, 4));
        this.f12040k--;
    }

    public int r() throws IOException {
        return z();
    }

    public long s() throws IOException {
        return B();
    }

    public p t(r rVar, g gVar) throws IOException {
        int iZ = z();
        if (this.f12040k >= this.f12041l) {
            throw k.h();
        }
        int i10 = i(iZ);
        this.f12040k++;
        p pVar = (p) rVar.c(this, gVar);
        a(0);
        this.f12040k--;
        h(i10);
        return pVar;
    }

    public void u(p.a aVar, g gVar) throws IOException {
        int iZ = z();
        if (this.f12040k >= this.f12041l) {
            throw k.h();
        }
        int i10 = i(iZ);
        this.f12040k++;
        aVar.h(this, gVar);
        a(0);
        this.f12040k--;
        h(i10);
    }

    public byte v() throws IOException {
        if (this.f12034e == this.f12032c) {
            N(1);
        }
        byte[] bArr = this.f12030a;
        int i10 = this.f12034e;
        this.f12034e = i10 + 1;
        return bArr[i10];
    }

    public int x() throws IOException {
        int i10 = this.f12034e;
        if (this.f12032c - i10 < 4) {
            N(4);
            i10 = this.f12034e;
        }
        byte[] bArr = this.f12030a;
        this.f12034e = i10 + 4;
        return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
    }

    public long y() throws IOException {
        int i10 = this.f12034e;
        if (this.f12032c - i10 < 8) {
            N(8);
            i10 = this.f12034e;
        }
        byte[] bArr = this.f12030a;
        this.f12034e = i10 + 8;
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    public int z() throws IOException {
        int i10;
        int i11 = this.f12034e;
        int i12 = this.f12032c;
        if (i12 != i11) {
            byte[] bArr = this.f12030a;
            int i13 = i11 + 1;
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                this.f12034e = i13;
                return b10;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                int i15 = (bArr[i13] << 7) ^ b10;
                long j10 = i15;
                if (j10 < 0) {
                    i10 = (int) ((-128) ^ j10);
                } else {
                    int i16 = i11 + 3;
                    int i17 = (bArr[i14] << 14) ^ i15;
                    long j11 = i17;
                    if (j11 >= 0) {
                        i10 = (int) (16256 ^ j11);
                    } else {
                        int i18 = i11 + 4;
                        int i19 = i17 ^ (bArr[i16] << 21);
                        long j12 = i19;
                        if (j12 < 0) {
                            i10 = (int) ((-2080896) ^ j12);
                        } else {
                            i16 = i11 + 5;
                            byte b11 = bArr[i18];
                            int i20 = (int) (((long) (i19 ^ (b11 << 28))) ^ 266354560);
                            if (b11 < 0) {
                                i18 = i11 + 6;
                                if (bArr[i16] < 0) {
                                    i16 = i11 + 7;
                                    if (bArr[i18] < 0) {
                                        i18 = i11 + 8;
                                        if (bArr[i16] < 0) {
                                            i16 = i11 + 9;
                                            if (bArr[i18] < 0) {
                                                int i21 = i11 + 10;
                                                if (bArr[i16] >= 0) {
                                                    i14 = i21;
                                                    i10 = i20;
                                                }
                                            }
                                        }
                                    }
                                }
                                i10 = i20;
                            }
                            i10 = i20;
                        }
                        i14 = i18;
                    }
                    i14 = i16;
                }
                this.f12034e = i14;
                return i10;
            }
        }
        return (int) C();
    }
}
