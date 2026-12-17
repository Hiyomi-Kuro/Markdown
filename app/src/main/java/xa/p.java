package xa;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p {
    private static final boolean a(r rVar) {
        gb.c cVarE;
        b0 b0Var = (b0) z8.u.z0(rVar.l());
        x type = b0Var != null ? b0Var.getType() : null;
        j jVar = type instanceof j ? (j) type : null;
        if (jVar == null) {
            return false;
        }
        i iVarF = jVar.f();
        return (iVarF instanceof g) && (cVarE = ((g) iVarF).e()) != null && m9.t.a(cVarE.a(), "java.lang.Object");
    }

    private static final boolean b(r rVar) {
        String strF = rVar.getName().f();
        int iHashCode = strF.hashCode();
        if (iHashCode != -1776922004) {
            if (iHashCode == -1295482945) {
                if (strF.equals("equals")) {
                    return a(rVar);
                }
                return false;
            }
            if (iHashCode != 147696667 || !strF.equals("hashCode")) {
                return false;
            }
        } else if (!strF.equals("toString")) {
            return false;
        }
        return rVar.l().isEmpty();
    }

    public static final boolean c(q qVar) {
        m9.t.e(qVar, "<this>");
        return qVar.R().J() && (qVar instanceof r) && b((r) qVar);
    }
}
