package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile int f3975f = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f3976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f3977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f3978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    h f3979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3980e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b extends g {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f3981g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f3982h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f3983i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f3984j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f3985k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f3986l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f3987m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f3988n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f3989o;

        private void O() {
            int i10 = this.f3983i + this.f3984j;
            this.f3983i = i10;
            int i11 = i10 - this.f3986l;
            int i12 = this.f3989o;
            if (i11 <= i12) {
                this.f3984j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f3984j = i13;
            this.f3983i = i10 - i13;
        }

        private void Q() throws v {
            if (this.f3983i - this.f3985k >= 10) {
                R();
            } else {
                S();
            }
        }

        private void R() throws v {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f3981g;
                int i11 = this.f3985k;
                this.f3985k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw v.f();
        }

        private void S() throws v {
            for (int i10 = 0; i10 < 10; i10++) {
                if (H() >= 0) {
                    return;
                }
            }
            throw v.f();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public String A() throws v {
            int iL = L();
            if (iL > 0) {
                int i10 = this.f3983i;
                int i11 = this.f3985k;
                if (iL <= i10 - i11) {
                    String str = new String(this.f3981g, i11, iL, u.f4171b);
                    this.f3985k += iL;
                    return str;
                }
            }
            if (iL == 0) {
                return "";
            }
            if (iL < 0) {
                throw v.g();
            }
            throw v.m();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public String B() throws v {
            int iL = L();
            if (iL > 0) {
                int i10 = this.f3983i;
                int i11 = this.f3985k;
                if (iL <= i10 - i11) {
                    String strA = k1.a(this.f3981g, i11, iL);
                    this.f3985k += iL;
                    return strA;
                }
            }
            if (iL == 0) {
                return "";
            }
            if (iL <= 0) {
                throw v.g();
            }
            throw v.m();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int C() throws v {
            if (f()) {
                this.f3987m = 0;
                return 0;
            }
            int iL = L();
            this.f3987m = iL;
            if (l1.a(iL) != 0) {
                return this.f3987m;
            }
            throw v.c();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int D() throws v {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long E() throws v {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public boolean F(int i10) throws java.io.IOException {
            int iB = l1.b(i10);
            if (iB == 0) {
                Q();
                return true;
            }
            if (iB == 1) {
                P(8);
                return true;
            }
            if (iB == 2) {
                P(L());
                return true;
            }
            if (iB == 3) {
                G();
                a(l1.c(l1.a(i10), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw v.e();
            }
            P(4);
            return true;
        }

        public byte H() throws v {
            int i10 = this.f3985k;
            if (i10 == this.f3983i) {
                throw v.m();
            }
            byte[] bArr = this.f3981g;
            this.f3985k = i10 + 1;
            return bArr[i10];
        }

        public byte[] I(int i10) throws v {
            if (i10 > 0) {
                int i11 = this.f3983i;
                int i12 = this.f3985k;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f3985k = i13;
                    return Arrays.copyOfRange(this.f3981g, i12, i13);
                }
            }
            if (i10 > 0) {
                throw v.m();
            }
            if (i10 == 0) {
                return u.f4173d;
            }
            throw v.g();
        }

        public int J() throws v {
            int i10 = this.f3985k;
            if (this.f3983i - i10 < 4) {
                throw v.m();
            }
            byte[] bArr = this.f3981g;
            this.f3985k = i10 + 4;
            return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
        }

        public long K() throws v {
            int i10 = this.f3985k;
            if (this.f3983i - i10 < 8) {
                throw v.m();
            }
            byte[] bArr = this.f3981g;
            this.f3985k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public int L() throws v {
            int i10;
            int i11 = this.f3985k;
            int i12 = this.f3983i;
            if (i12 != i11) {
                byte[] bArr = this.f3981g;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f3985k = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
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
                    this.f3985k = i14;
                    return i10;
                }
            }
            return (int) N();
        }

        public long M() throws v {
            return N();
        }

        long N() throws v {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bH = H();
                j10 |= ((long) (bH & ByteCompanionObject.MAX_VALUE)) << i10;
                if ((bH & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j10;
                }
            }
            throw v.f();
        }

        public void P(int i10) throws v {
            if (i10 >= 0) {
                int i11 = this.f3983i;
                int i12 = this.f3985k;
                if (i10 <= i11 - i12) {
                    this.f3985k = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw v.m();
            }
            throw v.g();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public void a(int i10) throws v {
            if (this.f3987m != i10) {
                throw v.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int e() {
            return this.f3985k - this.f3986l;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public boolean f() {
            return this.f3985k == this.f3983i;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public void l(int i10) {
            this.f3989o = i10;
            O();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int m(int i10) throws v {
            if (i10 < 0) {
                throw v.g();
            }
            int iE = i10 + e();
            if (iE < 0) {
                throw v.h();
            }
            int i11 = this.f3989o;
            if (iE > i11) {
                throw v.m();
            }
            this.f3989o = iE;
            O();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public boolean n() throws v {
            return M() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public f o() throws v {
            int iL = L();
            if (iL > 0) {
                int i10 = this.f3983i;
                int i11 = this.f3985k;
                if (iL <= i10 - i11) {
                    f fVarC = (this.f3982h && this.f3988n) ? f.C(this.f3981g, i11, iL) : f.p(this.f3981g, i11, iL);
                    this.f3985k += iL;
                    return fVarC;
                }
            }
            return iL == 0 ? f.f3964q : f.B(I(iL));
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public double p() throws v {
            return Double.longBitsToDouble(K());
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int q() throws v {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int r() throws v {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long s() throws v {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public float t() throws v {
            return Float.intBitsToFloat(J());
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int u() throws v {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long v() throws v {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int w() throws v {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long x() throws v {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int y() throws v {
            return g.c(L());
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long z() throws v {
            return g.d(M());
        }

        private b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f3989o = IntCompanionObject.MAX_VALUE;
            this.f3981g = bArr;
            this.f3983i = i11 + i10;
            this.f3985k = i10;
            this.f3986l = i10;
            this.f3982h = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c extends g {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final InputStream f3990g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final byte[] f3991h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f3992i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f3993j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f3994k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f3995l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f3996m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f3997n;

        private static int H(InputStream inputStream) throws java.io.IOException {
            try {
                return inputStream.available();
            } catch (v e10) {
                e10.j();
                throw e10;
            }
        }

        private static int I(InputStream inputStream, byte[] bArr, int i10, int i11) throws java.io.IOException {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (v e10) {
                e10.j();
                throw e10;
            }
        }

        private f J(int i10) throws IOException {
            byte[] bArrM = M(i10);
            if (bArrM != null) {
                return f.m(bArrM);
            }
            int i11 = this.f3994k;
            int i12 = this.f3992i;
            int length = i12 - i11;
            this.f3996m += i12;
            this.f3994k = 0;
            this.f3992i = 0;
            List<byte[]> listN = N(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f3991h, i11, bArr, 0, length);
            for (byte[] bArr2 : listN) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return f.B(bArr);
        }

        private byte[] L(int i10, boolean z10) throws IOException {
            byte[] bArrM = M(i10);
            if (bArrM != null) {
                return z10 ? (byte[]) bArrM.clone() : bArrM;
            }
            int i11 = this.f3994k;
            int i12 = this.f3992i;
            int length = i12 - i11;
            this.f3996m += i12;
            this.f3994k = 0;
            this.f3992i = 0;
            List<byte[]> listN = N(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f3991h, i11, bArr, 0, length);
            for (byte[] bArr2 : listN) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] M(int i10) throws java.io.IOException {
            if (i10 == 0) {
                return u.f4173d;
            }
            if (i10 < 0) {
                throw v.g();
            }
            int i11 = this.f3996m;
            int i12 = this.f3994k;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f3978c > 0) {
                throw v.l();
            }
            int i14 = this.f3997n;
            if (i13 > i14) {
                W((i14 - i11) - i12);
                throw v.m();
            }
            int i15 = this.f3992i - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > H(this.f3990g)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f3991h, this.f3994k, bArr, 0, i15);
            this.f3996m += this.f3992i;
            this.f3994k = 0;
            this.f3992i = 0;
            while (i15 < i10) {
                int I = I(this.f3990g, bArr, i15, i10 - i15);
                if (I == -1) {
                    throw v.m();
                }
                this.f3996m += I;
                i15 += I;
            }
            return bArr;
        }

        private List N(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f3990g.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw v.m();
                    }
                    this.f3996m += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void T() {
            int i10 = this.f3992i + this.f3993j;
            this.f3992i = i10;
            int i11 = this.f3996m + i10;
            int i12 = this.f3997n;
            if (i11 <= i12) {
                this.f3993j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f3993j = i13;
            this.f3992i = i10 - i13;
        }

        private void U(int i10) throws java.io.IOException {
            if (b0(i10)) {
                return;
            }
            if (i10 <= (this.f3978c - this.f3996m) - this.f3994k) {
                throw v.m();
            }
            throw v.l();
        }

        private static long V(InputStream inputStream, long j10) throws java.io.IOException {
            try {
                return inputStream.skip(j10);
            } catch (v e10) {
                e10.j();
                throw e10;
            }
        }

        private void X(int i10) throws java.io.IOException {
            if (i10 < 0) {
                throw v.g();
            }
            int i11 = this.f3996m;
            int i12 = this.f3994k;
            int i13 = i11 + i12 + i10;
            int i14 = this.f3997n;
            if (i13 > i14) {
                W((i14 - i11) - i12);
                throw v.m();
            }
            this.f3996m = i11 + i12;
            int i15 = this.f3992i - i12;
            this.f3992i = 0;
            this.f3994k = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jV = V(this.f3990g, j10);
                    if (jV < 0 || jV > j10) {
                        throw new IllegalStateException(this.f3990g.getClass() + "#skip returned invalid result: " + jV + "\nThe InputStream implementation is buggy.");
                    }
                    if (jV == 0) {
                        break;
                    } else {
                        i15 += (int) jV;
                    }
                } catch (Throwable th) {
                    this.f3996m += i15;
                    T();
                    throw th;
                }
            }
            this.f3996m += i15;
            T();
            if (i15 >= i10) {
                return;
            }
            int i16 = this.f3992i;
            int i17 = i16 - this.f3994k;
            this.f3994k = i16;
            U(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.f3992i;
                if (i18 <= i19) {
                    this.f3994k = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f3994k = i19;
                    U(1);
                }
            }
        }

        private void Y() throws java.io.IOException {
            if (this.f3992i - this.f3994k >= 10) {
                Z();
            } else {
                a0();
            }
        }

        private void Z() throws v {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f3991h;
                int i11 = this.f3994k;
                this.f3994k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw v.f();
        }

        private void a0() throws java.io.IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw v.f();
        }

        private boolean b0(int i10) throws java.io.IOException {
            int i11 = this.f3994k;
            int i12 = i11 + i10;
            int i13 = this.f3992i;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.f3978c;
            int i15 = this.f3996m;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.f3997n) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f3991h;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f3996m += i11;
                this.f3992i -= i11;
                this.f3994k = 0;
            }
            InputStream inputStream = this.f3990g;
            byte[] bArr2 = this.f3991h;
            int i16 = this.f3992i;
            int I = I(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.f3978c - this.f3996m) - i16));
            if (I == 0 || I < -1 || I > this.f3991h.length) {
                throw new IllegalStateException(this.f3990g.getClass() + "#read(byte[]) returned invalid result: " + I + "\nThe InputStream implementation is buggy.");
            }
            if (I <= 0) {
                return false;
            }
            this.f3992i += I;
            T();
            if (this.f3992i >= i10) {
                return true;
            }
            return b0(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public String A() throws java.io.IOException {
            int iQ = Q();
            if (iQ > 0) {
                int i10 = this.f3992i;
                int i11 = this.f3994k;
                if (iQ <= i10 - i11) {
                    String str = new String(this.f3991h, i11, iQ, u.f4171b);
                    this.f3994k += iQ;
                    return str;
                }
            }
            if (iQ == 0) {
                return "";
            }
            if (iQ < 0) {
                throw v.g();
            }
            if (iQ > this.f3992i) {
                return new String(L(iQ, false), u.f4171b);
            }
            U(iQ);
            String str2 = new String(this.f3991h, this.f3994k, iQ, u.f4171b);
            this.f3994k += iQ;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public String B() throws IOException {
            byte[] bArrL;
            int iQ = Q();
            int i10 = this.f3994k;
            int i11 = this.f3992i;
            if (iQ <= i11 - i10 && iQ > 0) {
                bArrL = this.f3991h;
                this.f3994k = i10 + iQ;
            } else {
                if (iQ == 0) {
                    return "";
                }
                if (iQ < 0) {
                    throw v.g();
                }
                i10 = 0;
                if (iQ <= i11) {
                    U(iQ);
                    bArrL = this.f3991h;
                    this.f3994k = iQ;
                } else {
                    bArrL = L(iQ, false);
                }
            }
            return k1.a(bArrL, i10, iQ);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int C() throws java.io.IOException {
            if (f()) {
                this.f3995l = 0;
                return 0;
            }
            int iQ = Q();
            this.f3995l = iQ;
            if (l1.a(iQ) != 0) {
                return this.f3995l;
            }
            throw v.c();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int D() throws java.io.IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long E() throws java.io.IOException {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public boolean F(int i10) throws java.io.IOException {
            int iB = l1.b(i10);
            if (iB == 0) {
                Y();
                return true;
            }
            if (iB == 1) {
                W(8);
                return true;
            }
            if (iB == 2) {
                W(Q());
                return true;
            }
            if (iB == 3) {
                G();
                a(l1.c(l1.a(i10), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw v.e();
            }
            W(4);
            return true;
        }

        public byte K() throws java.io.IOException {
            if (this.f3994k == this.f3992i) {
                U(1);
            }
            byte[] bArr = this.f3991h;
            int i10 = this.f3994k;
            this.f3994k = i10 + 1;
            return bArr[i10];
        }

        public int O() throws java.io.IOException {
            int i10 = this.f3994k;
            if (this.f3992i - i10 < 4) {
                U(4);
                i10 = this.f3994k;
            }
            byte[] bArr = this.f3991h;
            this.f3994k = i10 + 4;
            return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
        }

        public long P() throws java.io.IOException {
            int i10 = this.f3994k;
            if (this.f3992i - i10 < 8) {
                U(8);
                i10 = this.f3994k;
            }
            byte[] bArr = this.f3991h;
            this.f3994k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public int Q() throws java.io.IOException {
            int i10;
            int i11 = this.f3994k;
            int i12 = this.f3992i;
            if (i12 != i11) {
                byte[] bArr = this.f3991h;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f3994k = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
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
                    this.f3994k = i14;
                    return i10;
                }
            }
            return (int) S();
        }

        public long R() throws java.io.IOException {
            return S();
        }

        long S() throws java.io.IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bK = K();
                j10 |= ((long) (bK & ByteCompanionObject.MAX_VALUE)) << i10;
                if ((bK & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j10;
                }
            }
            throw v.f();
        }

        public void W(int i10) throws java.io.IOException {
            int i11 = this.f3992i;
            int i12 = this.f3994k;
            if (i10 > i11 - i12 || i10 < 0) {
                X(i10);
            } else {
                this.f3994k = i12 + i10;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public void a(int i10) throws v {
            if (this.f3995l != i10) {
                throw v.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int e() {
            return this.f3996m + this.f3994k;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public boolean f() throws java.io.IOException {
            return this.f3994k == this.f3992i && !b0(1);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public void l(int i10) {
            this.f3997n = i10;
            T();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int m(int i10) throws v {
            if (i10 < 0) {
                throw v.g();
            }
            int i11 = i10 + this.f3996m + this.f3994k;
            if (i11 < 0) {
                throw v.h();
            }
            int i12 = this.f3997n;
            if (i11 > i12) {
                throw v.m();
            }
            this.f3997n = i11;
            T();
            return i12;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public boolean n() throws java.io.IOException {
            return R() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public f o() throws java.io.IOException {
            int iQ = Q();
            int i10 = this.f3992i;
            int i11 = this.f3994k;
            if (iQ <= i10 - i11 && iQ > 0) {
                f fVarP = f.p(this.f3991h, i11, iQ);
                this.f3994k += iQ;
                return fVarP;
            }
            if (iQ == 0) {
                return f.f3964q;
            }
            if (iQ >= 0) {
                return J(iQ);
            }
            throw v.g();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public double p() throws java.io.IOException {
            return Double.longBitsToDouble(P());
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int q() throws java.io.IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int r() throws java.io.IOException {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long s() throws java.io.IOException {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public float t() throws java.io.IOException {
            return Float.intBitsToFloat(O());
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int u() throws java.io.IOException {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long v() throws java.io.IOException {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int w() throws java.io.IOException {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long x() throws java.io.IOException {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int y() throws java.io.IOException {
            return g.c(Q());
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long z() throws java.io.IOException {
            return g.d(R());
        }

        private c(InputStream inputStream, int i10) {
            super();
            this.f3997n = IntCompanionObject.MAX_VALUE;
            u.b(inputStream, "input");
            this.f3990g = inputStream;
            this.f3991h = new byte[i10];
            this.f3992i = 0;
            this.f3994k = 0;
            this.f3996m = 0;
        }
    }

    public static int c(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long d(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static g g(InputStream inputStream) {
        return h(inputStream, 4096);
    }

    public static g h(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? i(u.f4173d) : new c(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static g i(byte[] bArr) {
        return j(bArr, 0, bArr.length);
    }

    public static g j(byte[] bArr, int i10, int i11) {
        return k(bArr, i10, i11, false);
    }

    static g k(byte[] bArr, int i10, int i11, boolean z10) {
        b bVar = new b(bArr, i10, i11, z10);
        try {
            bVar.m(i11);
            return bVar;
        } catch (v e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract String A() throws java.io.IOException;

    public abstract String B() throws IOException;

    public abstract int C() throws java.io.IOException;

    public abstract int D() throws java.io.IOException;

    public abstract long E() throws java.io.IOException;

    public abstract boolean F(int i10) throws java.io.IOException;

    public void G() throws java.io.IOException {
        boolean zF;
        do {
            int iC = C();
            if (iC == 0) {
                return;
            }
            b();
            this.f3976a++;
            zF = F(iC);
            this.f3976a--;
        } while (zF);
    }

    public abstract void a(int i10) throws v;

    public void b() throws v {
        if (this.f3976a >= this.f3977b) {
            throw v.i();
        }
    }

    public abstract int e();

    public abstract boolean f() throws java.io.IOException;

    public abstract void l(int i10);

    public abstract int m(int i10) throws v;

    public abstract boolean n() throws java.io.IOException;

    public abstract f o() throws java.io.IOException;

    public abstract double p() throws java.io.IOException;

    public abstract int q() throws java.io.IOException;

    public abstract int r() throws java.io.IOException;

    public abstract long s() throws java.io.IOException;

    public abstract float t() throws java.io.IOException;

    public abstract int u() throws java.io.IOException;

    public abstract long v() throws java.io.IOException;

    public abstract int w() throws java.io.IOException;

    public abstract long x() throws java.io.IOException;

    public abstract int y() throws java.io.IOException;

    public abstract long z() throws java.io.IOException;

    private g() {
        this.f3977b = f3975f;
        this.f3978c = IntCompanionObject.MAX_VALUE;
        this.f3980e = false;
    }
}
