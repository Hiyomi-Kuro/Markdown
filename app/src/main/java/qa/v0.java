package qa;

import ca.w1;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v0 {
    public static final da.c a(ta.k kVar, xa.c0 c0Var) {
        Object next;
        m9.t.e(kVar, "c");
        m9.t.e(c0Var, "wildcardType");
        if (c0Var.E() == null) {
            throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
        }
        Iterator it = new ta.g(kVar, c0Var, false, 4, null).iterator();
        while (it.hasNext()) {
            next = it.next();
            da.c cVar = (da.c) next;
            for (gb.c cVar2 : b0.e()) {
                if (m9.t.a(cVar.e(), cVar2)) {
                    return (da.c) next;
                }
            }
        }
        next = null;
        return (da.c) next;
    }

    public static final boolean b(ca.b bVar) {
        m9.t.e(bVar, "memberDescriptor");
        return (bVar instanceof ca.z) && m9.t.a(bVar.T(sa.e.W), Boolean.TRUE);
    }

    public static final boolean c(e0 e0Var) {
        m9.t.e(e0Var, "javaTypeEnhancementState");
        return e0Var.b().m(b0.d()) == p0.STRICT;
    }

    public static final ca.u d(w1 w1Var) {
        m9.t.e(w1Var, "<this>");
        ca.u uVarG = y.g(w1Var);
        m9.t.d(uVarG, "toDescriptorVisibility(...)");
        return uVarG;
    }
}
