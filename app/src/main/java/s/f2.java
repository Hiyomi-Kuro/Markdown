package s;

import java.util.List;
import x0.a5;
import x0.g4;
import x0.n5;
import x0.r4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2 f17684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f2 f17685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x0.g2 f17687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x0.g2 f17688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x0.f2 f17689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x0.f2 f17690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x0.g2 f17691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final h1.b0 f17692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final h1.b0 f17693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final x0.g2 f17694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f17695l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final n5 f17696m;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
        Object a();

        boolean b(Object obj, Object obj2);

        Object c();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f17697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f17698b;

        public b(Object obj, Object obj2) {
            this.f17697a = obj;
            this.f17698b = obj2;
        }

        @Override // s.f2.a
        public Object a() {
            return this.f17697a;
        }

        @Override // s.f2.a
        public /* synthetic */ boolean b(Object obj, Object obj2) {
            return e2.a(this, obj, obj2);
        }

        @Override // s.f2.a
        public Object c() {
            return this.f17698b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m9.t.a(a(), aVar.a()) && m9.t.a(c(), aVar.c());
        }

        public int hashCode() {
            Object objA = a();
            int iHashCode = (objA != null ? objA.hashCode() : 0) * 31;
            Object objC = c();
            return iHashCode + (objC != null ? objC.hashCode() : 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class c implements n5 {
        private __NativeAlias_t_a0f149 A;
        private final x0.f2 B;
        private boolean C;
        private final i0 D;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final q2 f17699p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f17700q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final x0.g2 f17701r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final l1 f17702s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final x0.g2 f17703t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final x0.g2 f17704u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private z1 f17705v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final x0.g2 f17706w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final x0.b2 f17707x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f17708y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final x0.g2 f17709z;

        public c(Object obj, __NativeAlias_t_a0f149 tVar, q2 q2Var, String str) {
            Object objM;
            this.f17699p = q2Var;
            this.f17700q = str;
            this.f17701r = x0.a5.f(obj, x0.a5.n());
            l1 l1VarH = m.h(0.0f, 0.0f, null, 7, null);
            this.f17702s = l1VarH;
            this.f17703t = x0.a5.f(l1VarH, x0.a5.n());
            this.f17704u = x0.a5.f(new z1(j(), q2Var, obj, p(), tVar), x0.a5.n());
            this.f17706w = x0.a5.f(Boolean.TRUE, x0.a5.n());
            this.f17707x = x0.b3.a(-1.0f);
            this.f17709z = x0.a5.f(obj, x0.a5.n());
            this.A = tVar;
            this.B = r4.a(e().b());
            Float f10 = (Float) a4.h().get(q2Var);
            if (f10 != null) {
                float fFloatValue = f10.floatValue();
                __NativeAlias_t_a0f149 tVar2 = (__NativeAlias_t_a0f149) q2Var.a().m(obj);
                int iB = tVar2.b();
                for (int i10 = 0; i10 < iB; i10++) {
                    tVar2.e(i10, fFloatValue);
                }
                objM = this.f17699p.b().m(tVar2);
            } else {
                objM = null;
            }
            this.D = m.h(0.0f, 0.0f, objM, 3, null);
        }

        private final void A(Object obj) {
            this.f17701r.setValue(obj);
        }

        private final void C(Object obj, boolean z10) {
            z1 z1Var = this.f17705v;
            if (m9.t.a(z1Var != null ? z1Var.g() : null, p())) {
                v(new z1(this.D, this.f17699p, obj, obj, u.g(this.A)));
                this.f17708y = true;
                x(e().b());
                return;
            }
            l lVarJ = (!z10 || this.C || (j() instanceof l1)) ? j() : this.D;
            if (f2.this.o() > 0) {
                lVarJ = m.c(lVarJ, f2.this.o());
            }
            v(new z1(lVarJ, this.f17699p, obj, p(), this.A));
            x(e().b());
            this.f17708y = false;
            f2.this.w();
        }

        static /* synthetic */ void D(c cVar, Object obj, boolean z10, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                obj = cVar.getValue();
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            cVar.C(obj, z10);
        }

        private final Object p() {
            return this.f17701r.getValue();
        }

        private final void v(z1 z1Var) {
            this.f17704u.setValue(z1Var);
        }

        private final void w(i0 i0Var) {
            this.f17703t.setValue(i0Var);
        }

        public void B(Object obj) {
            this.f17709z.setValue(obj);
        }

        public final void E(Object obj, Object obj2, i0 i0Var) {
            A(obj2);
            w(i0Var);
            if (m9.t.a(e().i(), obj) && m9.t.a(e().g(), obj2)) {
                return;
            }
            D(this, obj, false, 2, null);
        }

        public final void F(Object obj, i0 i0Var) {
            if (this.f17708y) {
                z1 z1Var = this.f17705v;
                if (m9.t.a(obj, z1Var != null ? z1Var.g() : null)) {
                    return;
                }
            }
            if (m9.t.a(p(), obj) && m() == -1.0f) {
                return;
            }
            A(obj);
            w(i0Var);
            C(m() == -3.0f ? obj : getValue(), !r());
            y(m() == -3.0f);
            if (m() >= 0.0f) {
                B(e().f((long) (e().b() * m())));
            } else if (m() == -3.0f) {
                B(obj);
            }
            this.f17708y = false;
            z(-1.0f);
        }

        public final z1 e() {
            return (z1) this.f17704u.getValue();
        }

        @Override // x0.n5
        public Object getValue() {
            return this.f17709z.getValue();
        }

        public final i0 j() {
            return (i0) this.f17703t.getValue();
        }

        public final long l() {
            return this.B.a();
        }

        public final float m() {
            return this.f17707x.b();
        }

        public final boolean r() {
            return ((Boolean) this.f17706w.getValue()).booleanValue();
        }

        public final void s(long j10, boolean z10) {
            if (z10) {
                j10 = e().b();
            }
            B(e().f(j10));
            this.A = e().d(j10);
            if (e().e(j10)) {
                y(true);
            }
        }

        public final void t() {
            z(-2.0f);
        }

        public String toString() {
            return "current value: " + getValue() + ", target: " + p() + ", spec: " + j();
        }

        public final void u(long j10) {
            if (m() == -1.0f) {
                this.C = true;
                if (m9.t.a(e().g(), e().i())) {
                    B(e().g());
                } else {
                    B(e().f(j10));
                    this.A = e().d(j10);
                }
            }
        }

        public final void x(long j10) {
            this.B.i(j10);
        }

        public final void y(boolean z10) {
            this.f17706w.setValue(Boolean.valueOf(z10));
        }

        public final void z(float f10) {
            this.f17707x.g(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class d extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        float f17710t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f17711u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f17712v;

        d(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 F(f2 f2Var, float f10, long j10) {
            if (!f2Var.v()) {
                f2Var.y(j10, f10);
            }
            return y8.n0.f23721a;
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object E(oc.j0 j0Var, c9.e eVar) {
            return ((d) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return E((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            d dVar = f2.this.new d(eVar);
            dVar.f17712v = obj;
            return dVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            final float fB;
            oc.j0 j0Var;
            Object objF = d9.b.f();
            int i10 = this.f17711u;
            if (i10 == 0) {
                y8.y.b(obj);
                oc.j0 j0Var2 = (oc.j0) this.f17712v;
                fB = y1.B(j0Var2.getCoroutineContext());
                j0Var = j0Var2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fB = this.f17710t;
                j0Var = (oc.j0) this.f17712v;
                y8.y.b(obj);
            }
            while (oc.k0.h(j0Var)) {
                final f2 f2Var = f2.this;
                l9.l lVar = new l9.l() { // from class: s.g2
                    @Override // l9.l
                    public final Object m(Object obj2) {
                        return f2.d.F(f2Var, fB, ((Long) obj2).longValue());
                    }
                };
                this.f17712v = j0Var;
                this.f17710t = fB;
                this.f17711u = 1;
                if (x0.w1.c(lVar, this) == objF) {
                    return objF;
                }
            }
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e implements x0.__NativeAlias_x0_2c7c1a {

        public void a() {
        }
    }

    public f2(o2 o2Var, f2 f2Var, String str) {
        this.f17684a = o2Var;
        this.f17685b = f2Var;
        this.f17686c = str;
        this.f17687d = x0.a5.f(n(), x0.a5.n());
        this.f17688e = x0.a5.f(new b(n(), n()), x0.a5.n());
        this.f17689f = r4.a(0L);
        this.f17690g = r4.a(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.f17691h = x0.a5.f(bool, x0.a5.n());
        this.f17692i = a5.e();
        this.f17693j = a5.e();
        this.f17694k = x0.a5.f(bool, x0.a5.n());
        this.f17696m = a5.c(new l9.a() { // from class: s.d2
            @Override // l9.a
            public final Object b() {
                return Long.valueOf(f2.J(f2.this));
            }
        });
        o2Var.e(this);
    }

    private final void E(a aVar) {
        this.f17688e.setValue(aVar);
    }

    private final void H(boolean z10) {
        this.f17691h.setValue(Boolean.valueOf(z10));
    }

    private final void I(long j10) {
        this.f17689f.i(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long J(f2 f2Var) {
        return f2Var.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(f2 f2Var) {
        return !m9.t.a(f2Var.r(), f2Var.n()) || f2Var.u() || f2Var.s();
    }

    private static final boolean i(n5 n5Var) {
        return ((Boolean) n5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0.__NativeAlias_x0_2c7c1a j(oc.j0 j0Var, f2 f2Var, x0.__NativeAlias_y0_2c7c1a y0Var) {
        oc.k.d(j0Var, null, oc.l0.UNDISPATCHED, f2Var.new d(null), 1, null);
        return new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 k(f2 f2Var, Object obj, int i10, x0.o oVar, int i11) {
        f2Var.g(obj, oVar, x0.l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    private final long l() {
        h1.b0 b0Var = this.f17692i;
        int size = b0Var.size();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            jMax = Math.max(jMax, ((c) b0Var.get(i10)).l());
        }
        h1.b0 b0Var2 = this.f17693j;
        int size2 = b0Var2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            jMax = Math.max(jMax, ((f2) b0Var2.get(i11)).l());
        }
        return jMax;
    }

    private final boolean s() {
        return ((Boolean) this.f17691h.getValue()).booleanValue();
    }

    private final long t() {
        return this.f17689f.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        H(true);
        if (v()) {
            h1.b0 b0Var = this.f17692i;
            int size = b0Var.size();
            long jMax = 0;
            for (int i10 = 0; i10 < size; i10++) {
                c cVar = (c) b0Var.get(i10);
                jMax = Math.max(jMax, cVar.l());
                cVar.u(this.f17695l);
            }
            H(false);
        }
    }

    public final void A() {
        F(Long.MIN_VALUE);
        o2 o2Var = this.f17684a;
        if (o2Var instanceof b1) {
            ((b1) o2Var).c(r());
        }
        D(0L);
        this.f17684a.d(false);
        h1.b0 b0Var = this.f17693j;
        int size = b0Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((f2) b0Var.get(i10)).A();
        }
    }

    public final void B(long j10) {
        F(j10);
        this.f17684a.d(true);
    }

    public final void C(c cVar) {
        this.f17692i.remove(cVar);
    }

    public final void D(long j10) {
        if (this.f17685b == null) {
            I(j10);
        }
    }

    public final void F(long j10) {
        this.f17690g.i(j10);
    }

    public final void G(Object obj) {
        this.f17687d.setValue(obj);
    }

    public final void K(Object obj) {
        if (m9.t.a(r(), obj)) {
            return;
        }
        E(new b(r(), obj));
        if (!m9.t.a(n(), r())) {
            this.f17684a.c(r());
        }
        G(obj);
        if (!u()) {
            H(true);
        }
        h1.b0 b0Var = this.f17692i;
        int size = b0Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((c) b0Var.get(i10)).t();
        }
    }

    public final boolean f(c cVar) {
        return this.f17692i.add(cVar);
    }

    public final void g(final Object obj, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(-1493585151);
        if ((i10 & 6) == 0) {
            i11 = (((i10 & 8) == 0 ? oVarP.U(obj) : oVarP.l(obj)) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.U(this) ? 32 : 16;
        }
        if (oVarP.C((i11 & 19) != 18, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(-1493585151, i11, -1, "androidx.compose.animation.core.Transition.animateTo (Transition.kt:1180)");
            }
            if (v()) {
                oVarP.V(467781377);
                oVarP.K();
            } else {
                oVarP.V(466120769);
                K(obj);
                int i12 = i11 & 112;
                boolean z10 = i12 == 32;
                Object objG = oVarP.g();
                if (z10 || objG == x0.o.f22761a.a()) {
                    objG = a5.c(new l9.a() { // from class: s.a2
                        @Override // l9.a
                        public final Object b() {
                            return Boolean.valueOf(f2.h(f2.this));
                        }
                    });
                    oVarP.L(objG);
                }
                if (i((n5) objG)) {
                    oVarP.V(466528884);
                    Object objG2 = oVarP.g();
                    x0.o.a aVar = x0.o.f22761a;
                    if (objG2 == aVar.a()) {
                        objG2 = x0.b1.g(c9.j.f7120p, oVarP);
                        oVarP.L(objG2);
                    }
                    final oc.j0 j0Var = (oc.j0) objG2;
                    boolean zL = oVarP.l(j0Var) | (i12 == 32);
                    Object objG3 = oVarP.g();
                    if (zL || objG3 == aVar.a()) {
                        objG3 = new l9.l() { // from class: s.b2
                            @Override // l9.l
                            public final Object m(Object obj2) {
                                return f2.j(j0Var, f2.this, (x0.__NativeAlias_y0_2c7c1a) obj2);
                            }
                        };
                        oVarP.L(objG3);
                    }
                    x0.b1.a(j0Var, this, (l9.l) objG3, oVarP, i12);
                    oVarP.K();
                } else {
                    oVarP.V(467771457);
                    oVarP.K();
                }
                oVarP.K();
            }
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: s.c2
                @Override // l9.p
                public final Object u(Object obj2, Object obj3) {
                    return f2.k(f2.this, obj, i10, (x0.o) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public final List m() {
        return this.f17692i;
    }

    public final Object n() {
        return this.f17684a.a();
    }

    public final long o() {
        f2 f2Var = this.f17685b;
        return f2Var != null ? f2Var.o() : t();
    }

    public final a p() {
        return (a) this.f17688e.getValue();
    }

    public final long q() {
        return this.f17690g.a();
    }

    public final Object r() {
        return this.f17687d.getValue();
    }

    public String toString() {
        List listM = m();
        int size = listM.size();
        String str = "Transition animation values: ";
        for (int i10 = 0; i10 < size; i10++) {
            str = str + ((c) listM.get(i10)) + ", ";
        }
        return str;
    }

    public final boolean u() {
        return q() != Long.MIN_VALUE;
    }

    public final boolean v() {
        return ((Boolean) this.f17694k.getValue()).booleanValue();
    }

    public final void x() {
        A();
        this.f17684a.f();
    }

    public final void y(long j10, float f10) {
        if (q() == Long.MIN_VALUE) {
            B(j10);
        }
        long jQ = j10 - q();
        if (f10 != 0.0f) {
            jQ = o9.a.c(jQ / ((double) f10));
        }
        D(jQ);
        z(jQ, f10 == 0.0f);
    }

    public final void z(long j10, boolean z10) {
        boolean z11 = true;
        if (q() == Long.MIN_VALUE) {
            B(j10);
        } else if (!this.f17684a.b()) {
            this.f17684a.d(true);
        }
        H(false);
        h1.b0 b0Var = this.f17692i;
        int size = b0Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = (c) b0Var.get(i10);
            if (!cVar.r()) {
                cVar.s(j10, z10);
            }
            if (!cVar.r()) {
                z11 = false;
            }
        }
        h1.b0 b0Var2 = this.f17693j;
        int size2 = b0Var2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            f2 f2Var = (f2) b0Var2.get(i11);
            if (!m9.t.a(f2Var.r(), f2Var.n())) {
                f2Var.z(j10, z10);
            }
            if (!m9.t.a(f2Var.r(), f2Var.n())) {
                z11 = false;
            }
        }
        if (z11) {
            A();
        }
    }

    public f2(Object obj, String str) {
        this(new b1(obj), null, str);
    }
}
