package k8;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // k8.f
    public final void k(String str, Bundle bundle, h hVar) throws android.os.RemoteException {
        Parcel parcelQ = q();
        parcelQ.writeString(str);
        c.c(parcelQ, bundle);
        c.d(parcelQ, hVar);
        r(2, parcelQ);
    }
}
