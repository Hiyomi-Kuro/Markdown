package w9;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v2 {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x003e  */
    public static final x9.h b(q2.a aVar, boolean z10) {
        n.e eVarC;
        Method methodC;
        x9.h aVar2;
        eb.a.c cVarC;
        x9.h cVar;
        Method methodM;
        if (g1.f22214p.a().d(aVar.f().l0())) {
            return x9.l.f23173a;
        }
        p pVarF = u3.f22340a.f(aVar.f().b0());
        if (pVarF instanceof p.c) {
            p.c cVar2 = (p.c) pVarF;
            eb.a.d dVarF = cVar2.f();
            if (z10) {
                if (dVarF.G()) {
                    cVarC = dVarF.B();
                } else {
                    cVarC = null;
                }
            } else if (dVarF.H()) {
                cVarC = dVarF.C();
            } else {
                cVarC = null;
            }
            Method methodQ = cVarC != null ? aVar.f().T().q(cVar2.d().getString(cVarC.x()), cVar2.d().getString(cVarC.w())) : null;
            if (methodQ != null) {
                if (!Modifier.isStatic(methodQ.getModifiers())) {
                    cVar = aVar.Z() ? new x9.i.h.a(methodQ, f(aVar)) : new x9.i.h.e(methodQ);
                } else if (d(aVar)) {
                    cVar = aVar.Z() ? new x9.i.h.b(methodQ) : new x9.i.h.f(methodQ);
                } else {
                    cVar = aVar.Z() ? new x9.i.h.c(methodQ, false, f(aVar)) : new x9.i.h.g(methodQ);
                }
                aVar2 = cVar;
            } else if (kb.k.e(aVar.f().b0()) && m9.t.a(aVar.f().b0().h(), ca.t.f7188d)) {
                Class clsS = x9.o.s(aVar.f().b0().b());
                if (clsS == null || (methodM = x9.o.m(clsS, aVar.f().b0())) == null) {
                    throw new i3("Underlying property of inline class " + aVar.f() + " should have a field");
                }
                aVar2 = aVar.Z() ? new x9.k.a(methodM, f(aVar)) : new x9.k.b(methodM);
            } else {
                Field fieldK0 = aVar.f().k0();
                if (fieldK0 == null) {
                    throw new i3("No accessors or field is found for property " + aVar.f());
                }
                aVar2 = c(aVar, z10, fieldK0);
            }
        } else if (pVarF instanceof p.a) {
            aVar2 = c(aVar, z10, ((p.a) pVarF).b());
        } else {
            if (!(pVarF instanceof p.b)) {
                if (!(pVarF instanceof p.d)) {
                    throw new y8.t();
                }
                if (z10) {
                    eVarC = ((p.d) pVarF).b();
                } else {
                    eVarC = ((p.d) pVarF).c();
                    if (eVarC == null) {
                        throw new i3("No setter found for property " + aVar.f());
                    }
                }
                Method methodQ2 = aVar.f().T().q(eVarC.c(), eVarC.b());
                if (methodQ2 != null) {
                    Modifier.isStatic(methodQ2.getModifiers());
                    return aVar.Z() ? new x9.i.h.a(methodQ2, f(aVar)) : new x9.i.h.e(methodQ2);
                }
                throw new i3("No accessor found for property " + aVar.f());
            }
            if (z10) {
                methodC = ((p.b) pVarF).b();
            } else {
                p.b bVar = (p.b) pVarF;
                methodC = bVar.c();
                if (methodC == null) {
                    throw new i3("No source found for setter of Java method property: " + bVar.b());
                }
            }
            aVar2 = aVar.Z() ? new x9.i.h.a(methodC, f(aVar)) : new x9.i.h.e(methodC);
        }
        return x9.o.j(aVar2, aVar.b0(), false, 2, null);
    }

    private static final x9.i c(q2.a aVar, boolean z10, Field field) {
        if (g(aVar.f().b0()) || !Modifier.isStatic(field.getModifiers())) {
            if (z10) {
                return aVar.Z() ? new x9.i.f.a(field, f(aVar)) : new x9.i.f.c(field);
            }
            return aVar.Z() ? new x9.i.g.a(field, e(aVar), f(aVar)) : new x9.i.g.c(field, e(aVar));
        }
        if (!d(aVar)) {
            return z10 ? new x9.i.f.e(field) : new x9.i.g.e(field, e(aVar));
        }
        if (z10) {
            return aVar.Z() ? new x9.i.f.b(field) : new x9.i.f.d(field);
        }
        return aVar.Z() ? new x9.i.g.b(field, e(aVar)) : new x9.i.g.d(field, e(aVar));
    }

    private static final boolean d(q2.a aVar) {
        return aVar.f().b0().getAnnotations().i(y3.j());
    }

    private static final boolean e(q2.a aVar) {
        return !yb.i2.l(aVar.f().b0().getType());
    }

    public static final Object f(q2.a aVar) {
        m9.t.e(aVar, "<this>");
        return aVar.f().g0();
    }

    private static final boolean g(ca.y0 y0Var) {
        ca.m mVarB = y0Var.b();
        m9.t.d(mVarB, "getContainingDeclaration(...)");
        if (!kb.i.x(mVarB)) {
            return false;
        }
        ca.m mVarB2 = mVarB.b();
        if (kb.i.C(mVarB2) || kb.i.t(mVarB2)) {
            return (y0Var instanceof wb.n0) && fb.h.f(((wb.n0) y0Var).J());
        }
        return true;
    }
}
