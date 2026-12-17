package m9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Class f14398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f14399q;

    public c0(Class cls, String str) {
        t.e(cls, "jClass");
        t.e(str, "moduleName");
        this.f14398p = cls;
        this.f14399q = str;
    }

    @Override // m9.h
    public Class e() {
        return this.f14398p;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c0) && t.a(e(), ((c0) obj).e());
    }

    public int hashCode() {
        return e().hashCode();
    }

    public String toString() {
        return e().toString() + " (Kotlin reflection is not available)";
    }
}
