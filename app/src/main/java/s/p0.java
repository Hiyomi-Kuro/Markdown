package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f17795d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f17796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final __NativeAlias_h1_a0f149 f17797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17798c;

    public /* synthetic */ p0(e0 e0Var, __NativeAlias_h1_a0f149 h1Var, long j10, m9.k kVar) {
        this(e0Var, h1Var, j10);
    }

    @Override // s.l
    public m3 a(q2 q2Var) {
        return new v3(this.f17796a.a(q2Var), this.f17797b, this.f17798c, null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof p0) {
            p0 p0Var = (p0) obj;
            if (m9.t.a(p0Var.f17796a, this.f17796a) && p0Var.f17797b == this.f17797b && o1.d(p0Var.f17798c, this.f17798c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f17796a.hashCode() * 31) + this.f17797b.hashCode()) * 31) + o1.e(this.f17798c);
    }

    private p0(e0 e0Var, __NativeAlias_h1_a0f149 h1Var, long j10) {
        this.f17796a = e0Var;
        this.f17797b = h1Var;
        this.f17798c = j10;
    }
}
