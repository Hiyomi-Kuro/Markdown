package y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t2.e f23469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m0 f23470b;

    public f1(t2.e eVar, m0 m0Var) {
        this.f23469a = eVar;
        this.f23470b = m0Var;
    }

    public final m0 a() {
        return this.f23470b;
    }

    public final t2.e b() {
        return this.f23469a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return m9.t.a(this.f23469a, f1Var.f23469a) && m9.t.a(this.f23470b, f1Var.f23470b);
    }

    public int hashCode() {
        return (this.f23469a.hashCode() * 31) + this.f23470b.hashCode();
    }

    public String toString() {
        return "TransformedText(text=" + ((Object) this.f23469a) + ", offsetMapping=" + this.f23470b + ')';
    }
}
