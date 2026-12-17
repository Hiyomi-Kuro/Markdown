package z;
import a0.a;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f24215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f24216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f24217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f24218d;

    public /* synthetic */ r0(float f10, float f11, float f12, float f13, m9.k kVar) {
        this(f10, f11, f12, f13);
    }

    @Override // z.p0
    public float a() {
        return this.f24218d;
    }

    @Override // z.p0
    public float b(f3.v vVar) {
        return vVar == f3.v.Ltr ? this.f24215a : this.f24217c;
    }

    @Override // z.p0
    public float c() {
        return this.f24216b;
    }

    @Override // z.p0
    public float d(f3.v vVar) {
        return vVar == f3.v.Ltr ? this.f24217c : this.f24215a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return f3.i.o(this.f24215a, r0Var.f24215a) && f3.i.o(this.f24216b, r0Var.f24216b) && f3.i.o(this.f24217c, r0Var.f24217c) && f3.i.o(this.f24218d, r0Var.f24218d);
    }

    public int hashCode() {
        return (((((f3.i.p(this.f24215a) * 31) + f3.i.p(this.f24216b)) * 31) + f3.i.p(this.f24217c)) * 31) + f3.i.p(this.f24218d);
    }

    public String toString() {
        return "PaddingValues(start=" + ((Object) f3.i.q(this.f24215a)) + ", top=" + ((Object) f3.i.q(this.f24216b)) + ", end=" + ((Object) f3.i.q(this.f24217c)) + ", bottom=" + ((Object) f3.i.q(this.f24218d)) + ')';
    }

    private r0(float f10, float f11, float f12, float f13) {
        this.f24215a = f10;
        this.f24216b = f11;
        this.f24217c = f12;
        this.f24218d = f13;
        if (!((f10 >= 0.0f) & (f11 >= 0.0f) & (f12 >= 0.0f)) || !(f13 >= 0.0f)) {
            a.a("Padding must be non-negative");
        }
    }
}
