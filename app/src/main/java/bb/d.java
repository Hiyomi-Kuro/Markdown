package bb;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends ib.i { // ABI lowering: restore ib/q in emitted class metadata.

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final bb.d f6459w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static ib.r f6460x = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ib.d f6461q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6462r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6463s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ib.d f6464t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f6465u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6466v;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public bb.d c(ib.e eVar, ib.g gVar) {
            return new bb.d(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.b { // ABI lowering: restore ib/q in emitted class metadata.

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6467q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f6468r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private ib.d f6469s = ib.d.f12023p;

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
        public bb.d build() {
            bb.d dVarO = o();
            if (dVarO.d()) {
                return dVarO;
            }
            throw ib.a.AbstractC0213a.i(dVarO);
        }

        public bb.d o() {
            bb.d dVar = new bb.d(this);
            int i10 = this.f6467q;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            dVar.f6463s = this.f6468r;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            dVar.f6464t = this.f6469s;
            dVar.f6462r = i11;
            return dVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().s(o());
        }

        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public b s(bb.d dVar) {
            if (dVar == bb.d.w()) {
                return this;
            }
            if (dVar.z()) {
                v(dVar.x());
            }
            if (dVar.y()) {
                u(dVar.v());
            }
            l(j().h(dVar.f6461q));
            return this;
        }

        @Override // ib.i.b
        public b k(ib.i iVar) {
            return s((bb.d) iVar);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // ib.p.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            Throwable __nativeProbeThrowable;
            bb.d dVar = null;
            try {
                try {
                    bb.d dVar2 = (bb.d) bb.d.f6460x.c(eVar, gVar);
                    if (dVar2 != null) {
                        s(dVar2);
                    }
                    return this;
                } catch (ib.k e10) {
                    bb.d dVar3 = (bb.d) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        dVar = dVar3;
                        if (dVar != null) {
                            s(dVar);
                        }
                        throw sneakyThrow(th);
                    }
                }
            } catch (Throwable th2) {
                __nativeProbeThrowable = th2;
                if (dVar != null) {
                    s(dVar);
                }
                throw sneakyThrow(__nativeProbeThrowable);
            }
        }

        public b u(ib.d dVar) {
            dVar.getClass();
            this.f6467q |= 2;
            this.f6469s = dVar;
            return this;
        }

        public b v(int i10) {
            this.f6467q |= 1;
            this.f6468r = i10;
            return this;
        }
    }

    static {
        bb.d dVar = new bb.d(true);
        f6459w = dVar;
        dVar.A();
    }

    private void A() {
        this.f6463s = 0;
        this.f6464t = ib.d.f12023p;
    }

    public static b B() {
        return b.q();
    }

    public static b C(bb.d dVar) {
        return B().s(dVar);
    }

    public static bb.d w() {
        return f6459w;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public b c() {
        return B();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public b f() {
        return C(this);
    }

    @Override // ib.p
    public int b() {
        int i10 = this.f6466v;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f6462r & 1) == 1 ? ib.f.o(1, this.f6463s) : 0;
        if ((this.f6462r & 2) == 2) {
            iO += ib.f.d(2, this.f6464t);
        }
        int size = iO + this.f6461q.size();
        this.f6466v = size;
        return size;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.f6465u;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!z()) {
            this.f6465u = (byte) 0;
            return false;
        }
        if (y()) {
            this.f6465u = (byte) 1;
            return true;
        }
        this.f6465u = (byte) 0;
        return false;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        if ((this.f6462r & 1) == 1) {
            fVar.Z(1, this.f6463s);
        }
        if ((this.f6462r & 2) == 2) {
            fVar.N(2, this.f6464t);
        }
        fVar.h0(this.f6461q);
    }

    public ib.d v() {
        return this.f6464t;
    }

    public int x() {
        return this.f6463s;
    }

    public boolean y() {
        return (this.f6462r & 2) == 2;
    }

    public boolean z() {
        return (this.f6462r & 1) == 1;
    }

    private d(ib.i.b bVar) {
        super(bVar);
        this.f6465u = (byte) -1;
        this.f6466v = -1;
        this.f6461q = bVar.j();
    }

    private d(boolean z10) {
        this.f6465u = (byte) -1;
        this.f6466v = -1;
        this.f6461q = ib.d.f12023p;
    }

    private <T extends Throwable> d(ib.e eVar, ib.g gVar) throws T {
        this.f6465u = (byte) -1;
        this.f6466v = -1;
        A();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 8) {
                            this.f6462r |= 1;
                            this.f6463s = eVar.r();
                        } else if (iJ != 18) {
                            if (!p(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            this.f6462r |= 2;
                            this.f6464t = eVar.k();
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f6461q = bVarW.f();
                    }
                    m();
                    throw th;
                }
            } catch (ib.k e10) {
                throw (T) e10.i(this);
            } catch (IOException e11) {
                throw (T) new ib.k(e11.getMessage()).i(this);
            }
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6461q = bVarW.f();
        }
        m();
    }


}
