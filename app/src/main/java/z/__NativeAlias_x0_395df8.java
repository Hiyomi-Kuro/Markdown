package z;
import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_x0_395df8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f24233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24234b;

    public __NativeAlias_x0_395df8(float f10, boolean z10, w wVar, a0 a0Var) {
        this.f24233a = f10;
        this.f24234b = z10;
    }

    public final w a() {
        return null;
    }

    public final boolean b() {
        return this.f24234b;
    }

    public final a0 c() {
        return null;
    }

    public final float d() {
        return this.f24233a;
    }

    public final void e(boolean z10) {
        this.f24234b = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof __NativeAlias_x0_395df8)) {
            return false;
        }
        __NativeAlias_x0_395df8 x0Var = (__NativeAlias_x0_395df8) obj;
        return Float.compare(this.f24233a, x0Var.f24233a) == 0 && this.f24234b == x0Var.f24234b && m9.t.a(null, null) && m9.t.a(null, null);
    }

    public final void f(float f10) {
        this.f24233a = f10;
    }

    public int hashCode() {
        return ((Float.floatToIntBits(this.f24233a) * 31) + __NativeAlias_w_51e698.a(this.f24234b)) * 961;
    }

    public String toString() {
        return "RowColumnParentData(weight=" + this.f24233a + ", fill=" + this.f24234b + ", crossAxisAlignment=" + ((Object) null) + ", flowLayoutData=" + ((Object) null) + ')';
    }

    public /* synthetic */ __NativeAlias_x0_395df8(float f10, boolean z10, w wVar, a0 a0Var, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? null : wVar, (i10 & 8) != 0 ? null : a0Var);
    }
}
