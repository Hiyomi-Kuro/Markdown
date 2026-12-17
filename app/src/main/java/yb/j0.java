package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j0 extends i0 implements w {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f23927t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f23928u;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f23929s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(c1 c1Var, c1 c1Var2) {
        super(c1Var, c1Var2);
        m9.t.e(c1Var, "lowerBound");
        m9.t.e(c1Var2, "upperBound");
    }

    private final void f1() {
        if (!f23928u || this.f23929s) {
            return;
        }
        this.f23929s = true;
        l0.b(b1());
        l0.b(c1());
        m9.t.a(b1(), c1());
        zb.e.f24639a.c(b1(), c1());
    }

    @Override // yb.w
    public boolean G0() {
        return (b1().T0().d() instanceof ca.l1) && m9.t.a(b1().T0(), c1().T0());
    }

    @Override // yb.l2
    public l2 X0(boolean z10) {
        return u0.e(b1().a1(z10), c1().a1(z10));
    }

    @Override // yb.l2
    public l2 Z0(q1 q1Var) {
        m9.t.e(q1Var, "newAttributes");
        return u0.e(b1().b1(q1Var), c1().b1(q1Var));
    }

    @Override // yb.i0
    public c1 a1() {
        f1();
        return b1();
    }

    @Override // yb.i0
    public String d1(jb.n nVar, jb.y yVar) {
        m9.t.e(nVar, "renderer");
        m9.t.e(yVar, "options");
        if (!yVar.n()) {
            return nVar.P(nVar.S(b1()), nVar.S(c1()), dc.d.n(this));
        }
        return '(' + nVar.S(b1()) + ".." + nVar.S(c1()) + ')';
    }

    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public i0 e1(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        r0 r0VarA = gVar.a(b1());
        m9.t.c(r0VarA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        r0 r0VarA2 = gVar.a(c1());
        m9.t.c(r0VarA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new j0((c1) r0VarA, (c1) r0VarA2);
    }

    @Override
    public yb.r0 V0(zb.g gVar) {
        return e1(gVar);
    }

    @Override
    public yb.l2 Y0(zb.g gVar) {
        return e1(gVar);
    }

    @Override // yb.w
    public r0 h0(r0 r0Var) {
        l2 l2VarE;
        m9.t.e(r0Var, "replacement");
        l2 l2VarW0 = r0Var.W0();
        if (l2VarW0 instanceof i0) {
            l2VarE = l2VarW0;
        } else {
            if (!(l2VarW0 instanceof c1)) {
                throw new y8.t();
            }
            c1 c1Var = (c1) l2VarW0;
            l2VarE = u0.e(c1Var, c1Var.a1(true));
        }
        return k2.b(l2VarE, l2VarW0);
    }

    @Override // yb.i0
    public String toString() {
        return new StringBuilder().append('(').append(b1()).append("..").append(c1()).append(')').toString();
    }
}
