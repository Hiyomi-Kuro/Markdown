package e4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9668b;

    public d(Object obj, Object obj2) {
        this.f9667a = obj;
        this.f9668b = obj2;
    }

    public static d a(Object obj, Object obj2) {
        return new d(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return c.a(dVar.f9667a, this.f9667a) && c.a(dVar.f9668b, this.f9668b);
    }

    public int hashCode() {
        Object obj = this.f9667a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f9668b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f9667a + " " + this.f9668b + "}";
    }
}
