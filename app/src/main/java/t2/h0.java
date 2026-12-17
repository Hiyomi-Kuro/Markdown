package t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0 f19193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0 f19194b;

    public h0(g0 g0Var, f0 f0Var) {
        this.f19193a = g0Var;
        this.f19194b = f0Var;
    }

    public final f0 a() {
        return this.f19194b;
    }

    public final g0 b() {
        return this.f19193a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return m9.t.a(this.f19194b, h0Var.f19194b) && m9.t.a(this.f19193a, h0Var.f19193a);
    }

    public int hashCode() {
        g0 g0Var = this.f19193a;
        int iHashCode = (g0Var != null ? g0Var.hashCode() : 0) * 31;
        f0 f0Var = this.f19194b;
        return iHashCode + (f0Var != null ? f0Var.hashCode() : 0);
    }

    public String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f19193a + ", paragraphSyle=" + this.f19194b + ')';
    }

    public h0(boolean z10) {
        this(null, new f0(z10));
    }
}
