package bb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class u extends ib.i { // ABI lowering: restore ib/q on emitted Lbb/u; metadata; do not ship raw.

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final u f6750w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static ib.r f6751x = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ib.d f6752q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6753r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List f6754s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6755t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f6756u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6757v;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public u c(ib.e eVar, ib.g gVar) throws ib.k {
            return new u(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.b { // ABI lowering: restore ib/q on emitted builder metadata; do not ship raw.

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6758q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List f6759r = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6760s = -1;

        private b() {
            s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        private void r() {
            if ((this.f6758q & 1) != 1) {
                this.f6759r = new ArrayList(this.f6759r);
                this.f6758q |= 1;
            }
        }

        private void s() {
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public u build() {
            u uVarO = o();
            if (uVarO.d()) {
                return uVarO;
            }
            throw ib.a.AbstractC0213a.i(uVarO);
        }

        public u o() {
            u uVar = new u(this);
            int i10 = this.f6758q;
            if ((i10 & 1) == 1) {
                this.f6759r = Collections.unmodifiableList(this.f6759r);
                this.f6758q &= -2;
            }
            uVar.f6754s = this.f6759r;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            uVar.f6755t = this.f6760s;
            uVar.f6753r = i11;
            return uVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }


        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b k(u uVar) {
            if (uVar == u.w()) {
                return this;
            }
            if (!uVar.f6754s.isEmpty()) {
                if (this.f6759r.isEmpty()) {
                    this.f6759r = uVar.f6754s;
                    this.f6758q &= -2;
                } else {
                    r();
                    this.f6759r.addAll(uVar.f6754s);
                }
            }
            if (uVar.B()) {
                v(uVar.x());
            }
            l(j().h(uVar.f6752q));
            return this;
        }

        @Override // ib.i.b.k(ib.i) -- DEX bridge 196
        public ib.i.b k(ib.i iVar) {
            return k((bb.u) iVar);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // ib.p.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            Throwable __nativeProbeThrowable;
            u uVar = null;
            try {
                try {
                    u uVar2 = (u) u.f6751x.c(eVar, gVar);
                    if (uVar2 != null) {
                        k(uVar2);
                    }
                    return this;
                } catch (ib.k e10) {
                    u uVar3 = (u) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        uVar = uVar3;
                        if (uVar != null) {
                            k(uVar);
                        }
                        throw sneakyThrow(th);
                    }
                }
            } catch (Throwable th2) {
                __nativeProbeThrowable = th2;
                if (uVar != null) {
                    k(uVar);
                }
                throw sneakyThrow(__nativeProbeThrowable);
            }
        }

        public b v(int i10) {
            this.f6758q |= 2;
            this.f6760s = i10;
            return this;
        }
    }

    static {
        u uVar = new u(true);
        f6750w = uVar;
        uVar.C();
    }

    private void C() {
        this.f6754s = Collections.EMPTY_LIST;
        this.f6755t = -1;
    }

    public static b D() {
        return b.q();
    }

    public static b E(u uVar) {
        return D().k(uVar);
    }

    public static u w() {
        return f6750w;
    }

    public List A() {
        return this.f6754s;
    }

    public boolean B() {
        return (this.f6753r & 1) == 1;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public b c() {
        return D();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public b f() {
        return E(this);
    }

    @Override // ib.p
    public int b() {
        int i10 = this.f6757v;
        if (i10 != -1) {
            return i10;
        }
        int iO = 0;
        for (int i11 = 0; i11 < this.f6754s.size(); i11++) {
            iO += ib.f.r(1, (ib.p) this.f6754s.get(i11));
        }
        if ((this.f6753r & 1) == 1) {
            iO += ib.f.o(2, this.f6755t);
        }
        int size = iO + this.f6752q.size();
        this.f6757v = size;
        return size;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.f6756u;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < z(); i10++) {
            if (!y(i10).d()) {
                this.f6756u = (byte) 0;
                return false;
            }
        }
        this.f6756u = (byte) 1;
        return true;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        for (int i10 = 0; i10 < this.f6754s.size(); i10++) {
            fVar.c0(1, (ib.p) this.f6754s.get(i10));
        }
        if ((this.f6753r & 1) == 1) {
            fVar.Z(2, this.f6755t);
        }
        fVar.h0(this.f6752q);
    }

    public int x() {
        return this.f6755t;
    }

    public r y(int i10) {
        return (r) this.f6754s.get(i10);
    }

    public int z() {
        return this.f6754s.size();
    }

    private u(ib.i.b bVar) {
        super(bVar);
        this.f6756u = (byte) -1;
        this.f6757v = -1;
        this.f6752q = bVar.j();
    }

    private u(boolean z10) {
        this.f6756u = (byte) -1;
        this.f6757v = -1;
        this.f6752q = ib.d.f12023p;
    }

    private u(ib.e eVar, ib.g gVar) throws ib.k {
        this.f6756u = (byte) -1;
        this.f6757v = -1;
        C();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 10) {
                            if (!z11) {
                                this.f6754s = new ArrayList();
                                z11 = true;
                            }
                            this.f6754s.add(eVar.t(r.K, gVar));
                        } else if (iJ != 16) {
                            if (!p(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            this.f6753r |= 1;
                            this.f6755t = eVar.r();
                        }
                    }
                    z10 = true;
                } finally {
                    if (z11) {
                        this.f6754s = Collections.unmodifiableList(this.f6754s);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f6752q = bVarW.f();
                    }
                    m();
                }
            } catch (ib.k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new ib.k(e11.getMessage()).i(this);
            }
        }
        if (z11) {
            this.f6754s = Collections.unmodifiableList(this.f6754s);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6752q = bVarW.f();
        }
        m();
    }
}
