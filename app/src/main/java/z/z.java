package z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class z implements i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f24239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f24240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f24241e;

    public z(int i10, int i11, int i12, int i13) {
        this.f24238b = i10;
        this.f24239c = i11;
        this.f24240d = i12;
        this.f24241e = i13;
    }

    @Override // z.i1
    public int a(f3.e eVar, f3.v vVar) {
        return this.f24238b;
    }

    @Override // z.i1
    public int b(f3.e eVar) {
        return this.f24239c;
    }

    @Override // z.i1
    public int c(f3.e eVar) {
        return this.f24241e;
    }

    @Override // z.i1
    public int d(f3.e eVar, f3.v vVar) {
        return this.f24240d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f24238b == zVar.f24238b && this.f24239c == zVar.f24239c && this.f24240d == zVar.f24240d && this.f24241e == zVar.f24241e;
    }

    public int hashCode() {
        return (((((this.f24238b * 31) + this.f24239c) * 31) + this.f24240d) * 31) + this.f24241e;
    }

    public String toString() {
        return "Insets(left=" + this.f24238b + ", top=" + this.f24239c + ", right=" + this.f24240d + ", bottom=" + this.f24241e + ')';
    }
}
