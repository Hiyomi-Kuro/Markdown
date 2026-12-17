package lb;

import ca.h;
import java.util.Collection;
import java.util.List;
import m9.t;
import yb.a2;
import yb.m2;
import yb.r0;
import z8.u;
import z9.i;
import zb.g;
import zb.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a2 f14149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f14150b;

    public c(a2 a2Var) {
        t.e(a2Var, "projection");
        this.f14149a = a2Var;
        f().a();
        m2 m2Var = m2.INVARIANT;
    }

    @Override // yb.u1
    public List a() {
        return u.l();
    }

    @Override // yb.u1
    public Collection c() {
        r0 type = f().a() == m2.OUT_VARIANCE ? f().getType() : i().J();
        t.b(type);
        return u.e(type);
    }

    @Override // yb.u1
    public /* bridge */ /* synthetic */ h d() {
        return (h) (Object) g();
    }

    @Override // yb.u1
    public boolean e() {
        return false;
    }

    @Override // lb.b
    public a2 f() {
        return this.f14149a;
    }

    public Void g() {
        return null;
    }

    public final n h() {
        return this.f14150b;
    }

    @Override // yb.u1
    public i i() {
        i iVarI = f().getType().T0().i();
        t.d(iVarI, "getBuiltIns(...)");
        return iVarI;
    }

    @Override // yb.u1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public c b(g gVar) {
        t.e(gVar, "kotlinTypeRefiner");
        a2 a2VarB = f().b(gVar);
        t.d(a2VarB, "refine(...)");
        return new c(a2VarB);
    }

    public final void k(n nVar) {
        this.f14150b = nVar;
    }

    public String toString() {
        return "CapturedTypeConstructor(" + f() + ')';
    }
}
