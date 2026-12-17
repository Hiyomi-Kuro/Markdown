package ub;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f20572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f20573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f20574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f20575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f20576e;

    public y(Object obj, Object obj2, Object obj3, Object obj4, String str) {
        m9.t.e(str, "filePath");
        this.f20572a = obj;
        this.f20573b = obj2;
        this.f20574c = obj3;
        this.f20575d = obj4;
        this.f20576e = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return m9.t.a(this.f20572a, yVar.f20572a) && m9.t.a(this.f20573b, yVar.f20573b) && m9.t.a(this.f20574c, yVar.f20574c) && m9.t.a(this.f20575d, yVar.f20575d) && m9.t.a(this.f20576e, yVar.f20576e);
    }

    public int hashCode() {
        Object obj = this.f20572a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f20573b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f20574c;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.f20575d;
        return ((iHashCode3 + (obj4 != null ? obj4.hashCode() : 0)) * 31) + this.f20576e.hashCode();
    }

    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f20572a + ", compilerVersion=" + this.f20573b + ", languageVersion=" + this.f20574c + ", expectedVersion=" + this.f20575d + ", filePath=" + this.f20576e + ')';
    }
}
