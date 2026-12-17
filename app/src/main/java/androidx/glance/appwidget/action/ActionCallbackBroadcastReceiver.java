package androidx.glance.appwidget.action;

import a5.r;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import b5.i;
import c9.e;
import e9.m;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import l9.p;
import oc.j0;
import y8.n0;
import y8.y;
import z4.d;
import z4.g;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroidx/glance/appwidget/action/ActionCallbackBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Ly8/n0;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ActionCallbackBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f4662t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Intent f4663u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Context f4664v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Intent intent, Context context, e eVar) {
            super(2, eVar);
            this.f4663u = intent;
            this.f4664v = context;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, e eVar) {
            return ((b) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (e) codexArg2);
        }

        @Override // e9.a
        public final e a(Object obj, e eVar) {
            return new b(this.f4663u, this.f4664v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f4662t;
            try {
                if (i10 == 0) {
                    y.b(obj);
                    Bundle extras = this.f4663u.getExtras();
                    if (extras == null) {
                        throw new IllegalArgumentException("The intent must have action parameters extras.");
                    }
                    Bundle bundle = extras.getBundle("ActionCallbackBroadcastReceiver:parameters");
                    if (bundle == null) {
                        throw new IllegalArgumentException("The intent must contain a parameters bundle using extra: ActionCallbackBroadcastReceiver:parameters");
                    }
                    g gVarB = z4.e.b(new d.b[0]);
                    for (String str : bundle.keySet()) {
                        gVarB.d(new d.a(str), bundle.get(str));
                    }
                    if (extras.containsKey("android.widget.extra.CHECKED")) {
                        gVarB.d(i.a(), e9.b.a(extras.getBoolean("android.widget.extra.CHECKED")));
                    }
                    String string = extras.getString("ActionCallbackBroadcastReceiver:callbackClass");
                    if (string == null) {
                        throw new IllegalArgumentException("The intent must contain a work class name string using extra: ActionCallbackBroadcastReceiver:callbackClass");
                    }
                    if (!this.f4663u.hasExtra("ActionCallbackBroadcastReceiver:appWidgetId")) {
                        throw new IllegalArgumentException("To update the widget, the intent must contain the AppWidgetId integer using extra: ActionCallbackBroadcastReceiver:appWidgetId");
                    }
                    a5.e eVar = new a5.e(extras.getInt("ActionCallbackBroadcastReceiver:appWidgetId"));
                    androidx.glance.appwidget.action.b.a aVar = androidx.glance.appwidget.action.b.f4667a;
                    Context context = this.f4664v;
                    this.f4662t = 1;
                    if (aVar.a(context, string, eVar, gVarB, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y.b(obj);
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Throwable th) {
                a5.g.k(th);
            }
            return n0.f23721a;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        r.b(this, null, new b(intent, context, null), 1, null);
    }
}
