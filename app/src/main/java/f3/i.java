package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Comparable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f9992q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final float f9993r = m(0.0f);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final float f9994s = m(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final float f9995t = m(Float.NaN);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f9996p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final float a() {
            return i.f9993r;
        }

        public final float b() {
            return i.f9994s;
        }

        public final float c() {
            return i.f9995t;
        }

        private a() {
        }
    }

    private /* synthetic */ i(float f10) {
        this.f9996p = f10;
    }

    public static final /* synthetic */ i i(float f10) {
        return new i(f10);
    }

    public static int l(float f10, float f11) {
        return Float.compare(f10, f11);
    }

    public static float m(float f10) {
        return f10;
    }

    public static boolean n(float f10, Object obj) {
        return (obj instanceof i) && Float.compare(f10, ((i) obj).r()) == 0;
    }

    public static final boolean o(float f10, float f11) {
        return Float.compare(f10, f11) == 0;
    }

    public static int p(float f10) {
        return Float.floatToIntBits(f10);
    }

    public static String q(float f10) {
        if (Float.isNaN(f10)) {
            return "Dp.Unspecified";
        }
        return f10 + ".dp";
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return j(((i) obj).r());
    }

    public boolean equals(Object obj) {
        return n(this.f9996p, obj);
    }

    public int hashCode() {
        return p(this.f9996p);
    }

    public int j(float f10) {
        return l(this.f9996p, f10);
    }

    public final /* synthetic */ float r() {
        return this.f9996p;
    }

    public String toString() {
        return q(this.f9996p);
    }
}
