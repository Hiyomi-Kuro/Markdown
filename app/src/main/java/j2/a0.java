package j2;

import kotlin.jvm.internal.IntCompanionObject;
import r1.g3;
import r1.h3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends __NativeAlias_h1_bf2635 {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final a f12349n0 = new a(null);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final g3 f12350o0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final __NativeAlias_j2_bf2635 f12351l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private __NativeAlias_x0_bf2635 f12352m0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class b extends __NativeAlias_x0_bf2635 {
        public b() {
            super(a0.this);
        }

        @Override // j2.x0, h2.l
        public int B(int i10) {
            return q1().h1(i10);
        }

        @Override // j2.x0, h2.l
        public int R(int i10) {
            return q1().m1(i10);
        }

        @Override // j2.x0, h2.l
        public int S(int i10) {
            return q1().i1(i10);
        }

        @Override // h2.b0
        public androidx.compose.ui.layout.s T(long j10) {
            M0(j10);
            z0.c cVarH0 = q1().H0();
            Object[] objArr = cVarH0.f24249p;
            int iN = cVarH0.n();
            for (int i10 = 0; i10 < iN; i10++) {
                y0 y0VarI0 = ((n0) objArr[i10]).i0();
                m9.t.b(y0VarI0);
                y0VarI0.W1(n0.g.NotUsed);
            }
            Y1(q1().n0().c(this, q1().N(), j10));
            return this;
        }

        @Override // j2.x0
        protected void T1() {
            y0 y0VarI0 = q1().i0();
            m9.t.b(y0VarI0);
            y0VarI0.M1();
        }

        @Override // j2.w0
        public int W0(h2.a aVar) {
            Integer num = (Integer) N1().H().get(aVar);
            int iIntValue = num != null ? num.intValue() : IntCompanionObject.MIN_VALUE;
            P1().u(aVar, iIntValue);
            return iIntValue;
        }

        @Override // j2.x0, h2.l
        public int m0(int i10) {
            return q1().l1(i10);
        }
    }

    static {
        g3 g3VarA = r1.q0.a();
        g3VarA.v(r1.o1.f17182b.c());
        g3VarA.x(1.0f);
        g3VarA.u(h3.f17145a.b());
        f12350o0 = g3VarA;
    }

    public a0(n0 n0Var) {
        super(n0Var);
        this.f12351l0 = new __NativeAlias_j2_bf2635();
        w2().d2(this);
        this.f12352m0 = n0Var.j0() != null ? new b() : null;
    }

    private final void u3() {
        if (E1()) {
            return;
        }
        q1().l0().Q1();
    }

    @Override // h2.l
    public int B(int i10) {
        return q1().f1(i10);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[EDGE_INSN: B:31:0x0084->B:28:0x0084 BREAK  A[LOOP:0: B:17:0x0053->B:27:0x007f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // j2.h1
    public void G2(__NativeAlias_h1_bf2635.f fVar, long j10, y yVar, int i10, boolean z10) {
        if (!fVar.c(q1())) {
            return;
        }
        boolean isLayerPass = s3(j10);
        if (!isLayerPass && (!d2.m0.g(i10, d2.m0.f9120a.d())
                || (Float.floatToRawIntBits(c2(j10, s2())) & IntCompanionObject.MAX_VALUE) >= 2139095040)) {
            return;
        }
        int savedPosition = y.j(yVar);
        z0.c children = q1().G0();
        Object[] childArray = children.f24249p;
        for (int index = children.n() - 1; index >= 0; index--) {
            n0 child = (n0) childArray[index];
            if (!child.u()) {
                continue;
            }
            fVar.d(child, j10, yVar, i10, isLayerPass && z10);
            if (yVar.w()) {
                if (!child.v0().g3()) {
                    break;
                }
                yVar.e();
            }
        }
        y.r(yVar, savedPosition);
    }
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j2.h1, androidx.compose.ui.layout.s
    public void H0(long j10, float f10, l9.l lVar) {
        super.H0(j10, f10, lVar);
        u3();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j2.h1, androidx.compose.ui.layout.s
    public void I0(long j10, float f10, u1.c cVar) {
        super.I0(j10, f10, cVar);
        u3();
    }

    @Override // h2.l
    public int R(int i10) {
        return q1().k1(i10);
    }

    @Override // h2.l
    public int S(int i10) {
        return q1().g1(i10);
    }

    @Override // h2.b0
    public androidx.compose.ui.layout.s T(long j10) {
        if (n2()) {
            __NativeAlias_x0_bf2635 x0VarR2 = r2();
            m9.t.b(x0VarR2);
            j10 = x0VarR2.Q1();
        }
        M0(j10);
        z0.c cVarH0 = q1().H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            ((n0) objArr[i10]).l0().Y1(n0.g.NotUsed);
        }
        c3(q1().n0().c(this, q1().O(), j10));
        Q2();
        return this;
    }

    @Override // j2.h1
    public void V2(r1.g1 g1Var, u1.c cVar) {
        __NativeAlias_t1_bf2635 t1VarB = r0.b(q1());
        z0.c cVarG0 = q1().G0();
        Object[] objArr = cVarG0.f24249p;
        int iN = cVarG0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var = (n0) objArr[i10];
            if (n0Var.u()) {
                n0Var.I(g1Var, cVar);
            }
        }
        if (t1VarB.getShowLayoutBounds()) {
            e2(g1Var, f12350o0);
        }
    }

    @Override // j2.w0
    public int W0(h2.a aVar) {
        __NativeAlias_x0_bf2635 x0VarR2 = r2();
        if (x0VarR2 != null) {
            return x0VarR2.W0(aVar);
        }
        Integer num = (Integer) l2().H().get(aVar);
        return num != null ? num.intValue() : IntCompanionObject.MIN_VALUE;
    }

    @Override // j2.h1
    public void g2() {
        if (r2() == null) {
            v3(new b());
        }
    }

    @Override // h2.l
    public int m0(int i10) {
        return q1().j1(i10);
    }

    @Override // j2.h1
    public __NativeAlias_x0_bf2635 r2() {
        return this.f12352m0;
    }

    @Override // j2.h1
    /* JADX INFO: renamed from: t3, reason: merged with bridge method [inline-methods] */
    public __NativeAlias_j2_bf2635 w2() {
        return this.f12351l0;
    }

    protected void v3(__NativeAlias_x0_bf2635 x0Var) {
        this.f12352m0 = x0Var;
    }
}
