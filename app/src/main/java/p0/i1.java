package p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i1 {
    public static final e3.i a(t2.s2 s2Var, int i10) {
        return b(s2Var, i10) ? s2Var.y(i10) : s2Var.c(i10);
    }

    private static final boolean b(t2.s2 s2Var, int i10) {
        if (s2Var.l().j().length() != 0) {
            int iQ = s2Var.q(i10);
            if (i10 != 0 && iQ == s2Var.q(i10 - 1)) {
                return false;
            }
            if (i10 != s2Var.l().j().length() && iQ == s2Var.q(i10 + 1)) {
                return false;
            }
        }
        return true;
    }
}
