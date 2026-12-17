package androidx.glance.appwidget.protobuf;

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
    private static volatile int f4705f = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f4706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f4708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    h f4709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4710e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b extends g {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f4711g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f4712h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f4713i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f4714j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f4715k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f4716l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f4717m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f4718n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f4719o;

        private void O() {
            int i10 = this.f4713i + this.f4714j;
            this.f4713i = i10;
            int i11 = i10 - this.f4716l;
            int i12 = this.f4719o;
            if (i11 <= i12) {
                this.f4714j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f4714j = i13;
            this.f4713i = i10 - i13;
        }

        private void Q() throws v {
            if (this.f4713i - this.f4715k >= 10) {
                R();
            } else {
                S();
            }
        }

        private void R() throws v {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f4711g;
                int i11 = this.f4715k;
                this.f4715k = i11 + 1;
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

        @Override // androidx.glance.appwidget.protobuf.g
        public String A() throws v {
            int iL = L();
            if (iL > 0) {
                int i10 = this.f4713i;
                int i11 = this.f4715k;
                if (iL <= i10 - i11) {
                    String str = new String(this.f4711g, i11, iL, u.f4891b);
                    this.f4715k += iL;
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

        @Override // androidx.glance.appwidget.protobuf.g
        public String B() throws v {
            int iL = L();
            if (iL > 0) {
                int i10 = this.f4713i;
                int i11 = this.f4715k;
                if (iL <= i10 - i11) {
                    String strA = i1.a(this.f4711g, i11, iL);
                    this.f4715k += iL;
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

        @Override // androidx.glance.appwidget.protobuf.g
        public int C() throws v {
            if (f()) {
                this.f4717m = 0;
                return 0;
            }
            int iL = L();
            this.f4717m = iL;
            if (j1.a(iL) != 0) {
                return this.f4717m;
            }
            throw v.c();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int D() {
            return L();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public long E() {
            return M();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public boolean F(int i10) throws v {
            int iB = j1.b(i10);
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
                a(j1.c(j1.a(i10), 4));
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
            int i10 = this.f4715k;
            if (i10 == this.f4713i) {
                throw v.m();
            }
            byte[] bArr = this.f4711g;
            this.f4715k = i10 + 1;
            return bArr[i10];
        }

        public byte[] I(int i10) throws v {
            if (i10 > 0) {
                int i11 = this.f4713i;
                int i12 = this.f4715k;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f4715k = i13;
                    return Arrays.copyOfRange(this.f4711g, i12, i13);
                }
            }
            if (i10 > 0) {
                throw v.m();
            }
            if (i10 == 0) {
                return u.f4893d;
            }
            throw v.g();
        }

        public int J() throws v {
            int i10 = this.f4715k;
            if (this.f4713i - i10 < 4) {
                throw v.m();
            }
            byte[] bArr = this.f4711g;
            this.f4715k = i10 + 4;
            return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
        }

        public long K() throws v {
            int i10 = this.f4715k;
            if (this.f4713i - i10 < 8) {
                throw v.m();
            }
            byte[] bArr = this.f4711g;
            this.f4715k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public int L() {
            try {
            int i10;
            int i11 = this.f4715k;
            int i12 = this.f4713i;
            if (i12 != i11) {
                byte[] bArr = this.f4711g;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f4715k = i13;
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
                    this.f4715k = i14;
                    return i10;
                }
            }
            return (int) N();
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        public long M() {
            try {
                return N();
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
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
                int i11 = this.f4713i;
                int i12 = this.f4715k;
                if (i10 <= i11 - i12) {
                    this.f4715k = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw v.m();
            }
            throw v.g();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public void a(int i10) throws v {
            if (this.f4717m != i10) {
                throw v.b();
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int e() {
            return this.f4715k - this.f4716l;
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public boolean f() {
            return this.f4715k == this.f4713i;
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public void l(int i10) {
            this.f4719o = i10;
            O();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int m(int i10) throws v {
            if (i10 < 0) {
                throw v.g();
            }
            int iE = i10 + e();
            if (iE < 0) {
                throw v.h();
            }
            int i11 = this.f4719o;
            if (iE > i11) {
                throw v.m();
            }
            this.f4719o = iE;
            O();
            return i11;
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public boolean n() {
            return M() != 0;
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public f o() {
            try {
            int iL = L();
            if (iL > 0) {
                int i10 = this.f4713i;
                int i11 = this.f4715k;
                if (iL <= i10 - i11) {
                    f fVarA = (this.f4712h && this.f4718n) ? f.A(this.f4711g, i11, iL) : f.p(this.f4711g, i11, iL);
                    this.f4715k += iL;
                    return fVarA;
                }
            }
            return iL == 0 ? f.f4689q : f.z(I(iL));
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public double p() {
            try {
            return Double.longBitsToDouble(K());
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int q() {
            return L();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int r() {
            try {
            return J();
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public long s() {
            try {
            return K();
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public float t() {
            try {
            return Float.intBitsToFloat(J());
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int u() {
            return L();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public long v() {
            return M();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int w() {
            try {
            return J();
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public long x() {
            try {
            return K();
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int y() {
            return g.c(L());
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public long z() {
            return g.d(M());
        }

        private b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f4719o = IntCompanionObject.MAX_VALUE;
            this.f4711g = bArr;
            this.f4713i = i11 + i10;
            this.f4715k = i10;
            this.f4716l = i10;
            this.f4712h = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c extends g {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final InputStream f4720g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final byte[] f4721h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f4722i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f4723j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f4724k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f4725l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f4726m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f4727n;

        private static int H(InputStream inputStream) throws v {
            try {
                return inputStream.available();
            } catch (IOException failure) {
                throw c.__nativeRethrowIOException$R967(failure);
            }
        }

        private static int I(InputStream inputStream, byte[] bArr, int i10, int i11) throws v {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (IOException failure) {
                throw c.__nativeRethrowIOException$R967(failure);
            }
        }

        private f J(int i10) throws IOException {
            byte[] bArrM = M(i10);
            if (bArrM != null) {
                return f.m(bArrM);
            }
            int i11 = this.f4724k;
            int i12 = this.f4722i;
            int length = i12 - i11;
            this.f4726m += i12;
            this.f4724k = 0;
            this.f4722i = 0;
            List<byte[]> listN = N(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f4721h, i11, bArr, 0, length);
            for (byte[] bArr2 : listN) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return f.z(bArr);
        }

        private byte[] L(int i10, boolean z10) throws IOException {
            byte[] bArrM = M(i10);
            if (bArrM != null) {
                return z10 ? (byte[]) bArrM.clone() : bArrM;
            }
            int i11 = this.f4724k;
            int i12 = this.f4722i;
            int length = i12 - i11;
            this.f4726m += i12;
            this.f4724k = 0;
            this.f4722i = 0;
            List<byte[]> listN = N(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f4721h, i11, bArr, 0, length);
            for (byte[] bArr2 : listN) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] M(int i10) throws v {
            if (i10 == 0) {
                return u.f4893d;
            }
            if (i10 < 0) {
                throw v.g();
            }
            int i11 = this.f4726m;
            int i12 = this.f4724k;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f4708c > 0) {
                throw v.l();
            }
            int i14 = this.f4727n;
            if (i13 > i14) {
                W((i14 - i11) - i12);
                throw v.m();
            }
            int i15 = this.f4722i - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > H(this.f4720g)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f4721h, this.f4724k, bArr, 0, i15);
            this.f4726m += this.f4722i;
            this.f4724k = 0;
            this.f4722i = 0;
            while (i15 < i10) {
                int I = I(this.f4720g, bArr, i15, i10 - i15);
                if (I == -1) {
                    throw v.m();
                }
                this.f4726m += I;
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
                    int i12 = this.f4720g.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw v.m();
                    }
                    this.f4726m += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void T() {
            int i10 = this.f4722i + this.f4723j;
            this.f4722i = i10;
            int i11 = this.f4726m + i10;
            int i12 = this.f4727n;
            if (i11 <= i12) {
                this.f4723j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f4723j = i13;
            this.f4722i = i10 - i13;
        }

        private void U(int i10) throws v {
            if (b0(i10)) {
                return;
            }
            if (i10 <= (this.f4708c - this.f4726m) - this.f4724k) {
                throw v.m();
            }
            throw v.l();
        }

        private static long V(InputStream inputStream, long j10) throws v {
            try {
                return inputStream.skip(j10);
            } catch (IOException failure) {
                throw c.__nativeRethrowIOException$R967(failure);
            }
        }

        private void X(int i10) throws v {
            if (i10 < 0) {
                throw v.g();
            }
            int i11 = this.f4726m;
            int i12 = this.f4724k;
            int i13 = i11 + i12 + i10;
            int i14 = this.f4727n;
            if (i13 > i14) {
                W((i14 - i11) - i12);
                throw v.m();
            }
            this.f4726m = i11 + i12;
            int i15 = this.f4722i - i12;
            this.f4722i = 0;
            this.f4724k = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jV = V(this.f4720g, j10);
                    if (jV < 0 || jV > j10) {
                        throw new IllegalStateException(this.f4720g.getClass() + "#skip returned invalid result: " + jV + "\nThe InputStream implementation is buggy.");
                    }
                    if (jV == 0) {
                        break;
                    } else {
                        i15 += (int) jV;
                    }
                } catch (Throwable th) {
                    this.f4726m += i15;
                    T();
                    throw th;
                }
            }
            this.f4726m += i15;
            T();
            if (i15 >= i10) {
                return;
            }
            int i16 = this.f4722i;
            int i17 = i16 - this.f4724k;
            this.f4724k = i16;
            U(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.f4722i;
                if (i18 <= i19) {
                    this.f4724k = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f4724k = i19;
                    U(1);
                }
            }
        }

        private void Y() throws v {
            if (this.f4722i - this.f4724k >= 10) {
                Z();
            } else {
                a0();
            }
        }

        private void Z() throws v {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f4721h;
                int i11 = this.f4724k;
                this.f4724k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw v.f();
        }

        private void a0() throws v {
            for (int i10 = 0; i10 < 10; i10++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw v.f();
        }

        private boolean b0(int i10) throws v {
            int i11 = this.f4724k;
            int i12 = i11 + i10;
            int i13 = this.f4722i;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.f4708c;
            int i15 = this.f4726m;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.f4727n) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f4721h;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f4726m += i11;
                this.f4722i -= i11;
                this.f4724k = 0;
            }
            InputStream inputStream = this.f4720g;
            byte[] bArr2 = this.f4721h;
            int i16 = this.f4722i;
            int I = I(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.f4708c - this.f4726m) - i16));
            if (I == 0 || I < -1 || I > this.f4721h.length) {
                throw new IllegalStateException(this.f4720g.getClass() + "#read(byte[]) returned invalid result: " + I + "\nThe InputStream implementation is buggy.");
            }
            if (I <= 0) {
                return false;
            }
            this.f4722i += I;
            T();
            if (this.f4722i >= i10) {
                return true;
            }
            return b0(i10);
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public String A() throws v {
            try {
            int iQ = Q();
            if (iQ > 0) {
                int i10 = this.f4722i;
                int i11 = this.f4724k;
                if (iQ <= i10 - i11) {
                    String str = new String(this.f4721h, i11, iQ, u.f4891b);
                    this.f4724k += iQ;
                    return str;
                }
            }
            if (iQ == 0) {
                return "";
            }
            if (iQ < 0) {
                throw v.g();
            }
            if (iQ > this.f4722i) {
                return new String(L(iQ, false), u.f4891b);
            }
            U(iQ);
            String str2 = new String(this.f4721h, this.f4724k, iQ, u.f4891b);
            this.f4724k += iQ;
            return str2;
        
            } catch (IOException failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public String B() {
            try {
            byte[] bArrL;
            int iQ = Q();
            int i10 = this.f4724k;
            int i11 = this.f4722i;
            if (iQ <= i11 - i10 && iQ > 0) {
                bArrL = this.f4721h;
                this.f4724k = i10 + iQ;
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
                    bArrL = this.f4721h;
                    this.f4724k = iQ;
                } else {
                    bArrL = L(iQ, false);
                }
            }
            return i1.a(bArrL, i10, iQ);
        
            } catch (IOException failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @SuppressWarnings("unchecked")
        private static <E extends Throwable> RuntimeException __nativeRethrow$R967(Throwable failure) throws E {
            throw (E) failure;
        }

        private static RuntimeException __nativeRethrowIOException$R967(IOException failure) {
            if (failure instanceof v) {
                ((v) failure).j();
            }
            throw c.<RuntimeException>__nativeRethrow$R967(failure);
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int C() throws v {
            if (f()) {
                this.f4725l = 0;
                return 0;
            }
            int iQ = Q();
            this.f4725l = iQ;
            if (j1.a(iQ) != 0) {
                return this.f4725l;
            }
            throw v.c();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int D() {
            return Q();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public long E() {
            return R();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public boolean F(int i10) throws v {
            int iB = j1.b(i10);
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
                a(j1.c(j1.a(i10), 4));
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

        public byte K() throws v {
            if (this.f4724k == this.f4722i) {
                U(1);
            }
            byte[] bArr = this.f4721h;
            int i10 = this.f4724k;
            this.f4724k = i10 + 1;
            return bArr[i10];
        }

        public int O() throws v {
            int i10 = this.f4724k;
            if (this.f4722i - i10 < 4) {
                U(4);
                i10 = this.f4724k;
            }
            byte[] bArr = this.f4721h;
            this.f4724k = i10 + 4;
            return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
        }

        public long P() throws v {
            int i10 = this.f4724k;
            if (this.f4722i - i10 < 8) {
                U(8);
                i10 = this.f4724k;
            }
            byte[] bArr = this.f4721h;
            this.f4724k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public int Q() {
            try {
            int i10;
            int i11 = this.f4724k;
            int i12 = this.f4722i;
            if (i12 != i11) {
                byte[] bArr = this.f4721h;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f4724k = i13;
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
                    this.f4724k = i14;
                    return i10;
                }
            }
            return (int) S();
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        public long R() {
            try {
                return S();
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        long S() throws v {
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

        public void W(int i10) throws v {
            int i11 = this.f4722i;
            int i12 = this.f4724k;
            if (i10 > i11 - i12 || i10 < 0) {
                X(i10);
            } else {
                this.f4724k = i12 + i10;
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public void a(int i10) throws v {
            if (this.f4725l != i10) {
                throw v.b();
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int e() {
            return this.f4726m + this.f4724k;
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public boolean f() {
            try {
            return this.f4724k == this.f4722i && !b0(1);
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public void l(int i10) {
            this.f4727n = i10;
            T();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int m(int i10) throws v {
            if (i10 < 0) {
                throw v.g();
            }
            int i11 = i10 + this.f4726m + this.f4724k;
            if (i11 < 0) {
                throw v.h();
            }
            int i12 = this.f4727n;
            if (i11 > i12) {
                throw v.m();
            }
            this.f4727n = i11;
            T();
            return i12;
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public boolean n() {
            return R() != 0;
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public f o() throws v {
            try {
            int iQ = Q();
            int i10 = this.f4722i;
            int i11 = this.f4724k;
            if (iQ <= i10 - i11 && iQ > 0) {
                f fVarP = f.p(this.f4721h, i11, iQ);
                this.f4724k += iQ;
                return fVarP;
            }
            if (iQ == 0) {
                return f.f4689q;
            }
            if (iQ >= 0) {
                return J(iQ);
            }
            throw v.g();
        
            } catch (IOException failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public double p() {
            try {
            return Double.longBitsToDouble(P());
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int q() {
            return Q();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int r() {
            try {
            return O();
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public long s() {
            try {
            return P();
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public float t() {
            try {
            return Float.intBitsToFloat(O());
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int u() {
            return Q();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public long v() {
            return R();
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int w() {
            try {
            return O();
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public long x() {
            try {
            return P();
        
            } catch (v failure) {
                throw c.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int y() {
            return g.c(Q());
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public long z() {
            return g.d(R());
        }

        private c(InputStream inputStream, int i10) {
            super();
            this.f4727n = IntCompanionObject.MAX_VALUE;
            u.b(inputStream, "input");
            this.f4720g = inputStream;
            this.f4721h = new byte[i10];
            this.f4722i = 0;
            this.f4724k = 0;
            this.f4726m = 0;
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
            return inputStream == null ? i(u.f4893d) : new c(inputStream, i10);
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

    public abstract String A() throws v;

    public abstract String B() throws v;

    public abstract int C() throws v;

    public abstract int D();

    public abstract long E();

    public abstract boolean F(int i10) throws v;

    public void G() throws v {
        boolean zF;
        do {
            int iC = C();
            if (iC == 0) {
                return;
            }
            b();
            this.f4706a++;
            zF = F(iC);
            this.f4706a--;
        } while (zF);
    }

    public abstract void a(int i10) throws v;

    public void b() throws v {
        if (this.f4706a >= this.f4707b) {
            throw v.i();
        }
    }

    public abstract int e();

    public abstract boolean f();

    public abstract void l(int i10);

    public abstract int m(int i10) throws v;

    public abstract boolean n();

    public abstract f o() throws v;

    public abstract double p();

    public abstract int q();

    public abstract int r();

    public abstract long s();

    public abstract float t();

    public abstract int u();

    public abstract long v();

    public abstract int w();

    public abstract long x();

    public abstract int y();

    public abstract long z();

    private g() {
        this.f4707b = f4705f;
        this.f4708c = IntCompanionObject.MAX_VALUE;
        this.f4710e = false;
    }
}
