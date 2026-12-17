package u1;

import p.b1;
import r1.b3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f19981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f19982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p.p0 f19983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p.p0 f19984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f19985e;

    public final boolean i(c cVar) {
        if (!this.f19985e) {
            b3.a("Only add dependencies during a tracking");
        }
        p.p0 p0Var = this.f19983c;
        if (p0Var != null) {
            m9.t.b(p0Var);
            p0Var.h(cVar);
        } else if (this.f19981a != null) {
            p.p0 p0VarB = b1.b();
            c cVar2 = this.f19981a;
            m9.t.b(cVar2);
            p0VarB.h(cVar2);
            p0VarB.h(cVar);
            this.f19983c = p0VarB;
            this.f19981a = null;
        } else {
            this.f19981a = cVar;
        }
        p.p0 p0Var2 = this.f19984d;
        if (p0Var2 != null) {
            m9.t.b(p0Var2);
            return !p0Var2.y(cVar);
        }
        if (this.f19982b != cVar) {
            return true;
        }
        this.f19982b = null;
        return false;
    }

    public static final p.p0 a(a aVar) {
        return aVar.f19983c;
    }

    public static final c b(a aVar) {
        return aVar.f19981a;
    }

    public static final p.p0 c(a aVar) {
        return aVar.f19984d;
    }

    public static final c d(a aVar) {
        return aVar.f19982b;
    }

    public static final void e(a aVar, c cVar) {
        aVar.f19981a = cVar;
    }

    public static final void f(a aVar, p.p0 p0Var) {
        aVar.f19984d = p0Var;
    }

    public static final void g(a aVar, c cVar) {
        aVar.f19982b = cVar;
    }

    public static final void h(a aVar, boolean z10) {
        aVar.f19985e = z10;
    }

}
