package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f22725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f22726b;

    public m1(Object obj, Object obj2) {
        this.f22725a = obj;
        this.f22726b = obj2;
    }

    private final int a(Object obj) {
        if (obj instanceof Enum) {
            return ((Enum) obj).ordinal();
        }
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        return m9.t.a(this.f22725a, m1Var.f22725a) && m9.t.a(this.f22726b, m1Var.f22726b);
    }

    public int hashCode() {
        return (a(this.f22725a) * 31) + a(this.f22726b);
    }

    public String toString() {
        return "JoinedKey(left=" + this.f22725a + ", right=" + this.f22726b + ')';
    }
}
