package h1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n0 implements m0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final f1.a f11421p = new f1.a(0);

    public final boolean l(int i10) {
        return (i10 & h.a(this.f11421p.get())) != 0;
    }

    @Override // h1.m0
    public /* synthetic */ o0 r(o0 o0Var, o0 o0Var2, o0 o0Var3) {
        return l0.a(this, o0Var, o0Var2, o0Var3);
    }

    public final void s(int i10) {
        int iA;
        do {
            iA = h.a(this.f11421p.get());
            if ((iA & i10) != 0) {
                return;
            }
        } while (!this.f11421p.compareAndSet(iA, h.a(iA | i10)));
    }
}
