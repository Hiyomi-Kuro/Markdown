package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p {
    public static final void a(m mVar, y0 y0Var) {
        c(mVar, new z0(y0Var));
    }

    public static final n b(c9.e eVar) {
        if (!(eVar instanceof tc.j)) {
            return new n(eVar, 1);
        }
        n nVarL = ((tc.j) eVar).l();
        if (nVarL != null) {
            if (!nVarL.N()) {
                nVarL = null;
            }
            if (nVarL != null) {
                return nVarL;
            }
        }
        return new n(eVar, 2);
    }

    public static final void c(m mVar, l lVar) {
        if (!(mVar instanceof n)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((n) mVar).F(lVar);
    }
}
