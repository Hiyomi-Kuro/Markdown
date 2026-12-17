package q2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f16639d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f16640e = new e(0.0f, s9.g.b(0.0f, 0.0f), 0, 4, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f16641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s9.b f16642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16643c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final e a() {
            return e.f16640e;
        }

        private a() {
        }
    }

    public e(float f10, s9.b bVar, int i10) {
        this.f16641a = f10;
        this.f16642b = bVar;
        this.f16643c = i10;
        if (Float.isNaN(f10)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final float b() {
        return this.f16641a;
    }

    public final s9.b c() {
        return this.f16642b;
    }

    public final int d() {
        return this.f16643c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f16641a == eVar.f16641a && m9.t.a(this.f16642b, eVar.f16642b) && this.f16643c == eVar.f16643c;
    }

    public int hashCode() {
        return (((Float.floatToIntBits(this.f16641a) * 31) + this.f16642b.hashCode()) * 31) + this.f16643c;
    }

    public String toString() {
        return "ProgressBarRangeInfo(current=" + this.f16641a + ", range=" + this.f16642b + ", steps=" + this.f16643c + ')';
    }

    public /* synthetic */ e(float f10, s9.b bVar, int i10, int i11, m9.k kVar) {
        this(f10, bVar, (i11 & 4) != 0 ? 0 : i10);
    }
}
