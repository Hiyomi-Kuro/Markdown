package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x2 {
    public static final Object a(c9.e eVar) {
        Object objF;
        c9.i context = eVar.getContext();
        u1.i(context);
        c9.e eVarC = d9.b.c(eVar);
        tc.j jVar = eVarC instanceof tc.j ? (tc.j) eVarC : null;
        if (jVar == null) {
            objF = y8.n0.f23721a;
        } else {
            if (jVar.f19569s.c0(context)) {
                jVar.m(context, y8.n0.f23721a);
            } else {
                w2 w2Var = new w2();
                c9.i iVarY = context.y(w2Var);
                y8.n0 n0Var = y8.n0.f23721a;
                jVar.m(iVarY, n0Var);
                objF = (!w2Var.f15038q || tc.k.d(jVar)) ? d9.b.f() : n0Var;
            }
            objF = d9.b.f();
        }
        if (objF == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objF == d9.b.f() ? objF : y8.n0.f23721a;
    }
}
