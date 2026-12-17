package qa;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f16886d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c0 f16887e = new c0(p0.STRICT, null, null, 6, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f16888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y8.m f16889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0 f16890c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final c0 a() {
            return c0.f16887e;
        }

        private a() {
        }
    }

    public c0(p0 p0Var, y8.m mVar, p0 p0Var2) {
        m9.t.e(p0Var, "reportLevelBefore");
        m9.t.e(p0Var2, "reportLevelAfter");
        this.f16888a = p0Var;
        this.f16889b = mVar;
        this.f16890c = p0Var2;
    }

    public final p0 b() {
        return this.f16890c;
    }

    public final p0 c() {
        return this.f16888a;
    }

    public final y8.m d() {
        return this.f16889b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f16888a == c0Var.f16888a && m9.t.a(this.f16889b, c0Var.f16889b) && this.f16890c == c0Var.f16890c;
    }

    public int hashCode() {
        int iHashCode = this.f16888a.hashCode() * 31;
        y8.m mVar = this.f16889b;
        return ((iHashCode + (mVar == null ? 0 : mVar.hashCode())) * 31) + this.f16890c.hashCode();
    }

    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f16888a + ", sinceVersion=" + this.f16889b + ", reportLevelAfter=" + this.f16890c + ')';
    }

    public /* synthetic */ c0(p0 p0Var, y8.m mVar, p0 p0Var2, int i10, m9.k kVar) {
        this(p0Var, (i10 & 2) != 0 ? new y8.m(1, 0) : mVar, (i10 & 4) != 0 ? p0Var : p0Var2);
    }
}
