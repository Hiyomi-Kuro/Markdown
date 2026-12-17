package j8;

import android.content.Context;
import android.content.Intent;
import k8.t;
import k8.w;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k8.i f12909c = new k8.i("ReviewService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    t f12910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12911b;

    public m(Context context) {
        this.f12911b = context.getPackageName();
        if (w.a(context)) {
            this.f12910a = new t(context, f12909c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), i.f12902a, null, null);
        }
    }

    public final o7.f a() {
        k8.i iVar = f12909c;
        iVar.d("requestInAppReview (%s)", this.f12911b);
        if (this.f12910a == null) {
            iVar.b("Play Store app is either not installed or not the official version", new Object[0]);
            return o7.i.a(new a(-1));
        }
        o7.g gVar = new o7.g();
        this.f12910a.p(new j(this, gVar, gVar), gVar);
        return gVar.a();
    }

    static /* bridge */ /* synthetic */ k8.i b() {
        return f12909c;
    }

    static /* bridge */ /* synthetic */ String c(m mVar) {
        return mVar.f12911b;
    }

}
