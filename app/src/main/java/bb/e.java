package bb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends ib.i.d implements ib.q {
    private static final e A;
    public static ib.r B = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ib.d f6470r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6471s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6472t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f6473u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f6474v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f6475w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f6476x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private byte f6477y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6478z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public e c(ib.e eVar, ib.g gVar) throws ib.k {
            return new e(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.c { // ABI lowering: restore ib/q on emitted builder metadata; do not ship raw.

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6479s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f6480t = 6;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private List f6481u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private List f6482v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private List f6483w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private List f6484x;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f6481u = list;
            this.f6482v = list;
            this.f6483w = list;
            this.f6484x = list;
            z();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b u() {
            return new b();
        }

        private void v() {
            if ((this.f6479s & 16) != 16) {
                this.f6484x = new ArrayList(this.f6484x);
                this.f6479s |= 16;
            }
        }

        private void w() {
            if ((this.f6479s & 8) != 8) {
                this.f6483w = new ArrayList(this.f6483w);
                this.f6479s |= 8;
            }
        }

        private void x() {
            if ((this.f6479s & 2) != 2) {
                this.f6481u = new ArrayList(this.f6481u);
                this.f6479s |= 2;
            }
        }

        private void y() {
            if ((this.f6479s & 4) != 4) {
                this.f6482v = new ArrayList(this.f6482v);
                this.f6479s |= 4;
            }
        }

        private void z() {
        }


        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public b k(e eVar) {
            if (eVar == e.Q()) {
                return this;
            }
            if (eVar.X()) {
                C(eVar.S());
            }
            if (!eVar.f6473u.isEmpty()) {
                if (this.f6481u.isEmpty()) {
                    this.f6481u = eVar.f6473u;
                    this.f6479s &= -3;
                } else {
                    x();
                    this.f6481u.addAll(eVar.f6473u);
                }
            }
            if (!eVar.f6474v.isEmpty()) {
                if (this.f6482v.isEmpty()) {
                    this.f6482v = eVar.f6474v;
                    this.f6479s &= -5;
                } else {
                    y();
                    this.f6482v.addAll(eVar.f6474v);
                }
            }
            if (!eVar.f6475w.isEmpty()) {
                if (this.f6483w.isEmpty()) {
                    this.f6483w = eVar.f6475w;
                    this.f6479s &= -9;
                } else {
                    w();
                    this.f6483w.addAll(eVar.f6475w);
                }
            }
            if (!eVar.f6476x.isEmpty()) {
                if (this.f6484x.isEmpty()) {
                    this.f6484x = eVar.f6476x;
                    this.f6479s &= -17;
                } else {
                    v();
                    this.f6484x.addAll(eVar.f6476x);
                }
            }
            p(eVar);
            l(j().h(eVar.f6470r));
            return this;
        }

        @Override // ib.i.b.k(ib.i) -- DEX bridge 917
        public ib.i.b k(ib.i iVar) {
            return k((bb.e) iVar);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // ib.p.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            Throwable __nativeProbeThrowable;
            e eVar2 = null;
            try {
                try {
                    e eVar3 = (e) e.B.c(eVar, gVar);
                    if (eVar3 != null) {
                        k(eVar3);
                    }
                    return this;
                } catch (ib.k e10) {
                    e eVar4 = (e) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        eVar2 = eVar4;
                        if (eVar2 != null) {
                            k(eVar2);
                        }
                        throw sneakyThrow(th);
                    }
                }
            } catch (Throwable th2) {
                __nativeProbeThrowable = th2;
                if (eVar2 != null) {
                    k(eVar2);
                }
                throw sneakyThrow(__nativeProbeThrowable);
            }
        }

        public b C(int i10) {
            this.f6479s |= 1;
            this.f6480t = i10;
            return this;
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public e build() {
            e eVarS = s();
            if (eVarS.d()) {
                return eVarS;
            }
            throw ib.a.AbstractC0213a.i(eVarS);
        }

        public e s() {
            e eVar = new e(this);
            int i10 = (this.f6479s & 1) != 1 ? 0 : 1;
            eVar.f6472t = this.f6480t;
            if ((this.f6479s & 2) == 2) {
                this.f6481u = Collections.unmodifiableList(this.f6481u);
                this.f6479s &= -3;
            }
            eVar.f6473u = this.f6481u;
            if ((this.f6479s & 4) == 4) {
                this.f6482v = Collections.unmodifiableList(this.f6482v);
                this.f6479s &= -5;
            }
            eVar.f6474v = this.f6482v;
            if ((this.f6479s & 8) == 8) {
                this.f6483w = Collections.unmodifiableList(this.f6483w);
                this.f6479s &= -9;
            }
            eVar.f6475w = this.f6483w;
            if ((this.f6479s & 16) == 16) {
                this.f6484x = Collections.unmodifiableList(this.f6484x);
                this.f6479s &= -17;
            }
            eVar.f6476x = this.f6484x;
            eVar.f6471s = i10;
            return eVar;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return u().k(s());
        }
    }

    static {
        e eVar = new e(true);
        A = eVar;
        eVar.Y();
    }

    public static e Q() {
        return A;
    }

    private void Y() {
        this.f6472t = 6;
        List list = Collections.EMPTY_LIST;
        this.f6473u = list;
        this.f6474v = list;
        this.f6475w = list;
        this.f6476x = list;
    }

    public static b Z() {
        return b.u();
    }

    public static b a0(e eVar) {
        return Z().k(eVar);
    }

    public bb.b L(int i10) {
        return (bb.b) this.f6476x.get(i10);
    }

    public int M() {
        return this.f6476x.size();
    }

    public List N() {
        return this.f6476x;
    }

    public d O(int i10) {
        return (d) this.f6475w.get(i10);
    }

    public int P() {
        return this.f6475w.size();
    }

    @Override // ib.q
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public e a() {
        return A;
    }

    public int S() {
        return this.f6472t;
    }

    public v T(int i10) {
        return (v) this.f6473u.get(i10);
    }

    public int U() {
        return this.f6473u.size();
    }

    public List V() {
        return this.f6473u;
    }

    public List W() {
        return this.f6474v;
    }

    public boolean X() {
        return (this.f6471s & 1) == 1;
    }

    @Override // ib.p
    public int b() {
        int i10 = this.f6478z;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f6471s & 1) == 1 ? ib.f.o(1, this.f6472t) : 0;
        for (int i11 = 0; i11 < this.f6473u.size(); i11++) {
            iO += ib.f.r(2, (ib.p) this.f6473u.get(i11));
        }
        for (int i12 = 0; i12 < this.f6476x.size(); i12++) {
            iO += ib.f.r(3, (ib.p) this.f6476x.get(i12));
        }
        int iP = 0;
        for (int i13 = 0; i13 < this.f6474v.size(); i13++) {
            iP += ib.f.p(((Integer) this.f6474v.get(i13)).intValue());
        }
        int size = iO + iP + (W().size() * 2);
        for (int i14 = 0; i14 < this.f6475w.size(); i14++) {
            size += ib.f.r(32, (ib.p) this.f6475w.get(i14));
        }
        int iT = size + t() + this.f6470r.size();
        this.f6478z = iT;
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
        byte b10 = this.f6477y;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < U(); i10++) {
            if (!T(i10).d()) {
                this.f6477y = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < P(); i11++) {
            if (!O(i11).d()) {
                this.f6477y = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < M(); i12++) {
            if (!L(i12).d()) {
                this.f6477y = (byte) 0;
                return false;
            }
        }
        if (s()) {
            this.f6477y = (byte) 1;
            return true;
        }
        this.f6477y = (byte) 0;
        return false;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        ib.i.d.a aVarY = y();
        if ((this.f6471s & 1) == 1) {
            fVar.Z(1, this.f6472t);
        }
        for (int i10 = 0; i10 < this.f6473u.size(); i10++) {
            fVar.c0(2, (ib.p) this.f6473u.get(i10));
        }
        for (int i11 = 0; i11 < this.f6476x.size(); i11++) {
            fVar.c0(3, (ib.p) this.f6476x.get(i11));
        }
        for (int i12 = 0; i12 < this.f6474v.size(); i12++) {
            fVar.Z(31, ((Integer) this.f6474v.get(i12)).intValue());
        }
        for (int i13 = 0; i13 < this.f6475w.size(); i13++) {
            fVar.c0(32, (ib.p) this.f6475w.get(i13));
        }
        aVarY.a(19000, fVar);
        fVar.h0(this.f6470r);
    }

    private e(ib.i.c cVar) {
        super(cVar);
        this.f6477y = (byte) -1;
        this.f6478z = -1;
        this.f6470r = cVar.j();
    }

    private e(boolean z10) {
        this.f6477y = (byte) -1;
        this.f6478z = -1;
        this.f6470r = ib.d.f12023p;
    }

    private e(ib.e eVar, ib.g gVar) throws ib.k {
        this.f6477y = (byte) -1;
        this.f6478z = -1;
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
                            this.f6471s |= 1;
                            this.f6472t = eVar.r();
                        } else if (iJ == 18) {
                            if ((i10 & 2) != 2) {
                                this.f6473u = new ArrayList();
                                i10 |= 2;
                            }
                            this.f6473u.add(eVar.t(v.E, gVar));
                        } else if (iJ == 26) {
                            if ((i10 & 16) != 16) {
                                this.f6476x = new ArrayList();
                                i10 |= 16;
                            }
                            this.f6476x.add(eVar.t(bb.b.f6380x, gVar));
                        } else if (iJ == 248) {
                            if ((i10 & 4) != 4) {
                                this.f6474v = new ArrayList();
                                i10 |= 4;
                            }
                            this.f6474v.add(Integer.valueOf(eVar.r()));
                        } else if (iJ == 250) {
                            int i11 = eVar.i(eVar.z());
                            if ((i10 & 4) != 4 && eVar.e() > 0) {
                                this.f6474v = new ArrayList();
                                i10 |= 4;
                            }
                            while (eVar.e() > 0) {
                                this.f6474v.add(Integer.valueOf(eVar.r()));
                            }
                            eVar.h(i11);
                        } else if (iJ != 258) {
                            if (!p(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            if ((i10 & 8) != 8) {
                                this.f6475w = new ArrayList();
                                i10 |= 8;
                            }
                            this.f6475w.add(eVar.t(bb.d.f6460x, gVar));
                        }
                    }
                    z10 = true;
                } catch (ib.k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new ib.k(e11.getMessage()).i(this);
                }
            } finally {
                if ((i10 & 2) == 2) {
                    this.f6473u = Collections.unmodifiableList(this.f6473u);
                }
                if ((i10 & 16) == 16) {
                    this.f6476x = Collections.unmodifiableList(this.f6476x);
                }
                if ((i10 & 4) == 4) {
                    this.f6474v = Collections.unmodifiableList(this.f6474v);
                }
                if ((i10 & 8) == 8) {
                    this.f6475w = Collections.unmodifiableList(this.f6475w);
                }
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f6470r = bVarW.f();
                }
                m();
            }
        }
        if ((i10 & 2) == 2) {
            this.f6473u = Collections.unmodifiableList(this.f6473u);
        }
        if ((i10 & 16) == 16) {
            this.f6476x = Collections.unmodifiableList(this.f6476x);
        }
        if ((i10 & 4) == 4) {
            this.f6474v = Collections.unmodifiableList(this.f6474v);
        }
        if ((i10 & 8) == 8) {
            this.f6475w = Collections.unmodifiableList(this.f6475w);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6470r = bVarW.f();
        }
        m();
    }
}
