package z8;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f24338b;

    public l0(int i10, Object obj) {
        this.f24337a = i10;
        this.f24338b = obj;
    }

    public final int a() {
        return this.f24337a;
    }

    public final Object b() {
        return this.f24338b;
    }

    public final int c() {
        return this.f24337a;
    }

    public final Object d() {
        return this.f24338b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return this.f24337a == l0Var.f24337a && m9.t.a(this.f24338b, l0Var.f24338b);
    }

    public int hashCode() {
        int i10 = this.f24337a * 31;
        Object obj = this.f24338b;
        return i10 + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "IndexedValue(index=" + this.f24337a + ", value=" + this.f24338b + ')';
    }
}
