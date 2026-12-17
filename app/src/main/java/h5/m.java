package h5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f11611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f11612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f11613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f11614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f11615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f11616f;

    public /* synthetic */ m(float f10, float f11, float f12, float f13, float f14, float f15, m9.k kVar) {
        this(f10, f11, f12, f13, f14, f15);
    }

    public final float a() {
        return this.f11616f;
    }

    public final float b() {
        return this.f11611a;
    }

    public final float c() {
        return this.f11614d;
    }

    public final float d() {
        return this.f11613c;
    }

    public final m e(boolean z10) {
        return new m(f3.i.m(this.f11611a + (z10 ? this.f11615e : this.f11612b)), 0.0f, this.f11613c, f3.i.m(this.f11614d + (z10 ? this.f11612b : this.f11615e)), 0.0f, this.f11616f, 18, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return f3.i.o(this.f11611a, mVar.f11611a) && f3.i.o(this.f11612b, mVar.f11612b) && f3.i.o(this.f11613c, mVar.f11613c) && f3.i.o(this.f11614d, mVar.f11614d) && f3.i.o(this.f11615e, mVar.f11615e) && f3.i.o(this.f11616f, mVar.f11616f);
    }

    public int hashCode() {
        return (((((((((f3.i.p(this.f11611a) * 31) + f3.i.p(this.f11612b)) * 31) + f3.i.p(this.f11613c)) * 31) + f3.i.p(this.f11614d)) * 31) + f3.i.p(this.f11615e)) * 31) + f3.i.p(this.f11616f);
    }

    public String toString() {
        return "PaddingInDp(left=" + ((Object) f3.i.q(this.f11611a)) + ", start=" + ((Object) f3.i.q(this.f11612b)) + ", top=" + ((Object) f3.i.q(this.f11613c)) + ", right=" + ((Object) f3.i.q(this.f11614d)) + ", end=" + ((Object) f3.i.q(this.f11615e)) + ", bottom=" + ((Object) f3.i.q(this.f11616f)) + ')';
    }

    private m(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f11611a = f10;
        this.f11612b = f11;
        this.f11613c = f12;
        this.f11614d = f13;
        this.f11615e = f14;
        this.f11616f = f15;
    }

    public /* synthetic */ m(float f10, float f11, float f12, float f13, float f14, float f15, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? f3.i.m(0) : f10, (i10 & 2) != 0 ? f3.i.m(0) : f11, (i10 & 4) != 0 ? f3.i.m(0) : f12, (i10 & 8) != 0 ? f3.i.m(0) : f13, (i10 & 16) != 0 ? f3.i.m(0) : f14, (i10 & 32) != 0 ? f3.i.m(0) : f15, null);
    }
}
