package p0;

import android.content.Context;
import android.os.Build;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i3 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.l {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15562t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ n2 f15563u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(n2 n2Var, c9.e eVar) {
            super(1, eVar);
            this.f15563u = n2Var;
        }

        public final c9.e D(c9.e eVar) {
            return new a(this.f15563u, eVar);
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object E(c9.e eVar) {
            return ((a) D(eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj1) {
            return E((c9.e) obj1);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f15562t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            this.f15563u.E();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.l {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15564t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ n2 f15565u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(n2 n2Var, c9.e eVar) {
            super(1, eVar);
            this.f15565u = n2Var;
        }

        public final c9.e D(c9.e eVar) {
            return new b(this.f15565u, eVar);
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object E(c9.e eVar) {
            return ((b) D(eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj1) {
            return E((c9.e) obj1);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f15564t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            n2 n2Var = this.f15565u;
            n2Var.A(n2Var.g0());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.m implements l9.l {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15566t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ n2 f15567u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(n2 n2Var, c9.e eVar) {
            super(1, eVar);
            this.f15567u = n2Var;
        }

        public final c9.e D(c9.e eVar) {
            return new c(this.f15567u, eVar);
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object E(c9.e eVar) {
            return ((c) D(eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj1) {
            return E((c9.e) obj1);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f15566t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            this.f15567u.s0();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15568t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ l9.l f15569u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(l9.l lVar, c9.e eVar) {
            super(2, eVar);
            this.f15569u = lVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((d) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj1, Object obj2) {
            return D((oc.j0) obj1, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new d(this.f15569u, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f15568t;
            if (i10 == 0) {
                y8.y.b(obj);
                l9.l lVar = this.f15569u;
                this.f15568t = 1;
                if (lVar.m(this) == objF) {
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

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ n2 f15570p;

        e(n2 n2Var) {
            this.f15570p = n2Var;
        }

        private static final long i(x0.g2 g2Var) {
            return ((f3.t) g2Var.getValue()).h();
        }

        private static final void n(x0.g2 g2Var, long j10) {
            g2Var.setValue(f3.t.b(j10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final q1.e o(n2 n2Var, x0.g2 g2Var) {
            return q1.e.d(u2.d(n2Var, i(g2Var)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final k1.n p(final f3.e eVar, final x0.g2 g2Var, final l9.a aVar) {
            return u.z0.f(k1.n.f13140a, new l9.l() { // from class: p0.l3
                @Override // l9.l
                public final Object m(Object obj) {
                    return i3.e.r(aVar, (f3.e) obj);
                }
            }, null, new l9.l() { // from class: p0.m3
                @Override // l9.l
                public final Object m(Object obj) {
                    return i3.e.x(eVar, g2Var, (f3.l) obj);
                }
            }, 0.0f, true, 0L, 0.0f, 0.0f, false, u.m1.f19831a.a(), 490, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final q1.e r(l9.a aVar, f3.e eVar) {
            return (q1.e) aVar.b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 x(f3.e eVar, x0.g2 g2Var, f3.l lVar) {
            n(g2Var, f3.t.c((((long) eVar.b1(f3.l.h(lVar.k()))) << 32) | (((long) eVar.b1(f3.l.g(lVar.k()))) & 4294967295L)));
            return y8.n0.f23721a;
        }

        public final k1.n h(k1.n nVar, x0.o oVar, int i10) {
            oVar.V(1980580247);
            if (x0.y.L()) {
                x0.y.U(1980580247, i10, -1, "androidx.compose.foundation.text.selection.textFieldMagnifier.<anonymous> (TextFieldSelectionManager.android.kt:62)");
            }
            final f3.e eVar = (f3.e) oVar.A(androidx.compose.ui.platform.c2.e());
            Object objG = oVar.g();
            x0.o.a aVar = x0.o.f22761a;
            if (objG == aVar.a()) {
                objG = x0.a5.f(f3.t.b(f3.t.f10015b.a()), x0.a5.n());
                oVar.L(objG);
            }
            final x0.g2 g2Var = (x0.g2) objG;
            boolean zL = oVar.l(this.f15570p);
            final n2 n2Var = this.f15570p;
            Object objG2 = oVar.g();
            if (zL || objG2 == aVar.a()) {
                objG2 = new l9.a() { // from class: p0.j3
                    @Override // l9.a
                    public final Object b() {
                        return i3.e.o(n2Var, g2Var);
                    }
                };
                oVar.L(objG2);
            }
            l9.a aVar2 = (l9.a) objG2;
            boolean zU = oVar.U(eVar);
            Object objG3 = oVar.g();
            if (zU || objG3 == aVar.a()) {
                objG3 = new l9.l() { // from class: p0.k3
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return i3.e.p(eVar, g2Var, (l9.a) obj);
                    }
                };
                oVar.L(objG3);
            }
            k1.n nVarG = p1.g(nVar, aVar2, (l9.l) objG3);
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return nVarG;
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return h((k1.n) obj, (x0.o) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 A(n2 n2Var) {
        n2Var.E();
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 B(n2 n2Var) {
        n2Var.A(false);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 C(n2 n2Var) {
        n2Var.s0();
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 D(n2 n2Var) {
        n2Var.t0();
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 E(n2 n2Var) {
        n2Var.t();
        return y8.n0.f23721a;
    }

    private static final void F(v.o oVar, v.q qVar, d0.__NativeAlias_b2_98c4c2 b2Var, boolean z10, l9.a aVar) {
        if (z10) {
            v.o.f(oVar, new d0.y(b2Var), null, false, null, new d0.__NativeAlias_z_98c4c2(aVar, qVar), 14, null);
        }
    }

    public static final boolean G(d2.r rVar) {
        return false;
    }

    public static final k1.n H(k1.n nVar, n2 n2Var) {
        return !u.z0.d(0, 1, null) ? nVar : k1.k.c(nVar, null, new e(n2Var), 1, null);
    }

    public static final k1.n n(k1.n nVar, final n2 n2Var, final oc.j0 j0Var) {
        return androidx.compose.foundation.text.contextmenu.modifier.e.a(nVar, new l9.p() { // from class: p0.v2
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return i3.o(n2Var, j0Var, (f0.a) obj, (Context) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 o(final n2 n2Var, final oc.j0 j0Var, f0.a aVar, final Context context) {
        boolean zS = n2Var.S();
        t2.e eVarI0 = n2Var.i0();
        t2.v2 v2VarB = null;
        String strH = eVarI0 != null ? eVarI0.h() : null;
        t2.v2 v2VarZ = n2Var.Z();
        if (v2VarZ != null) {
            long jR = v2VarZ.r();
            y2.m0 m0VarB0 = n2Var.b0();
            v2VarB = t2.v2.b(t2.w2.b(m0VarB0.b(t2.v2.n(jR)), m0VarB0.b(t2.v2.i(jR))));
        }
        o0.f(aVar, context, zS, strH, v2VarB, n2Var.d0(), new l9.l() { // from class: p0.z2
            @Override // l9.l
            public final Object m(Object obj) {
                return i3.p(n2Var, j0Var, context, (f0.a) obj);
            }
        });
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 p(final n2 n2Var, oc.j0 j0Var, Context context, f0.a aVar) {
        aVar.d();
        w(aVar, j0Var, context, d0.__NativeAlias_b2_98c4c2.f8540s, n2Var.w(), new a(n2Var, null));
        w(aVar, j0Var, context, d0.__NativeAlias_b2_98c4c2.f8541t, n2Var.v(), new b(n2Var, null));
        w(aVar, j0Var, context, d0.__NativeAlias_b2_98c4c2.f8542u, n2Var.x(), new c(n2Var, null));
        t(aVar, context, d0.__NativeAlias_b2_98c4c2.f8543v, n2Var.y(), new l9.a() { // from class: p0.a3
            @Override // l9.a
            public final Object b() {
                return Boolean.valueOf(i3.q(n2Var));
            }
        }, new l9.a() { // from class: p0.b3
            @Override // l9.a
            public final Object b() {
                return i3.r(n2Var);
            }
        });
        if (Build.VERSION.SDK_INT >= 26) {
            u(aVar, context, d0.__NativeAlias_b2_98c4c2.f8544w, n2Var.u(), null, new l9.a() { // from class: p0.c3
                @Override // l9.a
                public final Object b() {
                    return i3.s(n2Var);
                }
            }, 8, null);
        }
        aVar.d();
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(n2 n2Var) {
        return !n2Var.g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 r(n2 n2Var) {
        n2Var.t0();
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 s(n2 n2Var) {
        n2Var.t();
        return y8.n0.f23721a;
    }

    private static final void t(f0.a aVar, Context context, d0.__NativeAlias_b2_98c4c2 b2Var, boolean z10, final l9.a aVar2, final l9.a aVar3) {
        d0.__NativeAlias_x_98c4c2.i(aVar, context.getResources(), b2Var, z10, new l9.l() { // from class: p0.y2
            @Override // l9.l
            public final Object m(Object obj) {
                return i3.v(aVar3, aVar2, (g0.g) obj);
            }
        });
    }

    static /* synthetic */ void u(f0.a aVar, Context context, d0.__NativeAlias_b2_98c4c2 b2Var, boolean z10, l9.a aVar2, l9.a aVar3, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            aVar2 = null;
        }
        t(aVar, context, b2Var, z10, aVar2, aVar3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 v(l9.a aVar, l9.a aVar2, g0.g gVar) {
        aVar.b();
        if (aVar2 != null ? ((Boolean) aVar2.b()).booleanValue() : true) {
            gVar.close();
        }
        return y8.n0.f23721a;
    }

    private static final void w(f0.a aVar, final oc.j0 j0Var, Context context, d0.__NativeAlias_b2_98c4c2 b2Var, boolean z10, final l9.l lVar) {
        u(aVar, context, b2Var, z10, null, new l9.a() { // from class: p0.x2
            @Override // l9.a
            public final Object b() {
                return i3.x(j0Var, lVar);
            }
        }, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 x(oc.j0 j0Var, l9.l lVar) {
        oc.k.d(j0Var, null, oc.l0.UNDISPATCHED, new d(lVar, null), 1, null);
        return y8.n0.f23721a;
    }

    public static final l9.l y(final n2 n2Var, final v.q qVar, final n5 n5Var) {
        return new l9.l() { // from class: p0.d3
            @Override // l9.l
            public final Object m(Object obj) {
                return i3.z(n5Var, n2Var, qVar, (v.o) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 z(n5 n5Var, final n2 n2Var, v.q qVar, v.o oVar) {
        int iM = ((d0.w1) n5Var.getValue()).m();
        F(oVar, qVar, d0.__NativeAlias_b2_98c4c2.f8540s, d0.w1.h(iM), new l9.a() { // from class: p0.e3
            @Override // l9.a
            public final Object b() {
                return i3.A(n2Var);
            }
        });
        F(oVar, qVar, d0.__NativeAlias_b2_98c4c2.f8541t, d0.w1.g(iM), new l9.a() { // from class: p0.f3
            @Override // l9.a
            public final Object b() {
                return i3.B(n2Var);
            }
        });
        F(oVar, qVar, d0.__NativeAlias_b2_98c4c2.f8542u, d0.w1.i(iM), new l9.a() { // from class: p0.g3
            @Override // l9.a
            public final Object b() {
                return i3.C(n2Var);
            }
        });
        F(oVar, qVar, d0.__NativeAlias_b2_98c4c2.f8543v, d0.w1.j(iM), new l9.a() { // from class: p0.h3
            @Override // l9.a
            public final Object b() {
                return i3.D(n2Var);
            }
        });
        if (Build.VERSION.SDK_INT >= 26) {
            F(oVar, qVar, d0.__NativeAlias_b2_98c4c2.f8544w, d0.w1.f(iM), new l9.a() { // from class: p0.w2
                @Override // l9.a
                public final Object b() {
                    return i3.E(n2Var);
                }
            });
        }
        return y8.n0.f23721a;
    }
}
