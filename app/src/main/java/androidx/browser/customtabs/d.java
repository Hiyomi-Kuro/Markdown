package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f2033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f2034b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a {
        static String a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ArrayList f2037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Bundle f2038d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList f2039e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SparseArray f2040f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f2041g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Intent f2035a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.browser.customtabs.a.C0024a f2036b = new androidx.browser.customtabs.a.C0024a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f2042h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f2043i = true;

        public b(f fVar) {
            if (fVar != null) {
                d(fVar);
            }
        }

        private void b() {
            String strA = a.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            Bundle bundleExtra = this.f2035a.hasExtra("com.android.browser.headers") ? this.f2035a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", strA);
            this.f2035a.putExtra("com.android.browser.headers", bundleExtra);
        }

        private void e(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            q3.f.a(bundle, "android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f2035a.putExtras(bundle);
        }

        public d a() {
            if (!this.f2035a.hasExtra("android.support.customtabs.extra.SESSION")) {
                e(null, null);
            }
            ArrayList<? extends Parcelable> arrayList = this.f2037c;
            if (arrayList != null) {
                this.f2035a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = this.f2039e;
            if (arrayList2 != null) {
                this.f2035a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f2035a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f2043i);
            this.f2035a.putExtras(this.f2036b.a().a());
            Bundle bundle = this.f2041g;
            if (bundle != null) {
                this.f2035a.putExtras(bundle);
            }
            if (this.f2040f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f2040f);
                this.f2035a.putExtras(bundle2);
            }
            this.f2035a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f2042h);
            if (Build.VERSION.SDK_INT >= 24) {
                b();
            }
            return new d(this.f2035a, this.f2038d);
        }

        public d.b c(androidx.browser.customtabs.a aVar) {
            this.f2041g = aVar.a();
            return this;
        }

        public d.b d(f fVar) {
            this.f2035a.setPackage(fVar.b().getPackageName());
            e(fVar.a(), fVar.c());
            return this;
        }

        public d.b f(int i10) {
            if (i10 < 0 || i10 > 2) {
                throw new IllegalArgumentException("Invalid value for the shareState argument");
            }
            this.f2042h = i10;
            if (i10 == 1) {
                this.f2035a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
                return this;
            }
            if (i10 == 2) {
                this.f2035a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
                return this;
            }
            this.f2035a.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
            return this;
        }
    }

    d(Intent intent, Bundle bundle) {
        this.f2033a = intent;
        this.f2034b = bundle;
    }

    public void a(Context context, Uri uri) {
        this.f2033a.setData(uri);
        r3.a.h(context, this.f2033a, this.f2034b);
    }
}
