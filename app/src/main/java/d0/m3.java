package d0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f3.v f8763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f3.e f8764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private x2.h.b f8765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t2.__NativeAlias_x2_2a5bd0 f8766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f8767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f8768f;

    public m3(f3.v vVar, f3.e eVar, x2.h.b bVar, t2.__NativeAlias_x2_2a5bd0 x2Var, Object obj) {
        this.f8763a = vVar;
        this.f8764b = eVar;
        this.f8765c = bVar;
        this.f8766d = x2Var;
        this.f8767e = obj;
        this.f8768f = a();
    }

    private final long a() {
        return l2.b(this.f8766d, this.f8764b, this.f8765c, null, 0, 24, null);
    }

    public final long b() {
        return this.f8768f;
    }

    public final void c(f3.v vVar, f3.e eVar, x2.h.b bVar, t2.__NativeAlias_x2_2a5bd0 x2Var, Object obj) {
        if (vVar == this.f8763a && m9.t.a(eVar, this.f8764b) && m9.t.a(bVar, this.f8765c) && m9.t.a(x2Var, this.f8766d) && m9.t.a(obj, this.f8767e)) {
            return;
        }
        this.f8763a = vVar;
        this.f8764b = eVar;
        this.f8765c = bVar;
        this.f8766d = x2Var;
        this.f8767e = obj;
        this.f8768f = a();
    }
}
