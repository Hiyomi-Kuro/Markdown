package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class z0 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y0 f15073a;

    public z0(y0 y0Var) {
        this.f15073a = y0Var;
    }

    @Override // oc.l
    public void c(Throwable th) {
        this.f15073a.a();
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f15073a + ']';
    }
}
