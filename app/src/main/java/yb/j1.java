package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j1 extends b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ca.l1 f23930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y8.o f23931b;

    public j1(ca.l1 l1Var) {
        m9.t.e(l1Var, "typeParameter");
        this.f23930a = l1Var;
        this.f23931b = y8.p.b(y8.s.PUBLICATION, new i1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 d(j1 j1Var) {
        return k1.b(j1Var.f23930a);
    }

    private final r0 f() {
        return (r0) this.f23931b.getValue();
    }

    @Override // yb.a2
    public m2 a() {
        return m2.OUT_VARIANCE;
    }

    @Override // yb.a2
    public a2 b(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        return this;
    }

    @Override // yb.a2
    public boolean c() {
        return true;
    }

    @Override // yb.a2
    public r0 getType() {
        return f();
    }
}
