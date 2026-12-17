package j1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f12322b;

    public q(int i10, Integer num) {
        this.f12321a = i10;
        this.f12322b = num;
    }

    public final int a() {
        return this.f12321a;
    }

    public final Integer b() {
        return this.f12322b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f12321a == qVar.f12321a && m9.t.a(this.f12322b, qVar.f12322b);
    }

    public int hashCode() {
        int i10 = this.f12321a * 31;
        Integer num = this.f12322b;
        return i10 + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ObjectLocation(group=" + this.f12321a + ", dataOffset=" + this.f12322b + ')';
    }
}
