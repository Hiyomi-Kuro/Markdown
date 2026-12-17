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
public final class o extends ib.i.d implements ib.q {
    private static final o S;
    public static ib.r T = new a();
    private int A;
    private List B;
    private List C;
    private int D;
    private List E;
    private v F;
    private int G;
    private int H;
    private List I;
    private List J;
    private List K;
    private List L;
    private List M;
    private List N;
    private List O;
    private List P;
    private byte Q;
    private int R;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ib.d f6622r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6623s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6624t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6625u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6626v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r f6627w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f6628x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f6629y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private r f6630z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public o c(ib.e eVar, ib.g gVar) {
            return new o(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.c { // ABI lowering: restore ib/q on emitted Lbb/o$b; metadata; do not ship raw.
        private int A;
        private List B;
        private List C;
        private List D;
        private v E;
        private int F;
        private int G;
        private List H;
        private List I;
        private List J;
        private List K;
        private List L;
        private List M;
        private List N;
        private List O;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6631s;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f6634v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f6636x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private List f6637y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private r f6638z;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f6632t = 518;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f6633u = 2054;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private r f6635w = r.X();

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f6637y = list;
            this.f6638z = r.X();
            this.B = list;
            this.C = list;
            this.D = list;
            this.E = v.P();
            this.H = list;
            this.I = list;
            this.J = list;
            this.K = list;
            this.L = list;
            this.M = list;
            this.N = list;
            this.O = list;
            H();
        }

        private void A() {
            if ((this.f6631s & Spliterator.NONNULL) != 256) {
                this.B = new ArrayList(this.B);
                this.f6631s |= Spliterator.NONNULL;
            }
        }

        private void B() {
            if ((this.f6631s & 2097152) != 2097152) {
                this.O = new ArrayList(this.O);
                this.f6631s |= 2097152;
            }
        }

        private void C() {
            if ((this.f6631s & 524288) != 524288) {
                this.M = new ArrayList(this.M);
                this.f6631s |= 524288;
            }
        }

        private void D() {
            if ((this.f6631s & 131072) != 131072) {
                this.K = new ArrayList(this.K);
                this.f6631s |= 131072;
            }
        }

        private void E() {
            if ((this.f6631s & 262144) != 262144) {
                this.L = new ArrayList(this.L);
                this.f6631s |= 262144;
            }
        }

        private void F() {
            if ((this.f6631s & 32) != 32) {
                this.f6637y = new ArrayList(this.f6637y);
                this.f6631s |= 32;
            }
        }

        private void G() {
            if ((this.f6631s & Spliterator.SUBSIZED) != 16384) {
                this.H = new ArrayList(this.H);
                this.f6631s |= Spliterator.SUBSIZED;
            }
        }

        private void H() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b u() {
            return new b();
        }

        private void v() {
            if ((this.f6631s & Character.MIN_SUPPLEMENTARY_CODE_POINT) != 65536) {
                this.J = new ArrayList(this.J);
                this.f6631s |= Character.MIN_SUPPLEMENTARY_CODE_POINT;
            }
        }

        private void w() {
            if ((this.f6631s & 1048576) != 1048576) {
                this.N = new ArrayList(this.N);
                this.f6631s |= 1048576;
            }
        }

        private void x() {
            if ((this.f6631s & 32768) != 32768) {
                this.I = new ArrayList(this.I);
                this.f6631s |= 32768;
            }
        }

        private void y() {
            if ((this.f6631s & Spliterator.IMMUTABLE) != 1024) {
                this.D = new ArrayList(this.D);
                this.f6631s |= Spliterator.IMMUTABLE;
            }
        }

        private void z() {
            if ((this.f6631s & ConstantsKt.MINIMUM_BLOCK_SIZE) != 512) {
                this.C = new ArrayList(this.C);
                this.f6631s |= ConstantsKt.MINIMUM_BLOCK_SIZE;
            }
        }

        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public b k(o oVar) {
            if (oVar == o.z0()) {
                return this;
            }
            if (oVar.b1()) {
                N(oVar.H0());
            }
            if (oVar.e1()) {
                Q(oVar.N0());
            }
            if (oVar.d1()) {
                P(oVar.M0());
            }
            if (oVar.h1()) {
                L(oVar.Q0());
            }
            if (oVar.i1()) {
                S(oVar.R0());
            }
            if (!oVar.f6629y.isEmpty()) {
                if (this.f6637y.isEmpty()) {
                    this.f6637y = oVar.f6629y;
                    this.f6631s &= -33;
                } else {
                    F();
                    this.f6637y.addAll(oVar.f6629y);
                }
            }
            if (oVar.f1()) {
                K(oVar.O0());
            }
            if (oVar.g1()) {
                R(oVar.P0());
            }
            if (!oVar.B.isEmpty()) {
                if (this.B.isEmpty()) {
                    this.B = oVar.B;
                    this.f6631s &= -257;
                } else {
                    A();
                    this.B.addAll(oVar.B);
                }
            }
            if (!oVar.C.isEmpty()) {
                if (this.C.isEmpty()) {
                    this.C = oVar.C;
                    this.f6631s &= -513;
                } else {
                    z();
                    this.C.addAll(oVar.C);
                }
            }
            if (!oVar.E.isEmpty()) {
                if (this.D.isEmpty()) {
                    this.D = oVar.E;
                    this.f6631s &= -1025;
                } else {
                    y();
                    this.D.addAll(oVar.E);
                }
            }
            if (oVar.k1()) {
                M(oVar.W0());
            }
            if (oVar.c1()) {
                O(oVar.L0());
            }
            if (oVar.j1()) {
                T(oVar.V0());
            }
            if (!oVar.I.isEmpty()) {
                if (this.H.isEmpty()) {
                    this.H = oVar.I;
                    this.f6631s &= -16385;
                } else {
                    G();
                    this.H.addAll(oVar.I);
                }
            }
            if (!oVar.J.isEmpty()) {
                if (this.I.isEmpty()) {
                    this.I = oVar.J;
                    this.f6631s &= -32769;
                } else {
                    x();
                    this.I.addAll(oVar.J);
                }
            }
            if (!oVar.K.isEmpty()) {
                if (this.J.isEmpty()) {
                    this.J = oVar.K;
                    this.f6631s &= -65537;
                } else {
                    v();
                    this.J.addAll(oVar.K);
                }
            }
            if (!oVar.L.isEmpty()) {
                if (this.K.isEmpty()) {
                    this.K = oVar.L;
                    this.f6631s &= -131073;
                } else {
                    D();
                    this.K.addAll(oVar.L);
                }
            }
            if (!oVar.M.isEmpty()) {
                if (this.L.isEmpty()) {
                    this.L = oVar.M;
                    this.f6631s &= -262145;
                } else {
                    E();
                    this.L.addAll(oVar.M);
                }
            }
            if (!oVar.N.isEmpty()) {
                if (this.M.isEmpty()) {
                    this.M = oVar.N;
                    this.f6631s &= -524289;
                } else {
                    C();
                    this.M.addAll(oVar.N);
                }
            }
            if (!oVar.O.isEmpty()) {
                if (this.N.isEmpty()) {
                    this.N = oVar.O;
                    this.f6631s &= -1048577;
                } else {
                    w();
                    this.N.addAll(oVar.O);
                }
            }
            if (!oVar.P.isEmpty()) {
                if (this.O.isEmpty()) {
                    this.O = oVar.P;
                    this.f6631s &= -2097153;
                } else {
                    B();
                    this.O.addAll(oVar.P);
                }
            }
            p(oVar);
            l(j().h(oVar.f6622r));
            return this;
        }

        @Override
        public ib.i.b k(ib.i message) {
            return k((o) message);
        }
        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // ib.p.a
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            o partial = null;
            try {
                partial = (o) o.T.c(eVar, gVar);
            } catch (ib.k exception) {
                partial = (o) exception.a();
                throw exception;
            } finally {
                if (partial != null) {
                    k(partial);
                }
            }
            return this;
        }

        public b K(r rVar) {
            if ((this.f6631s & 64) != 64 || this.f6638z == r.X()) {
                this.f6638z = rVar;
            } else {
                this.f6638z = r.y0(this.f6638z).z(rVar).s();
            }
            this.f6631s |= 64;
            return this;
        }

        public b L(r rVar) {
            if ((this.f6631s & 8) != 8 || this.f6635w == r.X()) {
                this.f6635w = rVar;
            } else {
                this.f6635w = r.y0(this.f6635w).z(rVar).s();
            }
            this.f6631s |= 8;
            return this;
        }

        public b M(v vVar) {
            if ((this.f6631s & 2048) != 2048 || this.E == v.P()) {
                this.E = vVar;
            } else {
                this.E = v.g0(this.E).y(vVar).s();
            }
            this.f6631s |= 2048;
            return this;
        }

        public b N(int i10) {
            this.f6631s |= 1;
            this.f6632t = i10;
            return this;
        }

        public b O(int i10) {
            this.f6631s |= 4096;
            this.F = i10;
            return this;
        }

        public b P(int i10) {
            this.f6631s |= 4;
            this.f6634v = i10;
            return this;
        }

        public b Q(int i10) {
            this.f6631s |= 2;
            this.f6633u = i10;
            return this;
        }

        public b R(int i10) {
            this.f6631s |= Uuid.SIZE_BITS;
            this.A = i10;
            return this;
        }

        public b S(int i10) {
            this.f6631s |= 16;
            this.f6636x = i10;
            return this;
        }

        public b T(int i10) {
            this.f6631s |= ConstantsKt.DEFAULT_BUFFER_SIZE;
            this.G = i10;
            return this;
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public o build() {
            o oVarS = s();
            if (oVarS.d()) {
                return oVarS;
            }
            throw ib.a.AbstractC0213a.i(oVarS);
        }

        public o s() {
            o oVar = new o(this);
            int i10 = this.f6631s;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            oVar.f6624t = this.f6632t;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            oVar.f6625u = this.f6633u;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            oVar.f6626v = this.f6634v;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            oVar.f6627w = this.f6635w;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            oVar.f6628x = this.f6636x;
            if ((this.f6631s & 32) == 32) {
                this.f6637y = Collections.unmodifiableList(this.f6637y);
                this.f6631s &= -33;
            }
            oVar.f6629y = this.f6637y;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            oVar.f6630z = this.f6638z;
            if ((i10 & Uuid.SIZE_BITS) == 128) {
                i11 |= 64;
            }
            oVar.A = this.A;
            if ((this.f6631s & Spliterator.NONNULL) == 256) {
                this.B = Collections.unmodifiableList(this.B);
                this.f6631s &= -257;
            }
            oVar.B = this.B;
            if ((this.f6631s & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
                this.C = Collections.unmodifiableList(this.C);
                this.f6631s &= -513;
            }
            oVar.C = this.C;
            if ((this.f6631s & Spliterator.IMMUTABLE) == 1024) {
                this.D = Collections.unmodifiableList(this.D);
                this.f6631s &= -1025;
            }
            oVar.E = this.D;
            if ((i10 & 2048) == 2048) {
                i11 |= Uuid.SIZE_BITS;
            }
            oVar.F = this.E;
            if ((i10 & 4096) == 4096) {
                i11 |= Spliterator.NONNULL;
            }
            oVar.G = this.F;
            if ((i10 & ConstantsKt.DEFAULT_BUFFER_SIZE) == 8192) {
                i11 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
            }
            oVar.H = this.G;
            if ((this.f6631s & Spliterator.SUBSIZED) == 16384) {
                this.H = Collections.unmodifiableList(this.H);
                this.f6631s &= -16385;
            }
            oVar.I = this.H;
            if ((this.f6631s & 32768) == 32768) {
                this.I = Collections.unmodifiableList(this.I);
                this.f6631s &= -32769;
            }
            oVar.J = this.I;
            if ((this.f6631s & Character.MIN_SUPPLEMENTARY_CODE_POINT) == 65536) {
                this.J = Collections.unmodifiableList(this.J);
                this.f6631s &= -65537;
            }
            oVar.K = this.J;
            if ((this.f6631s & 131072) == 131072) {
                this.K = Collections.unmodifiableList(this.K);
                this.f6631s &= -131073;
            }
            oVar.L = this.K;
            if ((this.f6631s & 262144) == 262144) {
                this.L = Collections.unmodifiableList(this.L);
                this.f6631s &= -262145;
            }
            oVar.M = this.L;
            if ((this.f6631s & 524288) == 524288) {
                this.M = Collections.unmodifiableList(this.M);
                this.f6631s &= -524289;
            }
            oVar.N = this.M;
            if ((this.f6631s & 1048576) == 1048576) {
                this.N = Collections.unmodifiableList(this.N);
                this.f6631s &= -1048577;
            }
            oVar.O = this.N;
            if ((this.f6631s & 2097152) == 2097152) {
                this.O = Collections.unmodifiableList(this.O);
                this.f6631s &= -2097153;
            }
            oVar.P = this.O;
            oVar.f6623s = i11;
            return oVar;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return u().k(s());
        }
    }

    static {
        o oVar = new o(true);
        S = oVar;
        oVar.l1();
    }

    private void l1() {
        this.f6624t = 518;
        this.f6625u = 2054;
        this.f6626v = 0;
        this.f6627w = r.X();
        this.f6628x = 0;
        List list = Collections.EMPTY_LIST;
        this.f6629y = list;
        this.f6630z = r.X();
        this.A = 0;
        this.B = list;
        this.C = list;
        this.E = list;
        this.F = v.P();
        this.G = 0;
        this.H = 0;
        this.I = list;
        this.J = list;
        this.K = list;
        this.L = list;
        this.M = list;
        this.N = list;
        this.O = list;
        this.P = list;
    }

    public static b m1() {
        return b.u();
    }

    public static b n1(o oVar) {
        return m1().k(oVar);
    }

    public static o z0() {
        return S;
    }

    @Override // ib.q
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public o a() {
        return S;
    }

    public bb.b B0(int i10) {
        return (bb.b) this.P.get(i10);
    }

    public int C0() {
        return this.P.size();
    }

    public List D0() {
        return this.P;
    }

    public bb.b E0(int i10) {
        return (bb.b) this.N.get(i10);
    }

    public int F0() {
        return this.N.size();
    }

    public List G0() {
        return this.N;
    }

    public int H0() {
        return this.f6624t;
    }

    public bb.b I0(int i10) {
        return (bb.b) this.L.get(i10);
    }

    public int J0() {
        return this.L.size();
    }

    public List K0() {
        return this.L;
    }

    public int L0() {
        return this.G;
    }

    public int M0() {
        return this.f6626v;
    }

    public int N0() {
        return this.f6625u;
    }

    public r O0() {
        return this.f6630z;
    }

    public int P0() {
        return this.A;
    }

    public r Q0() {
        return this.f6627w;
    }

    public int R0() {
        return this.f6628x;
    }

    public bb.b S0(int i10) {
        return (bb.b) this.M.get(i10);
    }

    public int T0() {
        return this.M.size();
    }

    public List U0() {
        return this.M;
    }

    public int V0() {
        return this.H;
    }

    public v W0() {
        return this.F;
    }

    public t X0(int i10) {
        return (t) this.f6629y.get(i10);
    }

    public int Y0() {
        return this.f6629y.size();
    }

    public List Z0() {
        return this.f6629y;
    }

    public List a1() {
        return this.I;
    }

    @Override // ib.p
    public int b() {
        int i10 = this.R;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f6623s & 2) == 2 ? ib.f.o(1, this.f6625u) : 0;
        if ((this.f6623s & 4) == 4) {
            iO += ib.f.o(2, this.f6626v);
        }
        if ((this.f6623s & 8) == 8) {
            iO += ib.f.r(3, this.f6627w);
        }
        for (int i11 = 0; i11 < this.f6629y.size(); i11++) {
            iO += ib.f.r(4, (ib.p) this.f6629y.get(i11));
        }
        if ((this.f6623s & 32) == 32) {
            iO += ib.f.r(5, this.f6630z);
        }
        if ((this.f6623s & Uuid.SIZE_BITS) == 128) {
            iO += ib.f.r(6, this.F);
        }
        if ((this.f6623s & Spliterator.NONNULL) == 256) {
            iO += ib.f.o(7, this.G);
        }
        if ((this.f6623s & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
            iO += ib.f.o(8, this.H);
        }
        if ((this.f6623s & 16) == 16) {
            iO += ib.f.o(9, this.f6628x);
        }
        if ((this.f6623s & 64) == 64) {
            iO += ib.f.o(10, this.A);
        }
        if ((this.f6623s & 1) == 1) {
            iO += ib.f.o(11, this.f6624t);
        }
        for (int i12 = 0; i12 < this.B.size(); i12++) {
            iO += ib.f.r(12, (ib.p) this.B.get(i12));
        }
        int iP = 0;
        for (int i13 = 0; i13 < this.C.size(); i13++) {
            iP += ib.f.p(((Integer) this.C.get(i13)).intValue());
        }
        int iR = iO + iP;
        if (!x0().isEmpty()) {
            iR = iR + 1 + ib.f.p(iP);
        }
        this.D = iP;
        for (int i14 = 0; i14 < this.K.size(); i14++) {
            iR += ib.f.r(14, (ib.p) this.K.get(i14));
        }
        for (int i15 = 0; i15 < this.L.size(); i15++) {
            iR += ib.f.r(15, (ib.p) this.L.get(i15));
        }
        for (int i16 = 0; i16 < this.M.size(); i16++) {
            iR += ib.f.r(16, (ib.p) this.M.get(i16));
        }
        for (int i17 = 0; i17 < this.E.size(); i17++) {
            iR += ib.f.r(17, (ib.p) this.E.get(i17));
        }
        int iP2 = 0;
        for (int i18 = 0; i18 < this.I.size(); i18++) {
            iP2 += ib.f.p(((Integer) this.I.get(i18)).intValue());
        }
        int size = iR + iP2 + (a1().size() * 2);
        for (int i19 = 0; i19 < this.J.size(); i19++) {
            size += ib.f.r(32, (ib.p) this.J.get(i19));
        }
        for (int i20 = 0; i20 < this.N.size(); i20++) {
            size += ib.f.r(33, (ib.p) this.N.get(i20));
        }
        for (int i21 = 0; i21 < this.O.size(); i21++) {
            size += ib.f.r(34, (ib.p) this.O.get(i21));
        }
        for (int i22 = 0; i22 < this.P.size(); i22++) {
            size += ib.f.r(35, (ib.p) this.P.get(i22));
        }
        int iT = size + t() + this.f6622r.size();
        this.R = iT;
        return iT;
    }

    public boolean b1() {
        return (this.f6623s & 1) == 1;
    }

    public boolean c1() {
        return (this.f6623s & Spliterator.NONNULL) == 256;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.Q;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!d1()) {
            this.Q = (byte) 0;
            return false;
        }
        if (h1() && !Q0().d()) {
            this.Q = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < Y0(); i10++) {
            if (!X0(i10).d()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        if (f1() && !O0().d()) {
            this.Q = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < w0(); i11++) {
            if (!v0(i11).d()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < t0(); i12++) {
            if (!s0(i12).d()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        if (k1() && !W0().d()) {
            this.Q = (byte) 0;
            return false;
        }
        for (int i13 = 0; i13 < r0(); i13++) {
            if (!q0(i13).d()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < l0(); i14++) {
            if (!k0(i14).d()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < J0(); i15++) {
            if (!I0(i15).d()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < T0(); i16++) {
            if (!S0(i16).d()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < F0(); i17++) {
            if (!E0(i17).d()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i18 = 0; i18 < o0(); i18++) {
            if (!n0(i18).d()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        for (int i19 = 0; i19 < C0(); i19++) {
            if (!B0(i19).d()) {
                this.Q = (byte) 0;
                return false;
            }
        }
        if (s()) {
            this.Q = (byte) 1;
            return true;
        }
        this.Q = (byte) 0;
        return false;
    }

    public boolean d1() {
        return (this.f6623s & 4) == 4;
    }

    public boolean e1() {
        return (this.f6623s & 2) == 2;
    }

    public boolean f1() {
        return (this.f6623s & 32) == 32;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        ib.i.d.a aVarY = y();
        if ((this.f6623s & 2) == 2) {
            fVar.Z(1, this.f6625u);
        }
        if ((this.f6623s & 4) == 4) {
            fVar.Z(2, this.f6626v);
        }
        if ((this.f6623s & 8) == 8) {
            fVar.c0(3, this.f6627w);
        }
        for (int i10 = 0; i10 < this.f6629y.size(); i10++) {
            fVar.c0(4, (ib.p) this.f6629y.get(i10));
        }
        if ((this.f6623s & 32) == 32) {
            fVar.c0(5, this.f6630z);
        }
        if ((this.f6623s & Uuid.SIZE_BITS) == 128) {
            fVar.c0(6, this.F);
        }
        if ((this.f6623s & Spliterator.NONNULL) == 256) {
            fVar.Z(7, this.G);
        }
        if ((this.f6623s & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
            fVar.Z(8, this.H);
        }
        if ((this.f6623s & 16) == 16) {
            fVar.Z(9, this.f6628x);
        }
        if ((this.f6623s & 64) == 64) {
            fVar.Z(10, this.A);
        }
        if ((this.f6623s & 1) == 1) {
            fVar.Z(11, this.f6624t);
        }
        for (int i11 = 0; i11 < this.B.size(); i11++) {
            fVar.c0(12, (ib.p) this.B.get(i11));
        }
        if (x0().size() > 0) {
            fVar.n0(106);
            fVar.n0(this.D);
        }
        for (int i12 = 0; i12 < this.C.size(); i12++) {
            fVar.a0(((Integer) this.C.get(i12)).intValue());
        }
        for (int i13 = 0; i13 < this.K.size(); i13++) {
            fVar.c0(14, (ib.p) this.K.get(i13));
        }
        for (int i14 = 0; i14 < this.L.size(); i14++) {
            fVar.c0(15, (ib.p) this.L.get(i14));
        }
        for (int i15 = 0; i15 < this.M.size(); i15++) {
            fVar.c0(16, (ib.p) this.M.get(i15));
        }
        for (int i16 = 0; i16 < this.E.size(); i16++) {
            fVar.c0(17, (ib.p) this.E.get(i16));
        }
        for (int i17 = 0; i17 < this.I.size(); i17++) {
            fVar.Z(31, ((Integer) this.I.get(i17)).intValue());
        }
        for (int i18 = 0; i18 < this.J.size(); i18++) {
            fVar.c0(32, (ib.p) this.J.get(i18));
        }
        for (int i19 = 0; i19 < this.N.size(); i19++) {
            fVar.c0(33, (ib.p) this.N.get(i19));
        }
        for (int i20 = 0; i20 < this.O.size(); i20++) {
            fVar.c0(34, (ib.p) this.O.get(i20));
        }
        for (int i21 = 0; i21 < this.P.size(); i21++) {
            fVar.c0(35, (ib.p) this.P.get(i21));
        }
        aVarY.a(19000, fVar);
        fVar.h0(this.f6622r);
    }

    public boolean g1() {
        return (this.f6623s & 64) == 64;
    }

    public boolean h1() {
        return (this.f6623s & 8) == 8;
    }

    public boolean i1() {
        return (this.f6623s & 16) == 16;
    }

    public boolean j1() {
        return (this.f6623s & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512;
    }

    public bb.b k0(int i10) {
        return (bb.b) this.K.get(i10);
    }

    public boolean k1() {
        return (this.f6623s & Uuid.SIZE_BITS) == 128;
    }

    public int l0() {
        return this.K.size();
    }

    public List m0() {
        return this.K;
    }

    public bb.b n0(int i10) {
        return (bb.b) this.O.get(i10);
    }

    public int o0() {
        return this.O.size();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: o1, reason: merged with bridge method [inline-methods] */
    public b c() {
        return m1();
    }

    public List p0() {
        return this.O;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public b f() {
        return n1(this);
    }

    public d q0(int i10) {
        return (d) this.J.get(i10);
    }

    public int r0() {
        return this.J.size();
    }

    public v s0(int i10) {
        return (v) this.E.get(i10);
    }

    public int t0() {
        return this.E.size();
    }

    public List u0() {
        return this.E;
    }

    public r v0(int i10) {
        return (r) this.B.get(i10);
    }

    public int w0() {
        return this.B.size();
    }

    public List x0() {
        return this.C;
    }

    public List y0() {
        return this.B;
    }

    private o(ib.i.c cVar) {
        super(cVar);
        this.D = -1;
        this.Q = (byte) -1;
        this.R = -1;
        this.f6622r = cVar.j();
    }

    private o(boolean z10) {
        this.D = -1;
        this.Q = (byte) -1;
        this.R = -1;
        this.f6622r = ib.d.f12023p;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:136:0x036f  */
    /* JADX WARN: Code duplicated, block: B:139:0x037d  */
    /* JADX WARN: Code duplicated, block: B:142:0x038b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0399  */
    /* JADX WARN: Code duplicated, block: B:148:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:154:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:157:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:160:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:163:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:166:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:169:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:9:0x0046  */
    /* JADX WARN: Multi-variable type inference failed */
    private <T extends Throwable> o(ib.e eVar, ib.g gVar) throws T {

        int i10;
        int i11;
        this.D = -1;
        this.Q = (byte) -1;
        this.R = -1;
        l1();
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
                        this.f6623s |= 2;
                        this.f6625u = eVar.r();
                        break;
                    case 16:
                        this.f6623s |= 4;
                        this.f6626v = eVar.r();
                        break;
                    case 26:
                        r.c cVarA0 = (this.f6623s & 8) == 8 ? this.f6627w.A0() : null;
                        r rVar = (r) eVar.t(r.K, gVar);
                        this.f6627w = rVar;
                        if (cVarA0 != null) {
                            cVarA0.z(rVar);
                            this.f6627w = cVarA0.s();
                        }
                        this.f6623s |= 8;
                        break;
                    case 34:
                        if ((i12 & 32) != 32) {
                            this.f6629y = new ArrayList();
                            i12 |= 32;
                        }
                        this.f6629y.add(eVar.t(t.D, gVar));
                        break;
                    case 42:
                        r.c cVarA1 = (this.f6623s & 32) == 32 ? this.f6630z.A0() : null;
                        r rVar2 = (r) eVar.t(r.K, gVar);
                        this.f6630z = rVar2;
                        if (cVarA1 != null) {
                            cVarA1.z(rVar2);
                            this.f6630z = cVarA1.s();
                        }
                        this.f6623s |= 32;
                        break;
                    case 50:
                        v.b bVarI0 = (this.f6623s & Uuid.SIZE_BITS) == 128 ? this.F.i0() : null;
                        v vVar = (v) eVar.t(v.E, gVar);
                        this.F = vVar;
                        if (bVarI0 != null) {
                            bVarI0.y(vVar);
                            this.F = bVarI0.s();
                        }
                        this.f6623s |= Uuid.SIZE_BITS;
                        break;
                    case 56:
                        this.f6623s |= Spliterator.NONNULL;
                        this.G = eVar.r();
                        break;
                    case 64:
                        this.f6623s |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                        this.H = eVar.r();
                        break;
                    case 72:
                        this.f6623s |= 16;
                        this.f6628x = eVar.r();
                        break;
                    case 80:
                        this.f6623s |= 64;
                        this.A = eVar.r();
                        break;
                    case 88:
                        this.f6623s |= 1;
                        this.f6624t = eVar.r();
                        break;
                    case 98:
                        if ((i12 & Spliterator.NONNULL) != 256) {
                            this.B = new ArrayList();
                            i12 |= Spliterator.NONNULL;
                        }
                        this.B.add(eVar.t(r.K, gVar));
                        break;
                    case 104:
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 512) {
                            this.C = new ArrayList();
                            i12 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                        }
                        this.C.add(Integer.valueOf(eVar.r()));
                        break;
                    case 106:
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
                    case 114:
                        if ((i12 & Character.MIN_SUPPLEMENTARY_CODE_POINT) != 65536) {
                            this.K = new ArrayList();
                            i12 |= Character.MIN_SUPPLEMENTARY_CODE_POINT;
                        }
                        this.K.add(eVar.t(bb.b.f6380x, gVar));
                        break;
                    case 122:
                        if ((i12 & 131072) != 131072) {
                            this.L = new ArrayList();
                            i12 |= 131072;
                        }
                        this.L.add(eVar.t(bb.b.f6380x, gVar));
                        break;
                    case 130:
                        if ((i12 & 262144) != 262144) {
                            this.M = new ArrayList();
                            i12 |= 262144;
                        }
                        this.M.add(eVar.t(bb.b.f6380x, gVar));
                        break;
                    case 138:
                        if ((i12 & Spliterator.IMMUTABLE) != 1024) {
                            this.E = new ArrayList();
                            i12 |= Spliterator.IMMUTABLE;
                        }
                        this.E.add(eVar.t(v.E, gVar));
                        break;
                    case 248:
                        if ((i12 & Spliterator.SUBSIZED) != 16384) {
                            this.I = new ArrayList();
                            i12 |= Spliterator.SUBSIZED;
                        }
                        this.I.add(Integer.valueOf(eVar.r()));
                        break;
                    case 250:
                        int i14 = eVar.i(eVar.z());
                        if ((i12 & Spliterator.SUBSIZED) != 16384 && eVar.e() > 0) {
                            this.I = new ArrayList();
                            i12 |= Spliterator.SUBSIZED;
                        }
                        while (eVar.e() > 0) {
                            this.I.add(Integer.valueOf(eVar.r()));
                        }
                        eVar.h(i14);
                        break;
                    case 258:
                        if ((i12 & 32768) != 32768) {
                            this.J = new ArrayList();
                            i12 |= 32768;
                        }
                        this.J.add(eVar.t(bb.d.f6460x, gVar));
                        break;
                    case 266:
                        if ((i12 & 524288) != 524288) {
                            this.N = new ArrayList();
                            i12 |= 524288;
                        }
                        this.N.add(eVar.t(bb.b.f6380x, gVar));
                        break;
                    case 274:
                        if ((i12 & 1048576) != 1048576) {
                            this.O = new ArrayList();
                            i12 |= 1048576;
                        }
                        this.O.add(eVar.t(bb.b.f6380x, gVar));
                        break;
                    case 282:
                        if ((i12 & 2097152) != 2097152) {
                            this.P = new ArrayList();
                            i12 |= 2097152;
                        }
                        this.P.add(eVar.t(bb.b.f6380x, gVar));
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
                        this.f6629y = Collections.unmodifiableList(this.f6629y);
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
                    if ((i12 & 131072) == 131072) {
                        this.L = Collections.unmodifiableList(this.L);
                    }
                    if ((i12 & 262144) == 262144) {
                        this.M = Collections.unmodifiableList(this.M);
                    }
                    if ((i12 & Spliterator.IMMUTABLE) == 1024) {
                        this.E = Collections.unmodifiableList(this.E);
                    }
                    if ((i12 & Spliterator.SUBSIZED) == 16384) {
                        this.I = Collections.unmodifiableList(this.I);
                    }
                    if ((i12 & 32768) == 32768) {
                        this.J = Collections.unmodifiableList(this.J);
                    }
                    if ((i12 & 524288) == 524288) {
                        this.N = Collections.unmodifiableList(this.N);
                    }
                    if ((i12 & 1048576) == 1048576) {
                        this.O = Collections.unmodifiableList(this.O);
                    }
                    if ((i12 & 2097152) == 2097152) {
                        this.P = Collections.unmodifiableList(this.P);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused2) {
                    } finally {
                        this.f6622r = bVarW.f();
                    }
                    m();
        }
    }
}
