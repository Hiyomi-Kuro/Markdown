package bb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends ib.i.d implements ib.q {
    private static final t C;
    public static ib.r D = new a();
    private byte A;
    private int B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ib.d f6728r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6729s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6730t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6731u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f6732v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f6733w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f6734x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f6735y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6736z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public t c(ib.e eVar, ib.g gVar) throws ib.k {
            return new t(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.c { // ABI lowering: restore ib/q on emitted builder metadata; do not ship raw.

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6737s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f6738t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f6739u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f6740v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private c f6741w = c.INV;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private List f6742x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private List f6743y;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f6742x = list;
            this.f6743y = list;
            x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b u() {
            return new b();
        }

        private void v() {
            if ((this.f6737s & 32) != 32) {
                this.f6743y = new ArrayList(this.f6743y);
                this.f6737s |= 32;
            }
        }

        private void w() {
            if ((this.f6737s & 16) != 16) {
                this.f6742x = new ArrayList(this.f6742x);
                this.f6737s |= 16;
            }
        }

        private void x() {
        }

        public b A(int i10) {
            this.f6737s |= 1;
            this.f6738t = i10;
            return this;
        }

        public b B(int i10) {
            this.f6737s |= 2;
            this.f6739u = i10;
            return this;
        }

        public b C(boolean z10) {
            this.f6737s |= 4;
            this.f6740v = z10;
            return this;
        }

        public b D(c cVar) {
            cVar.getClass();
            this.f6737s |= 8;
            this.f6741w = cVar;
            return this;
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public t build() {
            t tVarS = s();
            if (tVarS.d()) {
                return tVarS;
            }
            throw ib.a.AbstractC0213a.i(tVarS);
        }

        public t s() {
            t tVar = new t(this);
            int i10 = this.f6737s;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            tVar.f6730t = this.f6738t;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            tVar.f6731u = this.f6739u;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            tVar.f6732v = this.f6740v;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            tVar.f6733w = this.f6741w;
            if ((this.f6737s & 16) == 16) {
                this.f6742x = Collections.unmodifiableList(this.f6742x);
                this.f6737s &= -17;
            }
            tVar.f6734x = this.f6742x;
            if ((this.f6737s & 32) == 32) {
                this.f6743y = Collections.unmodifiableList(this.f6743y);
                this.f6737s &= -33;
            }
            tVar.f6735y = this.f6743y;
            tVar.f6729s = i11;
            return tVar;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return u().k(s());
        }


        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b k(t tVar) {
            if (tVar == t.K()) {
                return this;
            }
            if (tVar.U()) {
                A(tVar.M());
            }
            if (tVar.V()) {
                B(tVar.N());
            }
            if (tVar.W()) {
                C(tVar.O());
            }
            if (tVar.X()) {
                D(tVar.T());
            }
            if (!tVar.f6734x.isEmpty()) {
                if (this.f6742x.isEmpty()) {
                    this.f6742x = tVar.f6734x;
                    this.f6737s &= -17;
                } else {
                    w();
                    this.f6742x.addAll(tVar.f6734x);
                }
            }
            if (!tVar.f6735y.isEmpty()) {
                if (this.f6743y.isEmpty()) {
                    this.f6743y = tVar.f6735y;
                    this.f6737s &= -33;
                } else {
                    v();
                    this.f6743y.addAll(tVar.f6735y);
                }
            }
            p(tVar);
            l(j().h(tVar.f6728r));
            return this;
        }

        @Override // ib.i.b.k(ib.i) -- DEX bridge 358
        public ib.i.b k(ib.i iVar) {
            return k((bb.t) iVar);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // ib.p.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            Throwable __nativeProbeThrowable;
            t tVar = null;
            try {
                try {
                    t tVar2 = (t) t.D.c(eVar, gVar);
                    if (tVar2 != null) {
                        k(tVar2);
                    }
                    return this;
                } catch (ib.k e10) {
                    t tVar3 = (t) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        tVar = tVar3;
                        if (tVar != null) {
                            k(tVar);
                        }
                        throw sneakyThrow(th);
                    }
                }
            } catch (Throwable th2) {
                __nativeProbeThrowable = th2;
                if (tVar != null) {
                    k(tVar);
                }
                throw sneakyThrow(__nativeProbeThrowable);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum c implements ib.j.a {
        IN(0, 0),
        OUT(1, 1),
        INV(2, 2);


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static ib.j.b f6747t = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f6749p;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements ib.j.b {
            a() {
            }

            @Override // ib.j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c a(int i10) {
                return c.a(i10);
            }
        }

        c(int i10, int i11) {
            this.f6749p = i11;
        }

        public static c a(int i10) {
            if (i10 == 0) {
                return IN;
            }
            if (i10 == 1) {
                return OUT;
            }
            if (i10 != 2) {
                return null;
            }
            return INV;
        }

        @Override // ib.j.a
        public final int b() {
            return this.f6749p;
        }
    }

    static {
        t tVar = new t(true);
        C = tVar;
        tVar.Y();
    }

    public static t K() {
        return C;
    }

    private void Y() {
        this.f6730t = 0;
        this.f6731u = 0;
        this.f6732v = false;
        this.f6733w = c.INV;
        List list = Collections.EMPTY_LIST;
        this.f6734x = list;
        this.f6735y = list;
    }

    public static b Z() {
        return b.u();
    }

    public static b a0(t tVar) {
        return Z().k(tVar);
    }

    @Override // ib.q
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public t a() {
        return C;
    }

    public int M() {
        return this.f6730t;
    }

    public int N() {
        return this.f6731u;
    }

    public boolean O() {
        return this.f6732v;
    }

    public r P(int i10) {
        return (r) this.f6734x.get(i10);
    }

    public int Q() {
        return this.f6734x.size();
    }

    public List R() {
        return this.f6735y;
    }

    public List S() {
        return this.f6734x;
    }

    public c T() {
        return this.f6733w;
    }

    public boolean U() {
        return (this.f6729s & 1) == 1;
    }

    public boolean V() {
        return (this.f6729s & 2) == 2;
    }

    public boolean W() {
        return (this.f6729s & 4) == 4;
    }

    public boolean X() {
        return (this.f6729s & 8) == 8;
    }

    @Override // ib.p
    public int b() {
        int i10 = this.B;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f6729s & 1) == 1 ? ib.f.o(1, this.f6730t) : 0;
        if ((this.f6729s & 2) == 2) {
            iO += ib.f.o(2, this.f6731u);
        }
        if ((this.f6729s & 4) == 4) {
            iO += ib.f.a(3, this.f6732v);
        }
        if ((this.f6729s & 8) == 8) {
            iO += ib.f.h(4, this.f6733w.b());
        }
        for (int i11 = 0; i11 < this.f6734x.size(); i11++) {
            iO += ib.f.r(5, (ib.p) this.f6734x.get(i11));
        }
        int iP = 0;
        for (int i12 = 0; i12 < this.f6735y.size(); i12++) {
            iP += ib.f.p(((Integer) this.f6735y.get(i12)).intValue());
        }
        int iP2 = iO + iP;
        if (!R().isEmpty()) {
            iP2 = iP2 + 1 + ib.f.p(iP);
        }
        this.f6736z = iP;
        int iT = iP2 + t() + this.f6728r.size();
        this.B = iT;
        return iT;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public b c() {
        return Z();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public b f() {
        return a0(this);
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.A;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!U()) {
            this.A = (byte) 0;
            return false;
        }
        if (!V()) {
            this.A = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < Q(); i10++) {
            if (!P(i10).d()) {
                this.A = (byte) 0;
                return false;
            }
        }
        if (s()) {
            this.A = (byte) 1;
            return true;
        }
        this.A = (byte) 0;
        return false;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        ib.i.d.a aVarY = y();
        if ((this.f6729s & 1) == 1) {
            fVar.Z(1, this.f6730t);
        }
        if ((this.f6729s & 2) == 2) {
            fVar.Z(2, this.f6731u);
        }
        if ((this.f6729s & 4) == 4) {
            fVar.K(3, this.f6732v);
        }
        if ((this.f6729s & 8) == 8) {
            fVar.R(4, this.f6733w.b());
        }
        for (int i10 = 0; i10 < this.f6734x.size(); i10++) {
            fVar.c0(5, (ib.p) this.f6734x.get(i10));
        }
        if (R().size() > 0) {
            fVar.n0(50);
            fVar.n0(this.f6736z);
        }
        for (int i11 = 0; i11 < this.f6735y.size(); i11++) {
            fVar.a0(((Integer) this.f6735y.get(i11)).intValue());
        }
        aVarY.a(1000, fVar);
        fVar.h0(this.f6728r);
    }

    private t(ib.i.c cVar) {
        super(cVar);
        this.f6736z = -1;
        this.A = (byte) -1;
        this.B = -1;
        this.f6728r = cVar.j();
    }

    private t(boolean z10) {
        this.f6736z = -1;
        this.A = (byte) -1;
        this.B = -1;
        this.f6728r = ib.d.f12023p;
    }

    private t(ib.e eVar, ib.g gVar) throws ib.k {
        this.f6736z = -1;
        this.A = (byte) -1;
        this.B = -1;
        Y();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 8) {
                            this.f6729s |= 1;
                            this.f6730t = eVar.r();
                        } else if (iJ == 16) {
                            this.f6729s |= 2;
                            this.f6731u = eVar.r();
                        } else if (iJ == 24) {
                            this.f6729s |= 4;
                            this.f6732v = eVar.j();
                        } else if (iJ == 32) {
                            int iM = eVar.m();
                            c cVarA = c.a(iM);
                            if (cVarA == null) {
                                fVarI.n0(iJ);
                                fVarI.n0(iM);
                            } else {
                                this.f6729s |= 8;
                                this.f6733w = cVarA;
                            }
                        } else if (iJ == 42) {
                            if ((i10 & 16) != 16) {
                                this.f6734x = new ArrayList();
                                i10 |= 16;
                            }
                            this.f6734x.add(eVar.t(r.K, gVar));
                        } else if (iJ == 48) {
                            if ((i10 & 32) != 32) {
                                this.f6735y = new ArrayList();
                                i10 |= 32;
                            }
                            this.f6735y.add(Integer.valueOf(eVar.r()));
                        } else if (iJ != 50) {
                            if (!p(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            int i11 = eVar.i(eVar.z());
                            if ((i10 & 32) != 32 && eVar.e() > 0) {
                                this.f6735y = new ArrayList();
                                i10 |= 32;
                            }
                            while (eVar.e() > 0) {
                                this.f6735y.add(Integer.valueOf(eVar.r()));
                            }
                            eVar.h(i11);
                        }
                    }
                    z10 = true;
                } catch (ib.k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new ib.k(e11.getMessage()).i(this);
                }
            } finally {
                if ((i10 & 16) == 16) {
                    this.f6734x = Collections.unmodifiableList(this.f6734x);
                }
                if ((i10 & 32) == 32) {
                    this.f6735y = Collections.unmodifiableList(this.f6735y);
                }
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f6728r = bVarW.f();
                }
                m();
            }
        }
        if ((i10 & 16) == 16) {
            this.f6734x = Collections.unmodifiableList(this.f6734x);
        }
        if ((i10 & 32) == 32) {
            this.f6735y = Collections.unmodifiableList(this.f6735y);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6728r = bVarW.f();
        }
        m();
    }
}
