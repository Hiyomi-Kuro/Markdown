package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_a1_2c7c1a implements s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g2 f22528a;

    public __NativeAlias_a1_2c7c1a(g2 g2Var) {
        this.f22528a = g2Var;
    }

    @Override // x0.s5
    public Object a(z2 z2Var) {
        return this.f22528a.getValue();
    }

    public final g2 b() {
        return this.f22528a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof __NativeAlias_a1_2c7c1a) && m9.t.a(this.f22528a, ((__NativeAlias_a1_2c7c1a) obj).f22528a);
    }

    public int hashCode() {
        return this.f22528a.hashCode();
    }

    public String toString() {
        return "DynamicValueHolder(state=" + this.f22528a + ')';
    }
}
