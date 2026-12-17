package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final r0 a(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        if (r0Var instanceof j2) {
            return ((j2) r0Var).M();
        }
        return null;
    }

    public static final l2 b(l2 l2Var, r0 r0Var) {
        m9.t.e(l2Var, "<this>");
        m9.t.e(r0Var, "origin");
        return d(l2Var, a(r0Var));
    }

    public static final l2 c(l2 l2Var, r0 r0Var, l9.l lVar) {
        m9.t.e(l2Var, "<this>");
        m9.t.e(r0Var, "origin");
        m9.t.e(lVar, "transform");
        r0 r0VarA = a(r0Var);
        return d(l2Var, r0VarA != null ? (r0) lVar.m(r0VarA) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final l2 d(l2 l2Var, r0 r0Var) {
        m9.t.e(l2Var, "<this>");
        if (l2Var instanceof j2) {
            return d(((j2) l2Var).L0(), r0Var);
        }
        if (r0Var == null || m9.t.a(r0Var, l2Var)) {
            return l2Var;
        }
        if (l2Var instanceof c1) {
            return new f1((c1) l2Var, r0Var);
        }
        if (l2Var instanceof i0) {
            return new k0((i0) l2Var, r0Var);
        }
        throw new y8.t();
    }
}
