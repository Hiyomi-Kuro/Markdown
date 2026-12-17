package androidx.glance.appwidget.protobuf;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class h implements x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f4730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4733d = 0;

    private h(g gVar) {
        g gVar2 = (g) u.b(gVar, "input");
        this.f4730a = gVar2;
        gVar2.f4709d = this;
    }

    public static h O(g gVar) {
        h hVar = gVar.f4709d;
        return hVar != null ? hVar : new h(gVar);
    }

    private void P(Object obj, y0 y0Var, m mVar) throws v {
        int i10 = this.f4732c;
        this.f4732c = j1.c(j1.a(this.f4731b), 4);
        try {
            y0Var.i(obj, this, mVar);
            if (this.f4731b != this.f4732c) {
                throw v.h();
            }
            this.f4732c = i10;
        } catch (Throwable th) {
            this.f4732c = i10;
            throw th;
        }
    }

    private void Q(Object obj, y0 y0Var, m mVar) throws v {
        int iD = this.f4730a.D();
        g gVar = this.f4730a;
        if (gVar.f4706a >= gVar.f4707b) {
            throw v.i();
        }
        int iM = gVar.m(iD);
        this.f4730a.f4706a++;
        y0Var.i(obj, this, mVar);
        this.f4730a.a(0);
        g gVar2 = this.f4730a;
        gVar2.f4706a--;
        gVar2.l(iM);
    }

    private Object R(y0 y0Var, m mVar) throws v {
        Object objF = y0Var.f();
        P(objF, y0Var, mVar);
        y0Var.b(objF);
        return objF;
    }

    private Object S(y0 y0Var, m mVar) throws v {
        Object objF = y0Var.f();
        Q(objF, y0Var, mVar);
        y0Var.b(objF);
        return objF;
    }

    private void U(int i10) throws v {
        if (this.f4730a.e() != i10) {
            throw v.m();
        }
    }

    private void V(int i10) throws v.a {
        if (j1.b(this.f4731b) != i10) {
            throw v.e();
        }
    }

    private void W(int i10) throws v {
        if ((i10 & 3) != 0) {
            throw v.h();
        }
    }

    private void X(int i10) throws v {
        if ((i10 & 7) != 0) {
            throw v.h();
        }
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void A(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 2) {
            int iD = this.f4730a.D();
            W(iD);
            int iE = this.f4730a.e() + iD;
            do {
                list.add(Float.valueOf(this.f4730a.t()));
            } while (this.f4730a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw v.e();
        }
        do {
            list.add(Float.valueOf(this.f4730a.t()));
            if (this.f4730a.f()) {
                return;
            } else {
                iC = this.f4730a.C();
            }
        } while (iC == this.f4731b);
        this.f4733d = iC;
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public int B() throws v.a {
        V(0);
        return this.f4730a.u();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public boolean C() throws v {
        int i10;
        if (this.f4730a.f() || (i10 = this.f4731b) == this.f4732c) {
            return false;
        }
        return this.f4730a.F(i10);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public int D() throws v.a {
        V(5);
        return this.f4730a.w();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void E(List list) throws v {
        int iC;
        if (j1.b(this.f4731b) != 2) {
            throw v.e();
        }
        do {
            list.add(z());
            if (this.f4730a.f()) {
                return;
            } else {
                iC = this.f4730a.C();
            }
        } while (iC == this.f4731b);
        this.f4733d = iC;
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void F(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 1) {
            do {
                list.add(Double.valueOf(this.f4730a.p()));
                if (this.f4730a.f()) {
                    return;
                } else {
                    iC = this.f4730a.C();
                }
            } while (iC == this.f4731b);
            this.f4733d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iD = this.f4730a.D();
        X(iD);
        int iE = this.f4730a.e() + iD;
        do {
            list.add(Double.valueOf(this.f4730a.p()));
        } while (this.f4730a.e() < iE);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public long G() throws v.a {
        V(0);
        return this.f4730a.v();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public String H() throws v {
        V(2);
        return this.f4730a.B();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void I(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 1) {
            do {
                list.add(Long.valueOf(this.f4730a.s()));
                if (this.f4730a.f()) {
                    return;
                } else {
                    iC = this.f4730a.C();
                }
            } while (iC == this.f4731b);
            this.f4733d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iD = this.f4730a.D();
        X(iD);
        int iE = this.f4730a.e() + iD;
        do {
            list.add(Long.valueOf(this.f4730a.s()));
        } while (this.f4730a.e() < iE);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void J(Map map, c0.a aVar, m mVar) throws v {
        V(2);
        this.f4730a.m(this.f4730a.D());
        throw null;
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void K(List list, y0 y0Var, m mVar) throws v {
        int iC;
        if (j1.b(this.f4731b) != 3) {
            throw v.e();
        }
        int i10 = this.f4731b;
        do {
            list.add(R(y0Var, mVar));
            if (this.f4730a.f() || this.f4733d != 0) {
                return;
            } else {
                iC = this.f4730a.C();
            }
        } while (iC == i10);
        this.f4733d = iC;
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void L(List list, y0 y0Var, m mVar) throws v {
        int iC;
        if (j1.b(this.f4731b) != 2) {
            throw v.e();
        }
        int i10 = this.f4731b;
        do {
            list.add(S(y0Var, mVar));
            if (this.f4730a.f() || this.f4733d != 0) {
                return;
            } else {
                iC = this.f4730a.C();
            }
        } while (iC == i10);
        this.f4733d = iC;
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void M(Object obj, y0 y0Var, m mVar) throws v {
        V(3);
        P(obj, y0Var, mVar);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void N(Object obj, y0 y0Var, m mVar) throws v {
        V(2);
        Q(obj, y0Var, mVar);
    }

    public void T(List list, boolean z10) throws v {
        int iC;
        if (j1.b(this.f4731b) != 2) {
            throw v.e();
        }
        do {
            list.add(z10 ? H() : v());
            if (this.f4730a.f()) {
                return;
            } else {
                iC = this.f4730a.C();
            }
        } while (iC == this.f4731b);
        this.f4733d = iC;
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void a(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f4730a.y()));
                if (this.f4730a.f()) {
                    return;
                } else {
                    iC = this.f4730a.C();
                }
            } while (iC == this.f4731b);
            this.f4733d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f4730a.e() + this.f4730a.D();
        do {
            list.add(Integer.valueOf(this.f4730a.y()));
        } while (this.f4730a.e() < iE);
        U(iE);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public long b() throws v.a {
        V(0);
        return this.f4730a.E();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public long c() throws v.a {
        V(1);
        return this.f4730a.s();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void d(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 2) {
            int iD = this.f4730a.D();
            W(iD);
            int iE = this.f4730a.e() + iD;
            do {
                list.add(Integer.valueOf(this.f4730a.w()));
            } while (this.f4730a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw v.e();
        }
        do {
            list.add(Integer.valueOf(this.f4730a.w()));
            if (this.f4730a.f()) {
                return;
            } else {
                iC = this.f4730a.C();
            }
        } while (iC == this.f4731b);
        this.f4733d = iC;
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void e(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f4730a.z()));
                if (this.f4730a.f()) {
                    return;
                } else {
                    iC = this.f4730a.C();
                }
            } while (iC == this.f4731b);
            this.f4733d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f4730a.e() + this.f4730a.D();
        do {
            list.add(Long.valueOf(this.f4730a.z()));
        } while (this.f4730a.e() < iE);
        U(iE);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void f(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f4730a.D()));
                if (this.f4730a.f()) {
                    return;
                } else {
                    iC = this.f4730a.C();
                }
            } while (iC == this.f4731b);
            this.f4733d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f4730a.e() + this.f4730a.D();
        do {
            list.add(Integer.valueOf(this.f4730a.D()));
        } while (this.f4730a.e() < iE);
        U(iE);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public int g() throws v.a {
        V(5);
        return this.f4730a.r();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public boolean h() throws v.a {
        V(0);
        return this.f4730a.n();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public long i() throws v.a {
        V(1);
        return this.f4730a.x();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void j(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f4730a.E()));
                if (this.f4730a.f()) {
                    return;
                } else {
                    iC = this.f4730a.C();
                }
            } while (iC == this.f4731b);
            this.f4733d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f4730a.e() + this.f4730a.D();
        do {
            list.add(Long.valueOf(this.f4730a.E()));
        } while (this.f4730a.e() < iE);
        U(iE);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public int k() throws v.a {
        V(0);
        return this.f4730a.D();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void l(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f4730a.v()));
                if (this.f4730a.f()) {
                    return;
                } else {
                    iC = this.f4730a.C();
                }
            } while (iC == this.f4731b);
            this.f4733d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f4730a.e() + this.f4730a.D();
        do {
            list.add(Long.valueOf(this.f4730a.v()));
        } while (this.f4730a.e() < iE);
        U(iE);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void m(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 1) {
            do {
                list.add(Long.valueOf(this.f4730a.x()));
                if (this.f4730a.f()) {
                    return;
                } else {
                    iC = this.f4730a.C();
                }
            } while (iC == this.f4731b);
            this.f4733d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iD = this.f4730a.D();
        X(iD);
        int iE = this.f4730a.e() + iD;
        do {
            list.add(Long.valueOf(this.f4730a.x()));
        } while (this.f4730a.e() < iE);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void n(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f4730a.u()));
                if (this.f4730a.f()) {
                    return;
                } else {
                    iC = this.f4730a.C();
                }
            } while (iC == this.f4731b);
            this.f4733d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f4730a.e() + this.f4730a.D();
        do {
            list.add(Integer.valueOf(this.f4730a.u()));
        } while (this.f4730a.e() < iE);
        U(iE);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void o(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f4730a.q()));
                if (this.f4730a.f()) {
                    return;
                } else {
                    iC = this.f4730a.C();
                }
            } while (iC == this.f4731b);
            this.f4733d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f4730a.e() + this.f4730a.D();
        do {
            list.add(Integer.valueOf(this.f4730a.q()));
        } while (this.f4730a.e() < iE);
        U(iE);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public int p() throws v.a {
        V(0);
        return this.f4730a.q();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public int q() {
        return this.f4731b;
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void r(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 2) {
            int iD = this.f4730a.D();
            W(iD);
            int iE = this.f4730a.e() + iD;
            do {
                list.add(Integer.valueOf(this.f4730a.r()));
            } while (this.f4730a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw v.e();
        }
        do {
            list.add(Integer.valueOf(this.f4730a.r()));
            if (this.f4730a.f()) {
                return;
            } else {
                iC = this.f4730a.C();
            }
        } while (iC == this.f4731b);
        this.f4733d = iC;
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public double readDouble() throws v.a {
        V(1);
        return this.f4730a.p();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public float readFloat() throws v.a {
        V(5);
        return this.f4730a.t();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public int s() throws v.a {
        V(0);
        return this.f4730a.y();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public long t() throws v.a {
        V(0);
        return this.f4730a.z();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void u(List list) throws v {
        int iC;
        int iB = j1.b(this.f4731b);
        if (iB == 0) {
            do {
                list.add(Boolean.valueOf(this.f4730a.n()));
                if (this.f4730a.f()) {
                    return;
                } else {
                    iC = this.f4730a.C();
                }
            } while (iC == this.f4731b);
            this.f4733d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f4730a.e() + this.f4730a.D();
        do {
            list.add(Boolean.valueOf(this.f4730a.n()));
        } while (this.f4730a.e() < iE);
        U(iE);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public String v() throws v {
        V(2);
        return this.f4730a.A();
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public int w() throws v {
        int i10 = this.f4733d;
        if (i10 != 0) {
            this.f4731b = i10;
            this.f4733d = 0;
        } else {
            this.f4731b = this.f4730a.C();
        }
        int i11 = this.f4731b;
        return (i11 == 0 || i11 == this.f4732c) ? IntCompanionObject.MAX_VALUE : j1.a(i11);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void x(List list) throws v {
        T(list, false);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public void y(List list) throws v {
        T(list, true);
    }

    @Override // androidx.glance.appwidget.protobuf.x0
    public f z() throws v {
        V(2);
        return this.f4730a.o();
    }
}
