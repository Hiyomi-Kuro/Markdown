package ca;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y {
    public static final e b(h0 h0Var, gb.b bVar) {
        m9.t.e(h0Var, "<this>");
        m9.t.e(bVar, "classId");
        h hVarC = c(h0Var, bVar);
        if (hVarC instanceof e) {
            return (e) hVarC;
        }
        return null;
    }

    public static final h c(h0 h0Var, gb.b bVar) {
        m9.t.e(h0Var, "<this>");
        m9.t.e(bVar, "classId");
        h0 h0VarA = kb.s.a(h0Var);
        if (h0VarA == null) {
            u0 u0VarZ0 = h0Var.z0(bVar.f());
            List listE = bVar.g().e();
            h hVarE = u0VarZ0.u().e((gb.f) z8.u.b0(listE), ka.d.FROM_DESERIALIZATION);
            if (hVarE == null) {
                return null;
            }
            for (gb.f fVar : ((List<gb.f>) listE.subList(1, listE.size()))) {
                if (!(hVarE instanceof e)) {
                    return null;
                }
                h hVarE2 = ((e) hVarE).E0().e(fVar, ka.d.FROM_DESERIALIZATION);
                hVarE = hVarE2 instanceof e ? (e) hVarE2 : null;
                if (hVarE == null) {
                    return null;
                }
            }
            return hVarE;
        }
        u0 u0VarZ1 = h0VarA.z0(bVar.f());
        List listE2 = bVar.g().e();
        h hVarE3 = u0VarZ1.u().e((gb.f) z8.u.b0(listE2), ka.d.FROM_DESERIALIZATION);
        if (hVarE3 != null) {
            for (gb.f fVar2 : ((List<gb.f>) listE2.subList(1, listE2.size()))) {
                if (!(hVarE3 instanceof e)) {
                    hVarE3 = null;
                    break;
                }
                h hVarE4 = ((e) hVarE3).E0().e(fVar2, ka.d.FROM_DESERIALIZATION);
                hVarE3 = hVarE4 instanceof e ? (e) hVarE4 : null;
                if (hVarE3 == null) {
                    break;
                }
            }
        }
        if (hVarE3 != null) {
            return hVarE3;
        }
        u0 u0VarZ2 = h0Var.z0(bVar.f());
        List listE3 = bVar.g().e();
        h hVarE5 = u0VarZ2.u().e((gb.f) z8.u.b0(listE3), ka.d.FROM_DESERIALIZATION);
        if (hVarE5 == null) {
            return null;
        }
        for (gb.f fVar3 : ((List<gb.f>) listE3.subList(1, listE3.size()))) {
            if (!(hVarE5 instanceof e)) {
                return null;
            }
            h hVarE6 = ((e) hVarE5).E0().e(fVar3, ka.d.FROM_DESERIALIZATION);
            hVarE5 = hVarE6 instanceof e ? (e) hVarE6 : null;
            if (hVarE5 == null) {
                return null;
            }
        }
        return hVarE5;
    }

    public static final e d(h0 h0Var, gb.b bVar, m0 m0Var) {
        m9.t.e(h0Var, "<this>");
        m9.t.e(bVar, "classId");
        m9.t.e(m0Var, "notFoundClasses");
        e eVarB = b(h0Var, bVar);
        return eVarB != null ? eVarB : m0Var.d(bVar, kc.k.O(kc.k.H(kc.k.n(bVar, new m9.g0(gb.b.class, "outerClassId", "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;", 0) { // from class: ca.y.a
            @Override // m9.g0, t9.m
            public Object get(Object obj) {
                return ((gb.b) obj).e();
            }
        }), x.f7220p)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(gb.b bVar) {
        m9.t.e(bVar, "it");
        return 0;
    }

    public static final k1 f(h0 h0Var, gb.b bVar) {
        m9.t.e(h0Var, "<this>");
        m9.t.e(bVar, "classId");
        h hVarC = c(h0Var, bVar);
        if (hVarC instanceof k1) {
            return (k1) hVarC;
        }
        return null;
    }
}
