package bb;

import java.util.Spliterator;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends ib.i.d implements ib.q {
    private static final s F;
    public static ib.r G = new a();
    private List A;
    private List B;
    private List C;
    private byte D;
    private int E;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ib.d f6711r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6712s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6713t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6714u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f6715v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r f6716w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f6717x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private r f6718y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6719z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public s c(ib.e eVar, ib.g gVar) throws ib.k {
            return new s(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.c { // ABI lowering: restore ib/q on emitted builder metadata; do not ship raw.
        private List A;
        private List B;
        private List C;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6720s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f6721t = 6;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f6722u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private List f6723v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private r f6724w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f6725x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private r f6726y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f6727z;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f6723v = list;
            this.f6724w = r.X();
            this.f6726y = r.X();
            this.A = list;
            this.B = list;
            this.C = list;
            z();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b u() {
            return new b();
        }

        private void v() {
            if ((this.f6720s & Uuid.SIZE_BITS) != 128) {
                this.A = new ArrayList(this.A);
                this.f6720s |= Uuid.SIZE_BITS;
            }
        }

        private void w() {
            if ((this.f6720s & ConstantsKt.MINIMUM_BLOCK_SIZE) != 512) {
                this.C = new ArrayList(this.C);
                this.f6720s |= ConstantsKt.MINIMUM_BLOCK_SIZE;
            }
        }

        private void x() {
            if ((this.f6720s & 4) != 4) {
                this.f6723v = new ArrayList(this.f6723v);
                this.f6720s |= 4;
            }
        }

        private void y() {
            if ((this.f6720s & Spliterator.NONNULL) != 256) {
                this.B = new ArrayList(this.B);
                this.f6720s |= Spliterator.NONNULL;
            }
        }

        private void z() {
        }

        public b A(r rVar) {
            if ((this.f6720s & 32) != 32 || this.f6726y == r.X()) {
                this.f6726y = rVar;
            } else {
                this.f6726y = r.y0(this.f6726y).z(rVar).s();
            }
            this.f6720s |= 32;
            return this;
        }


        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b k(s sVar) {
            if (sVar == s.V()) {
                return this;
            }
            if (sVar.j0()) {
                F(sVar.Z());
            }
            if (sVar.k0()) {
                G(sVar.a0());
            }
            if (!sVar.f6715v.isEmpty()) {
                if (this.f6723v.isEmpty()) {
                    this.f6723v = sVar.f6715v;
                    this.f6720s &= -5;
                } else {
                    x();
                    this.f6723v.addAll(sVar.f6715v);
                }
            }
            if (sVar.l0()) {
                D(sVar.e0());
            }
            if (sVar.m0()) {
                H(sVar.f0());
            }
            if (sVar.h0()) {
                A(sVar.X());
            }
            if (sVar.i0()) {
                E(sVar.Y());
            }
            if (!sVar.A.isEmpty()) {
                if (this.A.isEmpty()) {
                    this.A = sVar.A;
                    this.f6720s &= -129;
                } else {
                    v();
                    this.A.addAll(sVar.A);
                }
            }
            if (!sVar.B.isEmpty()) {
                if (this.B.isEmpty()) {
                    this.B = sVar.B;
                    this.f6720s &= -257;
                } else {
                    y();
                    this.B.addAll(sVar.B);
                }
            }
            if (!sVar.C.isEmpty()) {
                if (this.C.isEmpty()) {
                    this.C = sVar.C;
                    this.f6720s &= -513;
                } else {
                    w();
                    this.C.addAll(sVar.C);
                }
            }
            p(sVar);
            l(j().h(sVar.f6711r));
            return this;
        }

        @Override // ib.i.b.k(ib.i) -- DEX bridge 1331
        public ib.i.b k(ib.i iVar) {
            return k((bb.s) iVar);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // ib.p.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            Throwable __nativeProbeThrowable;
            s sVar = null;
            try {
                try {
                    s sVar2 = (s) s.G.c(eVar, gVar);
                    if (sVar2 != null) {
                        k(sVar2);
                    }
                    return this;
                } catch (ib.k e10) {
                    s sVar3 = (s) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        sVar = sVar3;
                        if (sVar != null) {
                            k(sVar);
                        }
                        throw sneakyThrow(th);
                    }
                }
            } catch (Throwable th2) {
                __nativeProbeThrowable = th2;
                if (sVar != null) {
                    k(sVar);
                }
                throw sneakyThrow(__nativeProbeThrowable);
            }
        }

        public b D(r rVar) {
            if ((this.f6720s & 8) != 8 || this.f6724w == r.X()) {
                this.f6724w = rVar;
            } else {
                this.f6724w = r.y0(this.f6724w).z(rVar).s();
            }
            this.f6720s |= 8;
            return this;
        }

        public b E(int i10) {
            this.f6720s |= 64;
            this.f6727z = i10;
            return this;
        }

        public b F(int i10) {
            this.f6720s |= 1;
            this.f6721t = i10;
            return this;
        }

        public b G(int i10) {
            this.f6720s |= 2;
            this.f6722u = i10;
            return this;
        }

        public b H(int i10) {
            this.f6720s |= 16;
            this.f6725x = i10;
            return this;
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public s build() {
            s sVarS = s();
            if (sVarS.d()) {
                return sVarS;
            }
            throw ib.a.AbstractC0213a.i(sVarS);
        }

        public s s() {
            s sVar = new s(this);
            int i10 = this.f6720s;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            sVar.f6713t = this.f6721t;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            sVar.f6714u = this.f6722u;
            if ((this.f6720s & 4) == 4) {
                this.f6723v = Collections.unmodifiableList(this.f6723v);
                this.f6720s &= -5;
            }
            sVar.f6715v = this.f6723v;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            sVar.f6716w = this.f6724w;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            sVar.f6717x = this.f6725x;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            sVar.f6718y = this.f6726y;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            sVar.f6719z = this.f6727z;
            if ((this.f6720s & Uuid.SIZE_BITS) == 128) {
                this.A = Collections.unmodifiableList(this.A);
                this.f6720s &= -129;
            }
            sVar.A = this.A;
            if ((this.f6720s & Spliterator.NONNULL) == 256) {
                this.B = Collections.unmodifiableList(this.B);
                this.f6720s &= -257;
            }
            sVar.B = this.B;
            if ((this.f6720s & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
                this.C = Collections.unmodifiableList(this.C);
                this.f6720s &= -513;
            }
            sVar.C = this.C;
            sVar.f6712s = i11;
            return sVar;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return u().k(s());
        }
    }

    static {
        s sVar = new s(true);
        F = sVar;
        sVar.n0();
    }

    public static s V() {
        return F;
    }

    private void n0() {
        this.f6713t = 6;
        this.f6714u = 0;
        List list = Collections.EMPTY_LIST;
        this.f6715v = list;
        this.f6716w = r.X();
        this.f6717x = 0;
        this.f6718y = r.X();
        this.f6719z = 0;
        this.A = list;
        this.B = list;
        this.C = list;
    }

    public static b o0() {
        return b.u();
    }

    public static b p0(s sVar) {
        return o0().k(sVar);
    }

    public static s r0(InputStream inputStream, ib.g gVar) throws IOException {
        return (s) G.b(inputStream, gVar);
    }

    public bb.b Q(int i10) {
        return (bb.b) this.A.get(i10);
    }

    public int R() {
        return this.A.size();
    }

    public List S() {
        return this.A;
    }

    public d T(int i10) {
        return (d) this.C.get(i10);
    }

    public int U() {
        return this.C.size();
    }

    @Override // ib.q
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public s a() {
        return F;
    }

    public r X() {
        return this.f6718y;
    }

    public int Y() {
        return this.f6719z;
    }

    public int Z() {
        return this.f6713t;
    }

    public int a0() {
        return this.f6714u;
    }

    @Override // ib.p
    public int b() {
        int i10 = this.E;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f6712s & 1) == 1 ? ib.f.o(1, this.f6713t) : 0;
        if ((this.f6712s & 2) == 2) {
            iO += ib.f.o(2, this.f6714u);
        }
        for (int i11 = 0; i11 < this.f6715v.size(); i11++) {
            iO += ib.f.r(3, (ib.p) this.f6715v.get(i11));
        }
        if ((this.f6712s & 4) == 4) {
            iO += ib.f.r(4, this.f6716w);
        }
        if ((this.f6712s & 8) == 8) {
            iO += ib.f.o(5, this.f6717x);
        }
        if ((this.f6712s & 16) == 16) {
            iO += ib.f.r(6, this.f6718y);
        }
        if ((this.f6712s & 32) == 32) {
            iO += ib.f.o(7, this.f6719z);
        }
        for (int i12 = 0; i12 < this.A.size(); i12++) {
            iO += ib.f.r(8, (ib.p) this.A.get(i12));
        }
        int iP = 0;
        for (int i13 = 0; i13 < this.B.size(); i13++) {
            iP += ib.f.p(((Integer) this.B.get(i13)).intValue());
        }
        int size = iO + iP + (g0().size() * 2);
        for (int i14 = 0; i14 < this.C.size(); i14++) {
            size += ib.f.r(32, (ib.p) this.C.get(i14));
        }
        int iT = size + t() + this.f6711r.size();
        this.E = iT;
        return iT;
    }

    public t b0(int i10) {
        return (t) this.f6715v.get(i10);
    }

    public int c0() {
        return this.f6715v.size();
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.D;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!k0()) {
            this.D = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < c0(); i10++) {
            if (!b0(i10).d()) {
                this.D = (byte) 0;
                return false;
            }
        }
        if (l0() && !e0().d()) {
            this.D = (byte) 0;
            return false;
        }
        if (h0() && !X().d()) {
            this.D = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < R(); i11++) {
            if (!Q(i11).d()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < U(); i12++) {
            if (!T(i12).d()) {
                this.D = (byte) 0;
                return false;
            }
        }
        if (s()) {
            this.D = (byte) 1;
            return true;
        }
        this.D = (byte) 0;
        return false;
    }

    public List d0() {
        return this.f6715v;
    }

    public r e0() {
        return this.f6716w;
    }

    public int f0() {
        return this.f6717x;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        ib.i.d.a aVarY = y();
        if ((this.f6712s & 1) == 1) {
            fVar.Z(1, this.f6713t);
        }
        if ((this.f6712s & 2) == 2) {
            fVar.Z(2, this.f6714u);
        }
        for (int i10 = 0; i10 < this.f6715v.size(); i10++) {
            fVar.c0(3, (ib.p) this.f6715v.get(i10));
        }
        if ((this.f6712s & 4) == 4) {
            fVar.c0(4, this.f6716w);
        }
        if ((this.f6712s & 8) == 8) {
            fVar.Z(5, this.f6717x);
        }
        if ((this.f6712s & 16) == 16) {
            fVar.c0(6, this.f6718y);
        }
        if ((this.f6712s & 32) == 32) {
            fVar.Z(7, this.f6719z);
        }
        for (int i11 = 0; i11 < this.A.size(); i11++) {
            fVar.c0(8, (ib.p) this.A.get(i11));
        }
        for (int i12 = 0; i12 < this.B.size(); i12++) {
            fVar.Z(31, ((Integer) this.B.get(i12)).intValue());
        }
        for (int i13 = 0; i13 < this.C.size(); i13++) {
            fVar.c0(32, (ib.p) this.C.get(i13));
        }
        aVarY.a(200, fVar);
        fVar.h0(this.f6711r);
    }

    public List g0() {
        return this.B;
    }

    public boolean h0() {
        return (this.f6712s & 16) == 16;
    }

    public boolean i0() {
        return (this.f6712s & 32) == 32;
    }

    public boolean j0() {
        return (this.f6712s & 1) == 1;
    }

    public boolean k0() {
        return (this.f6712s & 2) == 2;
    }

    public boolean l0() {
        return (this.f6712s & 4) == 4;
    }

    public boolean m0() {
        return (this.f6712s & 8) == 8;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public b c() {
        return o0();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public b f() {
        return p0(this);
    }

    private s(ib.i.c cVar) {
        super(cVar);
        this.D = (byte) -1;
        this.E = -1;
        this.f6711r = cVar.j();
    }

    private s(boolean z10) {
        this.D = (byte) -1;
        this.E = -1;
        this.f6711r = ib.d.f12023p;
    }

    private s(ib.e eVar, ib.g gVar) throws ib.k {
        r.c cVarF;
        this.D = (byte) -1;
        this.E = -1;
        n0();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    switch (iJ) {
                        case 0:
                            break;
                        case 8:
                            this.f6712s |= 1;
                            this.f6713t = eVar.r();
                            continue;
                        case 16:
                            this.f6712s |= 2;
                            this.f6714u = eVar.r();
                            continue;
                        case 26:
                            if ((i10 & 4) != 4) {
                                this.f6715v = new ArrayList();
                                i10 |= 4;
                            }
                            this.f6715v.add(eVar.t(t.D, gVar));
                            continue;
                        case 34:
                            cVarF = (this.f6712s & 4) == 4 ? this.f6716w.A0() : null;
                            r rVar = (r) eVar.t(r.K, gVar);
                            this.f6716w = rVar;
                            if (cVarF != null) {
                                cVarF.k(rVar);
                                this.f6716w = cVarF.s();
                            }
                            this.f6712s |= 4;
                            continue;
                        case 40:
                            this.f6712s |= 8;
                            this.f6717x = eVar.r();
                            continue;
                        case 50:
                            cVarF = (this.f6712s & 16) == 16 ? this.f6718y.A0() : null;
                            r rVar2 = (r) eVar.t(r.K, gVar);
                            this.f6718y = rVar2;
                            if (cVarF != null) {
                                cVarF.k(rVar2);
                                this.f6718y = cVarF.s();
                            }
                            this.f6712s |= 16;
                            continue;
                        case 56:
                            this.f6712s |= 32;
                            this.f6719z = eVar.r();
                            continue;
                        case 66:
                            if ((i10 & Uuid.SIZE_BITS) != 128) {
                                this.A = new ArrayList();
                                i10 |= Uuid.SIZE_BITS;
                            }
                            this.A.add(eVar.t(bb.b.f6380x, gVar));
                            continue;
                        case 248:
                            if ((i10 & Spliterator.NONNULL) != 256) {
                                this.B = new ArrayList();
                                i10 |= Spliterator.NONNULL;
                            }
                            this.B.add(Integer.valueOf(eVar.r()));
                            continue;
                        case 250:
                            int i11 = eVar.i(eVar.z());
                            if ((i10 & Spliterator.NONNULL) != 256 && eVar.e() > 0) {
                                this.B = new ArrayList();
                                i10 |= Spliterator.NONNULL;
                            }
                            while (eVar.e() > 0) {
                                this.B.add(Integer.valueOf(eVar.r()));
                            }
                            eVar.h(i11);
                            continue;
                        case 258:
                            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 512) {
                                this.C = new ArrayList();
                                i10 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                            }
                            this.C.add(eVar.t(bb.d.f6460x, gVar));
                            continue;
                        default:
                            if (!p(eVar, fVarI, gVar, iJ)) {
                                break;
                            }
                            break;
                    }
                    z10 = true;
                } finally {
                    if ((i10 & 4) == 4) {
                        this.f6715v = Collections.unmodifiableList(this.f6715v);
                    }
                    if ((i10 & Uuid.SIZE_BITS) == 128) {
                        this.A = Collections.unmodifiableList(this.A);
                    }
                    if ((i10 & Spliterator.NONNULL) == 256) {
                        this.B = Collections.unmodifiableList(this.B);
                    }
                    if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
                        this.C = Collections.unmodifiableList(this.C);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f6711r = bVarW.f();
                    }
                    m();
                }
            } catch (ib.k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new ib.k(e11.getMessage()).i(this);
            }
        }
        if ((i10 & 4) == 4) {
            this.f6715v = Collections.unmodifiableList(this.f6715v);
        }
        if ((i10 & Uuid.SIZE_BITS) == 128) {
            this.A = Collections.unmodifiableList(this.A);
        }
        if ((i10 & Spliterator.NONNULL) == 256) {
            this.B = Collections.unmodifiableList(this.B);
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
            this.C = Collections.unmodifiableList(this.C);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6711r = bVarW.f();
        }
        m();
    }
}
