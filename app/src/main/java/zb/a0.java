package zb;

import c.j0;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import yb.a2;
import yb.i2;
import yb.m2;
import yb.r0;
import yb.u1;
import yb.v1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a0 {
    private static final r0 a(r0 r0Var) {
        return (r0) ec.c.b(r0Var).d();
    }

    @SuppressWarnings("unchecked")
    private static final <T extends Throwable> String b(u1 u1Var) throws T {
        StringBuilder sb2 = new StringBuilder();
        c("type: " + u1Var, sb2);
        c("hashCode: " + u1Var.hashCode(), sb2);
        c("javaClass: " + u1Var.getClass().getCanonicalName(), sb2);
        for (ca.m mVarD = u1Var.d(); mVarD != null; mVarD = mVarD.b()) {
            try {
                c("fqName: " + jb.n.f12994h.M(mVarD), sb2);
            } catch (IOException failure) {
                throw (T) failure;
            }
            c("javaClass: " + mVarD.getClass().getCanonicalName(), sb2);
        }
        return sb2.toString();
    }

    private static final StringBuilder c(String str, StringBuilder sb2) {
        m9.t.e(str, "<this>");
        sb2.append(str);
        sb2.append('\n');
        return sb2;
    }

    public static final r0 d(r0 r0Var, r0 r0Var2, x xVar) {
        m9.t.e(r0Var, "subtype");
        m9.t.e(r0Var2, "supertype");
        m9.t.e(xVar, "typeCheckingProcedureCallbacks");
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new u(r0Var, null));
        u1 u1VarT0 = r0Var2.T0();
        while (!arrayDeque.isEmpty()) {
            u uVar = (u) arrayDeque.poll();
            r0 r0VarB = uVar.b();
            u1 u1VarT1 = r0VarB.T0();
            if (xVar.a(u1VarT1, u1VarT0)) {
                boolean zU0 = r0VarB.U0();
                for (u uVarA = uVar.a(); uVarA != null; uVarA = uVarA.a()) {
                    r0 r0VarB2 = uVarA.b();
                    List listR0 = r0VarB2.R0();
                    if (!j0.a(listR0) || !listR0.isEmpty()) {
                        Iterator it = listR0.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                r0VarB = v1.f24021c.a(r0VarB2).c().o(r0VarB, m2.INVARIANT);
                                m9.t.b(r0VarB);
                                break;
                            }
                            m2 m2VarA = ((a2) it.next()).a();
                            m2 m2Var = m2.INVARIANT;
                            if (m2VarA != m2Var) {
                                r0 r0VarO = lb.e.h(v1.f24021c.a(r0VarB2), false, 1, null).c().o(r0VarB, m2Var);
                                m9.t.d(r0VarO, "safeSubstitute(...)");
                                r0VarB = a(r0VarO);
                                break;
                            }
                        }
                    } else {
                        r0VarB = v1.f24021c.a(r0VarB2).c().o(r0VarB, m2.INVARIANT);
                        m9.t.b(r0VarB);
                        break;
                    }
                    zU0 = zU0 || r0VarB2.U0();
                }
                u1 u1VarT2 = r0VarB.T0();
                if (xVar.a(u1VarT2, u1VarT0)) {
                    return i2.p(r0VarB, zU0);
                }
                throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + b(u1VarT2) + ", \n\nsupertype: " + b(u1VarT0) + " \n" + xVar.a(u1VarT2, u1VarT0));
            }
            for (r0 r0Var3 : (java.lang.Iterable<r0>) u1VarT1.c()) {
                m9.t.b(r0Var3);
                arrayDeque.add(new u(r0Var3, uVar));
            }
        }
        return null;
    }
}
