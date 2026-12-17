package f1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p.a1;
import p.b1;
import p.o0;
import p.p0;
import p.z0;
import x0.a4;
import x0.b4;
import x0.k3;
import x0.m5;
import x0.z3;
import y8.n0;
import z0.c;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set f9958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j1.f f9959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f9960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p0 f9961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f9962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f9963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f9964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p0 f9965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private o0 f9966i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList f9967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a1 f9968k;

    public p() {
        c cVar = new c(new b4[16], 0);
        this.f9960c = cVar;
        this.f9961d = b1.b();
        this.f9962e = cVar;
        this.f9963f = new c(new Object[16], 0);
        this.f9964g = new c(new l9.a[16], 0);
    }

    private final void l(c cVar) {
        Set set = this.f9958a;
        if (set == null) {
            return;
        }
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        for (int i10 = 0; i10 < iN; i10++) {
            b4 b4Var = (b4) objArr[i10];
            a4 a4VarB = b4Var.b();
            set.remove(a4VarB);
            try {
                a4VarB.h();
                n0 n0Var = n0.f23721a;
            } catch (Throwable th) {
                j1.f fVar = this.f9959b;
                if (fVar != null) {
                    fVar.e(th, b4Var);
                }
                throw th;
            }
        }
    }

    private static final boolean p(b4 b4Var, c cVar) {
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        for (int i10 = 0; i10 < iN; i10++) {
            a4 a4VarB = ((b4) objArr[i10]).b();
            if (a4VarB instanceof k) {
                c cVarA = ((k) a4VarB).a();
                if (cVarA.r(b4Var) || p(b4Var, cVarA)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void s(Object obj) {
        this.f9963f.b(obj);
    }

    @Override // x0.z3
    public void a(k3 k3Var) {
        o0 o0Var = this.f9966i;
        k kVar = o0Var != null ? (k) o0Var.e(k3Var) : null;
        if (kVar != null) {
            ArrayList arrayListC = this.f9967j;
            if (arrayListC == null) {
                arrayListC = m5.c(null, 1, null);
                this.f9967j = arrayListC;
            }
            m5.j(arrayListC, this.f9962e);
            this.f9962e = kVar.a();
        }
    }

    @Override // x0.z3
    public void b(b4 b4Var) {
        this.f9962e.b(b4Var);
        this.f9961d.h(b4Var);
    }

    @Override // x0.z3
    public void c(k3 k3Var) {
        c cVar;
        o0 o0Var = this.f9966i;
        if (o0Var == null || ((k) o0Var.e(k3Var)) == null) {
            return;
        }
        ArrayList arrayList = this.f9967j;
        if (arrayList != null && (cVar = (c) m5.i(arrayList)) != null) {
            this.f9962e = cVar;
        }
        o0Var.u(k3Var);
    }

    @Override // x0.z3
    public void d(k3 k3Var) {
        Set set = this.f9958a;
        if (set == null) {
            return;
        }
        k kVar = new k(set);
        o0 o0VarB = this.f9966i;
        if (o0VarB == null) {
            o0VarB = z0.b();
            this.f9966i = o0VarB;
        }
        o0VarB.x(k3Var, kVar);
        this.f9962e.b(new b4(kVar, null));
    }

    @Override // x0.z3
    public void e(b4 b4Var) {
        if (this.f9961d.a(b4Var)) {
            this.f9961d.y(b4Var);
            if (!this.f9962e.r(b4Var) && !this.f9960c.r(b4Var)) {
                p(b4Var, this.f9960c);
            }
            Set set = this.f9958a;
            if (set == null) {
                return;
            } else {
                set.add(b4Var.b());
            }
        }
        a1 a1Var = this.f9968k;
        if (a1Var == null || !a1Var.a(b4Var)) {
            s(b4Var);
        }
    }

    @Override // x0.z3
    public void f(x0.j jVar) {
        p0 p0VarB = this.f9965h;
        if (p0VarB == null) {
            p0VarB = b1.b();
            this.f9965h = p0VarB;
        }
        p0VarB.w(jVar);
        s(jVar);
    }

    @Override // x0.z3
    public void g(x0.j jVar) {
        s(jVar);
    }

    @Override // x0.z3
    public void h(l9.a aVar) {
        this.f9964g.b(aVar);
    }

    public final void i() {
        this.f9958a = null;
        this.f9959b = null;
        this.f9960c.k();
        this.f9961d.m();
        this.f9962e = this.f9960c;
        this.f9963f.k();
        this.f9964g.k();
        this.f9965h = null;
        this.f9966i = null;
        this.f9967j = null;
    }

    public final void j() {
        Set set = this.f9958a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Object objA = w.f9977a.a("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                a4 a4Var = (a4) it.next();
                it.remove();
                a4Var.e();
            }
            n0 n0Var = n0.f23721a;
        } finally {
            w.f9977a.b(objA);
        }
    }

    public final void k(x0.j jVar) {
        if (this.f9963f.r(jVar)) {
            jVar.j();
        }
    }

    public final void m() {
        Set set = this.f9958a;
        if (set == null) {
            return;
        }
        this.f9968k = null;
        if (this.f9963f.n() != 0) {
            Object objA = w.f9977a.a("Compose:onForgotten");
            try {
                p0 p0Var = this.f9965h;
                int iN = this.f9963f.n();
                while (true) {
                    iN--;
                    if (-1 >= iN) {
                        break;
                    }
                    Object obj = this.f9963f.f24249p[iN];
                    try {
                        if (obj instanceof b4) {
                            a4 a4VarB = ((b4) obj).b();
                            set.remove(a4VarB);
                            a4VarB.g();
                        }
                        if (obj instanceof x0.j) {
                            if (p0Var == null || !p0Var.a(obj)) {
                                ((x0.j) obj).j();
                            } else {
                                ((x0.j) obj).h();
                            }
                        }
                        n0 n0Var = n0.f23721a;
                    } catch (Throwable th) {
                        j1.f fVar = this.f9959b;
                        if (fVar != null) {
                            fVar.e(th, obj);
                        }
                        throw th;
                    }
                }
                n0 n0Var2 = n0.f23721a;
                w.f9977a.b(objA);
            } catch (Throwable th2) {
                w.f9977a.b(objA);
                throw th2;
            }
        }
        if (this.f9960c.n() != 0) {
            Object objA2 = w.f9977a.a("Compose:onRemembered");
            try {
                l(this.f9960c);
                n0 n0Var3 = n0.f23721a;
            } finally {
                w.f9977a.b(objA2);
            }
        }
    }

    public final void n() {
        if (this.f9964g.n() != 0) {
            Object objA = w.f9977a.a("Compose:sideeffects");
            try {
                c cVar = this.f9964g;
                Object[] objArr = cVar.f24249p;
                int iN = cVar.n();
                for (int i10 = 0; i10 < iN; i10++) {
                    ((l9.a) objArr[i10]).b();
                }
                this.f9964g.k();
                n0 n0Var = n0.f23721a;
            } finally {
                w.f9977a.b(objA);
            }
        }
    }

    public final a1 o() {
        if (!this.f9961d.e()) {
            return null;
        }
        p0 p0Var = this.f9961d;
        this.f9961d = b1.b();
        this.f9960c.k();
        return p0Var;
    }

    public final void q(a1 a1Var) {
        this.f9968k = a1Var;
    }

    public final void r(Set set, j1.f fVar) {
        i();
        this.f9958a = set;
        this.f9959b = fVar;
    }
}
