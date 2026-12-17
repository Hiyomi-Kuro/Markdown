package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m2 {
    public static final y a(q1 q1Var) {
        return new l2(q1Var);
    }

    public static /* synthetic */ y b(q1 q1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            q1Var = null;
        }
        return a(q1Var);
    }

    public static final Object c(l9.p pVar, c9.e eVar) {
        k2 k2Var = new k2(eVar.getContext(), eVar);
        Object objB = uc.b.b(k2Var, k2Var, pVar);
        if (objB == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objB;
    }
}
