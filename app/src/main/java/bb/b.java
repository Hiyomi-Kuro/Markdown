package bb;

import java.util.Spliterator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends ib.i { // ABI lowering: restore ib/q in emitted class metadata.

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final bb.b f6379w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static ib.r f6380x = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ib.d f6381q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6382r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6383s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f6384t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f6385u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6386v;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public bb.b c(ib.e eVar, ib.g gVar) throws IOException, ib.k {
            return new bb.b(eVar, gVar);
        }
    }

    /* JADX INFO: renamed from: bb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0104b extends ib.i { // ABI lowering: restore ib/q in emitted class metadata.

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final C0104b f6387w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static ib.r f6388x = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ib.d f6389q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f6390r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6391s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private bb.b.C0104b.c f6392t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private byte f6393u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f6394v;

        /* JADX INFO: renamed from: bb.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a extends ib.b {
            a() {
            }

            @Override // ib.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public C0104b c(ib.e eVar, ib.g gVar) throws IOException, ib.k {
                return new C0104b(eVar, gVar);
            }
        }

        /* JADX INFO: renamed from: bb.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0105b extends ib.i.b { // ABI lowering: restore ib/q in emitted class metadata.

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private int f6395q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f6396r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private bb.b.C0104b.c f6397s = bb.b.C0104b.c.L();

            private C0105b() {
                r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static C0105b q() {
                return new C0105b();
            }

            static C0105b m() { return q(); }

            private void r() {
            }

            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public C0104b n() {
                C0104b c0104bO = o();
                if (c0104bO.d()) {
                    return c0104bO;
                }
                throw ib.a.AbstractC0213a.i(c0104bO);
            }

            public C0104b o() {
                C0104b c0104b = new C0104b(this);
                int i10 = this.f6395q;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                c0104b.f6391s = this.f6396r;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                c0104b.f6392t = this.f6397s;
                c0104b.f6390r = i11;
                return c0104b;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public C0105b p() {
                return q().s(o());
            }

            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public C0105b s(C0104b c0104b) {
                if (c0104b == C0104b.v()) {
                    return this;
                }
                if (c0104b.y()) {
                    v(c0104b.w());
                }
                if (c0104b.z()) {
                    u(c0104b.x());
                }
                l(j().h(c0104b.f6389q));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C0105b t(ib.e eVar, ib.g gVar) throws IOException, ib.k {
                bb.b.C0104b partial = null;
                try {
                    partial = (bb.b.C0104b) bb.b.C0104b.f6388x.c(eVar, gVar);
                } catch (ib.k exception) {
                    partial = (bb.b.C0104b) exception.a();
                    throw exception;
                } finally {
                    if (partial != null) {
                        s(partial);
                    }
                }
                return this;
            }

            public C0105b u(bb.b.C0104b.c cVar) {
                if ((this.f6395q & 2) != 2 || this.f6397s == bb.b.C0104b.c.L()) {
                    this.f6397s = cVar;
                } else {
                    this.f6397s = bb.b.C0104b.c.f0(this.f6397s).u(cVar).o();
                }
                this.f6395q |= 2;
                return this;
            }

            public C0105b v(int i10) {
                this.f6395q |= 1;
                this.f6396r = i10;
                return this;
            }
        
            @Override
            public ib.p build() {
                return n();
            }

            @Override
            public Object clone() {
                return p();
            }

            @Override
            public ib.p.a h(ib.e eVar, ib.g gVar) throws java.io.IOException {
                return t(eVar, gVar);
            }

            @Override
            public ib.i.b k(ib.i message) {
                return s((bb.b.C0104b) message);
            }
}

        static {
            C0104b c0104b = new C0104b(true);
            f6387w = c0104b;
            c0104b.A();
        }

        private void A() {
            this.f6391s = 0;
            this.f6392t = bb.b.C0104b.c.L();
        }

        static int r(C0104b value, int fields) { value.f6391s = fields; return fields; }
        static bb.b.C0104b.c s(C0104b value, bb.b.C0104b.c field) { value.f6392t = field; return field; }
        static int t(C0104b value, int fields) { value.f6390r = fields; return fields; }
        static ib.d u(C0104b value) { return value.f6389q; }

        public static C0105b B() {
            return C0105b.q();
        }

        public static C0105b C(C0104b c0104b) {
            return B().s(c0104b);
        }

        public static C0104b v() {
            return f6387w;
        }

        @Override // ib.p
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public C0105b c() {
            return B();
        }

        @Override // ib.p
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public C0105b f() {
            return C(this);
        }

        @Override // ib.p
        public int b() {
            int i10 = this.f6394v;
            if (i10 != -1) {
                return i10;
            }
            int iO = (this.f6390r & 1) == 1 ? ib.f.o(1, this.f6391s) : 0;
            if ((this.f6390r & 2) == 2) {
                iO += ib.f.r(2, this.f6392t);
            }
            int size = iO + this.f6389q.size();
            this.f6394v = size;
            return size;
        }

        @Override // ib.q
        public final boolean d() {
            byte b10 = this.f6393u;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!y()) {
                this.f6393u = (byte) 0;
                return false;
            }
            if (!z()) {
                this.f6393u = (byte) 0;
                return false;
            }
            if (x().d()) {
                this.f6393u = (byte) 1;
                return true;
            }
            this.f6393u = (byte) 0;
            return false;
        }

        @Override // ib.p
        public void g(ib.f fVar) throws IOException {
            b();
            if ((this.f6390r & 1) == 1) {
                fVar.Z(1, this.f6391s);
            }
            if ((this.f6390r & 2) == 2) {
                fVar.c0(2, this.f6392t);
            }
            fVar.h0(this.f6389q);
        }

        public int w() {
            return this.f6391s;
        }

        public bb.b.C0104b.c x() {
            return this.f6392t;
        }

        public boolean y() {
            return (this.f6390r & 1) == 1;
        }

        public boolean z() {
            return (this.f6390r & 2) == 2;
        }

        /* JADX INFO: renamed from: bb.b$b$c */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class c extends ib.i { // ABI lowering: restore ib/q in emitted class metadata.
            private static final bb.b.C0104b.c F;
            public static ib.r G = new a();
            private List A;
            private int B;
            private int C;
            private byte D;
            private int E;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final ib.d f6398q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f6399r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private EnumC0107c f6400s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private long f6401t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private float f6402u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private double f6403v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private int f6404w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private int f6405x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private int f6406y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            private bb.b f6407z;

            /* JADX INFO: renamed from: bb.b$b$c$a */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static class a extends ib.b {
                a() {
                }

                @Override // ib.r
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public bb.b.C0104b.c c(ib.e eVar, ib.g gVar) throws IOException, ib.k {
                    return new bb.b.C0104b.c(eVar, gVar);
                }
            }

            /* JADX INFO: renamed from: bb.b$b$c$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public static final class C0106b extends ib.i.b { // ABI lowering: restore ib/q in emitted class metadata.
                private int A;
                private int B;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                private int f6408q;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                private long f6410s;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                private float f6411t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                private double f6412u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                private int f6413v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                private int f6414w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                private int f6415x;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                private EnumC0107c f6409r = EnumC0107c.BYTE;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                private bb.b f6416y = bb.b.z();

                /* JADX INFO: renamed from: z, reason: collision with root package name */
                private List f6417z = Collections.EMPTY_LIST;

                private C0106b() {
                    s();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static C0106b q() {
                    return new C0106b();
                }

                static C0106b m() { return q(); }

                private void r() {
                    if ((this.f6408q & Spliterator.NONNULL) != 256) {
                        this.f6417z = new ArrayList(this.f6417z);
                        this.f6408q |= Spliterator.NONNULL;
                    }
                }

                private void s() {
                }

                public C0106b A(int i10) {
                    this.f6408q |= Spliterator.IMMUTABLE;
                    this.B = i10;
                    return this;
                }

                public C0106b B(float f10) {
                    this.f6408q |= 4;
                    this.f6411t = f10;
                    return this;
                }

                public C0106b C(long j10) {
                    this.f6408q |= 2;
                    this.f6410s = j10;
                    return this;
                }

                public C0106b D(int i10) {
                    this.f6408q |= 16;
                    this.f6413v = i10;
                    return this;
                }

                public C0106b E(EnumC0107c enumC0107c) {
                    enumC0107c.getClass();
                    this.f6408q |= 1;
                    this.f6409r = enumC0107c;
                    return this;
                }

                /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
                public bb.b.C0104b.c n() {
                    bb.b.C0104b.c cVarO = o();
                    if (cVarO.d()) {
                        return cVarO;
                    }
                    throw ib.a.AbstractC0213a.i(cVarO);
                }

                public bb.b.C0104b.c o() {
                    bb.b.C0104b.c cVar = new bb.b.C0104b.c(this);
                    int i10 = this.f6408q;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f6400s = this.f6409r;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f6401t = this.f6410s;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f6402u = this.f6411t;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f6403v = this.f6412u;
                    if ((i10 & 16) == 16) {
                        i11 |= 16;
                    }
                    cVar.f6404w = this.f6413v;
                    if ((i10 & 32) == 32) {
                        i11 |= 32;
                    }
                    cVar.f6405x = this.f6414w;
                    if ((i10 & 64) == 64) {
                        i11 |= 64;
                    }
                    cVar.f6406y = this.f6415x;
                    if ((i10 & Uuid.SIZE_BITS) == 128) {
                        i11 |= Uuid.SIZE_BITS;
                    }
                    cVar.f6407z = this.f6416y;
                    if ((this.f6408q & Spliterator.NONNULL) == 256) {
                        this.f6417z = Collections.unmodifiableList(this.f6417z);
                        this.f6408q &= -257;
                    }
                    cVar.A = this.f6417z;
                    if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
                        i11 |= Spliterator.NONNULL;
                    }
                    cVar.B = this.A;
                    if ((i10 & Spliterator.IMMUTABLE) == 1024) {
                        i11 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                    }
                    cVar.C = this.B;
                    cVar.f6399r = i11;
                    return cVar;
                }

                /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
                public C0106b p() {
                    return q().u(o());
                }

                public C0106b t(bb.b bVar) {
                    if ((this.f6408q & Uuid.SIZE_BITS) != 128 || this.f6416y == bb.b.z()) {
                        this.f6416y = bVar;
                    } else {
                        this.f6416y = bb.b.E(this.f6416y).t(bVar).o();
                    }
                    this.f6408q |= Uuid.SIZE_BITS;
                    return this;
                }

                /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
                public C0106b u(bb.b.C0104b.c cVar) {
                    if (cVar == bb.b.C0104b.c.L()) {
                        return this;
                    }
                    if (cVar.c0()) {
                        E(cVar.S());
                    }
                    if (cVar.a0()) {
                        C(cVar.Q());
                    }
                    if (cVar.Z()) {
                        B(cVar.P());
                    }
                    if (cVar.W()) {
                        y(cVar.M());
                    }
                    if (cVar.b0()) {
                        D(cVar.R());
                    }
                    if (cVar.V()) {
                        x(cVar.K());
                    }
                    if (cVar.X()) {
                        z(cVar.N());
                    }
                    if (cVar.T()) {
                        t(cVar.F());
                    }
                    if (!cVar.A.isEmpty()) {
                        if (this.f6417z.isEmpty()) {
                            this.f6417z = cVar.A;
                            this.f6408q &= -257;
                        } else {
                            r();
                            this.f6417z.addAll(cVar.A);
                        }
                    }
                    if (cVar.U()) {
                        w(cVar.G());
                    }
                    if (cVar.Y()) {
                        A(cVar.O());
                    }
                    l(j().h(cVar.f6398q));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
                public C0106b v(ib.e eVar, ib.g gVar) throws IOException, ib.k {
                    bb.b.C0104b.c partial = null;
                    try {
                        partial = (bb.b.C0104b.c) bb.b.C0104b.c.G.c(eVar, gVar);
                    } catch (ib.k exception) {
                        partial = (bb.b.C0104b.c) exception.a();
                        throw exception;
                    } finally {
                        if (partial != null) {
                            u(partial);
                        }
                    }
                    return this;
                }

                public C0106b w(int i10) {
                    this.f6408q |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                    this.A = i10;
                    return this;
                }

                public C0106b x(int i10) {
                    this.f6408q |= 32;
                    this.f6414w = i10;
                    return this;
                }

                public C0106b y(double d10) {
                    this.f6408q |= 8;
                    this.f6412u = d10;
                    return this;
                }

                public C0106b z(int i10) {
                    this.f6408q |= 64;
                    this.f6415x = i10;
                    return this;
                }
            
                @Override
                public ib.p build() {
                    return n();
                }

                @Override
                public Object clone() {
                    return p();
                }

                @Override
                public ib.p.a h(ib.e eVar, ib.g gVar) throws java.io.IOException {
                    return v(eVar, gVar);
                }

                @Override
                public ib.i.b k(ib.i message) {
                    return u((bb.b.C0104b.c) message);
                }
}

            /* JADX INFO: renamed from: bb.b$b$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public enum EnumC0107c implements ib.j.a {
                BYTE(0, 0),
                CHAR(1, 1),
                SHORT(2, 2),
                INT(3, 3),
                LONG(4, 4),
                FLOAT(5, 5),
                DOUBLE(6, 6),
                BOOLEAN(7, 7),
                STRING(8, 8),
                CLASS(9, 9),
                ENUM(10, 10),
                ANNOTATION(11, 11),
                ARRAY(12, 12);

                private static ib.j.b D = new a();

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                private final int f6428p;

                /* JADX INFO: renamed from: bb.b$b$c$c$a */
                /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
                static class a implements ib.j.b {
                    a() {
                    }

                    @Override // ib.j.b
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public EnumC0107c a(int i10) {
                        return EnumC0107c.a(i10);
                    }
                }

                EnumC0107c(int i10, int i11) {
                    this.f6428p = i11;
                }

                public static EnumC0107c a(int i10) {
                    switch (i10) {
                        case 0:
                            return BYTE;
                        case 1:
                            return CHAR;
                        case 2:
                            return SHORT;
                        case 3:
                            return INT;
                        case 4:
                            return LONG;
                        case 5:
                            return FLOAT;
                        case 6:
                            return DOUBLE;
                        case 7:
                            return BOOLEAN;
                        case 8:
                            return STRING;
                        case 9:
                            return CLASS;
                        case 10:
                            return ENUM;
                        case 11:
                            return ANNOTATION;
                        case 12:
                            return ARRAY;
                        default:
                            return null;
                    }
                }

                @Override // ib.j.a
                public final int b() {
                    return this.f6428p;
                }
            }

            static {
                bb.b.C0104b.c cVar = new bb.b.C0104b.c(true);
                F = cVar;
                cVar.d0();
            }

            public static bb.b.C0104b.c L() {
                return F;
            }

            private void d0() {
                this.f6400s = EnumC0107c.BYTE;
                this.f6401t = 0L;
                this.f6402u = 0.0f;
                this.f6403v = 0.0d;
                this.f6404w = 0;
                this.f6405x = 0;
                this.f6406y = 0;
                this.f6407z = bb.b.z();
                this.A = Collections.EMPTY_LIST;
                this.B = 0;
                this.C = 0;
            }

            public static C0106b e0() {
                return C0106b.q();
            }

            public static C0106b f0(bb.b.C0104b.c cVar) {
                return e0().u(cVar);
            }

            public bb.b F() {
                return this.f6407z;
            }

            public int G() {
                return this.B;
            }

            public bb.b.C0104b.c H(int i10) {
                return (bb.b.C0104b.c) this.A.get(i10);
            }

            public int I() {
                return this.A.size();
            }

            public List J() {
                return this.A;
            }

            public int K() {
                return this.f6405x;
            }

            public double M() {
                return this.f6403v;
            }

            public int N() {
                return this.f6406y;
            }

            public int O() {
                return this.C;
            }

            public float P() {
                return this.f6402u;
            }

            public long Q() {
                return this.f6401t;
            }

            public int R() {
                return this.f6404w;
            }

            public EnumC0107c S() {
                return this.f6400s;
            }

            public boolean T() {
                return (this.f6399r & Uuid.SIZE_BITS) == 128;
            }

            public boolean U() {
                return (this.f6399r & Spliterator.NONNULL) == 256;
            }

            public boolean V() {
                return (this.f6399r & 32) == 32;
            }

            public boolean W() {
                return (this.f6399r & 8) == 8;
            }

            public boolean X() {
                return (this.f6399r & 64) == 64;
            }

            public boolean Y() {
                return (this.f6399r & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512;
            }

            public boolean Z() {
                return (this.f6399r & 4) == 4;
            }

            public boolean a0() {
                return (this.f6399r & 2) == 2;
            }

            @Override // ib.p
            public int b() {
                int i10 = this.E;
                if (i10 != -1) {
                    return i10;
                }
                int iH = (this.f6399r & 1) == 1 ? ib.f.h(1, this.f6400s.b()) : 0;
                if ((this.f6399r & 2) == 2) {
                    iH += ib.f.z(2, this.f6401t);
                }
                if ((this.f6399r & 4) == 4) {
                    iH += ib.f.l(3, this.f6402u);
                }
                if ((this.f6399r & 8) == 8) {
                    iH += ib.f.f(4, this.f6403v);
                }
                if ((this.f6399r & 16) == 16) {
                    iH += ib.f.o(5, this.f6404w);
                }
                if ((this.f6399r & 32) == 32) {
                    iH += ib.f.o(6, this.f6405x);
                }
                if ((this.f6399r & 64) == 64) {
                    iH += ib.f.o(7, this.f6406y);
                }
                if ((this.f6399r & Uuid.SIZE_BITS) == 128) {
                    iH += ib.f.r(8, this.f6407z);
                }
                for (int i11 = 0; i11 < this.A.size(); i11++) {
                    iH += ib.f.r(9, (ib.p) this.A.get(i11));
                }
                if ((this.f6399r & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
                    iH += ib.f.o(10, this.C);
                }
                if ((this.f6399r & Spliterator.NONNULL) == 256) {
                    iH += ib.f.o(11, this.B);
                }
                int size = iH + this.f6398q.size();
                this.E = size;
                return size;
            }

            public boolean b0() {
                return (this.f6399r & 16) == 16;
            }

            public boolean c0() {
                return (this.f6399r & 1) == 1;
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
                if (T() && !F().d()) {
                    this.D = (byte) 0;
                    return false;
                }
                for (int i10 = 0; i10 < I(); i10++) {
                    if (!H(i10).d()) {
                        this.D = (byte) 0;
                        return false;
                    }
                }
                this.D = (byte) 1;
                return true;
            }

            @Override // ib.p
            public void g(ib.f fVar) throws IOException {
                b();
                if ((this.f6399r & 1) == 1) {
                    fVar.R(1, this.f6400s.b());
                }
                if ((this.f6399r & 2) == 2) {
                    fVar.s0(2, this.f6401t);
                }
                if ((this.f6399r & 4) == 4) {
                    fVar.V(3, this.f6402u);
                }
                if ((this.f6399r & 8) == 8) {
                    fVar.P(4, this.f6403v);
                }
                if ((this.f6399r & 16) == 16) {
                    fVar.Z(5, this.f6404w);
                }
                if ((this.f6399r & 32) == 32) {
                    fVar.Z(6, this.f6405x);
                }
                if ((this.f6399r & 64) == 64) {
                    fVar.Z(7, this.f6406y);
                }
                if ((this.f6399r & Uuid.SIZE_BITS) == 128) {
                    fVar.c0(8, this.f6407z);
                }
                for (int i10 = 0; i10 < this.A.size(); i10++) {
                    fVar.c0(9, (ib.p) this.A.get(i10));
                }
                if ((this.f6399r & ConstantsKt.MINIMUM_BLOCK_SIZE) == 512) {
                    fVar.Z(10, this.C);
                }
                if ((this.f6399r & Spliterator.NONNULL) == 256) {
                    fVar.Z(11, this.B);
                }
                fVar.h0(this.f6398q);
            }

            @Override
            public ib.p.a c() {
                return g0();
            }

            public C0106b g0() {
                return e0();
            }

            @Override
            public ib.p.a f() {
                return h0();
            }

            public C0106b h0() {
                return f0(this);
            }

            static List A(C0104b.c value, List fields) { value.A = fields; return fields; }
            static int B(C0104b.c value, int fields) { value.B = fields; return fields; }
            static int C(C0104b.c value, int fields) { value.C = fields; return fields; }
            static int D(C0104b.c value, int fields) { value.f6399r = fields; return fields; }
            static ib.d E(C0104b.c value) { return value.f6398q; }
            static EnumC0107c r(C0104b.c value, EnumC0107c field) { value.f6400s = field; return field; }
            static long s(C0104b.c value, long field) { value.f6401t = field; return field; }
            static float t(C0104b.c value, float field) { value.f6402u = field; return field; }
            static double u(C0104b.c value, double field) { value.f6403v = field; return field; }
            static int v(C0104b.c value, int field) { value.f6404w = field; return field; }
            static int w(C0104b.c value, int field) { value.f6405x = field; return field; }
            static int x(C0104b.c value, int field) { value.f6406y = field; return field; }
            static bb.b y(C0104b.c value, bb.b field) { value.f6407z = field; return field; }
            static List z(C0104b.c value) { return value.A; }

            c(ib.i.b value, bb.a marker) { this(value); }
            c(ib.e input, ib.g registry, bb.a marker) throws IOException, ib.k { this(input, registry); }

            private c(ib.i.b bVar) {
                super(bVar);
                this.D = (byte) -1;
                this.E = -1;
                this.f6398q = bVar.j();
            }

            private c(boolean z10) {
                this.D = (byte) -1;
                this.E = -1;
                this.f6398q = ib.d.f12023p;
            }

            private c(ib.e eVar, ib.g gVar) throws IOException, ib.k {
                this.D = (byte) -1;
                this.E = -1;
                d0();
                ib.d.b bVarW = ib.d.w();
                ib.f fVarI = ib.f.I(bVarW, 1);
                boolean z10 = false;
                char c10 = 0;
                while (!z10) {
                    try {
                        try {
                            try {
                                int iJ = eVar.J();
                                switch (iJ) {
                                    case 0:
                                        break;
                                    case 8:
                                        int iM = eVar.m();
                                        EnumC0107c enumC0107cA = EnumC0107c.a(iM);
                                        if (enumC0107cA == null) {
                                            fVarI.n0(iJ);
                                            fVarI.n0(iM);
                                        } else {
                                            this.f6399r |= 1;
                                            this.f6400s = enumC0107cA;
                                            continue;
                                        }
                                        break;
                                    case 16:
                                        this.f6399r |= 2;
                                        this.f6401t = eVar.G();
                                        continue;
                                    case 29:
                                        this.f6399r |= 4;
                                        this.f6402u = eVar.p();
                                        continue;
                                    case 33:
                                        this.f6399r |= 8;
                                        this.f6403v = eVar.l();
                                        continue;
                                    case 40:
                                        this.f6399r |= 16;
                                        this.f6404w = eVar.r();
                                        continue;
                                    case 48:
                                        this.f6399r |= 32;
                                        this.f6405x = eVar.r();
                                        continue;
                                    case 56:
                                        this.f6399r |= 64;
                                        this.f6406y = eVar.r();
                                        continue;
                                    case 66:
                                        bb.b.c cVarF = (this.f6399r & Uuid.SIZE_BITS) == 128 ? this.f6407z.f() : null;
                                        bb.b bVar = (bb.b) eVar.t(bb.b.f6380x, gVar);
                                        this.f6407z = bVar;
                                        if (cVarF != null) {
                                            cVarF.t(bVar);
                                            this.f6407z = cVarF.o();
                                        }
                                        this.f6399r |= Uuid.SIZE_BITS;
                                        continue;
                                    case 74:
                                        if ((c10 & 256) != 256) {
                                            this.A = new ArrayList();
                                            c10 = 256;
                                        }
                                        this.A.add(eVar.t(G, gVar));
                                        continue;
                                    case 80:
                                        this.f6399r |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                                        this.C = eVar.r();
                                        continue;
                                    case 88:
                                        this.f6399r |= Spliterator.NONNULL;
                                        this.B = eVar.r();
                                        continue;
                                    default:
                                        if (!p(eVar, fVarI, gVar, iJ)) {
                                            break;
                                        }
                                        break;
                                }
                                z10 = true;
                            } catch (ib.k e10) {
                                throw e10.i(this);
                            }
                        } catch (IOException e11) {
                            throw new ib.k(e11.getMessage()).i(this);
                        }
                    } catch (Throwable th) {
                        if ((c10 & 256) == 256) {
                            this.A = Collections.unmodifiableList(this.A);
                        }
                        try {
                            fVarI.H();
                        } catch (IOException unused) {
                        } finally {
                            this.f6398q = bVarW.f();
                        }
                        m();
                        throw th;
                    }
                }
                if ((c10 & 256) == 256) {
                    this.A = Collections.unmodifiableList(this.A);
                }
                try {
                    fVarI.H();
                } catch (IOException unused2) {
                } finally {
                    this.f6398q = bVarW.f();
                }
                m();
            }
        }

        C0104b(ib.i.b value, bb.a marker) { this(value); }
        C0104b(ib.e input, ib.g registry, bb.a marker) throws IOException, ib.k { this(input, registry); }

        private C0104b(ib.i.b bVar) {
            super(bVar);
            this.f6393u = (byte) -1;
            this.f6394v = -1;
            this.f6389q = bVar.j();
        }

        private C0104b(boolean z10) {
            this.f6393u = (byte) -1;
            this.f6394v = -1;
            this.f6389q = ib.d.f12023p;
        }

        private C0104b(ib.e eVar, ib.g gVar) throws IOException, ib.k {
            this.f6393u = (byte) -1;
            this.f6394v = -1;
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
                                this.f6390r |= 1;
                                this.f6391s = eVar.r();
                            } else if (iJ != 18) {
                                if (!p(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                bb.b.C0104b.c.C0106b c0106bF = (this.f6390r & 2) == 2 ? this.f6392t.h0() : null;
                                bb.b.C0104b.c cVar = (bb.b.C0104b.c) eVar.t(bb.b.C0104b.c.G, gVar);
                                this.f6392t = cVar;
                                if (c0106bF != null) {
                                    c0106bF.u(cVar);
                                    this.f6392t = c0106bF.o();
                                }
                                this.f6390r |= 2;
                            }
                        }
                        z10 = true;
                    } catch (Throwable th) {
                        try {
                            fVarI.H();
                        } catch (IOException unused) {
                        } finally {
                            this.f6389q = bVarW.f();
                        }
                        m();
                        throw th;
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
                this.f6389q = bVarW.f();
            }
            m();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends ib.i.b { // ABI lowering: restore ib/q in emitted class metadata.

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6429q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f6430r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f6431s = Collections.EMPTY_LIST;

        private c() {
            s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c q() {
            return new c();
        }

        static c m() { return q(); }

        private void r() {
            if ((this.f6429q & 2) != 2) {
                this.f6431s = new ArrayList(this.f6431s);
                this.f6429q |= 2;
            }
        }

        private void s() {
        }

        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public bb.b n() {
            bb.b bVarO = o();
            if (bVarO.d()) {
                return bVarO;
            }
            throw ib.a.AbstractC0213a.i(bVarO);
        }

        public bb.b o() {
            bb.b bVar = new bb.b(this);
            int i10 = (this.f6429q & 1) != 1 ? 0 : 1;
            bVar.f6383s = this.f6430r;
            if ((this.f6429q & 2) == 2) {
                this.f6431s = Collections.unmodifiableList(this.f6431s);
                this.f6429q &= -3;
            }
            bVar.f6384t = this.f6431s;
            bVar.f6382r = i10;
            return bVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public c p() {
            return q().t(o());
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public c t(bb.b bVar) {
            if (bVar == bb.b.z()) {
                return this;
            }
            if (bVar.B()) {
                v(bVar.A());
            }
            if (!bVar.f6384t.isEmpty()) {
                if (this.f6431s.isEmpty()) {
                    this.f6431s = bVar.f6384t;
                    this.f6429q &= -3;
                } else {
                    r();
                    this.f6431s.addAll(bVar.f6384t);
                }
            }
            l(j().h(bVar.f6381q));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public c u(ib.e eVar, ib.g gVar) throws IOException, ib.k {
            bb.b partial = null;
            try {
                partial = (bb.b) bb.b.f6380x.c(eVar, gVar);
            } catch (ib.k exception) {
                partial = (bb.b) exception.a();
                throw exception;
            } finally {
                if (partial != null) {
                    t(partial);
                }
            }
            return this;
        }

        public c v(int i10) {
            this.f6429q |= 1;
            this.f6430r = i10;
            return this;
        }
    
        @Override
        public ib.p build() {
            return n();
        }

        @Override
        public Object clone() {
            return p();
        }

        @Override
        public ib.p.a h(ib.e eVar, ib.g gVar) throws java.io.IOException {
            return u(eVar, gVar);
        }

        @Override
        public ib.i.b k(ib.i message) {
            return t((bb.b) message);
        }
}

    static {
        bb.b bVar = new bb.b(true);
        f6379w = bVar;
        bVar.C();
    }

    private void C() {
        this.f6383s = 0;
        this.f6384t = Collections.EMPTY_LIST;
    }

    public static c D() {
        return c.q();
    }

    public static c E(bb.b bVar) {
        return D().t(bVar);
    }

    public static bb.b z() {
        return f6379w;
    }

    public int A() {
        return this.f6383s;
    }

    public boolean B() {
        return (this.f6382r & 1) == 1;
    }

    @Override // ib.p
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public c c() {
        return D();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public c f() {
        return E(this);
    }

    @Override // ib.p
    public int b() {
        int i10 = this.f6386v;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f6382r & 1) == 1 ? ib.f.o(1, this.f6383s) : 0;
        for (int i11 = 0; i11 < this.f6384t.size(); i11++) {
            iO += ib.f.r(2, (ib.p) this.f6384t.get(i11));
        }
        int size = iO + this.f6381q.size();
        this.f6386v = size;
        return size;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.f6385u;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!B()) {
            this.f6385u = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < x(); i10++) {
            if (!w(i10).d()) {
                this.f6385u = (byte) 0;
                return false;
            }
        }
        this.f6385u = (byte) 1;
        return true;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        if ((this.f6382r & 1) == 1) {
            fVar.Z(1, this.f6383s);
        }
        for (int i10 = 0; i10 < this.f6384t.size(); i10++) {
            fVar.c0(2, (ib.p) this.f6384t.get(i10));
        }
        fVar.h0(this.f6381q);
    }

    public C0104b w(int i10) {
        return (C0104b) this.f6384t.get(i10);
    }

    public int x() {
        return this.f6384t.size();
    }

    public List y() {
        return this.f6384t;
    }

    b(ib.i.b value, bb.a marker) { this(value); }
    b(ib.e input, ib.g registry, bb.a marker) throws IOException, ib.k { this(input, registry); }

    static int r(bb.b value, int fields) { value.f6383s = fields; return fields; }
    static List s(bb.b value) { return value.f6384t; }
    static List t(bb.b value, List fields) { value.f6384t = fields; return fields; }
    static int u(bb.b value, int fields) { value.f6382r = fields; return fields; }
    static ib.d v(bb.b value) { return value.f6381q; }

    private b(ib.i.b bVar) {
        super(bVar);
        this.f6385u = (byte) -1;
        this.f6386v = -1;
        this.f6381q = bVar.j();
    }

    private b(boolean z10) {
        this.f6385u = (byte) -1;
        this.f6386v = -1;
        this.f6381q = ib.d.f12023p;
    }

    private b(ib.e eVar, ib.g gVar) throws IOException, ib.k {
        this.f6385u = (byte) -1;
        this.f6386v = -1;
        C();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 8) {
                            this.f6382r |= 1;
                            this.f6383s = eVar.r();
                        } else if (iJ != 18) {
                            if (!p(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            if ((c10 & 2) != 2) {
                                this.f6384t = new ArrayList();
                                c10 = 2;
                            }
                            this.f6384t.add(eVar.t(C0104b.f6388x, gVar));
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((c10 & 2) == 2) {
                        this.f6384t = Collections.unmodifiableList(this.f6384t);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f6381q = bVarW.f();
                    }
                    m();
                    throw th;
                }
            } catch (ib.k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new ib.k(e11.getMessage()).i(this);
            }
        }
        if ((c10 & 2) == 2) {
            this.f6384t = Collections.unmodifiableList(this.f6384t);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6381q = bVarW.f();
        }
        m();
    }
}
