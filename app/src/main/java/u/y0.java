package u;

import android.view.View;
import x0.a5;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends k1.n.c implements j2.x, j2.v, j2.f2, j2.m1 {
    private l9.l D;
    private l9.l E;
    private l9.l F;
    private float G;
    private boolean H;
    private long I;
    private float J;
    private float K;
    private boolean L;
    private m1 M;
    private View N;
    private f3.e O;
    private l1 P;
    private final x0.g2 Q;
    private n5 R;
    private long S;
    private f3.t T;
    private qc.d U;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19867t;

        final y0 owner;

        a(y0 owner, c9.e eVar) {
            super(2, eVar);
            this.owner = owner;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 F(long j10) {
            return y8.n0.f23721a;
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new a(this.owner, eVar);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0021  */
        /* JADX WARN: Code duplicated, block: B:13:0x0029  */
        /* JADX WARN: Code duplicated, block: B:16:0x0032  */
        /* JADX WARN: Code duplicated, block: B:18:0x003a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0038 -> B:11:0x0021). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0045 -> B:21:0x0048). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = d9.b.f()
                int r1 = r4.f19867t
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                y8.y.b(r5)
                goto L48
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                y8.y.b(r5)
                goto L32
            L1e:
                y8.y.b(r5)
            L21:
                u.y0 r5 = u.this.owner
                qc.d r5 = u.y0.h2(r5)
                if (r5 == 0) goto L32
                r4.f19867t = r3
                java.lang.Object r5 = r5.k(r4)
                if (r5 != r0) goto L32
                goto L47
            L32:
                u.y0 r5 = u.this.owner
                u.l1 r5 = u.y0.i2(r5)
                if (r5 == 0) goto L21
                u.x0 r5 = new u.x0
                r5.<init>()
                r4.f19867t = r2
                java.lang.Object r5 = x0.w1.b(r5, r4)
                if (r5 != r0) goto L48
            L47:
                return r0
            L48:
                u.y0 r5 = u.this.owner
                u.l1 r5 = u.y0.i2(r5)
                if (r5 == 0) goto L21
                r5.c()
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: u.y0.a.z(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ y0(l9.l lVar, l9.l lVar2, l9.l lVar3, float f10, boolean z10, long j10, float f11, float f12, boolean z11, m1 m1Var, m9.k kVar) {
        this(lVar, lVar2, lVar3, f10, z10, j10, f11, f12, z11, m1Var);
    }

    private final h2.q W0() {
        return (h2.q) this.Q.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1.e j2(y0 y0Var) {
        return q1.e.d(y0Var.S);
    }

    private final long k2() {
        if (this.R == null) {
            this.R = a5.c(new l9.a() { // from class: u.w0
                @Override // l9.a
                public final Object b() {
                    return y0.l2(y0.this);
                }
            });
        }
        n5 n5Var = this.R;
        return n5Var != null ? ((q1.e) n5Var.getValue()).t() : q1.e.f16606b.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1.e l2(y0 y0Var) {
        h2.q qVarW0 = y0Var.W0();
        return q1.e.d(qVarW0 != null ? h2.r.e(qVarW0) : q1.e.f16606b.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 m2(y0 y0Var) {
        y0Var.q2();
        return y8.n0.f23721a;
    }

    private final void n2() {
        l1 l1Var = this.P;
        if (l1Var != null) {
            l1Var.dismiss();
        }
        View viewA = this.N;
        if (viewA == null) {
            viewA = j2.m.a(this);
        }
        View view = viewA;
        this.N = view;
        f3.e eVarL = this.O;
        if (eVarL == null) {
            eVarL = j2.l.l(this);
        }
        f3.e eVar = eVarL;
        this.O = eVar;
        this.P = this.M.b(view, this.H, this.I, this.J, this.K, this.L, eVar, this.G);
        r2();
    }

    private final void o2(h2.q qVar) {
        this.Q.setValue(qVar);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0066  */
    private final void q2() {
        long jB;
        f3.e eVarL = this.O;
        if (eVarL == null) {
            eVarL = j2.l.l(this);
            this.O = eVarL;
        }
        long jT = ((q1.e) this.D.m(eVarL)).t();
        if ((jT & 9223372034707292159L) == 9205357640488583168L || (k2() & 9223372034707292159L) == 9205357640488583168L) {
            this.S = q1.e.f16606b.b();
            l1 l1Var = this.P;
            if (l1Var != null) {
                l1Var.dismiss();
                return;
            }
            return;
        }
        this.S = q1.e.q(k2(), jT);
        l9.l lVar = this.E;
        if (lVar != null) {
            q1.e eVarD = q1.e.d(((q1.e) lVar.m(eVarL)).t());
            if ((eVarD.t() & 9223372034707292159L) == 9205357640488583168L) {
                eVarD = null;
            }
            if (eVarD != null) {
                jB = q1.e.q(k2(), eVarD.t());
            } else {
                jB = q1.e.f16606b.b();
            }
        } else {
            jB = q1.e.f16606b.b();
        }
        long j10 = jB;
        if (this.P == null) {
            n2();
        }
        l1 l1Var2 = this.P;
        if (l1Var2 != null) {
            l1Var2.b(this.S, j10, this.G);
        }
        r2();
    }

    private final void r2() {
        f3.e eVar;
        l1 l1Var = this.P;
        if (l1Var == null || (eVar = this.O) == null || f3.t.d(l1Var.a(), this.T)) {
            return;
        }
        l9.l lVar = this.F;
        if (lVar != null) {
            lVar.m(f3.l.c(eVar.a0(f3.u.c(l1Var.a()))));
        }
        this.T = f3.t.b(l1Var.a());
    }

    @Override // j2.f2
    public /* synthetic */ boolean L() {
        return j2.e2.c(this);
    }

    @Override // k1.n.c
    public void L1() {
        Y0();
        this.U = qc.g.b(0, null, null, 7, null);
        oc.k.d(B1(), null, oc.l0.UNDISPATCHED, new a(this, null), 1, null);
    }

    @Override // k1.n.c
    public void N1() {
        l1 l1Var = this.P;
        if (l1Var != null) {
            l1Var.dismiss();
        }
        this.P = null;
    }

    @Override // j2.x
    public void T0(h2.q qVar) {
        o2(qVar);
    }

    @Override // j2.m1
    public void Y0() {
        j2.__NativeAlias_n1_bf2635.a(this, new l9.a() { // from class: u.u0
            @Override // l9.a
            public final Object b() {
                return y0.m2(y0.this);
            }
        });
    }

    @Override // j2.f2
    public void f0(q2.b0 b0Var) {
        b0Var.e(z0.b(), new l9.a() { // from class: u.v0
            @Override // l9.a
            public final Object b() {
                return y0.j2(y0.this);
            }
        });
    }

    @Override // j2.v
    public void h(t1.c cVar) {
        cVar.u1();
        qc.d dVar = this.U;
        if (dVar != null) {
            qc.h.b(dVar.n(y8.n0.f23721a));
        }
    }

    public final void p2(l9.l lVar, l9.l lVar2, float f10, boolean z10, long j10, float f11, float f12, boolean z11, l9.l lVar3, m1 m1Var) {
        float f13 = this.G;
        long j11 = this.I;
        float f14 = this.J;
        boolean z12 = this.H;
        float f15 = this.K;
        boolean z13 = this.L;
        m1 m1Var2 = this.M;
        View view = this.N;
        f3.e eVar = this.O;
        this.D = lVar;
        this.E = lVar2;
        this.G = f10;
        this.H = z10;
        this.I = j10;
        this.J = f11;
        this.K = f12;
        this.L = z11;
        this.F = lVar3;
        this.M = m1Var;
        View viewA = j2.m.a(this);
        f3.e eVarL = j2.l.l(this);
        if (this.P != null && ((!z0.a(f10, f13) && !m1Var.a()) || !f3.l.f(j10, j11) || !f3.i.o(f11, f14) || !f3.i.o(f12, f15) || z10 != z12 || z11 != z13 || !m9.t.a(m1Var, m1Var2) || !m9.t.a(viewA, view) || !m9.t.a(eVarL, eVar))) {
            n2();
        }
        q2();
    }

    @Override // j2.f2
    public /* synthetic */ boolean s1() {
        return j2.e2.b(this);
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return j2.e2.a(this);
    }

    @Override // j2.v
    public /* synthetic */ void w0() {
        j2.u.a(this);
    }

    private y0(l9.l lVar, l9.l lVar2, l9.l lVar3, float f10, boolean z10, long j10, float f11, float f12, boolean z11, m1 m1Var) {
        this.D = lVar;
        this.E = lVar2;
        this.F = lVar3;
        this.G = f10;
        this.H = z10;
        this.I = j10;
        this.J = f11;
        this.K = f12;
        this.L = z11;
        this.M = m1Var;
        this.Q = a5.f(null, a5.h());
        this.S = q1.e.f16606b.b();
    }
}
