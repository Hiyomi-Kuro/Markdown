package bb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends ib.i { // ABI lowering: restore ib/q on emitted Lbb/x; metadata; do not ship raw.

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final x f6807u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static ib.r f6808v = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ib.d f6809q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f6810r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte f6811s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6812t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public x c(ib.e eVar, ib.g gVar) throws ib.k {
            return new x(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.b { // ABI lowering: restore ib/q on emitted builder metadata; do not ship raw.

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6813q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List f6814r = Collections.EMPTY_LIST;

        private b() {
            s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        private void r() {
            if ((this.f6813q & 1) != 1) {
                this.f6814r = new ArrayList(this.f6814r);
                this.f6813q |= 1;
            }
        }

        private void s() {
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public x build() {
            x xVarO = o();
            if (xVarO.d()) {
                return xVarO;
            }
            throw ib.a.AbstractC0213a.i(xVarO);
        }

        public x o() {
            x xVar = new x(this);
            if ((this.f6813q & 1) == 1) {
                this.f6814r = Collections.unmodifiableList(this.f6814r);
                this.f6813q &= -2;
            }
            xVar.f6810r = this.f6814r;
            return xVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }


        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b k(x xVar) {
            if (xVar == x.u()) {
                return this;
            }
            if (!xVar.f6810r.isEmpty()) {
                if (this.f6814r.isEmpty()) {
                    this.f6814r = xVar.f6810r;
                    this.f6813q &= -2;
                } else {
                    r();
                    this.f6814r.addAll(xVar.f6810r);
                }
            }
            l(j().h(xVar.f6809q));
            return this;
        }

        @Override // ib.i.b.k(ib.i) -- DEX bridge 187
        public ib.i.b k(ib.i iVar) {
            return k((bb.x) iVar);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // ib.p.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            Throwable __nativeProbeThrowable;
            x xVar = null;
            try {
                try {
                    x xVar2 = (x) x.f6808v.c(eVar, gVar);
                    if (xVar2 != null) {
                        k(xVar2);
                    }
                    return this;
                } catch (ib.k e10) {
                    x xVar3 = (x) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        xVar = xVar3;
                        if (xVar != null) {
                            k(xVar);
                        }
                        throw sneakyThrow(th);
                    }
                }
            } catch (Throwable th2) {
                __nativeProbeThrowable = th2;
                if (xVar != null) {
                    k(xVar);
                }
                throw sneakyThrow(__nativeProbeThrowable);
            }
        }
    }

    static {
        x xVar = new x(true);
        f6807u = xVar;
        xVar.x();
    }

    public static x u() {
        return f6807u;
    }

    private void x() {
        this.f6810r = Collections.EMPTY_LIST;
    }

    public static b y() {
        return b.q();
    }

    public static b z(x xVar) {
        return y().k(xVar);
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
        int i10 = this.f6812t;
        if (i10 != -1) {
            return i10;
        }
        int iR = 0;
        for (int i11 = 0; i11 < this.f6810r.size(); i11++) {
            iR += ib.f.r(1, (ib.p) this.f6810r.get(i11));
        }
        int size = iR + this.f6809q.size();
        this.f6812t = size;
        return size;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.f6811s;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f6811s = (byte) 1;
        return true;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        for (int i10 = 0; i10 < this.f6810r.size(); i10++) {
            fVar.c0(1, (ib.p) this.f6810r.get(i10));
        }
        fVar.h0(this.f6809q);
    }

    public int v() {
        return this.f6810r.size();
    }

    public List w() {
        return this.f6810r;
    }

    private x(ib.i.b bVar) {
        super(bVar);
        this.f6811s = (byte) -1;
        this.f6812t = -1;
        this.f6809q = bVar.j();
    }

    private x(boolean z10) {
        this.f6811s = (byte) -1;
        this.f6812t = -1;
        this.f6809q = ib.d.f12023p;
    }

    private x(ib.e eVar, ib.g gVar) throws ib.k {
        this.f6811s = (byte) -1;
        this.f6812t = -1;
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
                                if (!z11) {
                                    this.f6810r = new ArrayList();
                                    z11 = true;
                                }
                                this.f6810r.add(eVar.t(w.B, gVar));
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
                    this.f6810r = Collections.unmodifiableList(this.f6810r);
                }
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f6809q = bVarW.f();
                }
                m();
            }
        }
        if (z11) {
            this.f6810r = Collections.unmodifiableList(this.f6810r);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6809q = bVarW.f();
        }
        m();
    }
}
