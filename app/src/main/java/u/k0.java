package u;

import j2.__NativeAlias_n2_bf2635;
import j2.o2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends j2.n implements j2.f2, j2.x, j2.h, j2.m1, __NativeAlias_n2_bf2635 {
    private static final a L = new a(null);
    public static final int M = 8;
    private x.l F;
    private final l9.l G;
    private final boolean H = false;
    private x.d I;
    private h2.q J;
    private final androidx.compose.ui.focus.o K;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* synthetic */ class b extends m9.q implements l9.a {
        b(Object obj) {
            super(0, obj, k0.class, "requestFocus", "requestFocus()Z", 0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            return Boolean.valueOf(((k0) this.f14404q).u2());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19812t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ x.l f19813u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ x.i f19814v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ oc.y0 f19815w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(x.l lVar, x.i iVar, oc.y0 y0Var, c9.e eVar) {
            super(2, eVar);
            this.f19813u = lVar;
            this.f19814v = iVar;
            this.f19815w = y0Var;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((c) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new c(this.f19813u, this.f19814v, this.f19815w, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f19812t;
            if (i10 == 0) {
                y8.y.b(obj);
                x.l lVar = this.f19813u;
                x.i iVar = this.f19814v;
                this.f19812t = 1;
                if (lVar.b(iVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            oc.y0 y0Var = this.f19815w;
            if (y0Var != null) {
                y0Var.a();
            }
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* synthetic */ class d extends m9.q implements l9.p {
        d(Object obj) {
            super(2, obj, k0.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            y((p1.o) obj, (p1.o) obj2);
            return y8.n0.f23721a;
        }

        public final void y(p1.o oVar, p1.o oVar2) {
            ((k0) this.f14404q).t2(oVar, oVar2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19816t;

        final k0 owner;

        e(k0 owner, c9.e eVar) {
            super(2, eVar);
            this.owner = owner;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((e) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new e(this.owner, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f19816t;
            if (i10 == 0) {
                y8.y.b(obj);
                k0 k0Var = this.owner;
                this.f19816t = 1;
                if (n2.b.b(k0Var, null, this, 1, null) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            return y8.n0.f23721a;
        }
    }

    public /* synthetic */ k0(x.l lVar, int i10, l9.l lVar2, m9.k kVar) {
        this(lVar, i10, lVar2);
    }

    private final void n2() {
        x.d dVar;
        x.l lVar = this.F;
        if (lVar != null && (dVar = this.I) != null) {
            lVar.a(new x.e(dVar));
        }
        this.I = null;
    }

    private final void o2(boolean z10) {
        x.l lVar = this.F;
        if (lVar != null) {
            if (!z10) {
                x.d dVar = this.I;
                if (dVar != null) {
                    p2(lVar, new x.e(dVar));
                    this.I = null;
                    return;
                }
                return;
            }
            x.d dVar2 = this.I;
            if (dVar2 != null) {
                p2(lVar, new x.e(dVar2));
                this.I = null;
            }
            x.d dVar3 = new x.d();
            p2(lVar, dVar3);
            this.I = dVar3;
        }
    }

    private final void p2(final x.l lVar, final x.i iVar) {
        if (!I1()) {
            lVar.a(iVar);
        } else {
            oc.q1 q1Var = (oc.q1) B1().getCoroutineContext().c(oc.q1.f15017k);
            oc.k.d(B1(), null, null, new c(lVar, iVar, q1Var != null ? q1Var.V(new l9.l() { // from class: u.i0
                @Override // l9.l
                public final Object m(Object obj) {
                    return k0.q2(lVar, iVar, (Throwable) obj);
                }
            }) : null, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 q2(x.l lVar, x.i iVar, Throwable th) {
        lVar.a(iVar);
        return y8.n0.f23721a;
    }

    private final l0 r2() {
        if (I1()) {
            __NativeAlias_n2_bf2635 n2VarA = o2.a(this, l0.F);
            if (n2VarA instanceof l0) {
                return (l0) n2VarA;
            }
        }
        return null;
    }

    private final void s2() {
        l0 l0VarR2;
        h2.q qVar = this.J;
        if (qVar != null) {
            m9.t.b(qVar);
            if (!qVar.f() || (l0VarR2 = r2()) == null) {
                return;
            }
            l0VarR2.e2(this.J);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t2(p1.o oVar, p1.o oVar2) {
        boolean zF;
        if (I1() && (zF = oVar2.f()) != oVar.f()) {
            l9.l lVar = this.G;
            if (lVar != null) {
                lVar.m(Boolean.valueOf(zF));
            }
            if (zF) {
                oc.k.d(B1(), null, null, new e(this, null), 3, null);
                v2();
                s2();
            } else {
                l0 l0VarR2 = r2();
                if (l0VarR2 != null) {
                    l0VarR2.e2(null);
                }
            }
            j2.g2.b(this);
            o2(zF);
        }
    }

    private final h2.j0 v2() {
        final m9.o0 o0Var = new m9.o0();
        j2.__NativeAlias_n1_bf2635.a(this, new l9.a() { // from class: u.j0
            @Override // l9.a
            public final Object b() {
                return k0.w2(o0Var, k0.this);
            }
        });
        androidx.appcompat.app.g0.a(o0Var.f14422p);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 w2(m9.o0 o0Var, k0 k0Var) {
        o0Var.f14422p = j2.i.a(k0Var, h2.k0.a());
        return y8.n0.f23721a;
    }

    @Override // k1.n.c
    public boolean G1() {
        return this.H;
    }

    @Override // j2.f2
    public /* synthetic */ boolean L() {
        return j2.e2.c(this);
    }

    @Override // k1.n.c
    public void P1() {
    }

    @Override // j2.n2
    public Object T() {
        return L;
    }

    @Override // j2.x
    public void T0(h2.q qVar) {
        this.J = qVar;
        if (this.K.g0().f()) {
            if (qVar.f()) {
                s2();
                return;
            }
            l0 l0VarR2 = r2();
            if (l0VarR2 != null) {
                l0VarR2.e2(null);
            }
        }
    }

    @Override // j2.m1
    public void Y0() {
        v2();
        this.K.g0().f();
    }

    @Override // j2.f2
    public void f0(q2.b0 b0Var) {
        q2.z.I(b0Var, this.K.g0().f());
        q2.z.z(b0Var, null, new b(this), 1, null);
    }

    @Override // j2.f2
    public /* synthetic */ boolean s1() {
        return j2.e2.b(this);
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return j2.e2.a(this);
    }

    public final boolean u2() {
        return p1.q.a(this.K, 0, 1, null);
    }

    public final void x2(x.l lVar) {
        if (m9.t.a(this.F, lVar)) {
            return;
        }
        n2();
        this.F = lVar;
    }

    public /* synthetic */ k0(x.l lVar, int i10, l9.l lVar2, int i11, m9.k kVar) {
        this(lVar, (i11 & 2) != 0 ? androidx.compose.ui.focus.t.f2386a.a() : i10, (i11 & 4) != 0 ? null : lVar2, null);
    }

    private k0(x.l lVar, int i10, l9.l lVar2) {
        this.F = lVar;
        this.G = lVar2;
        this.K = (androidx.compose.ui.focus.o) e2(androidx.compose.ui.focus.p.a(i10, new d(this)));
    }
}
