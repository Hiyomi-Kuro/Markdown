package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w1 {
    public static final u1 a(c9.i iVar) {
        u1 u1Var = (u1) iVar.c(u1.f22912o);
        if (u1Var != null) {
            return u1Var;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final Object b(l9.l lVar, c9.e eVar) {
        return a(eVar.getContext()).p(new v1(lVar), eVar);
    }

    public static final Object c(l9.l lVar, c9.e eVar) {
        return a(eVar.getContext()).p(lVar, eVar);
    }
}
