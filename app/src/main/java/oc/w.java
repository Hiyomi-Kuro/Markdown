package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class w extends x1 implements v {
    public w(q1 q1Var) {
        super(true);
        y0(q1Var);
    }

    @Override // oc.v
    public boolean N(Object obj) {
        return F0(obj);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
        throw (T) failure;
    }

    @Override // oc.q0
    public Object O(c9.e eVar) {
        try {
            Object objD = D(eVar);
            d9.b.f();
            return objD;
        } catch (Throwable failure) {
            throw throwUnchecked(failure);
        }
    }

    @Override // oc.v
    public boolean a(Throwable th) {
        return F0(new a0(th, false, 2, null));
    }

    @Override // oc.q0
    public Object i() {
        try {
            return m0();
        } catch (Throwable failure) {
            throw throwUnchecked(failure);
        }
    }

    @Override // oc.x1
    public boolean q0() {
        return true;
    }
}
