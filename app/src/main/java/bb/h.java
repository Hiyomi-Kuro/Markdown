package bb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends ib.i.d implements ib.q {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final h x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static ib.r y = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ib.d r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int w;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        @Override
        public Object c(ib.e input, ib.g registry) throws ib.k { return j(input, registry); }

        public h j(ib.e eVar, ib.g gVar) throws ib.k {
            return new h(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    // ABI lowering: restore ib/q on h$b after source compilation.
    public static final class b extends ib.i.c {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private List u = Collections.EMPTY_LIST;

        private b() {
            w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        private static b u() {
            return new b();
        }

        static b q() {
            return u();
        }

        private void v() {
            if ((this.s & 2) != 2) {
                this.u = new ArrayList(this.u);
                this.s |= 2;
            }
        }

        private void w() {
        }


        public h r() {
            h hVarS = s();
            if (hVarS.d()) {
                return hVarS;
            }
            throw ib.a.AbstractC0213a.i(hVarS);
        }

        public h s() {
            h hVar = new h(this);
            int i10 = (this.s & 1) != 1 ? 0 : 1;
            hVar.t = this.t;
            if ((this.s & 2) == 2) {
                this.u = Collections.unmodifiableList(this.u);
                this.s &= -3;
            }
            hVar.u = this.u;
            hVar.s = i10;
            return hVar;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b t() {
            return u().x(s());
        }

        public b x(h hVar) {
            if (hVar == h.I()) {
                return this;
            }
            if (hVar.L()) {
                z(hVar.K());
            }
            if (!hVar.u.isEmpty()) {
                if (this.u.isEmpty()) {
                    this.u = hVar.u;
                    this.s &= -3;
                } else {
                    v();
                    this.u.addAll(hVar.u);
                }
            }
            p(hVar);
            l(j().h(hVar.r));
            return this;
        }

        @Override
        public ib.p build() { return r(); }

        @Override
        public Object clone() { return t(); }

        @Override
        public ib.i.b k(ib.i value) { return x((h) value); }

        @Override
        public ib.p.a h(ib.e input, ib.g registry) throws IOException {
            return y(input, registry);
        }

        public b y(ib.e input, ib.g registry) throws IOException {
            h partial = null;
            try {
                partial = (h) h.y.c(input, registry);
                return this;
            } catch (ib.k failure) {
                partial = (h) failure.a();
                throw failure;
            } finally {
                if (partial != null) x(partial);
            }
        }

        public b z(int i10) {
            this.s |= 1;
            this.t = i10;
            return this;
        }
    }

    static {
        h hVar = new h(true);
        x = hVar;
        hVar.M();
    }

    public static h I() {
        return x;
    }

    private void M() {
        this.t = 0;
        this.u = Collections.EMPTY_LIST;
    }

    public static b N() {
        return b.q();
    }

    public static b O(h hVar) {
        return N().x(hVar);
    }

    public bb.b F(int i10) {
        return (bb.b) this.u.get(i10);
    }

    public int G() {
        return this.u.size();
    }

    public List H() {
        return this.u;
    }

    
    public h J() {
        return x;
    }

    @Override
    public ib.p a() { return J(); }

    @Override
    public ib.p.a c() { return P(); }

    @Override
    public ib.p.a f() { return Q(); }

    public int K() {
        return this.t;
    }

    public boolean L() {
        return (this.s & 1) == 1;
    }

    
    public b P() {
        return N();
    }

    
    public b Q() {
        return O(this);
    }

    @Override // ib.p
    public int b() {
        int i10 = this.w;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.s & 1) == 1 ? ib.f.o(1, this.t) : 0;
        for (int i11 = 0; i11 < this.u.size(); i11++) {
            iO += ib.f.r(2, (ib.p) this.u.get(i11));
        }
        int iT = iO + t() + this.r.size();
        this.w = iT;
        return iT;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.v;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < G(); i10++) {
            if (!F(i10).d()) {
                this.v = (byte) 0;
                return false;
            }
        }
        if (s()) {
            this.v = (byte) 1;
            return true;
        }
        this.v = (byte) 0;
        return false;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        ib.i.d.a aVarY = y();
        if ((this.s & 1) == 1) {
            fVar.Z(1, this.t);
        }
        for (int i10 = 0; i10 < this.u.size(); i10++) {
            fVar.c0(2, (ib.p) this.u.get(i10));
        }
        aVarY.a(200, fVar);
        fVar.h0(this.r);
    }

    private h(ib.i.c cVar) {
        super(cVar);
        this.v = (byte) -1;
        this.w = -1;
        this.r = cVar.j();
    }

    h(ib.i.c value, bb.a marker) { this(value); }

    h(ib.e input, ib.g registry, bb.a marker) throws ib.k { this(input, registry); }

    static int A(h value, int field) { value.t = field; return field; }
    static List B(h value) { return value.u; }
    static List C(h value, List fields) { value.u = fields; return fields; }
    static int D(h value, int fields) { value.s = fields; return fields; }
    static ib.d E(h value) { return value.r; }

    private h(boolean z10) {
        this.v = (byte) -1;
        this.w = -1;
        this.r = ib.d.f12023p;
    }

    private h(ib.e eVar, ib.g gVar) throws ib.k {
        this.v = (byte) -1;
        this.w = -1;
        M();
        ib.d.b unknown = ib.d.w();
        ib.f writer = ib.f.I(unknown, 1);
        boolean mutableChildren = false;
        try {
            boolean done = false;
            while (!done) {
                int tag = eVar.J();
                switch (tag) {
                    case 0:
                        done = true;
                        break;
                    case 8:
                        this.s |= 1;
                        this.t = eVar.r();
                        break;
                    case 18:
                        if (!mutableChildren) {
                            this.u = new ArrayList();
                            mutableChildren = true;
                        }
                        this.u.add(eVar.t(bb.b.f6380x, gVar));
                        break;
                    default:
                        done = !p(eVar, writer, gVar, tag);
                }
            }
        } catch (ib.k failure) {
            throw failure.i(this);
        } catch (IOException failure) {
            throw new ib.k(failure.getMessage()).i(this);
        } finally {
            if (mutableChildren) this.u = Collections.unmodifiableList(this.u);
            try {
                writer.H();
            } catch (IOException ignored) {
                // Original constructor deliberately ignores flush IOException.
            } finally {
                this.r = unknown.f();
            }
            m();
        }
    }
}
