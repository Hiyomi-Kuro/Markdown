package bb;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m extends ib.i.d implements ib.q {
    private static final m A;
    public static ib.r B = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ib.d f6593r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6594s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f6595t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f6596u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f6597v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private u f6598w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private x f6599x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private byte f6600y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6601z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public m c(ib.e eVar, ib.g gVar) throws ib.k {
            return new m(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.c { // ABI lowering: restore ib/q on emitted builder metadata; do not ship raw.

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6602s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private List f6603t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private List f6604u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private List f6605v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private u f6606w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private x f6607x;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f6603t = list;
            this.f6604u = list;
            this.f6605v = list;
            this.f6606w = u.w();
            this.f6607x = x.u();
            y();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b u() {
            return new b();
        }

        private void v() {
            if ((this.f6602s & 1) != 1) {
                this.f6603t = new ArrayList(this.f6603t);
                this.f6602s |= 1;
            }
        }

        private void w() {
            if ((this.f6602s & 2) != 2) {
                this.f6604u = new ArrayList(this.f6604u);
                this.f6602s |= 2;
            }
        }

        private void x() {
            if ((this.f6602s & 4) != 4) {
                this.f6605v = new ArrayList(this.f6605v);
                this.f6602s |= 4;
            }
        }

        private void y() {
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // ib.p.a
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            Throwable __nativeProbeThrowable;
            m mVar = null;
            try {
                try {
                    m mVar2 = (m) m.B.c(eVar, gVar);
                    if (mVar2 != null) {
                        k(mVar2);
                    }
                    return this;
                } catch (ib.k e10) {
                    m mVar3 = (m) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        mVar = mVar3;
                        if (mVar != null) {
                            k(mVar);
                        }
                        throw sneakyThrow(th);
                    }
                }
            } catch (Throwable th2) {
                __nativeProbeThrowable = th2;
                if (mVar != null) {
                    k(mVar);
                }
                throw sneakyThrow(__nativeProbeThrowable);
            }
        }

        public b B(u uVar) {
            if ((this.f6602s & 8) != 8 || this.f6606w == u.w()) {
                this.f6606w = uVar;
            } else {
                this.f6606w = u.E(this.f6606w).k(uVar).o();
            }
            this.f6602s |= 8;
            return this;
        }

        public b C(x xVar) {
            if ((this.f6602s & 16) != 16 || this.f6607x == x.u()) {
                this.f6607x = xVar;
            } else {
                this.f6607x = x.z(this.f6607x).k(xVar).o();
            }
            this.f6602s |= 16;
            return this;
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public m build() {
            m mVarS = s();
            if (mVarS.d()) {
                return mVarS;
            }
            throw ib.a.AbstractC0213a.i(mVarS);
        }

        public m s() {
            m mVar = new m(this);
            int i10 = this.f6602s;
            if ((i10 & 1) == 1) {
                this.f6603t = Collections.unmodifiableList(this.f6603t);
                this.f6602s &= -2;
            }
            mVar.f6595t = this.f6603t;
            if ((this.f6602s & 2) == 2) {
                this.f6604u = Collections.unmodifiableList(this.f6604u);
                this.f6602s &= -3;
            }
            mVar.f6596u = this.f6604u;
            if ((this.f6602s & 4) == 4) {
                this.f6605v = Collections.unmodifiableList(this.f6605v);
                this.f6602s &= -5;
            }
            mVar.f6597v = this.f6605v;
            int i11 = (i10 & 8) != 8 ? 0 : 1;
            mVar.f6598w = this.f6606w;
            if ((i10 & 16) == 16) {
                i11 |= 2;
            }
            mVar.f6599x = this.f6607x;
            mVar.f6594s = i11;
            return mVar;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return u().k(s());
        }


        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b k(m mVar) {
            if (mVar == m.K()) {
                return this;
            }
            if (!mVar.f6595t.isEmpty()) {
                if (this.f6603t.isEmpty()) {
                    this.f6603t = mVar.f6595t;
                    this.f6602s &= -2;
                } else {
                    v();
                    this.f6603t.addAll(mVar.f6595t);
                }
            }
            if (!mVar.f6596u.isEmpty()) {
                if (this.f6604u.isEmpty()) {
                    this.f6604u = mVar.f6596u;
                    this.f6602s &= -3;
                } else {
                    w();
                    this.f6604u.addAll(mVar.f6596u);
                }
            }
            if (!mVar.f6597v.isEmpty()) {
                if (this.f6605v.isEmpty()) {
                    this.f6605v = mVar.f6597v;
                    this.f6602s &= -5;
                } else {
                    x();
                    this.f6605v.addAll(mVar.f6597v);
                }
            }
            if (mVar.X()) {
                B(mVar.V());
            }
            if (mVar.Y()) {
                C(mVar.W());
            }
            p(mVar);
            l(j().h(mVar.f6593r));
            return this;
        }

        @Override // ib.i.b.k(ib.i) -- DEX bridge 600
        public ib.i.b k(ib.i iVar) {
            return k((bb.m) iVar);
        }
    }

    static {
        m mVar = new m(true);
        A = mVar;
        mVar.Z();
    }

    public static m K() {
        return A;
    }

    private void Z() {
        List list = Collections.EMPTY_LIST;
        this.f6595t = list;
        this.f6596u = list;
        this.f6597v = list;
        this.f6598w = u.w();
        this.f6599x = x.u();
    }

    public static b a0() {
        return b.u();
    }

    public static b b0(m mVar) {
        return a0().k(mVar);
    }

    public static m d0(InputStream inputStream, ib.g gVar) throws IOException {
        return (m) B.a(inputStream, gVar);
    }

    @Override // ib.q
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public m a() {
        return A;
    }

    public j M(int i10) {
        return (j) this.f6595t.get(i10);
    }

    public int N() {
        return this.f6595t.size();
    }

    public List O() {
        return this.f6595t;
    }

    public o P(int i10) {
        return (o) this.f6596u.get(i10);
    }

    public int Q() {
        return this.f6596u.size();
    }

    public List R() {
        return this.f6596u;
    }

    public s S(int i10) {
        return (s) this.f6597v.get(i10);
    }

    public int T() {
        return this.f6597v.size();
    }

    public List U() {
        return this.f6597v;
    }

    public u V() {
        return this.f6598w;
    }

    public x W() {
        return this.f6599x;
    }

    public boolean X() {
        return (this.f6594s & 1) == 1;
    }

    public boolean Y() {
        return (this.f6594s & 2) == 2;
    }

    @Override // ib.p
    public int b() {
        int i10 = this.f6601z;
        if (i10 != -1) {
            return i10;
        }
        int iR = 0;
        for (int i11 = 0; i11 < this.f6595t.size(); i11++) {
            iR += ib.f.r(3, (ib.p) this.f6595t.get(i11));
        }
        for (int i12 = 0; i12 < this.f6596u.size(); i12++) {
            iR += ib.f.r(4, (ib.p) this.f6596u.get(i12));
        }
        for (int i13 = 0; i13 < this.f6597v.size(); i13++) {
            iR += ib.f.r(5, (ib.p) this.f6597v.get(i13));
        }
        if ((this.f6594s & 1) == 1) {
            iR += ib.f.r(30, this.f6598w);
        }
        if ((this.f6594s & 2) == 2) {
            iR += ib.f.r(32, this.f6599x);
        }
        int iT = iR + t() + this.f6593r.size();
        this.f6601z = iT;
        return iT;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public b c() {
        return a0();
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.f6600y;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < N(); i10++) {
            if (!M(i10).d()) {
                this.f6600y = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < Q(); i11++) {
            if (!P(i11).d()) {
                this.f6600y = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < T(); i12++) {
            if (!S(i12).d()) {
                this.f6600y = (byte) 0;
                return false;
            }
        }
        if (X() && !V().d()) {
            this.f6600y = (byte) 0;
            return false;
        }
        if (s()) {
            this.f6600y = (byte) 1;
            return true;
        }
        this.f6600y = (byte) 0;
        return false;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public b f() {
        return b0(this);
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        ib.i.d.a aVarY = y();
        for (int i10 = 0; i10 < this.f6595t.size(); i10++) {
            fVar.c0(3, (ib.p) this.f6595t.get(i10));
        }
        for (int i11 = 0; i11 < this.f6596u.size(); i11++) {
            fVar.c0(4, (ib.p) this.f6596u.get(i11));
        }
        for (int i12 = 0; i12 < this.f6597v.size(); i12++) {
            fVar.c0(5, (ib.p) this.f6597v.get(i12));
        }
        if ((this.f6594s & 1) == 1) {
            fVar.c0(30, this.f6598w);
        }
        if ((this.f6594s & 2) == 2) {
            fVar.c0(32, this.f6599x);
        }
        aVarY.a(200, fVar);
        fVar.h0(this.f6593r);
    }

    private m(ib.i.c cVar) {
        super(cVar);
        this.f6600y = (byte) -1;
        this.f6601z = -1;
        this.f6593r = cVar.j();
    }

    private m(boolean z10) {
        this.f6600y = (byte) -1;
        this.f6601z = -1;
        this.f6593r = ib.d.f12023p;
    }

    private m(ib.e eVar, ib.g gVar) throws ib.k {
        this.f6600y = (byte) -1;
        this.f6601z = -1;
        Z();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 26) {
                            if ((i10 & 1) != 1) {
                                this.f6595t = new ArrayList();
                                i10 |= 1;
                            }
                            this.f6595t.add(eVar.t(j.P, gVar));
                        } else if (iJ == 34) {
                            if ((i10 & 2) != 2) {
                                this.f6596u = new ArrayList();
                                i10 |= 2;
                            }
                            this.f6596u.add(eVar.t(o.T, gVar));
                        } else if (iJ != 42) {
                            if (iJ == 242) {
                                u.b bVarG = (this.f6594s & 1) == 1 ? this.f6598w.f() : null;
                                u uVar = (u) eVar.t(u.f6751x, gVar);
                                this.f6598w = uVar;
                                if (bVarG != null) {
                                    bVarG.k(uVar);
                                    this.f6598w = bVarG.o();
                                }
                                this.f6594s |= 1;
                            } else if (iJ != 258) {
                                if (!p(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                x.b bVarB = (this.f6594s & 2) == 2 ? this.f6599x.f() : null;
                                x xVar = (x) eVar.t(x.f6808v, gVar);
                                this.f6599x = xVar;
                                if (bVarB != null) {
                                    bVarB.k(xVar);
                                    this.f6599x = bVarB.o();
                                }
                                this.f6594s |= 2;
                            }
                        } else {
                            if ((i10 & 4) != 4) {
                                this.f6597v = new ArrayList();
                                i10 |= 4;
                            }
                            this.f6597v.add(eVar.t(s.G, gVar));
                        }
                    }
                    z10 = true;
                } finally {
                    if ((i10 & 1) == 1) {
                        this.f6595t = Collections.unmodifiableList(this.f6595t);
                    }
                    if ((i10 & 2) == 2) {
                        this.f6596u = Collections.unmodifiableList(this.f6596u);
                    }
                    if ((i10 & 4) == 4) {
                        this.f6597v = Collections.unmodifiableList(this.f6597v);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f6593r = bVarW.f();
                    }
                    m();
                }
            } catch (ib.k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new ib.k(e11.getMessage()).i(this);
            }
        }
        if ((i10 & 1) == 1) {
            this.f6595t = Collections.unmodifiableList(this.f6595t);
        }
        if ((i10 & 2) == 2) {
            this.f6596u = Collections.unmodifiableList(this.f6596u);
        }
        if ((i10 & 4) == 4) {
            this.f6597v = Collections.unmodifiableList(this.f6597v);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6593r = bVarW.f();
        }
        m();
    }
}
