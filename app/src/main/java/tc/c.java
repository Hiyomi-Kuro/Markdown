package tc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f0 f19555a = new f0("CLOSED");

    public static final d b(d dVar) {
        while (true) {
            Object objG = dVar.g();
            if (objG == f19555a) {
                return dVar;
            }
            d dVar2 = (d) objG;
            if (dVar2 != null) {
                dVar = dVar2;
            } else if (dVar.m()) {
                return dVar;
            }
        }
    }

    public static final Object c(c0 c0Var, long j10, l9.p pVar) {
        while (true) {
            if (c0Var.f19557c >= j10 && !c0Var.k()) {
                return d0.a(c0Var);
            }
            Object objG = c0Var.g();
            if (objG == f19555a) {
                return d0.a(f19555a);
            }
            c0 c0Var2 = (c0) ((d) objG);
            if (c0Var2 == null) {
                c0Var2 = (c0) pVar.u(Long.valueOf(c0Var.f19557c + 1), c0Var);
                if (c0Var.o(c0Var2)) {
                    if (c0Var.k()) {
                        c0Var.n();
                    }
                }
            }
            c0Var = c0Var2;
        }
    }
    public static final f0 a() {
        return f19555a;
    }

}
