package i7;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int i10 = m7.b.i(parcel);
        int iF = 0;
        PendingIntent pendingIntent = null;
        String strB = null;
        int iF2 = 0;
        while (parcel.dataPosition() < i10) {
            int iE = m7.b.e(parcel);
            int iD = m7.b.d(iE);
            if (iD == 1) {
                iF = m7.b.f(parcel, iE);
            } else if (iD == 2) {
                iF2 = m7.b.f(parcel, iE);
            } else if (iD == 3) {
                pendingIntent = (PendingIntent) m7.b.a(parcel, iE, PendingIntent.CREATOR);
            } else if (iD != 4) {
                m7.b.h(parcel, iE);
            } else {
                strB = m7.b.b(parcel, iE);
            }
        }
        m7.b.c(parcel, i10);
        return new a(iF, iF2, pendingIntent, strB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new a[i10];
    }
}
