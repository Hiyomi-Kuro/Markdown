package q1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f16602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f16603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f16604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f16605d;

    public c(float f10, float f11, float f12, float f13) {
        this.f16602a = f10;
        this.f16603b = f11;
        this.f16604c = f12;
        this.f16605d = f13;
    }

    public final float a() {
        return this.f16605d;
    }

    public final float b() {
        return this.f16602a;
    }

    public final float c() {
        return this.f16604c;
    }

    public final float d() {
        return this.f16603b;
    }

    public final void e(float f10, float f11, float f12, float f13) {
        this.f16602a = Math.max(f10, this.f16602a);
        this.f16603b = Math.max(f11, this.f16603b);
        this.f16604c = Math.min(f12, this.f16604c);
        this.f16605d = Math.min(f13, this.f16605d);
    }

    public final boolean f() {
        return (this.f16602a >= this.f16604c) | (this.f16603b >= this.f16605d);
    }

    public final void g(float f10, float f11, float f12, float f13) {
        this.f16602a = f10;
        this.f16603b = f11;
        this.f16604c = f12;
        this.f16605d = f13;
    }

    public final void h(float f10) {
        this.f16605d = f10;
    }

    public final void i(float f10) {
        this.f16602a = f10;
    }

    public final void j(float f10) {
        this.f16604c = f10;
    }

    public final void k(float f10) {
        this.f16603b = f10;
    }

    public final void l(float f10, float f11) {
        this.f16602a += f10;
        this.f16603b += f11;
        this.f16604c += f10;
        this.f16605d += f11;
    }

    public final void m(long j10) {
        l(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    public String toString() {
        return "MutableRect(" + b.a(this.f16602a, 1) + ", " + b.a(this.f16603b, 1) + ", " + b.a(this.f16604c, 1) + ", " + b.a(this.f16605d, 1) + ')';
    }
}
