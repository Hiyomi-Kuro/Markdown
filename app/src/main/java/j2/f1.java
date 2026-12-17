package j2;

import g2.__NativeProbeChecks;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n0 f12407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f12408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f12409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private __NativeAlias_h1_bf2635 f12410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k1.n.c f12411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k1.n.c f12412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private z0.c f12413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private z0.c f12414h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final z0.c f12415i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f12416j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k1.n.c f12417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private z0.c f12419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private z0.c f12420d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f12421e;

        public a(k1.n.c cVar, int i10, z0.c cVar2, z0.c cVar3, boolean z10) {
            this.f12417a = cVar;
            this.f12418b = i10;
            this.f12419c = cVar2;
            this.f12420d = cVar3;
            this.f12421e = z10;
        }

        public final void a(z0.c cVar) {
            this.f12420d = cVar;
        }

        @Override // j2.r
        public void b(int i10, int i11) {
            k1.n.c cVarZ1 = this.f12417a.z1();
            m9.t.b(cVarZ1);
            f1.d(f1.this);
            if ((__NativeAlias_j1_bf2635.a(2) & cVarZ1.D1()) != 0) {
                __NativeAlias_h1_bf2635 h1VarA1 = cVarZ1.A1();
                m9.t.b(h1VarA1);
                __NativeAlias_h1_bf2635 h1VarY2 = h1VarA1.y2();
                __NativeAlias_h1_bf2635 h1VarX2 = h1VarA1.x2();
                m9.t.b(h1VarX2);
                if (h1VarY2 != null) {
                    h1VarY2.e3(h1VarX2);
                }
                h1VarX2.f3(h1VarY2);
                f1.this.v(this.f12417a, h1VarX2);
            }
            this.f12417a = f1.this.h(cVarZ1);
        }

        @Override // j2.r
        public boolean c(int i10, int i11) {
            z0.c cVar = this.f12419c;
            int i12 = this.f12418b;
            return g1.c((k1.n.b) cVar.f24249p[i10 + i12], (k1.n.b) this.f12420d.f24249p[i12 + i11]) != 0;
        }

        @Override // j2.r
        public void d(int i10, int i11) {
            k1.n.c cVarZ1 = this.f12417a.z1();
            m9.t.b(cVarZ1);
            this.f12417a = cVarZ1;
            z0.c cVar = this.f12419c;
            int i12 = this.f12418b;
            k1.n.b bVar = (k1.n.b) cVar.f24249p[i10 + i12];
            k1.n.b bVar2 = (k1.n.b) this.f12420d.f24249p[i12 + i11];
            if (m9.t.a(bVar, bVar2)) {
                f1.d(f1.this);
            } else {
                f1.this.F(bVar, bVar2, this.f12417a);
                f1.d(f1.this);
            }
        }

        @Override // j2.r
        public void e(int i10) {
            int i11 = this.f12418b + i10;
            this.f12417a = f1.this.g((k1.n.b) this.f12420d.f24249p[i11], this.f12417a);
            f1.d(f1.this);
            if (!this.f12421e) {
                this.f12417a.X1(true);
                return;
            }
            k1.n.c cVarZ1 = this.f12417a.z1();
            m9.t.b(cVarZ1);
            __NativeAlias_h1_bf2635 h1VarA1 = cVarZ1.A1();
            m9.t.b(h1VarA1);
            i0 i0VarD = l.d(this.f12417a);
            if (i0VarD != null) {
                j0 j0Var = new j0(f1.this.m(), i0VarD);
                this.f12417a.d2(j0Var);
                f1.this.v(this.f12417a, j0Var);
                j0Var.f3(h1VarA1.y2());
                j0Var.e3(h1VarA1);
                h1VarA1.f3(j0Var);
            } else {
                this.f12417a.d2(h1VarA1);
            }
            this.f12417a.J1();
            this.f12417a.R1();
            __NativeAlias_k1.a(this.f12417a);
        }

        public final void f(z0.c cVar) {
            this.f12419c = cVar;
        }

        public final void g(k1.n.c cVar) {
            this.f12417a = cVar;
        }

        public final void h(int i10) {
            this.f12418b = i10;
        }

        public final void i(boolean z10) {
            this.f12421e = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends k1.n.c {
        c() {
        }

        public String toString() {
            return "<Head>";
        }
    }

    public f1(n0 n0Var) {
        this.f12407a = n0Var;
        c cVar = new c();
        cVar.T1(-1);
        this.f12408b = cVar;
        a0 a0Var = new a0(n0Var);
        this.f12409c = a0Var;
        this.f12410d = a0Var;
        __NativeAlias_j2_bf2635 j2VarT3 = a0Var.w2();
        this.f12411e = j2VarT3;
        this.f12412f = j2VarT3;
        this.f12415i = new z0.c(new k1.n[16], 0);
    }

    private final void A(int i10, z0.c cVar, z0.c cVar2, k1.n.c cVar3, boolean z10) {
        e1.e(cVar.n() - i10, cVar2.n() - i10, j(cVar3, i10, cVar, cVar2, z10));
        B();
    }

    private final void B() {
        int iD1 = 0;
        for (k1.n.c cVarF1 = this.f12411e.F1(); cVarF1 != null && cVarF1 != this.f12408b; cVarF1 = cVarF1.F1()) {
            iD1 |= cVarF1.D1();
            cVarF1.T1(iD1);
        }
    }

    private final k1.n.c D(k1.n.c cVar) {
        if (!(cVar == this.f12408b)) {
            __NativeProbeChecks.checkB("trimChain called on already trimmed chain");
        }
        k1.n.c cVarZ1 = this.f12408b.z1();
        if (cVarZ1 == null) {
            cVarZ1 = this.f12411e;
        }
        cVarZ1.a2(null);
        this.f12408b.V1(null);
        this.f12408b.T1(-1);
        this.f12408b.d2(null);
        if (!(cVarZ1 != this.f12408b)) {
            __NativeProbeChecks.checkB("trimChain did not update the head");
        }
        return cVarZ1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final void F(k1.n.b bVar, k1.n.b bVar2, k1.n.c cVar) {
        if ((bVar instanceof b1) && (bVar2 instanceof b1)) {
            g1.e((b1) bVar2, cVar);
            if (cVar.I1()) {
                __NativeAlias_k1.e(cVar);
                return;
            } else {
                cVar.b2(true);
                return;
            }
        }
        if (!(cVar instanceof j2.c)) {
            __NativeProbeChecks.checkB("Unknown Modifier.Node type");
            return;
        }
        ((j2.c) cVar).i2(bVar2);
        if (cVar.I1()) {
            __NativeAlias_k1.e(cVar);
        } else {
            cVar.b2(true);
        }
    }

    public static final /* synthetic */ b d(f1 f1Var) {
        f1Var.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final k1.n.c g(k1.n.b bVar, k1.n.c cVar) {
        k1.n.c cVar2;
        if (bVar instanceof b1) {
            cVar2 = ((b1) bVar).g();
            cVar2.Y1(__NativeAlias_k1.h(cVar2));
        } else {
            cVar2 = new j2.c(bVar);
        }
        if (cVar2.I1()) {
            __NativeProbeChecks.checkB("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        cVar2.X1(true);
        return q(cVar2, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final k1.n.c h(k1.n.c cVar) {
        if (cVar.I1()) {
            __NativeAlias_k1.d(cVar);
            cVar.S1();
            cVar.K1();
        }
        return w(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final int i() {
        return this.f12412f.y1();
    }

    private final a j(k1.n.c cVar, int i10, z0.c cVar2, z0.c cVar3, boolean z10) {
        a aVar = this.f12416j;
        if (aVar == null) {
            a aVar2 = new a(cVar, i10, cVar2, cVar3, z10);
            this.f12416j = aVar2;
            return aVar2;
        }
        aVar.g(cVar);
        aVar.h(i10);
        aVar.f(cVar2);
        aVar.a(cVar3);
        aVar.i(z10);
        return aVar;
    }

    private final k1.n.c q(k1.n.c cVar, k1.n.c cVar2) {
        k1.n.c cVarZ1 = cVar2.z1();
        if (cVarZ1 != null) {
            cVarZ1.a2(cVar);
            cVar.V1(cVarZ1);
        }
        cVar2.V1(cVar);
        cVar.a2(cVar2);
        return cVar;
    }

    private final k1.n.c u() {
        if (!(this.f12412f != this.f12408b)) {
            __NativeProbeChecks.checkB("padChain called on already padded chain");
        }
        k1.n.c cVar = this.f12412f;
        cVar.a2(this.f12408b);
        this.f12408b.V1(cVar);
        return this.f12408b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final void v(k1.n.c cVar, __NativeAlias_h1_bf2635 h1Var) {
        for (k1.n.c cVarF1 = cVar.F1(); cVarF1 != null; cVarF1 = cVarF1.F1()) {
            if (cVarF1 == this.f12408b) {
                n0 n0VarZ0 = this.f12407a.z0();
                h1Var.f3(n0VarZ0 != null ? n0VarZ0.X() : null);
                this.f12410d = h1Var;
                return;
            } else {
                if ((__NativeAlias_j1_bf2635.a(2) & cVarF1.D1()) != 0) {
                    return;
                }
                cVarF1.d2(h1Var);
            }
        }
    }

    private final k1.n.c w(k1.n.c cVar) {
        k1.n.c cVarZ1 = cVar.z1();
        k1.n.c cVarF1 = cVar.F1();
        if (cVarZ1 != null) {
            cVarZ1.a2(cVarF1);
            cVar.V1(null);
        }
        if (cVarF1 != null) {
            cVarF1.V1(cVarZ1);
            cVar.a2(null);
        }
        m9.t.b(cVarF1);
        return cVarF1;
    }

    public final void C() {
        j0 j0Var;
        __NativeAlias_h1_bf2635 h1Var = this.f12409c;
        for (k1.n.c cVarF1 = this.f12411e.F1(); cVarF1 != null; cVarF1 = cVarF1.F1()) {
            i0 i0VarD = l.d(cVarF1);
            if (i0VarD != null) {
                if (cVarF1.A1() != null) {
                    __NativeAlias_h1_bf2635 h1VarA1 = cVarF1.A1();
                    m9.t.c(h1VarA1, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                    j0Var = (j0) h1VarA1;
                    i0 i0VarU3 = j0Var.u3();
                    j0Var.x3(i0VarD);
                    if (i0VarU3 != cVarF1) {
                        j0Var.N2();
                    }
                } else {
                    j0Var = new j0(this.f12407a, i0VarD);
                    cVarF1.d2(j0Var);
                }
                h1Var.f3(j0Var);
                j0Var.e3(h1Var);
                h1Var = j0Var;
            } else {
                cVarF1.d2(h1Var);
            }
        }
        n0 n0VarZ0 = this.f12407a.z0();
        h1Var.f3(n0VarZ0 != null ? n0VarZ0.X() : null);
        this.f12410d = h1Var;
    }

    public final void E(k1.n nVar) {
        f1 f1Var;
        k1.n.c cVarU = u();
        z0.c cVar = this.f12413g;
        int i10 = 0;
        int iN = cVar != null ? cVar.n() : 0;
        z0.c cVar2 = this.f12414h;
        if (cVar2 == null) {
            cVar2 = new z0.c(new k1.n.b[16], 0);
        }
        z0.c cVarD = g1.d(nVar, cVar2, this.f12415i);
        z0.c cVar3 = null;
        if (cVarD.n() == iN) {
            k1.n.c cVarZ1 = cVarU.z1();
            int i11 = 0;
            while (cVarZ1 != null && i11 < iN) {
                if (cVar == null) {
                    __NativeProbeChecks.checkC("expected prior modifier list to be non-empty");
                    throw new y8.k();
                }
                k1.n.b bVar = (k1.n.b) cVar.f24249p[i11];
                k1.n.b bVar2 = (k1.n.b) cVarD.f24249p[i11];
                int iC = g1.c(bVar, bVar2);
                if (iC == 0) {
                    cVarZ1 = cVarZ1.F1();
                    break;
                }
                if (iC == 1) {
                    F(bVar, bVar2, cVarZ1);
                }
                cVarZ1 = cVarZ1.z1();
                i11++;
            }
            k1.n.c cVar4 = cVarZ1;
            if (i11 >= iN) {
                f1Var = this;
            } else {
                if (cVar == null) {
                    __NativeProbeChecks.checkC("expected prior modifier list to be non-empty");
                    throw new y8.k();
                }
                if (cVar4 == null) {
                    __NativeProbeChecks.checkC("structuralUpdate requires a non-null tail");
                    throw new y8.k();
                }
                f1Var = this;
                f1Var.A(i11, cVar, cVarD, cVar4, !this.f12407a.L());
                i10 = 1;
            }
        } else {
            f1Var = this;
            if (f1Var.f12407a.L() && iN == 0) {
                k1.n.c cVarG = cVarU;
                while (i10 < cVarD.n()) {
                    cVarG = g((k1.n.b) cVarD.f24249p[i10], cVarG);
                    i10++;
                }
                B();
            } else if (cVarD.n() != 0) {
                if (cVar == null) {
                    cVar = new z0.c(new k1.n.b[16], 0);
                }
                z0.c cVar5 = cVar;
                f1Var.A(0, cVar5, cVarD, cVarU, !f1Var.f12407a.L());
                f1Var = f1Var;
                cVar = cVar5;
            } else {
                if (cVar == null) {
                    __NativeProbeChecks.checkC("expected prior modifier list to be non-empty");
                    throw new y8.k();
                }
                k1.n.c cVarZ2 = cVarU.z1();
                for (int i12 = 0; cVarZ2 != null && i12 < cVar.n(); i12++) {
                    cVarZ2 = h(cVarZ2).z1();
                }
                a0 a0Var = f1Var.f12409c;
                n0 n0VarZ0 = f1Var.f12407a.z0();
                a0Var.f3(n0VarZ0 != null ? n0VarZ0.X() : null);
                f1Var.f12410d = f1Var.f12409c;
            }
            i10 = 1;
        }
        f1Var.f12413g = cVarD;
        if (cVar != null) {
            cVar.k();
            cVar3 = cVar;
        }
        f1Var.f12414h = cVar3;
        f1Var.f12412f = D(cVarU);
        if (i10 != 0) {
            C();
        }
    }

    public final k1.n.c k() {
        return this.f12412f;
    }

    public final a0 l() {
        return this.f12409c;
    }

    public final n0 m() {
        return this.f12407a;
    }

    public final __NativeAlias_h1_bf2635 n() {
        return this.f12410d;
    }

    public final k1.n.c o() {
        return this.f12411e;
    }

    public final boolean p(int i10) {
        return (i10 & i()) != 0;
    }

    public final boolean r() {
        return this.f12408b.z1() != null;
    }

    public final void s() {
        for (k1.n.c cVarK = k(); cVarK != null; cVarK = cVarK.z1()) {
            cVarK.J1();
        }
    }

    public final void t() {
        for (k1.n.c cVarO = o(); cVarO != null; cVarO = cVarO.F1()) {
            if (cVarO.I1()) {
                cVarO.K1();
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        if (this.f12412f == this.f12411e) {
            sb2.append("]");
        } else {
            for (k1.n.c cVarK = k(); cVarK != null && cVarK != o(); cVarK = cVarK.z1()) {
                sb2.append(String.valueOf(cVarK));
                if (cVarK.z1() == this.f12411e) {
                    sb2.append("]");
                    break;
                }
                sb2.append(",");
            }
        }
        String string = sb2.toString();
        m9.t.d(string, "toString(...)");
        return string;
    }

    public final void x() {
        for (k1.n.c cVarO = o(); cVarO != null; cVarO = cVarO.F1()) {
            if (cVarO.I1()) {
                cVarO.Q1();
            }
        }
        z();
        t();
    }

    public final void y() {
        for (k1.n.c cVarK = k(); cVarK != null; cVarK = cVarK.z1()) {
            cVarK.R1();
            if (cVarK.C1()) {
                __NativeAlias_k1.a(cVarK);
            }
            if (cVarK.H1()) {
                __NativeAlias_k1.e(cVarK);
            }
            cVarK.X1(false);
            cVarK.b2(false);
        }
    }

    public final void z() {
        for (k1.n.c cVarO = o(); cVarO != null; cVarO = cVarO.F1()) {
            if (cVarO.I1()) {
                cVarO.S1();
            }
        }
    }

    public static final k1.n.c a(f1 f1Var, k1.n.b bVar, k1.n.c cVar) {
        return f1Var.g(bVar, cVar);
    }

    public static final k1.n.c b(f1 f1Var, k1.n.c cVar) {
        return f1Var.h(cVar);
    }

    public static final int c(f1 f1Var) {
        return f1Var.i();
    }

    public static final void e(f1 f1Var, k1.n.c cVar, __NativeAlias_h1_bf2635 h1Var) {
        f1Var.v(cVar, h1Var);
    }

    public static final void f(f1 f1Var, k1.n.b bVar, k1.n.b bVar2, k1.n.c cVar) {
        f1Var.F(bVar, bVar2, cVar);
    }
}
