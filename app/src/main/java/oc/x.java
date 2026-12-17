package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x {
    public static final v a(q1 q1Var) {
        return new w(q1Var);
    }

    public static /* synthetic */ v b(q1 q1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            q1Var = null;
        }
        return a(q1Var);
    }

    public static final boolean c(v vVar, Object obj) {
        Throwable thE = y8.x.e(obj);
        return thE == null ? vVar.N(obj) : vVar.a(thE);
    }
}
