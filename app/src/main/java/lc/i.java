package lc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s9.f f14198b;

    public i(String str, s9.f fVar) {
        m9.t.e(str, "value");
        m9.t.e(fVar, "range");
        this.f14197a = str;
        this.f14198b = fVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return m9.t.a(this.f14197a, iVar.f14197a) && m9.t.a(this.f14198b, iVar.f14198b);
    }

    public int hashCode() {
        return (this.f14197a.hashCode() * 31) + this.f14198b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.f14197a + ", range=" + this.f14198b + ')';
    }
}
