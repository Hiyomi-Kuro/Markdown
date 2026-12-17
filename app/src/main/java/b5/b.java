package b5;

import a5.c1;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.StrictMode;
import androidx.glance.appwidget.action.ActionTrampolineActivity;
import androidx.glance.appwidget.action.InvisibleActionTrampolineActivity;
import f3.l;
import m9.v;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f6232q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Activity f6233r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Intent f6234s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Bundle f6235t;

        /* JADX INFO: renamed from: b5.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public /* synthetic */ class C0102a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f6236a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.ACTIVITY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.BROADCAST.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[c.CALLBACK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[c.SERVICE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[c.FOREGROUND_SERVICE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f6236a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Activity activity, Intent intent, Bundle bundle) {
            super(0);
            this.f6232q = str;
            this.f6233r = activity;
            this.f6234s = intent;
            this.f6235t = bundle;
        }

        public final void a() {
            int i10 = C0102a.f6236a[c.valueOf(this.f6232q).ordinal()];
            if (i10 == 1) {
                this.f6233r.startActivity(this.f6234s, this.f6235t);
                return;
            }
            if (i10 == 2 || i10 == 3) {
                this.f6233r.sendBroadcast(this.f6234s);
                return;
            }
            if (i10 == 4) {
                this.f6233r.startService(this.f6234s);
            } else {
                if (i10 != 5) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    e.f6244a.a(this.f6233r, this.f6234s);
                } else {
                    this.f6233r.startService(this.f6234s);
                }
            }
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return n0.f23721a;
        }
    }

    public static final void a(l9.a aVar) {
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(Build.VERSION.SDK_INT >= 31 ? h.f6248a.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build() : new StrictMode.VmPolicy.Builder().build());
        aVar.b();
        StrictMode.setVmPolicy(vmPolicy);
    }

    public static final Intent b(Intent intent, c1 c1Var, int i10, c cVar, Bundle bundle) {
        Intent intent2 = new Intent(c1Var.j(), (Class<?>) (cVar == c.ACTIVITY ? ActionTrampolineActivity.class : InvisibleActionTrampolineActivity.class));
        intent2.setData(e(c1Var, i10, cVar, null, 8, null));
        intent2.putExtra("ACTION_TYPE", cVar.name());
        intent2.putExtra("ACTION_INTENT", intent);
        if (bundle != null) {
            intent2.putExtra("ACTIVITY_OPTIONS", bundle);
        }
        return intent2;
    }

    public static /* synthetic */ Intent c(Intent intent, c1 c1Var, int i10, c cVar, Bundle bundle, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            bundle = null;
        }
        return b(intent, c1Var, i10, cVar, bundle);
    }

    public static final Uri d(c1 c1Var, int i10, c cVar, String str) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("glance-action");
        builder.path(cVar.name());
        builder.appendQueryParameter("appWidgetId", String.valueOf(c1Var.i()));
        builder.appendQueryParameter("viewId", String.valueOf(i10));
        builder.appendQueryParameter("viewSize", l.j(c1Var.n()));
        builder.appendQueryParameter("extraData", str);
        if (c1Var.q()) {
            builder.appendQueryParameter("lazyCollection", String.valueOf(c1Var.m()));
            builder.appendQueryParameter("lazeViewItem", String.valueOf(c1Var.l()));
        }
        return builder.build();
    }

    public static /* synthetic */ Uri e(c1 c1Var, int i10, c cVar, String str, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str = "";
        }
        return d(c1Var, i10, cVar, str);
    }

    public static final void f(Activity activity, Intent intent) {
        Parcelable parcelableExtra = intent.getParcelableExtra("ACTION_INTENT");
        if (parcelableExtra == null) {
            throw new IllegalArgumentException("List adapter activity trampoline invoked without specifying target intent.");
        }
        Intent intent2 = (Intent) parcelableExtra;
        if (intent.hasExtra("android.widget.extra.CHECKED")) {
            intent2.putExtra("android.widget.extra.CHECKED", intent.getBooleanExtra("android.widget.extra.CHECKED", false));
        }
        String stringExtra = intent.getStringExtra("ACTION_TYPE");
        if (stringExtra == null) {
            throw new IllegalArgumentException("List adapter activity trampoline invoked without trampoline type");
        }
        a(new a(stringExtra, activity, intent2, intent.getBundleExtra("ACTIVITY_OPTIONS")));
        activity.finish();
    }
}
