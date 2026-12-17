package a5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f220a;

    public f0(int i10) {
        this.f220a = i10;
    }

    public final int a() {
        return this.f220a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f0) && this.f220a == ((f0) obj).f220a;
    }

    public int hashCode() {
        return this.f220a;
    }

    public String toString() {
        return "LayoutInfo(layoutId=" + this.f220a + ')';
    }
}
