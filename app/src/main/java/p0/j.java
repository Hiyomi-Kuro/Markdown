package p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f15571h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f15572i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t2.e f15573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f15574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t2.s2 f15575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y2.m0 f15576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n3 f15577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f15578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t2.e f15579g;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ j(t2.e eVar, long j10, t2.s2 s2Var, y2.m0 m0Var, n3 n3Var, m9.k kVar) {
        this(eVar, j10, s2Var, m0Var, n3Var);
    }

    private final j D() {
        int iL;
        w().b();
        if (x().length() > 0 && (iL = l()) != -1) {
            U(iL);
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final j F() {
        Integer numM;
        w().b();
        if (x().length() > 0 && (numM = m()) != null) {
            U(numM.intValue());
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final j G() {
        int iQ;
        w().b();
        if (x().length() > 0 && (iQ = q()) != -1) {
            U(iQ);
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final j I() {
        Integer numU;
        w().b();
        if (x().length() > 0 && (numU = u()) != null) {
            U(numU.intValue());
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final int W() {
        return this.f15576d.b(t2.v2.i(this.f15578f));
    }

    private final int X() {
        return this.f15576d.b(t2.v2.k(this.f15578f));
    }

    private final int Y() {
        return this.f15576d.b(t2.v2.l(this.f15578f));
    }

    private final int a(int i10) {
        return s9.g.h(i10, x().length() - 1);
    }

    private final int g(t2.s2 s2Var, int i10) {
        return this.f15576d.a(s2Var.o(s2Var.q(i10), true));
    }

    static /* synthetic */ int h(j jVar, t2.s2 s2Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineEndByOffsetForLayout");
        }
        if ((i11 & 1) != 0) {
            i10 = jVar.X();
        }
        return jVar.g(s2Var, i10);
    }

    private final int j(t2.s2 s2Var, int i10) {
        return this.f15576d.a(s2Var.u(s2Var.q(i10)));
    }

    static /* synthetic */ int k(j jVar, t2.s2 s2Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineStartByOffsetForLayout");
        }
        if ((i11 & 1) != 0) {
            i10 = jVar.Y();
        }
        return jVar.j(s2Var, i10);
    }

    private final int n(t2.s2 s2Var, int i10) {
        while (i10 < this.f15573a.length()) {
            long jC = s2Var.C(a(i10));
            if (t2.v2.i(jC) > i10) {
                return this.f15576d.a(t2.v2.i(jC));
            }
            i10++;
        }
        return this.f15573a.length();
    }

    static /* synthetic */ int o(j jVar, t2.s2 s2Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNextWordOffsetForLayout");
        }
        if ((i11 & 1) != 0) {
            i10 = jVar.W();
        }
        return jVar.n(s2Var, i10);
    }

    private final int s(t2.s2 s2Var, int i10) {
        while (i10 > 0) {
            long jC = s2Var.C(a(i10));
            if (t2.v2.n(jC) < i10) {
                return this.f15576d.a(t2.v2.n(jC));
            }
            i10--;
        }
        return 0;
    }

    static /* synthetic */ int t(j jVar, t2.s2 s2Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPrevWordOffset");
        }
        if ((i11 & 1) != 0) {
            i10 = jVar.W();
        }
        return jVar.s(s2Var, i10);
    }

    private final boolean y() {
        t2.s2 s2Var = this.f15575c;
        return (s2Var != null ? s2Var.y(W()) : null) != e3.i.Rtl;
    }

    private final int z(t2.s2 s2Var, int i10) {
        int iW = W();
        if (this.f15577e.a() == null) {
            this.f15577e.c(Float.valueOf(s2Var.e(iW).h()));
        }
        int iQ = s2Var.q(iW) + i10;
        if (iQ < 0) {
            return 0;
        }
        if (iQ >= s2Var.n()) {
            return x().length();
        }
        float fM = s2Var.m(iQ) - 1;
        Float fA = this.f15577e.a();
        m9.t.b(fA);
        float fFloatValue = fA.floatValue();
        if ((y() && fFloatValue >= s2Var.t(iQ)) || (!y() && fFloatValue <= s2Var.s(iQ))) {
            return s2Var.o(iQ, true);
        }
        return this.f15576d.a(s2Var.x(q1.e.e((((long) Float.floatToRawIntBits(fA.floatValue())) << 32) | (((long) Float.floatToRawIntBits(fM)) & 4294967295L))));
    }

    public final j A() {
        t2.s2 s2Var;
        if (x().length() > 0 && (s2Var = this.f15575c) != null) {
            U(z(s2Var, 1));
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j B() {
        w().b();
        if (x().length() > 0) {
            if (y()) {
                G();
            } else {
                D();
            }
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j C() {
        w().b();
        if (x().length() > 0) {
            if (y()) {
                I();
            } else {
                F();
            }
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j E() {
        w().b();
        if (x().length() > 0) {
            int iA = d0.x1.a(x(), t2.v2.k(this.f15578f));
            if (iA == t2.v2.k(this.f15578f) && iA != x().length()) {
                iA = d0.x1.a(x(), iA + 1);
            }
            U(iA);
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j H() {
        w().b();
        if (x().length() > 0) {
            int iB = d0.x1.b(x(), t2.v2.l(this.f15578f));
            if (iB == t2.v2.l(this.f15578f) && iB != 0) {
                iB = d0.x1.b(x(), iB - 1);
            }
            U(iB);
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j J() {
        w().b();
        if (x().length() > 0) {
            if (y()) {
                D();
            } else {
                G();
            }
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j K() {
        w().b();
        if (x().length() > 0) {
            if (y()) {
                F();
            } else {
                I();
            }
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j L() {
        w().b();
        if (x().length() > 0) {
            U(x().length());
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j M() {
        w().b();
        if (x().length() > 0) {
            U(0);
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j N() {
        Integer numF;
        w().b();
        if (x().length() > 0 && (numF = f()) != null) {
            U(numF.intValue());
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j O() {
        w().b();
        if (x().length() > 0) {
            if (y()) {
                Q();
            } else {
                N();
            }
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j P() {
        w().b();
        if (x().length() > 0) {
            if (y()) {
                N();
            } else {
                Q();
            }
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j Q() {
        Integer numI;
        w().b();
        if (x().length() > 0 && (numI = i()) != null) {
            U(numI.intValue());
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j R() {
        t2.s2 s2Var;
        if (x().length() > 0 && (s2Var = this.f15575c) != null) {
            U(z(s2Var, -1));
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j S() {
        w().b();
        if (x().length() > 0) {
            V(0, x().length());
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j T() {
        if (x().length() > 0) {
            this.f15578f = t2.w2.b(t2.v2.n(this.f15574b), t2.v2.i(this.f15578f));
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    protected final void U(int i10) {
        V(i10, i10);
    }

    protected final void V(int i10, int i11) {
        this.f15578f = t2.w2.b(i10, i11);
    }

    public final j b(l9.l lVar) {
        w().b();
        if (x().length() > 0) {
            if (t2.v2.h(this.f15578f)) {
                m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
                lVar.m(this);
            } else if (y()) {
                U(t2.v2.l(this.f15578f));
            } else {
                U(t2.v2.k(this.f15578f));
            }
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j c(l9.l lVar) {
        w().b();
        if (x().length() > 0) {
            if (t2.v2.h(this.f15578f)) {
                m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
                lVar.m(this);
            } else if (y()) {
                U(t2.v2.k(this.f15578f));
            } else {
                U(t2.v2.l(this.f15578f));
            }
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final j d() {
        w().b();
        if (x().length() > 0) {
            U(t2.v2.i(this.f15578f));
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final t2.e e() {
        return this.f15579g;
    }

    public final Integer f() {
        t2.s2 s2Var = this.f15575c;
        if (s2Var != null) {
            return Integer.valueOf(h(this, s2Var, 0, 1, null));
        }
        return null;
    }

    public final Integer i() {
        t2.s2 s2Var = this.f15575c;
        if (s2Var != null) {
            return Integer.valueOf(k(this, s2Var, 0, 1, null));
        }
        return null;
    }

    public final int l() {
        return d0.__NativeAlias_y1_98c4c2.c(this.f15579g.h(), t2.v2.i(this.f15578f));
    }

    public final Integer m() {
        t2.s2 s2Var = this.f15575c;
        if (s2Var != null) {
            return Integer.valueOf(o(this, s2Var, 0, 1, null));
        }
        return null;
    }

    public final y2.m0 p() {
        return this.f15576d;
    }

    public final int q() {
        return d0.__NativeAlias_y1_98c4c2.d(this.f15579g.h(), t2.v2.i(this.f15578f));
    }

    public final int r() {
        return d0.__NativeAlias_y1_98c4c2.b(this.f15579g.h(), t2.v2.i(this.f15578f), -1);
    }

    public final Integer u() {
        t2.s2 s2Var = this.f15575c;
        if (s2Var != null) {
            return Integer.valueOf(t(this, s2Var, 0, 1, null));
        }
        return null;
    }

    public final long v() {
        return this.f15578f;
    }

    public final n3 w() {
        return this.f15577e;
    }

    public final String x() {
        return this.f15579g.h();
    }

    private j(t2.e eVar, long j10, t2.s2 s2Var, y2.m0 m0Var, n3 n3Var) {
        this.f15573a = eVar;
        this.f15574b = j10;
        this.f15575c = s2Var;
        this.f15576d = m0Var;
        this.f15577e = n3Var;
        this.f15578f = j10;
        this.f15579g = eVar;
    }
}
