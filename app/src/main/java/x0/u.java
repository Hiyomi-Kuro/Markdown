package x0;

import c.j0;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class u implements o {
    private boolean A;
    private int C;
    private int D;
    private boolean E;
    private final c F;
    private final ArrayList G;
    private boolean H;
    private boolean I;
    private i4 J;
    private j4 K;
    private m4 L;
    private boolean M;
    private z2 N;
    private y0.a O;
    private final y0.b P;
    private b Q;
    private y0.c R;
    private h4 S;
    private final j1.h T;
    private final c9.i U;
    private boolean V;
    private long W;
    private j1.e X;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f22876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f22877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j4 f22878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f22879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private y0.a f22880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private y0.a f22881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final m0 f22882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d0 f22883i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private x2 f22885k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f22886l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22887m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22888n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int[] f22890p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p.d0 f22891q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f22892r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f22893s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f22894t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p.f0 f22898x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f22899y;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayList f22884j = m5.c(null, 1, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final i1 f22889o = new i1();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final List f22895u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final i1 f22896v = new i1();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private z2 f22897w = f1.m.a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final i1 f22900z = new i1();
    private int B = -1;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements e4 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final __NativeAlias_u_b f22901p;

        public a(__NativeAlias_u_b bVar) {
            this.f22901p = bVar;
        }

        public final __NativeAlias_u_b a() {
            return this.f22901p;
        }

        @Override // x0.a4
        public void e() {
            this.f22901p.w();
        }

        @Override // x0.a4
        public void g() {
            this.f22901p.w();
        }

        @Override // x0.a4
        public void h() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class __NativeAlias_u_b extends a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f22902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f22903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f22904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final m0 f22905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Set f22906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Set f22907f = new LinkedHashSet();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final g2 f22908g = a5.f(f1.m.a(), a5.k());

        public __NativeAlias_u_b(long j10, boolean z10, boolean z11, m0 m0Var) {
            this.f22902a = j10;
            this.f22903b = z10;
            this.f22904c = z11;
            this.f22905d = m0Var;
        }

        private final z2 y() {
            return (z2) this.f22908g.getValue();
        }

        private final void z(z2 z2Var) {
            this.f22908g.setValue(z2Var);
        }

        public final void A(z2 z2Var) {
            z(z2Var);
        }

        @Override // x0.a0
        public void a(r0 r0Var, l9.p pVar) {
            u.this.f22877c.a(r0Var, pVar);
        }

        @Override // x0.a0
        public p.a1 b(r0 r0Var, h4 h4Var, l9.p pVar) {
            return u.this.f22877c.b(r0Var, h4Var, pVar);
        }

        @Override // x0.a0
        public void c() {
            u.this.C--;
        }

        @Override // x0.a0
        public boolean d() {
            return u.this.f22877c.d();
        }

        @Override // x0.a0
        public boolean e() {
            return this.f22903b;
        }

        @Override // x0.a0
        public boolean f() {
            return this.f22904c;
        }

        @Override // x0.a0
        public long g() {
            return this.f22902a;
        }

        @Override // x0.a0
        public z h() {
            return u.this.H0();
        }

        @Override // x0.a0
        public z2 i() {
            return y();
        }

        @Override // x0.a0
        public c9.i j() {
            return u.this.f22877c.j();
        }

        @Override // x0.a0
        public m0 k() {
            return this.f22905d;
        }

        @Override // x0.a0
        public void l(z1 z1Var) {
            u.this.f22877c.l(z1Var);
        }

        @Override // x0.a0
        public void m(r0 r0Var) {
            u.this.f22877c.m(u.this.H0());
            u.this.f22877c.m(r0Var);
        }

        @Override // x0.a0
        public y1 n(z1 z1Var) {
            return u.this.f22877c.n(z1Var);
        }

        @Override // x0.a0
        public p.a1 o(r0 r0Var, h4 h4Var, p.a1 a1Var) {
            return u.this.f22877c.o(r0Var, h4Var, a1Var);
        }

        @Override // x0.a0
        public void p(Set set) {
            Set hashSet = this.f22906e;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.f22906e = hashSet;
            }
            hashSet.add(set);
        }

        @Override // x0.a0
        public void q(o oVar) {
            m9.t.c(oVar, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
            super.q((u) oVar);
            this.f22907f.add(oVar);
        }

        @Override // x0.a0
        public void r(k3 k3Var) {
            u.this.f22877c.r(k3Var);
        }

        @Override // x0.a0
        public void s(r0 r0Var) {
            u.this.f22877c.s(r0Var);
        }

        @Override // x0.a0
        public void t() {
            u.this.C++;
        }

        @Override // x0.a0
        public void u(o oVar) {
            Set<Set> set = this.f22906e;
            if (set != null) {
                for (Set set2 : set) {
                    m9.t.c(oVar, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                    set2.remove(((u) oVar).f22878d);
                }
            }
            m9.v0.a(this.f22907f).remove(oVar);
        }

        @Override // x0.a0
        public void v(r0 r0Var) {
            u.this.f22877c.v(r0Var);
        }

        public final void w() {
            if (this.f22907f.isEmpty()) {
                return;
            }
            Set set = this.f22906e;
            if (set != null) {
                for (u uVar : (java.lang.Iterable<u>) this.f22907f) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(uVar.f22878d);
                    }
                }
            }
            this.f22907f.clear();
        }

        public final Set x() {
            return this.f22907f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements v0 {
        final u a;

        c(u uVar) {
            this.a = uVar;
        }

        @Override // x0.v0
        public void a(u0 u0Var) {
            this.a.C++;
        }

        @Override // x0.v0
        public void b(u0 u0Var) {
            this.a.C--;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Object f22911p;

        d(x1 x1Var, Object obj) {
            this.f22911p = obj;
        }

        public final void a(o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
            } else {
                if (y.L()) {
                    y.U(316014703, i10, -1, "androidx.compose.runtime.ComposerImpl.invokeMovableContentLambda.<anonymous> (Composer.kt:3472)");
                }
                throw null;
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    public u(e eVar, a0 a0Var, j4 j4Var, Set set, y0.a aVar, y0.a aVar2, m0 m0Var, d0 d0Var) {
        this.f22876b = eVar;
        this.f22877c = a0Var;
        this.f22878d = j4Var;
        this.f22879e = set;
        this.f22880f = aVar;
        this.f22881g = aVar2;
        this.f22882h = m0Var;
        this.f22883i = d0Var;
        this.E = a0Var.f() || a0Var.d();
        this.F = new c(this);
        this.G = m5.c(null, 1, null);
        i4 i4VarD = j4Var.D();
        i4VarD.d();
        this.J = i4VarD;
        j4 j4Var2 = new j4();
        if (a0Var.f()) {
            j4Var2.r();
        }
        if (a0Var.d()) {
            j4Var2.p();
        }
        this.K = j4Var2;
        m4 m4VarE = j4Var2.E();
        m4VarE.J(true);
        this.L = m4VarE;
        this.P = new y0.b(this, this.f22880f);
        i4 i4VarD2 = this.K.D();
        try {
            b bVarA = i4VarD2.a(0);
            i4VarD2.d();
            this.Q = bVarA;
            this.R = new y0.c();
            this.T = new j1.h(this);
            c9.i iVarJ = a0Var.j();
            c9.i iVarK0 = K0();
            this.U = iVarJ.y(iVarK0 == null ? c9.j.f7120p : iVarK0);
        } catch (Throwable th) {
            i4VarD2.d();
            throw th;
        }
    }

    private final void A0(boolean z10, x2 x2Var) {
        m5.j(this.f22884j, this.f22885k);
        this.f22885k = x2Var;
        this.f22889o.h(this.f22887m);
        this.f22889o.h(this.f22888n);
        this.f22889o.h(this.f22886l);
        if (z10) {
            this.f22886l = 0;
        }
        this.f22887m = 0;
        this.f22888n = 0;
    }

    private final void A1() {
        this.f22888n = 0;
        this.J = this.f22878d.D();
        w1(100);
        this.f22877c.t();
        z2 z2VarI = this.f22877c.i();
        this.f22900z.h(y.q(this.f22899y));
        this.f22899y = U(z2VarI);
        this.N = null;
        if (!this.f22892r) {
            this.f22892r = this.f22877c.e();
        }
        if (!this.E) {
            this.E = this.f22877c.f();
        }
        if (this.E) {
            f0 f0VarC = j1.j.c();
            m9.t.c(f0VarC, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
            z2VarI = z2VarI.l(f0VarC, new p5(K0()));
        }
        this.f22897w = z2VarI;
        Set set = (Set) l0.b(z2VarI, j1.o.c());
        if (set != null) {
            set.add(k());
            this.f22877c.p(set);
        }
        w1(p.r.a(this.f22877c.g()));
    }

    private final void B0(k3 k3Var) {
        k3Var.P(this.D);
        this.f22882h.a();
    }

    private final void C0(int i10, boolean z10) {
        x2 x2Var = (x2) m5.i(this.f22884j);
        if (x2Var != null && !z10) {
            x2Var.l(x2Var.a() + 1);
        }
        this.f22885k = x2Var;
        this.f22886l = this.f22889o.g() + i10;
        this.f22888n = this.f22889o.g();
        this.f22887m = this.f22889o.g() + i10;
    }

    private final l9.l D0(k3 k3Var) {
        this.f22882h.a();
        return k3Var.f(this.D);
    }

    private final void E0() {
        this.P.n();
        if (!m5.e(this.f22884j)) {
            y.t("Start/end imbalance");
        }
        i0();
    }

    private final void E1(int i10, int i11) {
        if (J1(i10) != i11) {
            if (i10 < 0) {
                p.d0 d0Var = this.f22891q;
                if (d0Var == null) {
                    d0Var = new p.d0(0, 1, null);
                    this.f22891q = d0Var;
                }
                d0Var.r(i10, i11);
                return;
            }
            int[] iArr = this.f22890p;
            if (iArr == null) {
                int[] iArr2 = new int[this.J.x()];
                z8.n.t(iArr2, -1, 0, 0, 6, null);
                this.f22890p = iArr2;
                iArr = iArr2;
            }
            iArr[i10] = i11;
        }
    }

    private final void F0() {
        j4 j4Var = new j4();
        if (this.E) {
            j4Var.r();
        }
        if (this.f22877c.d()) {
            j4Var.p();
        }
        this.K = j4Var;
        m4 m4VarE = j4Var.E();
        m4VarE.J(true);
        this.L = m4VarE;
    }

    private final void F1(int i10, int i11) {
        int iJ1 = J1(i10);
        if (iJ1 != i11) {
            int i12 = i11 - iJ1;
            int iD = m5.d(this.f22884j) - 1;
            while (i10 != -1) {
                int iJ2 = J1(i10) + i12;
                E1(i10, iJ2);
                for (int i13 = iD; -1 < i13; i13--) {
                    x2 x2Var = (x2) m5.h(this.f22884j, i13);
                    if (x2Var != null && x2Var.n(i10, iJ2)) {
                        iD = i13 - 1;
                        break;
                    }
                }
                if (i10 < 0) {
                    i10 = this.J.u();
                } else if (this.J.K(i10)) {
                    return;
                } else {
                    i10 = this.J.Q(i10);
                }
            }
        }
    }

    private final z2 G1(z2 z2Var, z2 z2Var2) {
        z2.a aVarBuilder = z2Var.builder();
        aVarBuilder.putAll(z2Var2);
        z2 z2VarF = aVarBuilder.build();
        x1(204, y.G());
        H1(z2VarF);
        H1(z2Var2);
        w0();
        return z2VarF;
    }

    private final void H1(Object obj) {
        W0();
        I1(obj);
    }

    private final int J1(int i10) {
        int i11;
        if (i10 >= 0) {
            int[] iArr = this.f22890p;
            return (iArr == null || (i11 = iArr[i10]) < 0) ? this.J.O(i10) : i11;
        }
        p.d0 d0Var = this.f22891q;
        if (d0Var == null || !d0Var.a(i10)) {
            return 0;
        }
        return d0Var.c(i10);
    }

    private final void K1() {
        if (!this.f22894t) {
            y.t("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f22894t = false;
    }

    private final Object L0(i4 i4Var) {
        return i4Var.M(i4Var.u());
    }

    private final void L1() {
        if (this.f22894t) {
            y.t("A call to createNode(), emitNode() or useNode() expected");
        }
    }

    private final int N0(i4 i4Var, int i10) {
        Object objA;
        if (!i4Var.H(i10)) {
            int iD = i4Var.D(i10);
            return (iD != 207 || (objA = i4Var.A(i10)) == null || m9.t.a(objA, o.f22761a.a())) ? iD : objA.hashCode();
        }
        Object objE = i4Var.E(i10);
        if (objE != null) {
            return objE instanceof Enum ? ((Enum) objE).ordinal() : objE.hashCode();
        }
        return 0;
    }

    private final void O0(List list) throws Throwable {
        Throwable throwable;
        y0.b bVar;
        y0.a aVar;
        i4 i4Var;
        y0.b bVar2;
        y0.a aVar2;
        y0.b bVar3 = this.P;
        y0.a aVar3 = this.f22881g;
        y0.a aVarO = bVar3.o();
        try {
            bVar3.T(aVar3);
            this.P.R();
            int size = list.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                try {
                    y8.v vVar = (y8.v) list.get(i11);
                    final z1 z1Var = (z1) vVar.a();
                    z1 z1Var2 = (z1) vVar.b();
                    b bVarA = z1Var.a();
                    int iH = z1Var.g().h(bVarA);
                    f1.j jVar = new f1.j(i10, 1, null);
                    this.P.e(jVar, bVarA);
                    if (z1Var2 == null) {
                        if (m9.t.a(z1Var.g(), this.K)) {
                            m0();
                        }
                        final i4 i4VarD = z1Var.g().D();
                        try {
                            i4VarD.R(iH);
                            this.P.z(iH);
                            final y0.a aVar4 = new y0.a();
                            f1(this, null, null, null, null, new __NativeAlias_p_r971(this, aVar4, i4VarD, z1Var), 15, null);
                            this.P.s(aVar4, jVar);
                            y8.n0 n0Var = y8.n0.f23721a;
                            i4VarD.d();
                        } catch (Throwable th) {
                            i4VarD.d();
                            throw th;
                        }
                    } else {
                        y1 y1VarN = this.f22877c.n(z1Var2);
                        j4 j4VarG = z1Var2.g();
                        b bVarA2 = z1Var2.a();
                        List listR = y.r(j4VarG, bVarA2);
                        if (!listR.isEmpty()) {
                            this.P.b(listR, jVar);
                            if (m9.t.a(z1Var.g(), this.f22878d)) {
                                int iH2 = this.f22878d.h(bVarA);
                                E1(iH2, J1(iH2) + listR.size());
                            }
                        }
                        this.P.c(y1VarN, this.f22877c, z1Var2, z1Var);
                        i4 i4VarD2 = j4VarG.D();
                        try {
                            i4 i4Var2 = this.J;
                            int[] iArr = this.f22890p;
                            p.f0 f0Var = this.f22898x;
                            this.f22890p = null;
                            this.f22898x = null;
                            try {
                                this.J = i4VarD2;
                                int iH3 = j4VarG.h(bVarA2);
                                i4VarD2.R(iH3);
                                this.P.z(iH3);
                                y0.a aVar5 = new y0.a();
                                y0.b bVar4 = this.P;
                                y0.a aVarO2 = bVar4.o();
                                try {
                                    bVar4.T(aVar5);
                                    i4Var = i4VarD2;
                                    try {
                                        y0.b bVar5 = this.P;
                                        boolean zP = bVar5.p();
                                        try {
                                            bVar5.U(false);
                                            try {
                                                f0Var = f0Var;
                                                aVar2 = aVarO2;
                                                bVar2 = bVar4;
                                                try {
                                                    e1(z1Var2.b(), z1Var.b(), Integer.valueOf(i4Var.k()), z1Var2.d(), new __NativeAlias_q_r971(this, z1Var));
                                                    try {
                                                        bVar5.U(zP);
                                                        try {
                                                            bVar2.T(aVar2);
                                                            this.P.s(aVar5, jVar);
                                                            y8.n0 n0Var2 = y8.n0.f23721a;
                                                            try {
                                                                this.J = i4Var2;
                                                                this.f22890p = iArr;
                                                                this.f22898x = f0Var;
                                                                i4Var.d();
                                                            } catch (Throwable th2) {
                                                                throwable = th2;
                                                                i4Var.d();
                                                                throw throwable;
                                                            }
                                                        } catch (Throwable th3) {
                                                            throwable = th3;
                                                            this.J = i4Var2;
                                                            this.f22890p = iArr;
                                                            this.f22898x = f0Var;
                                                            throw throwable;
                                                        }
                                                    } catch (Throwable th4) {
                                                        throwable = th4;
                                                        bVar2.T(aVar2);
                                                        throw throwable;
                                                    }
                                                } catch (Throwable th5) {
                                                    throwable = th5;
                                                    bVar5.U(zP);
                                                    throw throwable;
                                                }
                                            } catch (Throwable th6) {
                                                throwable = th6;
                                                f0Var = f0Var;
                                                aVar2 = aVarO2;
                                                bVar2 = bVar4;
                                            }
                                        } catch (Throwable th7) {
                                            throwable = th7;
                                            f0Var = f0Var;
                                            bVar2 = bVar4;
                                            aVar2 = aVarO2;
                                        }
                                    } catch (Throwable th8) {
                                        throwable = th8;
                                        bVar2 = bVar4;
                                        aVar2 = aVarO2;
                                        bVar2.T(aVar2);
                                        throw throwable;
                                    }
                                } catch (Throwable th9) {
                                    throwable = th9;
                                    i4Var = i4VarD2;
                                }
                            } catch (Throwable th10) {
                                throwable = th10;
                                f0Var = f0Var;
                                i4Var = i4VarD2;
                            }
                        } catch (Throwable th11) {
                            throwable = th11;
                            i4Var = i4VarD2;
                        }
                    }
                    try {
                        this.P.W();
                        i11++;
                        size = size;
                        bVar3 = bVar3;
                        aVarO = aVarO;
                        i10 = 0;
                    } catch (Throwable th12) {
                        throwable = th12;
                        bVar = bVar3;
                        aVar = aVarO;
                        bVar.T(aVar);
                        throw throwable;
                    }
                } catch (Throwable th13) {
                    throwable = th13;
                    bVar3 = bVar3;
                    aVarO = aVarO;
                }
            }
            y0.b bVar6 = bVar3;
            y0.a aVar6 = aVarO;
            this.P.h();
            this.P.z(0);
            bVar6.T(aVar6);
        } catch (Throwable th14) {
            throwable = th14;
            bVar = bVar3;
            aVar = aVarO;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final y8.n0 P0(u uVar, y0.a aVar, i4 i4Var, z1 z1Var) {
        y0.b bVar = uVar.P;
        y0.a aVarO = bVar.o();
        try {
            bVar.T(aVar);
            i4 i4Var2 = uVar.J;
            int[] iArr = uVar.f22890p;
            p.f0 f0Var = uVar.f22898x;
            uVar.f22890p = null;
            uVar.f22898x = null;
            try {
                uVar.J = i4Var;
                y0.b bVar2 = uVar.P;
                boolean zP = bVar2.p();
                try {
                    bVar2.U(false);
                    z1Var.c();
                    uVar.T0(null, z1Var.e(), z1Var.f(), true);
                    bVar2.U(zP);
                    y8.n0 n0Var = y8.n0.f23721a;
                    uVar.J = i4Var2;
                    uVar.f22890p = iArr;
                    uVar.f22898x = f0Var;
                    bVar.T(aVarO);
                    return y8.n0.f23721a;
                } catch (Throwable th) {
                    bVar2.U(zP);
                    throw th;
                }
            } catch (Throwable th2) {
                uVar.J = i4Var2;
                uVar.f22890p = iArr;
                uVar.f22898x = f0Var;
                throw th2;
            }
        } catch (Throwable th3) {
            bVar.T(aVarO);
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final y8.n0 Q0(u uVar, z1 z1Var) {
        z1Var.c();
        uVar.T0(null, z1Var.e(), z1Var.f(), true);
        return y8.n0.f23721a;
    }

    private final int S0(int i10) {
        return (-2) - i10;
    }

    private final void T0(x1 x1Var, z2 z2Var, Object obj, boolean z10) {
        q(126665345, x1Var);
        H1(obj);
        long jB = B();
        try {
            this.W = 126665345;
            boolean z11 = false;
            if (m()) {
                m4.r0(this.L, 0, 1, null);
            }
            if (!m() && !m9.t.a(this.J.l(), z2Var)) {
                z11 = true;
            }
            if (z11) {
                j1(z2Var);
            }
            v1(202, y.C(), g1.f22610a.a(), z2Var);
            this.N = null;
            if (!m() || z10) {
                boolean z12 = this.f22899y;
                this.f22899y = z11;
                f1.h.a(this, f1.g.c(316014703, true, new d(x1Var, obj)));
                this.f22899y = z12;
            } else {
                this.M = true;
                m4 m4Var = this.L;
                this.f22877c.l(new z1(x1Var, obj, H0(), this.K, m4Var.B(m4Var.C0(m4Var.a0())), z8.u.l(), n0(), null));
            }
            w0();
            this.N = null;
            this.W = jB;
            O();
        } catch (Throwable th) {
            try {
                throw j1.d.b(th, new __NativeAlias_s_r971(this));
            } catch (Throwable th2) {
                w0();
                this.N = null;
                this.W = jB;
                O();
                r971Rethrow(th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final List U0(u uVar) {
        return uVar.p0();
    }

    private final Object Y0(i4 i4Var, int i10) {
        return i4Var.M(i10);
    }

    private final int Z0(int i10, int i11, int i12, int i13) {
        int iQ = this.J.Q(i11);
        while (iQ != i12 && !this.J.K(iQ)) {
            iQ = this.J.Q(iQ);
        }
        if (this.J.K(iQ)) {
            i13 = 0;
        }
        if (iQ == i11) {
            return i13;
        }
        int iJ1 = (J1(iQ) - this.J.O(i11)) + i13;
        loop1: while (i13 < iJ1 && iQ != i10) {
            iQ++;
            while (iQ < i10) {
                int iF = this.J.F(iQ) + iQ;
                if (i10 >= iF) {
                    i13 += this.J.K(iQ) ? 1 : J1(iQ);
                    iQ = iF;
                }
            }
            break loop1;
        }
        return i13;
    }

    private final void b0() {
        i0();
        m5.a(this.f22884j);
        this.f22889o.a();
        this.f22896v.a();
        this.f22900z.a();
        this.f22898x = null;
        this.R.a();
        this.W = 0;
        this.C = 0;
        this.f22894t = false;
        this.V = false;
        this.A = false;
        this.H = false;
        this.f22893s = false;
        this.B = -1;
        if (!this.J.i()) {
            this.J.d();
        }
        if (this.L.Y()) {
            return;
        }
        F0();
    }

    private final int c1(int i10) {
        int iQ = this.J.Q(i10) + 1;
        int i11 = 0;
        while (iQ < i10) {
            if (!this.J.H(iQ)) {
                i11++;
            }
            iQ += this.J.F(iQ);
        }
        return i11;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0022, B:11:0x002c, B:10:0x0028, B:14:0x0033, B:16:0x0039, B:18:0x003f), top: B:23:0x0005 }] */
    private final Object e1(r0 r0Var, r0 r0Var2, Integer num, List list, l9.a aVar) {
        Object objB;
        boolean z10 = this.H;
        int i10 = this.f22886l;
        try {
            this.H = true;
            this.f22886l = 0;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                y8.v vVar = (y8.v) list.get(i11);
                k3 k3Var = (k3) vVar.a();
                Object objB2 = vVar.b();
                if (objB2 != null) {
                    B1(k3Var, objB2);
                } else {
                    B1(k3Var, null);
                }
            }
            if (r0Var == null) {
                objB = aVar.b();
            } else {
                objB = r0Var.y(r0Var2, num != null ? num.intValue() : -1, aVar);
                if (objB == null) {
                    objB = aVar.b();
                }
            }
            return objB;
        } finally {
            this.H = z10;
            this.f22886l = i10;
        }
    }

    static /* synthetic */ Object f1(u uVar, r0 r0Var, r0 r0Var2, Integer num, List list, l9.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            r0Var = null;
        }
        if ((i10 & 2) != 0) {
            r0Var2 = null;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        if ((i10 & 8) != 0) {
            list = z8.u.l();
        }
        return uVar.e1(r0Var, r0Var2, num, list, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    private final void g0() {
        k3 k3Var;
        boolean z10;
        if (m()) {
            d0 d0VarH0 = H0();
            m9.t.c(d0VarH0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            k3 k3Var2 = new k3(d0VarH0);
            m5.j(this.G, k3Var2);
            I1(k3Var2);
            B0(k3Var2);
            return;
        }
        k1 k1VarR = y.R(this.f22895u, this.J.u());
        Object objL = this.J.L();
        if (m9.t.a(objL, o.f22761a.a())) {
            d0 d0VarH1 = H0();
            m9.t.c(d0VarH1, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            k3Var = new k3(d0VarH1);
            I1(k3Var);
        } else {
            m9.t.c(objL, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            k3Var = (k3) objL;
        }
        if (k1VarR != null) {
            z10 = true;
        } else {
            boolean zL = k3Var.l();
            if (zL) {
                k3Var.G(false);
            }
            if (zL) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        k3Var.I(z10);
        m5.j(this.G, k3Var);
        B0(k3Var);
        if (k3Var.m()) {
            k3Var.H(false);
            k3Var.L(true);
            this.P.X(k3Var);
            if (this.A || !k3Var.r()) {
                return;
            }
            this.A = true;
            k3Var.K(true);
        }
    }

    private final void g1() {
        boolean z10 = this.H;
        this.H = true;
        int iU = this.J.u();
        int iF = this.J.F(iU) + iU;
        int i10 = this.f22886l;
        long jB = B();
        int i11 = this.f22887m;
        int i12 = this.f22888n;
        k1 k1VarA = y.A(this.f22895u, this.J.k(), iF);
        boolean z11 = false;
        int i13 = iU;
        while (k1VarA != null) {
            int iB = k1VarA.b();
            k3 k3VarC = k1VarA.c();
            y.R(this.f22895u, iB);
            if (k1VarA.d()) {
                this.J.R(iB);
                int iK = this.J.k();
                k1(i13, iK, iU);
                this.f22886l = Z0(iB, iK, iU, i10);
                this.f22888n = c1(iK);
                this.W = l0(this.J.Q(iK), iU, jB);
                this.N = null;
                k3VarC.e(this);
                this.N = null;
                this.J.S(iU);
                i13 = iK;
                z11 = true;
            } else {
                m5.j(this.G, k3VarC);
                this.f22882h.a();
                k3VarC.B();
                m5.i(this.G);
            }
            k1VarA = y.A(this.f22895u, this.J.k(), iF);
        }
        if (z11) {
            k1(i13, iU, iU);
            this.J.U();
            int iJ1 = J1(iU);
            this.f22886l = i10 + iJ1;
            this.f22887m = i11 + iJ1;
            this.f22888n = i12;
        } else {
            r1();
        }
        this.W = jB;
        this.H = z10;
    }

    private final void h1() {
        n1(this.J.k());
        this.P.P();
    }

    private final void i0() {
        this.f22885k = null;
        this.f22886l = 0;
        this.f22887m = 0;
        this.W = 0L;
        this.f22894t = false;
        this.P.S();
        m5.a(this.G);
        j0();
    }

    private final void i1(b bVar) {
        if (this.R.e()) {
            this.P.t(bVar, this.K);
        } else {
            this.P.u(bVar, this.K, this.R);
            this.R = new y0.c();
        }
    }

    private final void j0() {
        this.f22890p = null;
        this.f22891q = null;
    }

    private final void j1(z2 z2Var) {
        p.f0 f0Var = this.f22898x;
        if (f0Var == null) {
            f0Var = new p.f0(0, 1, null);
            this.f22898x = f0Var;
        }
        f0Var.r(this.J.k(), z2Var);
    }

    private final void k1(int i10, int i11, int i12) {
        i4 i4Var = this.J;
        int iN = y.N(i4Var, i10, i11, i12);
        while (i10 > 0 && i10 != iN) {
            if (i4Var.K(i10)) {
                this.P.A();
            }
            i10 = i4Var.Q(i10);
        }
        u0(i11, iN);
    }

    private final long l0(int i10, int i11, long j10) {
        long jRotateLeft2 = 0;
        int i12 = 3;
        int i13 = 0;
        while (i10 >= 0) {
            if (i10 == i11) {
                return Long.rotateLeft(j10, i13) ^ jRotateLeft2;
            }
            int iN0 = N0(this.J, i10);
            if (iN0 == 126665345) {
                return Long.rotateLeft(iN0, i13) ^ jRotateLeft2;
            }
            jRotateLeft2 = (jRotateLeft2 ^ Long.rotateLeft(iN0, i12)) ^ Long.rotateLeft(this.J.H(i10) ? 0 : c1(i10), i13);
            i12 = (i12 + 6) % 64;
            i13 = (i13 + 6) % 64;
            i10 = this.J.Q(i10);
        }
        return jRotateLeft2;
    }

    private final b l1() {
        int i10;
        int i11;
        if (m()) {
            if (!y.K(this.L)) {
                return null;
            }
            int iZ = this.L.Z() - 1;
            int iC0 = this.L.C0(iZ);
            while (true) {
                int i12 = iC0;
                i11 = iZ;
                iZ = i12;
                if (iZ == this.L.a0() || iZ < 0) {
                    break;
                }
                iC0 = this.L.C0(iZ);
            }
            return this.L.B(i11);
        }
        if (!y.J(this.J)) {
            return null;
        }
        int iK = this.J.k() - 1;
        int iQ = this.J.Q(iK);
        while (true) {
            int i13 = iQ;
            i10 = iK;
            iK = i13;
            if (iK == this.J.u() || iK < 0) {
                break;
            }
            iQ = this.J.Q(iK);
        }
        return this.J.a(i10);
    }

    private final void m0() {
        if (!this.L.Y()) {
            y.t("Check failed");
        }
        F0();
    }

    private final void m1() {
        if (this.f22878d.s()) {
            H0().Y();
            y0.a aVar = new y0.a();
            this.O = aVar;
            i4 i4VarD = this.f22878d.D();
            try {
                this.J = i4VarD;
                y0.b bVar = this.P;
                y0.a aVarO = bVar.o();
                try {
                    bVar.T(aVar);
                    n1(0);
                    this.P.M();
                    bVar.T(aVarO);
                    y8.n0 n0Var = y8.n0.f23721a;
                    i4VarD.d();
                } catch (Throwable th) {
                    bVar.T(aVarO);
                    throw th;
                }
            } catch (Throwable th2) {
                i4VarD.d();
                throw th2;
            }
        }
    }

    private final z2 n0() {
        z2 z2Var = this.N;
        return z2Var != null ? z2Var : o0(this.J.u());
    }

    private final void n1(int i10) {
        boolean zK = this.J.K(i10);
        if (zK) {
            this.P.i();
            this.P.w(this.J.M(i10));
        }
        o1(this, i10, i10, zK, 0);
        this.P.i();
        if (zK) {
            this.P.A();
        }
    }

    private final z2 o0(int i10) {
        z2 z2Var;
        if (m() && this.M) {
            int iA0 = this.L.a0();
            while (iA0 > 0) {
                if (this.L.f0(iA0) == 202 && m9.t.a(this.L.g0(iA0), y.C())) {
                    Object objD0 = this.L.d0(iA0);
                    m9.t.c(objD0, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    z2 z2Var2 = (z2) objD0;
                    this.N = z2Var2;
                    return z2Var2;
                }
                iA0 = this.L.C0(iA0);
            }
        }
        if (this.J.x() > 0) {
            while (i10 > 0) {
                if (this.J.D(i10) == 202 && m9.t.a(this.J.E(i10), y.C())) {
                    p.f0 f0Var = this.f22898x;
                    if (f0Var == null || (z2Var = (z2) f0Var.b(i10)) == null) {
                        Object objA = this.J.A(i10);
                        m9.t.c(objA, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        z2Var = (z2) objA;
                    }
                    this.N = z2Var;
                    return z2Var;
                }
                i10 = this.J.Q(i10);
            }
        }
        z2 z2Var3 = this.f22897w;
        this.N = z2Var3;
        return z2Var3;
    }

    private static final int o1(u uVar, int i10, int i11, boolean z10, int i12) {
        i4 i4Var = uVar.J;
        if (i4Var.G(i11)) {
            int iD = i4Var.D(i11);
            Object objE = i4Var.E(i11);
            if (iD != 206 || !m9.t.a(objE, y.H())) {
                if (i4Var.K(i11)) {
                    return 1;
                }
                return i4Var.O(i11);
            }
            Object objC = i4Var.C(i11, 0);
            a aVar = objC instanceof a ? (a) objC : null;
            if (aVar != null) {
                for (u uVar2 : (java.lang.Iterable<u>) aVar.a().x()) {
                    uVar2.m1();
                    uVar.f22877c.s(uVar2.H0());
                }
            }
            return i4Var.O(i11);
        }
        if (!i4Var.e(i11)) {
            if (i4Var.K(i11)) {
                return 1;
            }
            return i4Var.O(i11);
        }
        int iF = i4Var.F(i11) + i11;
        int iO1 = 0;
        for (int iF2 = i11 + 1; iF2 < iF; iF2 += i4Var.F(iF2)) {
            boolean zK = i4Var.K(iF2);
            if (zK) {
                uVar.P.i();
                uVar.P.w(i4Var.M(iF2));
            }
            iO1 += o1(uVar, i10, iF2, zK || z10, zK ? 0 : i12 + iO1);
            if (zK) {
                uVar.P.i();
                uVar.P.A();
            }
        }
        if (i4Var.K(i11)) {
            return 1;
        }
        return iO1;
    }

    private final List p0() {
        if (!this.E) {
            return z8.u.l();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(j1.b.c(this.L, null, 0, null, 7, null));
        arrayList.addAll(j1.b.a(this.J));
        arrayList.addAll(a1());
        return arrayList;
    }

    private final void q1() {
        this.f22887m += this.J.T();
    }

    private final void r1() {
        this.f22887m = this.J.v();
        this.J.U();
    }

    private final void s0(p.o0 o0Var, l9.p pVar) {
        if (this.H) {
            y.t("Reentrant composition is not supported");
        }
        this.f22882h.a();
        f1.w wVar = f1.w.f9977a;
        Object objA = wVar.a("Compose:recompose");
        try {
            this.D = p.r.a(h1.w.M().i());
            this.f22898x = null;
            D1(o0Var);
            this.f22886l = 0;
            this.H = true;
            try {
                A1();
                Object objW0 = W0();
                if (objW0 != pVar && pVar != null) {
                    I1(pVar);
                }
                c cVar = this.F;
                z0.c cVarB = a5.b();
                try {
                    cVarB.b(cVar);
                    if (pVar != null) {
                        x1(200, y.D());
                        f1.h.a(this, pVar);
                        w0();
                    } else if ((!this.f22893s && !this.f22899y) || objW0 == null || m9.t.a(objW0, o.f22761a.a())) {
                        p1();
                    } else {
                        x1(200, y.D());
                        f1.h.a(this, (l9.p) m9.v0.d(objW0, 2));
                        w0();
                    }
                    cVarB.t(cVarB.n() - 1);
                    y0();
                    this.H = false;
                    this.f22895u.clear();
                    m0();
                    y8.n0 n0Var = y8.n0.f23721a;
                    wVar.b(objA);
                } catch (Throwable th) {
                    cVarB.t(cVarB.n() - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw j1.d.b(th2, new __NativeAlias_r_r971(this));
                } catch (Throwable th3) {
                    this.H = false;
                    this.f22895u.clear();
                    b0();
                    m0();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            f1.w.f9977a.b(objA);
            r971Rethrow(th4);
        }
    }

    private final List s1(int i10, Integer num) {
        if (!this.E) {
            return z8.u.l();
        }
        i4 i4VarD = this.f22878d.D();
        try {
            return j1.b.g(i4VarD, i10, num);
        } finally {
            i4VarD.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final List t0(u uVar) {
        return uVar.p0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t1(Object obj, Object obj2) {
        if (obj2 == obj) {
            return true;
        }
        b4 b4Var = obj2 instanceof b4 ? (b4) obj2 : null;
        return (b4Var != null ? b4Var.b() : null) == obj;
    }

    private final void u0(int i10, int i11) {
        if (i10 <= 0 || i10 == i11) {
            return;
        }
        u0(this.J.Q(i10), i11);
        if (this.J.K(i10)) {
            this.P.w(Y0(this.J, i10));
        }
    }

    private final void v0(boolean z10) {
        int iW;
        List list;
        int iE = this.f22889o.e() - 1;
        if (m()) {
            int iA0 = this.L.a0();
            int iF0 = this.L.f0(iA0);
            Object objG0 = this.L.g0(iA0);
            Object objD0 = this.L.d0(iA0);
            if (objG0 != null) {
                int iOrdinal = objG0 instanceof Enum ? ((Enum) objG0).ordinal() : objG0.hashCode();
                long jRotateRight2 = Long.rotateRight(B() ^ ((long) 0), 3);
                this.W = Long.rotateRight(jRotateRight2 ^ iOrdinal, 3);
            } else if (objD0 == null || iF0 != 207 || m9.t.a(objD0, o.f22761a.a())) {
                long jRotateRight2 = Long.rotateRight(B() ^ ((long) iE), 3);
                this.W = Long.rotateRight(jRotateRight2 ^ iF0, 3);
            } else {
                this.W = Long.rotateRight(((long) objD0.hashCode()) ^ Long.rotateRight(B() ^ ((long) iE), 3), 3);
            }
        } else {
            int iU = this.J.u();
            int iD = this.J.D(iU);
            Object objE = this.J.E(iU);
            Object objA = this.J.A(iU);
            if (objE != null) {
                int iOrdinal2 = objE instanceof Enum ? ((Enum) objE).ordinal() : objE.hashCode();
                long jRotateRight = Long.rotateRight(B() ^ ((long) 0), 3);
                this.W = Long.rotateRight(jRotateRight ^ iOrdinal2, 3);
            } else if (objA == null || iD != 207 || m9.t.a(objA, o.f22761a.a())) {
                long jRotateRight = Long.rotateRight(B() ^ ((long) iE), 3);
                this.W = Long.rotateRight(jRotateRight ^ iD, 3);
            } else {
                this.W = Long.rotateRight(((long) objA.hashCode()) ^ Long.rotateRight(B() ^ ((long) iE), 3), 3);
            }
        }
        int i10 = this.f22887m;
        x2 x2Var = this.f22885k;
        if (x2Var != null && x2Var.b().size() > 0) {
            List listB = x2Var.b();
            List listF = x2Var.f();
            Set setE = h1.c.e(listF);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size = listF.size();
            int size2 = listB.size();
            int i11 = 0;
            int i12 = 0;
            int iO = 0;
            while (i11 < size2) {
                n1 n1Var = (n1) listB.get(i11);
                if (setE.contains(n1Var)) {
                    list = listB;
                    if (!linkedHashSet.contains(n1Var)) {
                        if (i12 < size) {
                            n1 n1Var2 = (n1) listF.get(i12);
                            if (n1Var2 != n1Var) {
                                int iG = x2Var.g(n1Var2);
                                linkedHashSet.add(n1Var2);
                                if (iG != iO) {
                                    int iO2 = x2Var.o(n1Var2);
                                    this.P.x(x2Var.e() + iG, iO + x2Var.e(), iO2);
                                    x2Var.j(iG, iO, iO2);
                                }
                            } else {
                                i11++;
                            }
                            i12++;
                            iO += x2Var.o(n1Var2);
                            listB = list;
                            listF = listF;
                        }
                    }
                    listB = list;
                } else {
                    this.P.Q(x2Var.g(n1Var) + x2Var.e(), n1Var.c());
                    x2Var.n(n1Var.b(), 0);
                    this.P.y(n1Var.b());
                    this.J.R(n1Var.b());
                    h1();
                    this.J.T();
                    list = listB;
                    y.S(this.f22895u, n1Var.b(), n1Var.b() + this.J.F(n1Var.b()));
                }
                i11++;
                listB = list;
            }
            this.P.i();
            if (listB.size() > 0) {
                this.P.y(this.J.m());
                this.J.U();
            }
        }
        boolean zM = m();
        if (!zM && (iW = this.J.w()) > 0) {
            this.P.Y(iW);
        }
        int i13 = this.f22886l;
        while (!this.J.I()) {
            int iK = this.J.k();
            h1();
            this.P.Q(i13, this.J.T());
            y.S(this.f22895u, iK, this.J.k());
        }
        if (zM) {
            if (z10) {
                this.R.c();
                i10 = 1;
            }
            this.J.f();
            int iA1 = this.L.a0();
            this.L.R();
            if (!this.J.t()) {
                int iS0 = S0(iA1);
                this.L.S();
                this.L.J(true);
                i1(this.Q);
                this.V = false;
                if (!this.f22878d.isEmpty()) {
                    E1(iS0, 0);
                    F1(iS0, i10);
                }
            }
        } else {
            if (z10) {
                this.P.A();
            }
            this.P.g();
            int iU2 = this.J.u();
            if (i10 != J1(iU2)) {
                F1(iU2, i10);
            }
            if (z10) {
                i10 = 1;
            }
            this.J.g();
            this.P.i();
        }
        C0(i10, zM);
    }

    private final void v1(int i10, Object obj, int i11, Object obj2) {
        L1();
        int i12 = this.f22888n;
        if (obj != null) {
            this.W = Long.rotateLeft(Long.rotateLeft(B(), 3) ^ ((long) (obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode())), 3) ^ ((long) 0);
        } else if (obj2 == null || i10 != 207 || m9.t.a(obj2, o.f22761a.a())) {
            this.W = Long.rotateLeft(Long.rotateLeft(B(), 3) ^ ((long) i10), 3) ^ ((long) i12);
        } else {
            this.W = Long.rotateLeft(Long.rotateLeft(B(), 3) ^ ((long) obj2.hashCode()), 3) ^ ((long) i12);
        }
        if (obj == null) {
            this.f22888n++;
        }
        g1.a aVar = g1.f22610a;
        boolean z10 = i11 != aVar.a();
        x2 x2Var = null;
        if (m()) {
            this.J.c();
            int iZ = this.L.Z();
            if (z10) {
                this.L.g1(i10, o.f22761a.a());
            } else if (obj2 != null) {
                m4 m4Var = this.L;
                if (obj == null) {
                    obj = o.f22761a.a();
                }
                m4Var.c1(i10, obj, obj2);
            } else {
                m4 m4Var2 = this.L;
                if (obj == null) {
                    obj = o.f22761a.a();
                }
                m4Var2.e1(i10, obj);
            }
            x2 x2Var2 = this.f22885k;
            if (x2Var2 != null) {
                n1 n1Var = new n1(i10, -1, S0(iZ), -1, 0);
                x2Var2.i(n1Var, this.f22886l - x2Var2.e());
                x2Var2.h(n1Var);
            }
            A0(z10, null);
            return;
        }
        boolean z11 = i11 == aVar.b() && this.A;
        if (this.f22885k == null) {
            int iN = this.J.n();
            if (!z11 && iN == i10 && m9.t.a(obj, this.J.o())) {
                y1(z10, obj2);
            } else {
                this.f22885k = new x2(this.J.h(), this.f22886l);
            }
        }
        x2 x2Var3 = this.f22885k;
        if (x2Var3 != null) {
            n1 n1VarD = x2Var3.d(i10, obj);
            if (z11 || n1VarD == null) {
                this.J.c();
                this.V = true;
                this.N = null;
                z0();
                this.L.F();
                int iZ2 = this.L.Z();
                if (z10) {
                    this.L.g1(i10, o.f22761a.a());
                } else if (obj2 != null) {
                    m4 m4Var3 = this.L;
                    if (obj == null) {
                        obj = o.f22761a.a();
                    }
                    m4Var3.c1(i10, obj, obj2);
                } else {
                    m4 m4Var4 = this.L;
                    if (obj == null) {
                        obj = o.f22761a.a();
                    }
                    m4Var4.e1(i10, obj);
                }
                this.Q = this.L.B(iZ2);
                n1 n1Var2 = new n1(i10, -1, S0(iZ2), -1, 0);
                x2Var3.i(n1Var2, this.f22886l - x2Var3.e());
                x2Var3.h(n1Var2);
                x2Var = new x2(new ArrayList(), z10 ? 0 : this.f22886l);
            } else {
                x2Var3.h(n1VarD);
                int iB = n1VarD.b();
                this.f22886l = x2Var3.g(n1VarD) + x2Var3.e();
                int iM = x2Var3.m(n1VarD);
                int iA = iM - x2Var3.a();
                x2Var3.k(iM, x2Var3.a());
                this.P.y(iB);
                this.J.R(iB);
                if (iA > 0) {
                    this.P.v(iA);
                }
                y1(z10, obj2);
            }
        }
        A0(z10, x2Var);
    }

    private final void w0() {
        v0(false);
    }

    private final void w1(int i10) {
        v1(i10, null, g1.f22610a.a(), null);
    }

    private final void x1(int i10, Object obj) {
        v1(i10, obj, g1.f22610a.a(), null);
    }

    private final void y0() {
        w0();
        this.f22877c.c();
        w0();
        this.P.k();
        E0();
        this.J.d();
        this.f22893s = false;
        this.f22899y = y.p(this.f22900z.g());
    }

    private final void y1(boolean z10, Object obj) {
        if (z10) {
            this.J.X();
            return;
        }
        if (obj != null && this.J.l() != obj) {
            this.P.a0(obj);
        }
        this.J.W();
    }

    private final void z0() {
        if (this.L.Y()) {
            m4 m4VarE = this.K.E();
            this.L = m4VarE;
            m4VarE.U0();
            this.M = false;
            this.N = null;
        }
    }

    @Override // x0.o
    public Object A(f0 f0Var) {
        return l0.b(n0(), f0Var);
    }

    @Override // x0.o
    public long B() {
        return this.W;
    }

    public final boolean B1(k3 k3Var, Object obj) {
        b bVarH = k3Var.h();
        if (bVarH == null) {
            return false;
        }
        int iD = bVarH.d(this.J.z());
        if (!this.H || iD < this.J.k()) {
            return false;
        }
        y.I(this.f22895u, iD, k3Var, obj);
        return true;
    }

    @Override // x0.o
    public boolean C(boolean z10, int i10) {
        k3 k3VarI0;
        if ((i10 & 1) != 0 || (!m() && !this.A)) {
            return z10 || !t();
        }
        h4 h4Var = this.S;
        if (h4Var == null || (k3VarI0 = I0()) == null || !h4Var.a() || k3VarI0.q()) {
            return true;
        }
        k3VarI0.O(true);
        k3VarI0.M(this.A);
        k3VarI0.H(true);
        this.P.O(k3VarI0);
        this.f22877c.r(k3VarI0);
        return false;
    }

    public final void C1(Object obj) {
        if (obj instanceof a4) {
            b4 b4Var = new b4((a4) obj, l1());
            if (m()) {
                this.P.N(b4Var);
            }
            this.f22879e.add(obj);
            obj = b4Var;
        }
        I1(obj);
    }

    @Override // x0.o
    public c9.i D() {
        return this.U;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x009f A[LOOP:1: B:17:0x004b->B:32:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2 A[EDGE_INSN: B:40:0x00a2->B:33:0x00a2 BREAK  A[LOOP:1: B:17:0x004b->B:32:0x009f], SYNTHETIC] */
    public final void D1(p.o0 o0Var) {
        for (int iN = z8.u.n(this.f22895u); -1 < iN; iN--) {
            k1 k1Var = (k1) this.f22895u.get(iN);
            b bVarH = k1Var.c().h();
            if (bVarH == null || !bVarH.b()) {
                this.f22895u.remove(iN);
            } else if (k1Var.b() != bVarH.a()) {
                k1Var.f(bVarH.a());
            }
        }
        Object[] objArr = o0Var.f15416b;
        Object[] objArr2 = o0Var.f15417c;
        long[] jArr = o0Var.f15415a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            m9.t.c(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                            k3 k3Var = (k3) obj;
                            b bVarH2 = k3Var.h();
                            if (bVarH2 != null) {
                                int iA = bVarH2.a();
                                List list = this.f22895u;
                                if (obj2 == f4.f22607a) {
                                    obj2 = null;
                                }
                                list.add(new k1(k3Var, iA, obj2));
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        z8.u.A(this.f22895u, y.i());
    }

    @Override // x0.o
    public void E(h3 h3Var) {
        s5 s5Var;
        z2 z2VarN0 = n0();
        x1(201, y.F());
        Object objG = g();
        if (m9.t.a(objG, o.f22761a.a())) {
            s5Var = null;
        } else {
            m9.t.c(objG, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            s5Var = (s5) objG;
        }
        f0 f0VarB = h3Var.b();
        m9.t.c(f0VarB, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        m9.t.c(h3Var, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
        s5 s5VarB = f0VarB.b(h3Var, s5Var);
        boolean zA = m9.t.a(s5VarB, s5Var);
        if (!zA) {
            L(s5VarB);
        }
        boolean z10 = true;
        boolean z11 = false;
        if (m()) {
            if (h3Var.a() || !l0.a(z2VarN0, f0VarB)) {
                z2VarN0 = z2VarN0.l(f0VarB, s5VarB);
            }
            this.M = true;
        } else {
            i4 i4Var = this.J;
            Object objA = i4Var.A(i4Var.k());
            m9.t.c(objA, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            z2 z2Var = (z2) objA;
            if (!(t() && zA) && (h3Var.a() || !l0.a(z2VarN0, f0VarB))) {
                z2VarN0 = z2VarN0.l(f0VarB, s5VarB);
            } else if ((zA && !this.f22899y) || !this.f22899y) {
                z2VarN0 = z2Var;
            }
            if (!this.A && z2Var == z2VarN0) {
                z10 = false;
            }
            z11 = z10;
        }
        if (z11 && !m()) {
            j1(z2VarN0);
        }
        this.f22900z.h(y.q(this.f22899y));
        this.f22899y = z11;
        this.N = z2VarN0;
        v1(202, y.C(), g1.f22610a.a(), z2VarN0);
    }

    @Override // x0.o
    public void F() {
        w0();
        w0();
        this.f22899y = y.p(this.f22900z.g());
        this.N = null;
    }

    @Override // x0.o
    public k0 G() {
        return n0();
    }

    public final boolean G0() {
        return this.C > 0;
    }

    @Override // x0.o
    public boolean H() {
        k3 k3VarI0;
        return !t() || this.f22899y || ((k3VarI0 = I0()) != null && k3VarI0.k());
    }

    public d0 H0() {
        return this.f22883i;
    }

    @Override // x0.o
    public void I() {
        K1();
        if (m()) {
            y.t("useNode() called while inserting");
        }
        Object objL0 = L0(this.J);
        this.P.w(objL0);
        if (this.A && (objL0 instanceof j)) {
            this.P.d0(objL0);
        }
    }

    public final k3 I0() {
        ArrayList arrayList = this.G;
        if (this.C == 0 && m5.f(arrayList)) {
            return (k3) m5.g(arrayList);
        }
        return null;
    }

    public final void I1(Object obj) {
        if (m()) {
            this.L.j1(obj);
            return;
        }
        if (!this.J.r()) {
            y0.b bVar = this.P;
            i4 i4Var = this.J;
            bVar.a(i4Var.a(i4Var.u()), obj);
            return;
        }
        int iQ = this.J.q() - 1;
        if (!this.P.q()) {
            this.P.c0(obj, iQ);
            return;
        }
        y0.b bVar2 = this.P;
        i4 i4Var2 = this.J;
        bVar2.Z(obj, i4Var2.a(i4Var2.u()), iQ);
    }

    @Override // x0.o
    public void J(h3[] h3VarArr) {
        z2 z2VarG1;
        z2 z2VarN0 = n0();
        x1(201, y.F());
        boolean z10 = true;
        boolean z11 = false;
        if (m()) {
            z2VarG1 = G1(z2VarN0, l0.d(h3VarArr, z2VarN0, null, 4, null));
            this.M = true;
        } else {
            Object objB = this.J.B(0);
            m9.t.c(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            z2 z2Var = (z2) objB;
            Object objB2 = this.J.B(1);
            m9.t.c(objB2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            z2 z2Var2 = (z2) objB2;
            z2 z2VarC = l0.c(h3VarArr, z2VarN0, z2Var2);
            if (t() && !this.A && m9.t.a(z2Var2, z2VarC)) {
                q1();
                z2VarG1 = z2Var;
            } else {
                z2VarG1 = G1(z2VarN0, z2VarC);
                if (!this.A && m9.t.a(z2VarG1, z2Var)) {
                    z10 = false;
                }
                z11 = z10;
            }
        }
        if (z11 && !m()) {
            j1(z2VarG1);
        }
        this.f22900z.h(y.q(this.f22899y));
        this.f22899y = z11;
        this.N = z2VarG1;
        v1(202, y.C(), g1.f22610a.a(), z2VarG1);
    }

    public final y0.a J0() {
        return this.O;
    }

    @Override // x0.o
    public void K() {
        w0();
    }

    public final j1.h K0() {
        if (this.E) {
            return this.T;
        }
        return null;
    }

    @Override // x0.o
    public void L(Object obj) {
        C1(obj);
    }

    @Override // x0.o
    public /* synthetic */ int M() {
        return n.a(this);
    }

    public final i4 M0() {
        return this.J;
    }

    @Override // x0.o
    public a0 N() {
        x1(206, y.H());
        if (m()) {
            m4.r0(this.L, 0, 1, null);
        }
        Object objW0 = W0();
        a aVar = objW0 instanceof a ? (a) objW0 : null;
        if (aVar == null) {
            long jB = B();
            boolean z10 = this.f22892r;
            boolean z11 = this.E;
            d0 d0VarH0 = H0();
            if (!j0.a(d0VarH0)) {
                d0VarH0 = null;
            }
            aVar = new a(new __NativeAlias_u_b(jB, z10, z11, d0VarH0 != null ? d0VarH0.O() : null));
            I1(aVar);
        }
        aVar.a().A(n0());
        w0();
        return aVar.a();
    }

    @Override // x0.o
    public void O() {
        w0();
    }

    @Override // x0.o
    public void P() {
        w0();
        w0();
        this.f22899y = y.p(this.f22900z.g());
        this.N = null;
    }

    @Override // x0.o
    public void Q() {
        w0();
    }

    @Override // x0.o
    public void R() {
        v0(true);
    }

    public void R0(List list) {
        try {
            O0(list);
            i0();
        } catch (Throwable th) {
            b0();
            r971Rethrow(th);
        }
    }

    @Override // x0.o
    public void S(i3 i3Var) {
        k3 k3Var = i3Var instanceof k3 ? (k3) i3Var : null;
        if (k3Var != null) {
            k3Var.O(true);
        }
    }

    @Override // x0.o
    public void T() {
        w0();
        k3 k3VarI0 = I0();
        if (k3VarI0 == null || !k3VarI0.t()) {
            return;
        }
        k3VarI0.E(true);
    }

    @Override // x0.o
    public boolean U(Object obj) {
        if (m9.t.a(W0(), obj)) {
            return false;
        }
        I1(obj);
        return true;
    }

    @Override // x0.o
    public void V(int i10) {
        if (this.f22885k != null) {
            v1(i10, null, g1.f22610a.a(), null);
            return;
        }
        L1();
        this.W = Long.rotateLeft(Long.rotateLeft(B(), 3) ^ ((long) i10), 3) ^ ((long) this.f22888n);
        this.f22888n++;
        i4 i4Var = this.J;
        if (m()) {
            i4Var.c();
            this.L.e1(i10, o.f22761a.a());
            A0(false, null);
            return;
        }
        if (i4Var.n() == i10 && !i4Var.s()) {
            i4Var.W();
            A0(false, null);
            return;
        }
        if (!i4Var.I()) {
            int i11 = this.f22886l;
            int iK = i4Var.k();
            h1();
            this.P.Q(i11, i4Var.T());
            y.S(this.f22895u, iK, i4Var.k());
        }
        i4Var.c();
        this.V = true;
        this.N = null;
        z0();
        m4 m4Var = this.L;
        m4Var.F();
        int iZ = m4Var.Z();
        m4Var.e1(i10, o.f22761a.a());
        this.Q = m4Var.B(iZ);
        A0(false, null);
    }

    public final boolean V0() {
        return this.H;
    }

    public final Object W0() {
        if (m()) {
            L1();
            return o.f22761a.a();
        }
        Object objL = this.J.L();
        return (!this.A || (objL instanceof e4)) ? objL : o.f22761a.a();
    }

    public final Object X0() {
        if (m()) {
            L1();
            return o.f22761a.a();
        }
        Object objL = this.J.L();
        if (!this.A || (objL instanceof e4)) {
            return objL instanceof b4 ? ((b4) objL).b() : objL;
        }
        return o.f22761a.a();
    }

    @Override // x0.o
    public void a() {
        this.f22892r = true;
        this.E = true;
        this.f22878d.r();
        this.K.r();
        this.L.s1();
    }

    public final List a1() {
        z zVarH = this.f22877c.h();
        d0 d0Var = zVarH instanceof d0 ? (d0) zVarH : null;
        if (d0Var == null) {
            return z8.u.l();
        }
        Integer numE = j1.b.e(d0Var.P(), this.f22877c);
        if (numE == null) {
            return z8.u.l();
        }
        i4 i4VarD = d0Var.P().D();
        try {
            return j1.b.g(i4VarD, numE.intValue(), 0);
        } finally {
            i4VarD.d();
        }
    }

    @Override // x0.o
    public i3 b() {
        return I0();
    }

    public final void b1(l9.a aVar) {
        if (this.H) {
            y.t("Preparing a composition while composing is not supported");
        }
        this.H = true;
        try {
            aVar.b();
        } finally {
            this.H = false;
        }
    }

    @Override // x0.o
    public boolean c(boolean z10) {
        Object objW0 = W0();
        if ((objW0 instanceof Boolean) && z10 == ((Boolean) objW0).booleanValue()) {
            return false;
        }
        I1(Boolean.valueOf(z10));
        return true;
    }

    @Override // x0.o
    public void d() {
        if (this.A && this.J.u() == this.B) {
            this.B = -1;
            this.A = false;
        }
        v0(false);
    }

    public final boolean d1(p.o0 o0Var, h4 h4Var) {
        if (!this.f22880f.c()) {
            y.t("Expected applyChanges() to have been called");
        }
        if (z0.g.f(o0Var) <= 0 && this.f22895u.isEmpty() && !this.f22893s) {
            return false;
        }
        this.S = h4Var;
        try {
            s0(o0Var, null);
            return this.f22880f.d();
        } finally {
            this.S = null;
        }
    }

    @Override // x0.o
    public void e(int i10) {
        v1(i10, null, g1.f22610a.a(), null);
    }

    @Override // x0.o
    public void f(l9.a aVar) {
        K1();
        if (!m()) {
            y.t("createNode() can only be called when inserting");
        }
        int iC = this.f22889o.c();
        m4 m4Var = this.L;
        b bVarB = m4Var.B(m4Var.a0());
        this.f22887m++;
        this.R.b(aVar, iC, bVarB);
    }

    @Override // x0.o
    public Object g() {
        return X0();
    }

    @Override // x0.o
    public boolean h(float f10) {
        Object objW0 = W0();
        if ((objW0 instanceof Float) && f10 == ((Number) objW0).floatValue()) {
            return false;
        }
        I1(Float.valueOf(f10));
        return true;
    }

    public final void h0() {
        this.f22898x = null;
    }

    @Override // x0.o
    public boolean i(int i10) {
        Object objW0 = W0();
        if ((objW0 instanceof Integer) && i10 == ((Number) objW0).intValue()) {
            return false;
        }
        I1(Integer.valueOf(i10));
        return true;
    }

    @Override // x0.o
    public boolean j(long j10) {
        Object objW0 = W0();
        if ((objW0 instanceof Long) && j10 == ((Number) objW0).longValue()) {
            return false;
        }
        I1(Long.valueOf(j10));
        return true;
    }

    @Override // x0.o
    public j1.e k() {
        j1.e eVar = this.X;
        if (eVar != null) {
            return eVar;
        }
        c0 c0Var = new c0(H0());
        this.X = c0Var;
        return c0Var;
    }

    public final void k0(p.o0 o0Var, l9.p pVar, h4 h4Var) {
        if (!this.f22880f.c()) {
            y.t("Expected applyChanges() to have been called");
        }
        this.S = h4Var;
        try {
            s0(o0Var, pVar);
        } finally {
            this.S = null;
        }
    }

    @Override // x0.o
    public boolean l(Object obj) {
        if (W0() == obj) {
            return false;
        }
        I1(obj);
        return true;
    }

    @Override // x0.o
    public boolean m() {
        return this.V;
    }

    @Override // x0.o
    public void n(boolean z10) {
        if (!(this.f22887m == 0)) {
            y.t("No nodes can be emitted before calling dactivateToEndGroup");
        }
        if (m()) {
            return;
        }
        if (!z10) {
            r1();
            return;
        }
        int iK = this.J.k();
        int iJ = this.J.j();
        this.P.d();
        y.S(this.f22895u, iK, iJ);
        this.J.U();
    }

    @Override // x0.o
    public void o() {
        v1(-127, null, g1.f22610a.a(), null);
    }

    @Override // x0.o
    public o p(int i10) {
        V(i10);
        g0();
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e3  */
    public void p1() {
        long jRotateLeft;
        long j10;
        if (this.f22895u.isEmpty()) {
            q1();
            return;
        }
        i4 i4Var = this.J;
        int iN = i4Var.n();
        Object objO = i4Var.o();
        Object objL = i4Var.l();
        int i10 = this.f22888n;
        if (objO == null) {
            if (objL == null || iN != 207 || m9.t.a(objL, o.f22761a.a())) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(B(), 3) ^ ((long) iN), 3);
                j10 = i10;
            } else {
                this.W = Long.rotateLeft(Long.rotateLeft(B(), 3) ^ ((long) objL.hashCode()), 3) ^ ((long) i10);
            }
            y1(i4Var.J(), null);
            g1();
            i4Var.g();
            if (objO != null) {
                if (objO instanceof Enum) {
                    this.W = Long.rotateRight(Long.rotateRight(B() ^ ((long) 0), 3) ^ ((long) ((Enum) objO).ordinal()), 3);
                } else {
                    this.W = Long.rotateRight(Long.rotateRight(B() ^ ((long) 0), 3) ^ ((long) objO.hashCode()), 3);
                }
            }
            if (objL == null && iN == 207 && !m9.t.a(objL, o.f22761a.a())) {
                this.W = Long.rotateRight(Long.rotateRight(B() ^ ((long) i10), 3) ^ ((long) objL.hashCode()), 3);
                return;
            } else {
                this.W = Long.rotateRight(((long) iN) ^ Long.rotateRight(B() ^ ((long) i10), 3), 3);
            }
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(B(), 3) ^ ((long) (objO instanceof Enum ? ((Enum) objO).ordinal() : objO.hashCode())), 3);
        j10 = 0;
        this.W = jRotateLeft ^ j10;
        y1(i4Var.J(), null);
        g1();
        i4Var.g();
        if (objO != null) {
            if (objL == null) {
            }
            this.W = Long.rotateRight(((long) iN) ^ Long.rotateRight(B() ^ ((long) i10), 3), 3);
        } else if (objO instanceof Enum) {
            this.W = Long.rotateRight(Long.rotateRight(B() ^ ((long) 0), 3) ^ ((long) ((Enum) objO).ordinal()), 3);
        } else {
            this.W = Long.rotateRight(Long.rotateRight(B() ^ ((long) 0), 3) ^ ((long) objO.hashCode()), 3);
        }
    }

    @Override // x0.o
    public void q(int i10, Object obj) {
        v1(i10, obj, g1.f22610a.a(), null);
    }

    public final void q0() {
        m5.a(this.G);
        this.f22895u.clear();
        this.f22880f.a();
        this.f22898x = null;
    }

    @Override // x0.o
    public void r(Object obj, l9.p pVar) {
        if (m()) {
            this.R.f(obj, pVar);
        } else {
            this.P.b0(obj, pVar);
        }
    }

    public final void r0() {
        Object objA = f1.w.f9977a.a("Compose:Composer.dispose");
        try {
            this.f22877c.u(this);
            q0();
            u().clear();
            this.I = true;
            y8.n0 n0Var = y8.n0.f23721a;
        } finally {
            f1.w.f9977a.b(objA);
        }
    }

    @Override // x0.o
    public void s() {
        v1(125, null, g1.f22610a.c(), null);
        this.f22894t = true;
    }

    @Override // x0.o
    public boolean t() {
        k3 k3VarI0;
        return (m() || this.A || this.f22899y || (k3VarI0 = I0()) == null || k3VarI0.n() || this.f22893s) ? false : true;
    }

    @Override // x0.o
    public e u() {
        return this.f22876b;
    }

    public final List u1(final Object obj) {
        List listU0;
        if (!this.E) {
            return z8.u.l();
        }
        j1.q qVarD = j1.b.d(this.f22878d, new l9.l() { // from class: x0.t
            @Override // l9.l
            public final Object m(Object obj2) {
                return Boolean.valueOf(u.t1(obj, obj2));
            }
        });
        return (qVarD == null || (listU0 = z8.u.u0(s1(qVarD.a(), qVarD.b()), a1())) == null) ? z8.u.l() : listU0;
    }

    @Override // x0.o
    public void v(int i10, Object obj) {
        if (!m() && this.J.n() == i10 && !m9.t.a(this.J.l(), obj) && this.B < 0) {
            this.B = this.J.k();
            this.A = true;
        }
        v1(i10, null, g1.f22610a.a(), obj);
    }

    @Override // x0.o
    public g4 w() {
        b bVarA;
        k3 k3Var = null;
        k3 k3Var2 = m5.f(this.G) ? (k3) m5.i(this.G) : null;
        if (k3Var2 != null) {
            k3Var2.I(false);
            l9.l lVarD0 = D0(k3Var2);
            if (lVarD0 != null) {
                this.P.f(lVarD0, H0());
            }
            if (k3Var2.q()) {
                k3Var2.L(false);
                this.P.j(k3Var2);
                k3Var2.M(false);
                if (k3Var2.p()) {
                    k3Var2.K(false);
                    this.A = false;
                }
            }
        }
        if (k3Var2 != null && !k3Var2.s() && (k3Var2.t() || this.f22892r)) {
            if (k3Var2.h() == null) {
                if (m()) {
                    m4 m4Var = this.L;
                    bVarA = m4Var.B(m4Var.a0());
                } else {
                    i4 i4Var = this.J;
                    bVarA = i4Var.a(i4Var.u());
                }
                k3Var2.D(bVarA);
            }
            k3Var2.F(false);
            k3Var = k3Var2;
        }
        v0(false);
        return k3Var;
    }

    @Override // x0.o
    public void x() {
        v1(125, null, g1.f22610a.b(), null);
        this.f22894t = true;
    }

    public final void x0() {
        if (!(!this.H && this.B == 100)) {
            a3.a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.B = -1;
        this.A = false;
    }

    @Override // x0.o
    public void y(l9.a aVar) {
        this.P.V(aVar);
    }

    @Override // x0.o
    public void z() {
        if (!(this.f22887m == 0)) {
            y.t("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (m()) {
            return;
        }
        k3 k3VarI0 = I0();
        if (k3VarI0 != null) {
            k3VarI0.C();
        }
        if (this.f22895u.isEmpty()) {
            r1();
        } else {
            g1();
        }
    }

    public final void z1() {
        this.B = 100;
        this.A = true;
    }
    public static y8.n0 a0(u uVar, y0.a aVar, i4 i4Var, z1 z1Var) {
        return P0(uVar, aVar, i4Var, z1Var);
    }

    public static y8.n0 W(u uVar, z1 z1Var) {
        return Q0(uVar, z1Var);
    }

    public static List X(u uVar) {
        return t0(uVar);
    }

    public static List Z(u uVar) {
        return U0(uVar);
    }

    private static void r971Rethrow(Throwable throwable) {
    }

}
