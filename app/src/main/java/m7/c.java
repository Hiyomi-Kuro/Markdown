package m7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static int a(Parcel parcel) {
        return f(parcel, 20293);
    }

    public static void b(Parcel parcel, int i10) {
        g(parcel, i10);
    }

    public static void c(Parcel parcel, int i10, int i11) {
        h(parcel, i10, 4);
        parcel.writeInt(i11);
    }

    public static void d(Parcel parcel, int i10, Parcelable parcelable, int i11, boolean z10) {
        if (parcelable == null) {
            if (z10) {
                h(parcel, i10, 0);
            }
        } else {
            int iF = f(parcel, i10);
            parcelable.writeToParcel(parcel, i11);
            g(parcel, iF);
        }
    }

    public static void e(Parcel parcel, int i10, String str, boolean z10) {
        if (str == null) {
            if (z10) {
                h(parcel, i10, 0);
            }
        } else {
            int iF = f(parcel, i10);
            parcel.writeString(str);
            g(parcel, iF);
        }
    }

    private static int f(Parcel parcel, int i10) {
        parcel.writeInt(i10 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void g(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i10 - 4);
        parcel.writeInt(iDataPosition - i10);
        parcel.setDataPosition(iDataPosition);
    }

    private static void h(Parcel parcel, int i10, int i11) {
        parcel.writeInt(i10 | (i11 << 16));
    }
}
