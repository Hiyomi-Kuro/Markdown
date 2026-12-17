package s1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f18061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f18062b;

    public j0(float f10, float f11) {
        this.f18061a = f10;
        this.f18062b = f11;
    }

    public final float a() {
        return this.f18061a;
    }

    public final float b() {
        return this.f18062b;
    }

    public final float[] c() {
        float f10 = this.f18061a;
        float f11 = this.f18062b;
        return new float[]{f10 / f11, 1.0f, ((1.0f - f10) - f11) / f11};
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Float.compare(this.f18061a, j0Var.f18061a) == 0 && Float.compare(this.f18062b, j0Var.f18062b) == 0;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f18061a) * 31) + Float.floatToIntBits(this.f18062b);
    }

    public String toString() {
        return "WhitePoint(x=" + this.f18061a + ", y=" + this.f18062b + ')';
    }
}
