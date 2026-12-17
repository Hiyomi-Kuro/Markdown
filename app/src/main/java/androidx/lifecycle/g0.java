package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final k0 f4979p;

    public g0(k0 k0Var) {
        m9.t.e(k0Var, "provider");
        this.f4979p = k0Var;
    }

    @Override // androidx.lifecycle.n
    public void i(p pVar, l.a aVar) {
        m9.t.e(pVar, "source");
        m9.t.e(aVar, "event");
        if (aVar == l.a.ON_CREATE) {
            pVar.w().c(this);
            this.f4979p.e();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
        }
    }
}
