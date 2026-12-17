package com.capacitorjs.plugins.browser;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f7420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f7421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.browser.customtabs.c f7422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.browser.customtabs.f f7423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7424e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.browser.customtabs.e f7426g = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f7425f = new f(new f.a() { // from class: com.capacitorjs.plugins.browser.a
        @Override // com.capacitorjs.plugins.browser.f.a
        public final void a() {
            b.this.f();
        }
    });

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends androidx.browser.customtabs.e {
        a() {
        }

        @Override // androidx.browser.customtabs.e
        public void a(ComponentName componentName, androidx.browser.customtabs.c cVar) {
            b.this.f7422c = cVar;
            cVar.g(0L);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: com.capacitorjs.plugins.browser.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class C0123b extends androidx.browser.customtabs.__NativeAlias_b_cfbfe5 {
        C0123b() {
        }

        @Override // androidx.browser.customtabs.b
        public void e(int i10, Bundle bundle) {
            b.this.g(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface c {
        void a(int i10);
    }

    public b(Context context) {
        this.f7421b = context;
    }

    private androidx.browser.customtabs.f e() {
        androidx.browser.customtabs.c cVar = this.f7422c;
        if (cVar == null) {
            return null;
        }
        if (this.f7423d == null) {
            this.f7423d = cVar.e(new C0123b());
        }
        return this.f7423d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        c cVar = this.f7420a;
        if (cVar != null) {
            cVar.a(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i10) {
        if (i10 != 2) {
            if (i10 == 5) {
                this.f7425f.b();
                return;
            } else {
                if (i10 != 6) {
                    return;
                }
                this.f7425f.c();
                return;
            }
        }
        if (this.f7424e) {
            c cVar = this.f7420a;
            if (cVar != null) {
                cVar.a(1);
            }
            this.f7424e = false;
        }
    }

    public boolean d() {
        String strC = androidx.browser.customtabs.c.c(this.f7421b, null);
        if (strC == null) {
            strC = "com.android.chrome";
        }
        boolean zA = androidx.browser.customtabs.c.a(this.f7421b, strC, this.f7426g);
        this.f7425f.c();
        return zA;
    }

    public void h(Uri uri, Integer num) {
        androidx.browser.customtabs.d.b bVar = new androidx.browser.customtabs.d.b(e());
        bVar.f(1);
        if (num != null) {
            bVar.c(new androidx.browser.customtabs.a.C0024a().b(num.intValue()).a());
        }
        androidx.browser.customtabs.d dVarA = bVar.a();
        dVarA.f2033a.putExtra("android.intent.extra.REFERRER", Uri.parse("2//" + this.f7421b.getPackageName()));
        this.f7424e = true;
        this.f7425f.d();
        dVarA.a(this.f7421b, uri);
    }

    public void i(c cVar) {
        this.f7420a = cVar;
    }

    public void j() {
        this.f7421b.unbindService(this.f7426g);
        this.f7425f.b();
    }
}
