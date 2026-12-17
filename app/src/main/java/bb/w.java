package bb;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends ib.i { // ABI lowering: restore ib/q on emitted Lbb/w; metadata; do not ship raw.
    private static final w A;
    public static ib.r B = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ib.d f6778q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6779r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6780s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6781t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f6782u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6783v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6784w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private d f6785x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private byte f6786y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6787z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public w c(ib.e eVar, ib.g gVar) throws ib.k {
            return new w(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.b { // ABI lowering: restore ib/q on emitted builder metadata; do not ship raw.

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6788q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f6789r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6790s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f6792u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f6793v;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private c f6791t = c.ERROR;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private d f6794w = d.LANGUAGE_VERSION;

        private b() {
            r();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        private void r() {
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public w build() {
            w wVarO = o();
            if (wVarO.d()) {
                return wVarO;
            }
            throw ib.a.AbstractC0213a.i(wVarO);
        }

        public w o() {
            w wVar = new w(this);
            int i10 = this.f6788q;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            wVar.f6780s = this.f6789r;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            wVar.f6781t = this.f6790s;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            wVar.f6782u = this.f6791t;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            wVar.f6783v = this.f6792u;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            wVar.f6784w = this.f6793v;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            wVar.f6785x = this.f6794w;
            wVar.f6779r = i11;
            return wVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }


        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public b k(w wVar) {
            if (wVar == w.z()) {
                return this;
            }
            if (wVar.J()) {
                x(wVar.D());
            }
            if (wVar.K()) {
                y(wVar.E());
            }
            if (wVar.H()) {
                v(wVar.B());
            }
            if (wVar.G()) {
                u(wVar.A());
            }
            if (wVar.I()) {
                w(wVar.C());
            }
            if (wVar.L()) {
                z(wVar.F());
            }
            l(j().h(wVar.f6778q));
            return this;
        }

        @Override // ib.i.b.k(ib.i) -- DEX bridge 155
        public ib.i.b k(ib.i iVar) {
            return k((bb.w) iVar);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // ib.p.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            Throwable __nativeProbeThrowable;
            w wVar = null;
            try {
                try {
                    w wVar2 = (w) w.B.c(eVar, gVar);
                    if (wVar2 != null) {
                        k(wVar2);
                    }
                    return this;
                } catch (ib.k e10) {
                    w wVar3 = (w) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        wVar = wVar3;
                        if (wVar != null) {
                            k(wVar);
                        }
                        throw sneakyThrow(th);
                    }
                }
            } catch (Throwable th2) {
                __nativeProbeThrowable = th2;
                if (wVar != null) {
                    k(wVar);
                }
                throw sneakyThrow(__nativeProbeThrowable);
            }
        }

        public b u(int i10) {
            this.f6788q |= 8;
            this.f6792u = i10;
            return this;
        }

        public b v(c cVar) {
            cVar.getClass();
            this.f6788q |= 4;
            this.f6791t = cVar;
            return this;
        }

        public b w(int i10) {
            this.f6788q |= 16;
            this.f6793v = i10;
            return this;
        }

        public b x(int i10) {
            this.f6788q |= 1;
            this.f6789r = i10;
            return this;
        }

        public b y(int i10) {
            this.f6788q |= 2;
            this.f6790s = i10;
            return this;
        }

        public b z(d dVar) {
            dVar.getClass();
            this.f6788q |= 32;
            this.f6794w = dVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum c implements ib.j.a {
        WARNING(0, 0),
        ERROR(1, 1),
        HIDDEN(2, 2);


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static ib.j.b f6798t = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f6800p;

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
            this.f6800p = i11;
        }

        public static c a(int i10) {
            if (i10 == 0) {
                return WARNING;
            }
            if (i10 == 1) {
                return ERROR;
            }
            if (i10 != 2) {
                return null;
            }
            return HIDDEN;
        }

        @Override // ib.j.a
        public final int b() {
            return this.f6800p;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum d implements ib.j.a {
        LANGUAGE_VERSION(0, 0),
        COMPILER_VERSION(1, 1),
        API_VERSION(2, 2);


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static ib.j.b f6804t = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f6806p;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements ib.j.b {
            a() {
            }

            @Override // ib.j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d a(int i10) {
                return d.a(i10);
            }
        }

        d(int i10, int i11) {
            this.f6806p = i11;
        }

        public static d a(int i10) {
            if (i10 == 0) {
                return LANGUAGE_VERSION;
            }
            if (i10 == 1) {
                return COMPILER_VERSION;
            }
            if (i10 != 2) {
                return null;
            }
            return API_VERSION;
        }

        @Override // ib.j.a
        public final int b() {
            return this.f6806p;
        }
    }

    static {
        w wVar = new w(true);
        A = wVar;
        wVar.M();
    }

    private void M() {
        this.f6780s = 0;
        this.f6781t = 0;
        this.f6782u = c.ERROR;
        this.f6783v = 0;
        this.f6784w = 0;
        this.f6785x = d.LANGUAGE_VERSION;
    }

    public static b N() {
        return b.q();
    }

    public static b O(w wVar) {
        return N().k(wVar);
    }

    public static w z() {
        return A;
    }

    public int A() {
        return this.f6783v;
    }

    public c B() {
        return this.f6782u;
    }

    public int C() {
        return this.f6784w;
    }

    public int D() {
        return this.f6780s;
    }

    public int E() {
        return this.f6781t;
    }

    public d F() {
        return this.f6785x;
    }

    public boolean G() {
        return (this.f6779r & 8) == 8;
    }

    public boolean H() {
        return (this.f6779r & 4) == 4;
    }

    public boolean I() {
        return (this.f6779r & 16) == 16;
    }

    public boolean J() {
        return (this.f6779r & 1) == 1;
    }

    public boolean K() {
        return (this.f6779r & 2) == 2;
    }

    public boolean L() {
        return (this.f6779r & 32) == 32;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public b c() {
        return N();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public b f() {
        return O(this);
    }

    @Override // ib.p
    public int b() {
        int i10 = this.f6787z;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f6779r & 1) == 1 ? ib.f.o(1, this.f6780s) : 0;
        if ((this.f6779r & 2) == 2) {
            iO += ib.f.o(2, this.f6781t);
        }
        if ((this.f6779r & 4) == 4) {
            iO += ib.f.h(3, this.f6782u.b());
        }
        if ((this.f6779r & 8) == 8) {
            iO += ib.f.o(4, this.f6783v);
        }
        if ((this.f6779r & 16) == 16) {
            iO += ib.f.o(5, this.f6784w);
        }
        if ((this.f6779r & 32) == 32) {
            iO += ib.f.h(6, this.f6785x.b());
        }
        int size = iO + this.f6778q.size();
        this.f6787z = size;
        return size;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.f6786y;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f6786y = (byte) 1;
        return true;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        if ((this.f6779r & 1) == 1) {
            fVar.Z(1, this.f6780s);
        }
        if ((this.f6779r & 2) == 2) {
            fVar.Z(2, this.f6781t);
        }
        if ((this.f6779r & 4) == 4) {
            fVar.R(3, this.f6782u.b());
        }
        if ((this.f6779r & 8) == 8) {
            fVar.Z(4, this.f6783v);
        }
        if ((this.f6779r & 16) == 16) {
            fVar.Z(5, this.f6784w);
        }
        if ((this.f6779r & 32) == 32) {
            fVar.R(6, this.f6785x.b());
        }
        fVar.h0(this.f6778q);
    }

    private w(ib.i.b bVar) {
        super(bVar);
        this.f6786y = (byte) -1;
        this.f6787z = -1;
        this.f6778q = bVar.j();
    }

    private w(boolean z10) {
        this.f6786y = (byte) -1;
        this.f6787z = -1;
        this.f6778q = ib.d.f12023p;
    }

    private w(ib.e eVar, ib.g gVar) throws ib.k {
        this.f6786y = (byte) -1;
        this.f6787z = -1;
        M();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 8) {
                            this.f6779r |= 1;
                            this.f6780s = eVar.r();
                        } else if (iJ == 16) {
                            this.f6779r |= 2;
                            this.f6781t = eVar.r();
                        } else if (iJ == 24) {
                            int iM = eVar.m();
                            c cVarA = c.a(iM);
                            if (cVarA == null) {
                                fVarI.n0(iJ);
                                fVarI.n0(iM);
                            } else {
                                this.f6779r |= 4;
                                this.f6782u = cVarA;
                            }
                        } else if (iJ == 32) {
                            this.f6779r |= 8;
                            this.f6783v = eVar.r();
                        } else if (iJ == 40) {
                            this.f6779r |= 16;
                            this.f6784w = eVar.r();
                        } else if (iJ != 48) {
                            if (!p(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            int iM2 = eVar.m();
                            d dVarA = d.a(iM2);
                            if (dVarA == null) {
                                fVarI.n0(iJ);
                                fVarI.n0(iM2);
                            } else {
                                this.f6779r |= 32;
                                this.f6785x = dVarA;
                            }
                        }
                    }
                    z10 = true;
                } finally {
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f6778q = bVarW.f();
                    }
                    m();
                }
            } catch (ib.k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new ib.k(e11.getMessage()).i(this);
            }
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6778q = bVarW.f();
        }
        m();
    }
}
