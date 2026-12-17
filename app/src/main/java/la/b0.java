package la;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13960c;

    public b0(int i10, int i11, int i12) {
        this.f13958a = i10;
        this.f13959b = i11;
        this.f13960c = i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f13958a == b0Var.f13958a && this.f13959b == b0Var.f13959b && this.f13960c == b0Var.f13960c;
    }

    public int hashCode() {
        return (((this.f13958a * 31) + this.f13959b) * 31) + this.f13960c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f13958a);
        sb2.append('.');
        sb2.append(this.f13959b);
        sb2.append('.');
        sb2.append(this.f13960c);
        return sb2.toString();
    }
}
