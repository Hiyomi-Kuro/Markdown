package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h1 extends b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f23912a;

    public h1(z9.i iVar) {
        m9.t.e(iVar, "kotlinBuiltIns");
        c1 c1VarJ = iVar.J();
        m9.t.d(c1VarJ, "getNullableAnyType(...)");
        this.f23912a = c1VarJ;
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
        return this.f23912a;
    }
}
