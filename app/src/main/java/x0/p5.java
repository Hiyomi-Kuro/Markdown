package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p5 implements s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f22783a;

    public p5(Object obj) {
        this.f22783a = obj;
    }

    @Override // x0.s5
    public Object a(z2 z2Var) {
        return this.f22783a;
    }

    public final Object b() {
        return this.f22783a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p5) && m9.t.a(this.f22783a, ((p5) obj).f22783a);
    }

    public int hashCode() {
        Object obj = this.f22783a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "StaticValueHolder(value=" + this.f22783a + ')';
    }
}
