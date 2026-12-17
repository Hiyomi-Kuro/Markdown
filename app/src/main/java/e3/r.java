package e3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9643c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final r f9644d = new r(1.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f9646b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final r a() {
            return r.f9644d;
        }

        private a() {
        }
    }

    public r(float f10, float f11) {
        this.f9645a = f10;
        this.f9646b = f11;
    }

    public final float b() {
        return this.f9645a;
    }

    public final float c() {
        return this.f9646b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f9645a == rVar.f9645a && this.f9646b == rVar.f9646b;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f9645a) * 31) + Float.floatToIntBits(this.f9646b);
    }

    public String toString() {
        return "TextGeometricTransform(scaleX=" + this.f9645a + ", skewX=" + this.f9646b + ')';
    }
}
