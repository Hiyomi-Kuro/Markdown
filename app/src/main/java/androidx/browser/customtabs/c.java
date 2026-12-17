package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import b.a.AbstractBinderC0096a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b.b f2007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ComponentName f2008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f2009c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends AbstractBinderC0096a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f2010a = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.browser.customtabs.__NativeAlias_b_cfbfe5 f2011b;

        /* JADX INFO: renamed from: androidx.browser.customtabs.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class RunnableC0025a implements Runnable {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ int f2013p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Bundle f2014q;

            RunnableC0025a(int i10, Bundle bundle) {
                this.f2013p = i10;
                this.f2014q = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f2011b.e(this.f2013p, this.f2014q);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class b implements Runnable {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ String f2016p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Bundle f2017q;

            b(String str, Bundle bundle) {
                this.f2016p = str;
                this.f2017q = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f2011b.a(this.f2016p, this.f2017q);
            }
        }

        /* JADX INFO: renamed from: androidx.browser.customtabs.c$a$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class RunnableC0026c implements Runnable {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ Bundle f2019p;

            RunnableC0026c(Bundle bundle) {
                this.f2019p = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f2011b.d(this.f2019p);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class d implements Runnable {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ String f2021p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Bundle f2022q;

            d(String str, Bundle bundle) {
                this.f2021p = str;
                this.f2022q = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f2011b.f(this.f2021p, this.f2022q);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class e implements Runnable {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ int f2024p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Uri f2025q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ boolean f2026r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ Bundle f2027s;

            e(int i10, Uri uri, boolean z10, Bundle bundle) {
                this.f2024p = i10;
                this.f2025q = uri;
                this.f2026r = z10;
                this.f2027s = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f2011b.g(this.f2024p, this.f2025q, this.f2026r, this.f2027s);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class f implements Runnable {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ int f2029p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ int f2030q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Bundle f2031r;

            f(int i10, int i11, Bundle bundle) {
                this.f2029p = i10;
                this.f2030q = i11;
                this.f2031r = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f2011b.c(this.f2029p, this.f2030q, this.f2031r);
            }
        }

        a(androidx.browser.customtabs.__NativeAlias_b_cfbfe5 bVar) {
            this.f2011b = bVar;
        }


        public Bundle c(String str, Bundle bundle) {
            androidx.browser.customtabs.__NativeAlias_b_cfbfe5 bVar = this.f2011b;
            if (bVar == null) {
                return null;
            }
            return bVar.b(str, bundle);
        }


        public void f(int i10, int i11, Bundle bundle) {
            if (this.f2011b == null) {
                return;
            }
            this.f2010a.post(new f(i10, i11, bundle));
        }


        public void g(String str, Bundle bundle) {
            if (this.f2011b == null) {
                return;
            }
            this.f2010a.post(new b(str, bundle));
        }


        public void j(int i10, Bundle bundle) {
            if (this.f2011b == null) {
                return;
            }
            this.f2010a.post(new RunnableC0025a(i10, bundle));
        }


        public void l(String str, Bundle bundle) {
            if (this.f2011b == null) {
                return;
            }
            this.f2010a.post(new d(str, bundle));
        }


        public void n(Bundle bundle) {
            if (this.f2011b == null) {
                return;
            }
            this.f2010a.post(new RunnableC0026c(bundle));
        }


        public void o(int i10, Uri uri, boolean z10, Bundle bundle) {
            if (this.f2011b == null) {
                return;
            }
            this.f2010a.post(new e(i10, uri, z10, bundle));
        }
    }

    c(b.b bVar, ComponentName componentName, Context context) {
        this.f2007a = bVar;
        this.f2008b = componentName;
        this.f2009c = context;
    }

    public static boolean a(Context context, String str, e eVar) {
        eVar.b(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, eVar, 33);
    }

    private AbstractBinderC0096a b(__NativeAlias_b_cfbfe5 bVar) {
        return new a(bVar);
    }

    public static String c(Context context, List list) {
        return d(context, list, false);
    }

    public static String d(Context context, List list, boolean z10) {
        ResolveInfo resolveInfoResolveActivity;
        PackageManager packageManager = context.getPackageManager();
        List<String> arrayList = list == null ? new ArrayList() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (!z10 && (resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    private f f(__NativeAlias_b_cfbfe5 bVar, PendingIntent pendingIntent) {
        boolean zE;
        AbstractBinderC0096a abstractBinderC0096aB = b(bVar);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                zE = this.f2007a.i(abstractBinderC0096aB, bundle);
            } else {
                zE = this.f2007a.e(abstractBinderC0096aB);
            }
            if (zE) {
                return new f(this.f2007a, abstractBinderC0096aB, this.f2008b, pendingIntent);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    public f e(__NativeAlias_b_cfbfe5 bVar) {
        return f(bVar, null);
    }

    public boolean g(long j10) {
        try {
            return this.f2007a.d(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
