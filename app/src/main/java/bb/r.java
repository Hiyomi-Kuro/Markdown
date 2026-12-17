package bb;

import java.util.Spliterator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class r extends ib.i.d implements ib.q {
    private static final r J;
    public static ib.r K = new a();
    private int A;
    private int B;
    private r C;
    private int D;
    private r E;
    private int F;
    private int G;
    private byte H;
    private int I;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ib.d f6674r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6675s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f6676t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6677u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6678v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r f6679w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f6680x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6681y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6682z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Object c(ib.e eVar, ib.g gVar) throws ib.k {
            return j(eVar, gVar);
        }

        public r j(ib.e eVar, ib.g gVar) throws ib.k {
            return new r(eVar, gVar);
        }

    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends ib.i.c { // q ABI is restored after source compilation.
        private int A;
        private int B;
        private int D;
        private int F;
        private int G;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6703s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f6705u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f6706v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f6708x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f6709y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f6710z;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private List f6704t = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private r f6707w = r.X();
        private r C = r.X();
        private r E = r.X();

        private c() {
            w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        private static c u() {
            return new c();
        }

        static c q() { return u(); }

        private void v() {
            if ((this.f6703s & 1) != 1) {
                this.f6704t = new ArrayList(this.f6704t);
                this.f6703s |= 1;
            }
        }

        private void w() {
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
         // ib.p.a
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public c A(ib.e eVar, ib.g gVar) throws IOException {
            r partial = null;
            try {
                partial = (r) r.K.c(eVar, gVar);
            } catch (ib.k exception) {
                partial = (r) exception.a();
                throw exception;
            } finally {
                if (partial != null) {
                    z(partial);
                }
            }
            return this;
        }

        public c B(r rVar) {
            if ((this.f6703s & ConstantsKt.MINIMUM_BLOCK_SIZE) != 512 || this.C == r.X()) {
                this.C = rVar;
            } else {
                this.C = r.y0(this.C).z(rVar).s();
            }
            this.f6703s |= ConstantsKt.MINIMUM_BLOCK_SIZE;
            return this;
        }

        public c C(int i10) {
            this.f6703s |= 4096;
            this.F = i10;
            return this;
        }

        public c D(int i10) {
            this.f6703s |= 32;
            this.f6709y = i10;
            return this;
        }

        public c E(int i10) {
            this.f6703s |= ConstantsKt.DEFAULT_BUFFER_SIZE;
            this.G = i10;
            return this;
        }

        public c F(int i10) {
            this.f6703s |= 4;
            this.f6706v = i10;
            return this;
        }

        public c G(int i10) {
            this.f6703s |= 16;
            this.f6708x = i10;
            return this;
        }

        public c H(boolean z10) {
            this.f6703s |= 2;
            this.f6705u = z10;
            return this;
        }

        public c I(int i10) {
            this.f6703s |= Spliterator.IMMUTABLE;
            this.D = i10;
            return this;
        }

        public c J(int i10) {
            this.f6703s |= Spliterator.NONNULL;
            this.B = i10;
            return this;
        }

        public c K(int i10) {
            this.f6703s |= 64;
            this.f6710z = i10;
            return this;
        }

        public c L(int i10) {
            this.f6703s |= Uuid.SIZE_BITS;
            this.A = i10;
            return this;
        }

         // ib.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public r r() {
            r rVarS = s();
            if (rVarS.d()) {
                return rVarS;
            }
            throw ib.a.AbstractC0213a.i(rVarS);
        }

        public r s() {
            r rVar = new r(this);
            int i10 = this.f6703s;
            if ((i10 & 1) == 1) {
                this.f6704t = Collections.unmodifiableList(this.f6704t);
                this.f6703s &= -2;
            }
            rVar.f6676t = this.f6704t;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            rVar.f6677u = this.f6705u;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            rVar.f6678v = this.f6706v;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            rVar.f6679w = this.f6707w;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            rVar.f6680x = this.f6708x;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            rVar.f6681y = this.f6709y;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            rVar.f6682z = this.f6710z;
            if ((i10 & Uuid.SIZE_BITS) == 128) {
                i11 |= 64;
            }
            rVar.A = this.A;
            if ((i10 & Spliterator.NONNULL) == 256) {
                i11 |= Uuid.SIZE_BITS;
            }
            rVar.B = this.B;
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
                i11 |= Spliterator.NONNULL;
            }
            rVar.C = this.C;
            if ((i10 & Spliterator.IMMUTABLE) == 1024) {
                i11 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
            }
            rVar.D = this.D;
            if ((i10 & 2048) == 2048) {
                i11 |= Spliterator.IMMUTABLE;
            }
            rVar.E = this.E;
            if ((i10 & 4096) == 4096) {
                i11 |= 2048;
            }
            rVar.F = this.F;
            if ((i10 & ConstantsKt.DEFAULT_BUFFER_SIZE) == 8192) {
                i11 |= 4096;
            }
            rVar.G = this.G;
            rVar.f6675s = i11;
            return rVar;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public c t() {
            return u().z(s());
        }

        public c x(r rVar) {
            if ((this.f6703s & 2048) != 2048 || this.E == r.X()) {
                this.E = rVar;
            } else {
                this.E = r.y0(this.E).z(rVar).s();
            }
            this.f6703s |= 2048;
            return this;
        }

        public c y(r rVar) {
            if ((this.f6703s & 8) != 8 || this.f6707w == r.X()) {
                this.f6707w = rVar;
            } else {
                this.f6707w = r.y0(this.f6707w).z(rVar).s();
            }
            this.f6703s |= 8;
            return this;
        }

         // ib.i.b
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public c z(r rVar) {
            if (rVar == r.X()) {
                return this;
            }
            if (!rVar.f6676t.isEmpty()) {
                if (this.f6704t.isEmpty()) {
                    this.f6704t = rVar.f6676t;
                    this.f6703s &= -2;
                } else {
                    v();
                    this.f6704t.addAll(rVar.f6676t);
                }
            }
            if (rVar.q0()) {
                H(rVar.d0());
            }
            if (rVar.n0()) {
                F(rVar.a0());
            }
            if (rVar.o0()) {
                y(rVar.b0());
            }
            if (rVar.p0()) {
                G(rVar.c0());
            }
            if (rVar.l0()) {
                D(rVar.W());
            }
            if (rVar.u0()) {
                K(rVar.h0());
            }
            if (rVar.v0()) {
                L(rVar.i0());
            }
            if (rVar.t0()) {
                J(rVar.g0());
            }
            if (rVar.r0()) {
                B(rVar.e0());
            }
            if (rVar.s0()) {
                I(rVar.f0());
            }
            if (rVar.j0()) {
                x(rVar.R());
            }
            if (rVar.k0()) {
                C(rVar.S());
            }
            if (rVar.m0()) {
                E(rVar.Z());
            }
            p(rVar);
            l(j().h(rVar.f6674r));
            return this;
        }
    
        @Override
        public ib.p build() {
            return r();
        }

        @Override
        public Object clone() {
            return t();
        }

        @Override
        public ib.p.a h(ib.e eVar, ib.g gVar) throws java.io.IOException {
            return A(eVar, gVar);
        }

        @Override
        public ib.i.b k(ib.i message) {
            return z((r) message);
        }
}

    static {
        r rVar = new r(true);
        J = rVar;
        rVar.w0();
    }

    public static r X() {
        return J;
    }

    private void w0() {
        this.f6676t = Collections.EMPTY_LIST;
        this.f6677u = false;
        this.f6678v = 0;
        this.f6679w = X();
        this.f6680x = 0;
        this.f6681y = 0;
        this.f6682z = 0;
        this.A = 0;
        this.B = 0;
        this.C = X();
        this.D = 0;
        this.E = X();
        this.F = 0;
        this.G = 0;
    }

    public static c x0() {
        return c.u();
    }

    public static c y0(r rVar) {
        return x0().z(rVar);
    }

     // ib.p
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public c A0() {
        return y0(this);
    }

    public r R() {
        return this.E;
    }

    public int S() {
        return this.F;
    }

    public b T(int i10) {
        return (b) this.f6676t.get(i10);
    }

    public int U() {
        return this.f6676t.size();
    }

    public List V() {
        return this.f6676t;
    }

    public int W() {
        return this.f6681y;
    }

     // ib.q
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public r Y() {
        return J;
    }

    public int Z() {
        return this.G;
    }

    public int a0() {
        return this.f6678v;
    }

    @Override // ib.p
    public int b() {
        int i10 = this.I;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f6675s & 4096) == 4096 ? ib.f.o(1, this.G) : 0;
        for (int i11 = 0; i11 < this.f6676t.size(); i11++) {
            iO += ib.f.r(2, (ib.p) this.f6676t.get(i11));
        }
        if ((this.f6675s & 1) == 1) {
            iO += ib.f.a(3, this.f6677u);
        }
        if ((this.f6675s & 2) == 2) {
            iO += ib.f.o(4, this.f6678v);
        }
        if ((this.f6675s & 4) == 4) {
            iO += ib.f.r(5, this.f6679w);
        }
        if ((this.f6675s & 16) == 16) {
            iO += ib.f.o(6, this.f6681y);
        }
        if ((this.f6675s & 32) == 32) {
            iO += ib.f.o(7, this.f6682z);
        }
        if ((this.f6675s & 8) == 8) {
            iO += ib.f.o(8, this.f6680x);
        }
        if ((this.f6675s & 64) == 64) {
            iO += ib.f.o(9, this.A);
        }
        if ((this.f6675s & Spliterator.NONNULL) == 256) {
            iO += ib.f.r(10, this.C);
        }
        if ((this.f6675s & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
            iO += ib.f.o(11, this.D);
        }
        if ((this.f6675s & Uuid.SIZE_BITS) == 128) {
            iO += ib.f.o(12, this.B);
        }
        if ((this.f6675s & Spliterator.IMMUTABLE) == 1024) {
            iO += ib.f.r(13, this.E);
        }
        if ((this.f6675s & 2048) == 2048) {
            iO += ib.f.o(14, this.F);
        }
        int iT = iO + t() + this.f6674r.size();
        this.I = iT;
        return iT;
    }

    public r b0() {
        return this.f6679w;
    }

    public int c0() {
        return this.f6680x;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.H;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < U(); i10++) {
            if (!T(i10).d()) {
                this.H = (byte) 0;
                return false;
            }
        }
        if (o0() && !b0().d()) {
            this.H = (byte) 0;
            return false;
        }
        if (r0() && !e0().d()) {
            this.H = (byte) 0;
            return false;
        }
        if (j0() && !R().d()) {
            this.H = (byte) 0;
            return false;
        }
        if (s()) {
            this.H = (byte) 1;
            return true;
        }
        this.H = (byte) 0;
        return false;
    }

    public boolean d0() {
        return this.f6677u;
    }

    public r e0() {
        return this.C;
    }

    public int f0() {
        return this.D;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        ib.i.d.a aVarY = y();
        if ((this.f6675s & 4096) == 4096) {
            fVar.Z(1, this.G);
        }
        for (int i10 = 0; i10 < this.f6676t.size(); i10++) {
            fVar.c0(2, (ib.p) this.f6676t.get(i10));
        }
        if ((this.f6675s & 1) == 1) {
            fVar.K(3, this.f6677u);
        }
        if ((this.f6675s & 2) == 2) {
            fVar.Z(4, this.f6678v);
        }
        if ((this.f6675s & 4) == 4) {
            fVar.c0(5, this.f6679w);
        }
        if ((this.f6675s & 16) == 16) {
            fVar.Z(6, this.f6681y);
        }
        if ((this.f6675s & 32) == 32) {
            fVar.Z(7, this.f6682z);
        }
        if ((this.f6675s & 8) == 8) {
            fVar.Z(8, this.f6680x);
        }
        if ((this.f6675s & 64) == 64) {
            fVar.Z(9, this.A);
        }
        if ((this.f6675s & Spliterator.NONNULL) == 256) {
            fVar.c0(10, this.C);
        }
        if ((this.f6675s & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
            fVar.Z(11, this.D);
        }
        if ((this.f6675s & Uuid.SIZE_BITS) == 128) {
            fVar.Z(12, this.B);
        }
        if ((this.f6675s & Spliterator.IMMUTABLE) == 1024) {
            fVar.c0(13, this.E);
        }
        if ((this.f6675s & 2048) == 2048) {
            fVar.Z(14, this.F);
        }
        aVarY.a(200, fVar);
        fVar.h0(this.f6674r);
    }

    public int g0() {
        return this.B;
    }

    public int h0() {
        return this.f6682z;
    }

    public int i0() {
        return this.A;
    }

    public boolean j0() {
        return (this.f6675s & Spliterator.IMMUTABLE) == 1024;
    }

    public boolean k0() {
        return (this.f6675s & 2048) == 2048;
    }

    public boolean l0() {
        return (this.f6675s & 16) == 16;
    }

    public boolean m0() {
        return (this.f6675s & 4096) == 4096;
    }

    public boolean n0() {
        return (this.f6675s & 2) == 2;
    }

    public boolean o0() {
        return (this.f6675s & 4) == 4;
    }

    public boolean p0() {
        return (this.f6675s & 8) == 8;
    }

    public boolean q0() {
        return (this.f6675s & 1) == 1;
    }

    public boolean r0() {
        return (this.f6675s & Spliterator.NONNULL) == 256;
    }

    public boolean s0() {
        return (this.f6675s & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512;
    }

    public boolean t0() {
        return (this.f6675s & Uuid.SIZE_BITS) == 128;
    }

    public boolean u0() {
        return (this.f6675s & 32) == 32;
    }

    public boolean v0() {
        return (this.f6675s & 64) == 64;
    }

     // ib.p
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public c z0() {
        return x0();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i { // q ABI is restored after source compilation.

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final bb.r.b f6683x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static ib.r f6684y = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ib.d f6685q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f6686r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private c f6687s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private r f6688t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f6689u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private byte f6690v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f6691w;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends ib.b {
            a() {
            }

            @Override // ib.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Object c(ib.e eVar, ib.g gVar) throws ib.k {
                return j(eVar, gVar);
            }

            public bb.r.b j(ib.e eVar, ib.g gVar) throws ib.k {
                return new bb.r.b(eVar, gVar);
            }

        }

        /* JADX INFO: renamed from: bb.r$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0110b extends ib.i.b { // q ABI is restored after source compilation.

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private int f6692q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private c f6693r = c.INV;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private r f6694s = r.X();

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private int f6695t;

            private C0110b() {
                r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            static C0110b m() { return q(); }

            private static C0110b q() {
                return new C0110b();
            }

            private void r() {
            }

             // ib.p.a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public bb.r.b n() {
                bb.r.b bVarO = o();
                if (bVarO.d()) {
                    return bVarO;
                }
                throw ib.a.AbstractC0213a.i(bVarO);
            }

            public bb.r.b o() {
                bb.r.b bVar = new bb.r.b(this);
                int i10 = this.f6692q;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f6687s = this.f6693r;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f6688t = this.f6694s;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                bVar.f6689u = this.f6695t;
                bVar.f6686r = i11;
                return bVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public C0110b p() {
                return q().s(o());
            }

             // ib.i.b
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public C0110b s(bb.r.b bVar) {
                if (bVar == bb.r.b.w()) {
                    return this;
                }
                if (bVar.A()) {
                    v(bVar.x());
                }
                if (bVar.B()) {
                    u(bVar.y());
                }
                if (bVar.C()) {
                    w(bVar.z());
                }
                l(j().h(bVar.f6685q));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
             // ib.p.a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C0110b t(ib.e eVar, ib.g gVar) throws IOException {
                bb.r.b partial = null;
                try {
                    partial = (bb.r.b) bb.r.b.f6684y.c(eVar, gVar);
                } catch (ib.k exception) {
                    partial = (bb.r.b) exception.a();
                    throw exception;
                } finally {
                    if (partial != null) {
                        s(partial);
                    }
                }
                return this;
            }

            public C0110b u(r rVar) {
                if ((this.f6692q & 2) != 2 || this.f6694s == r.X()) {
                    this.f6694s = rVar;
                } else {
                    this.f6694s = r.y0(this.f6694s).z(rVar).s();
                }
                this.f6692q |= 2;
                return this;
            }

            public C0110b v(c cVar) {
                cVar.getClass();
                this.f6692q |= 1;
                this.f6693r = cVar;
                return this;
            }

            public C0110b w(int i10) {
                this.f6692q |= 4;
                this.f6695t = i10;
                return this;
            }
        
            @Override
            public ib.p build() {
                return n();
            }

            @Override
            public Object clone() {
                return p();
            }

            @Override
            public ib.p.a h(ib.e eVar, ib.g gVar) throws java.io.IOException {
                return t(eVar, gVar);
            }

            @Override
            public ib.i.b k(ib.i message) {
                return s((bb.r.b) message);
            }
}

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public enum c implements ib.j.a {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2),
            STAR(3, 3);


            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private static ib.j.b f6700u = new a();

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private final int f6702p;

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class a implements ib.j.b {
                a() {
                }

                @Override // ib.j.b
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public c a(int i10) {
                    return c.a(i10);
                }
            }

            c(int i10, int i11) {
                this.f6702p = i11;
            }

            public static c a(int i10) {
                if (i10 == 0) {
                    return IN;
                }
                if (i10 == 1) {
                    return OUT;
                }
                if (i10 == 2) {
                    return INV;
                }
                if (i10 != 3) {
                    return null;
                }
                return STAR;
            }

            @Override // ib.j.a
            public final int b() {
                return this.f6702p;
            }
        }

        static {
            bb.r.b bVar = new bb.r.b(true);
            f6683x = bVar;
            bVar.D();
        }

        private void D() {
            this.f6687s = c.INV;
            this.f6688t = r.X();
            this.f6689u = 0;
        }

        public static C0110b E() {
            return C0110b.q();
        }

        public static C0110b F(bb.r.b bVar) {
            return E().s(bVar);
        }

        public static bb.r.b w() {
            return f6683x;
        }

        public boolean A() {
            return (this.f6686r & 1) == 1;
        }

        public boolean B() {
            return (this.f6686r & 2) == 2;
        }

        public boolean C() {
            return (this.f6686r & 4) == 4;
        }

         // ib.p
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public C0110b G() {
            return E();
        }

         // ib.p
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public C0110b H() {
            return F(this);
        }

        @Override // ib.p
        public int b() {
            int i10 = this.f6691w;
            if (i10 != -1) {
                return i10;
            }
            int iH = (this.f6686r & 1) == 1 ? ib.f.h(1, this.f6687s.b()) : 0;
            if ((this.f6686r & 2) == 2) {
                iH += ib.f.r(2, this.f6688t);
            }
            if ((this.f6686r & 4) == 4) {
                iH += ib.f.o(3, this.f6689u);
            }
            int size = iH + this.f6685q.size();
            this.f6691w = size;
            return size;
        }

        @Override // ib.q
        public final boolean d() {
            byte b10 = this.f6690v;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!B() || y().d()) {
                this.f6690v = (byte) 1;
                return true;
            }
            this.f6690v = (byte) 0;
            return false;
        }

        @Override // ib.p
        public void g(ib.f fVar) throws IOException {
            b();
            if ((this.f6686r & 1) == 1) {
                fVar.R(1, this.f6687s.b());
            }
            if ((this.f6686r & 2) == 2) {
                fVar.c0(2, this.f6688t);
            }
            if ((this.f6686r & 4) == 4) {
                fVar.Z(3, this.f6689u);
            }
            fVar.h0(this.f6685q);
        }

        public c x() {
            return this.f6687s;
        }

        public r y() {
            return this.f6688t;
        }

        public int z() {
            return this.f6689u;
        }





    b(ib.e eVar, ib.g gVar, bb.a unused) throws ib.k { this(eVar, gVar); }
    b(ib.i.b builder, bb.a unused) { this(builder); }

    static c r(bb.r.b instance, c value) { instance.f6687s = value; return value; }
    static r s(bb.r.b instance, r value) { instance.f6688t = value; return value; }
    static int t(bb.r.b instance, int value) { instance.f6689u = value; return value; }
    static int u(bb.r.b instance, int value) { instance.f6686r = value; return value; }
    static ib.d v(bb.r.b instance) { return instance.f6685q; }

    private b(ib.i.b bVar) {
            super(bVar);
            this.f6690v = (byte) -1;
            this.f6691w = -1;
            this.f6685q = bVar.j();
        }

        private b(boolean z10) {
            this.f6690v = (byte) -1;
            this.f6691w = -1;
            this.f6685q = ib.d.f12023p;
        }

        private b(ib.e eVar, ib.g gVar) throws ib.k {
            this.f6690v = (byte) -1;
            this.f6691w = -1;
            D();
            ib.d.b bVarW = ib.d.w();
            ib.f fVarI = ib.f.I(bVarW, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        try {
                            int iJ = eVar.J();
                            if (iJ != 0) {
                                if (iJ == 8) {
                                    int iM = eVar.m();
                                    c cVarA = c.a(iM);
                                    if (cVarA == null) {
                                        fVarI.n0(iJ);
                                        fVarI.n0(iM);
                                    } else {
                                        this.f6686r |= 1;
                                        this.f6687s = cVarA;
                                    }
                                } else if (iJ == 18) {
                                    bb.r.c cVarF = (this.f6686r & 2) == 2 ? this.f6688t.A0() : null;
                                    r rVar = (r) eVar.t(r.K, gVar);
                                    this.f6688t = rVar;
                                    if (cVarF != null) {
                                        cVarF.z(rVar);
                                        this.f6688t = cVarF.s();
                                    }
                                    this.f6686r |= 2;
                                } else if (iJ != 24) {
                                    if (!p(eVar, fVarI, gVar, iJ)) {
                                    }
                                } else {
                                    this.f6686r |= 4;
                                    this.f6689u = eVar.r();
                                }
                            }
                            z10 = true;
                        } catch (ib.k e10) {
                            throw e10.i(this);
                        }
                    } catch (IOException e11) {
                        throw new ib.k(e11.getMessage()).i(this);
                    }
                } catch (Throwable th) {
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f6685q = bVarW.f();
                    }
                    m();
                    throw th;
                }
            }
            try {
                fVarI.H();
            } catch (IOException unused2) {
            } finally {
                this.f6685q = bVarW.f();
            }
            m();
        }

        @Override
        public ib.p.a c() {
            return G();
        }

        @Override
        public ib.p.a f() {
            return H();
        }
}

    r(ib.e eVar, ib.g gVar, bb.a unused) throws ib.k { this(eVar, gVar); }
    r(ib.i.c builder, bb.a unused) { this(builder); }

    private r(ib.i.c cVar) {
        super(cVar);
        this.H = (byte) -1;
        this.I = -1;
        this.f6674r = cVar.j();
    }

    private r(boolean z10) {
        this.H = (byte) -1;
        this.I = -1;
        this.f6674r = ib.d.f12023p;
    }

    private r(ib.e eVar, ib.g gVar) throws ib.k {
        c cVarF;
        this.H = (byte) -1;
        this.I = -1;
        w0();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    try {
                        int iJ = eVar.J();
                        switch (iJ) {
                            case 0:
                                break;
                            case 8:
                                this.f6675s |= 4096;
                                this.G = eVar.r();
                                continue;
                            case 18:
                                if (!z11) {
                                    this.f6676t = new ArrayList();
                                    z11 = true;
                                }
                                this.f6676t.add(eVar.t(b.f6684y, gVar));
                                continue;
                            case 24:
                                this.f6675s |= 1;
                                this.f6677u = eVar.j();
                                continue;
                            case 32:
                                this.f6675s |= 2;
                                this.f6678v = eVar.r();
                                continue;
                            case 42:
                                cVarF = (this.f6675s & 4) == 4 ? this.f6679w.A0() : null;
                                r rVar = (r) eVar.t(K, gVar);
                                this.f6679w = rVar;
                                if (cVarF != null) {
                                    cVarF.z(rVar);
                                    this.f6679w = cVarF.s();
                                }
                                this.f6675s |= 4;
                                continue;
                            case 48:
                                this.f6675s |= 16;
                                this.f6681y = eVar.r();
                                continue;
                            case 56:
                                this.f6675s |= 32;
                                this.f6682z = eVar.r();
                                continue;
                            case 64:
                                this.f6675s |= 8;
                                this.f6680x = eVar.r();
                                continue;
                            case 72:
                                this.f6675s |= 64;
                                this.A = eVar.r();
                                continue;
                            case 82:
                                cVarF = (this.f6675s & Spliterator.NONNULL) == 256 ? this.C.A0() : null;
                                r rVar2 = (r) eVar.t(K, gVar);
                                this.C = rVar2;
                                if (cVarF != null) {
                                    cVarF.z(rVar2);
                                    this.C = cVarF.s();
                                }
                                this.f6675s |= Spliterator.NONNULL;
                                continue;
                            case 88:
                                this.f6675s |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                                this.D = eVar.r();
                                continue;
                            case 96:
                                this.f6675s |= Uuid.SIZE_BITS;
                                this.B = eVar.r();
                                continue;
                            case 106:
                                cVarF = (this.f6675s & Spliterator.IMMUTABLE) == 1024 ? this.E.A0() : null;
                                r rVar3 = (r) eVar.t(K, gVar);
                                this.E = rVar3;
                                if (cVarF != null) {
                                    cVarF.z(rVar3);
                                    this.E = cVarF.s();
                                }
                                this.f6675s |= Spliterator.IMMUTABLE;
                                continue;
                            case 112:
                                this.f6675s |= 2048;
                                this.F = eVar.r();
                                continue;
                            default:
                                if (!p(eVar, fVarI, gVar, iJ)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (ib.k e10) {
                        throw e10.i(this);
                    }
                } catch (IOException e11) {
                    throw new ib.k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                if (z11) {
                    this.f6676t = Collections.unmodifiableList(this.f6676t);
                }
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f6674r = bVarW.f();
                }
                m();
                throw th;
            }
        }
        if (z11) {
            this.f6676t = Collections.unmodifiableList(this.f6676t);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6674r = bVarW.f();
        }
        m();
    }

    @Override
    public ib.p a() {
        return Y();
    }

    @Override
    public ib.p.a c() {
        return z0();
    }

    @Override
    public ib.p.a f() {
        return A0();
    }
    static List A(r instance) { return instance.f6676t; }
    static List B(r instance, List value) { instance.f6676t = value; return value; }
    static boolean C(r instance, boolean value) { instance.f6677u = value; return value; }
    static int D(r instance, int value) { instance.f6678v = value; return value; }
    static r E(r instance, r value) { instance.f6679w = value; return value; }
    static int F(r instance, int value) { instance.f6680x = value; return value; }
    static int G(r instance, int value) { instance.f6681y = value; return value; }
    static int H(r instance, int value) { instance.f6682z = value; return value; }
    static int I(r instance, int value) { instance.A = value; return value; }
    static int J(r instance, int value) { instance.B = value; return value; }
    static r K(r instance, r value) { instance.C = value; return value; }
    static int L(r instance, int value) { instance.D = value; return value; }
    static r M(r instance, r value) { instance.E = value; return value; }
    static int N(r instance, int value) { instance.F = value; return value; }
    static int O(r instance, int value) { instance.G = value; return value; }
    static int P(r instance, int value) { instance.f6675s = value; return value; }
    static ib.d Q(r instance) { return instance.f6674r; }

}
