package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.KotlinVersion;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f4758c = Logger.getLogger(i.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f4759d = h1.B();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    j f4760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4761b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class b extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final byte[] f4762e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f4763f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f4764g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f4765h;

        b(int i10) {
            super();
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f4762e = bArr;
            this.f4763f = bArr.length;
        }

        final void H0(byte b10) {
            byte[] bArr = this.f4762e;
            int i10 = this.f4764g;
            this.f4764g = i10 + 1;
            bArr[i10] = b10;
            this.f4765h++;
        }

        final void I0(int i10) {
            byte[] bArr = this.f4762e;
            int i11 = this.f4764g;
            int i12 = i11 + 1;
            this.f4764g = i12;
            bArr[i11] = (byte) (i10 & KotlinVersion.MAX_COMPONENT_VALUE);
            int i13 = i11 + 2;
            this.f4764g = i13;
            bArr[i12] = (byte) ((i10 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
            int i14 = i11 + 3;
            this.f4764g = i14;
            bArr[i13] = (byte) ((i10 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f4764g = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f4765h += 4;
        }

        final void J0(long j10) {
            byte[] bArr = this.f4762e;
            int i10 = this.f4764g;
            int i11 = i10 + 1;
            this.f4764g = i11;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f4764g = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f4764g = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f4764g = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f4764g = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & KotlinVersion.MAX_COMPONENT_VALUE);
            int i16 = i10 + 6;
            this.f4764g = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & KotlinVersion.MAX_COMPONENT_VALUE);
            int i17 = i10 + 7;
            this.f4764g = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f4764g = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f4765h += 8;
        }

        final void K0(int i10) {
            if (i10 >= 0) {
                M0(i10);
            } else {
                N0(i10);
            }
        }

        final void L0(int i10, int i11) {
            M0(j1.c(i10, i11));
        }

        final void M0(int i10) {
            if (!i.f4759d) {
                while ((i10 & (-128)) != 0) {
                    byte[] bArr = this.f4762e;
                    int i11 = this.f4764g;
                    this.f4764g = i11 + 1;
                    bArr[i11] = (byte) ((i10 | Uuid.SIZE_BITS) & KotlinVersion.MAX_COMPONENT_VALUE);
                    this.f4765h++;
                    i10 >>>= 7;
                }
                byte[] bArr2 = this.f4762e;
                int i12 = this.f4764g;
                this.f4764g = i12 + 1;
                bArr2[i12] = (byte) i10;
                this.f4765h++;
                return;
            }
            long j10 = this.f4764g;
            while ((i10 & (-128)) != 0) {
                byte[] bArr3 = this.f4762e;
                int i13 = this.f4764g;
                this.f4764g = i13 + 1;
                h1.H(bArr3, i13, (byte) ((i10 | Uuid.SIZE_BITS) & KotlinVersion.MAX_COMPONENT_VALUE));
                i10 >>>= 7;
            }
            byte[] bArr4 = this.f4762e;
            int i14 = this.f4764g;
            this.f4764g = i14 + 1;
            h1.H(bArr4, i14, (byte) i10);
            this.f4765h += (int) (((long) this.f4764g) - j10);
        }

        final void N0(long j10) {
            if (!i.f4759d) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f4762e;
                    int i10 = this.f4764g;
                    this.f4764g = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) | Uuid.SIZE_BITS) & KotlinVersion.MAX_COMPONENT_VALUE);
                    this.f4765h++;
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f4762e;
                int i11 = this.f4764g;
                this.f4764g = i11 + 1;
                bArr2[i11] = (byte) j10;
                this.f4765h++;
                return;
            }
            long j11 = this.f4764g;
            while ((j10 & (-128)) != 0) {
                byte[] bArr3 = this.f4762e;
                int i12 = this.f4764g;
                this.f4764g = i12 + 1;
                h1.H(bArr3, i12, (byte) ((((int) j10) | Uuid.SIZE_BITS) & KotlinVersion.MAX_COMPONENT_VALUE));
                j10 >>>= 7;
            }
            byte[] bArr4 = this.f4762e;
            int i13 = this.f4764g;
            this.f4764g = i13 + 1;
            h1.H(bArr4, i13, (byte) j10);
            this.f4765h += (int) (((long) this.f4764g) - j11);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class c extends IOException {
        c(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class d extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final OutputStream f4766i;

        d(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f4766i = outputStream;
        }

        private void O0() throws IOException {
            this.f4766i.write(this.f4762e, 0, this.f4764g);
            this.f4764g = 0;
        }

        private void P0(int i10) throws IOException {
            if (this.f4763f - this.f4764g < i10) {
                O0();
            }
        }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void B0(int i10, String str) throws T {
        try {
            C0(i10, 2);
            V0(str);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void C0(int i10, int i11) throws T {
            E0(j1.c(i10, i11));
        
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void D0(int i10, int i11) throws T {
        try {
            P0(20);
            L0(i10, 0);
            M0(i11);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void E0(int i10) throws T {
        try {
            P0(5);
            M0(i10);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void F0(int i10, long j10) throws T {
        try {
            P0(20);
            L0(i10, 0);
            N0(j10);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void G0(long j10) throws T {
        try {
            P0(10);
            N0(j10);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        public void Q0(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f4763f;
            int i13 = this.f4764g;
            if (i12 - i13 >= i11) {
                System.arraycopy(bArr, i10, this.f4762e, i13, i11);
                this.f4764g += i11;
                this.f4765h += i11;
                return;
            }
            int i14 = i12 - i13;
            System.arraycopy(bArr, i10, this.f4762e, i13, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f4764g = this.f4763f;
            this.f4765h += i14;
            O0();
            if (i16 <= this.f4763f) {
                System.arraycopy(bArr, i15, this.f4762e, 0, i16);
                this.f4764g = i16;
            } else {
                this.f4766i.write(bArr, i15, i16);
            }
            this.f4765h += i16;
        }

        public void R0(f fVar) throws IOException {
            E0(fVar.size());
            fVar.B(this);
        }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void S() throws T {
        try {
            if (this.f4764g > 0) {
                O0();
            }
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        public void S0(int i10, j0 j0Var) throws IOException {
            C0(i10, 2);
            T0(j0Var);
        }

        public void T0(j0 j0Var) throws IOException {
            E0(j0Var.b());
            j0Var.d(this);
        }

        void U0(j0 j0Var, y0 y0Var) throws IOException {
            E0(((androidx.glance.appwidget.protobuf.a) j0Var).g(y0Var));
            y0Var.h(j0Var, this.f4760a);
        }

        public void V0(String str) throws IOException {
            int iC;
            try {
                int length = str.length() * 3;
                int iN = i.N(length);
                int i10 = iN + length;
                int i11 = this.f4763f;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int iB = i1.b(str, bArr, 0, length);
                    E0(iB);
                    a(bArr, 0, iB);
                    return;
                }
                if (i10 > i11 - this.f4764g) {
                    O0();
                }
                int iN2 = i.N(str.length());
                int i12 = this.f4764g;
                try {
                    if (iN2 == iN) {
                        int i13 = i12 + iN2;
                        this.f4764g = i13;
                        int iB2 = i1.b(str, this.f4762e, i13, this.f4763f - i13);
                        this.f4764g = i12;
                        iC = (iB2 - i12) - iN2;
                        M0(iC);
                        this.f4764g = iB2;
                    } else {
                        iC = i1.c(str);
                        M0(iC);
                        this.f4764g = i1.b(str, this.f4762e, this.f4764g, iC);
                    }
                    this.f4765h += iC;
                } catch (i1.d e10) {
                    this.f4765h -= this.f4764g - i12;
                    this.f4764g = i12;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new c(e11);
                }
            } catch (i1.d e12) {
                T(str, e12);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void W(byte b10) throws T {
        try {
            if (this.f4764g == this.f4763f) {
                O0();
            }
            H0(b10);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void X(int i10, boolean z10) throws T {
        try {
            P0(11);
            L0(i10, 0);
            H0(z10 ? (byte) 1 : (byte) 0);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void Z(int i10, f fVar) throws T {
        try {
            C0(i10, 2);
            R0(fVar);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i, androidx.glance.appwidget.protobuf.e
        public void a(byte[] bArr, int i10, int i11) throws IOException {
            Q0(bArr, i10, i11);
        }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void e0(int i10, int i11) throws T {
        try {
            P0(14);
            L0(i10, 5);
            I0(i11);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void f0(int i10) throws T {
        try {
            P0(4);
            I0(i10);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void g0(int i10, long j10) throws T {
        try {
            P0(18);
            L0(i10, 1);
            J0(j10);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void h0(long j10) throws T {
        try {
            P0(8);
            J0(j10);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void m0(int i10, int i11) throws T {
        try {
            P0(20);
            L0(i10, 0);
            K0(i11);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void n0(int i10) throws T {
            if (i10 >= 0) {
                E0(i10);
            } else {
                G0(i10);
            }
        
    }

        @Override // androidx.glance.appwidget.protobuf.i
        <T extends Throwable> void q0(int i10, j0 j0Var, y0 y0Var) throws T {
        try {
            C0(i10, 2);
            U0(j0Var, y0Var);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void r0(int i10, j0 j0Var) throws T {
        try {
            C0(1, 3);
            D0(2, i10);
            S0(3, j0Var);
            C0(1, 4);
        
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

        @Override // androidx.glance.appwidget.protobuf.i
        public <T extends Throwable> void s0(int i10, f fVar) throws T {
            C0(1, 3);
            D0(2, i10);
            Z(3, fVar);
            C0(1, 4);
        
    }
    }

    public static int A(int i10, f fVar) {
        return (L(1) * 2) + M(2, i10) + e(3, fVar);
    }

    public static int B(int i10, int i11) {
        return L(i10) + C(i11);
    }

    public static int C(int i10) {
        return 4;
    }

    public static int D(int i10, long j10) {
        return L(i10) + E(j10);
    }

    public static int E(long j10) {
        return 8;
    }

    public static int F(int i10, int i11) {
        return L(i10) + G(i11);
    }

    public static int G(int i10) {
        return N(Q(i10));
    }

    public static int H(int i10, long j10) {
        return L(i10) + I(j10);
    }

    public static int I(long j10) {
        return P(R(j10));
    }

    public static int J(int i10, String str) {
        return L(i10) + K(str);
    }

    public static int K(String str) {
        int length;
        try {
            length = i1.c(str);
        } catch (i1.d unused) {
            length = str.getBytes(u.f4891b).length;
        }
        return w(length);
    }

    public static int L(int i10) {
        return N(j1.c(i10, 0));
    }

    public static int M(int i10, int i11) {
        return L(i10) + N(i11);
    }

    public static int N(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int O(int i10, long j10) {
        return L(i10) + P(j10);
    }

    public static int P(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public static int Q(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    public static long R(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    public static i V(OutputStream outputStream, int i10) {
        return new d(outputStream, i10);
    }

    public static int c(int i10, boolean z10) {
        return L(i10) + d(z10);
    }

    public static int d(boolean z10) {
        return 1;
    }

    public static int e(int i10, f fVar) {
        return L(i10) + f(fVar);
    }

    public static int f(f fVar) {
        return w(fVar.size());
    }

    public static int g(int i10, double d10) {
        return L(i10) + h(d10);
    }

    public static int h(double d10) {
        return 8;
    }

    public static int i(int i10, int i11) {
        return L(i10) + j(i11);
    }

    public static int j(int i10) {
        return t(i10);
    }

    public static int k(int i10, int i11) {
        return L(i10) + l(i11);
    }

    public static int l(int i10) {
        return 4;
    }

    public static int m(int i10, long j10) {
        return L(i10) + n(j10);
    }

    public static int n(long j10) {
        return 8;
    }

    public static int o(int i10, float f10) {
        return L(i10) + p(f10);
    }

    public static int p(float f10) {
        return 4;
    }

    static int q(int i10, j0 j0Var, y0 y0Var) {
        return (L(i10) * 2) + r(j0Var, y0Var);
    }

    static int r(j0 j0Var, y0 y0Var) {
        return ((androidx.glance.appwidget.protobuf.a) j0Var).g(y0Var);
    }

    public static int s(int i10, int i11) {
        return L(i10) + t(i11);
    }

    public static int t(int i10) {
        return P(i10);
    }

    public static int u(int i10, long j10) {
        return L(i10) + v(j10);
    }

    public static int v(long j10) {
        return P(j10);
    }

    static int w(int i10) {
        return N(i10) + i10;
    }

    static int x(int i10, j0 j0Var, y0 y0Var) {
        return L(i10) + y(j0Var, y0Var);
    }

    static int y(j0 j0Var, y0 y0Var) {
        return w(((androidx.glance.appwidget.protobuf.a) j0Var).g(y0Var));
    }

    static int z(int i10) {
        if (i10 > 4096) {
            return 4096;
        }
        return i10;
    }

    public final void A0(long j10) {
        G0(R(j10));
    }

    public abstract <T extends Throwable> void B0(int i10, String str) throws T;

    public abstract <T extends Throwable> void C0(int i10, int i11) throws T;

    public abstract <T extends Throwable> void D0(int i10, int i11) throws T;

    public abstract <T extends Throwable> void E0(int i10) throws T;

    public abstract <T extends Throwable> void F0(int i10, long j10) throws T;

    public abstract <T extends Throwable> void G0(long j10) throws T;

    public abstract <T extends Throwable> void S() throws T;

    final void T(String str, i1.d dVar) throws IOException {
        f4758c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(u.f4891b);
        try {
            E0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new c(e10);
        }
    }

    boolean U() {
        return this.f4761b;
    }

    public abstract <T extends Throwable> void W(byte b10) throws T;

    public abstract <T extends Throwable> void X(int i10, boolean z10) throws T;

    public final void Y(boolean z10) {
        W(z10 ? (byte) 1 : (byte) 0);
    }

    public abstract <T extends Throwable> void Z(int i10, f fVar) throws T;

    @Override // androidx.glance.appwidget.protobuf.e
    public abstract void a(byte[] bArr, int i10, int i11) throws IOException;

    public final void a0(int i10, double d10) {
        g0(i10, Double.doubleToRawLongBits(d10));
    }

    public final void b0(double d10) {
        h0(Double.doubleToRawLongBits(d10));
    }

    public final void c0(int i10, int i11) {
        m0(i10, i11);
    }

    public final void d0(int i10) {
        n0(i10);
    }

    public abstract <T extends Throwable> void e0(int i10, int i11) throws T;

    public abstract <T extends Throwable> void f0(int i10) throws T;

    public abstract <T extends Throwable> void g0(int i10, long j10) throws T;

    public abstract <T extends Throwable> void h0(long j10) throws T;

    public final void i0(int i10, float f10) {
        e0(i10, Float.floatToRawIntBits(f10));
    }

    public final void j0(float f10) {
        f0(Float.floatToRawIntBits(f10));
    }

    final void k0(int i10, j0 j0Var, y0 y0Var) {
        C0(i10, 3);
        l0(j0Var, y0Var);
        C0(i10, 4);
    }

    final void l0(j0 j0Var, y0 y0Var) {
        y0Var.h(j0Var, this.f4760a);
    }

    public abstract <T extends Throwable> void m0(int i10, int i11) throws T;

    public abstract <T extends Throwable> void n0(int i10) throws T;

    public final void o0(int i10, long j10) {
        F0(i10, j10);
    }

    public final void p0(long j10) {
        G0(j10);
    }

    abstract <T extends Throwable> void q0(int i10, j0 j0Var, y0 y0Var) throws T;

    public abstract <T extends Throwable> void r0(int i10, j0 j0Var) throws T;

    public abstract <T extends Throwable> void s0(int i10, f fVar) throws T;

    public final void t0(int i10, int i11) {
        e0(i10, i11);
    }

    public final void u0(int i10) {
        f0(i10);
    }

    public final void v0(int i10, long j10) {
        g0(i10, j10);
    }

    public final void w0(long j10) {
        h0(j10);
    }

    public final void x0(int i10, int i11) {
        D0(i10, Q(i11));
    }

    public final void y0(int i10) {
        E0(Q(i10));
    }

    public final void z0(int i10, long j10) {
        F0(i10, R(j10));
    }

    private i() {
    }
}
