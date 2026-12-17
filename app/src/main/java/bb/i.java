package bb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends ib.i { // q ABI is restored from reviewed original metadata after source compilation.
    private static final i B;
    public static ib.r C = new a();
    private int A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ib.d f6538q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6539r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6540s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6541t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f6542u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private r f6543v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6544w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f6545x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List f6546y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private byte f6547z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public i c(ib.e eVar, ib.g gVar) throws ib.k {
            return new i(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.b { // q ABI is restored from reviewed original metadata after source compilation.

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6548q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f6549r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6550s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private c f6551t = c.TRUE;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private r f6552u = r.X();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f6553v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private List f6554w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private List f6555x;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f6554w = list;
            this.f6555x = list;
            t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        static b m() { return q(); }

        private static b q() {
            return new b();
        }

        private void r() {
            if ((this.f6548q & 32) != 32) {
                this.f6554w = new ArrayList(this.f6554w);
                this.f6548q |= 32;
            }
        }

        private void s() {
            if ((this.f6548q & 64) != 64) {
                this.f6555x = new ArrayList(this.f6555x);
                this.f6548q |= 64;
            }
        }

        private void t() {
        }

        public b A(int i10) {
            this.f6548q |= 2;
            this.f6550s = i10;
            return this;
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public i build() {
            i iVarO = o();
            if (iVarO.d()) {
                return iVarO;
            }
            throw ib.a.AbstractC0213a.i(iVarO);
        }

        public i o() {
            i iVar = new i(this);
            int i10 = this.f6548q;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            iVar.f6540s = this.f6549r;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            iVar.f6541t = this.f6550s;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            iVar.f6542u = this.f6551t;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            iVar.f6543v = this.f6552u;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            iVar.f6544w = this.f6553v;
            if ((this.f6548q & 32) == 32) {
                this.f6554w = Collections.unmodifiableList(this.f6554w);
                this.f6548q &= -33;
            }
            iVar.f6545x = this.f6554w;
            if ((this.f6548q & 64) == 64) {
                this.f6555x = Collections.unmodifiableList(this.f6555x);
                this.f6548q &= -65;
            }
            iVar.f6546y = this.f6555x;
            iVar.f6539r = i11;
            return iVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b k(i iVar) {
            if (iVar == i.G()) {
                return this;
            }
            if (iVar.P()) {
                y(iVar.H());
            }
            if (iVar.S()) {
                A(iVar.N());
            }
            if (iVar.O()) {
                x(iVar.F());
            }
            if (iVar.Q()) {
                w(iVar.I());
            }
            if (iVar.R()) {
                z(iVar.J());
            }
            if (!iVar.f6545x.isEmpty()) {
                if (this.f6554w.isEmpty()) {
                    this.f6554w = iVar.f6545x;
                    this.f6548q &= -33;
                } else {
                    r();
                    this.f6554w.addAll(iVar.f6545x);
                }
            }
            if (!iVar.f6546y.isEmpty()) {
                if (this.f6555x.isEmpty()) {
                    this.f6555x = iVar.f6546y;
                    this.f6548q &= -65;
                } else {
                    s();
                    this.f6555x.addAll(iVar.f6546y);
                }
            }
            l(j().h(iVar.f6538q));
            return this;
        }

        @Override
        public ib.i.b k(ib.i value) {
            return k((i) value);
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            i partial = null;
            try {
                partial = (i) i.C.c(eVar, gVar);
            } catch (ib.k failure) {
                partial = (i) failure.a();
                throw failure;
            } finally {
                if (partial != null) {
                    k(partial);
                }
            }
            return this;
        }

        public b w(r rVar) {
            if ((this.f6548q & 8) != 8 || this.f6552u == r.X()) {
                this.f6552u = rVar;
            } else {
                this.f6552u = r.y0(this.f6552u).z(rVar).s();
            }
            this.f6548q |= 8;
            return this;
        }

        public b x(c cVar) {
            cVar.getClass();
            this.f6548q |= 4;
            this.f6551t = cVar;
            return this;
        }

        public b y(int i10) {
            this.f6548q |= 1;
            this.f6549r = i10;
            return this;
        }

        public b z(int i10) {
            this.f6548q |= 16;
            this.f6553v = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum c implements ib.j.a {
        TRUE(0, 0),
        FALSE(1, 1),
        NULL(2, 2);


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static ib.j.b f6559t = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f6561p;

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
            this.f6561p = i11;
        }

        public static c a(int i10) {
            if (i10 == 0) {
                return TRUE;
            }
            if (i10 == 1) {
                return FALSE;
            }
            if (i10 != 2) {
                return null;
            }
            return NULL;
        }

        @Override // ib.j.a
        public final int b() {
            return this.f6561p;
        }
    }

    static {
        i iVar = new i(true);
        B = iVar;
        iVar.T();
    }

    public static i G() {
        return B;
    }

    private void T() {
        this.f6540s = 0;
        this.f6541t = 0;
        this.f6542u = c.TRUE;
        this.f6543v = r.X();
        this.f6544w = 0;
        List list = Collections.EMPTY_LIST;
        this.f6545x = list;
        this.f6546y = list;
    }

    public static b U() {
        return b.q();
    }

    public static b V(i iVar) {
        return U().k(iVar);
    }

    public i C(int i10) {
        return (i) this.f6545x.get(i10);
    }

    public int D() {
        return this.f6545x.size();
    }

    public List E() {
        return this.f6545x;
    }

    public c F() {
        return this.f6542u;
    }

    public int H() {
        return this.f6540s;
    }

    public r I() {
        return this.f6543v;
    }

    public int J() {
        return this.f6544w;
    }

    public i K(int i10) {
        return (i) this.f6546y.get(i10);
    }

    public int L() {
        return this.f6546y.size();
    }

    public List M() {
        return this.f6546y;
    }

    public int N() {
        return this.f6541t;
    }

    public boolean O() {
        return (this.f6539r & 4) == 4;
    }

    public boolean P() {
        return (this.f6539r & 1) == 1;
    }

    public boolean Q() {
        return (this.f6539r & 8) == 8;
    }

    public boolean R() {
        return (this.f6539r & 16) == 16;
    }

    public boolean S() {
        return (this.f6539r & 2) == 2;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public b c() {
        return U();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public b f() {
        return V(this);
    }

    @Override // ib.p
    public int b() {
        int i10 = this.A;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f6539r & 1) == 1 ? ib.f.o(1, this.f6540s) : 0;
        if ((this.f6539r & 2) == 2) {
            iO += ib.f.o(2, this.f6541t);
        }
        if ((this.f6539r & 4) == 4) {
            iO += ib.f.h(3, this.f6542u.b());
        }
        if ((this.f6539r & 8) == 8) {
            iO += ib.f.r(4, this.f6543v);
        }
        if ((this.f6539r & 16) == 16) {
            iO += ib.f.o(5, this.f6544w);
        }
        for (int i11 = 0; i11 < this.f6545x.size(); i11++) {
            iO += ib.f.r(6, (ib.p) this.f6545x.get(i11));
        }
        for (int i12 = 0; i12 < this.f6546y.size(); i12++) {
            iO += ib.f.r(7, (ib.p) this.f6546y.get(i12));
        }
        int size = iO + this.f6538q.size();
        this.A = size;
        return size;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.f6547z;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (Q() && !I().d()) {
            this.f6547z = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < D(); i10++) {
            if (!C(i10).d()) {
                this.f6547z = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < L(); i11++) {
            if (!K(i11).d()) {
                this.f6547z = (byte) 0;
                return false;
            }
        }
        this.f6547z = (byte) 1;
        return true;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        if ((this.f6539r & 1) == 1) {
            fVar.Z(1, this.f6540s);
        }
        if ((this.f6539r & 2) == 2) {
            fVar.Z(2, this.f6541t);
        }
        if ((this.f6539r & 4) == 4) {
            fVar.R(3, this.f6542u.b());
        }
        if ((this.f6539r & 8) == 8) {
            fVar.c0(4, this.f6543v);
        }
        if ((this.f6539r & 16) == 16) {
            fVar.Z(5, this.f6544w);
        }
        for (int i10 = 0; i10 < this.f6545x.size(); i10++) {
            fVar.c0(6, (ib.p) this.f6545x.get(i10));
        }
        for (int i11 = 0; i11 < this.f6546y.size(); i11++) {
            fVar.c0(7, (ib.p) this.f6546y.get(i11));
        }
        fVar.h0(this.f6538q);
    }

    i(ib.e eVar, ib.g gVar, bb.a unused) throws ib.k { this(eVar, gVar); }
    i(ib.i.b builder, bb.a unused) { this(builder); }

    private i(ib.i.b bVar) {
        super(bVar);
        this.f6547z = (byte) -1;
        this.A = -1;
        this.f6538q = bVar.j();
    }

    private i(boolean z10) {
        this.f6547z = (byte) -1;
        this.A = -1;
        this.f6538q = ib.d.f12023p;
    }

    private i(ib.e eVar, ib.g gVar) throws ib.k {
        this.f6547z = (byte) -1;
        this.A = -1;
        T();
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
                            this.f6539r |= 1;
                            this.f6540s = eVar.r();
                        } else if (iJ == 16) {
                            this.f6539r |= 2;
                            this.f6541t = eVar.r();
                        } else if (iJ == 24) {
                            int iM = eVar.m();
                            c cVarA = c.a(iM);
                            if (cVarA == null) {
                                fVarI.n0(iJ);
                                fVarI.n0(iM);
                            } else {
                                this.f6539r |= 4;
                                this.f6542u = cVarA;
                            }
                        } else if (iJ == 34) {
                            r.c cVarF = (this.f6539r & 8) == 8 ? r.y0(this.f6543v) : null;
                            r rVar = (r) eVar.t(r.K, gVar);
                            this.f6543v = rVar;
                            if (cVarF != null) {
                                cVarF.z(rVar);
                                this.f6543v = cVarF.s();
                            }
                            this.f6539r |= 8;
                        } else if (iJ == 40) {
                            this.f6539r |= 16;
                            this.f6544w = eVar.r();
                        } else if (iJ == 50) {
                            if ((i10 & 32) != 32) {
                                this.f6545x = new ArrayList();
                                i10 |= 32;
                            }
                            this.f6545x.add(eVar.t(C, gVar));
                        } else if (iJ != 58) {
                            if (!p(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            if ((i10 & 64) != 64) {
                                this.f6546y = new ArrayList();
                                i10 |= 64;
                            }
                            this.f6546y.add(eVar.t(C, gVar));
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((i10 & 32) == 32) {
                        this.f6545x = Collections.unmodifiableList(this.f6545x);
                    }
                    if ((i10 & 64) == 64) {
                        this.f6546y = Collections.unmodifiableList(this.f6546y);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f6538q = bVarW.f();
                    }
                    m();
                    throw th;
                }
            } catch (ib.k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new ib.k(e11.getMessage()).i(this);
            }
        }
        if ((i10 & 32) == 32) {
            this.f6545x = Collections.unmodifiableList(this.f6545x);
        }
        if ((i10 & 64) == 64) {
            this.f6546y = Collections.unmodifiableList(this.f6546y);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6538q = bVarW.f();
        }
        m();
    }
    static int A(i instance, int value) { instance.A = value; return value; }
    static ib.d B(i instance) { return instance.f6538q; }
    static int r(i instance, int value) { instance.f6539r = value; return value; }
    static int s(i instance, int value) { instance.f6540s = value; return value; }
    static c t(i instance, c value) { instance.f6542u = value; return value; }
    static r u(i instance, r value) { instance.f6543v = value; return value; }
    static int v(i instance, int value) { instance.f6544w = value; return value; }
    static List w(i instance) { return instance.f6545x; }
    static List x(i instance, List value) { instance.f6545x = value; return value; }
    static List y(i instance) { return instance.f6546y; }
    static List z(i instance, List value) { instance.f6546y = value; return value; }

}
