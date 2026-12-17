package j8;

import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class l extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f12908d;

    l(m mVar, o7.g gVar, String str) {
        super(mVar, new k8.i("OnRequestInstallCallback"), gVar);
        this.f12908d = str;
    }

    @Override // j8.k, k8.h
    public final void h(Bundle bundle) {
        super.h(bundle);
        this.f12906b.c(new e((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
