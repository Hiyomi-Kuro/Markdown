package j8;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class j extends k8.j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ o7.g f12903q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ m f12904r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(m mVar, o7.g gVar, o7.g gVar2) {
        super(gVar);
        this.f12904r = mVar;
        this.f12903q = gVar2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, k8.f] */
    @Override // k8.j
    protected final void a() {
        try {
            k8.f E = (k8.f) this.f12904r.f12910a.e();
            String str = m.c(this.f12904r);
            Bundle bundleA = n.a();
            m mVar = this.f12904r;
            E.k(str, bundleA, new l(mVar, this.f12903q, m.c(mVar)));
        } catch (RemoteException e10) {
            m.b().c(e10, "error requesting in-app review for %s", m.c(this.f12904r));
            this.f12903q.b(new RuntimeException(e10));
        }
    }
}
