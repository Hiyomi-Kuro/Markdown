package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_p_a0f149 extends __NativeAlias_t_a0f149 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f17793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17794b;

    public __NativeAlias_p_a0f149(float f10) {
        super(null);
        this.f17793a = f10;
        this.f17794b = 1;
    }

    @Override // s.t
    public float a(int i10) {
        if (i10 == 0) {
            return this.f17793a;
        }
        return 0.0f;
    }

    @Override // s.t
    public int b() {
        return this.f17794b;
    }

    @Override // s.t
    public void d() {
        this.f17793a = 0.0f;
    }

    @Override // s.t
    public void e(int i10, float f10) {
        if (i10 == 0) {
            this.f17793a = f10;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof __NativeAlias_p_a0f149) && ((__NativeAlias_p_a0f149) obj).f17793a == this.f17793a;
    }

    public final float f() {
        return this.f17793a;
    }

    @Override // s.t
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public __NativeAlias_p_a0f149 c() {
        return new __NativeAlias_p_a0f149(0.0f);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f17793a);
    }

    public String toString() {
        return "AnimationVector1D: value = " + this.f17793a;
    }
}
