package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends __NativeAlias_t_a0f149 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f17811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f17812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f17813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17814d;

    public r(float f10, float f11, float f12) {
        super(null);
        this.f17811a = f10;
        this.f17812b = f11;
        this.f17813c = f12;
        this.f17814d = 3;
    }

    @Override // s.t
    public float a(int i10) {
        if (i10 == 0) {
            return this.f17811a;
        }
        if (i10 == 1) {
            return this.f17812b;
        }
        if (i10 != 2) {
            return 0.0f;
        }
        return this.f17813c;
    }

    @Override // s.t
    public int b() {
        return this.f17814d;
    }

    @Override // s.t
    public void d() {
        this.f17811a = 0.0f;
        this.f17812b = 0.0f;
        this.f17813c = 0.0f;
    }

    @Override // s.t
    public void e(int i10, float f10) {
        if (i10 == 0) {
            this.f17811a = f10;
        } else if (i10 == 1) {
            this.f17812b = f10;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f17813c = f10;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return rVar.f17811a == this.f17811a && rVar.f17812b == this.f17812b && rVar.f17813c == this.f17813c;
    }

    @Override // s.t
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public r c() {
        return new r(0.0f, 0.0f, 0.0f);
    }

    public int hashCode() {
        return (((Float.floatToIntBits(this.f17811a) * 31) + Float.floatToIntBits(this.f17812b)) * 31) + Float.floatToIntBits(this.f17813c);
    }

    public String toString() {
        return "AnimationVector3D: v1 = " + this.f17811a + ", v2 = " + this.f17812b + ", v3 = " + this.f17813c;
    }
}
