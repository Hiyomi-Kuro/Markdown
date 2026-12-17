package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s extends __NativeAlias_t_a0f149 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f17842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f17843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f17844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f17845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17846e;

    public s(float f10, float f11, float f12, float f13) {
        super(null);
        this.f17842a = f10;
        this.f17843b = f11;
        this.f17844c = f12;
        this.f17845d = f13;
        this.f17846e = 4;
    }

    @Override // s.t
    public float a(int i10) {
        if (i10 == 0) {
            return this.f17842a;
        }
        if (i10 == 1) {
            return this.f17843b;
        }
        if (i10 == 2) {
            return this.f17844c;
        }
        if (i10 != 3) {
            return 0.0f;
        }
        return this.f17845d;
    }

    @Override // s.t
    public int b() {
        return this.f17846e;
    }

    @Override // s.t
    public void d() {
        this.f17842a = 0.0f;
        this.f17843b = 0.0f;
        this.f17844c = 0.0f;
        this.f17845d = 0.0f;
    }

    @Override // s.t
    public void e(int i10, float f10) {
        if (i10 == 0) {
            this.f17842a = f10;
            return;
        }
        if (i10 == 1) {
            this.f17843b = f10;
        } else if (i10 == 2) {
            this.f17844c = f10;
        } else {
            if (i10 != 3) {
                return;
            }
            this.f17845d = f10;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return sVar.f17842a == this.f17842a && sVar.f17843b == this.f17843b && sVar.f17844c == this.f17844c && sVar.f17845d == this.f17845d;
    }

    public final float f() {
        return this.f17842a;
    }

    public final float g() {
        return this.f17843b;
    }

    public final float h() {
        return this.f17844c;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.f17842a) * 31) + Float.floatToIntBits(this.f17843b)) * 31) + Float.floatToIntBits(this.f17844c)) * 31) + Float.floatToIntBits(this.f17845d);
    }

    public final float i() {
        return this.f17845d;
    }

    @Override // s.t
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public s c() {
        return new s(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public String toString() {
        return "AnimationVector4D: v1 = " + this.f17842a + ", v2 = " + this.f17843b + ", v3 = " + this.f17844c + ", v4 = " + this.f17845d;
    }
}
