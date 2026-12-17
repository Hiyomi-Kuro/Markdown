package r1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f17214d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final t3 f17215e = new t3(0, 0, 0.0f, 7, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f17216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f17218c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final t3 a() {
            return t3.f17215e;
        }

        private a() {
        }
    }

    public /* synthetic */ t3(long j10, long j11, float f10, m9.k kVar) {
        this(j10, j11, f10);
    }

    public final float b() {
        return this.f17218c;
    }

    public final long c() {
        return this.f17216a;
    }

    public final long d() {
        return this.f17217b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t3)) {
            return false;
        }
        t3 t3Var = (t3) obj;
        return o1.m(this.f17216a, t3Var.f17216a) && q1.e.j(this.f17217b, t3Var.f17217b) && this.f17218c == t3Var.f17218c;
    }

    public int hashCode() {
        return (((o1.s(this.f17216a) * 31) + q1.e.o(this.f17217b)) * 31) + Float.floatToIntBits(this.f17218c);
    }

    public String toString() {
        return "Shadow(color=" + ((Object) o1.t(this.f17216a)) + ", offset=" + ((Object) q1.e.s(this.f17217b)) + ", blurRadius=" + this.f17218c + ')';
    }

    private t3(long j10, long j11, float f10) {
        this.f17216a = j10;
        this.f17217b = j11;
        this.f17218c = f10;
    }

    public /* synthetic */ t3(long j10, long j11, float f10, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? p1.d(4278190080L) : j10, (i10 & 2) != 0 ? q1.e.f16606b.c() : j11, (i10 & 4) != 0 ? 0.0f : f10, null);
    }
}
