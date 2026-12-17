package q6;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static i f16843e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f16844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f16845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f16846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h f16847d;

    private i(Context context, u6.a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f16844a = new a(applicationContext, aVar);
        this.f16845b = new b(applicationContext, aVar);
        this.f16846c = new g(applicationContext, aVar);
        this.f16847d = new h(applicationContext, aVar);
    }

    public static synchronized i c(Context context, u6.a aVar) {
        try {
            if (f16843e == null) {
                f16843e = new i(context, aVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16843e;
    }

    public a a() {
        return this.f16844a;
    }

    public b b() {
        return this.f16845b;
    }

    public g d() {
        return this.f16846c;
    }

    public h e() {
        return this.f16847d;
    }
}
