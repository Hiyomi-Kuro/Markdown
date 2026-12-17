package s;


/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q2 f17732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f17733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l9.a f17735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x0.g2 f17736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f17738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f17739h = Long.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final x0.g2 f17740i;

    public k(Object obj, q2 q2Var, __NativeAlias_t_a0f149 tVar, long j10, Object obj2, long j11, boolean z10, l9.a aVar) {
        this.f17732a = q2Var;
        this.f17733b = obj2;
        this.f17734c = j11;
        this.f17735d = aVar;
        this.f17736e = x0.a5.f(obj, x0.a5.n());
        this.f17737f = u.e(tVar);
        this.f17738g = j10;
        this.f17740i = x0.a5.f(Boolean.valueOf(z10), x0.a5.n());
    }

    public final void a() {
        k(false);
        this.f17735d.b();
    }

    public final long b() {
        return this.f17739h;
    }

    public final long c() {
        return this.f17738g;
    }

    public final long d() {
        return this.f17734c;
    }

    public final Object e() {
        return this.f17736e.getValue();
    }

    public final Object f() {
        return this.f17732a.b().m(this.f17737f);
    }

    public final __NativeAlias_t_a0f149 g() {
        return this.f17737f;
    }

    public final boolean h() {
        return ((Boolean) this.f17740i.getValue()).booleanValue();
    }

    public final void i(long j10) {
        this.f17739h = j10;
    }

    public final void j(long j10) {
        this.f17738g = j10;
    }

    public final void k(boolean z10) {
        this.f17740i.setValue(Boolean.valueOf(z10));
    }

    public final void l(Object obj) {
        this.f17736e.setValue(obj);
    }

    public final void m(__NativeAlias_t_a0f149 tVar) {
        this.f17737f = tVar;
    }
}
