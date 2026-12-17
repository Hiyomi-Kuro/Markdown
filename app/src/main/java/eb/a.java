package eb;

import bb.m;
import bb.o;
import bb.t;
import ib.f;
import ib.g;
import ib.i;
import ib.j;
import ib.k;
import ib.p;
import ib.q;
import ib.r;
import ib.y;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i.f f9707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i.f f9708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i.f f9709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i.f f9710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i.f f9711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i.f f9712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i.f f9713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i.f f9714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i.f f9715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i.f f9716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i.f f9717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i.f f9718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i.f f9719m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i.f f9720n;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e extends i { // ABI lowering: restore ib/q on emitted Leb/a$e; metadata; do not ship raw.

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final e f9759w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static r f9760x = new C0165a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ib.d f9761q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List f9762r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f9763s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f9764t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private byte f9765u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f9766v;

        /* JADX INFO: renamed from: eb.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class C0165a extends ib.b {
            C0165a() {
            }

            @Override // ib.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public e c(ib.e eVar, g gVar) {
                return new e(eVar, gVar);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b extends i.b { // ABI lowering: restore ib/q on emitted Leb/a$e$b; metadata; do not ship raw.

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private int f9767q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private List f9768r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private List f9769s;

            private b() {
                List list = Collections.EMPTY_LIST;
                this.f9768r = list;
                this.f9769s = list;
                t();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b q() {
                return new b();
            }

            private void r() {
                if ((this.f9767q & 2) != 2) {
                    this.f9769s = new ArrayList(this.f9769s);
                    this.f9767q |= 2;
                }
            }

            private void s() {
                if ((this.f9767q & 1) != 1) {
                    this.f9768r = new ArrayList(this.f9768r);
                    this.f9767q |= 1;
                }
            }

            private void t() {
            }

            public eb.a.e n() {
                e eVarO = o();
                if (eVarO.d()) {
                    return eVarO;
                }
                throw ib.a.AbstractC0213a.i(eVarO);
            }

            @Override
            public ib.p build() {
                return n();
            }

            public e o() {
                e eVar = new e(this);
                if ((this.f9767q & 1) == 1) {
                    this.f9768r = Collections.unmodifiableList(this.f9768r);
                    this.f9767q &= -2;
                }
                eVar.f9762r = this.f9768r;
                if ((this.f9767q & 2) == 2) {
                    this.f9769s = Collections.unmodifiableList(this.f9769s);
                    this.f9767q &= -3;
                }
                eVar.f9763s = this.f9769s;
                return eVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public b p() {
                return q().u(o());
            }

            @Override
            public Object clone() {
                return p();
            }

            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public b u(eb.a.e eVar) {
                if (eVar == e.w()) {
                    return this;
                }
                if (!eVar.f9762r.isEmpty()) {
                    if (this.f9768r.isEmpty()) {
                        this.f9768r = eVar.f9762r;
                        this.f9767q &= -2;
                    } else {
                        s();
                        this.f9768r.addAll(eVar.f9762r);
                    }
                }
                if (!eVar.f9763s.isEmpty()) {
                    if (this.f9769s.isEmpty()) {
                        this.f9769s = eVar.f9763s;
                        this.f9767q &= -3;
                    } else {
                        r();
                        this.f9769s.addAll(eVar.f9763s);
                    }
                }
                l(j().h(eVar.f9761q));
                return this;
            }

            @Override
            public ib.i.b k(ib.i message) {
                return u((eb.a.e) message);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            public b v(ib.e eVar, g gVar) throws IOException {
                eb.a.e partial = null;
                try {
                    partial = (eb.a.e) eb.a.e.f9760x.c(eVar, gVar);
                } catch (k exception) {
                    partial = (eb.a.e) exception.a();
                    throw exception;
                } finally {
                    if (partial != null) {
                        u(partial);
                    }
                }
                return this;
            }

            @Override
            public ib.p.a h(ib.e eVar, g gVar) throws IOException {
                return v(eVar, gVar);
            }
        }

        static {
            e eVar = new e(true);
            f9759w = eVar;
            eVar.z();
        }

        public static b A() {
            return b.q();
        }

        public static b B(e eVar) {
            return A().u(eVar);
        }

        public static <T extends Throwable> e D(InputStream inputStream, g gVar) throws T {
            try {
                return (e) f9760x.b(inputStream, gVar);
            } catch (IOException failure) {
                throw (T) failure;
            }
        }

        public static e w() {
            return f9759w;
        }

        private void z() {
            List list = Collections.EMPTY_LIST;
            this.f9762r = list;
            this.f9763s = list;
        }

        @Override // ib.p
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b c() {
            return A();
        }

        @Override // ib.p
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b f() {
            return B(this);
        }

        @Override // ib.p
        public int b() {
            int i10 = this.f9766v;
            if (i10 != -1) {
                return i10;
            }
            int iR = 0;
            for (int i11 = 0; i11 < this.f9762r.size(); i11++) {
                iR += ib.f.r(1, (p) this.f9762r.get(i11));
            }
            int iP = 0;
            for (int i12 = 0; i12 < this.f9763s.size(); i12++) {
                iP += ib.f.p(((Integer) this.f9763s.get(i12)).intValue());
            }
            int iP2 = iR + iP;
            if (!x().isEmpty()) {
                iP2 = iP2 + 1 + ib.f.p(iP);
            }
            this.f9764t = iP;
            int size = iP2 + this.f9761q.size();
            this.f9766v = size;
            return size;
        }

        @Override // ib.q
        public final boolean d() {
            byte b10 = this.f9765u;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f9765u = (byte) 1;
            return true;
        }

        @Override // ib.p
        public void g(ib.f fVar) throws IOException {
            b();
            for (int i10 = 0; i10 < this.f9762r.size(); i10++) {
                fVar.c0(1, (p) this.f9762r.get(i10));
            }
            if (x().size() > 0) {
                fVar.n0(42);
                fVar.n0(this.f9764t);
            }
            for (int i11 = 0; i11 < this.f9763s.size(); i11++) {
                fVar.a0(((Integer) this.f9763s.get(i11)).intValue());
            }
            fVar.h0(this.f9761q);
        }

        public List x() {
            return this.f9763s;
        }

        public List y() {
            return this.f9762r;
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class c extends i { // ABI lowering: restore ib/q on emitted Leb/a$e$c; metadata; do not ship raw.
            private static final eb.a.e.c C;
            public static r D = new C0166a();
            private byte A;
            private int B;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final ib.d f9770q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f9771r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private int f9772s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private int f9773t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private Object f9774u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private EnumC0167c f9775v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private List f9776w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private int f9777x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private List f9778y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            private int f9779z;

            /* JADX INFO: renamed from: eb.a$e$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static class C0166a extends ib.b {
                C0166a() {
                }

                @Override // ib.r
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public eb.a.e.c c(ib.e eVar, g gVar) {
                    return new eb.a.e.c(eVar, gVar);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public static final class b extends i.b { // ABI lowering: restore ib/q on emitted Leb/a$e$c$b; metadata; do not ship raw.

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                private int f9780q;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                private int f9782s;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                private List f9785v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                private List f9786w;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                private int f9781r = 1;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                private Object f9783t = "";

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                private EnumC0167c f9784u = EnumC0167c.NONE;

                private b() {
                    List list = Collections.EMPTY_LIST;
                    this.f9785v = list;
                    this.f9786w = list;
                    t();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static b q() {
                    return new b();
                }

                private void r() {
                    if ((this.f9780q & 32) != 32) {
                        this.f9786w = new ArrayList(this.f9786w);
                        this.f9780q |= 32;
                    }
                }

                private void s() {
                    if ((this.f9780q & 16) != 16) {
                        this.f9785v = new ArrayList(this.f9785v);
                        this.f9780q |= 16;
                    }
                }

                private void t() {
                }

                public eb.a.e.c n() {
                    eb.a.e.c value = o();
                    if (value.d()) {
                        return value;
                    }
                    throw ib.a.AbstractC0213a.i(value);
                }

                @Override
                public ib.p build() {
                    return n();
                }

                public eb.a.e.c o() {
                    eb.a.e.c cVar = new eb.a.e.c(this);
                    int i10 = this.f9780q;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f9772s = this.f9781r;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f9773t = this.f9782s;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f9774u = this.f9783t;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f9775v = this.f9784u;
                    if ((this.f9780q & 16) == 16) {
                        this.f9785v = Collections.unmodifiableList(this.f9785v);
                        this.f9780q &= -17;
                    }
                    cVar.f9776w = this.f9785v;
                    if ((this.f9780q & 32) == 32) {
                        this.f9786w = Collections.unmodifiableList(this.f9786w);
                        this.f9780q &= -33;
                    }
                    cVar.f9778y = this.f9786w;
                    cVar.f9771r = i11;
                    return cVar;
                }

                /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
                public b p() {
                    return q().u(o());
                }

                @Override
                public Object clone() {
                    return p();
                }

                /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
                public b u(eb.a.e.c cVar) {
                    if (cVar == eb.a.e.c.C()) {
                        return this;
                    }
                    if (cVar.O()) {
                        y(cVar.F());
                    }
                    if (cVar.N()) {
                        x(cVar.E());
                    }
                    if (cVar.P()) {
                        this.f9780q |= 4;
                        this.f9783t = cVar.f9774u;
                    }
                    if (cVar.M()) {
                        w(cVar.D());
                    }
                    if (!cVar.f9776w.isEmpty()) {
                        if (this.f9785v.isEmpty()) {
                            this.f9785v = cVar.f9776w;
                            this.f9780q &= -17;
                        } else {
                            s();
                            this.f9785v.addAll(cVar.f9776w);
                        }
                    }
                    if (!cVar.f9778y.isEmpty()) {
                        if (this.f9786w.isEmpty()) {
                            this.f9786w = cVar.f9778y;
                            this.f9780q &= -33;
                        } else {
                            r();
                            this.f9786w.addAll(cVar.f9778y);
                        }
                    }
                    l(j().h(cVar.f9770q));
                    return this;
                }

                @Override
                public ib.i.b k(ib.i message) {
                    return u((eb.a.e.c) message);
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                public b v(ib.e eVar, g gVar) throws IOException {
                    eb.a.e.c partial = null;
                    try {
                        partial = (eb.a.e.c) eb.a.e.c.D.c(eVar, gVar);
                    } catch (k exception) {
                        partial = (eb.a.e.c) exception.a();
                        throw exception;
                    } finally {
                        if (partial != null) {
                            u(partial);
                        }
                    }
                    return this;
                }

                @Override
                public ib.p.a h(ib.e eVar, g gVar) throws IOException {
                    return v(eVar, gVar);
                }

                public b w(EnumC0167c enumC0167c) {
                    enumC0167c.getClass();
                    this.f9780q |= 8;
                    this.f9784u = enumC0167c;
                    return this;
                }

                public b x(int i10) {
                    this.f9780q |= 2;
                    this.f9782s = i10;
                    return this;
                }

                public b y(int i10) {
                    this.f9780q |= 1;
                    this.f9781r = i10;
                    return this;
                }
            }

            /* JADX INFO: renamed from: eb.a$e$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public enum EnumC0167c implements j.a {
                NONE(0, 0),
                INTERNAL_TO_CLASS_ID(1, 1),
                DESC_TO_CLASS_ID(2, 2);


                /* JADX INFO: renamed from: t, reason: collision with root package name */
                private static j.b f9790t = new C0168a();

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                private final int f9792p;

                /* JADX INFO: renamed from: eb.a$e$c$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
                static class C0168a implements j.b {
                    C0168a() {
                    }

                    @Override // ib.j.b
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public EnumC0167c a(int i10) {
                        return EnumC0167c.a(i10);
                    }
                }

                EnumC0167c(int i10, int i11) {
                    this.f9792p = i11;
                }

                public static EnumC0167c a(int i10) {
                    if (i10 == 0) {
                        return NONE;
                    }
                    if (i10 == 1) {
                        return INTERNAL_TO_CLASS_ID;
                    }
                    if (i10 != 2) {
                        return null;
                    }
                    return DESC_TO_CLASS_ID;
                }

                @Override // ib.j.a
                public final int b() {
                    return this.f9792p;
                }
            }

            static {
                eb.a.e.c cVar = new eb.a.e.c(true);
                C = cVar;
                cVar.Q();
            }

            public static eb.a.e.c C() {
                return C;
            }

            private void Q() {
                this.f9772s = 1;
                this.f9773t = 0;
                this.f9774u = "";
                this.f9775v = EnumC0167c.NONE;
                List list = Collections.EMPTY_LIST;
                this.f9776w = list;
                this.f9778y = list;
            }

            public static eb.a.e.c.b R() {
                return b.q();
            }

            public static eb.a.e.c.b S(eb.a.e.c cVar) {
                return R().u(cVar);
            }

            public EnumC0167c D() {
                return this.f9775v;
            }

            public int E() {
                return this.f9773t;
            }

            public int F() {
                return this.f9772s;
            }

            public int G() {
                return this.f9778y.size();
            }

            public List H() {
                return this.f9778y;
            }

            public String I() {
                Object obj = this.f9774u;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ib.d dVar = (ib.d) obj;
                String strC = dVar.C();
                if (dVar.v()) {
                    this.f9774u = strC;
                }
                return strC;
            }

            public ib.d J() {
                Object obj = this.f9774u;
                if (!(obj instanceof String)) {
                    return (ib.d) obj;
                }
                ib.d dVarP = ib.d.p((String) obj);
                this.f9774u = dVarP;
                return dVarP;
            }

            public int K() {
                return this.f9776w.size();
            }

            public List L() {
                return this.f9776w;
            }

            public boolean M() {
                return (this.f9771r & 8) == 8;
            }

            public boolean N() {
                return (this.f9771r & 2) == 2;
            }

            public boolean O() {
                return (this.f9771r & 1) == 1;
            }

            public boolean P() {
                return (this.f9771r & 4) == 4;
            }

            @Override
            public ib.p.a c() {
                return T();
            }

            public eb.a.e.c.b T() {
                return R();
            }

            @Override
            public ib.p.a f() {
                return U();
            }

            public eb.a.e.c.b U() {
                return S(this);
            }

            @Override // ib.p
            public int b() {
                int i10 = this.B;
                if (i10 != -1) {
                    return i10;
                }
                int iO = (this.f9771r & 1) == 1 ? ib.f.o(1, this.f9772s) : 0;
                if ((this.f9771r & 2) == 2) {
                    iO += ib.f.o(2, this.f9773t);
                }
                if ((this.f9771r & 8) == 8) {
                    iO += ib.f.h(3, this.f9775v.b());
                }
                int iP = 0;
                for (int i11 = 0; i11 < this.f9776w.size(); i11++) {
                    iP += ib.f.p(((Integer) this.f9776w.get(i11)).intValue());
                }
                int iP2 = iO + iP;
                if (!L().isEmpty()) {
                    iP2 = iP2 + 1 + ib.f.p(iP);
                }
                this.f9777x = iP;
                int iP3 = 0;
                for (int i12 = 0; i12 < this.f9778y.size(); i12++) {
                    iP3 += ib.f.p(((Integer) this.f9778y.get(i12)).intValue());
                }
                int iD = iP2 + iP3;
                if (!H().isEmpty()) {
                    iD = iD + 1 + ib.f.p(iP3);
                }
                this.f9779z = iP3;
                if ((this.f9771r & 4) == 4) {
                    iD += ib.f.d(6, J());
                }
                int size = iD + this.f9770q.size();
                this.B = size;
                return size;
            }

            @Override // ib.q
            public final boolean d() {
                byte b10 = this.A;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                this.A = (byte) 1;
                return true;
            }

            @Override // ib.p
            public void g(ib.f fVar) throws IOException {
                b();
                if ((this.f9771r & 1) == 1) {
                    fVar.Z(1, this.f9772s);
                }
                if ((this.f9771r & 2) == 2) {
                    fVar.Z(2, this.f9773t);
                }
                if ((this.f9771r & 8) == 8) {
                    fVar.R(3, this.f9775v.b());
                }
                if (L().size() > 0) {
                    fVar.n0(34);
                    fVar.n0(this.f9777x);
                }
                for (int i10 = 0; i10 < this.f9776w.size(); i10++) {
                    fVar.a0(((Integer) this.f9776w.get(i10)).intValue());
                }
                if (H().size() > 0) {
                    fVar.n0(42);
                    fVar.n0(this.f9779z);
                }
                for (int i11 = 0; i11 < this.f9778y.size(); i11++) {
                    fVar.a0(((Integer) this.f9778y.get(i11)).intValue());
                }
                if ((this.f9771r & 4) == 4) {
                    fVar.N(6, J());
                }
                fVar.h0(this.f9770q);
            }

            private c(i.b bVar) {
                super(bVar);
                this.f9777x = -1;
                this.f9779z = -1;
                this.A = (byte) -1;
                this.B = -1;
                this.f9770q = bVar.j();
            }

            private c(boolean z10) {
                this.f9777x = -1;
                this.f9779z = -1;
                this.A = (byte) -1;
                this.B = -1;
                this.f9770q = ib.d.f12023p;
            }

            private <T extends Throwable> c(ib.e eVar, g gVar) throws T {
                this.f9777x = -1;
                this.f9779z = -1;
                this.A = (byte) -1;
                this.B = -1;
                Q();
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
                                    this.f9771r |= 1;
                                    this.f9772s = eVar.r();
                                } else if (iJ == 16) {
                                    this.f9771r |= 2;
                                    this.f9773t = eVar.r();
                                } else if (iJ == 24) {
                                    int iM = eVar.m();
                                    EnumC0167c enumC0167cA = EnumC0167c.a(iM);
                                    if (enumC0167cA == null) {
                                        fVarI.n0(iJ);
                                        fVarI.n0(iM);
                                    } else {
                                        this.f9771r |= 8;
                                        this.f9775v = enumC0167cA;
                                    }
                                } else if (iJ == 32) {
                                    if ((i10 & 16) != 16) {
                                        this.f9776w = new ArrayList();
                                        i10 |= 16;
                                    }
                                    this.f9776w.add(Integer.valueOf(eVar.r()));
                                } else if (iJ == 34) {
                                    int i11 = eVar.i(eVar.z());
                                    if ((i10 & 16) != 16 && eVar.e() > 0) {
                                        this.f9776w = new ArrayList();
                                        i10 |= 16;
                                    }
                                    while (eVar.e() > 0) {
                                        this.f9776w.add(Integer.valueOf(eVar.r()));
                                    }
                                    eVar.h(i11);
                                } else if (iJ == 40) {
                                    if ((i10 & 32) != 32) {
                                        this.f9778y = new ArrayList();
                                        i10 |= 32;
                                    }
                                    this.f9778y.add(Integer.valueOf(eVar.r()));
                                } else if (iJ == 42) {
                                    int i12 = eVar.i(eVar.z());
                                    if ((i10 & 32) != 32 && eVar.e() > 0) {
                                        this.f9778y = new ArrayList();
                                        i10 |= 32;
                                    }
                                    while (eVar.e() > 0) {
                                        this.f9778y.add(Integer.valueOf(eVar.r()));
                                    }
                                    eVar.h(i12);
                                } else if (iJ != 50) {
                                    if (!p(eVar, fVarI, gVar, iJ)) {
                                    }
                                } else {
                                    ib.d dVarK = eVar.k();
                                    this.f9771r |= 4;
                                    this.f9774u = dVarK;
                                }
                            }
                            z10 = true;
                        } catch (Throwable th) {
                            if ((i10 & 16) == 16) {
                                this.f9776w = Collections.unmodifiableList(this.f9776w);
                            }
                            if ((i10 & 32) == 32) {
                                this.f9778y = Collections.unmodifiableList(this.f9778y);
                            }
                            try {
                                fVarI.H();
                            } catch (IOException unused) {
                            } finally {
                                this.f9770q = bVarW.f();
                            }
                            m();
                            throw th;
                        }
                    } catch (k e10) {
                        throw (T) e10.i(this);
                    } catch (IOException e11) {
                        throw (T) new k(e11.getMessage()).i(this);
                    }
                }
                if ((i10 & 16) == 16) {
                    this.f9776w = Collections.unmodifiableList(this.f9776w);
                }
                if ((i10 & 32) == 32) {
                    this.f9778y = Collections.unmodifiableList(this.f9778y);
                }
                try {
                    fVarI.H();
                } catch (IOException unused2) {
                } finally {
                    this.f9770q = bVarW.f();
                }
                m();
            }
        }

        private e(i.b bVar) {
            super(bVar);
            this.f9764t = -1;
            this.f9765u = (byte) -1;
            this.f9766v = -1;
            this.f9761q = bVar.j();
        }

        private e(boolean z10) {
            this.f9764t = -1;
            this.f9765u = (byte) -1;
            this.f9766v = -1;
            this.f9761q = ib.d.f12023p;
        }

        private <T extends Throwable> e(ib.e eVar, g gVar) throws T {
            this.f9764t = -1;
            this.f9765u = (byte) -1;
            this.f9766v = -1;
            z();
            ib.d.b bVarW = ib.d.w();
            ib.f fVarI = ib.f.I(bVarW, 1);
            boolean z10 = false;
            int i10 = 0;
            while (!z10) {
                try {
                    try {
                        int iJ = eVar.J();
                        if (iJ != 0) {
                            if (iJ == 10) {
                                if ((i10 & 1) != 1) {
                                    this.f9762r = new ArrayList();
                                    i10 |= 1;
                                }
                                this.f9762r.add(eVar.t(c.D, gVar));
                            } else if (iJ == 40) {
                                if ((i10 & 2) != 2) {
                                    this.f9763s = new ArrayList();
                                    i10 |= 2;
                                }
                                this.f9763s.add(Integer.valueOf(eVar.r()));
                            } else if (iJ != 42) {
                                if (!p(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                int i11 = eVar.i(eVar.z());
                                if ((i10 & 2) != 2 && eVar.e() > 0) {
                                    this.f9763s = new ArrayList();
                                    i10 |= 2;
                                }
                                while (eVar.e() > 0) {
                                    this.f9763s.add(Integer.valueOf(eVar.r()));
                                }
                                eVar.h(i11);
                            }
                        }
                        z10 = true;
                    } catch (k e10) {
                        throw (T) e10.i(this);
                    } catch (IOException e11) {
                        throw (T) new k(e11.getMessage()).i(this);
                    }
                } catch (Throwable th) {
                    if ((i10 & 1) == 1) {
                        this.f9762r = Collections.unmodifiableList(this.f9762r);
                    }
                    if ((i10 & 2) == 2) {
                        this.f9763s = Collections.unmodifiableList(this.f9763s);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f9761q = bVarW.f();
                    }
                    m();
                    throw (T) th;
                }
            }
            if ((i10 & 1) == 1) {
                this.f9762r = Collections.unmodifiableList(this.f9762r);
            }
            if ((i10 & 2) == 2) {
                this.f9763s = Collections.unmodifiableList(this.f9763s);
            }
            try {
                fVarI.H();
            } catch (IOException unused2) {
            } finally {
                this.f9761q = bVarW.f();
            }
            m();
        }
    }

    static {
        bb.e eVarQ = bb.e.Q();
        eb.a.c cVarV = eb.a.c.v();
        eb.a.c cVarV2 = eb.a.c.v();
        y.b bVar = y.b.B;
        f9707a = i.o(eVarQ, cVarV, cVarV2, null, 100, bVar, eb.a.c.class);
        f9708b = i.o(bb.j.q0(), eb.a.c.v(), eb.a.c.v(), null, 100, bVar, eb.a.c.class);
        bb.j jVarQ0 = bb.j.q0();
        y.b bVar2 = y.b.f12133v;
        f9709c = i.o(jVarQ0, 0, null, null, 101, bVar2, Integer.class);
        f9710d = i.o(o.z0(), d.y(), d.y(), null, 100, bVar, d.class);
        f9711e = i.o(o.z0(), 0, null, null, 101, bVar2, Integer.class);
        f9712f = i.n(bb.r.X(), bb.b.z(), null, 100, bVar, false, bb.b.class);
        f9713g = i.o(bb.r.X(), Boolean.FALSE, null, null, 101, y.b.f12136y, Boolean.class);
        f9714h = i.n(t.K(), bb.b.z(), null, 100, bVar, false, bb.b.class);
        f9715i = i.o(bb.c.B0(), 0, null, null, 101, bVar2, Integer.class);
        f9716j = i.n(bb.c.B0(), o.z0(), null, 102, bVar, false, o.class);
        f9717k = i.o(bb.c.B0(), 0, null, null, 103, bVar2, Integer.class);
        f9718l = i.o(bb.c.B0(), 0, null, null, 104, bVar2, Integer.class);
        f9719m = i.o(m.K(), 0, null, null, 101, bVar2, Integer.class);
        f9720n = i.n(m.K(), o.z0(), null, 102, bVar, false, o.class);
    }

    public static void a(g gVar) {
        gVar.a(f9707a);
        gVar.a(f9708b);
        gVar.a(f9709c);
        gVar.a(f9710d);
        gVar.a(f9711e);
        gVar.a(f9712f);
        gVar.a(f9713g);
        gVar.a(f9714h);
        gVar.a(f9715i);
        gVar.a(f9716j);
        gVar.a(f9717k);
        gVar.a(f9718l);
        gVar.a(f9719m);
        gVar.a(f9720n);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends i { // ABI lowering: restore ib/q on emitted Leb/a$b; metadata; do not ship raw.

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final eb.a.b f9721w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static r f9722x = new C0161a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ib.d f9723q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f9724r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f9725s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f9726t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private byte f9727u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f9728v;

        /* JADX INFO: renamed from: eb.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class C0161a extends ib.b {
            C0161a() {
            }

            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public eb.a.b j(ib.e eVar, g gVar) {
                return new eb.a.b(eVar, gVar);
            }

@Override
            public Object c(ib.e eVar, g gVar) throws k {
                return j(eVar, gVar);
            }
        }

        /* JADX INFO: renamed from: eb.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0162b extends i.b { // ABI lowering: restore ib/q on emitted Leb/a$b$b; metadata; do not ship raw.

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private int f9729q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f9730r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private int f9731s;

            private C0162b() {
                r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static C0162b q() {
                return new C0162b();
            }

            private void r() {
            }

            public eb.a.b n() {
                eb.a.b bVarO = o();
                if (bVarO.d()) {
                    return bVarO;
                }
                throw ib.a.AbstractC0213a.i(bVarO);
            }

            @Override
            public ib.p build() {
                return n();
            }

            public eb.a.b o() {
                eb.a.b bVar = new eb.a.b(this);
                int i10 = this.f9729q;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f9725s = this.f9730r;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f9726t = this.f9731s;
                bVar.f9724r = i11;
                return bVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public C0162b p() {
                return q().s(o());
            }

            @Override
            public Object clone() {
                return p();
            }

            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public C0162b s(eb.a.b bVar) {
                if (bVar == eb.a.b.v()) {
                    return this;
                }
                if (bVar.z()) {
                    v(bVar.x());
                }
                if (bVar.y()) {
                    u(bVar.w());
                }
                l(j().h(bVar.f9723q));
                return this;
            }

            @Override
            public ib.i.b k(ib.i message) {
                return s((eb.a.b) message);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            public C0162b t(ib.e eVar, g gVar) throws IOException {
                eb.a.b partial = null;
                try {
                    partial = (eb.a.b) eb.a.b.f9722x.c(eVar, gVar);
                } catch (k exception) {
                    partial = (eb.a.b) exception.a();
                    throw exception;
                } finally {
                    if (partial != null) {
                        s(partial);
                    }
                }
                return this;
            }

            @Override
            public ib.p.a h(ib.e eVar, g gVar) throws IOException {
                return t(eVar, gVar);
            }

            public C0162b u(int i10) {
                this.f9729q |= 2;
                this.f9731s = i10;
                return this;
            }

            public C0162b v(int i10) {
                this.f9729q |= 1;
                this.f9730r = i10;
                return this;
            }
        }

        static {
            eb.a.b bVar = new eb.a.b(true);
            f9721w = bVar;
            bVar.A();
        }

        private void A() {
            this.f9725s = 0;
            this.f9726t = 0;
        }

        public static C0162b B() {
            return C0162b.q();
        }

        public static C0162b C(eb.a.b bVar) {
            return B().s(bVar);
        }

        public static eb.a.b v() {
            return f9721w;
        }

        @Override // ib.p
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public C0162b c() {
            return B();
        }

        @Override // ib.p
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public C0162b f() {
            return C(this);
        }

        @Override // ib.p
        public int b() {
            int i10 = this.f9728v;
            if (i10 != -1) {
                return i10;
            }
            int iO = (this.f9724r & 1) == 1 ? ib.f.o(1, this.f9725s) : 0;
            if ((this.f9724r & 2) == 2) {
                iO += ib.f.o(2, this.f9726t);
            }
            int size = iO + this.f9723q.size();
            this.f9728v = size;
            return size;
        }

        @Override // ib.q
        public final boolean d() {
            byte b10 = this.f9727u;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f9727u = (byte) 1;
            return true;
        }

        @Override // ib.p
        public void g(ib.f fVar) throws IOException {
            b();
            if ((this.f9724r & 1) == 1) {
                fVar.Z(1, this.f9725s);
            }
            if ((this.f9724r & 2) == 2) {
                fVar.Z(2, this.f9726t);
            }
            fVar.h0(this.f9723q);
        }

        public int w() {
            return this.f9726t;
        }

        public int x() {
            return this.f9725s;
        }

        public boolean y() {
            return (this.f9724r & 2) == 2;
        }

        public boolean z() {
            return (this.f9724r & 1) == 1;
        }

        private b(i.b bVar) {
            super(bVar);
            this.f9727u = (byte) -1;
            this.f9728v = -1;
            this.f9723q = bVar.j();
        }

        private b(boolean z10) {
            this.f9727u = (byte) -1;
            this.f9728v = -1;
            this.f9723q = ib.d.f12023p;
        }

        private <T extends Throwable> b(ib.e eVar, g gVar) throws T {
            this.f9727u = (byte) -1;
            this.f9728v = -1;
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
                                this.f9724r |= 1;
                                this.f9725s = eVar.r();
                            } else if (iJ != 16) {
                                if (!p(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                this.f9724r |= 2;
                                this.f9726t = eVar.r();
                            }
                        }
                        z10 = true;
                    } catch (Throwable th) {
                        try {
                            fVarI.H();
                        } catch (IOException unused) {
                        } finally {
                            this.f9723q = bVarW.f();
                        }
                        m();
                        throw th;
                    }
                } catch (k e10) {
                    throw (T) e10.i(this);
                } catch (IOException e11) {
                    throw (T) new k(e11.getMessage()).i(this);
                }
            }
            try {
                fVarI.H();
            } catch (IOException unused2) {
            } finally {
                this.f9723q = bVarW.f();
            }
            m();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends i { // ABI lowering: restore ib/q on emitted Leb/a$c; metadata; do not ship raw.

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final eb.a.c f9732w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static r f9733x = new C0163a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ib.d f9734q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f9735r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f9736s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f9737t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private byte f9738u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f9739v;

        /* JADX INFO: renamed from: eb.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class C0163a extends ib.b {
            C0163a() {
            }

            @Override // ib.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public eb.a.c c(ib.e eVar, g gVar) {
                return new eb.a.c(eVar, gVar);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b extends i.b { // ABI lowering: restore ib/q on emitted Leb/a$c$b; metadata; do not ship raw.

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private int f9740q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f9741r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private int f9742s;

            private b() {
                r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b q() {
                return new b();
            }

            private void r() {
            }

                public eb.a.c n() {
                eb.a.c cVarO = o();
                if (cVarO.d()) {
                    return cVarO;
                }
                throw ib.a.AbstractC0213a.i(cVarO);
            }

                @Override
                public ib.p build() {
                    return n();
                }

                public eb.a.c o() {
                eb.a.c cVar = new eb.a.c(this);
                int i10 = this.f9740q;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f9736s = this.f9741r;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f9737t = this.f9742s;
                cVar.f9735r = i11;
                return cVar;
            }

                /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
                public b p() {
                return q().s(o());
            }

                @Override
                public Object clone() {
                    return p();
                }

                /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
                public b s(eb.a.c cVar) {
                if (cVar == eb.a.c.v()) {
                    return this;
                }
                if (cVar.z()) {
                    v(cVar.x());
                }
                if (cVar.y()) {
                    u(cVar.w());
                }
                l(j().h(cVar.f9734q));
                return this;
            }

                @Override
                public ib.i.b k(ib.i message) {
                    return s((eb.a.c) message);
                }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                public b t(ib.e eVar, g gVar) throws IOException {
                    eb.a.c partial = null;
                    try {
                        partial = (eb.a.c) eb.a.c.f9733x.c(eVar, gVar);
                    } catch (k exception) {
                        partial = (eb.a.c) exception.a();
                        throw exception;
                    } finally {
                        if (partial != null) {
                            s(partial);
                        }
                    }
                    return this;
                }

                @Override
                public ib.p.a h(ib.e eVar, g gVar) throws IOException {
                    return t(eVar, gVar);
                }

            public b u(int i10) {
                this.f9740q |= 2;
                this.f9742s = i10;
                return this;
            }

            public b v(int i10) {
                this.f9740q |= 1;
                this.f9741r = i10;
                return this;
            }
        }

        static {
            eb.a.c cVar = new eb.a.c(true);
            f9732w = cVar;
            cVar.A();
        }

        private void A() {
            this.f9736s = 0;
            this.f9737t = 0;
        }

        public static b B() {
            return b.q();
        }

        public static b C(eb.a.c cVar) {
            return B().s(cVar);
        }

        public static eb.a.c v() {
            return f9732w;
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
            int i10 = this.f9739v;
            if (i10 != -1) {
                return i10;
            }
            int iO = (this.f9735r & 1) == 1 ? ib.f.o(1, this.f9736s) : 0;
            if ((this.f9735r & 2) == 2) {
                iO += ib.f.o(2, this.f9737t);
            }
            int size = iO + this.f9734q.size();
            this.f9739v = size;
            return size;
        }

        @Override // ib.q
        public final boolean d() {
            byte b10 = this.f9738u;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f9738u = (byte) 1;
            return true;
        }

        @Override // ib.p
        public void g(ib.f fVar) throws IOException {
            b();
            if ((this.f9735r & 1) == 1) {
                fVar.Z(1, this.f9736s);
            }
            if ((this.f9735r & 2) == 2) {
                fVar.Z(2, this.f9737t);
            }
            fVar.h0(this.f9734q);
        }

        public int w() {
            return this.f9737t;
        }

        public int x() {
            return this.f9736s;
        }

        public boolean y() {
            return (this.f9735r & 2) == 2;
        }

        public boolean z() {
            return (this.f9735r & 1) == 1;
        }

        private c(i.b bVar) {
            super(bVar);
            this.f9738u = (byte) -1;
            this.f9739v = -1;
            this.f9734q = bVar.j();
        }

        private c(boolean z10) {
            this.f9738u = (byte) -1;
            this.f9739v = -1;
            this.f9734q = ib.d.f12023p;
        }

        private <T extends Throwable> c(ib.e eVar, g gVar) throws T {
            this.f9738u = (byte) -1;
            this.f9739v = -1;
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
                                this.f9735r |= 1;
                                this.f9736s = eVar.r();
                            } else if (iJ != 16) {
                                if (!p(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                this.f9735r |= 2;
                                this.f9737t = eVar.r();
                            }
                        }
                        z10 = true;
                    } catch (Throwable th) {
                        try {
                            fVarI.H();
                        } catch (IOException unused) {
                        } finally {
                            this.f9734q = bVarW.f();
                        }
                        m();
                        throw th;
                    }
                } catch (k e10) {
                    throw (T) e10.i(this);
                } catch (IOException e11) {
                    throw (T) new k(e11.getMessage()).i(this);
                }
            }
            try {
                fVarI.H();
            } catch (IOException unused2) {
            } finally {
                this.f9734q = bVarW.f();
            }
            m();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends i { // ABI lowering: restore ib/q on emitted Leb/a$d; metadata; do not ship raw.
        public static r A = new C0164a();

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final eb.a.d f9743z;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ib.d f9744q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f9745r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private eb.a.b f9746s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private eb.a.c f9747t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private eb.a.c f9748u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private eb.a.c f9749v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private eb.a.c f9750w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private byte f9751x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f9752y;

        /* JADX INFO: renamed from: eb.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class C0164a extends ib.b {
            C0164a() {
            }

            @Override // ib.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public eb.a.d c(ib.e eVar, g gVar) {
                return new eb.a.d(eVar, gVar);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b extends i.b { // ABI lowering: restore ib/q on emitted Leb/a$d$b; metadata; do not ship raw.

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private int f9753q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private eb.a.b f9754r = eb.a.b.v();

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private eb.a.c f9755s = eb.a.c.v();

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private eb.a.c f9756t = eb.a.c.v();

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private eb.a.c f9757u = eb.a.c.v();

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private eb.a.c f9758v = eb.a.c.v();

            private b() {
                r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b q() {
                return new b();
            }

            private void r() {
            }

            public eb.a.d n() {
                eb.a.d dVarO = o();
                if (dVarO.d()) {
                    return dVarO;
                }
                throw ib.a.AbstractC0213a.i(dVarO);
            }

            @Override
            public ib.p build() {
                return n();
            }

            public eb.a.d o() {
                eb.a.d dVar = new eb.a.d(this);
                int i10 = this.f9753q;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                dVar.f9746s = this.f9754r;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                dVar.f9747t = this.f9755s;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                dVar.f9748u = this.f9756t;
                if ((i10 & 8) == 8) {
                    i11 |= 8;
                }
                dVar.f9749v = this.f9757u;
                if ((i10 & 16) == 16) {
                    i11 |= 16;
                }
                dVar.f9750w = this.f9758v;
                dVar.f9745r = i11;
                return dVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public b p() {
                return q().u(o());
            }

            @Override
            public Object clone() {
                return p();
            }

            public b s(eb.a.c cVar) {
                if ((this.f9753q & 16) != 16 || this.f9758v == eb.a.c.v()) {
                    this.f9758v = cVar;
                } else {
                    this.f9758v = eb.a.c.C(this.f9758v).s(cVar).o();
                }
                this.f9753q |= 16;
                return this;
            }

            public b t(eb.a.b bVar) {
                if ((this.f9753q & 1) != 1 || this.f9754r == eb.a.b.v()) {
                    this.f9754r = bVar;
                } else {
                    this.f9754r = eb.a.b.C(this.f9754r).s(bVar).o();
                }
                this.f9753q |= 1;
                return this;
            }

            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public b u(eb.a.d dVar) {
                if (dVar == eb.a.d.y()) {
                    return this;
                }
                if (dVar.F()) {
                    t(dVar.A());
                }
                if (dVar.I()) {
                    y(dVar.D());
                }
                if (dVar.G()) {
                    w(dVar.B());
                }
                if (dVar.H()) {
                    x(dVar.C());
                }
                if (dVar.E()) {
                    s(dVar.z());
                }
                l(j().h(dVar.f9744q));
                return this;
            }

            @Override
            public ib.i.b k(ib.i message) {
                return u((eb.a.d) message);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            public b v(ib.e eVar, g gVar) throws IOException {
                eb.a.d partial = null;
                try {
                    partial = (eb.a.d) eb.a.d.A.c(eVar, gVar);
                } catch (k exception) {
                    partial = (eb.a.d) exception.a();
                    throw exception;
                } finally {
                    if (partial != null) {
                        u(partial);
                    }
                }
                return this;
            }

            @Override
            public ib.p.a h(ib.e eVar, g gVar) throws IOException {
                return v(eVar, gVar);
            }

            public b w(eb.a.c cVar) {
                if ((this.f9753q & 4) != 4 || this.f9756t == eb.a.c.v()) {
                    this.f9756t = cVar;
                } else {
                    this.f9756t = eb.a.c.C(this.f9756t).s(cVar).o();
                }
                this.f9753q |= 4;
                return this;
            }

            public b x(eb.a.c cVar) {
                if ((this.f9753q & 8) != 8 || this.f9757u == eb.a.c.v()) {
                    this.f9757u = cVar;
                } else {
                    this.f9757u = eb.a.c.C(this.f9757u).s(cVar).o();
                }
                this.f9753q |= 8;
                return this;
            }

            public b y(eb.a.c cVar) {
                if ((this.f9753q & 2) != 2 || this.f9755s == eb.a.c.v()) {
                    this.f9755s = cVar;
                } else {
                    this.f9755s = eb.a.c.C(this.f9755s).s(cVar).o();
                }
                this.f9753q |= 2;
                return this;
            }
        }

        static {
            eb.a.d dVar = new eb.a.d(true);
            f9743z = dVar;
            dVar.J();
        }

        private void J() {
            this.f9746s = eb.a.b.v();
            this.f9747t = eb.a.c.v();
            this.f9748u = eb.a.c.v();
            this.f9749v = eb.a.c.v();
            this.f9750w = eb.a.c.v();
        }

        public static b K() {
            return b.q();
        }

        public static b L(eb.a.d dVar) {
            return K().u(dVar);
        }

        public static eb.a.d y() {
            return f9743z;
        }

        public eb.a.b A() {
            return this.f9746s;
        }

        public eb.a.c B() {
            return this.f9748u;
        }

        public eb.a.c C() {
            return this.f9749v;
        }

        public eb.a.c D() {
            return this.f9747t;
        }

        public boolean E() {
            return (this.f9745r & 16) == 16;
        }

        public boolean F() {
            return (this.f9745r & 1) == 1;
        }

        public boolean G() {
            return (this.f9745r & 4) == 4;
        }

        public boolean H() {
            return (this.f9745r & 8) == 8;
        }

        public boolean I() {
            return (this.f9745r & 2) == 2;
        }

        @Override // ib.p
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public b c() {
            return K();
        }

        @Override // ib.p
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public b f() {
            return L(this);
        }

        @Override // ib.p
        public int b() {
            int i10 = this.f9752y;
            if (i10 != -1) {
                return i10;
            }
            int iR = (this.f9745r & 1) == 1 ? ib.f.r(1, this.f9746s) : 0;
            if ((this.f9745r & 2) == 2) {
                iR += ib.f.r(2, this.f9747t);
            }
            if ((this.f9745r & 4) == 4) {
                iR += ib.f.r(3, this.f9748u);
            }
            if ((this.f9745r & 8) == 8) {
                iR += ib.f.r(4, this.f9749v);
            }
            if ((this.f9745r & 16) == 16) {
                iR += ib.f.r(5, this.f9750w);
            }
            int size = iR + this.f9744q.size();
            this.f9752y = size;
            return size;
        }

        @Override // ib.q
        public final boolean d() {
            byte b10 = this.f9751x;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f9751x = (byte) 1;
            return true;
        }

        @Override // ib.p
        public void g(ib.f fVar) throws IOException {
            b();
            if ((this.f9745r & 1) == 1) {
                fVar.c0(1, this.f9746s);
            }
            if ((this.f9745r & 2) == 2) {
                fVar.c0(2, this.f9747t);
            }
            if ((this.f9745r & 4) == 4) {
                fVar.c0(3, this.f9748u);
            }
            if ((this.f9745r & 8) == 8) {
                fVar.c0(4, this.f9749v);
            }
            if ((this.f9745r & 16) == 16) {
                fVar.c0(5, this.f9750w);
            }
            fVar.h0(this.f9744q);
        }

        public eb.a.c z() {
            return this.f9750w;
        }

        private d(i.b bVar) {
            super(bVar);
            this.f9751x = (byte) -1;
            this.f9752y = -1;
            this.f9744q = bVar.j();
        }

        private d(boolean z10) {
            this.f9751x = (byte) -1;
            this.f9752y = -1;
            this.f9744q = ib.d.f12023p;
        }

        private <T extends Throwable> d(ib.e eVar, g gVar) throws T {
            this.f9751x = (byte) -1;
            this.f9752y = -1;
            J();
            ib.d.b bVarW = ib.d.w();
            ib.f fVarI = ib.f.I(bVarW, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iJ = eVar.J();
                        if (iJ != 0) {
                            if (iJ == 10) {
                                eb.a.b.C0162b c0162bF = (this.f9745r & 1) == 1 ? this.f9746s.f() : null;
                                eb.a.b bVar = (eb.a.b) eVar.t(eb.a.b.f9722x, gVar);
                                this.f9746s = bVar;
                                if (c0162bF != null) {
                                    c0162bF.s(bVar);
                                    this.f9746s = c0162bF.o();
                                }
                                this.f9745r |= 1;
                            } else if (iJ == 18) {
                                eb.a.c.b bVarF = (this.f9745r & 2) == 2 ? this.f9747t.f() : null;
                                eb.a.c cVar = (eb.a.c) eVar.t(eb.a.c.f9733x, gVar);
                                this.f9747t = cVar;
                                if (bVarF != null) {
                                    bVarF.s(cVar);
                                    this.f9747t = bVarF.o();
                                }
                                this.f9745r |= 2;
                            } else if (iJ == 26) {
                                eb.a.c.b bVarF2 = (this.f9745r & 4) == 4 ? this.f9748u.f() : null;
                                eb.a.c cVar2 = (eb.a.c) eVar.t(eb.a.c.f9733x, gVar);
                                this.f9748u = cVar2;
                                if (bVarF2 != null) {
                                    bVarF2.k(cVar2);
                                    this.f9748u = bVarF2.o();
                                }
                                this.f9745r |= 4;
                            } else if (iJ == 34) {
                                eb.a.c.b bVarF3 = (this.f9745r & 8) == 8 ? this.f9749v.f() : null;
                                eb.a.c cVar3 = (eb.a.c) eVar.t(eb.a.c.f9733x, gVar);
                                this.f9749v = cVar3;
                                if (bVarF3 != null) {
                                    bVarF3.k(cVar3);
                                    this.f9749v = bVarF3.o();
                                }
                                this.f9745r |= 8;
                            } else if (iJ != 42) {
                                if (!p(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                eb.a.c.b bVarF4 = (this.f9745r & 16) == 16 ? this.f9750w.f() : null;
                                eb.a.c cVar4 = (eb.a.c) eVar.t(eb.a.c.f9733x, gVar);
                                this.f9750w = cVar4;
                                if (bVarF4 != null) {
                                    bVarF4.k(cVar4);
                                    this.f9750w = bVarF4.o();
                                }
                                this.f9745r |= 16;
                            }
                        }
                        z10 = true;
                    } catch (Throwable th) {
                        try {
                            fVarI.H();
                        } catch (IOException unused) {
                        } finally {
                            this.f9744q = bVarW.f();
                        }
                        m();
                        throw th;
                    }
                } catch (k e10) {
                    throw (T) e10.i(this);
                } catch (IOException e11) {
                    throw (T) new k(e11.getMessage()).i(this);
                }
            }
            try {
                fVarI.H();
            } catch (IOException unused2) {
            } finally {
                this.f9744q = bVarW.f();
            }
            m();
        }
    }
}
