package s6;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18199b;

    public g(String str, int i10) {
        this.f18198a = str;
        this.f18199b = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f18199b != gVar.f18199b) {
            return false;
        }
        return this.f18198a.equals(gVar.f18198a);
    }

    public int hashCode() {
        return (this.f18198a.hashCode() * 31) + this.f18199b;
    }
}
