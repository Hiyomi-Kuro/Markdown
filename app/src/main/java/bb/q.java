package bb;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends ib.i { // ABI lowering: restore ib/q on emitted Lbb/q; metadata; do not ship raw.

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final q f6666u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static ib.r f6667v = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ib.d f6668q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ib.n f6669r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte f6670s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6671t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public q c(ib.e eVar, ib.g gVar) throws ib.k {
            return new q(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.b { // ABI lowering: restore ib/q on emitted builder metadata; do not ship raw.

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6672q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private ib.n f6673r = ib.m.f12082q;

        private b() {
            s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        private void r() {
            if ((this.f6672q & 1) != 1) {
                this.f6673r = new ib.m(this.f6673r);
                this.f6672q |= 1;
            }
        }

        private void s() {
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public q build() {
            q qVarO = o();
            if (qVarO.d()) {
                return qVarO;
            }
            throw ib.a.AbstractC0213a.i(qVarO);
        }

        public q o() {
            q qVar = new q(this);
            if ((this.f6672q & 1) == 1) {
                this.f6673r = this.f6673r.n();
                this.f6672q &= -2;
            }
            qVar.f6669r = this.f6673r;
            return qVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }


        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b k(q qVar) {
            if (qVar == q.u()) {
                return this;
            }
            if (!qVar.f6669r.isEmpty()) {
                if (this.f6673r.isEmpty()) {
                    this.f6673r = qVar.f6669r;
                    this.f6672q &= -2;
                } else {
                    r();
                    this.f6673r.addAll(qVar.f6669r);
                }
            }
            l(j().h(qVar.f6668q));
            return this;
        }

        @Override // ib.i.b.k(ib.i) -- DEX bridge 187
        public ib.i.b k(ib.i iVar) {
            return k((bb.q) iVar);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // ib.p.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            Throwable __nativeProbeThrowable;
            q qVar = null;
            try {
                try {
                    q qVar2 = (q) q.f6667v.c(eVar, gVar);
                    if (qVar2 != null) {
                        k(qVar2);
                    }
                    return this;
                } catch (ib.k e10) {
                    q qVar3 = (q) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        qVar = qVar3;
                        if (qVar != null) {
                            k(qVar);
                        }
                        throw sneakyThrow(th);
                    }
                }
            } catch (Throwable th2) {
                __nativeProbeThrowable = th2;
                if (qVar != null) {
                    k(qVar);
                }
                throw sneakyThrow(__nativeProbeThrowable);
            }
        }
    }

    static {
        q qVar = new q(true);
        f6666u = qVar;
        qVar.x();
    }

    public static q u() {
        return f6666u;
    }

    private void x() {
        this.f6669r = ib.m.f12082q;
    }

    public static b y() {
        return b.q();
    }

    public static b z(q qVar) {
        return y().k(qVar);
    }

    @Override // ib.p
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b c() {
        return y();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b f() {
        return z(this);
    }

    @Override // ib.p
    public int b() {
        int i10 = this.f6671t;
        if (i10 != -1) {
            return i10;
        }
        int iE = 0;
        for (int i11 = 0; i11 < this.f6669r.size(); i11++) {
            iE += ib.f.e(this.f6669r.k(i11));
        }
        int size = iE + w().size() + this.f6668q.size();
        this.f6671t = size;
        return size;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.f6670s;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f6670s = (byte) 1;
        return true;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        for (int i10 = 0; i10 < this.f6669r.size(); i10++) {
            fVar.N(1, this.f6669r.k(i10));
        }
        fVar.h0(this.f6668q);
    }

    public String v(int i10) {
        return (String) this.f6669r.get(i10);
    }

    public ib.s w() {
        return this.f6669r;
    }

    private q(ib.i.b bVar) {
        super(bVar);
        this.f6670s = (byte) -1;
        this.f6671t = -1;
        this.f6668q = bVar.j();
    }

    private q(boolean z10) {
        this.f6670s = (byte) -1;
        this.f6671t = -1;
        this.f6668q = ib.d.f12023p;
    }

    private q(ib.e eVar, ib.g gVar) throws ib.k {
        this.f6670s = (byte) -1;
        this.f6671t = -1;
        x();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    try {
                        int iJ = eVar.J();
                        if (iJ != 0) {
                            if (iJ != 10) {
                                if (!p(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                ib.d dVarK = eVar.k();
                                if (!z11) {
                                    this.f6669r = new ib.m();
                                    z11 = true;
                                }
                                this.f6669r.o(dVarK);
                            }
                        }
                        z10 = true;
                    } catch (ib.k e10) {
                        throw e10.i(this);
                    }
                } catch (IOException e11) {
                    throw new ib.k(e11.getMessage()).i(this);
                }
            } finally {
                if (z11) {
                    this.f6669r = this.f6669r.n();
                }
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f6668q = bVarW.f();
                }
                m();
            }
        }
        if (z11) {
            this.f6669r = this.f6669r.n();
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6668q = bVarW.f();
        }
        m();
    }
}
