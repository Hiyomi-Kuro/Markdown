package k8;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f13342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13343b = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    protected a(IBinder iBinder, String str) {
        this.f13342a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f13342a;
    }

    protected final Parcel q() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f13343b);
        return parcelObtain;
    }

    protected final void r(int i10, Parcel parcel) throws android.os.RemoteException {
        try {
            this.f13342a.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
