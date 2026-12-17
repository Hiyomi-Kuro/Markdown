package yb;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class s0 implements l9.l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final u1 f23981p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f23982q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final q1 f23983r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f23984s;

    public s0(u1 u1Var, List list, q1 q1Var, boolean z10) {
        this.f23981p = u1Var;
        this.f23982q = list;
        this.f23983r = q1Var;
        this.f23984s = z10;
    }

    @Override // l9.l
    public Object m(Object obj) {
        return u0.l(this.f23981p, this.f23982q, this.f23983r, this.f23984s, (zb.g) obj);
    }
}
