package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends s1 implements s {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final u f15028t;

    public t(u uVar) {
        this.f15028t = uVar;
    }

    @Override // oc.n1
    public void c(Throwable th) {
        this.f15028t.M(w());
    }

    @Override // oc.s
    public boolean g(Throwable th) {
        return w().g0(th);
    }

    @Override // oc.s
    public q1 getParent() {
        return w();
    }
}
