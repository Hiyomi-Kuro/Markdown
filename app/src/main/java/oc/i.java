package oc;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    public static final q0 a(j0 j0Var, c9.i iVar, l0 l0Var, l9.p pVar) {
        return k.a(j0Var, iVar, l0Var, pVar);
    }

    public static final q1 c(j0 j0Var, c9.i iVar, l0 l0Var, l9.p pVar) {
        return k.c(j0Var, iVar, l0Var, pVar);
    }

    /** Synthetic default-argument bridge retained from oc/i.smali. */
    public static q1 d(j0 j0Var, c9.i iVar, l0 l0Var, l9.p pVar, int i10, Object obj) {
        return k.d(j0Var, iVar, l0Var, pVar, i10, obj);
    }

    public static final Object e(c9.i iVar, l9.p pVar) {
        return j.a(iVar, pVar);
    }

    public static final Object g(c9.i iVar, l9.p pVar, c9.e eVar) {
        try {
            return k.e(iVar, pVar, eVar);
        } catch (Throwable failure) {
            i.<RuntimeException>sneakyThrow(failure);
            throw new AssertionError(failure);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void sneakyThrow(Throwable failure) throws T {
        throw (T) failure;
    }
}
