package androidx.compose.ui.platform;
import z3.f;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f2908a = new LinkedHashMap();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ View f2909p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ x0.t3 f2910q;

        a(View view, x0.t3 t3Var) {
            this.f2909p = view;
            this.f2910q = t3Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f2909p.removeOnAttachStateChangeListener(this);
            this.f2910q.g0();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements androidx.lifecycle.n {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ oc.j0 f2911p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ x0.t2 f2912q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ x0.t3 f2913r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ m9.o0 f2914s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ View f2915t;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f2916a;

            static {
                int[] iArr = new int[androidx.lifecycle.l.a.values().length];
                try {
                    iArr[androidx.lifecycle.l.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[androidx.lifecycle.l.a.ON_START.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[androidx.lifecycle.l.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[androidx.lifecycle.l.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[androidx.lifecycle.l.a.ON_PAUSE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[androidx.lifecycle.l.a.ON_RESUME.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[androidx.lifecycle.l.a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f2916a = iArr;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.h5$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0037b extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f2917t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private /* synthetic */ Object f2918u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ m9.o0 f2919v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ x0.t3 f2920w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ androidx.lifecycle.p f2921x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ b f2922y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            final /* synthetic */ View f2923z;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.h5$b$b$a */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class a extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f2924t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ rc.e0 f2925u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ __NativeAlias_e3_7ca6ee f2926v;

                /* JADX INFO: renamed from: androidx.compose.ui.platform.h5$b$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
                static final class C0038a implements rc.e {

                    /* JADX INFO: renamed from: p, reason: collision with root package name */
                    final /* synthetic */ __NativeAlias_e3_7ca6ee f2927p;

                    C0038a(__NativeAlias_e3_7ca6ee e3Var) {
                        this.f2927p = e3Var;
                    }

                    public final Object a(float f10, c9.e eVar) {
                        this.f2927p.e(f10);
                        return y8.n0.f23721a;
                    }

                    @Override // rc.e
                    public /* bridge */ /* synthetic */ Object c(Object obj, c9.e eVar) {
                        return a(((Number) obj).floatValue(), eVar);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(rc.e0 e0Var, __NativeAlias_e3_7ca6ee e3Var, c9.e eVar) {
                    super(2, eVar);
                    this.f2925u = e0Var;
                    this.f2926v = e3Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object u(oc.j0 j0Var, c9.e eVar) {
                    return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override
                public Object u(Object codexArg1, Object codexArg2) {
                    return u((oc.j0) codexArg1, (c9.e) codexArg2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new a(this.f2925u, this.f2926v, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    Object objF = d9.b.f();
                    int i10 = this.f2924t;
                    if (i10 == 0) {
                        y8.y.b(obj);
                        rc.e0 e0Var = this.f2925u;
                        C0038a c0038a = new C0038a(this.f2926v);
                        this.f2924t = 1;
                        if (e0Var.a(c0038a, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        y8.y.b(obj);
                    }
                    throw new y8.k();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0037b(m9.o0 o0Var, x0.t3 t3Var, androidx.lifecycle.p pVar, b bVar, View view, c9.e eVar) {
                super(2, eVar);
                this.f2919v = o0Var;
                this.f2920w = t3Var;
                this.f2921x = pVar;
                this.f2922y = bVar;
                this.f2923z = view;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(oc.j0 j0Var, c9.e eVar) {
                return ((C0037b) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((oc.j0) codexArg1, (c9.e) codexArg2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                C0037b c0037b = new C0037b(this.f2919v, this.f2920w, this.f2921x, this.f2922y, this.f2923z, eVar);
                c0037b.f2918u = obj;
                return c0037b;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v12, types: [oc.q1] */
            /* JADX WARN: Type inference failed for: r1v15 */
            /* JADX WARN: Type inference failed for: r1v16 */
            /* JADX WARN: Type inference failed for: r1v17 */
            /* JADX WARN: Type inference failed for: r1v2, types: [oc.q1] */
            /* JADX WARN: Type inference failed for: r1v4 */
            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int state = this.f2917t;
                oc.q1 q1Var;
                if (state == 0) {
                    y8.y.b(obj);
                    oc.j0 j0Var = (oc.j0) this.f2918u;
                    q1Var = null;
                    try {
                        __NativeAlias_e3_7ca6ee e3Var = (__NativeAlias_e3_7ca6ee) this.f2919v.f14422p;
                        if (e3Var != null) {
                            rc.e0 e0Var = h5.e(this.f2923z.getContext().getApplicationContext());
                            e3Var.e(((Number) e0Var.getValue()).floatValue());
                            q1Var = oc.k.d(j0Var, null, null, new a(e0Var, e3Var, null), 3, null);
                        }
                    } catch (Throwable th) {
                        this.f2921x.w().c(this.f2922y);
                        throw rethrow(th);
                    }
                    this.f2918u = q1Var;
                    this.f2917t = 1;
                    try {
                        if (this.f2920w.N0(this) == objF) {
                            return objF;
                        }
                    } catch (Throwable th) {
                        if (q1Var != null) {
                            oc.q1.a.a(q1Var, null, 1, null);
                        }
                        this.f2921x.w().c(this.f2922y);
                        throw rethrow(th);
                    }
                } else if (state == 1) {
                    q1Var = (oc.q1) this.f2918u;
                    try {
                        y8.y.b(obj);
                    } catch (Throwable th) {
                        if (q1Var != null) {
                            oc.q1.a.a(q1Var, null, 1, null);
                        }
                        this.f2921x.w().c(this.f2922y);
                        throw rethrow(th);
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (q1Var != null) {
                    oc.q1.a.a(q1Var, null, 1, null);
                }
                this.f2921x.w().c(this.f2922y);
                return y8.n0.f23721a;
            }

            private static RuntimeException rethrow(Throwable th) {
                C0037b.<RuntimeException>throwUnchecked(th);
                throw new AssertionError(th);
            }

            @SuppressWarnings("unchecked")
            private static <T extends Throwable> void throwUnchecked(Throwable th) throws T {
                throw (T) th;
            }
        }

        b(oc.j0 j0Var, x0.t2 t2Var, x0.t3 t3Var, m9.o0 o0Var, View view) {
            this.f2911p = j0Var;
            this.f2912q = t2Var;
            this.f2913r = t3Var;
            this.f2914s = o0Var;
            this.f2915t = view;
        }

        @Override // androidx.lifecycle.n
        public void i(androidx.lifecycle.p pVar, androidx.lifecycle.l.a aVar) {
            switch (a.f2916a[aVar.ordinal()]) {
                case 1:
                    oc.k.d(this.f2911p, null, oc.l0.UNDISPATCHED, new C0037b(this.f2914s, this.f2913r, pVar, this, this.f2915t, null), 1, null);
                    return;
                case 2:
                    x0.t2 t2Var = this.f2912q;
                    if (t2Var != null) {
                        t2Var.g();
                    }
                    this.f2913r.M0();
                    return;
                case 3:
                    this.f2913r.w0();
                    return;
                case 4:
                    this.f2913r.g0();
                    return;
                case 5:
                case 6:
                case 7:
                    return;
                default:
                    throw new y8.t();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.m implements l9.p {
        final /* synthetic */ Context A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f2928t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f2929u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f2930v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ ContentResolver f2931w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Uri f2932x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ d f2933y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ qc.d f2934z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ContentResolver contentResolver, Uri uri, d dVar, qc.d dVar2, Context context, c9.e eVar) {
            super(2, eVar);
            this.f2931w = contentResolver;
            this.f2932x = uri;
            this.f2933y = dVar;
            this.f2934z = dVar2;
            this.A = context;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(rc.e eVar, c9.e eVar2) {
            return ((c) a(eVar, eVar2)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((rc.e) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            c cVar = new c(this.f2931w, this.f2932x, this.f2933y, this.f2934z, this.A, eVar);
            cVar.f2930v = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0054  */
        /* JADX WARN: Code duplicated, block: B:21:0x0055  */
        /* JADX WARN: Code duplicated, block: B:24:0x0060 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x0048, B:22:0x0058, B:24:0x0060, B:14:0x002d, B:17:0x0042), top: B:31:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x0082  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
        
            if (r4.c(r9, r8) == r0) goto L26;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007f -> B:8:0x0019). Please report as a decompilation issue!!! */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            rc.e eVar;
            qc.f it;
            rc.e eVar2;
            Object objB;
            Object objF = d9.b.f();
            int i10 = this.f2929u;
            try {
                if (i10 == 0) {
                    y8.y.b(obj);
                    eVar = (rc.e) this.f2930v;
                    this.f2931w.registerContentObserver(this.f2932x, false, this.f2933y);
                    it = this.f2934z.iterator();
                    this.f2930v = eVar;
                    this.f2928t = it;
                    this.f2929u = 1;
                    objB = it.b(this);
                    if (objB == objF) {
                        eVar2 = eVar;
                        obj = objB;
                        if (!((Boolean) obj).booleanValue()) {
                            this.f2931w.unregisterContentObserver(this.f2933y);
                            return y8.n0.f23721a;
                        }
                        it.next();
                        Float fB = e9.b.b(Settings.Global.getFloat(this.A.getContentResolver(), "animator_duration_scale", 1.0f));
                        this.f2930v = eVar2;
                        this.f2928t = it;
                        this.f2929u = 2;
                    }
                    return objF;
                }
                if (i10 == 1) {
                    it = (qc.f) this.f2928t;
                    eVar2 = (rc.e) this.f2930v;
                    y8.y.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        this.f2931w.unregisterContentObserver(this.f2933y);
                        return y8.n0.f23721a;
                    }
                    it.next();
                    Float fB2 = e9.b.b(Settings.Global.getFloat(this.A.getContentResolver(), "animator_duration_scale", 1.0f));
                    this.f2930v = eVar2;
                    this.f2928t = it;
                    this.f2929u = 2;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (qc.f) this.f2928t;
                    eVar2 = (rc.e) this.f2930v;
                    y8.y.b(obj);
                }
                eVar = eVar2;
                this.f2930v = eVar;
                this.f2928t = it;
                this.f2929u = 1;
                objB = it.b(this);
                if (objB == objF) {
                    eVar2 = eVar;
                    obj = objB;
                    if (!((Boolean) obj).booleanValue()) {
                        this.f2931w.unregisterContentObserver(this.f2933y);
                        return y8.n0.f23721a;
                    }
                    it.next();
                    Float fB3 = e9.b.b(Settings.Global.getFloat(this.A.getContentResolver(), "animator_duration_scale", 1.0f));
                    this.f2930v = eVar2;
                    this.f2928t = it;
                    this.f2929u = 2;
                }
                return objF;
            } catch (Throwable th) {
                this.f2931w.unregisterContentObserver(this.f2933y);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ qc.d f2935a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(qc.d dVar, Handler handler) {
            super(handler);
            this.f2935a = dVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10, Uri uri) {
            this.f2935a.n(y8.n0.f23721a);
        }
    }

    public static final x0.t3 b(View view, c9.i iVar, androidx.lifecycle.l lVar) {
        x0.t2 t2Var;
        if (iVar.c(c9.f.f7118d) == null || iVar.c(x0.u1.f22912o) == null) {
            iVar = v0.B.a().y(iVar);
        }
        x0.u1 u1Var = (x0.u1) iVar.c(x0.u1.f22912o);
        if (u1Var != null) {
            x0.t2 t2Var2 = new x0.t2(u1Var);
            t2Var2.e();
            t2Var = t2Var2;
        } else {
            t2Var = null;
        }
        m9.o0 o0Var = new m9.o0();
        c9.i e3Var = (k1.r) iVar.c(k1.r.f13153h);
        if (e3Var == null) {
            e3Var = new __NativeAlias_e3_7ca6ee();
            o0Var.f14422p = e3Var;
        }
        c9.i iVarY = iVar.y(t2Var != null ? t2Var : c9.j.f7120p).y(e3Var);
        x0.t3 t3Var = new x0.t3(iVarY);
        t3Var.w0();
        oc.j0 j0VarA = oc.k0.a(iVarY);
        if (lVar == null) {
            androidx.lifecycle.p pVarA = androidx.lifecycle.x0.a(view);
            lVar = pVarA != null ? pVarA.w() : null;
        }
        if (lVar != null) {
            view.addOnAttachStateChangeListener(new a(view, t3Var));
            lVar.a(new b(j0VarA, t2Var, t3Var, o0Var, view));
            return t3Var;
        }
        g2.a.c("ViewTreeLifecycleOwner not found from " + view);
        throw new y8.k();
    }

    public static /* synthetic */ x0.t3 c(View view, c9.i iVar, androidx.lifecycle.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = c9.j.f7120p;
        }
        if ((i10 & 2) != 0) {
            lVar = null;
        }
        return b(view, iVar, lVar);
    }

    public static final x0.a0 d(View view) {
        x0.a0 a0VarF = f(view);
        if (a0VarF != null) {
            return a0VarF;
        }
        Object parent = view.getParent();
        while (a0VarF == null && (parent instanceof View)) {
            View view2 = (View) parent;
            a0VarF = f(view2);
            parent = view2.getParent();
        }
        return a0VarF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final rc.e0 e(Context context) {
        rc.e0 e0Var;
        Map map = f2908a;
        synchronized (map) {
            try {
                Object objU = map.get(context);
                if (objU == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    qc.d dVarB = qc.g.b(-1, null, null, 6, null);
                    objU = rc.f.u(rc.f.o(new c(contentResolver, uriFor, new d(dVarB, f.a(Looper.getMainLooper())), dVarB, context, null)), oc.k0.b(), rc.a0.a.b(rc.a0.f17407a, 0L, 0L, 3, null), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    map.put(context, objU);
                }
                e0Var = (rc.e0) objU;
            } catch (Throwable th) {
                throw th;
            }
        }
        return e0Var;
    }

    public static final x0.a0 f(View view) {
        Object tag = view.getTag(k1.s.G);
        if (tag instanceof x0.a0) {
            return (x0.a0) tag;
        }
        return null;
    }

    private static final View g(View view) {
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
            parent = view2.getParent();
            view = view2;
        }
        return view;
    }

    public static final x0.t3 h(View view) {
        if (!view.isAttachedToWindow()) {
            g2.a.b("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        View viewG = g(view);
        x0.a0 a0VarF = f(viewG);
        if (a0VarF == null) {
            return g5.f2879a.a(viewG);
        }
        if (a0VarF instanceof x0.t3) {
            return (x0.t3) a0VarF;
        }
        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
    }

    public static final void i(View view, x0.a0 a0Var) {
        view.setTag(k1.s.G, a0Var);
    }
}
