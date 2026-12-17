package a5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f293a;

    public l(int i10) {
        this.f293a = i10;
    }

    public final int a() {
        return this.f293a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f293a == ((l) obj).f293a;
    }

    public int hashCode() {
        return this.f293a;
    }

    public String toString() {
        return "ContainerInfo(layoutId=" + this.f293a + ')';
    }
}
