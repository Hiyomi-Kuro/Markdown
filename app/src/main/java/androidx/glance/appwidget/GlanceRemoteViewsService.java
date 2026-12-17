package androidx.glance.appwidget;

import a5.b0;
import a5.f;
import a5.g;
import a5.o0;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import c9.e;
import e9.d;
import e9.m;
import j5.i;
import j5.l;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.IntCompanionObject;
import l9.p;
import m9.k;
import m9.t;
import oc.j;
import oc.j0;
import oc.q1;
import qc.n;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Landroidx/glance/appwidget/GlanceRemoteViewsService;", "Landroid/widget/RemoteViewsService;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "onGetViewFactory", "(Landroid/content/Intent;)Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "p", "a", "b", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class GlanceRemoteViewsService extends RemoteViewsService {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final androidx.glance.appwidget.b f4631q = new androidx.glance.appwidget.b();

    /* JADX INFO: renamed from: androidx.glance.appwidget.GlanceRemoteViewsService$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final a c(int i10, int i11, String str) {
            a aVarA;
            synchronized (GlanceRemoteViewsService.f4631q) {
                aVarA = GlanceRemoteViewsService.f4631q.a(i10, i11, str);
            }
            return aVarA;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(int i10, int i11, String str) {
            synchronized (GlanceRemoteViewsService.f4631q) {
                GlanceRemoteViewsService.f4631q.c(i10, i11, str);
                n0 n0Var = n0.f23721a;
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements RemoteViewsService.RemoteViewsFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f4632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f4634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f4635d;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends m implements p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f4636t;

            final b u;

            a(b bVar, e eVar) {
                super(2, eVar);
                this.u = bVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(j0 j0Var, e eVar) {
                return ((a) a(j0Var, eVar)).z(n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((j0) codexArg1, (e) codexArg2);
            }

            @Override // e9.a
            public final e a(Object obj, e eVar) {
                return new a(this.u, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f4636t;
                try {
                    if (i10 == 0) {
                        y.b(obj);
                        a5.e eVar = new a5.e(this.u.f4633b);
                        b bVar = this.u;
                        this.f4636t = 1;
                        if (bVar.h(eVar, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        y.b(obj);
                    }
                    return n0.f23721a;
                } catch (n e10) {
                    return e9.b.c(Log.e("GlanceRemoteViewService", "Error when trying to start session for list items", e10));
                }
            }
        }

        /* JADX INFO: renamed from: androidx.glance.appwidget.GlanceRemoteViewsService$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0068b extends d {

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f4638s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            /* synthetic */ Object f4639t;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int f4641v;

            final b u;

            C0068b(b bVar, e eVar) {
                super(eVar);
                this.u = bVar;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f4639t = obj;
                this.f4641v |= IntCompanionObject.MIN_VALUE;
                return this.u.h(null, this);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class c extends m implements p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f4642t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private /* synthetic */ Object f4643u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ a5.e f4645w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ a5.y f4646x;

            final b v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(b bVar, a5.e eVar, a5.y yVar, e eVar2) {
                super(2, eVar2);
                this.v = bVar;
                this.f4645w = eVar;
                this.f4646x = yVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(l lVar, e eVar) {
                return ((c) a(lVar, eVar)).z(n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((l) codexArg1, (e) codexArg2);
            }

            @Override // e9.a
            public final e a(Object obj, e eVar) {
                c cVar = new c(this.v, this.f4645w, this.f4646x, eVar);
                cVar.f4643u = obj;
                return cVar;
            }

            /* JADX WARN: Code duplicated, block: B:25:0x0099 A[RETURN] */
            @Override // e9.a
            public final Object z(Object obj) {
                Object suspended = d9.b.f();
                l manager;
                Object exists;
                switch (f4642t) {
                    case 0:
                        y.b(obj);
                        manager = (l) f4643u;
                        f4642t = 1;
                        exists = manager.c(v.f4632a, g.m(f4645w), this);
                        if (exists == suspended) return suspended;
                        break;
                    case 1:
                        manager = (l) f4643u;
                        y.b(obj);
                        exists = obj;
                        break;
                    case 2:
                        manager = (l) f4643u;
                        y.b(obj);
                        return finishSession(manager, suspended);
                    case 3:
                        y.b(obj);
                        return obj;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((Boolean) exists).booleanValue()) return null;
                Context context = v.f4632a;
                f session = new f(f4646x, f4645w, null, null, null, null, false, null, 252, null);
                f4643u = manager;
                f4642t = 2;
                if (manager.a(context, session, this) == suspended) return suspended;
                return finishSession(manager, suspended);
            }

            private Object finishSession(l manager, Object suspended) {
                j5.g session = manager.b(g.m(f4645w));
                t.c(session, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession");
                f4643u = null;
                f4642t = 3;
                Object result = ((f) session).C(this);
                return result == suspended ? suspended : result;
            }
        }

        public b(Context context, int i10, int i11, String str) {
            this.f4632a = context;
            this.f4633b = i10;
            this.f4634c = i11;
            this.f4635d = str;
        }

        private final a5.y d() throws ReflectiveOperationException {
            AppWidgetProviderInfo info = AppWidgetManager.getInstance(f4632a).getAppWidgetInfo(f4633b);
            ComponentName component = info == null ? null : info.provider;
            String name = component == null ? null : component.getClassName();
            if (name == null) return null;
            Object receiver = Class.forName(name).getDeclaredConstructor().newInstance();
            t.c(receiver, "null cannot be cast to non-null type androidx.glance.appwidget.GlanceAppWidgetReceiver");
            return ((b0) receiver).c();
        }

        @SuppressWarnings("unchecked")
        private static <T extends Throwable, R> R rethrow(Throwable failure) throws T {
            throw (T) failure;
        }

        private final androidx.glance.appwidget.a f() {
            return GlanceRemoteViewsService.INSTANCE.c(this.f4633b, this.f4634c, this.f4635d);
        }

        private final void g() {
            j.b(null, new a(this, null), 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:30:0x0072  */
        /* JADX WARN: Code duplicated, block: B:34:0x0080  */
        /* JADX WARN: Code duplicated, block: B:36:0x0083  */
        /* JADX WARN: Code duplicated, block: B:41:0x0091  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
        
            if (r10 == r1) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x008b, code lost:
        
            if (r10.X(r0) == r1) goto L38;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object h(a5.e widgetId, e continuation) {
            C0068b state;
            if (continuation instanceof C0068b && ((((C0068b) continuation).f4641v & IntCompanionObject.MIN_VALUE) != 0)) {
                state = (C0068b) continuation;
                state.f4641v -= IntCompanionObject.MIN_VALUE;
            } else {
                state = new C0068b(this, continuation);
            }
            Object result = state.f4639t;
            Object suspended = d9.b.f();
            b owner = this;
            q1 job;
            switch (state.f4641v) {
                case 0: {
                    y.b(result);
                    a5.y widget;
                    try {
                        widget = d();
                    } catch (ReflectiveOperationException failure) {
                        return b.<RuntimeException, Object>rethrow(failure);
                    }
                    if (widget == null) break;
                    i manager = j5.k.a();
                    c action = new c(this, widgetId, widget, null);
                    state.f4638s = this;
                    state.f4641v = 1;
                    result = manager.b(action, state);
                    if (result == suspended) return suspended;
                    job = (q1) result;
                    if (job != null) return n0.f23721a;
                    break;
                }
                case 1:
                    owner = (b) state.f4638s;
                    y.b(result);
                    job = (q1) result;
                    if (job != null) return n0.f23721a;
                    break;
                case 2:
                    y.b(result);
                    return finishJob((q1) result, state, suspended);
                case 3:
                    y.b(result);
                    return n0.f23721a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f session = UnmanagedSessionReceiver.INSTANCE.a(owner.f4633b);
            if (session == null) return n0.f23721a;
            state.f4638s = null;
            state.f4641v = 2;
            result = session.C(state);
            if (result == suspended) return suspended;
            return finishJob((q1) result, state, suspended);
        }

        private Object finishJob(q1 job, C0068b state, Object suspended) {
            if (job == null) return n0.f23721a;
            state.f4638s = null;
            state.f4641v = 3;
            Object result = job.X(state);
            return result == suspended ? suspended : n0.f23721a;
        }

        public Void e() {
            return null;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public int getCount() {
            return f().b();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public long getItemId(int i10) {
            try {
                return f().c(i10);
            } catch (ArrayIndexOutOfBoundsException unused) {
                return -1L;
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public /* bridge */ /* synthetic */ RemoteViews getLoadingView() {
            e();
            return null;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public RemoteViews getViewAt(int i10) {
            try {
                return f().d(i10);
            } catch (ArrayIndexOutOfBoundsException unused) {
                return new RemoteViews(this.f4632a.getPackageName(), o0.S4);
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public int getViewTypeCount() {
            return f().e();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public boolean hasStableIds() {
            return f().f();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public void onCreate() {
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public void onDataSetChanged() {
            g();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public void onDestroy() {
            GlanceRemoteViewsService.INSTANCE.d(this.f4633b, this.f4634c, this.f4635d);
        }
    }

    @Override // android.widget.RemoteViewsService
    public RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        int intExtra = intent.getIntExtra("appWidgetId", -1);
        if (intExtra == -1) {
            throw new IllegalStateException("No app widget id was present in the intent");
        }
        int intExtra2 = intent.getIntExtra("androidx.glance.widget.extra.view_id", -1);
        if (intExtra2 == -1) {
            throw new IllegalStateException("No view id was present in the intent");
        }
        String stringExtra = intent.getStringExtra("androidx.glance.widget.extra.size_info");
        if (stringExtra == null || stringExtra.length() == 0) {
            throw new IllegalStateException("No size info was present in the intent");
        }
        return new b(this, intExtra, intExtra2, stringExtra);
    }
}
