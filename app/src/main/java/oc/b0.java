package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f14944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l9.l f14945b;

    public b0(Object obj, l9.l lVar) {
        this.f14944a = obj;
        this.f14945b = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return m9.t.a(this.f14944a, b0Var.f14944a) && m9.t.a(this.f14945b, b0Var.f14945b);
    }

    public int hashCode() {
        Object obj = this.f14944a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f14945b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.f14944a + ", onCancellation=" + this.f14945b + ')';
    }
}
