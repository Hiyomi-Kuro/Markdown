package w9;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class m3 extends m9.q0 {
    private static g1 k(m9.f fVar) {
        t9.e eVarN = fVar.n();
        return eVarN instanceof g1 ? (g1) eVarN : l.f22256s;
    }

    @Override // m9.q0
    public t9.f a(m9.p pVar) {
        return new l1(k(pVar), pVar.getName(), pVar.p(), pVar.i());
    }

    @Override // m9.q0
    public t9.c b(Class cls) {
        return i.k(cls);
    }

    @Override // m9.q0
    public t9.e c(Class cls, String str) {
        return i.l(cls);
    }

    @Override // m9.q0
    public t9.h d(m9.x xVar) {
        return new n1(k(xVar), xVar.getName(), xVar.p(), xVar.i());
    }

    @Override // m9.q0
    public t9.i e(m9.z zVar) {
        return new p1(k(zVar), zVar.getName(), zVar.p(), zVar.i());
    }

    @Override // m9.q0
    public t9.l f(m9.d0 d0Var) {
        return new h2(k(d0Var), d0Var.getName(), d0Var.p(), d0Var.i());
    }

    @Override // m9.q0
    public t9.m g(m9.f0 f0Var) {
        return new k2(k(f0Var), f0Var.getName(), f0Var.p(), f0Var.i());
    }

    @Override // m9.q0
    public t9.n h(m9.h0 h0Var) {
        return new n2(k(h0Var), h0Var.getName(), h0Var.p());
    }

    @Override // m9.q0
    public String i(m9.o oVar) {
        l1 l1VarC;
        t9.f fVarA = v9.e.a(oVar);
        if (fVarA == null || (l1VarC = y3.c(fVarA)) == null) {
            return super.i(oVar);
        }
        try {
            return t3.f22333a.t(l1VarC);
        } catch (IOException failure) {
            throw throwUnchecked(failure);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
        throw (T) failure;
    }

    @Override // m9.q0
    public String j(m9.v vVar) {
        return i(vVar);
    }
}
