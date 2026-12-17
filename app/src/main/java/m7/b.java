package m7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a extends RuntimeException {
        public a(String str, Parcel parcel) {
            super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
        }
    }

    public static Parcelable a(Parcel parcel, int i10, Parcelable.Creator creator) {
        int iG = g(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iG);
        return parcelable;
    }

    public static String b(Parcel parcel, int i10) {
        int iG = g(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iG);
        return string;
    }

    public static void c(Parcel parcel, int i10) {
        if (parcel.dataPosition() == i10) {
            return;
        }
        throw new a("Overread allowed size end=" + i10, parcel);
    }

    public static int d(int i10) {
        return (char) i10;
    }

    public static int e(Parcel parcel) {
        return parcel.readInt();
    }

    public static int f(Parcel parcel, int i10) {
        j(parcel, i10, 4);
        return parcel.readInt();
    }

    public static int g(Parcel parcel, int i10) {
        return (i10 & (-65536)) != -65536 ? (char) (i10 >> 16) : parcel.readInt();
    }

    public static void h(Parcel parcel, int i10) {
        parcel.setDataPosition(parcel.dataPosition() + g(parcel, i10));
    }

    public static int i(Parcel parcel) {
        int iE = e(parcel);
        int iG = g(parcel, iE);
        int iDataPosition = parcel.dataPosition();
        if (d(iE) != 20293) {
            throw new a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iE))), parcel);
        }
        int i10 = iG + iDataPosition;
        if (i10 >= iDataPosition && i10 <= parcel.dataSize()) {
            return i10;
        }
        throw new a("Size read is invalid start=" + iDataPosition + " end=" + i10, parcel);
    }

    private static void j(Parcel parcel, int i10, int i11) {
        int iG = g(parcel, i10);
        if (iG == i11) {
            return;
        }
        throw new a("Expected size " + i11 + " got " + iG + " (0x" + Integer.toHexString(iG) + ")", parcel);
    }
}
