package androidx.compose.ui.platform;

import android.view.View;
import java.util.Set;
import j1.o;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class i5 implements x0.z, androidx.lifecycle.n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AndroidComposeView f2944p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final x0.z f2945q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f2946r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private androidx.lifecycle.l f2947s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private l9.p f2948t = __NativeAlias_a2_7ca6ee.f2737a.a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ i5 q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.p f2950r;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.i5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0039a extends m9.v implements l9.p {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ i5 f2951q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ l9.p f2952r;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.i5$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0040a extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f2953t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ i5 f2954u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0040a(i5 i5Var, c9.e eVar) {
                    super(2, eVar);
                    this.f2954u = i5Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object u(oc.j0 j0Var, c9.e eVar) {
                    return ((C0040a) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override
                public Object u(Object codexArg1, Object codexArg2) {
                    return u((oc.j0) codexArg1, (c9.e) codexArg2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new C0040a(this.f2954u, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    Object objF = d9.b.f();
                    int i10 = this.f2953t;
                    if (i10 == 0) {
                        y8.y.b(obj);
                        AndroidComposeView androidComposeViewK = this.f2954u.K();
                        this.f2953t = 1;
                        if (androidComposeViewK.l0(this) == objF) {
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

            /* JADX INFO: renamed from: androidx.compose.ui.platform.i5$a$a$b */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class b extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f2955t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ i5 f2956u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(i5 i5Var, c9.e eVar) {
                    super(2, eVar);
                    this.f2956u = i5Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object u(oc.j0 j0Var, c9.e eVar) {
                    return ((b) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override
                public Object u(Object codexArg1, Object codexArg2) {
                    return u((oc.j0) codexArg1, (c9.e) codexArg2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new b(this.f2956u, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    Object objF = d9.b.f();
                    int i10 = this.f2955t;
                    if (i10 == 0) {
                        y8.y.b(obj);
                        AndroidComposeView androidComposeViewK = this.f2956u.K();
                        this.f2955t = 1;
                        if (androidComposeViewK.m0(this) == objF) {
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

            /* JADX INFO: renamed from: androidx.compose.ui.platform.i5$a$a$c */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class c extends m9.v implements l9.p {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ i5 f2957q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ l9.p f2958r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(i5 i5Var, l9.p pVar) {
                    super(2);
                    this.f2957q = i5Var;
                    this.f2958r = pVar;
                }

                public final void a(x0.o oVar, int i10) {
                    if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                        oVar.z();
                        return;
                    }
                    if (x0.y.L()) {
                        x0.y.U(-280240369, i10, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous>.<anonymous> (Wrapper.android.kt:139)");
                    }
                    r0.a(this.f2957q.K(), this.f2958r, oVar, 0);
                    if (x0.y.L()) {
                        x0.y.T();
                    }
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    a((x0.o) obj, ((Number) obj2).intValue());
                    return y8.n0.f23721a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0039a(i5 i5Var, l9.p pVar) {
                super(2);
                this.f2951q = i5Var;
                this.f2952r = pVar;
            }

            public final void a(x0.o oVar, int i10) {
                if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                    oVar.z();
                    return;
                }
                if (x0.y.L()) {
                    x0.y.U(1330788943, i10, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous> (Wrapper.android.kt:123)");
                }
                Object tag = this.f2951q.K().getTag(k1.s.K);
                Set set = m9.v0.k(tag) ? (Set) tag : null;
                if (set == null) {
                    Object parent = this.f2951q.K().getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    Object tag2 = view != null ? view.getTag(k1.s.K) : null;
                    set = m9.v0.k(tag2) ? (Set) tag2 : null;
                }
                if (set != null) {
                    set.add(oVar.k());
                    oVar.a();
                }
                AndroidComposeView androidComposeViewK = this.f2951q.K();
                boolean zL = oVar.l(this.f2951q);
                i5 i5Var = this.f2951q;
                Object objG = oVar.g();
                if (zL || objG == x0.o.f22761a.a()) {
                    objG = new C0040a(i5Var, null);
                    oVar.L(objG);
                }
                x0.b1.d(androidComposeViewK, (l9.p) objG, oVar, 0);
                AndroidComposeView androidComposeViewK2 = this.f2951q.K();
                boolean zL2 = oVar.l(this.f2951q);
                i5 i5Var2 = this.f2951q;
                Object objG2 = oVar.g();
                if (zL2 || objG2 == x0.o.f22761a.a()) {
                    objG2 = new b(i5Var2, null);
                    oVar.L(objG2);
                }
                x0.b1.d(androidComposeViewK2, (l9.p) objG2, oVar, 0);
                x0.j0.c(o.c().d(set), migration.probe.alias.__NativeAliasF1G.e(-280240369, true, new c(this.f2951q, this.f2952r), oVar, 54), oVar, x0.h3.f22623i | 48);
                if (x0.y.L()) {
                    x0.y.T();
                }
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                a((x0.o) obj, ((Number) obj2).intValue());
                return y8.n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i5 i5Var, l9.p pVar) {
            super(1);
            this.q = i5Var;
            this.f2950r = pVar;
        }

        public final void a(AndroidComposeView.b bVar) {
            if (this.q.f2946r) {
                return;
            }
            androidx.lifecycle.l lVarW = bVar.a().w();
            i5.__NativeAliasSetDelegate(this.q, this.f2950r);
            if (this.q.f2947s == null) {
                i5.__NativeAliasSetLifecycle(this.q, lVarW);
                lVarW.a(this.q);
            } else if (lVarW.b().f(androidx.lifecycle.l.b.CREATED)) {
                this.q.J().s(migration.probe.alias.__NativeAliasF1G.c(1330788943, true, new C0039a(this.q, this.f2950r)));
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((AndroidComposeView.b) obj);
            return y8.n0.f23721a;
        }
    }

    public i5(AndroidComposeView androidComposeView, x0.z zVar) {
        this.f2944p = androidComposeView;
        this.f2945q = zVar;
    }

    public final x0.z J() {
        return this.f2945q;
    }

    // Source projection for the two void synthetic setters in the original DEX ABI.
    static void __NativeAliasSetLifecycle(i5 owner, androidx.lifecycle.l lifecycle) {
        owner.f2947s = lifecycle;
    }

    static void __NativeAliasSetDelegate(i5 owner, l9.p delegate) {
        owner.f2948t = delegate;
    }

    // Compile projection for x0.z; the R973 classfile recipe removes both methods
    // because the original i5 DEX class does not declare these interface methods.
    @Override
    public boolean k() {
        return this.f2945q.k();
    }

    @Override
    public boolean w() {
        return this.f2945q.w();
    }

    public final AndroidComposeView K() {
        return this.f2944p;
    }


    public void a() {
        if (!this.f2946r) {
            this.f2946r = true;
            this.f2944p.getView().setTag(k1.s.L, null);
            androidx.lifecycle.l lVar = this.f2947s;
            if (lVar != null) {
                lVar.c(this);
            }
        }
        this.f2945q.a();
    }

    @Override // androidx.lifecycle.n
    public void i(androidx.lifecycle.p pVar, androidx.lifecycle.l.a aVar) {
        if (aVar == androidx.lifecycle.l.a.ON_DESTROY) {
            a();
        } else {
            if (aVar != androidx.lifecycle.l.a.ON_CREATE || this.f2946r) {
                return;
            }
            s(this.f2948t);
        }
    }


    public void s(l9.p pVar) {
        this.f2944p.setOnViewTreeOwnersAvailable(new a(this, pVar));
    }
}
