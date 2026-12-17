package a5;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.RemoteViews;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f732e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j5.i f734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final __NativeAlias_x0_0e8c43 f735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k5.c f736d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: synthetic captured owner */
        final /* synthetic */ y f742x;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f737s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f738t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f739u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f740v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f741w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f743y;

        a(y yVar, c9.e eVar) {
            super(eVar);
            this.f742x = yVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f741w = obj;
            this.f743y |= IntCompanionObject.MIN_VALUE;
            return this.f742x.a(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f744t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f745u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ a5.e f746v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a5.e eVar, c9.e eVar2) {
            super(2, eVar2);
            this.f746v = eVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j5.l lVar, c9.e eVar) {
            return ((b) a(lVar, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j5.l) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.f746v, eVar);
            bVar.f745u = obj;
            return bVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f744t;
            if (i10 == 0) {
                y8.y.b(obj);
                j5.l lVar = (j5.l) this.f745u;
                String strM = g.m(this.f746v);
                this.f744t = 1;
                if (lVar.d(strM, this) == objF) {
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
    static final class c extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f747t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f748u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Context f749v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ a5.e f750w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ y f751x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Bundle f752y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ l9.q f753z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, a5.e eVar, y yVar, Bundle bundle, l9.q qVar, c9.e eVar2) {
            super(2, eVar2);
            this.f749v = context;
            this.f750w = eVar;
            this.f751x = yVar;
            this.f752y = bundle;
            this.f753z = qVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j5.l lVar, c9.e eVar) {
            return ((c) a(lVar, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j5.l) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            c cVar = new c(this.f749v, this.f750w, this.f751x, this.f752y, this.f753z, eVar);
            cVar.f748u = obj;
            return cVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            int state = this.f747t;
            j5.l delegate;
            boolean continueToCallback;
            if (state == 0) {
                y8.y.b(obj);
                delegate = (j5.l) this.f748u;
                String key = g.m(this.f750w);
                this.f748u = delegate;
                this.f747t = 1;
                Object present = delegate.c(this.f749v, key, this);
                if (present == suspended) {
                    return suspended;
                }
                continueToCallback = ((Boolean) present).booleanValue();
            } else if (state == 1) {
                delegate = (j5.l) this.f748u;
                y8.y.b(obj);
                continueToCallback = ((Boolean) obj).booleanValue();
            } else if (state == 2) {
                delegate = (j5.l) this.f748u;
                y8.y.b(obj);
                continueToCallback = true;
            } else {
                if (state != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                return y8.n0.f23721a;
            }
            if (!continueToCallback) {
                Context context = this.f749v;
                a5.f sessionRequest = new a5.f(this.f751x, this.f750w, this.f752y, null, null, null, false, null, 248, null);
                this.f748u = delegate;
                this.f747t = 2;
                Object created = delegate.a(context, sessionRequest, this);
                if (created == suspended) {
                    return suspended;
                }
            }
            j5.g session = delegate.b(g.m(this.f750w));
            m9.t.c(session, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession");
            a5.f appWidgetSession = (a5.f) session;
            l9.q callback = this.f753z;
            this.f748u = null;
            this.f747t = 3;
            Object callbackResult = callback.l(delegate, appWidgetSession, this);
            if (callbackResult == suspended) {
                return suspended;
            }
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.m implements l9.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f754t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f755u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Bundle f756v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Bundle bundle, c9.e eVar) {
            super(3, eVar);
            this.f756v = bundle;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j5.l lVar, a5.f fVar, c9.e eVar) {
            d dVar = new d(this.f756v, eVar);
            dVar.f755u = fVar;
            return dVar.z(y8.n0.f23721a);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return D((j5.l) obj, (a5.f) obj2, (c9.e) obj3);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f754t;
            if (i10 == 0) {
                y8.y.b(obj);
                a5.f fVar = (a5.f) this.f755u;
                Bundle bundle = this.f756v;
                this.f754t = 1;
                if (fVar.A(bundle, this) == objF) {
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
    static final class e extends e9.m implements l9.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f757t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f758u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f759v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, c9.e eVar) {
            super(3, eVar);
            this.f759v = str;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j5.l lVar, a5.f fVar, c9.e eVar) {
            e eVar2 = new e(this.f759v, eVar);
            eVar2.f758u = fVar;
            return eVar2.z(y8.n0.f23721a);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return D((j5.l) obj, (a5.f) obj2, (c9.e) obj3);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f757t;
            if (i10 == 0) {
                y8.y.b(obj);
                a5.f fVar = (a5.f) this.f758u;
                String str = this.f759v;
                this.f757t = 1;
                if (fVar.x(str, this) == objF) {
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
    static final class f extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f760t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f761u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Context f762v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ a5.e f763w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ y f764x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Bundle f765y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context, a5.e eVar, y yVar, Bundle bundle, c9.e eVar2) {
            super(2, eVar2);
            this.f762v = context;
            this.f763w = eVar;
            this.f764x = yVar;
            this.f765y = bundle;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j5.l lVar, c9.e eVar) {
            return ((f) a(lVar, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j5.l) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            f fVar = new f(this.f762v, this.f763w, this.f764x, this.f765y, eVar);
            fVar.f761u = obj;
            return fVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x006f, code lost:
        
            if (r2.a(r3, r7, r18) == r1) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x008e, code lost:
        
            if (((a5.f) r2).B(r18) == r1) goto L24;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            j5.l lVar;
            Object objC;
            Object objF = d9.b.f();
            int i10 = this.f760t;
            if (i10 == 0) {
                y8.y.b(obj);
                lVar = (j5.l) this.f761u;
                Context context = this.f762v;
                String strM = g.m(this.f763w);
                this.f761u = lVar;
                this.f760t = 1;
                objC = lVar.c(context, strM, this);
                if (objC != objF) {
                }
                return objF;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    y8.y.b(obj);
                    return y8.n0.f23721a;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                return y8.n0.f23721a;
            }
            lVar = (j5.l) this.f761u;
            y8.y.b(obj);
            objC = obj;
            if (((Boolean) objC).booleanValue()) {
                j5.g gVarB = lVar.b(g.m(this.f763w));
                m9.t.c(gVarB, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession");
                this.f761u = null;
                this.f760t = 3;
            } else {
                Context context2 = this.f762v;
                a5.f fVar = new a5.f(this.f764x, this.f763w, this.f765y, null, null, null, false, null, 248, null);
                this.f761u = null;
                this.f760t = 2;
            }
            return objF;
        }
    }

    public y(int i10) {
        this.f733a = i10;
        this.f734b = j5.k.a();
        this.f735c = __NativeAlias_x0_0e8c43.b.f731a;
        this.f736d = k5.d.f13261a;
    }

    private final Object c(j5.i iVar, Context context, a5.e eVar, Bundle bundle, l9.q qVar, c9.e eVar2) {
        Object objB = iVar.b(new c(context, eVar, this, bundle, qVar, null), eVar2);
        return objB == d9.b.f() ? objB : y8.n0.f23721a;
    }

    static /* synthetic */ Object h(y yVar, Context context, y4.n nVar, c9.e eVar) {
        return y8.n0.f23721a;
    }

    public static /* synthetic */ Object l(y yVar, Context context, int i10, String str, Bundle bundle, c9.e eVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: triggerAction");
        }
        if ((i11 & 8) != 0) {
            bundle = null;
        }
        return yVar.k(context, i10, str, bundle, eVar);
    }

    public static /* synthetic */ Object o(y yVar, Context context, int i10, Bundle bundle, c9.e eVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i11 & 4) != 0) {
            bundle = null;
        }
        return yVar.n(context, i10, bundle, eVar);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:54:0x010a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b3, code lost:
    
        if (r2.c(r9, r10, r8, r0) == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e1, code lost:
    
        if (r2.c(r9, r10, r8, r0) == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x011d, code lost:
    
        if (r2.c(r9, r10, r8, r0) == r1) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    @SuppressWarnings("unchecked")
    public final <T extends Throwable> Object a(Context context, int i10, c9.e eVar) throws T {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int label = aVar.f743y;
            if ((label & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f743y = label - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object result = aVar.f741w;
        Object suspended = d9.b.f();
        int state = aVar.f743y;
        y yVar = null;
        Context context2 = null;
        int operationId = 0;
        a5.e event = null;
        if (state == 0) {
            y8.y.b(result);
            event = new a5.e(i10);
            j5.i initializer = this.f734b;
            b deletionCallback = new b(event, null);
            aVar.f737s = this;
            aVar.f738t = context;
            aVar.f739u = event;
            aVar.f740v = i10;
            aVar.f743y = 1;
            if (initializer.b(deletionCallback, aVar) == suspended) {
                return suspended;
            }
            yVar = this;
            context2 = context;
            operationId = i10;
        } else if (state == 1) {
            operationId = aVar.f740v;
            event = (a5.e) aVar.f739u;
            context2 = (Context) aVar.f738t;
            yVar = (y) aVar.f737s;
            y8.y.b(result);
        } else if (state == 2) {
            operationId = aVar.f740v;
            context2 = (Context) aVar.f738t;
            yVar = (y) aVar.f737s;
        } else if (state == 3 || state == 4 || state == 5) {
            y8.y.b(result);
            return y8.n0.f23721a;
        } else if (state == 6) {
            Throwable deferred = (Throwable) aVar.f737s;
            y8.y.b(result);
            throw (T) deferred;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        CancellationException cancellation = null;
        Throwable failure = null;
        if (state == 2) {
            try {
                y8.y.b(result);
            } catch (CancellationException caught) {
                cancellation = caught;
            } catch (Throwable caught) {
                failure = caught;
            }
        } else {
            try {
                aVar.f737s = yVar;
                aVar.f738t = context2;
                aVar.f739u = null;
                aVar.f740v = operationId;
                aVar.f743y = 2;
                if (yVar.g(context2, event, aVar) == suspended) {
                    return suspended;
                }
            } catch (CancellationException caught) {
                cancellation = caught;
            } catch (Throwable caught) {
                failure = caught;
            }
        }

        if (cancellation != null) {
            k5.c cleanup = yVar.e();
            if (cleanup != null) {
                k5.b cleanupCallback = k5.b.f13236a;
                String operation = g.b(operationId);
                aVar.f737s = null;
                aVar.f738t = null;
                aVar.f739u = null;
                aVar.f743y = 4;
                if (cleanupCallback.c(context2, cleanup, operation, aVar) == suspended) {
                    return suspended;
                }
            }
            return y8.n0.f23721a;
        }

        if (failure != null) {
            try {
                Log.e("GlanceAppWidget", "Error in user-provided deletion callback", failure);
            } catch (Throwable loggingFailure) {
                k5.c cleanup = yVar.e();
                if (cleanup == null) {
                    throw (T) loggingFailure;
                }
                k5.b cleanupCallback = k5.b.f13236a;
                String operation = g.b(operationId);
                aVar.f737s = loggingFailure;
                aVar.f738t = null;
                aVar.f739u = null;
                aVar.f743y = 6;
                if (cleanupCallback.c(context2, cleanup, operation, aVar) == suspended) {
                    return suspended;
                }
                throw (T) loggingFailure;
            }
            k5.c cleanup = yVar.e();
            if (cleanup != null) {
                k5.b cleanupCallback = k5.b.f13236a;
                String operation = g.b(operationId);
                aVar.f737s = null;
                aVar.f738t = null;
                aVar.f739u = null;
                aVar.f743y = 5;
                if (cleanupCallback.c(context2, cleanup, operation, aVar) == suspended) {
                    return suspended;
                }
            }
            return y8.n0.f23721a;
        }

        k5.c cleanup = yVar.e();
        if (cleanup != null) {
            k5.b cleanupCallback = k5.b.f13236a;
            String operation = g.b(operationId);
            aVar.f737s = null;
            aVar.f738t = null;
            aVar.f743y = 3;
            if (cleanupCallback.c(context2, cleanup, operation, aVar) == suspended) {
                return suspended;
            }
        }
        return y8.n0.f23721a;
    }

    public int b() {
        return this.f733a;
    }

    public abstract __NativeAlias_x0_0e8c43 d();

    public abstract k5.c e();

    public void f(Context context, y4.n nVar, int i10, Throwable th) throws Throwable {
        if (b() == 0) {
            throw th;
        }
        AppWidgetManager.getInstance(context).updateAppWidget(i10, new RemoteViews(context.getPackageName(), b()));
    }

    public Object g(Context context, y4.n nVar, c9.e eVar) {
        return h(this, context, nVar, eVar);
    }

    public abstract Object i(Context context, y4.n nVar, c9.e eVar);

    public final Object j(Context context, int i10, Bundle bundle, c9.e eVar) {
        if (d() instanceof __NativeAlias_x0_0e8c43.b) {
            return y8.n0.f23721a;
        }
        if (Build.VERSION.SDK_INT > 31) {
            d();
        }
        Object objC = c(this.f734b, context, new a5.e(i10), bundle, new d(bundle, null), eVar);
        return objC == d9.b.f() ? objC : y8.n0.f23721a;
    }

    public final Object k(Context context, int i10, String str, Bundle bundle, c9.e eVar) {
        Object objC = c(this.f734b, context, new a5.e(i10), bundle, new e(str, null), eVar);
        return objC == d9.b.f() ? objC : y8.n0.f23721a;
    }

    public final Object m(Context context, y4.n nVar, c9.e eVar) {
        if (!(nVar instanceof a5.e) || !g.j((a5.e) nVar)) {
            throw new IllegalArgumentException("Invalid Glance ID");
        }
        Object objO = o(this, context, ((a5.e) nVar).a(), null, eVar, 4, null);
        return objO == d9.b.f() ? objO : y8.n0.f23721a;
    }

    public final Object n(Context context, int i10, Bundle bundle, c9.e eVar) {
        a1.f100a.a();
        Object objB = this.f734b.b(new f(context, new a5.e(i10), this, bundle, null), eVar);
        return objB == d9.b.f() ? objB : y8.n0.f23721a;
    }

    public /* synthetic */ y(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? o0.f505l3 : i10);
    }
}
