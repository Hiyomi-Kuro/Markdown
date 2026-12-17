package y2;

import t2.v2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x0 {
    public static final t2.e a(w0 w0Var) {
        return w0Var.i().o(w0Var.k());
    }

    public static final t2.e b(w0 w0Var, int i10) {
        return w0Var.i().subSequence(v2.k(w0Var.k()), Math.min(v2.k(w0Var.k()) + i10, w0Var.l().length()));
    }

    public static final t2.e c(w0 w0Var, int i10) {
        return w0Var.i().subSequence(Math.max(0, v2.l(w0Var.k()) - i10), v2.l(w0Var.k()));
    }
}
