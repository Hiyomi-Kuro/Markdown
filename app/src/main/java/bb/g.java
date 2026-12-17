package bb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends ib.i { // q ABI is restored from reviewed original metadata after source compilation.
    public static ib.r A = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final g f6493z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ib.d f6494q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6495r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private d f6496s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f6497t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private i f6498u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private e f6499v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f6500w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte f6501x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6502y;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public g c(ib.e eVar, ib.g gVar) throws ib.k {
            return new g(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.b { // q ABI is restored after source compilation.

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6503q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private d f6504r = d.RETURNS_CONSTANT;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f6505s = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private i f6506t = i.G();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private e f6507u = e.AT_MOST_ONCE;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private c f6508v = c.CONCLUSION_CONDITION;

        private b() {
            s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        static b m() { return q(); }

        private static b q() {
            return new b();
        }

        private void r() {
            if ((this.f6503q & 2) != 2) {
                this.f6505s = new ArrayList(this.f6505s);
                this.f6503q |= 2;
            }
        }

        private void s() {
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public g build() {
            g gVarO = o();
            if (gVarO.d()) {
                return gVarO;
            }
            throw ib.a.AbstractC0213a.i(gVarO);
        }

        public g o() {
            g gVar = new g(this);
            int i10 = this.f6503q;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            gVar.f6496s = this.f6504r;
            if ((this.f6503q & 2) == 2) {
                this.f6505s = Collections.unmodifiableList(this.f6505s);
                this.f6503q &= -3;
            }
            gVar.f6497t = this.f6505s;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            gVar.f6498u = this.f6506t;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            gVar.f6499v = this.f6507u;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            gVar.f6500w = this.f6508v;
            gVar.f6495r = i11;
            return gVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }

        public b t(i iVar) {
            if ((this.f6503q & 4) != 4 || this.f6506t == i.G()) {
                this.f6506t = iVar;
            } else {
                this.f6506t = i.V(this.f6506t).k(iVar).o();
            }
            this.f6503q |= 4;
            return this;
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b k(g gVar) {
            if (gVar == g.B()) {
                return this;
            }
            if (gVar.J()) {
                x(gVar.F());
            }
            if (!gVar.f6497t.isEmpty()) {
                if (this.f6505s.isEmpty()) {
                    this.f6505s = gVar.f6497t;
                    this.f6503q &= -3;
                } else {
                    r();
                    this.f6505s.addAll(gVar.f6497t);
                }
            }
            if (gVar.H()) {
                t(gVar.z());
            }
            if (gVar.K()) {
                y(gVar.G());
            }
            if (gVar.I()) {
                w(gVar.A());
            }
            l(j().h(gVar.f6494q));
            return this;
        }

        @Override
        public ib.i.b k(ib.i value) {
            return k((g) value);
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            g partial = null;
            try {
                partial = (g) g.A.c(eVar, gVar);
            } catch (ib.k failure) {
                partial = (g) failure.a();
                throw failure;
            } finally {
                if (partial != null) {
                    k(partial);
                }
            }
            return this;
        }

        public b w(c cVar) {
            cVar.getClass();
            this.f6503q |= 16;
            this.f6508v = cVar;
            return this;
        }

        public b x(d dVar) {
            dVar.getClass();
            this.f6503q |= 1;
            this.f6504r = dVar;
            return this;
        }

        public b y(e eVar) {
            eVar.getClass();
            this.f6503q |= 8;
            this.f6507u = eVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum c implements ib.j.a {
        CONCLUSION_CONDITION(0, 0),
        RETURNS_CONDITION(1, 1),
        HOLDSIN_CONDITION(2, 2);


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static ib.j.b f6512t = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f6514p;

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
            this.f6514p = i11;
        }

        public static c a(int i10) {
            if (i10 == 0) {
                return CONCLUSION_CONDITION;
            }
            if (i10 == 1) {
                return RETURNS_CONDITION;
            }
            if (i10 != 2) {
                return null;
            }
            return HOLDSIN_CONDITION;
        }

        @Override // ib.j.a
        public final int b() {
            return this.f6514p;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum d implements ib.j.a {
        RETURNS_CONSTANT(0, 0),
        CALLS(1, 1),
        RETURNS_NOT_NULL(2, 2);


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static ib.j.b f6518t = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f6520p;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a implements ib.j.b {
            a() {
            }

            @Override // ib.j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d a(int i10) {
                return d.a(i10);
            }
        }

        d(int i10, int i11) {
            this.f6520p = i11;
        }

        public static d a(int i10) {
            if (i10 == 0) {
                return RETURNS_CONSTANT;
            }
            if (i10 == 1) {
                return CALLS;
            }
            if (i10 != 2) {
                return null;
            }
            return RETURNS_NOT_NULL;
        }

        @Override // ib.j.a
        public final int b() {
            return this.f6520p;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum e implements ib.j.a {
        AT_MOST_ONCE(0, 0),
        EXACTLY_ONCE(1, 1),
        AT_LEAST_ONCE(2, 2);


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static ib.j.b f6524t = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f6526p;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a implements ib.j.b {
            a() {
            }

            @Override // ib.j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e a(int i10) {
                return e.a(i10);
            }
        }

        e(int i10, int i11) {
            this.f6526p = i11;
        }

        public static e a(int i10) {
            if (i10 == 0) {
                return AT_MOST_ONCE;
            }
            if (i10 == 1) {
                return EXACTLY_ONCE;
            }
            if (i10 != 2) {
                return null;
            }
            return AT_LEAST_ONCE;
        }

        @Override // ib.j.a
        public final int b() {
            return this.f6526p;
        }
    }

    static {
        g gVar = new g(true);
        f6493z = gVar;
        gVar.L();
    }

    public static g B() {
        return f6493z;
    }

    private void L() {
        this.f6496s = d.RETURNS_CONSTANT;
        this.f6497t = Collections.EMPTY_LIST;
        this.f6498u = i.G();
        this.f6499v = e.AT_MOST_ONCE;
        this.f6500w = c.CONCLUSION_CONDITION;
    }

    public static b M() {
        return b.q();
    }

    public static b N(g gVar) {
        return M().k(gVar);
    }

    public c A() {
        return this.f6500w;
    }

    public i C(int i10) {
        return (i) this.f6497t.get(i10);
    }

    public int D() {
        return this.f6497t.size();
    }

    public List E() {
        return this.f6497t;
    }

    public d F() {
        return this.f6496s;
    }

    public e G() {
        return this.f6499v;
    }

    public boolean H() {
        return (this.f6495r & 2) == 2;
    }

    public boolean I() {
        return (this.f6495r & 8) == 8;
    }

    public boolean J() {
        return (this.f6495r & 1) == 1;
    }

    public boolean K() {
        return (this.f6495r & 4) == 4;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public b c() {
        return M();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public b f() {
        return N(this);
    }

    @Override // ib.p
    public int b() {
        int i10 = this.f6502y;
        if (i10 != -1) {
            return i10;
        }
        int iH = (this.f6495r & 1) == 1 ? ib.f.h(1, this.f6496s.b()) : 0;
        for (int i11 = 0; i11 < this.f6497t.size(); i11++) {
            iH += ib.f.r(2, (ib.p) this.f6497t.get(i11));
        }
        if ((this.f6495r & 2) == 2) {
            iH += ib.f.r(3, this.f6498u);
        }
        if ((this.f6495r & 4) == 4) {
            iH += ib.f.h(4, this.f6499v.b());
        }
        if ((this.f6495r & 8) == 8) {
            iH += ib.f.h(5, this.f6500w.b());
        }
        int size = iH + this.f6494q.size();
        this.f6502y = size;
        return size;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.f6501x;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < D(); i10++) {
            if (!C(i10).d()) {
                this.f6501x = (byte) 0;
                return false;
            }
        }
        if (!H() || z().d()) {
            this.f6501x = (byte) 1;
            return true;
        }
        this.f6501x = (byte) 0;
        return false;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        if ((this.f6495r & 1) == 1) {
            fVar.R(1, this.f6496s.b());
        }
        for (int i10 = 0; i10 < this.f6497t.size(); i10++) {
            fVar.c0(2, (ib.p) this.f6497t.get(i10));
        }
        if ((this.f6495r & 2) == 2) {
            fVar.c0(3, this.f6498u);
        }
        if ((this.f6495r & 4) == 4) {
            fVar.R(4, this.f6499v.b());
        }
        if ((this.f6495r & 8) == 8) {
            fVar.R(5, this.f6500w.b());
        }
        fVar.h0(this.f6494q);
    }

    public i z() {
        return this.f6498u;
    }

    g(ib.e eVar, ib.g gVar, bb.a unused) throws ib.k { this(eVar, gVar); }
    g(ib.i.b builder, bb.a unused) { this(builder); }

    private g(ib.i.b bVar) {
        super(bVar);
        this.f6501x = (byte) -1;
        this.f6502y = -1;
        this.f6494q = bVar.j();
    }

    private g(boolean z10) {
        this.f6501x = (byte) -1;
        this.f6502y = -1;
        this.f6494q = ib.d.f12023p;
    }

    private g(ib.e eVar, ib.g gVar) throws ib.k {
        this.f6501x = (byte) -1;
        this.f6502y = -1;
        L();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 8) {
                            int iM = eVar.m();
                            d dVarA = d.a(iM);
                            if (dVarA == null) {
                                fVarI.n0(iJ);
                                fVarI.n0(iM);
                            } else {
                                this.f6495r |= 1;
                                this.f6496s = dVarA;
                            }
                        } else if (iJ == 18) {
                            if ((c10 & 2) != 2) {
                                this.f6497t = new ArrayList();
                                c10 = 2;
                            }
                            this.f6497t.add(eVar.t(i.C, gVar));
                        } else if (iJ == 26) {
                            i.b bVarF = (this.f6495r & 2) == 2 ? this.f6498u.f() : null;
                            i iVar = (i) eVar.t(i.C, gVar);
                            this.f6498u = iVar;
                            if (bVarF != null) {
                                bVarF.k(iVar);
                                this.f6498u = bVarF.o();
                            }
                            this.f6495r |= 2;
                        } else if (iJ == 32) {
                            int iM2 = eVar.m();
                            e eVarA = e.a(iM2);
                            if (eVarA == null) {
                                fVarI.n0(iJ);
                                fVarI.n0(iM2);
                            } else {
                                this.f6495r |= 4;
                                this.f6499v = eVarA;
                            }
                        } else if (iJ != 40) {
                            if (!p(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            int iM3 = eVar.m();
                            c cVarA = c.a(iM3);
                            if (cVarA == null) {
                                fVarI.n0(iJ);
                                fVarI.n0(iM3);
                            } else {
                                this.f6495r |= 8;
                                this.f6500w = cVarA;
                            }
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((c10 & 2) == 2) {
                        this.f6497t = Collections.unmodifiableList(this.f6497t);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f6494q = bVarW.f();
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
        if ((c10 & 2) == 2) {
            this.f6497t = Collections.unmodifiableList(this.f6497t);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6494q = bVarW.f();
        }
        m();
    }
    static d r(g instance, d value) { instance.f6496s = value; return value; }
    static List s(g instance) { return instance.f6497t; }
    static List t(g instance, List value) { instance.f6497t = value; return value; }
    static i u(g instance, i value) { instance.f6498u = value; return value; }
    static e v(g instance, e value) { instance.f6499v = value; return value; }
    static c w(g instance, c value) { instance.f6500w = value; return value; }
    static int x(g instance, int value) { instance.f6495r = value; return value; }
    static ib.d y(g instance) { return instance.f6494q; }

}
