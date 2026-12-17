package ac;

import ca.e0;
import ca.g1;
import ca.h0;
import java.util.List;
import m9.t;
import yb.d2;
import yb.f2;
import z8.u;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends fa.k {
    private static h0 checkedNameContext(gb.f fVar) {
        t.e(fVar, "name");
        return l.f983a.i();
    }

    public a(gb.f fVar) {
        super(checkedNameContext(fVar), fVar, e0.OPEN, ca.f.CLASS, u.l(), g1.f7161a, false, xb.f.f23198e);
        l lVar = l.f983a;
        g1 g1Var = g1.f7161a;
        fa.i iVarT1 = fa.i.t1(this, da.h.f9348e.b(), true, g1Var);
        iVarT1.w1(u.l(), ca.t.f7189e);
        t.d(iVarT1, "apply(...)");
        h hVar = h.SCOPE_FOR_ERROR_CLASS;
        String string = iVarT1.getName().toString();
        t.d(string, "toString(...)");
        rb.k kVarB = l.b(hVar, string, "");
        k kVar = k.H0;
        iVarT1.m1(new i(lVar.e(kVar, new String[0]), kVarB, kVar, null, false, new String[0], 24, null));
        Q0(kVarB, x0.c(iVarT1), iVarT1);
    }

    @Override // fa.a, ca.i1
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public ca.e c(f2 f2Var) {
        t.e(f2Var, "substitutor");
        return this;
    }

    @Override // fa.a, fa.z
    public rb.k M(d2 d2Var, zb.g gVar) {
        t.e(d2Var, "typeSubstitution");
        t.e(gVar, "kotlinTypeRefiner");
        h hVar = h.SCOPE_FOR_ERROR_CLASS;
        String string = getName().toString();
        t.d(string, "toString(...)");
        return l.b(hVar, string, d2Var.toString());
    }

    @Override // fa.k
    public String toString() {
        String strF = getName().f();
        t.d(strF, "asString(...)");
        return strF;
    }
}
