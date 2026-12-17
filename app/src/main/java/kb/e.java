package kb;

import yb.u1;

/* JADX INFO: loaded from: classes2.dex */
class e implements zb.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f13389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ca.a f13390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ca.a f13391c;

    public e(boolean z10, ca.a aVar, ca.a aVar2) {
        this.f13389a = z10;
        this.f13390b = aVar;
        this.f13391c = aVar2;
    }

    @Override // zb.e.a
    public boolean a(u1 u1Var, u1 u1Var2) {
        return g.h(this.f13389a, this.f13390b, this.f13391c, u1Var, u1Var2);
    }
}
