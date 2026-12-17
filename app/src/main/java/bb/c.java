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
public final class c extends ib.i.d implements ib.q {
    private static final bb.c W;
    public static ib.r X = new a();
    private List A;
    private int B;
    private List C;
    private List D;
    private int E;
    private List F;
    private List G;
    private List H;
    private List I;
    private List J;
    private List K;
    private int L;
    private int M;
    private r N;
    private int O;
    private List P;
    private u Q;
    private List R;
    private x S;
    private List T;
    private byte U;
    private int V;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ib.d f6432r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6433s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6434t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6435u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6436v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f6437w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f6438x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f6439y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6440z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public bb.c c(ib.e eVar, ib.g gVar) {
            return new bb.c(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.c { // ABI lowering: restore ib/q on emitted Lbb/c$b; metadata; do not ship raw.
        private List A;
        private List B;
        private List C;
        private List D;
        private List E;
        private List F;
        private List G;
        private List H;
        private int I;
        private r J;
        private int K;
        private List L;
        private u M;
        private List N;
        private x O;
        private List P;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6441s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f6442t = 6;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f6443u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f6444v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private List f6445w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private List f6446x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private List f6447y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private List f6448z;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f6445w = list;
            this.f6446x = list;
            this.f6447y = list;
            this.f6448z = list;
            this.A = list;
            this.B = list;
            this.C = list;
            this.D = list;
            this.E = list;
            this.F = list;
            this.G = list;
            this.H = list;
            this.J = r.X();
            this.L = list;
            this.M = bb.u.w();
            this.N = list;
            this.O = x.u();
            this.P = list;
            K();
        }

        private void A() {
            if ((this.f6441s & ConstantsKt.DEFAULT_BUFFER_SIZE) != 8192) {
                this.G = new ArrayList(this.G);
                this.f6441s |= ConstantsKt.DEFAULT_BUFFER_SIZE;
            }
        }

        private void B() {
            if ((this.f6441s & Spliterator.IMMUTABLE) != 1024) {
                this.D = new ArrayList(this.D);
                this.f6441s |= Spliterator.IMMUTABLE;
            }
        }

        private void C() {
            if ((this.f6441s & 64) != 64) {
                this.f6448z = new ArrayList(this.f6448z);
                this.f6441s |= 64;
            }
        }

        private void D() {
            if ((this.f6441s & 2048) != 2048) {
                this.E = new ArrayList(this.E);
                this.f6441s |= 2048;
            }
        }

        private void E() {
            if ((this.f6441s & Spliterator.SUBSIZED) != 16384) {
                this.H = new ArrayList(this.H);
                this.f6441s |= Spliterator.SUBSIZED;
            }
        }

        private void F() {
            if ((this.f6441s & 32) != 32) {
                this.f6447y = new ArrayList(this.f6447y);
                this.f6441s |= 32;
            }
        }

        private void G() {
            if ((this.f6441s & 16) != 16) {
                this.f6446x = new ArrayList(this.f6446x);
                this.f6441s |= 16;
            }
        }

        private void H() {
            if ((this.f6441s & 4096) != 4096) {
                this.F = new ArrayList(this.F);
                this.f6441s |= 4096;
            }
        }

        private void I() {
            if ((this.f6441s & 8) != 8) {
                this.f6445w = new ArrayList(this.f6445w);
                this.f6441s |= 8;
            }
        }

        private void J() {
            if ((this.f6441s & 1048576) != 1048576) {
                this.N = new ArrayList(this.N);
                this.f6441s |= 1048576;
            }
        }

        private void K() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b u() {
            return new b();
        }

        private void v() {
            if ((this.f6441s & 262144) != 262144) {
                this.L = new ArrayList(this.L);
                this.f6441s |= 262144;
            }
        }

        private void w() {
            if ((this.f6441s & 4194304) != 4194304) {
                this.P = new ArrayList(this.P);
                this.f6441s |= 4194304;
            }
        }

        private void x() {
            if ((this.f6441s & ConstantsKt.MINIMUM_BLOCK_SIZE) != 512) {
                this.C = new ArrayList(this.C);
                this.f6441s |= ConstantsKt.MINIMUM_BLOCK_SIZE;
            }
        }

        private void y() {
            if ((this.f6441s & Spliterator.NONNULL) != 256) {
                this.B = new ArrayList(this.B);
                this.f6441s |= Spliterator.NONNULL;
            }
        }

        private void z() {
            if ((this.f6441s & Uuid.SIZE_BITS) != 128) {
                this.A = new ArrayList(this.A);
                this.f6441s |= Uuid.SIZE_BITS;
            }
        }

        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public b L(bb.c cVar) {
            if (cVar == bb.c.B0()) {
                return this;
            }
            if (cVar.h1()) {
                R(cVar.G0());
            }
            if (cVar.i1()) {
                S(cVar.H0());
            }
            if (cVar.g1()) {
                Q(cVar.r0());
            }
            if (!cVar.f6437w.isEmpty()) {
                if (this.f6445w.isEmpty()) {
                    this.f6445w = cVar.f6437w;
                    this.f6441s &= -9;
                } else {
                    I();
                    this.f6445w.addAll(cVar.f6437w);
                }
            }
            if (!cVar.f6438x.isEmpty()) {
                if (this.f6446x.isEmpty()) {
                    this.f6446x = cVar.f6438x;
                    this.f6441s &= -17;
                } else {
                    G();
                    this.f6446x.addAll(cVar.f6438x);
                }
            }
            if (!cVar.f6439y.isEmpty()) {
                if (this.f6447y.isEmpty()) {
                    this.f6447y = cVar.f6439y;
                    this.f6441s &= -33;
                } else {
                    F();
                    this.f6447y.addAll(cVar.f6439y);
                }
            }
            if (!cVar.A.isEmpty()) {
                if (this.f6448z.isEmpty()) {
                    this.f6448z = cVar.A;
                    this.f6441s &= -65;
                } else {
                    C();
                    this.f6448z.addAll(cVar.A);
                }
            }
            if (!cVar.C.isEmpty()) {
                if (this.A.isEmpty()) {
                    this.A = cVar.C;
                    this.f6441s &= -129;
                } else {
                    z();
                    this.A.addAll(cVar.C);
                }
            }
            if (!cVar.D.isEmpty()) {
                if (this.B.isEmpty()) {
                    this.B = cVar.D;
                    this.f6441s &= -257;
                } else {
                    y();
                    this.B.addAll(cVar.D);
                }
            }
            if (!cVar.F.isEmpty()) {
                if (this.C.isEmpty()) {
                    this.C = cVar.F;
                    this.f6441s &= -513;
                } else {
                    x();
                    this.C.addAll(cVar.F);
                }
            }
            if (!cVar.G.isEmpty()) {
                if (this.D.isEmpty()) {
                    this.D = cVar.G;
                    this.f6441s &= -1025;
                } else {
                    B();
                    this.D.addAll(cVar.G);
                }
            }
            if (!cVar.H.isEmpty()) {
                if (this.E.isEmpty()) {
                    this.E = cVar.H;
                    this.f6441s &= -2049;
                } else {
                    D();
                    this.E.addAll(cVar.H);
                }
            }
            if (!cVar.I.isEmpty()) {
                if (this.F.isEmpty()) {
                    this.F = cVar.I;
                    this.f6441s &= -4097;
                } else {
                    H();
                    this.F.addAll(cVar.I);
                }
            }
            if (!cVar.J.isEmpty()) {
                if (this.G.isEmpty()) {
                    this.G = cVar.J;
                    this.f6441s &= -8193;
                } else {
                    A();
                    this.G.addAll(cVar.J);
                }
            }
            if (!cVar.K.isEmpty()) {
                if (this.H.isEmpty()) {
                    this.H = cVar.K;
                    this.f6441s &= -16385;
                } else {
                    E();
                    this.H.addAll(cVar.K);
                }
            }
            if (cVar.j1()) {
                T(cVar.L0());
            }
            if (cVar.k1()) {
                N(cVar.M0());
            }
            if (cVar.l1()) {
                U(cVar.N0());
            }
            if (!cVar.P.isEmpty()) {
                if (this.L.isEmpty()) {
                    this.L = cVar.P;
                    this.f6441s &= -262145;
                } else {
                    v();
                    this.L.addAll(cVar.P);
                }
            }
            if (cVar.m1()) {
                O(cVar.d1());
            }
            if (!cVar.R.isEmpty()) {
                if (this.N.isEmpty()) {
                    this.N = cVar.R;
                    this.f6441s &= -1048577;
                } else {
                    J();
                    this.N.addAll(cVar.R);
                }
            }
            if (cVar.n1()) {
                P(cVar.f1());
            }
            if (!cVar.T.isEmpty()) {
                if (this.P.isEmpty()) {
                    this.P = cVar.T;
                    this.f6441s &= -4194305;
                } else {
                    w();
                    this.P.addAll(cVar.T);
                }
            }
            p(cVar);
            l(j().h(cVar.f6432r));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public <T extends Throwable> b M(ib.e eVar, ib.g gVar) throws ib.k, T {
            bb.c partial = null;
            try {
                partial = (bb.c) bb.c.X.c(eVar, gVar);
            } catch (ib.k exception) {
                partial = (bb.c) exception.a();
                throw exception;
            } catch (IOException failure) {
                throw (T) failure;
            } finally {
                if (partial != null) {
                    L(partial);
                }
            }
            return this;
        }

        public b N(r rVar) {
            if ((this.f6441s & Character.MIN_SUPPLEMENTARY_CODE_POINT) != 65536 || this.J == r.X()) {
                this.J = rVar;
            } else {
                this.J = r.y0(this.J).z(rVar).s();
            }
            this.f6441s |= Character.MIN_SUPPLEMENTARY_CODE_POINT;
            return this;
        }

        public b O(u uVar) {
            if ((this.f6441s & 524288) != 524288 || this.M == bb.u.w()) {
                this.M = uVar;
            } else {
                this.M = u.E(this.M).k(uVar).o();
            }
            this.f6441s |= 524288;
            return this;
        }

        public b P(x xVar) {
            if ((this.f6441s & 2097152) != 2097152 || this.O == x.u()) {
                this.O = xVar;
            } else {
                this.O = x.z(this.O).k(xVar).o();
            }
            this.f6441s |= 2097152;
            return this;
        }

        public b Q(int i10) {
            this.f6441s |= 4;
            this.f6444v = i10;
            return this;
        }

        public b R(int i10) {
            this.f6441s |= 1;
            this.f6442t = i10;
            return this;
        }

        public b S(int i10) {
            this.f6441s |= 2;
            this.f6443u = i10;
            return this;
        }

        public b T(int i10) {
            this.f6441s |= 32768;
            this.I = i10;
            return this;
        }

        public b U(int i10) {
            this.f6441s |= 131072;
            this.K = i10;
            return this;
        }

        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public bb.c r() {
            bb.c cVarS = s();
            if (cVarS.d()) {
                return cVarS;
            }
            throw ib.a.AbstractC0213a.i(cVarS);
        }

        public bb.c s() {
            bb.c cVar = new bb.c(this);
            int i10 = this.f6441s;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            cVar.f6434t = this.f6442t;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            cVar.f6435u = this.f6443u;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            cVar.f6436v = this.f6444v;
            if ((this.f6441s & 8) == 8) {
                this.f6445w = Collections.unmodifiableList(this.f6445w);
                this.f6441s &= -9;
            }
            cVar.f6437w = this.f6445w;
            if ((this.f6441s & 16) == 16) {
                this.f6446x = Collections.unmodifiableList(this.f6446x);
                this.f6441s &= -17;
            }
            cVar.f6438x = this.f6446x;
            if ((this.f6441s & 32) == 32) {
                this.f6447y = Collections.unmodifiableList(this.f6447y);
                this.f6441s &= -33;
            }
            cVar.f6439y = this.f6447y;
            if ((this.f6441s & 64) == 64) {
                this.f6448z = Collections.unmodifiableList(this.f6448z);
                this.f6441s &= -65;
            }
            cVar.A = this.f6448z;
            if ((this.f6441s & Uuid.SIZE_BITS) == 128) {
                this.A = Collections.unmodifiableList(this.A);
                this.f6441s &= -129;
            }
            cVar.C = this.A;
            if ((this.f6441s & Spliterator.NONNULL) == 256) {
                this.B = Collections.unmodifiableList(this.B);
                this.f6441s &= -257;
            }
            cVar.D = this.B;
            if ((this.f6441s & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
                this.C = Collections.unmodifiableList(this.C);
                this.f6441s &= -513;
            }
            cVar.F = this.C;
            if ((this.f6441s & Spliterator.IMMUTABLE) == 1024) {
                this.D = Collections.unmodifiableList(this.D);
                this.f6441s &= -1025;
            }
            cVar.G = this.D;
            if ((this.f6441s & 2048) == 2048) {
                this.E = Collections.unmodifiableList(this.E);
                this.f6441s &= -2049;
            }
            cVar.H = this.E;
            if ((this.f6441s & 4096) == 4096) {
                this.F = Collections.unmodifiableList(this.F);
                this.f6441s &= -4097;
            }
            cVar.I = this.F;
            if ((this.f6441s & ConstantsKt.DEFAULT_BUFFER_SIZE) == 8192) {
                this.G = Collections.unmodifiableList(this.G);
                this.f6441s &= -8193;
            }
            cVar.J = this.G;
            if ((this.f6441s & Spliterator.SUBSIZED) == 16384) {
                this.H = Collections.unmodifiableList(this.H);
                this.f6441s &= -16385;
            }
            cVar.K = this.H;
            if ((i10 & 32768) == 32768) {
                i11 |= 8;
            }
            cVar.M = this.I;
            if ((i10 & Character.MIN_SUPPLEMENTARY_CODE_POINT) == 65536) {
                i11 |= 16;
            }
            cVar.N = this.J;
            if ((i10 & 131072) == 131072) {
                i11 |= 32;
            }
            cVar.O = this.K;
            if ((this.f6441s & 262144) == 262144) {
                this.L = Collections.unmodifiableList(this.L);
                this.f6441s &= -262145;
            }
            cVar.P = this.L;
            if ((i10 & 524288) == 524288) {
                i11 |= 64;
            }
            cVar.Q = this.M;
            if ((this.f6441s & 1048576) == 1048576) {
                this.N = Collections.unmodifiableList(this.N);
                this.f6441s &= -1048577;
            }
            cVar.R = this.N;
            if ((i10 & 2097152) == 2097152) {
                i11 |= Uuid.SIZE_BITS;
            }
            cVar.S = this.O;
            if ((this.f6441s & 4194304) == 4194304) {
                this.P = Collections.unmodifiableList(this.P);
                this.f6441s &= -4194305;
            }
            cVar.T = this.P;
            cVar.f6433s = i11;
            return cVar;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b t() {
            return u().L(s());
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
            return M(eVar, gVar);
        }

        @Override
        public ib.i.b k(ib.i message) {
            return L((bb.c) message);
        }
}

    /* JADX INFO: renamed from: bb.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum EnumC0108c implements ib.j.a {
        CLASS(0, 0),
        INTERFACE(1, 1),
        ENUM_CLASS(2, 2),
        ENUM_ENTRY(3, 3),
        ANNOTATION_CLASS(4, 4),
        OBJECT(5, 5),
        COMPANION_OBJECT(6, 6);


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static ib.j.b f6456x = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f6458p;

        /* JADX INFO: renamed from: bb.c$c$a */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements ib.j.b {
            a() {
            }

            @Override // ib.j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public EnumC0108c a(int i10) {
                return EnumC0108c.a(i10);
            }
        }

        EnumC0108c(int i10, int i11) {
            this.f6458p = i11;
        }

        public static EnumC0108c a(int i10) {
            switch (i10) {
                case 0:
                    return CLASS;
                case 1:
                    return INTERFACE;
                case 2:
                    return ENUM_CLASS;
                case 3:
                    return ENUM_ENTRY;
                case 4:
                    return ANNOTATION_CLASS;
                case 5:
                    return OBJECT;
                case 6:
                    return COMPANION_OBJECT;
                default:
                    return null;
            }
        }

        @Override // ib.j.a
        public final int b() {
            return this.f6458p;
        }
    }

    static {
        bb.c cVar = new bb.c(true);
        W = cVar;
        cVar.o1();
    }

    public static bb.c B0() {
        return W;
    }

    private void o1() {
        this.f6434t = 6;
        this.f6435u = 0;
        this.f6436v = 0;
        List list = Collections.EMPTY_LIST;
        this.f6437w = list;
        this.f6438x = list;
        this.f6439y = list;
        this.A = list;
        this.C = list;
        this.D = list;
        this.F = list;
        this.G = list;
        this.H = list;
        this.I = list;
        this.J = list;
        this.K = list;
        this.M = 0;
        this.N = r.X();
        this.O = 0;
        this.P = list;
        this.Q = bb.u.w();
        this.R = list;
        this.S = x.u();
        this.T = list;
    }

    public static b p1() {
        return b.u();
    }

    public static b q1(bb.c cVar) {
        return p1().L(cVar);
    }

    public static <T extends Throwable> bb.c s1(InputStream inputStream, ib.g gVar) throws T {
        try {
            return (bb.c) X.a(inputStream, gVar);
        } catch (IOException failure) {
            throw (T) failure;
        }
    }

    public List A0() {
        return this.C;
    }

    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public bb.c C0() {
        return W;
    }

    public h D0(int i10) {
        return (h) this.J.get(i10);
    }

    public int E0() {
        return this.J.size();
    }

    public List F0() {
        return this.J;
    }

    public int G0() {
        return this.f6434t;
    }

    public int H0() {
        return this.f6435u;
    }

    public j I0(int i10) {
        return (j) this.G.get(i10);
    }

    public int J0() {
        return this.G.size();
    }

    public List K0() {
        return this.G;
    }

    public int L0() {
        return this.M;
    }

    public r M0() {
        return this.N;
    }

    public int N0() {
        return this.O;
    }

    public List O0() {
        return this.A;
    }

    public o P0(int i10) {
        return (o) this.H.get(i10);
    }

    public int Q0() {
        return this.H.size();
    }

    public List R0() {
        return this.H;
    }

    public List S0() {
        return this.K;
    }

    public r T0(int i10) {
        return (r) this.f6438x.get(i10);
    }

    public int U0() {
        return this.f6438x.size();
    }

    public List V0() {
        return this.f6439y;
    }

    public List W0() {
        return this.f6438x;
    }

    public s X0(int i10) {
        return (s) this.I.get(i10);
    }

    public int Y0() {
        return this.I.size();
    }

    public List Z0() {
        return this.I;
    }

    public t a1(int i10) {
        return (t) this.f6437w.get(i10);
    }

    @Override // ib.p
    public int b() {
        int i10 = this.V;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f6433s & 1) == 1 ? ib.f.o(1, this.f6434t) : 0;
        int iP = 0;
        for (int i11 = 0; i11 < this.f6439y.size(); i11++) {
            iP += ib.f.p(((Integer) this.f6439y.get(i11)).intValue());
        }
        int iR = iO + iP;
        if (!V0().isEmpty()) {
            iR = iR + 1 + ib.f.p(iP);
        }
        this.f6440z = iP;
        if ((this.f6433s & 2) == 2) {
            iR += ib.f.o(3, this.f6435u);
        }
        if ((this.f6433s & 4) == 4) {
            iR += ib.f.o(4, this.f6436v);
        }
        for (int i12 = 0; i12 < this.f6437w.size(); i12++) {
            iR += ib.f.r(5, (ib.p) this.f6437w.get(i12));
        }
        for (int i13 = 0; i13 < this.f6438x.size(); i13++) {
            iR += ib.f.r(6, (ib.p) this.f6438x.get(i13));
        }
        int iP2 = 0;
        for (int i14 = 0; i14 < this.A.size(); i14++) {
            iP2 += ib.f.p(((Integer) this.A.get(i14)).intValue());
        }
        int iR2 = iR + iP2;
        if (!O0().isEmpty()) {
            iR2 = iR2 + 1 + ib.f.p(iP2);
        }
        this.B = iP2;
        for (int i15 = 0; i15 < this.F.size(); i15++) {
            iR2 += ib.f.r(8, (ib.p) this.F.get(i15));
        }
        for (int i16 = 0; i16 < this.G.size(); i16++) {
            iR2 += ib.f.r(9, (ib.p) this.G.get(i16));
        }
        for (int i17 = 0; i17 < this.H.size(); i17++) {
            iR2 += ib.f.r(10, (ib.p) this.H.get(i17));
        }
        for (int i18 = 0; i18 < this.I.size(); i18++) {
            iR2 += ib.f.r(11, (ib.p) this.I.get(i18));
        }
        for (int i19 = 0; i19 < this.J.size(); i19++) {
            iR2 += ib.f.r(13, (ib.p) this.J.get(i19));
        }
        int iP3 = 0;
        for (int i20 = 0; i20 < this.K.size(); i20++) {
            iP3 += ib.f.p(((Integer) this.K.get(i20)).intValue());
        }
        int iR3 = iR2 + iP3;
        if (!S0().isEmpty()) {
            iR3 = iR3 + 2 + ib.f.p(iP3);
        }
        this.L = iP3;
        if ((this.f6433s & 8) == 8) {
            iR3 += ib.f.o(17, this.M);
        }
        if ((this.f6433s & 16) == 16) {
            iR3 += ib.f.r(18, this.N);
        }
        if ((this.f6433s & 32) == 32) {
            iR3 += ib.f.o(19, this.O);
        }
        for (int i21 = 0; i21 < this.C.size(); i21++) {
            iR3 += ib.f.r(20, (ib.p) this.C.get(i21));
        }
        int iP4 = 0;
        for (int i22 = 0; i22 < this.D.size(); i22++) {
            iP4 += ib.f.p(((Integer) this.D.get(i22)).intValue());
        }
        int iR4 = iR3 + iP4;
        if (!z0().isEmpty()) {
            iR4 = iR4 + 2 + ib.f.p(iP4);
        }
        this.E = iP4;
        for (int i23 = 0; i23 < this.P.size(); i23++) {
            iR4 += ib.f.r(25, (ib.p) this.P.get(i23));
        }
        if ((this.f6433s & 64) == 64) {
            iR4 += ib.f.r(30, this.Q);
        }
        int iP5 = 0;
        for (int i24 = 0; i24 < this.R.size(); i24++) {
            iP5 += ib.f.p(((Integer) this.R.get(i24)).intValue());
        }
        int size = iR4 + iP5 + (e1().size() * 2);
        if ((this.f6433s & Uuid.SIZE_BITS) == 128) {
            size += ib.f.r(32, this.S);
        }
        for (int i25 = 0; i25 < this.T.size(); i25++) {
            size += ib.f.r(33, (ib.p) this.T.get(i25));
        }
        int iT = size + t() + this.f6432r.size();
        this.V = iT;
        return iT;
    }

    public int b1() {
        return this.f6437w.size();
    }

    public List c1() {
        return this.f6437w;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.U;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!i1()) {
            this.U = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < b1(); i10++) {
            if (!a1(i10).d()) {
                this.U = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < U0(); i11++) {
            if (!T0(i11).d()) {
                this.U = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < y0(); i12++) {
            if (!x0(i12).d()) {
                this.U = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < v0(); i13++) {
            if (!u0(i13).d()) {
                this.U = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < J0(); i14++) {
            if (!I0(i14).d()) {
                this.U = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < Q0(); i15++) {
            if (!P0(i15).d()) {
                this.U = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < Y0(); i16++) {
            if (!X0(i16).d()) {
                this.U = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < E0(); i17++) {
            if (!D0(i17).d()) {
                this.U = (byte) 0;
                return false;
            }
        }
        if (k1() && !M0().d()) {
            this.U = (byte) 0;
            return false;
        }
        for (int i18 = 0; i18 < p0(); i18++) {
            if (!o0(i18).d()) {
                this.U = (byte) 0;
                return false;
            }
        }
        if (m1() && !d1().d()) {
            this.U = (byte) 0;
            return false;
        }
        for (int i19 = 0; i19 < t0(); i19++) {
            if (!s0(i19).d()) {
                this.U = (byte) 0;
                return false;
            }
        }
        if (s()) {
            this.U = (byte) 1;
            return true;
        }
        this.U = (byte) 0;
        return false;
    }

    public u d1() {
        return this.Q;
    }

    public List e1() {
        return this.R;
    }

    public x f1() {
        return this.S;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        ib.i.d.a aVarY = y();
        if ((this.f6433s & 1) == 1) {
            fVar.Z(1, this.f6434t);
        }
        if (V0().size() > 0) {
            fVar.n0(18);
            fVar.n0(this.f6440z);
        }
        for (int i10 = 0; i10 < this.f6439y.size(); i10++) {
            fVar.a0(((Integer) this.f6439y.get(i10)).intValue());
        }
        if ((this.f6433s & 2) == 2) {
            fVar.Z(3, this.f6435u);
        }
        if ((this.f6433s & 4) == 4) {
            fVar.Z(4, this.f6436v);
        }
        for (int i11 = 0; i11 < this.f6437w.size(); i11++) {
            fVar.c0(5, (ib.p) this.f6437w.get(i11));
        }
        for (int i12 = 0; i12 < this.f6438x.size(); i12++) {
            fVar.c0(6, (ib.p) this.f6438x.get(i12));
        }
        if (O0().size() > 0) {
            fVar.n0(58);
            fVar.n0(this.B);
        }
        for (int i13 = 0; i13 < this.A.size(); i13++) {
            fVar.a0(((Integer) this.A.get(i13)).intValue());
        }
        for (int i14 = 0; i14 < this.F.size(); i14++) {
            fVar.c0(8, (ib.p) this.F.get(i14));
        }
        for (int i15 = 0; i15 < this.G.size(); i15++) {
            fVar.c0(9, (ib.p) this.G.get(i15));
        }
        for (int i16 = 0; i16 < this.H.size(); i16++) {
            fVar.c0(10, (ib.p) this.H.get(i16));
        }
        for (int i17 = 0; i17 < this.I.size(); i17++) {
            fVar.c0(11, (ib.p) this.I.get(i17));
        }
        for (int i18 = 0; i18 < this.J.size(); i18++) {
            fVar.c0(13, (ib.p) this.J.get(i18));
        }
        if (S0().size() > 0) {
            fVar.n0(130);
            fVar.n0(this.L);
        }
        for (int i19 = 0; i19 < this.K.size(); i19++) {
            fVar.a0(((Integer) this.K.get(i19)).intValue());
        }
        if ((this.f6433s & 8) == 8) {
            fVar.Z(17, this.M);
        }
        if ((this.f6433s & 16) == 16) {
            fVar.c0(18, this.N);
        }
        if ((this.f6433s & 32) == 32) {
            fVar.Z(19, this.O);
        }
        for (int i20 = 0; i20 < this.C.size(); i20++) {
            fVar.c0(20, (ib.p) this.C.get(i20));
        }
        if (z0().size() > 0) {
            fVar.n0(170);
            fVar.n0(this.E);
        }
        for (int i21 = 0; i21 < this.D.size(); i21++) {
            fVar.a0(((Integer) this.D.get(i21)).intValue());
        }
        for (int i22 = 0; i22 < this.P.size(); i22++) {
            fVar.c0(25, (ib.p) this.P.get(i22));
        }
        if ((this.f6433s & 64) == 64) {
            fVar.c0(30, this.Q);
        }
        for (int i23 = 0; i23 < this.R.size(); i23++) {
            fVar.Z(31, ((Integer) this.R.get(i23)).intValue());
        }
        if ((this.f6433s & Uuid.SIZE_BITS) == 128) {
            fVar.c0(32, this.S);
        }
        for (int i24 = 0; i24 < this.T.size(); i24++) {
            fVar.c0(33, (ib.p) this.T.get(i24));
        }
        aVarY.a(19000, fVar);
        fVar.h0(this.f6432r);
    }

    public boolean g1() {
        return (this.f6433s & 4) == 4;
    }

    public boolean h1() {
        return (this.f6433s & 1) == 1;
    }

    public boolean i1() {
        return (this.f6433s & 2) == 2;
    }

    public boolean j1() {
        return (this.f6433s & 8) == 8;
    }

    public boolean k1() {
        return (this.f6433s & 16) == 16;
    }

    public boolean l1() {
        return (this.f6433s & 32) == 32;
    }

    public boolean m1() {
        return (this.f6433s & 64) == 64;
    }

    public boolean n1() {
        return (this.f6433s & Uuid.SIZE_BITS) == 128;
    }

    public bb.b o0(int i10) {
        return (bb.b) this.P.get(i10);
    }

    public int p0() {
        return this.P.size();
    }

    public List q0() {
        return this.P;
    }

    public int r0() {
        return this.f6436v;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public b c() {
        return p1();
    }

    public d s0(int i10) {
        return (d) this.T.get(i10);
    }

    public int t0() {
        return this.T.size();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public b f() {
        return q1(this);
    }

    public e u0(int i10) {
        return (e) this.F.get(i10);
    }

    public int v0() {
        return this.F.size();
    }

    public List w0() {
        return this.F;
    }

    public r x0(int i10) {
        return (r) this.C.get(i10);
    }

    public int y0() {
        return this.C.size();
    }

    public List z0() {
        return this.D;
    }

    private c(ib.i.c cVar) {
        super(cVar);
        this.f6440z = -1;
        this.B = -1;
        this.E = -1;
        this.L = -1;
        this.U = (byte) -1;
        this.V = -1;
        this.f6432r = cVar.j();
    }

    private c(boolean z10) {
        this.f6440z = -1;
        this.B = -1;
        this.E = -1;
        this.L = -1;
        this.U = (byte) -1;
        this.V = -1;
        this.f6432r = ib.d.f12023p;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0049  */
    /* JADX WARN: Multi-variable type inference failed */
    private <T extends Throwable> c(ib.e eVar, ib.g gVar) throws T {

        int i10;
        this.f6440z = -1;
        this.B = -1;
        this.E = -1;
        this.L = -1;
        this.U = (byte) -1;
        this.V = -1;
        o1();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        int i11 = 0;
        try {
            while (!z10) {
                int iJ = eVar.J();
                switch (iJ) {
                    case 0:
                        z10 = true;
                        break;
                    case 8:
                        this.f6433s |= 1;
                        this.f6434t = eVar.r();
                        break;
                    case 16:
                        if ((i11 & 32) != 32) {
                            this.f6439y = new ArrayList();
                            i11 |= 32;
                        }
                        this.f6439y.add(Integer.valueOf(eVar.r()));
                        break;
                    case 18:
                        int i12 = eVar.i(eVar.z());
                        if ((i11 & 32) != 32 && eVar.e() > 0) {
                            this.f6439y = new ArrayList();
                            i11 |= 32;
                        }
                        while (eVar.e() > 0) {
                            this.f6439y.add(Integer.valueOf(eVar.r()));
                        }
                        eVar.h(i12);
                        break;
                    case 24:
                        this.f6433s |= 2;
                        this.f6435u = eVar.r();
                        break;
                    case 32:
                        this.f6433s |= 4;
                        this.f6436v = eVar.r();
                        break;
                    case 42:
                        if ((i11 & 8) != 8) {
                            this.f6437w = new ArrayList();
                            i11 |= 8;
                        }
                        this.f6437w.add(eVar.t(t.D, gVar));
                        break;
                    case 50:
                        if ((i11 & 16) != 16) {
                            this.f6438x = new ArrayList();
                            i11 |= 16;
                        }
                        this.f6438x.add(eVar.t(r.K, gVar));
                        break;
                    case 56:
                        if ((i11 & 64) != 64) {
                            this.A = new ArrayList();
                            i11 |= 64;
                        }
                        this.A.add(Integer.valueOf(eVar.r()));
                        break;
                    case 58:
                        int i13 = eVar.i(eVar.z());
                        if ((i11 & 64) != 64 && eVar.e() > 0) {
                            this.A = new ArrayList();
                            i11 |= 64;
                        }
                        while (eVar.e() > 0) {
                            this.A.add(Integer.valueOf(eVar.r()));
                        }
                        eVar.h(i13);
                        break;
                    case 66:
                        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 512) {
                            this.F = new ArrayList();
                            i11 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                        }
                        this.F.add(eVar.t(e.B, gVar));
                        break;
                    case 74:
                        if ((i11 & Spliterator.IMMUTABLE) != 1024) {
                            this.G = new ArrayList();
                            i11 |= Spliterator.IMMUTABLE;
                        }
                        this.G.add(eVar.t(j.P, gVar));
                        break;
                    case 82:
                        if ((i11 & 2048) != 2048) {
                            this.H = new ArrayList();
                            i11 |= 2048;
                        }
                        this.H.add(eVar.t(o.T, gVar));
                        break;
                    case 90:
                        if ((i11 & 4096) != 4096) {
                            this.I = new ArrayList();
                            i11 |= 4096;
                        }
                        this.I.add(eVar.t(s.G, gVar));
                        break;
                    case 106:
                        if ((i11 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 8192) {
                            this.J = new ArrayList();
                            i11 |= ConstantsKt.DEFAULT_BUFFER_SIZE;
                        }
                        this.J.add(eVar.t(h.y, gVar));
                        break;
                    case Uuid.SIZE_BITS /* 128 */:
                        if ((i11 & Spliterator.SUBSIZED) != 16384) {
                            this.K = new ArrayList();
                            i11 |= Spliterator.SUBSIZED;
                        }
                        this.K.add(Integer.valueOf(eVar.r()));
                        break;
                    case 130:
                        int i14 = eVar.i(eVar.z());
                        if ((i11 & Spliterator.SUBSIZED) != 16384 && eVar.e() > 0) {
                            this.K = new ArrayList();
                            i11 |= Spliterator.SUBSIZED;
                        }
                        while (eVar.e() > 0) {
                            this.K.add(Integer.valueOf(eVar.r()));
                        }
                        eVar.h(i14);
                        break;
                    case 136:
                        this.f6433s |= 8;
                        this.M = eVar.r();
                        break;
                    case 146:
                        r.c cVarA0 = (this.f6433s & 16) == 16 ? this.N.A0() : null;
                        r rVar = (r) eVar.t(r.K, gVar);
                        this.N = rVar;
                        if (cVarA0 != null) {
                            cVarA0.z(rVar);
                            this.N = cVarA0.s();
                        }
                        this.f6433s |= 16;
                        break;
                    case 152:
                        this.f6433s |= 32;
                        this.O = eVar.r();
                        break;
                    case 162:
                        if ((i11 & Uuid.SIZE_BITS) != 128) {
                            this.C = new ArrayList();
                            i11 |= Uuid.SIZE_BITS;
                        }
                        this.C.add(eVar.t(r.K, gVar));
                        break;
                    case 168:
                        if ((i11 & Spliterator.NONNULL) != 256) {
                            this.D = new ArrayList();
                            i11 |= Spliterator.NONNULL;
                        }
                        this.D.add(Integer.valueOf(eVar.r()));
                        break;
                    case 170:
                        int i15 = eVar.i(eVar.z());
                        if ((i11 & Spliterator.NONNULL) != 256 && eVar.e() > 0) {
                            this.D = new ArrayList();
                            i11 |= Spliterator.NONNULL;
                        }
                        while (eVar.e() > 0) {
                            this.D.add(Integer.valueOf(eVar.r()));
                        }
                        eVar.h(i15);
                        break;
                    case 202:
                        if ((i11 & 262144) != 262144) {
                            this.P = new ArrayList();
                            i11 |= 262144;
                        }
                        this.P.add(eVar.t(bb.b.f6380x, gVar));
                        break;
                    case 242:
                        u.b bVarG = (this.f6433s & 64) == 64 ? this.Q.f() : null;
                        u uVar = (u) eVar.t(u.f6751x, gVar);
                        this.Q = uVar;
                        if (bVarG != null) {
                            bVarG.k(uVar);
                            this.Q = bVarG.o();
                        }
                        this.f6433s |= 64;
                        break;
                    case 248:
                        if ((i11 & 1048576) != 1048576) {
                            this.R = new ArrayList();
                            i11 |= 1048576;
                        }
                        this.R.add(Integer.valueOf(eVar.r()));
                        break;
                    case 250:
                        int i16 = eVar.i(eVar.z());
                        if ((i11 & 1048576) != 1048576 && eVar.e() > 0) {
                            this.R = new ArrayList();
                            i11 |= 1048576;
                        }
                        while (eVar.e() > 0) {
                            this.R.add(Integer.valueOf(eVar.r()));
                        }
                        eVar.h(i16);
                        break;
                    case 258:
                        x.b bVarB = (this.f6433s & Uuid.SIZE_BITS) == 128 ? this.S.f() : null;
                        x xVar = (x) eVar.t(x.f6808v, gVar);
                        this.S = xVar;
                        if (bVarB != null) {
                            bVarB.k(xVar);
                            this.S = bVarB.o();
                        }
                        this.f6433s |= Uuid.SIZE_BITS;
                        break;
                    case 266:
                    if ((i11 & 4194304) != 4194304) {
                        this.T = new ArrayList();
                        i11 |= 4194304;
                    }
                    this.T.add(eVar.t(bb.d.f6460x, gVar));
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
            if ((i11 & 32) == 32) {
                        this.f6439y = Collections.unmodifiableList(this.f6439y);
                    }
                    if ((i11 & 8) == 8) {
                        this.f6437w = Collections.unmodifiableList(this.f6437w);
                    }
                    if ((i11 & 16) == 16) {
                        this.f6438x = Collections.unmodifiableList(this.f6438x);
                    }
                    if ((i11 & 64) == 64) {
                        this.A = Collections.unmodifiableList(this.A);
                    }
                    if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
                        this.F = Collections.unmodifiableList(this.F);
                    }
                    if ((i11 & Spliterator.IMMUTABLE) == 1024) {
                        this.G = Collections.unmodifiableList(this.G);
                    }
                    if ((i11 & 2048) == 2048) {
                        this.H = Collections.unmodifiableList(this.H);
                    }
                    if ((i11 & 4096) == 4096) {
                        this.I = Collections.unmodifiableList(this.I);
                    }
                    if ((i11 & ConstantsKt.DEFAULT_BUFFER_SIZE) == 8192) {
                        this.J = Collections.unmodifiableList(this.J);
                    }
                    if ((i11 & Spliterator.SUBSIZED) == 16384) {
                        this.K = Collections.unmodifiableList(this.K);
                    }
                    if ((i11 & Uuid.SIZE_BITS) == 128) {
                        this.C = Collections.unmodifiableList(this.C);
                    }
                    if ((i11 & Spliterator.NONNULL) == 256) {
                        this.D = Collections.unmodifiableList(this.D);
                    }
                    if ((i11 & 262144) == 262144) {
                        this.P = Collections.unmodifiableList(this.P);
                    }
                    if ((i11 & 1048576) == 1048576) {
                        this.R = Collections.unmodifiableList(this.R);
                    }
                    if ((i11 & 4194304) == 4194304) {
                        this.T = Collections.unmodifiableList(this.T);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused2) {
                    } finally {
                        this.f6432r = bVarW.f();
                    }
                    m();
        }
    }

    @Override
    public ib.p a() {
        return C0();
    }
}
