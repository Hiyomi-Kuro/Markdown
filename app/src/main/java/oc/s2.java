package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s2 extends f0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final s2 f15027r = new s2();

    private s2() {
    }

    @Override // oc.f0
    public void a0(c9.i iVar, Runnable runnable) {
        w2 w2Var = (w2) iVar.c(w2.f15037r);
        if (w2Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        w2Var.f15038q = true;
    }

    @Override // oc.f0
    public boolean c0(c9.i iVar) {
        return false;
    }

    @Override // oc.f0
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
