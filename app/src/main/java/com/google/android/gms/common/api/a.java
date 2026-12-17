package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import m7.b;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int i10 = b.i(parcel);
        String strB = null;
        PendingIntent pendingIntent = null;
        i7.a aVar = null;
        int iF = 0;
        int iF2 = 0;
        while (parcel.dataPosition() < i10) {
            int iE = b.e(parcel);
            int iD = b.d(iE);
            if (iD == 1) {
                iF2 = b.f(parcel, iE);
            } else if (iD == 2) {
                strB = b.b(parcel, iE);
            } else if (iD == 3) {
                pendingIntent = (PendingIntent) b.a(parcel, iE, PendingIntent.CREATOR);
            } else if (iD == 4) {
                aVar = (i7.a) b.a(parcel, iE, i7.a.CREATOR);
            } else if (iD != 1000) {
                b.h(parcel, iE);
            } else {
                iF = b.f(parcel, iE);
            }
        }
        b.c(parcel, i10);
        return new Status(iF, iF2, strB, pendingIntent, aVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Status[i10];
    }
}
