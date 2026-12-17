package bb;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n extends ib.i.d implements ib.q {
    public static ib.r A = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final n f6608z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ib.d f6609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6610s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private q f6611t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p f6612u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private m f6613v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f6614w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte f6615x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6616y;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public n c(ib.e eVar, ib.g gVar) throws ib.k {
            return new n(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.c { // ABI lowering: restore ib/q on emitted builder metadata; do not ship raw.

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6617s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private q f6618t = q.u();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private p f6619u = bb.p.u();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private m f6620v = m.K();

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private List f6621w = Collections.EMPTY_LIST;

        private b() {
            w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b u() {
            return new b();
        }

        private void v() {
            if ((this.f6617s & 8) != 8) {
                this.f6621w = new ArrayList(this.f6621w);
                this.f6617s |= 8;
            }
        }

        private void w() {
        }

        public b A(p pVar) {
            if ((this.f6617s & 2) != 2 || this.f6619u == bb.p.u()) {
                this.f6619u = pVar;
            } else {
                this.f6619u = bb.p.z(this.f6619u).t(pVar).o();
            }
            this.f6617s |= 2;
            return this;
        }

        public b B(q qVar) {
            if ((this.f6617s & 1) != 1 || this.f6618t == q.u()) {
                this.f6618t = qVar;
            } else {
                this.f6618t = q.z(this.f6618t).k(qVar).o();
            }
            this.f6617s |= 1;
            return this;
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public n build() {
            n nVarS = s();
            if (nVarS.d()) {
                return nVarS;
            }
            throw ib.a.AbstractC0213a.i(nVarS);
        }

        public n s() {
            n nVar = new n(this);
            int i10 = this.f6617s;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            nVar.f6611t = this.f6618t;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            nVar.f6612u = this.f6619u;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            nVar.f6613v = this.f6620v;
            if ((this.f6617s & 8) == 8) {
                this.f6621w = Collections.unmodifiableList(this.f6621w);
                this.f6617s &= -9;
            }
            nVar.f6614w = this.f6621w;
            nVar.f6610s = i11;
            return nVar;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return u().k(s());
        }


        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public b k(n nVar) {
            if (nVar == n.K()) {
                return this;
            }
            if (nVar.R()) {
                B(nVar.O());
            }
            if (nVar.Q()) {
                A(nVar.N());
            }
            if (nVar.P()) {
                z(nVar.M());
            }
            if (!nVar.f6614w.isEmpty()) {
                if (this.f6621w.isEmpty()) {
                    this.f6621w = nVar.f6614w;
                    this.f6617s &= -9;
                } else {
                    v();
                    this.f6621w.addAll(nVar.f6614w);
                }
            }
            p(nVar);
            l(j().h(nVar.f6609r));
            return this;
        }

        @Override // ib.i.b.k(ib.i) -- DEX bridge 408
        public ib.i.b k(ib.i iVar) {
            return k((bb.n) iVar);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // ib.p.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            Throwable __nativeProbeThrowable;
            n nVar = null;
            try {
                try {
                    n nVar2 = (n) n.A.c(eVar, gVar);
                    if (nVar2 != null) {
                        k(nVar2);
                    }
                    return this;
                } catch (ib.k e10) {
                    n nVar3 = (n) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        nVar = nVar3;
                        if (nVar != null) {
                            k(nVar);
                        }
                        throw sneakyThrow(th);
                    }
                }
            } catch (Throwable th2) {
                __nativeProbeThrowable = th2;
                if (nVar != null) {
                    k(nVar);
                }
                throw sneakyThrow(__nativeProbeThrowable);
            }
        }

        public b z(m mVar) {
            if ((this.f6617s & 4) != 4 || this.f6620v == m.K()) {
                this.f6620v = mVar;
            } else {
                this.f6620v = m.b0(this.f6620v).k(mVar).s();
            }
            this.f6617s |= 4;
            return this;
        }
    }

    static {
        n nVar = new n(true);
        f6608z = nVar;
        nVar.S();
    }

    public static n K() {
        return f6608z;
    }

    private void S() {
        this.f6611t = q.u();
        this.f6612u = bb.p.u();
        this.f6613v = m.K();
        this.f6614w = Collections.EMPTY_LIST;
    }

    public static b T() {
        return b.u();
    }

    public static b U(n nVar) {
        return T().k(nVar);
    }

    public static n W(InputStream inputStream, ib.g gVar) throws IOException {
        return (n) A.a(inputStream, gVar);
    }

    public bb.c H(int i10) {
        return (bb.c) this.f6614w.get(i10);
    }

    public int I() {
        return this.f6614w.size();
    }

    public List J() {
        return this.f6614w;
    }

    @Override // ib.q
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public n a() {
        return f6608z;
    }

    public m M() {
        return this.f6613v;
    }

    public p N() {
        return this.f6612u;
    }

    public q O() {
        return this.f6611t;
    }

    public boolean P() {
        return (this.f6610s & 4) == 4;
    }

    public boolean Q() {
        return (this.f6610s & 2) == 2;
    }

    public boolean R() {
        return (this.f6610s & 1) == 1;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public b c() {
        return T();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public b f() {
        return U(this);
    }

    @Override // ib.p
    public int b() {
        int i10 = this.f6616y;
        if (i10 != -1) {
            return i10;
        }
        int iR = (this.f6610s & 1) == 1 ? ib.f.r(1, this.f6611t) : 0;
        if ((this.f6610s & 2) == 2) {
            iR += ib.f.r(2, this.f6612u);
        }
        if ((this.f6610s & 4) == 4) {
            iR += ib.f.r(3, this.f6613v);
        }
        for (int i11 = 0; i11 < this.f6614w.size(); i11++) {
            iR += ib.f.r(4, (ib.p) this.f6614w.get(i11));
        }
        int iT = iR + t() + this.f6609r.size();
        this.f6616y = iT;
        return iT;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.f6615x;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (Q() && !N().d()) {
            this.f6615x = (byte) 0;
            return false;
        }
        if (P() && !M().d()) {
            this.f6615x = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < I(); i10++) {
            if (!H(i10).d()) {
                this.f6615x = (byte) 0;
                return false;
            }
        }
        if (s()) {
            this.f6615x = (byte) 1;
            return true;
        }
        this.f6615x = (byte) 0;
        return false;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        ib.i.d.a aVarY = y();
        if ((this.f6610s & 1) == 1) {
            fVar.c0(1, this.f6611t);
        }
        if ((this.f6610s & 2) == 2) {
            fVar.c0(2, this.f6612u);
        }
        if ((this.f6610s & 4) == 4) {
            fVar.c0(3, this.f6613v);
        }
        for (int i10 = 0; i10 < this.f6614w.size(); i10++) {
            fVar.c0(4, (ib.p) this.f6614w.get(i10));
        }
        aVarY.a(200, fVar);
        fVar.h0(this.f6609r);
    }

    private n(ib.i.c cVar) {
        super(cVar);
        this.f6615x = (byte) -1;
        this.f6616y = -1;
        this.f6609r = cVar.j();
    }

    private n(boolean z10) {
        this.f6615x = (byte) -1;
        this.f6616y = -1;
        this.f6609r = ib.d.f12023p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private n(ib.e eVar, ib.g gVar) throws ib.k {
        this.f6615x = (byte) -1;
        this.f6616y = -1;
        S();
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
                            if (iJ == 10) {
                                q.b bVarB = (this.f6610s & 1) == 1 ? this.f6611t.f() : null;
                                q qVar = (q) eVar.t(q.f6667v, gVar);
                                this.f6611t = qVar;
                                if (bVarB != null) {
                                    bVarB.k(qVar);
                                    this.f6611t = bVarB.o();
                                }
                                this.f6610s |= 1;
                            } else if (iJ == 18) {
                                bb.p.b bVarB2 = (this.f6610s & 2) == 2 ? this.f6612u.f() : null;
                                bb.p pVar = (bb.p) eVar.t(bb.p.f6640v, gVar);
                                this.f6612u = pVar;
                                if (bVarB2 != null) {
                                    bVarB2.k(pVar);
                                    this.f6612u = bVarB2.o();
                                }
                                this.f6610s |= 2;
                            } else if (iJ == 26) {
                                m.b bVarF = (this.f6610s & 4) == 4 ? this.f6613v.f() : null;
                                m mVar = (m) eVar.t(m.B, gVar);
                                this.f6613v = mVar;
                                if (bVarF != null) {
                                    bVarF.k(mVar);
                                    this.f6613v = bVarF.s();
                                }
                                this.f6610s |= 4;
                            } else if (iJ != 34) {
                                if (!p(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                if ((c10 & '\b') != 8) {
                                    this.f6614w = new ArrayList();
                                    c10 = '\b';
                                }
                                this.f6614w.add(eVar.t(bb.c.X, gVar));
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
                if ((c10 & '\b') == 8) {
                    this.f6614w = Collections.unmodifiableList(this.f6614w);
                }
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f6609r = bVarW.f();
                }
                m();
            }
        }
        if ((c10 & '\b') == 8) {
            this.f6614w = Collections.unmodifiableList(this.f6614w);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6609r = bVarW.f();
        }
        m();
    }
}
