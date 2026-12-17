package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class y extends a0 implements w, cc.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f24033s = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c1 f24034q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f24035r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private final boolean a(l2 l2Var) {
            l2Var.T0();
            return (l2Var.T0().d() instanceof ca.l1) || (l2Var instanceof zb.i);
        }

        public static /* synthetic */ y c(a aVar, l2 l2Var, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            return aVar.b(l2Var, z10, z11);
        }

        private final boolean d(l2 l2Var, boolean z10) {
            if (!a(l2Var)) {
                return false;
            }
            ca.h hVarD = l2Var.T0().d();
            fa.t0 t0Var = hVarD instanceof fa.t0 ? (fa.t0) hVarD : null;
            if (t0Var == null || t0Var.Z0()) {
                return (z10 && (l2Var.T0().d() instanceof ca.l1)) ? i2.l(l2Var) : !zb.r.f24665a.a(l2Var);
            }
            return true;
        }

        public final y b(l2 l2Var, boolean z10, boolean z11) {
            m9.t.e(l2Var, "type");
            if (l2Var instanceof y) {
                return (y) l2Var;
            }
            m9.k kVar = null;
            if (!z11 && !d(l2Var, z10)) {
                return null;
            }
            if (l2Var instanceof i0) {
                i0 i0Var = (i0) l2Var;
                m9.t.a(i0Var.b1().T0(), i0Var.c1().T0());
            }
            return new y(l0.c(l2Var).a1(false), z10, kVar);
        }

        private a() {
        }
    }

    public /* synthetic */ y(c1 c1Var, boolean z10, m9.k kVar) {
        this(c1Var, z10);
    }

    @Override // yb.w
    public boolean G0() {
        c1().T0();
        return c1().T0().d() instanceof ca.l1;
    }

    @Override // yb.a0, yb.r0
    public boolean U0() {
        return false;
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: a1 */
    public c1 X0(boolean z10) {
        return z10 ? c1().a1(z10) : this;
    }

    public yb.c1 a1(boolean z10) {
        return X0(z10);
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: b1 */
    public c1 Z0(q1 q1Var) {
        m9.t.e(q1Var, "newAttributes");
        return new y(c1().b1(q1Var), this.f24035r);
    }

    public yb.c1 b1(yb.q1 q1Var) {
        return Z0(q1Var);
    }

    @Override // yb.a0
    protected c1 c1() {
        return this.f24034q;
    }

    public final c1 f1() {
        return this.f24034q;
    }

    @Override // yb.a0
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public y e1(c1 c1Var) {
        m9.t.e(c1Var, "delegate");
        return new y(c1Var, this.f24035r);
    }

    @Override // yb.w
    public r0 h0(r0 r0Var) {
        m9.t.e(r0Var, "replacement");
        return g1.e(r0Var.W0(), this.f24035r);
    }

    @Override // yb.c1
    public String toString() {
        return c1() + " & Any";
    }

    private y(c1 c1Var, boolean z10) {
        this.f24034q = c1Var;
        this.f24035r = z10;
    }
}
