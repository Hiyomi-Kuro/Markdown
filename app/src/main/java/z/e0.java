package z;

import x0.g2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements h2.w, i2.d, i2.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i1 f24100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g2 f24101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g2 f24102d;

    public e0(i1 i1Var) {
        this.f24100b = i1Var;
        this.f24101c = x0.a5.f(i1Var, x0.a5.n());
        this.f24102d = x0.a5.f(i1Var, x0.a5.n());
    }

    private final i1 i() {
        return (i1) this.f24102d.getValue();
    }

    private final i1 j() {
        return (i1) this.f24101c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 l(androidx.compose.ui.layout.s sVar, int i10, int i11, androidx.compose.ui.layout.s.a aVar) {
        androidx.compose.ui.layout.s.a.K(aVar, sVar, i10, i11, 0.0f, 4, null);
        return y8.n0.f23721a;
    }

    private final void m(i1 i1Var) {
        this.f24102d.setValue(i1Var);
    }

    private final void n(i1 i1Var) {
        this.f24101c.setValue(i1Var);
    }

    @Override // h2.w
    public /* synthetic */ int H(h2.m mVar, h2.l lVar, int i10) {
        return h2.v.d(this, mVar, lVar, i10);
    }

    @Override // k1.n
    public /* synthetic */ boolean a(l9.l lVar) {
        return k1.o.a(this, lVar);
    }

    @Override // k1.n
    public /* synthetic */ Object b(Object obj, l9.p pVar) {
        return k1.o.b(this, obj, pVar);
    }

    @Override // i2.d
    public void d(i2.l lVar) {
        i1 i1Var = (i1) lVar.X0(n1.d());
        n(l1.e(this.f24100b, i1Var));
        m(l1.g(i1Var, this.f24100b));
    }

    @Override // k1.n
    public /* synthetic */ k1.n e(k1.n nVar) {
        return k1.m.a(this, nVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            return m9.t.a(((e0) obj).f24100b, this.f24100b);
        }
        return false;
    }

    @Override // h2.w
    public h2.e0 f(androidx.compose.ui.layout.l lVar, h2.b0 b0Var, long j10) {
        final int iA = j().a(lVar, lVar.getLayoutDirection());
        final int iB = j().b(lVar);
        int iD = j().d(lVar, lVar.getLayoutDirection()) + iA;
        int iC = j().c(lVar) + iB;
        final androidx.compose.ui.layout.s sVarT = b0Var.T(f3.c.i(j10, -iD, -iC));
        return h2.f0.b(lVar, f3.c.g(j10, sVarT.E0() + iD), f3.c.f(j10, sVarT.w0() + iC), null, new l9.l() { // from class: z.d0
            @Override // l9.l
            public final Object m(Object obj) {
                return e0.l(sVarT, iA, iB, (androidx.compose.ui.layout.s.a) obj);
            }
        }, 4, null);
    }

    @Override // i2.k
    public i2.m getKey() {
        return n1.d();
    }

    public int hashCode() {
        return this.f24100b.hashCode();
    }

    @Override // i2.k
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public i1 getValue() {
        return i();
    }

    @Override // h2.w
    public /* synthetic */ int o(h2.m mVar, h2.l lVar, int i10) {
        return h2.v.a(this, mVar, lVar, i10);
    }

    @Override // h2.w
    public /* synthetic */ int u(h2.m mVar, h2.l lVar, int i10) {
        return h2.v.c(this, mVar, lVar, i10);
    }

    @Override // h2.w
    public /* synthetic */ int y(h2.m mVar, h2.l lVar, int i10) {
        return h2.v.b(this, mVar, lVar, i10);
    }
}
