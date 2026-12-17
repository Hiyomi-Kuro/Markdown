package bb;



import java.util.Spliterator;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends ib.i.d implements ib.q {
    private static final j O;
    public static ib.r P = new a();
    private int A;
    private List B;
    private List C;
    private int D;
    private List E;
    private List F;
    private u G;
    private List H;
    private __NativeAlias_f_9a900f I;
    private List J;
    private List K;
    private List L;
    private byte M;
    private int N;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ib.d f6562r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6563s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6564t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6565u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6566v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r f6567w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f6568x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f6569y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private r f6570z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public j c(ib.e eVar, ib.g gVar) {
            return new j(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.c { // ABI lowering: restore ib/q on emitted Lbb/j$b; metadata; do not ship raw.
        private int A;
        private List B;
        private List C;
        private List D;
        private List E;
        private u F;
        private List G;
        private __NativeAlias_f_9a900f H;
        private List I;
        private List J;
        private List K;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6571s;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f6574v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f6576x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private List f6577y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private r f6578z;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f6572t = 6;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f6573u = 6;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private r f6575w = r.X();

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f6577y = list;
            this.f6578z = r.X();
            this.B = list;
            this.C = list;
            this.D = list;
            this.E = list;
            this.F = bb.u.w();
            this.G = list;
            this.H = __NativeAlias_f_9a900f.u();
            this.I = list;
            this.J = list;
            this.K = list;
            E();
        }

        private void A() {
            if ((this.f6571s & 131072) != 131072) {
                this.K = new ArrayList(this.K);
                this.f6571s |= 131072;
            }
        }

        private void B() {
            if ((this.f6571s & 32) != 32) {
                this.f6577y = new ArrayList(this.f6577y);
                this.f6571s |= 32;
            }
        }

        private void C() {
            if ((this.f6571s & 2048) != 2048) {
                this.E = new ArrayList(this.E);
                this.f6571s |= 2048;
            }
        }

        private void D() {
            if ((this.f6571s & ConstantsKt.DEFAULT_BUFFER_SIZE) != 8192) {
                this.G = new ArrayList(this.G);
                this.f6571s |= ConstantsKt.DEFAULT_BUFFER_SIZE;
            }
        }

        private void E() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b u() {
            return new b();
        }

        private void v() {
            if ((this.f6571s & Character.MIN_SUPPLEMENTARY_CODE_POINT) != 65536) {
                this.J = new ArrayList(this.J);
                this.f6571s |= Character.MIN_SUPPLEMENTARY_CODE_POINT;
            }
        }

        private void w() {
            if ((this.f6571s & 32768) != 32768) {
                this.I = new ArrayList(this.I);
                this.f6571s |= 32768;
            }
        }

        private void x() {
            if ((this.f6571s & Spliterator.IMMUTABLE) != 1024) {
                this.D = new ArrayList(this.D);
                this.f6571s |= Spliterator.IMMUTABLE;
            }
        }

        private void y() {
            if ((this.f6571s & ConstantsKt.MINIMUM_BLOCK_SIZE) != 512) {
                this.C = new ArrayList(this.C);
                this.f6571s |= ConstantsKt.MINIMUM_BLOCK_SIZE;
            }
        }

        private void z() {
            if ((this.f6571s & Spliterator.NONNULL) != 256) {
                this.B = new ArrayList(this.B);
                this.f6571s |= Spliterator.NONNULL;
            }
        }

        public b F(__NativeAlias_f_9a900f fVar) {
            if ((this.f6571s & Spliterator.SUBSIZED) != 16384 || this.H == __NativeAlias_f_9a900f.u()) {
                this.H = fVar;
            } else {
                this.H = __NativeAlias_f_9a900f.A(this.H).k(fVar).o();
            }
            this.f6571s |= Spliterator.SUBSIZED;
            return this;
        }

        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public b k(j jVar) {
            if (jVar == j.q0()) {
                return this;
            }
            if (jVar.L0()) {
                L(jVar.v0());
            }
            if (jVar.N0()) {
                N(jVar.x0());
            }
            if (jVar.M0()) {
                M(jVar.w0());
            }
            if (jVar.Q0()) {
                J(jVar.A0());
            }
            if (jVar.R0()) {
                P(jVar.B0());
            }
            if (!jVar.f6569y.isEmpty()) {
                if (this.f6577y.isEmpty()) {
                    this.f6577y = jVar.f6569y;
                    this.f6571s &= -33;
                } else {
                    B();
                    this.f6577y.addAll(jVar.f6569y);
                }
            }
            if (jVar.O0()) {
                I(jVar.y0());
            }
            if (jVar.P0()) {
                O(jVar.z0());
            }
            if (!jVar.B.isEmpty()) {
                if (this.B.isEmpty()) {
                    this.B = jVar.B;
                    this.f6571s &= -257;
                } else {
                    z();
                    this.B.addAll(jVar.B);
                }
            }
            if (!jVar.C.isEmpty()) {
                if (this.C.isEmpty()) {
                    this.C = jVar.C;
                    this.f6571s &= -513;
                } else {
                    y();
                    this.C.addAll(jVar.C);
                }
            }
            if (!jVar.E.isEmpty()) {
                if (this.D.isEmpty()) {
                    this.D = jVar.E;
                    this.f6571s &= -1025;
                } else {
                    x();
                    this.D.addAll(jVar.E);
                }
            }
            if (!jVar.F.isEmpty()) {
                if (this.E.isEmpty()) {
                    this.E = jVar.F;
                    this.f6571s &= -2049;
                } else {
                    C();
                    this.E.addAll(jVar.F);
                }
            }
            if (jVar.S0()) {
                K(jVar.F0());
            }
            if (!jVar.H.isEmpty()) {
                if (this.G.isEmpty()) {
                    this.G = jVar.H;
                    this.f6571s &= -8193;
                } else {
                    D();
                    this.G.addAll(jVar.H);
                }
            }
            if (jVar.K0()) {
                F(jVar.p0());
            }
            if (!jVar.J.isEmpty()) {
                if (this.I.isEmpty()) {
                    this.I = jVar.J;
                    this.f6571s &= -32769;
                } else {
                    w();
                    this.I.addAll(jVar.J);
                }
            }
            if (!jVar.K.isEmpty()) {
                if (this.J.isEmpty()) {
                    this.J = jVar.K;
                    this.f6571s &= -65537;
                } else {
                    v();
                    this.J.addAll(jVar.K);
                }
            }
            if (!jVar.L.isEmpty()) {
                if (this.K.isEmpty()) {
                    this.K = jVar.L;
                    this.f6571s &= -131073;
                } else {
                    A();
                    this.K.addAll(jVar.L);
                }
            }
            p(jVar);
            l(j().h(jVar.f6562r));
            return this;
        }

        @Override
        public ib.i.b k(ib.i message) {
            return k((j) message);
        }
        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // ib.p.a
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            j partial = null;
            try {
                partial = (j) j.P.c(eVar, gVar);
            } catch (ib.k exception) {
                partial = (j) exception.a();
                throw exception;
            } finally {
                if (partial != null) {
                    k(partial);
                }
            }
            return this;
        }

        public b I(r rVar) {
            if ((this.f6571s & 64) != 64 || this.f6578z == r.X()) {
                this.f6578z = rVar;
            } else {
                this.f6578z = r.y0(this.f6578z).z(rVar).s();
            }
            this.f6571s |= 64;
            return this;
        }

        public b J(r rVar) {
            if ((this.f6571s & 8) != 8 || this.f6575w == r.X()) {
                this.f6575w = rVar;
            } else {
                this.f6575w = r.y0(this.f6575w).z(rVar).s();
            }
            this.f6571s |= 8;
            return this;
        }

        public b K(u uVar) {
            if ((this.f6571s & 4096) != 4096 || this.F == bb.u.w()) {
                this.F = uVar;
            } else {
                this.F = u.E(this.F).k(uVar).o();
            }
            this.f6571s |= 4096;
            return this;
        }

        public b L(int i10) {
            this.f6571s |= 1;
            this.f6572t = i10;
            return this;
        }

        public b M(int i10) {
            this.f6571s |= 4;
            this.f6574v = i10;
            return this;
        }

        public b N(int i10) {
            this.f6571s |= 2;
            this.f6573u = i10;
            return this;
        }

        public b O(int i10) {
            this.f6571s |= Uuid.SIZE_BITS;
            this.A = i10;
            return this;
        }

        public b P(int i10) {
            this.f6571s |= 16;
            this.f6576x = i10;
            return this;
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public j build() {
            j jVarS = s();
            if (jVarS.d()) {
                return jVarS;
            }
            throw ib.a.AbstractC0213a.i(jVarS);
        }

        public j s() {
            j jVar = new j(this);
            int i10 = this.f6571s;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            jVar.f6564t = this.f6572t;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            jVar.f6565u = this.f6573u;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            jVar.f6566v = this.f6574v;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            jVar.f6567w = this.f6575w;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            jVar.f6568x = this.f6576x;
            if ((this.f6571s & 32) == 32) {
                this.f6577y = Collections.unmodifiableList(this.f6577y);
                this.f6571s &= -33;
            }
            jVar.f6569y = this.f6577y;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            jVar.f6570z = this.f6578z;
            if ((i10 & Uuid.SIZE_BITS) == 128) {
                i11 |= 64;
            }
            jVar.A = this.A;
            if ((this.f6571s & Spliterator.NONNULL) == 256) {
                this.B = Collections.unmodifiableList(this.B);
                this.f6571s &= -257;
            }
            jVar.B = this.B;
            if ((this.f6571s & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
                this.C = Collections.unmodifiableList(this.C);
                this.f6571s &= -513;
            }
            jVar.C = this.C;
            if ((this.f6571s & Spliterator.IMMUTABLE) == 1024) {
                this.D = Collections.unmodifiableList(this.D);
                this.f6571s &= -1025;
            }
            jVar.E = this.D;
            if ((this.f6571s & 2048) == 2048) {
                this.E = Collections.unmodifiableList(this.E);
                this.f6571s &= -2049;
            }
            jVar.F = this.E;
            if ((i10 & 4096) == 4096) {
                i11 |= Uuid.SIZE_BITS;
            }
            jVar.G = this.F;
            if ((this.f6571s & ConstantsKt.DEFAULT_BUFFER_SIZE) == 8192) {
                this.G = Collections.unmodifiableList(this.G);
                this.f6571s &= -8193;
            }
            jVar.H = this.G;
            if ((i10 & Spliterator.SUBSIZED) == 16384) {
                i11 |= Spliterator.NONNULL;
            }
            jVar.I = this.H;
            if ((this.f6571s & 32768) == 32768) {
                this.I = Collections.unmodifiableList(this.I);
                this.f6571s &= -32769;
            }
            jVar.J = this.I;
            if ((this.f6571s & Character.MIN_SUPPLEMENTARY_CODE_POINT) == 65536) {
                this.J = Collections.unmodifiableList(this.J);
                this.f6571s &= -65537;
            }
            jVar.K = this.J;
            if ((this.f6571s & 131072) == 131072) {
                this.K = Collections.unmodifiableList(this.K);
                this.f6571s &= -131073;
            }
            jVar.L = this.K;
            jVar.f6563s = i11;
            return jVar;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return u().k(s());
        }
    }

    static {
        j jVar = new j(true);
        O = jVar;
        jVar.T0();
    }

    private void T0() {
        this.f6564t = 6;
        this.f6565u = 6;
        this.f6566v = 0;
        this.f6567w = r.X();
        this.f6568x = 0;
        List list = Collections.EMPTY_LIST;
        this.f6569y = list;
        this.f6570z = r.X();
        this.A = 0;
        this.B = list;
        this.C = list;
        this.E = list;
        this.F = list;
        this.G = bb.u.w();
        this.H = list;
        this.I = __NativeAlias_f_9a900f.u();
        this.J = list;
        this.K = list;
        this.L = list;
    }

    public static b U0() {
        return b.u();
    }

    public static b V0(j jVar) {
        return U0().k(jVar);
    }

    public static j X0(InputStream inputStream, ib.g gVar) {
        // Javac-only placeholder. The R967 recipe restores the Smali call body.
        return null;
    }

    public static j q0() {
        return O;
    }

    public r A0() {
        return this.f6567w;
    }

    public int B0() {
        return this.f6568x;
    }

    public t C0(int i10) {
        return (t) this.f6569y.get(i10);
    }

    public int D0() {
        return this.f6569y.size();
    }

    public List E0() {
        return this.f6569y;
    }

    public u F0() {
        return this.G;
    }

    public v G0(int i10) {
        return (v) this.F.get(i10);
    }

    public int H0() {
        return this.F.size();
    }

    public List I0() {
        return this.F;
    }

    public List J0() {
        return this.H;
    }

    public boolean K0() {
        return (this.f6563s & Spliterator.NONNULL) == 256;
    }

    public boolean L0() {
        return (this.f6563s & 1) == 1;
    }

    public boolean M0() {
        return (this.f6563s & 4) == 4;
    }

    public boolean N0() {
        return (this.f6563s & 2) == 2;
    }

    public boolean O0() {
        return (this.f6563s & 32) == 32;
    }

    public boolean P0() {
        return (this.f6563s & 64) == 64;
    }

    public boolean Q0() {
        return (this.f6563s & 8) == 8;
    }

    public boolean R0() {
        return (this.f6563s & 16) == 16;
    }

    public boolean S0() {
        return (this.f6563s & Uuid.SIZE_BITS) == 128;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public b c() {
        return U0();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public b f() {
        return V0(this);
    }

    @Override // ib.p
    public int b() {
        int i10 = this.N;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f6563s & 2) == 2 ? ib.f.o(1, this.f6565u) : 0;
        if ((this.f6563s & 4) == 4) {
            iO += ib.f.o(2, this.f6566v);
        }
        if ((this.f6563s & 8) == 8) {
            iO += ib.f.r(3, this.f6567w);
        }
        for (int i11 = 0; i11 < this.f6569y.size(); i11++) {
            iO += ib.f.r(4, (ib.p) this.f6569y.get(i11));
        }
        if ((this.f6563s & 32) == 32) {
            iO += ib.f.r(5, this.f6570z);
        }
        for (int i12 = 0; i12 < this.F.size(); i12++) {
            iO += ib.f.r(6, (ib.p) this.F.get(i12));
        }
        if ((this.f6563s & 16) == 16) {
            iO += ib.f.o(7, this.f6568x);
        }
        if ((this.f6563s & 64) == 64) {
            iO += ib.f.o(8, this.A);
        }
        if ((this.f6563s & 1) == 1) {
            iO += ib.f.o(9, this.f6564t);
        }
        for (int i13 = 0; i13 < this.B.size(); i13++) {
            iO += ib.f.r(10, (ib.p) this.B.get(i13));
        }
        int iP = 0;
        for (int i14 = 0; i14 < this.C.size(); i14++) {
            iP += ib.f.p(((Integer) this.C.get(i14)).intValue());
        }
        int iR = iO + iP;
        if (!n0().isEmpty()) {
            iR = iR + 1 + ib.f.p(iP);
        }
        this.D = iP;
        for (int i15 = 0; i15 < this.K.size(); i15++) {
            iR += ib.f.r(12, (ib.p) this.K.get(i15));
        }
        for (int i16 = 0; i16 < this.E.size(); i16++) {
            iR += ib.f.r(13, (ib.p) this.E.get(i16));
        }
        if ((this.f6563s & Uuid.SIZE_BITS) == 128) {
            iR += ib.f.r(30, this.G);
        }
        int iP2 = 0;
        for (int i17 = 0; i17 < this.H.size(); i17++) {
            iP2 += ib.f.p(((Integer) this.H.get(i17)).intValue());
        }
        int size = iR + iP2 + (J0().size() * 2);
        if ((this.f6563s & Spliterator.NONNULL) == 256) {
            size += ib.f.r(32, this.I);
        }
        for (int i18 = 0; i18 < this.J.size(); i18++) {
            size += ib.f.r(33, (ib.p) this.J.get(i18));
        }
        for (int i19 = 0; i19 < this.L.size(); i19++) {
            size += ib.f.r(34, (ib.p) this.L.get(i19));
        }
        int iT = size + t() + this.f6562r.size();
        this.N = iT;
        return iT;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.M;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!M0()) {
            this.M = (byte) 0;
            return false;
        }
        if (Q0() && !A0().d()) {
            this.M = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < D0(); i10++) {
            if (!C0(i10).d()) {
                this.M = (byte) 0;
                return false;
            }
        }
        if (O0() && !y0().d()) {
            this.M = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < m0(); i11++) {
            if (!l0(i11).d()) {
                this.M = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < j0(); i12++) {
            if (!i0(i12).d()) {
                this.M = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < H0(); i13++) {
            if (!G0(i13).d()) {
                this.M = (byte) 0;
                return false;
            }
        }
        if (S0() && !F0().d()) {
            this.M = (byte) 0;
            return false;
        }
        if (K0() && !p0().d()) {
            this.M = (byte) 0;
            return false;
        }
        for (int i14 = 0; i14 < h0(); i14++) {
            if (!g0(i14).d()) {
                this.M = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < e0(); i15++) {
            if (!d0(i15).d()) {
                this.M = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < t0(); i16++) {
            if (!s0(i16).d()) {
                this.M = (byte) 0;
                return false;
            }
        }
        if (s()) {
            this.M = (byte) 1;
            return true;
        }
        this.M = (byte) 0;
        return false;
    }

    public bb.b d0(int i10) {
        return (bb.b) this.K.get(i10);
    }

    public int e0() {
        return this.K.size();
    }

    public List f0() {
        return this.K;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        ib.i.d.a aVarY = y();
        if ((this.f6563s & 2) == 2) {
            fVar.Z(1, this.f6565u);
        }
        if ((this.f6563s & 4) == 4) {
            fVar.Z(2, this.f6566v);
        }
        if ((this.f6563s & 8) == 8) {
            fVar.c0(3, this.f6567w);
        }
        for (int i10 = 0; i10 < this.f6569y.size(); i10++) {
            fVar.c0(4, (ib.p) this.f6569y.get(i10));
        }
        if ((this.f6563s & 32) == 32) {
            fVar.c0(5, this.f6570z);
        }
        for (int i11 = 0; i11 < this.F.size(); i11++) {
            fVar.c0(6, (ib.p) this.F.get(i11));
        }
        if ((this.f6563s & 16) == 16) {
            fVar.Z(7, this.f6568x);
        }
        if ((this.f6563s & 64) == 64) {
            fVar.Z(8, this.A);
        }
        if ((this.f6563s & 1) == 1) {
            fVar.Z(9, this.f6564t);
        }
        for (int i12 = 0; i12 < this.B.size(); i12++) {
            fVar.c0(10, (ib.p) this.B.get(i12));
        }
        if (n0().size() > 0) {
            fVar.n0(90);
            fVar.n0(this.D);
        }
        for (int i13 = 0; i13 < this.C.size(); i13++) {
            fVar.a0(((Integer) this.C.get(i13)).intValue());
        }
        for (int i14 = 0; i14 < this.K.size(); i14++) {
            fVar.c0(12, (ib.p) this.K.get(i14));
        }
        for (int i15 = 0; i15 < this.E.size(); i15++) {
            fVar.c0(13, (ib.p) this.E.get(i15));
        }
        if ((this.f6563s & Uuid.SIZE_BITS) == 128) {
            fVar.c0(30, this.G);
        }
        for (int i16 = 0; i16 < this.H.size(); i16++) {
            fVar.Z(31, ((Integer) this.H.get(i16)).intValue());
        }
        if ((this.f6563s & Spliterator.NONNULL) == 256) {
            fVar.c0(32, this.I);
        }
        for (int i17 = 0; i17 < this.J.size(); i17++) {
            fVar.c0(33, (ib.p) this.J.get(i17));
        }
        for (int i18 = 0; i18 < this.L.size(); i18++) {
            fVar.c0(34, (ib.p) this.L.get(i18));
        }
        aVarY.a(19000, fVar);
        fVar.h0(this.f6562r);
    }

    public d g0(int i10) {
        return (d) this.J.get(i10);
    }

    public int h0() {
        return this.J.size();
    }

    public v i0(int i10) {
        return (v) this.E.get(i10);
    }

    public int j0() {
        return this.E.size();
    }

    public List k0() {
        return this.E;
    }

    public r l0(int i10) {
        return (r) this.B.get(i10);
    }

    public int m0() {
        return this.B.size();
    }

    public List n0() {
        return this.C;
    }

    public List o0() {
        return this.B;
    }

    public __NativeAlias_f_9a900f p0() {
        return this.I;
    }

    @Override // ib.q
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public j a() {
        return O;
    }

    public bb.b s0(int i10) {
        return (bb.b) this.L.get(i10);
    }

    public int t0() {
        return this.L.size();
    }

    public List u0() {
        return this.L;
    }

    public int v0() {
        return this.f6564t;
    }

    public int w0() {
        return this.f6566v;
    }

    public int x0() {
        return this.f6565u;
    }

    public r y0() {
        return this.f6570z;
    }

    public int z0() {
        return this.A;
    }

    private j(ib.i.c cVar) {
        super(cVar);
        this.D = -1;
        this.M = (byte) -1;
        this.N = -1;
        this.f6562r = cVar.j();
    }

    private j(boolean z10) {
        this.D = -1;
        this.M = (byte) -1;
        this.N = -1;
        this.f6562r = ib.d.f12023p;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    /* JADX WARN: Code duplicated, block: B:130:0x032e  */
    /* JADX WARN: Code duplicated, block: B:133:0x033a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0346  */
    /* JADX WARN: Code duplicated, block: B:139:0x0352  */
    /* JADX WARN: Code duplicated, block: B:142:0x035e  */
    /* JADX WARN: Code duplicated, block: B:145:0x036a  */
    /* JADX WARN: Code duplicated, block: B:148:0x0376  */
    /* JADX WARN: Code duplicated, block: B:151:0x0385  */
    /* JADX WARN: Code duplicated, block: B:154:0x0393  */
    /* JADX WARN: Multi-variable type inference failed */
    private <T extends Throwable> j(ib.e eVar, ib.g gVar) throws T {

        int i10;
        int i11;
        this.D = -1;
        this.M = (byte) -1;
        this.N = -1;
        T0();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        int i12 = 0;
        try {
            while (!z10) {
                int iJ = eVar.J();
                switch (iJ) {
                    case 0:
                        z10 = true;
                        break;
                    case 8:
                        this.f6563s |= 2;
                        this.f6565u = eVar.r();
                        break;
                    case 16:
                        this.f6563s |= 4;
                        this.f6566v = eVar.r();
                        break;
                    case 26:
                        r.c cVarA0 = (this.f6563s & 8) == 8 ? this.f6567w.A0() : null;
                        r rVar = (r) eVar.t(r.K, gVar);
                        this.f6567w = rVar;
                        if (cVarA0 != null) {
                            cVarA0.z(rVar);
                            this.f6567w = cVarA0.s();
                        }
                        this.f6563s |= 8;
                        break;
                    case 34:
                        if ((i12 & 32) != 32) {
                            this.f6569y = new ArrayList();
                            i12 |= 32;
                        }
                        this.f6569y.add(eVar.t(t.D, gVar));
                        break;
                    case 42:
                        r.c cVarA1 = (this.f6563s & 32) == 32 ? this.f6570z.A0() : null;
                        r rVar2 = (r) eVar.t(r.K, gVar);
                        this.f6570z = rVar2;
                        if (cVarA1 != null) {
                            cVarA1.z(rVar2);
                            this.f6570z = cVarA1.s();
                        }
                        this.f6563s |= 32;
                        break;
                    case 50:
                        if ((i12 & 2048) != 2048) {
                            this.F = new ArrayList();
                            i12 |= 2048;
                        }
                        this.F.add(eVar.t(v.E, gVar));
                        break;
                    case 56:
                        this.f6563s |= 16;
                        this.f6568x = eVar.r();
                        break;
                    case 64:
                        this.f6563s |= 64;
                        this.A = eVar.r();
                        break;
                    case 72:
                        this.f6563s |= 1;
                        this.f6564t = eVar.r();
                        break;
                    case 82:
                        if ((i12 & Spliterator.NONNULL) != 256) {
                            this.B = new ArrayList();
                            i12 |= Spliterator.NONNULL;
                        }
                        this.B.add(eVar.t(r.K, gVar));
                        break;
                    case 88:
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 512) {
                            this.C = new ArrayList();
                            i12 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                        }
                        this.C.add(Integer.valueOf(eVar.r()));
                        break;
                    case 90:
                        int i13 = eVar.i(eVar.z());
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 512 && eVar.e() > 0) {
                            this.C = new ArrayList();
                            i12 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                        }
                        while (eVar.e() > 0) {
                            this.C.add(Integer.valueOf(eVar.r()));
                        }
                        eVar.h(i13);
                        break;
                    case 98:
                        if ((i12 & Character.MIN_SUPPLEMENTARY_CODE_POINT) != 65536) {
                            this.K = new ArrayList();
                            i12 |= Character.MIN_SUPPLEMENTARY_CODE_POINT;
                        }
                        this.K.add(eVar.t(bb.b.f6380x, gVar));
                        break;
                    case 106:
                        if ((i12 & Spliterator.IMMUTABLE) != 1024) {
                            this.E = new ArrayList();
                            i12 |= Spliterator.IMMUTABLE;
                        }
                        this.E.add(eVar.t(v.E, gVar));
                        break;
                    case 242:
                        u.b bVarG = (this.f6563s & Uuid.SIZE_BITS) == 128 ? this.G.f() : null;
                        u uVar = (u) eVar.t(u.f6751x, gVar);
                        this.G = uVar;
                        if (bVarG != null) {
                            bVarG.k(uVar);
                            this.G = bVarG.o();
                        }
                        this.f6563s |= Uuid.SIZE_BITS;
                        break;
                    case 248:
                        if ((i12 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 8192) {
                            this.H = new ArrayList();
                            i12 |= ConstantsKt.DEFAULT_BUFFER_SIZE;
                        }
                        this.H.add(Integer.valueOf(eVar.r()));
                        break;
                    case 250:
                        int i14 = eVar.i(eVar.z());
                        if ((i12 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 8192 && eVar.e() > 0) {
                            this.H = new ArrayList();
                            i12 |= ConstantsKt.DEFAULT_BUFFER_SIZE;
                        }
                        while (eVar.e() > 0) {
                            this.H.add(Integer.valueOf(eVar.r()));
                        }
                        eVar.h(i14);
                        break;
                    case 258:
                        __NativeAlias_f_9a900f.b bVarC = (this.f6563s & Spliterator.NONNULL) == 256 ? this.I.f() : null;
                        __NativeAlias_f_9a900f fVar = (__NativeAlias_f_9a900f) eVar.t(__NativeAlias_f_9a900f.f6486v, gVar);
                        this.I = fVar;
                        if (bVarC != null) {
                            bVarC.k(fVar);
                            this.I = bVarC.o();
                        }
                        this.f6563s |= Spliterator.NONNULL;
                        break;
                    case 266:
                        if ((i12 & 32768) != 32768) {
                            this.J = new ArrayList();
                            i12 |= 32768;
                        }
                        this.J.add(eVar.t(bb.d.f6460x, gVar));
                        break;
                    case 274:
                        if ((i12 & 131072) != 131072) {
                            this.L = new ArrayList();
                            i12 |= 131072;
                        }
                        this.L.add(eVar.t(bb.b.f6380x, gVar));
                        break;
                    default:
                        if (!p(eVar, fVarI, gVar, iJ)) {
                            z10 = true;
                        }
                        break;
                }

            }
        } catch (ib.k exception) {
            throw (T) exception.i(this);
        } catch (IOException exception) {
            throw (T) new ib.k(exception.getMessage()).i(this);
        } finally {
            if ((i12 & 32) == 32) {
                        this.f6569y = Collections.unmodifiableList(this.f6569y);
                    }
                    if ((i12 & 2048) == 2048) {
                        this.F = Collections.unmodifiableList(this.F);
                    }
                    if ((i12 & Spliterator.NONNULL) == 256) {
                        this.B = Collections.unmodifiableList(this.B);
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
                        this.C = Collections.unmodifiableList(this.C);
                    }
                    if ((i12 & Character.MIN_SUPPLEMENTARY_CODE_POINT) == 65536) {
                        this.K = Collections.unmodifiableList(this.K);
                    }
                    if ((i12 & Spliterator.IMMUTABLE) == 1024) {
                        this.E = Collections.unmodifiableList(this.E);
                    }
                    if ((i12 & ConstantsKt.DEFAULT_BUFFER_SIZE) == 8192) {
                        this.H = Collections.unmodifiableList(this.H);
                    }
                    if ((i12 & 32768) == 32768) {
                        this.J = Collections.unmodifiableList(this.J);
                    }
                    if ((i12 & 131072) == 131072) {
                        this.L = Collections.unmodifiableList(this.L);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused2) {
                    } finally {
                        this.f6562r = bVarW.f();
                    }
                    m();
        }
    }
}
