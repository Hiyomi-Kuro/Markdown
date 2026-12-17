package t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_b3_2a5bd0 extends z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19145a;

    public __NativeAlias_b3_2a5bd0(String str) {
        super(null);
        this.f19145a = str;
    }

    public final String a() {
        return this.f19145a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof __NativeAlias_b3_2a5bd0) && m9.t.a(this.f19145a, ((__NativeAlias_b3_2a5bd0) obj).f19145a);
    }

    public int hashCode() {
        return this.f19145a.hashCode();
    }

    public String toString() {
        return "VerbatimTtsAnnotation(verbatim=" + this.f19145a + ')';
    }
}
