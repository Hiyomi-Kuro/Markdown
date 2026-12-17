package a5;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0 extends AppWidgetProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f104b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f105c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c9.i f106a = oc.x0.a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {
        final b0 f109v;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f107t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f108u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Context f110w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f111x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Bundle f112y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(b0 b0Var, Context context, int i10, Bundle bundle, c9.e eVar) {
            super(2, eVar);
            this.f109v = b0Var;
            this.f110w = context;
            this.f111x = i10;
            this.f112y = bundle;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((b) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.f109v, this.f110w, this.f111x, this.f112y, eVar);
            bVar.f108u = obj;
            return bVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f107t;
            if (i10 == 0) {
                y8.y.b(obj);
                this.f109v.d((oc.j0) this.f108u, this.f110w);
                y yVarC = this.f109v.c();
                Context context = this.f110w;
                int i11 = this.f111x;
                Bundle bundle = this.f112y;
                this.f107t = 1;
                if (yVarC.j(context, i11, bundle, this) == objF) {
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

        @Override
        public Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.m implements l9.p {
        final b0 f119z;

        final /* synthetic */ Context A;
        final /* synthetic */ int[] B;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f113t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f114u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f115v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f116w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f117x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private /* synthetic */ Object f118y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b0 b0Var, Context context, int[] iArr, c9.e eVar) {
            super(2, eVar);
            this.f119z = b0Var;
            this.A = context;
            this.B = iArr;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((c) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            c cVar = new c(this.f119z, this.A, this.B, eVar);
            cVar.f118y = obj;
            return cVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object coroutineSuspended = d9.b.f();
            int state = this.f117x;
            int index;
            int length;
            b0 receiver;
            Context context;
            int[] widgetIds;
            if (state == 0) {
                y8.y.b(obj);
                oc.j0 coroutineContext = (oc.j0) this.f118y;
                receiver = this.f119z;
                context = this.A;
                receiver.d(coroutineContext, context);
                widgetIds = this.B;
                length = widgetIds.length;
                index = 0;
            } else if (state == 1) {
                length = this.f116w;
                index = this.f115v;
                context = (Context) this.f114u;
                receiver = (b0) this.f113t;
                widgetIds = (int[]) this.f118y;
                y8.y.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            while (index < length) {
                int appWidgetId = widgetIds[index];
                y widget = receiver.c();
                this.f118y = widgetIds;
                this.f113t = receiver;
                this.f114u = context;
                this.f115v = index;
                this.f116w = length;
                this.f117x = 1;
                Object result;
                try {
                    result = widget.a(context, appWidgetId, this);
                } catch (Throwable throwable) {
                    c.<RuntimeException>sneakyThrow(throwable);
                    throw new AssertionError("unreachable");
                }
                if (result == coroutineSuspended) {
                    return coroutineSuspended;
                }
                index++;
            }
            return y8.n0.f23721a;
        }

        @Override
        public Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }
        @SuppressWarnings("unchecked")
        private static <T extends Throwable> void sneakyThrow(Throwable throwable) throws T {
            throw (T) throwable;
        }

    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.m implements l9.p {
        final b0 f122v;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f120t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f121u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Context f123w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f124x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ String f125y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(b0 b0Var, Context context, int i10, String str, c9.e eVar) {
            super(2, eVar);
            this.f122v = b0Var;
            this.f123w = context;
            this.f124x = i10;
            this.f125y = str;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((d) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            d dVar = new d(this.f122v, this.f123w, this.f124x, this.f125y, eVar);
            dVar.f121u = obj;
            return dVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f120t;
            if (i10 == 0) {
                y8.y.b(obj);
                this.f122v.d((oc.j0) this.f121u, this.f123w);
                y yVarC = this.f122v.c();
                Context context = this.f123w;
                int i11 = this.f124x;
                String str = this.f125y;
                this.f120t = 1;
                if (y.l(yVarC, context, i11, str, null, this, 8, null) == objF) {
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

        @Override
        public Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.m implements l9.p {
        final b0 f128v;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f126t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f127u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Context f129w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int[] f130x;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f131t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ b0 f132u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ Context f133v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ int f134w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b0 b0Var, Context context, int i10, c9.e eVar) {
                super(2, eVar);
                this.f132u = b0Var;
                this.f133v = context;
                this.f134w = i10;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(oc.j0 j0Var, c9.e eVar) {
                return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new a(this.f132u, this.f133v, this.f134w, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f131t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    y yVarC = this.f132u.c();
                    Context context = this.f133v;
                    int i11 = this.f134w;
                    this.f131t = 1;
                    if (y.o(yVarC, context, i11, null, this, 4, null) == objF) {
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

            @Override
            public Object u(Object obj, Object obj2) {
                return D((oc.j0) obj, (c9.e) obj2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(b0 b0Var, Context context, int[] iArr, c9.e eVar) {
            super(2, eVar);
            this.f128v = b0Var;
            this.f129w = context;
            this.f130x = iArr;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((e) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            e eVar2 = new e(this.f128v, this.f129w, this.f130x, eVar);
            eVar2.f127u = obj;
            return eVar2;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f126t;
            if (i10 == 0) {
                y8.y.b(obj);
                oc.j0 j0Var = (oc.j0) this.f127u;
                this.f128v.d(j0Var, this.f129w);
                int[] iArr = this.f130x;
                b0 b0Var = this.f128v;
                Context context = this.f129w;
                ArrayList arrayList = new ArrayList(iArr.length);
                for (int i11 : iArr) {
                    arrayList.add(oc.k.b(j0Var, null, null, new a(b0Var, context, i11, null), 3, null));
                }
                this.f126t = 1;
                if (oc.f.a(arrayList, this) == objF) {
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

        @Override
        public Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f135t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Context f136u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ b0 f137v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context, b0 b0Var, c9.e eVar) {
            super(2, eVar);
            this.f136u = context;
            this.f137v = b0Var;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((f) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new f(this.f136u, this.f137v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f135t;
            try {
                if (i10 == 0) {
                    y8.y.b(obj);
                    Context context = this.f136u;
                    b0 b0Var = this.f137v;
                    a0 a0Var = new a0(context);
                    y yVarC = b0Var.c();
                    this.f135t = 1;
                    if (a0Var.i(b0Var, yVarC, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
            } catch (CancellationException unused) {
            } catch (Throwable th) {
                g.k(th);
            }
            return y8.n0.f23721a;
        }

        @Override
        public Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(oc.j0 j0Var, Context context) {
        oc.k.d(j0Var, null, null, new f(context, this, null), 3, null);
    }

    public c9.i b() {
        return this.f106a;
    }

    public abstract y c();

    @Override // android.appwidget.AppWidgetProvider
    public void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i10, Bundle bundle) {
        r.a(this, b(), new b(this, context, i10, bundle, null));
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDeleted(Context context, int[] iArr) {
        r.a(this, b(), new c(this, context, iArr, null));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008c A[Catch: all -> 0x0049, CancellationException -> 0x00b6, TryCatch #3 {CancellationException -> 0x00b6, all -> 0x0049, blocks: (B:21:0x0042, B:28:0x0052, B:29:0x005a, B:30:0x005b, B:31:0x0063, B:32:0x0064, B:48:0x00af, B:38:0x007a, B:40:0x008c, B:42:0x0097, B:44:0x00a3, B:43:0x009f, B:46:0x00a7, B:47:0x00ae, B:35:0x006f), top: B:55:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0097 A[Catch: all -> 0x0049, CancellationException -> 0x00b6, TryCatch #3 {CancellationException -> 0x00b6, all -> 0x0049, blocks: (B:21:0x0042, B:28:0x0052, B:29:0x005a, B:30:0x005b, B:31:0x0063, B:32:0x0064, B:48:0x00af, B:38:0x007a, B:40:0x008c, B:42:0x0097, B:44:0x00a3, B:43:0x009f, B:46:0x00a7, B:47:0x00ae, B:35:0x006f), top: B:55:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x009f A[Catch: all -> 0x0049, CancellationException -> 0x00b6, TryCatch #3 {CancellationException -> 0x00b6, all -> 0x0049, blocks: (B:21:0x0042, B:28:0x0052, B:29:0x005a, B:30:0x005b, B:31:0x0063, B:32:0x0064, B:48:0x00af, B:38:0x007a, B:40:0x008c, B:42:0x0097, B:44:0x00a3, B:43:0x009f, B:46:0x00a7, B:47:0x00ae, B:35:0x006f), top: B:55:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7 A[Catch: all -> 0x0049, CancellationException -> 0x00b6, TryCatch #3 {CancellationException -> 0x00b6, all -> 0x0049, blocks: (B:21:0x0042, B:28:0x0052, B:29:0x005a, B:30:0x005b, B:31:0x0063, B:32:0x0064, B:48:0x00af, B:38:0x007a, B:40:0x008c, B:42:0x0097, B:44:0x00a3, B:43:0x009f, B:46:0x00a7, B:47:0x00ae, B:35:0x006f), top: B:55:0x0006 }] */
    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Context context2;
        AppWidgetManager appWidgetManager;
        String packageName;
        String canonicalName;
        ComponentName componentName;
        int[] appWidgetIds;
        try {
            String action = intent.getAction();
            try {
                if (action == null) {
                    context2 = context;
                } else {
                    int iHashCode = action.hashCode();
                    if (iHashCode == -19011148) {
                        context2 = context;
                        if (!action.equals("android.intent.action.LOCALE_CHANGED")) {
                        }
                        appWidgetManager = AppWidgetManager.getInstance(context2);
                        packageName = context2.getPackageName();
                        canonicalName = getClass().getCanonicalName();
                        if (canonicalName != null) {
                            throw new IllegalStateException("no canonical name");
                        }
                        componentName = new ComponentName(packageName, canonicalName);
                        if (intent.hasExtra("appWidgetIds")) {
                            appWidgetIds = intent.getIntArrayExtra("appWidgetIds");
                            m9.t.b(appWidgetIds);
                        } else {
                            appWidgetIds = appWidgetManager.getAppWidgetIds(componentName);
                        }
                        onUpdate(context2, appWidgetManager, appWidgetIds);
                        return;
                    }
                    if (iHashCode == 649033583) {
                        context2 = context;
                        if (!action.equals("androidx.glance.appwidget.action.DEBUG_UPDATE")) {
                        }
                        appWidgetManager = AppWidgetManager.getInstance(context2);
                        packageName = context2.getPackageName();
                        canonicalName = getClass().getCanonicalName();
                        if (canonicalName != null) {
                            throw new IllegalStateException("no canonical name");
                        }
                        componentName = new ComponentName(packageName, canonicalName);
                        if (intent.hasExtra("appWidgetIds")) {
                            appWidgetIds = intent.getIntArrayExtra("appWidgetIds");
                            m9.t.b(appWidgetIds);
                        } else {
                            appWidgetIds = appWidgetManager.getAppWidgetIds(componentName);
                        }
                        onUpdate(context2, appWidgetManager, appWidgetIds);
                        return;
                    }
                    if (iHashCode == 1989767543 && action.equals("ACTION_TRIGGER_LAMBDA")) {
                        String stringExtra = intent.getStringExtra("EXTRA_ACTION_KEY");
                        if (stringExtra == null) {
                            throw new IllegalStateException("Intent is missing ActionKey extra");
                        }
                        int intExtra = intent.getIntExtra("EXTRA_APPWIDGET_ID", -1);
                        if (intExtra == -1) {
                            throw new IllegalStateException("Intent is missing AppWidgetId extra");
                        }
                        r.a(this, b(), new d(this, context, intExtra, stringExtra, null));
                        return;
                    }
                    context2 = context;
                }
                super.onReceive(context2, intent);
            } catch (CancellationException unused) {
            } catch (Throwable th) {
                g.k(th);
            }
        } catch (CancellationException unused2) {
        } catch (Throwable th2) {
            g.k(th2);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        if (Build.VERSION.SDK_INT < 23) {
            Log.w("GlanceAppWidgetReceiver", "Using Glance in devices with API<23 is untested and might behave unexpectedly.");
        }
        r.a(this, b(), new e(this, context, iArr, null));
    }
}
