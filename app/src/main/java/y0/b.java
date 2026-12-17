package y0;

import java.util.ArrayList;
import java.util.List;
import l9.l;
import l9.p;
import m9.k;
import x0.a0;
import x0.b4;
import x0.i1;
import x0.i4;
import x0.j4;
import x0.k3;
import x0.m5;
import x0.u;
import x0.y;
import x0.y1;
import x0.z;
import x0.z1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f23327m = new a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f23328n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f23329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private y0.a f23330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23331c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f23334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f23335g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f23340l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i1 f23332d = new i1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23333e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ArrayList f23336h = m5.c(null, 1, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f23337i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f23338j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f23339k = -1;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public b(u uVar, y0.a aVar) {
        this.f23329a = uVar;
        this.f23330b = aVar;
    }

    private final void B() {
        C();
    }

    private final void C() {
        int i10 = this.f23335g;
        if (i10 > 0) {
            this.f23330b.J(i10);
            this.f23335g = 0;
        }
        if (m5.f(this.f23336h)) {
            this.f23330b.k(m5.k(this.f23336h));
            m5.a(this.f23336h);
        }
    }

    private final void D() {
        J(this, false, 1, null);
        L();
    }

    private final void E(boolean z10) {
        I(z10);
    }

    static /* synthetic */ void F(b bVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        bVar.E(z10);
    }

    private final void G(int i10, int i11, int i12) {
        B();
        this.f23330b.v(i10, i11, i12);
    }

    private final void H() {
        int i10 = this.f23340l;
        if (i10 > 0) {
            int i11 = this.f23337i;
            if (i11 >= 0) {
                K(i11, i10);
                this.f23337i = -1;
            } else {
                G(this.f23339k, this.f23338j, i10);
                this.f23338j = -1;
                this.f23339k = -1;
            }
            this.f23340l = 0;
        }
    }

    private final void I(boolean z10) {
        int iU = z10 ? r().u() : r().k();
        int i10 = iU - this.f23334f;
        if (!(i10 >= 0)) {
            y.t("Tried to seek backward");
        }
        if (i10 > 0) {
            this.f23330b.e(i10);
            this.f23334f = iU;
        }
    }

    static /* synthetic */ void J(b bVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        bVar.I(z10);
    }

    private final void K(int i10, int i11) {
        B();
        this.f23330b.z(i10, i11);
    }

    private final void l(x0.b bVar) {
        F(this, false, 1, null);
        this.f23330b.p(bVar);
        this.f23331c = true;
    }

    private final void m() {
        if (this.f23331c || !this.f23333e) {
            return;
        }
        F(this, false, 1, null);
        this.f23330b.q();
        this.f23331c = true;
    }

    private final i4 r() {
        return this.f23329a.M0();
    }

    public final void A() {
        H();
        if (m5.f(this.f23336h)) {
            m5.i(this.f23336h);
        } else {
            this.f23335g++;
        }
    }

    public final void L() {
        i4 i4VarR;
        int iU;
        if (r().x() <= 0 || this.f23332d.f(-2) == (iU = (i4VarR = r()).u())) {
            return;
        }
        m();
        if (iU > 0) {
            x0.b bVarA = i4VarR.a(iU);
            this.f23332d.h(iU);
            l(bVarA);
        }
    }

    public final void M() {
        C();
        if (this.f23331c) {
            W();
            k();
        }
    }

    public final void N(b4 b4Var) {
        this.f23330b.w(b4Var);
    }

    public final void O(k3 k3Var) {
        this.f23330b.x(k3Var);
    }

    public final void P() {
        D();
        this.f23330b.y();
        this.f23334f += r().p();
    }

    public final void Q(int i10, int i11) {
        if (i11 > 0) {
            if (!(i10 >= 0)) {
                y.t("Invalid remove index " + i10);
            }
            if (this.f23337i == i10) {
                this.f23340l += i11;
                return;
            }
            H();
            this.f23337i = i10;
            this.f23340l = i11;
        }
    }

    public final void R() {
        this.f23330b.A();
    }

    public final void S() {
        this.f23331c = false;
        this.f23332d.a();
        this.f23334f = 0;
        this.f23333e = true;
        this.f23335g = 0;
        m5.a(this.f23336h);
        this.f23337i = -1;
        this.f23338j = -1;
        this.f23339k = -1;
        this.f23340l = 0;
    }

    public final void T(y0.a aVar) {
        this.f23330b = aVar;
    }

    public final void U(boolean z10) {
        this.f23333e = z10;
    }

    public final void V(l9.a aVar) {
        this.f23330b.B(aVar);
    }

    public final void W() {
        this.f23330b.C();
    }

    public final void X(k3 k3Var) {
        this.f23330b.D(k3Var);
    }

    public final void Y(int i10) {
        if (i10 > 0) {
            D();
            this.f23330b.E(i10);
        }
    }

    public final void Z(Object obj, x0.b bVar, int i10) {
        this.f23330b.F(obj, bVar, i10);
    }

    public final void a(x0.b bVar, Object obj) {
        this.f23330b.f(bVar, obj);
    }

    public final void a0(Object obj) {
        F(this, false, 1, null);
        this.f23330b.G(obj);
    }

    public final void b(List list, f1.j jVar) {
        this.f23330b.g(list, jVar);
    }

    public final void b0(Object obj, p pVar) {
        B();
        this.f23330b.H(obj, pVar);
    }

    public final void c(y1 y1Var, a0 a0Var, z1 z1Var, z1 z1Var2) {
        this.f23330b.h(y1Var, a0Var, z1Var, z1Var2);
    }

    public final void c0(Object obj, int i10) {
        E(true);
        this.f23330b.I(obj, i10);
    }

    public final void d() {
        F(this, false, 1, null);
        this.f23330b.i();
    }

    public final void d0(Object obj) {
        B();
        this.f23330b.K(obj);
    }

    public final void e(f1.j jVar, x0.b bVar) {
        C();
        this.f23330b.j(jVar, bVar);
    }

    public final void f(l lVar, z zVar) {
        this.f23330b.l(lVar, zVar);
    }

    public final void g() {
        int iU = r().u();
        if (!(this.f23332d.f(-1) <= iU)) {
            y.t("Missed recording an endGroup");
        }
        if (this.f23332d.f(-1) == iU) {
            F(this, false, 1, null);
            this.f23332d.g();
            this.f23330b.m();
        }
    }

    public final void h() {
        this.f23330b.n();
        this.f23334f = 0;
    }

    public final void i() {
        H();
    }

    public final void j(k3 k3Var) {
        this.f23330b.o(k3Var);
    }

    public final void k() {
        if (this.f23331c) {
            F(this, false, 1, null);
            F(this, false, 1, null);
            this.f23330b.m();
            this.f23331c = false;
        }
    }

    public final void n() {
        C();
        if (this.f23332d.f22636b == 0) {
            return;
        }
        y.t("Missed recording an endGroup()");
    }

    public final y0.a o() {
        return this.f23330b;
    }

    public final boolean p() {
        return this.f23333e;
    }

    public final boolean q() {
        return r().u() - this.f23334f < 0;
    }

    public final void s(y0.a aVar, f1.j jVar) {
        this.f23330b.r(aVar, jVar);
    }

    public final void t(x0.b bVar, j4 j4Var) {
        C();
        D();
        H();
        this.f23330b.s(bVar, j4Var);
    }

    public final void u(x0.b bVar, j4 j4Var, c cVar) {
        C();
        D();
        H();
        this.f23330b.t(bVar, j4Var, cVar);
    }

    public final void v(int i10) {
        D();
        this.f23330b.u(i10);
    }

    public final void w(Object obj) {
        H();
        m5.j(this.f23336h, obj);
    }

    public final void x(int i10, int i11, int i12) {
        if (i12 > 0) {
            int i13 = this.f23340l;
            if (i13 > 0 && this.f23338j == i10 - i13 && this.f23339k == i11 - i13) {
                this.f23340l = i13 + i12;
                return;
            }
            H();
            this.f23338j = i10;
            this.f23339k = i11;
            this.f23340l = i12;
        }
    }

    public final void y(int i10) {
        this.f23334f += i10 - r().k();
    }

    public final void z(int i10) {
        this.f23334f = i10;
    }
}
