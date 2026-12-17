package j8;

import android.os.Bundle;
import k8.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class k extends k8.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final k8.i f12905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o7.g f12906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ m f12907c;

    k(m mVar, k8.i iVar, o7.g gVar) {
        this.f12907c = mVar;
        this.f12905a = iVar;
        this.f12906b = gVar;
    }

    @Override // k8.h
    public void h(Bundle bundle) {
        t tVar = this.f12907c.f12910a;
        if (tVar != null) {
            tVar.r(this.f12906b);
        }
        this.f12905a.d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
