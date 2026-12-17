package u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f19769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z.p0 f19770b;

    public /* synthetic */ e1(long j10, z.p0 p0Var, m9.k kVar) {
        this(j10, p0Var);
    }

    public final z.p0 a() {
        return this.f19770b;
    }

    public final long b() {
        return this.f19769a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!m9.t.a(e1.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        m9.t.c(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        e1 e1Var = (e1) obj;
        return r1.o1.m(this.f19769a, e1Var.f19769a) && m9.t.a(this.f19770b, e1Var.f19770b);
    }

    public int hashCode() {
        return (r1.o1.s(this.f19769a) * 31) + this.f19770b.hashCode();
    }

    public String toString() {
        return "OverscrollConfiguration(glowColor=" + ((Object) r1.o1.t(this.f19769a)) + ", drawPadding=" + this.f19770b + ')';
    }

    private e1(long j10, z.p0 p0Var) {
        this.f19769a = j10;
        this.f19770b = p0Var;
    }

    public /* synthetic */ e1(long j10, z.p0 p0Var, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? r1.p1.d(4284900966L) : j10, (i10 & 2) != 0 ? androidx.compose.foundation.layout.g.g(0.0f, 0.0f, 3, null) : p0Var, null);
    }
}
