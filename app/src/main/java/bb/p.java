package bb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends ib.i { // ABI lowering: restore ib/q on emitted Lbb/p; metadata; do not ship raw.

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final p f6639u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static ib.r f6640v = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ib.d f6641q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f6642r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte f6643s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6644t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public bb.p j(ib.e eVar, ib.g gVar) throws ib.k {
            return new bb.p(eVar, gVar);
        }

@Override
            public Object c(ib.e eVar, ib.g gVar) throws ib.k {
                return j(eVar, gVar);
            }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.b { // ABI lowering: restore ib/q on emitted Lbb/p$b; metadata; do not ship raw.

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6645q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List f6646r = Collections.EMPTY_LIST;

        private b() {
            s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        private void r() {
            if ((this.f6645q & 1) != 1) {
                this.f6646r = new ArrayList(this.f6646r);
                this.f6645q |= 1;
            }
        }

        private void s() {
        }

        public bb.p n() {
            p pVarO = o();
            if (pVarO.d()) {
                return pVarO;
            }
            throw ib.a.AbstractC0213a.i(pVarO);
        }

        @Override
        public ib.p build() {
            return n();
        }

        public bb.p o() {
            p pVar = new p(this);
            if ((this.f6645q & 1) == 1) {
                this.f6646r = Collections.unmodifiableList(this.f6646r);
                this.f6645q &= -2;
            }
            pVar.f6642r = this.f6646r;
            return pVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b p() {
            return q().t(o());
        }

        @Override
        public Object clone() {
            return p();
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b t(bb.p pVar) {
            if (pVar == bb.p.u()) {
                return this;
            }
            if (!pVar.f6642r.isEmpty()) {
                if (this.f6646r.isEmpty()) {
                    this.f6646r = pVar.f6642r;
                    this.f6645q &= -2;
                } else {
                    r();
                    this.f6646r.addAll(pVar.f6642r);
                }
            }
            l(j().h(pVar.f6641q));
            return this;
        }

        @Override
        public ib.i.b k(ib.i message) {
            return t((bb.p) message);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
    public b u(ib.e eVar, ib.g gVar) throws IOException {
        bb.p partial = null;
        try {
            partial = (bb.p) bb.p.f6640v.c(eVar, gVar);
        } catch (ib.k exception) {
            partial = (bb.p) exception.a();
            throw exception;
        } finally {
            if (partial != null) {
                t(partial);
            }
        }
        return this;
    }

    @Override
    public ib.p.a h(ib.e eVar, ib.g gVar) throws IOException {
        return u(eVar, gVar);
    }
    }

    static {
        p pVar = new p(true);
        f6639u = pVar;
        pVar.x();
    }

    public static p u() {
        return f6639u;
    }

    private void x() {
        this.f6642r = Collections.EMPTY_LIST;
    }

    public static b y() {
        return b.q();
    }

    public static b z(p pVar) {
        return y().t(pVar);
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
        int i10 = this.f6644t;
        if (i10 != -1) {
            return i10;
        }
        int iR = 0;
        for (int i11 = 0; i11 < this.f6642r.size(); i11++) {
            iR += ib.f.r(1, (ib.p) this.f6642r.get(i11));
        }
        int size = iR + this.f6641q.size();
        this.f6644t = size;
        return size;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.f6643s;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < w(); i10++) {
            if (!v(i10).d()) {
                this.f6643s = (byte) 0;
                return false;
            }
        }
        this.f6643s = (byte) 1;
        return true;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        for (int i10 = 0; i10 < this.f6642r.size(); i10++) {
            fVar.c0(1, (ib.p) this.f6642r.get(i10));
        }
        fVar.h0(this.f6641q);
    }

    public c v(int i10) {
        return (c) this.f6642r.get(i10);
    }

    public int w() {
        return this.f6642r.size();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends ib.i { // ABI lowering: restore ib/q on emitted Lbb/p$c; metadata; do not ship raw.

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final bb.p.c f6647x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static ib.r f6648y = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private ib.d f6649q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f6650r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f6651s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f6652t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private EnumC0109c f6653u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private byte f6654v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f6655w;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a extends ib.b {
            a() {
            }
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public bb.p.c j(ib.e eVar, ib.g gVar) throws ib.k {
                return new bb.p.c(eVar, gVar);
            }

@Override
            public Object c(ib.e eVar, ib.g gVar) throws ib.k {
                return j(eVar, gVar);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b extends ib.i.b { // ABI lowering: restore ib/q on emitted Lbb/p$c$b; metadata; do not ship raw.

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private int f6656q;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private int f6658s;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f6657r = -1;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private EnumC0109c f6659t = EnumC0109c.PACKAGE;

            private b() {
                r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b q() {
                return new b();
            }

            private void r() {
            }

            public bb.p.c n() {
                bb.p.c cVarO = o();
                if (cVarO.d()) {
                    return cVarO;
                }
                throw ib.a.AbstractC0213a.i(cVarO);
            }

            @Override
            public ib.p build() {
                return n();
            }

            public bb.p.c o() {
                bb.p.c cVar = new bb.p.c(this);
                int i10 = this.f6656q;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f6651s = this.f6657r;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f6652t = this.f6658s;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                cVar.f6653u = this.f6659t;
                cVar.f6650r = i11;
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
            public b s(bb.p.c cVar) {
                if (cVar == bb.p.c.w()) {
                    return this;
                }
                if (cVar.B()) {
                    v(cVar.y());
                }
                if (cVar.C()) {
                    w(cVar.z());
                }
                if (cVar.A()) {
                    u(cVar.x());
                }
                l(j().h(cVar.f6649q));
                return this;
            }

            @Override
            public ib.i.b k(ib.i message) {
                return s((bb.p.c) message);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            public b t(ib.e eVar, ib.g gVar) throws IOException {
                bb.p.c partial = null;
                try {
                    partial = (bb.p.c) bb.p.c.f6648y.c(eVar, gVar);
                } catch (ib.k exception) {
                    partial = (bb.p.c) exception.a();
                    throw exception;
                } finally {
                    if (partial != null) {
                        s(partial);
                    }
                }
                return this;
            }

            @Override
            public ib.p.a h(ib.e eVar, ib.g gVar) throws IOException {
                return t(eVar, gVar);
            }

            public b u(EnumC0109c enumC0109c) {
                enumC0109c.getClass();
                this.f6656q |= 4;
                this.f6659t = enumC0109c;
                return this;
            }

            public b v(int i10) {
                this.f6656q |= 1;
                this.f6657r = i10;
                return this;
            }

            public b w(int i10) {
                this.f6656q |= 2;
                this.f6658s = i10;
                return this;
            }
        }

        /* JADX INFO: renamed from: bb.p$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public enum EnumC0109c implements ib.j.a {
            CLASS(0, 0),
            PACKAGE(1, 1),
            LOCAL(2, 2);


            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private static ib.j.b f6663t = new a();

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private final int f6665p;

            /* JADX INFO: renamed from: bb.p$c$c$a */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static class a implements ib.j.b {
                a() {
                }

                @Override // ib.j.b
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public EnumC0109c a(int i10) {
                    return EnumC0109c.a(i10);
                }
            }

            EnumC0109c(int i10, int i11) {
                this.f6665p = i11;
            }

            public static EnumC0109c a(int i10) {
                if (i10 == 0) {
                    return CLASS;
                }
                if (i10 == 1) {
                    return PACKAGE;
                }
                if (i10 != 2) {
                    return null;
                }
                return LOCAL;
            }

            @Override // ib.j.a
            public final int b() {
                return this.f6665p;
            }
        }

        static {
            bb.p.c cVar = new bb.p.c(true);
            f6647x = cVar;
            cVar.D();
        }

        private void D() {
            this.f6651s = -1;
            this.f6652t = 0;
            this.f6653u = EnumC0109c.PACKAGE;
        }

        public static b E() {
            return b.q();
        }

        public static b F(bb.p.c cVar) {
            return E().s(cVar);
        }

        public static bb.p.c w() {
            return f6647x;
        }

        public boolean A() {
            return (this.f6650r & 4) == 4;
        }

        public boolean B() {
            return (this.f6650r & 1) == 1;
        }

        public boolean C() {
            return (this.f6650r & 2) == 2;
        }

        @Override // ib.p
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public b c() {
            return E();
        }

        @Override // ib.p
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public b f() {
            return F(this);
        }

        @Override // ib.p
        public int b() {
            int i10 = this.f6655w;
            if (i10 != -1) {
                return i10;
            }
            int iO = (this.f6650r & 1) == 1 ? ib.f.o(1, this.f6651s) : 0;
            if ((this.f6650r & 2) == 2) {
                iO += ib.f.o(2, this.f6652t);
            }
            if ((this.f6650r & 4) == 4) {
                iO += ib.f.h(3, this.f6653u.b());
            }
            int size = iO + this.f6649q.size();
            this.f6655w = size;
            return size;
        }

        @Override // ib.q
        public final boolean d() {
            byte b10 = this.f6654v;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (C()) {
                this.f6654v = (byte) 1;
                return true;
            }
            this.f6654v = (byte) 0;
            return false;
        }

        @Override // ib.p
        public void g(ib.f fVar) throws IOException {
            b();
            if ((this.f6650r & 1) == 1) {
                fVar.Z(1, this.f6651s);
            }
            if ((this.f6650r & 2) == 2) {
                fVar.Z(2, this.f6652t);
            }
            if ((this.f6650r & 4) == 4) {
                fVar.R(3, this.f6653u.b());
            }
            fVar.h0(this.f6649q);
        }

        public EnumC0109c x() {
            return this.f6653u;
        }

        public int y() {
            return this.f6651s;
        }

        public int z() {
            return this.f6652t;
        }

        private c(ib.i.b bVar) {
            super(bVar);
            this.f6654v = (byte) -1;
            this.f6655w = -1;
            this.f6649q = bVar.j();
        }

        private c(boolean z10) {
            this.f6654v = (byte) -1;
            this.f6655w = -1;
            this.f6649q = ib.d.f12023p;
        }

        private c(ib.e eVar, ib.g gVar) throws ib.k {
            this.f6654v = (byte) -1;
            this.f6655w = -1;
            D();
            ib.d.b bVarW = ib.d.w();
            ib.f fVarI = ib.f.I(bVarW, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        try {
                            int iJ = eVar.J();
                            if (iJ != 0) {
                                if (iJ == 8) {
                                    this.f6650r |= 1;
                                    this.f6651s = eVar.r();
                                } else if (iJ == 16) {
                                    this.f6650r |= 2;
                                    this.f6652t = eVar.r();
                                } else if (iJ != 24) {
                                    if (!p(eVar, fVarI, gVar, iJ)) {
                                    }
                                } else {
                                    int iM = eVar.m();
                                    EnumC0109c enumC0109cA = EnumC0109c.a(iM);
                                    if (enumC0109cA == null) {
                                        fVarI.n0(iJ);
                                        fVarI.n0(iM);
                                    } else {
                                        this.f6650r |= 4;
                                        this.f6653u = enumC0109cA;
                                    }
                                }
                            }
                            z10 = true;
                        } catch (ib.k e10) {
                            throw e10.i(this);
                        }
                    } catch (IOException e11) {
                        throw new ib.k(e11.getMessage()).i(this);
                    }
                } catch (Throwable th) {
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f6649q = bVarW.f();
                    }
                    m();
                    throw th;
                }
            }
            try {
                fVarI.H();
            } catch (IOException unused2) {
            } finally {
                this.f6649q = bVarW.f();
            }
            m();
        }
    }

    private p(ib.i.b bVar) {
        super(bVar);
        this.f6643s = (byte) -1;
        this.f6644t = -1;
        this.f6641q = bVar.j();
    }

    private p(boolean z10) {
        this.f6643s = (byte) -1;
        this.f6644t = -1;
        this.f6641q = ib.d.f12023p;
    }

    private p(ib.e eVar, ib.g gVar) throws ib.k {
        this.f6643s = (byte) -1;
        this.f6644t = -1;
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
                                    this.f6642r = new ArrayList();
                                    z11 = true;
                                }
                                this.f6642r.add(eVar.t(c.f6648y, gVar));
                            }
                        }
                        z10 = true;
                    } catch (ib.k e10) {
                        throw e10.i(this);
                    }
                } catch (IOException e11) {
                    throw new ib.k(e11.getMessage()).i(this);
                }
            } catch (Throwable th) {
                if (z11) {
                    this.f6642r = Collections.unmodifiableList(this.f6642r);
                }
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f6641q = bVarW.f();
                }
                m();
                throw th;
            }
        }
        if (z11) {
            this.f6642r = Collections.unmodifiableList(this.f6642r);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6641q = bVarW.f();
        }
        m();
    }
}
