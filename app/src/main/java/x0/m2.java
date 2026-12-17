package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22727a;

    public m2(String str) {
        this.f22727a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m2) && m9.t.a(this.f22727a, ((m2) obj).f22727a);
    }

    public int hashCode() {
        return this.f22727a.hashCode();
    }

    public String toString() {
        return "OpaqueKey(key=" + this.f22727a + ')';
    }
}
