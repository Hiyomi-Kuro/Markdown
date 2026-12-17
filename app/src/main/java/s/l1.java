package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l1 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f17754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f17755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f17756c;

    public l1(float f10, float f11, Object obj) {
        this.f17754a = f10;
        this.f17755b = f11;
        this.f17756c = obj;
    }

    public boolean equals(Object obj) {
        if (obj instanceof l1) {
            l1 l1Var = (l1) obj;
            if (l1Var.f17754a == this.f17754a && l1Var.f17755b == this.f17755b && m9.t.a(l1Var.f17756c, this.f17756c)) {
                return true;
            }
        }
        return false;
    }

    public final float f() {
        return this.f17754a;
    }

    public final float g() {
        return this.f17755b;
    }

    public final Object h() {
        return this.f17756c;
    }

    public int hashCode() {
        Object obj = this.f17756c;
        return ((((obj != null ? obj.hashCode() : 0) * 31) + Float.floatToIntBits(this.f17754a)) * 31) + Float.floatToIntBits(this.f17755b);
    }

    @Override // s.l
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public y3 a(q2 q2Var) {
        return new y3(this.f17754a, this.f17755b, m.b(q2Var, this.f17756c));
    }

    public /* synthetic */ l1(float f10, float f11, Object obj, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 1500.0f : f11, (i10 & 4) != 0 ? null : obj);
    }
}
