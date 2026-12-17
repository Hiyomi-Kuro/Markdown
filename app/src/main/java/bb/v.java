package bb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class v extends ib.i.d implements ib.q {
    private static final v D;
    public static ib.r E = new a();
    private bb.b.C0104b.c A;
    private byte B;
    private int C;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ib.d f6761r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6762s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6763t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6764u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private r f6765v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6766w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private r f6767x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6768y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List f6769z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public v c(ib.e eVar, ib.g gVar) {
            return new v(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.c { // ABI lowering: restore ib/q on emitted Lbb/v$b; metadata; do not ship raw.

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6770s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f6771t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f6772u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f6774w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f6776y;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private r f6773v = r.X();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private r f6775x = r.X();

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private List f6777z = Collections.EMPTY_LIST;
        private bb.b.C0104b.c A = bb.b.C0104b.c.L();

        private b() {
            w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b u() {
            return new b();
        }

        private void v() {
            if ((this.f6770s & 64) != 64) {
                this.f6777z = new ArrayList(this.f6777z);
                this.f6770s |= 64;
            }
        }

        private void w() {
        }

        public b A(r rVar) {
            if ((this.f6770s & 4) != 4 || this.f6773v == r.X()) {
                this.f6773v = rVar;
            } else {
                this.f6773v = r.y0(this.f6773v).z(rVar).s();
            }
            this.f6770s |= 4;
            return this;
        }

        public b B(r rVar) {
            if ((this.f6770s & 16) != 16 || this.f6775x == r.X()) {
                this.f6775x = rVar;
            } else {
                this.f6775x = r.y0(this.f6775x).z(rVar).s();
            }
            this.f6770s |= 16;
            return this;
        }

        public b C(int i10) {
            this.f6770s |= 1;
            this.f6771t = i10;
            return this;
        }

        public b D(int i10) {
            this.f6770s |= 2;
            this.f6772u = i10;
            return this;
        }

        public b E(int i10) {
            this.f6770s |= 8;
            this.f6774w = i10;
            return this;
        }

        public b F(int i10) {
            this.f6770s |= 32;
            this.f6776y = i10;
            return this;
        }

        public v r() {
            v value = s();
            if (value.d()) {
                return value;
            }
            throw ib.a.AbstractC0213a.i(value);
        }

        @Override
        public ib.p build() {
            return r();
        }

        public v s() {
            v vVar = new v(this);
            int i10 = this.f6770s;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            vVar.f6763t = this.f6771t;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            vVar.f6764u = this.f6772u;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            vVar.f6765v = this.f6773v;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            vVar.f6766w = this.f6774w;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            vVar.f6767x = this.f6775x;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            vVar.f6768y = this.f6776y;
            if ((this.f6770s & 64) == 64) {
                this.f6777z = Collections.unmodifiableList(this.f6777z);
                this.f6770s &= -65;
            }
            vVar.f6769z = this.f6777z;
            if ((i10 & Uuid.SIZE_BITS) == 128) {
                i11 |= 64;
            }
            vVar.A = this.A;
            vVar.f6762s = i11;
            return vVar;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b t() {
            return u().y(s());
        }

        @Override
        public Object clone() {
            return t();
        }

        public b x(bb.b.C0104b.c cVar) {
            if ((this.f6770s & Uuid.SIZE_BITS) != 128 || this.A == bb.b.C0104b.c.L()) {
                this.A = cVar;
            } else {
                this.A = bb.b.C0104b.c.f0(this.A).u(cVar).o();
            }
            this.f6770s |= Uuid.SIZE_BITS;
            return this;
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b y(v vVar) {
            if (vVar == v.P()) {
                return this;
            }
            if (vVar.Y()) {
                C(vVar.R());
            }
            if (vVar.Z()) {
                D(vVar.S());
            }
            if (vVar.a0()) {
                A(vVar.T());
            }
            if (vVar.b0()) {
                E(vVar.U());
            }
            if (vVar.c0()) {
                B(vVar.V());
            }
            if (vVar.d0()) {
                F(vVar.W());
            }
            if (!vVar.f6769z.isEmpty()) {
                if (this.f6777z.isEmpty()) {
                    this.f6777z = vVar.f6769z;
                    this.f6770s &= -65;
                } else {
                    v();
                    this.f6777z.addAll(vVar.f6769z);
                }
            }
            if (vVar.X()) {
                x(vVar.O());
            }
            p(vVar);
            l(j().h(vVar.f6761r));
            return this;
        }

        @Override
        public ib.i.b k(ib.i message) {
            return y((v) message);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        public b z(ib.e eVar, ib.g gVar) throws java.io.IOException {
            v partial = null;
            try {
                partial = (v) v.E.c(eVar, gVar);
            } catch (ib.k exception) {
                partial = (v) exception.a();
                throw exception;
            } finally {
                if (partial != null) {
                    y(partial);
                }
            }
            return this;
        }

        @Override
        public ib.p.a h(ib.e eVar, ib.g gVar) throws java.io.IOException {
            return z(eVar, gVar);
        }
    }

    static {
        v vVar = new v(true);
        D = vVar;
        vVar.e0();
    }

    public static v P() {
        return D;
    }

    private void e0() {
        this.f6763t = 0;
        this.f6764u = 0;
        this.f6765v = r.X();
        this.f6766w = 0;
        this.f6767x = r.X();
        this.f6768y = 0;
        this.f6769z = Collections.EMPTY_LIST;
        this.A = bb.b.C0104b.c.L();
    }

    public static b f0() {
        return b.u();
    }

    public static b g0(v vVar) {
        return f0().y(vVar);
    }

    public bb.b L(int i10) {
        return (bb.b) this.f6769z.get(i10);
    }

    public int M() {
        return this.f6769z.size();
    }

    public List N() {
        return this.f6769z;
    }

    public bb.b.C0104b.c O() {
        return this.A;
    }

    @Override // ib.q
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public v a() {
        return D;
    }

    public int R() {
        return this.f6763t;
    }

    public int S() {
        return this.f6764u;
    }

    public r T() {
        return this.f6765v;
    }

    public int U() {
        return this.f6766w;
    }

    public r V() {
        return this.f6767x;
    }

    public int W() {
        return this.f6768y;
    }

    public boolean X() {
        return (this.f6762s & 64) == 64;
    }

    public boolean Y() {
        return (this.f6762s & 1) == 1;
    }

    public boolean Z() {
        return (this.f6762s & 2) == 2;
    }

    public boolean a0() {
        return (this.f6762s & 4) == 4;
    }

    @Override // ib.p
    public int b() {
        int i10 = this.C;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f6762s & 1) == 1 ? ib.f.o(1, this.f6763t) : 0;
        if ((this.f6762s & 2) == 2) {
            iO += ib.f.o(2, this.f6764u);
        }
        if ((this.f6762s & 4) == 4) {
            iO += ib.f.r(3, this.f6765v);
        }
        if ((this.f6762s & 16) == 16) {
            iO += ib.f.r(4, this.f6767x);
        }
        if ((this.f6762s & 8) == 8) {
            iO += ib.f.o(5, this.f6766w);
        }
        if ((this.f6762s & 32) == 32) {
            iO += ib.f.o(6, this.f6768y);
        }
        for (int i11 = 0; i11 < this.f6769z.size(); i11++) {
            iO += ib.f.r(7, (ib.p) this.f6769z.get(i11));
        }
        if ((this.f6762s & 64) == 64) {
            iO += ib.f.r(8, this.A);
        }
        int iT = iO + t() + this.f6761r.size();
        this.C = iT;
        return iT;
    }

    public boolean b0() {
        return (this.f6762s & 8) == 8;
    }

    public boolean c0() {
        return (this.f6762s & 16) == 16;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.B;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!Z()) {
            this.B = (byte) 0;
            return false;
        }
        if (a0() && !T().d()) {
            this.B = (byte) 0;
            return false;
        }
        if (c0() && !V().d()) {
            this.B = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < M(); i10++) {
            if (!L(i10).d()) {
                this.B = (byte) 0;
                return false;
            }
        }
        if (X() && !O().d()) {
            this.B = (byte) 0;
            return false;
        }
        if (s()) {
            this.B = (byte) 1;
            return true;
        }
        this.B = (byte) 0;
        return false;
    }

    public boolean d0() {
        return (this.f6762s & 32) == 32;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        ib.i.d.a aVarY = y();
        if ((this.f6762s & 1) == 1) {
            fVar.Z(1, this.f6763t);
        }
        if ((this.f6762s & 2) == 2) {
            fVar.Z(2, this.f6764u);
        }
        if ((this.f6762s & 4) == 4) {
            fVar.c0(3, this.f6765v);
        }
        if ((this.f6762s & 16) == 16) {
            fVar.c0(4, this.f6767x);
        }
        if ((this.f6762s & 8) == 8) {
            fVar.Z(5, this.f6766w);
        }
        if ((this.f6762s & 32) == 32) {
            fVar.Z(6, this.f6768y);
        }
        for (int i10 = 0; i10 < this.f6769z.size(); i10++) {
            fVar.c0(7, (ib.p) this.f6769z.get(i10));
        }
        if ((this.f6762s & 64) == 64) {
            fVar.c0(8, this.A);
        }
        aVarY.a(200, fVar);
        fVar.h0(this.f6761r);
    }

    @Override
    public ib.p.a c() {
        return h0();
    }

    public b h0() {
        return f0();
    }

    @Override
    public ib.p.a f() {
        return i0();
    }

    public b i0() {
        return g0(this);
    }

    private v(ib.i.c cVar) {
        super(cVar);
        this.B = (byte) -1;
        this.C = -1;
        this.f6761r = cVar.j();
    }

    private v(boolean z10) {
        this.B = (byte) -1;
        this.C = -1;
        this.f6761r = ib.d.f12023p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T extends Throwable> v(ib.e eVar, ib.g gVar) throws T {
        this.B = (byte) -1;
        this.C = -1;
        e0();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iJ = eVar.J();
                        if (iJ != 0) {
                            if (iJ == 8) {
                                this.f6762s |= 1;
                                this.f6763t = eVar.r();
                            } else if (iJ != 16) {
                                if (iJ == 26) {
                                    r.c cVarF = (this.f6762s & 4) == 4 ? this.f6765v.A0() : null;
                                    r rVar = (r) eVar.t(r.K, gVar);
                                    this.f6765v = rVar;
                                    if (cVarF != null) {
                                        cVarF.z(rVar);
                                        this.f6765v = cVarF.s();
                                    }
                                    this.f6762s |= 4;
                                } else if (iJ == 34) {
                                    r.c cVarF2 = (this.f6762s & 16) == 16 ? this.f6767x.A0() : null;
                                    r rVar2 = (r) eVar.t(r.K, gVar);
                                    this.f6767x = rVar2;
                                    if (cVarF2 != null) {
                                        cVarF2.z(rVar2);
                                        this.f6767x = cVarF2.s();
                                    }
                                    this.f6762s |= 16;
                                } else if (iJ == 40) {
                                    this.f6762s |= 8;
                                    this.f6766w = eVar.r();
                                } else if (iJ == 48) {
                                    this.f6762s |= 32;
                                    this.f6768y = eVar.r();
                                } else if (iJ == 58) {
                                    if ((c10 & '@') != 64) {
                                        this.f6769z = new ArrayList();
                                        c10 = '@';
                                    }
                                    this.f6769z.add(eVar.t(bb.b.f6380x, gVar));
                                } else if (iJ != 66) {
                                    if (!p(eVar, fVarI, gVar, iJ)) {
                                    }
                                } else {
                                    bb.b.C0104b.c.C0106b c0106bF = (this.f6762s & 64) == 64 ? this.A.h0() : null;
                                    bb.b.C0104b.c cVar = (bb.b.C0104b.c) eVar.t(bb.b.C0104b.c.G, gVar);
                                    this.A = cVar;
                                    if (c0106bF != null) {
                                        c0106bF.u(cVar);
                                        this.A = c0106bF.o();
                                    }
                                    this.f6762s |= 64;
                                }
                            } else {
                                this.f6762s |= 2;
                                this.f6764u = eVar.r();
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
                if ((c10 & '@') == 64) {
                    this.f6769z = Collections.unmodifiableList(this.f6769z);
                }
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f6761r = bVarW.f();
                }
                m();
                throw (T) th;
            }
        }
        if ((c10 & '@') == 64) {
            this.f6769z = Collections.unmodifiableList(this.f6769z);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6761r = bVarW.f();
        }
        m();
    }
}
