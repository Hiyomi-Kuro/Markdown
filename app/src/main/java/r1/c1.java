package r1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c1 extends k1.n.c implements j2.i0, j2.f2 {
    private l9.l D;
    private final boolean E;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.s f17128q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ c1 f17129r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.ui.layout.s sVar, c1 c1Var) {
            super(1);
            this.f17128q = sVar;
            this.f17129r = c1Var;
        }

        public final void a(androidx.compose.ui.layout.s.a aVar) {
            androidx.compose.ui.layout.s.a.X(aVar, this.f17128q, 0, 0, 0.0f, this.f17129r.e2(), 4, null);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((androidx.compose.ui.layout.s.a) obj);
            return y8.n0.f23721a;
        }
    }

    public c1(l9.l lVar) {
        this.D = lVar;
        this.E = false;
    }

    @Override // k1.n.c
    public boolean G1() {
        return false;
    }

    @Override // j2.i0
    public /* synthetic */ int H(h2.m mVar, h2.l lVar, int i10) {
        return j2.h0.d(this, mVar, lVar, i10);
    }

    @Override // j2.f2
    public boolean L() {
        return this.E;
    }

    public final l9.l e2() {
        return this.D;
    }

    @Override // j2.i0
    public h2.e0 f(androidx.compose.ui.layout.l lVar, h2.b0 b0Var, long j10) {
        androidx.compose.ui.layout.s sVarT = b0Var.T(j10);
        return h2.f0.b(lVar, sVarT.E0(), sVarT.w0(), null, new a(sVarT, this), 4, null);
    }

    @Override // j2.f2
    public void f0(q2.b0 b0Var) {
    }

    public final void f2() {
        j2.__NativeAlias_h1_bf2635 h1VarX2 = j2.l.k(this, j2.__NativeAlias_j1_bf2635.a(2)).x2();
        if (h1VarX2 != null) {
            h1VarX2.o3(this.D, true);
        }
    }

    public final void g2(l9.l lVar) {
        this.D = lVar;
    }

    @Override // j2.i0
    public /* synthetic */ int o(h2.m mVar, h2.l lVar, int i10) {
        return j2.h0.a(this, mVar, lVar, i10);
    }

    @Override // j2.f2
    public /* synthetic */ boolean s1() {
        return j2.e2.b(this);
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return j2.e2.a(this);
    }

    public String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.D + ')';
    }

    @Override // j2.i0
    public /* synthetic */ int u(h2.m mVar, h2.l lVar, int i10) {
        return j2.h0.c(this, mVar, lVar, i10);
    }

    @Override // j2.i0
    public /* synthetic */ int y(h2.m mVar, h2.l lVar, int i10) {
        return j2.h0.b(this, mVar, lVar, i10);
    }
}
