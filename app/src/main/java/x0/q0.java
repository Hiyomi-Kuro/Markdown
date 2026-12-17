package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 implements s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.l f22786a;

    public q0(l9.l lVar) {
        this.f22786a = lVar;
    }

    @Override // x0.s5
    public Object a(z2 z2Var) {
        return this.f22786a.m(z2Var);
    }

    public final l9.l b() {
        return this.f22786a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q0) && m9.t.a(this.f22786a, ((q0) obj).f22786a);
    }

    public int hashCode() {
        return this.f22786a.hashCode();
    }

    public String toString() {
        return "ComputedValueHolder(compute=" + this.f22786a + ')';
    }
}
