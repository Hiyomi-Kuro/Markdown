package t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_a3_2a5bd0 implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19136a;

    public __NativeAlias_a3_2a5bd0(String str) {
        this.f19136a = str;
    }

    public final String a() {
        return this.f19136a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof __NativeAlias_a3_2a5bd0) && m9.t.a(this.f19136a, ((__NativeAlias_a3_2a5bd0) obj).f19136a);
    }

    public int hashCode() {
        return this.f19136a.hashCode();
    }

    public String toString() {
        return "UrlAnnotation(url=" + this.f19136a + ')';
    }
}
