package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 {
    public static final void a(c9.i iVar, Throwable th) {
        try {
            g0 g0Var = (g0) iVar.c(g0.f14978j);
            if (g0Var != null) {
                g0Var.P(iVar, th);
            } else {
                tc.h.a(iVar, th);
            }
        } catch (Throwable th2) {
            tc.h.a(iVar, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        y8.g.a(runtimeException, th);
        return runtimeException;
    }
}
