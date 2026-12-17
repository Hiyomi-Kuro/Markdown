package a5;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.RemoteViews;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;
import oc.q1;
import oc.u1;
import oc.v1;
import x0.e3;
import x0.g2;
import x0.g3;
import x0.h3;
import x0.n5;
import nativeprobe.alias.F1GStaticOwner;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends j5.g {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final a f179o = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f180p = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y f181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a5.e f182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k5.a f183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ComponentName f184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final __NativeAlias_x0_0e8c43 f185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f186i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final g2 f187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g2 f188k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map f189l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final oc.y f190m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final rc.r f191n;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f192a;

        public b(String str) {
            this.f192a = str;
        }

        public final String a() {
            return this.f192a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bundle f193a;

        public c(Bundle bundle) {
            this.f193a = bundle;
        }

        public final Bundle a() {
            return this.f193a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f194a = new d();

        private d() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final oc.y f195a;

        public e(oc.y yVar) {
            this.f195a = yVar;
        }

        public final oc.y a() {
            return this.f195a;
        }
    }

    /* JADX INFO: renamed from: a5.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0003f extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f196s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f197t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f198u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f199v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f201x;

        final f f200w;

        C0003f(f fVar, c9.e eVar) {
            super(eVar);
            this.f200w = fVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f199v = obj;
            this.f201x |= IntCompanionObject.MIN_VALUE;
            return this.f200w.g(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f202s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f203t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f205v;

        final f f204u;

        g(f fVar, c9.e eVar) {
            super(eVar);
            this.f204u = fVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f203t = obj;
            this.f205v |= IntCompanionObject.MIN_VALUE;
            return this.f204u.h(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f206q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ f f207r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends m9.v implements l9.p {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ f f208q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Context f209r;

            /* JADX INFO: renamed from: a5.f$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0004a extends m9.v implements l9.a {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ f f210q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0004a(f fVar) {
                    super(0);
                    this.f210q = fVar;
                }

                public final void a() {
                    this.f210q.u();
                }

                @Override // l9.a
                public /* bridge */ /* synthetic */ Object b() {
                    a();
                    return y8.n0.f23721a;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class b extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f211t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                private /* synthetic */ Object f212u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ f f213v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                final /* synthetic */ Context f214w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                final /* synthetic */ g2 f215x;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(f fVar, Context context, g2 g2Var, c9.e eVar) {
                    super(2, eVar);
                    this.f213v = fVar;
                    this.f214w = context;
                    this.f215x = g2Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object u(e3 e3Var, c9.e eVar) {
                    return ((b) a(e3Var, eVar)).z(y8.n0.f23721a);
                }

                @Override
                public Object u(Object obj, Object obj2) {
                    return u((e3) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    b bVar = new b(this.f213v, this.f214w, this.f215x, eVar);
                    bVar.f212u = obj;
                    return bVar;
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    e3 e3Var;
                    k5.c cVarE;
                    Object objF = d9.b.f();
                    int i10 = this.f211t;
                    if (i10 == 0) {
                        y8.y.b(obj);
                        e3 e3Var2 = (e3) this.f212u;
                        if (this.f213v.u() != null || (cVarE = this.f213v.f181d.e()) == null) {
                            e3Var = e3Var2;
                            obj = null;
                        } else {
                            f fVar = this.f213v;
                            Context context = this.f214w;
                            k5.a aVar = fVar.f183f;
                            String strC = fVar.c();
                            this.f212u = e3Var2;
                            this.f211t = 1;
                            Object objA = aVar.a(context, cVarE, strC, this);
                            if (objA == objF) {
                                return objF;
                            }
                            e3Var = e3Var2;
                            obj = objA;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        e3Var = (e3) this.f212u;
                        y8.y.b(obj);
                    }
                    h1.l.a aVar2 = h1.l.f11412e;
                    f fVar2 = this.f213v;
                    Context context2 = this.f214w;
                    g2 g2Var = this.f215x;
                    h1.d dVarO = h1.l.a.o(aVar2, null, null, 3, null);
                    try {
                        h1.l lVarL = dVarO.l();
                        try {
                            if (a5.g.j(fVar2.f182e)) {
                                AppWidgetManager appWidgetManagerH = a5.g.h(context2);
                                a.g(g2Var, a5.g.a(context2.getResources().getDisplayMetrics(), appWidgetManagerH, fVar2.f182e.a()));
                                if (fVar2.v() == null) {
                                    fVar2.z(appWidgetManagerH.getAppWidgetOptions(fVar2.f182e.a()));
                                }
                            }
                            if (obj != null) {
                                fVar2.y(obj);
                            }
                            e3Var.setValue(e9.b.a(true));
                            y8.n0 n0Var = y8.n0.f23721a;
                            dVarO.s(lVarL);
                            dVarO.C().a();
                            dVarO.d();
                            return y8.n0.f23721a;
                        } catch (Throwable th) {
                            dVarO.s(lVarL);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        dVarO.d();
                        return f.<RuntimeException, Object>sneakyThrow(th2);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f fVar, Context context) {
                super(2);
                this.f208q = fVar;
                this.f209r = context;
            }

            private static final long f(g2 g2Var) {
                return ((f3.l) g2Var.getValue()).k();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void g(g2 g2Var, long j10) {
                g2Var.setValue(f3.l.c(j10));
            }

            private static final boolean h(n5 n5Var) {
                return ((Boolean) n5Var.getValue()).booleanValue();
            }

            public final void c(x0.o oVar, int i10) {
                x0.o oVar2;
                if ((i10 & 3) == 2 && oVar.t()) {
                    oVar.z();
                    return;
                }
                if (x0.y.L()) {
                    x0.y.U(1688971311, i10, -1, "androidx.glance.appwidget.AppWidgetSession.provideGlance.<anonymous>.<anonymous> (AppWidgetSession.kt:116)");
                }
                oVar.e(1881995740);
                Object objG = oVar.g();
                x0.o.a aVar = x0.o.f22761a;
                y8.n0 n0Var = null;
                if (objG == aVar.a()) {
                    objG = x0.a5.f(f3.l.c(f3.l.f10001b.b()), x0.a5.n());
                    oVar.L(objG);
                }
                g2 g2Var = (g2) objG;
                oVar.Q();
                Boolean bool = Boolean.FALSE;
                oVar.e(1881999935);
                boolean zU = oVar.U(this.f208q) | oVar.U(this.f209r) | oVar.U(g2Var);
                f fVar = this.f208q;
                Context context = this.f209r;
                Object objG2 = oVar.g();
                if (zU || objG2 == aVar.a()) {
                    objG2 = new b(fVar, context, g2Var, null);
                    oVar.L(objG2);
                }
                oVar.Q();
                if (h(x0.a5.j(bool, (l9.p) objG2, oVar, 6))) {
                    oVar.e(-1786326291);
                    oVar.e(1882039614);
                    f fVar2 = this.f208q;
                    Context context2 = this.f209r;
                    Object objG3 = oVar.g();
                    if (objG3 == aVar.a()) {
                        objG3 = a5.g.l(fVar2.f181d, context2, fVar2.f182e);
                        oVar.L(objG3);
                    }
                    oVar.Q();
                    oVar2 = oVar;
                    l9.p pVar = (l9.p) x0.a5.a((rc.d) objG3, null, null, oVar, 48, 2).getValue();
                    oVar2.e(1882043230);
                    if (pVar != null) {
                        w0.a(this.f208q.f185h, f(g2Var), pVar, oVar2, 0);
                        n0Var = y8.n0.f23721a;
                    }
                    oVar2.Q();
                    if (n0Var == null) {
                        c0.a(oVar2, 0);
                    }
                    oVar2.Q();
                } else {
                    oVar2 = oVar;
                    oVar2.e(-1786102688);
                    c0.a(oVar2, 0);
                    oVar2.Q();
                }
                oVar2.e(1882053955);
                boolean zU2 = oVar2.U(this.f208q);
                f fVar3 = this.f208q;
                Object objG4 = oVar2.g();
                if (zU2 || objG4 == aVar.a()) {
                    objG4 = new C0004a(fVar3);
                    oVar2.L(objG4);
                }
                oVar2.Q();
                x0.b1.e((l9.a) objG4, oVar2, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                c((x0.o) obj, ((Number) obj2).intValue());
                return y8.n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Context context, f fVar) {
            super(2);
            this.f206q = context;
            this.f207r = fVar;
        }

        public final void a(x0.o oVar, int i10) {
            if ((i10 & 3) == 2 && oVar.t()) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-1784282257, i10, -1, "androidx.glance.appwidget.AppWidgetSession.provideGlance.<anonymous> (AppWidgetSession.kt:110)");
            }
            h3 h3VarD = y4.h.b().d(this.f206q);
            h3 h3VarD2 = y4.h.c().d(this.f207r.f182e);
            g3 g3VarA = k.a();
            Bundle bundleV = this.f207r.v();
            if (bundleV == null) {
                bundleV = Bundle.EMPTY;
            }
            x0.j0.d(new h3[]{h3VarD, h3VarD2, g3VarA.d(bundleV), y4.h.e().d(this.f207r.u())}, F1GStaticOwner.remember(oVar, 1688971311, true, new a(this.f207r, this.f206q)), oVar, 48);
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

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class i extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f216s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f217t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f219v;

        final f f218u;

        i(f fVar, c9.e eVar) {
            super(eVar);
            this.f218u = fVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f217t = obj;
            this.f219v |= IntCompanionObject.MIN_VALUE;
            return this.f218u.C(this);
        }
    }

    public /* synthetic */ f(y yVar, a5.e eVar, Bundle bundle, k5.a aVar, ComponentName componentName, __NativeAlias_x0_0e8c43 x0Var, boolean z10, Object obj, int i10, m9.k kVar) {
        this(yVar, eVar, (i10 & 4) != 0 ? null : bundle, (i10 & 8) != 0 ? k5.b.f13236a : aVar, (i10 & 16) != 0 ? null : componentName, (i10 & 32) != 0 ? yVar.d() : x0Var, (i10 & 64) != 0 ? true : z10, (i10 & Uuid.SIZE_BITS) != 0 ? null : obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object u() {
        return this.f187j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle v() {
        return (Bundle) this.f188k.getValue();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void w(Context context, Throwable th) throws Throwable {
        a5.g.k(th);
        if (!this.f186i) {
            throw th;
        }
        y yVar = this.f181d;
        a5.e eVar = this.f182e;
        yVar.f(context, eVar, eVar.a(), th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(Object obj) {
        this.f187j.setValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(Bundle bundle) {
        this.f188k.setValue(bundle);
    }

    public final Object A(Bundle bundle, c9.e eVar) {
        Object objK = k(new c(bundle), eVar);
        return objK == d9.b.f() ? objK : y8.n0.f23721a;
    }

    public final Object B(c9.e eVar) {
        Object objK = k(d.f194a, eVar);
        return objK == d9.b.f() ? objK : y8.n0.f23721a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(c9.e eVar) {
        i iVar;
        e eVar2;
        if (eVar instanceof i) {
            iVar = (i) eVar;
            int i10 = iVar.f219v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                iVar.f219v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                iVar = new i(this, eVar);
            }
        } else {
            iVar = new i(this, eVar);
        }
        Object obj = iVar.f217t;
        Object objF = d9.b.f();
        int i11 = iVar.f219v;
        if (i11 == 0) {
            y8.y.b(obj);
            e eVar3 = new e(u1.a(this.f190m));
            iVar.f216s = eVar3;
            iVar.f219v = 1;
            if (k(eVar3, iVar) == objF) {
                return objF;
            }
            eVar2 = eVar3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar2 = (e) iVar.f216s;
            y8.y.b(obj);
        }
        return eVar2.a();
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable, R> R sneakyThrow(Throwable failure) throws T {
        throw (T) failure;
    }

    @Override // j5.g
    public void e() {
        q1.a.a(this.f190m, null, 1, null);
    }

    @Override // j5.g
    public Object f(Context context, Throwable th, c9.e eVar) throws Throwable {
        w(context, th);
        return y8.n0.f23721a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0116, code lost:
    
        if (r15.d(r4) == r5) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012e, code lost:
    
        if (r15.d(r4) == r5) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x013e, code lost:
    
        if (r15.d(r4) == r5) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0153, code lost:
    
        if (r15.d(r4) == r5) goto L60;
     */
    @Override // j5.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object g(Context context, y4.k kVar, c9.e eVar) {
        C0003f continuation;
        if (eVar instanceof C0003f) {
            continuation = (C0003f) eVar;
            int label = continuation.f201x;
            if ((label & IntCompanionObject.MIN_VALUE) != 0) {
                continuation.f201x = label - IntCompanionObject.MIN_VALUE;
            } else {
                continuation = new C0003f(this, eVar);
            }
        } else {
            continuation = new C0003f(this, eVar);
        }
        Object result = continuation.f199v;
        Object suspended = d9.b.f();
        int state = continuation.f201x;
        if (state == 0) {
            y8.y.b(result);
            if (c0.b(kVar)) {
                return e9.b.a(false);
            }
            m9.t.c(kVar, "null cannot be cast to non-null type androidx.glance.appwidget.RemoteViewsRoot");
            s0 rootTypeCheck = (s0) kVar;
            e0.a factory = e0.f162g;
            int widgetId = this.f182e.a();
            continuation.f196s = this;
            continuation.f197t = context;
            continuation.f198u = kVar;
            continuation.f201x = 1;
            result = factory.a(context, widgetId, continuation);
            if (result == suspended) {
                return suspended;
            }
        } else if (state == 1) {
            kVar = (y4.k) continuation.f198u;
            context = (Context) continuation.f197t;
            y8.y.b(result);
        } else if (state == 2 || state == 3 || state == 4) {
            y8.y.b(result);
            a1.f100a.b();
            return e9.b.a(true);
        } else if (state == 5) {
            Throwable deferred = (Throwable) continuation.f196s;
            y8.y.b(result);
            a1.f100a.b();
            return f.<RuntimeException, Object>sneakyThrow(deferred);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        f session = this;
        y4.k root = kVar;
        Context currentContext = context;
        e0 layoutState = (e0) result;
        AppWidgetManager widgetManager = a5.g.h(currentContext);
        try {
            ComponentName componentName = session.f184g;
            if (componentName == null) {
                AppWidgetProviderInfo providerInfo = widgetManager.getAppWidgetInfo(session.f182e.a());
                if (providerInfo == null) {
                    throw new IllegalArgumentException(("No app widget info for " + session.f182e.a()).toString());
                }
                componentName = providerInfo.provider;
            }
            l0.h((s0) root);
            session.f189l = l0.l(root);
            RemoteViews remoteViews = u0.l(currentContext, session.f182e.a(), (s0) root,
                    layoutState, layoutState.c(root), f3.l.f10001b.a(), componentName);
            if (session.f186i) {
                widgetManager.updateAppWidget(session.f182e.a(), remoteViews);
            }
            session.f191n.setValue(remoteViews);
        } catch (CancellationException ignored) {
            continuation.f196s = null;
            continuation.f197t = null;
            continuation.f198u = null;
            continuation.f201x = 3;
            if (layoutState.d(continuation) == suspended) {
                return suspended;
            }
            a1.f100a.b();
            return e9.b.a(true);
        } catch (Throwable failure) {
            try {
                session.w(currentContext, failure);
            } catch (Throwable handlerFailure) {
                continuation.f196s = handlerFailure;
                continuation.f197t = null;
                continuation.f198u = null;
                continuation.f201x = 5;
                if (layoutState.d(continuation) == suspended) {
                    return suspended;
                }
                a1.f100a.b();
                return f.<RuntimeException, Object>sneakyThrow(handlerFailure);
            }
            continuation.f196s = null;
            continuation.f197t = null;
            continuation.f198u = null;
            continuation.f201x = 4;
            if (layoutState.d(continuation) == suspended) {
                return suspended;
            }
            a1.f100a.b();
            return e9.b.a(true);
        }
        continuation.f196s = null;
        continuation.f197t = null;
        continuation.f198u = null;
        continuation.f201x = 2;
        if (layoutState.d(continuation) == suspended) {
            return suspended;
        }
        a1.f100a.b();
        return e9.b.a(true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // j5.g
    public Object h(Context context, Object obj, c9.e eVar) {
        g continuation;
        if (eVar instanceof g) {
            continuation = (g) eVar;
            int label = continuation.f205v;
            if ((label & IntCompanionObject.MIN_VALUE) != 0) {
                continuation.f205v = label - IntCompanionObject.MIN_VALUE;
            } else {
                continuation = new g(this, eVar);
            }
        } else {
            continuation = new g(this, eVar);
        }
        Object result = continuation.f203t;
        Object suspended = d9.b.f();
        int label = continuation.f205v;
        f receiver;
        if (label == 0) {
            y8.y.b(result);
            if (obj instanceof d) {
                k5.c layoutState = this.f181d.e();
                if (layoutState != null) {
                    continuation.f202s = this;
                    continuation.f205v = 1;
                    result = this.f183f.a(context, layoutState, c(), continuation);
                    if (result == suspended) {
                        return suspended;
                    }
                } else {
                    result = null;
                }
                receiver = this;
            } else if (obj instanceof c) {
                h1.d mutex = h1.l.a.o(h1.l.f11412e, null, null, 3, null);
                try {
                    h1.l token = mutex.l();
                    try {
                        z(((c) obj).a());
                    } catch (Throwable failure) {
                        mutex.s(token);
                        throw failure;
                    }
                    mutex.s(token);
                    mutex.C().a();
                } catch (Throwable failure) {
                    mutex.d();
                    return f.<RuntimeException, Object>sneakyThrow(failure);
                }
                mutex.d();
                return y8.n0.f23721a;
            } else if (obj instanceof b) {
                h1.d mutex = h1.l.a.o(h1.l.f11412e, null, null, 3, null);
                Object handled = null;
                try {
                    h1.l token = mutex.l();
                    try {
                        List list = (List) this.f189l.get(((b) obj).a());
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((z4.f) it.next()).c().b();
                            }
                            handled = y8.n0.f23721a;
                        }
                    } catch (Throwable failure) {
                        mutex.s(token);
                        throw failure;
                    }
                    mutex.s(token);
                    mutex.C().a();
                } catch (Throwable failure) {
                    mutex.d();
                    return f.<RuntimeException, Object>sneakyThrow(failure);
                }
                mutex.d();
                if (handled == null) {
                    e9.b.c(Log.w("AppWidgetSession", "Triggering Action(" + ((b) obj).a() + ") for session(" + c() + ") failed"));
                }
                return y8.n0.f23721a;
            } else {
                if (!(obj instanceof e)) {
                    throw new IllegalArgumentException("Sent unrecognized event type " + obj.getClass() + " to AppWidgetSession");
                }
                oc.y remoteViews = ((e) obj).a();
                if (remoteViews.b()) {
                    remoteViews.K();
                }
                return y8.n0.f23721a;
            }
        } else {
            if (label != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            receiver = (f) continuation.f202s;
            y8.y.b(result);
        }

        h1.d mutex = h1.l.a.o(h1.l.f11412e, null, null, 3, null);
        try {
            h1.l token = mutex.l();
            try {
                receiver.y(result);
            } catch (Throwable failure) {
                mutex.s(token);
                throw failure;
            }
            mutex.s(token);
            mutex.C().a();
        } catch (Throwable failure) {
            mutex.d();
            return f.<RuntimeException, Object>sneakyThrow(failure);
        }
        mutex.d();
        return y8.n0.f23721a;
    }

    @Override // j5.g
    public l9.p i(Context context) {
        return F1GStaticOwner.lambda(-1784282257, true, new h(context, this));
    }

    @Override // j5.g
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public s0 b() {
        return new s0(50);
    }

    public final Object x(String str, c9.e eVar) {
        Object objK = k(new b(str), eVar);
        return objK == d9.b.f() ? objK : y8.n0.f23721a;
    }

    public f(y yVar, a5.e eVar, Bundle bundle, k5.a aVar, ComponentName componentName, __NativeAlias_x0_0e8c43 x0Var, boolean z10, Object obj) {
        super(a5.g.m(eVar));
        this.f181d = yVar;
        this.f182e = eVar;
        this.f183f = aVar;
        this.f184g = componentName;
        this.f185h = x0Var;
        this.f186i = z10;
        if (a5.g.i(eVar)) {
            if (componentName == null) {
                throw new IllegalArgumentException("If the AppWidgetSession is not created for a bound widget, you must provide a lambda action receiver");
            }
            if (z10) {
                throw new IllegalArgumentException("Cannot publish RemoteViews to AppWidgetManager since we are not running for a bound widget");
            }
        }
        this.f187j = x0.a5.f(obj, x0.a5.h());
        this.f188k = x0.a5.f(bundle, x0.a5.h());
        this.f189l = z8.p0.i();
        this.f190m = v1.b(null, 1, null);
        this.f191n = rc.g0.a(null);
    }
}
