package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends __NativeAlias_t_a0f149 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f17805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f17806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17807c;

    public q(float f10, float f11) {
        super(null);
        this.f17805a = f10;
        this.f17806b = f11;
        this.f17807c = 2;
    }

    @Override // s.t
    public float a(int i10) {
        if (i10 == 0) {
            return this.f17805a;
        }
        if (i10 != 1) {
            return 0.0f;
        }
        return this.f17806b;
    }

    @Override // s.t
    public int b() {
        return this.f17807c;
    }

    @Override // s.t
    public void d() {
        this.f17805a = 0.0f;
        this.f17806b = 0.0f;
    }

    @Override // s.t
    public void e(int i10, float f10) {
        if (i10 == 0) {
            this.f17805a = f10;
        } else {
            if (i10 != 1) {
                return;
            }
            this.f17806b = f10;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return qVar.f17805a == this.f17805a && qVar.f17806b == this.f17806b;
    }

    public final float f() {
        return this.f17805a;
    }

    public final float g() {
        return this.f17806b;
    }

    @Override // s.t
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public q c() {
        return new q(0.0f, 0.0f);
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f17805a) * 31) + Float.floatToIntBits(this.f17806b);
    }

    public String toString() {
        return "AnimationVector2D: v1 = " + this.f17805a + ", v2 = " + this.f17806b;
    }
}
