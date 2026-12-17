package a5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i0 f766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i0 f767b;

    public y0(i0 i0Var, i0 i0Var2) {
        this.f766a = i0Var;
        this.f767b = i0Var2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f766a == y0Var.f766a && this.f767b == y0Var.f767b;
    }

    public int hashCode() {
        return (this.f766a.hashCode() * 31) + this.f767b.hashCode();
    }

    public String toString() {
        return "SizeSelector(width=" + this.f766a + ", height=" + this.f767b + ')';
    }
}
