package yb;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class t0 implements l9.l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final u1 f23987p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f23988q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final q1 f23989r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f23990s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final rb.k f23991t;

    public t0(u1 u1Var, List list, q1 q1Var, boolean z10, rb.k kVar) {
        this.f23987p = u1Var;
        this.f23988q = list;
        this.f23989r = q1Var;
        this.f23990s = z10;
        this.f23991t = kVar;
    }

    @Override // l9.l
    public Object m(Object obj) {
        return u0.o(this.f23987p, this.f23988q, this.f23989r, this.f23990s, this.f23991t, (zb.g) obj);
    }
}
