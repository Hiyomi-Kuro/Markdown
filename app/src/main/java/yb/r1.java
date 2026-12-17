package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r1 {
    public static final q1 a(q1 q1Var, da.h hVar) {
        q1 q1VarW;
        m9.t.e(q1Var, "<this>");
        m9.t.e(hVar, "newAnnotations");
        if (t.a(q1Var) == hVar) {
            return q1Var;
        }
        s sVarB = t.b(q1Var);
        if (sVarB != null && (q1VarW = q1Var.w(sVarB)) != null) {
            q1Var = q1VarW;
        }
        return (hVar.iterator().hasNext() || !hVar.isEmpty()) ? q1Var.v(new s(hVar)) : q1Var;
    }

    public static final q1 b(da.h hVar) {
        m9.t.e(hVar, "<this>");
        return p1.a.a(x.f24028a, hVar, null, null, 6, null);
    }
}
