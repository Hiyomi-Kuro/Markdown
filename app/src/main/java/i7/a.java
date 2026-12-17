package i7;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import d5.g;
import kotlin.UInt;
import m7.c;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends m7.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final int f11947p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f11948q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final PendingIntent f11949r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f11950s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f11946t = new a(0);
    public static final Parcelable.Creator<a> CREATOR = new b();

    a(int i10, int i11, PendingIntent pendingIntent, String str) {
        this.f11947p = i10;
        this.f11948q = i11;
        this.f11949r = pendingIntent;
        this.f11950s = str;
    }

    static String d(int i10) {
        if (i10 == 99) {
            return "UNFINISHED";
        }
        if (i10 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i10) {
            case UInt.MAX_VALUE /* -1 */:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case g.HASACTION_FIELD_NUMBER /* 9 */:
                return "SERVICE_INVALID";
            case g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                return "DEVELOPER_ERROR";
            case g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i10) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return "UNKNOWN_ERROR_CODE(" + i10 + ")";
                }
        }
    }

    public int a() {
        return this.f11948q;
    }

    public String b() {
        return this.f11950s;
    }

    public PendingIntent c() {
        return this.f11949r;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f11948q == aVar.f11948q && l7.a.a(this.f11949r, aVar.f11949r) && l7.a.a(this.f11950s, aVar.f11950s);
    }

    public int hashCode() {
        return l7.a.b(Integer.valueOf(this.f11948q), this.f11949r, this.f11950s);
    }

    public String toString() {
        l7.a.C0259a c0259aC = l7.a.c(this);
        c0259aC.a("statusCode", d(this.f11948q));
        c0259aC.a("resolution", this.f11949r);
        c0259aC.a("message", this.f11950s);
        return c0259aC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.c(parcel, 1, this.f11947p);
        c.c(parcel, 2, a());
        c.d(parcel, 3, c(), i10, false);
        c.e(parcel, 4, b(), false);
        c.b(parcel, iA);
    }

    public a(int i10) {
        this(i10, null, null);
    }

    public a(int i10, PendingIntent pendingIntent, String str) {
        this(1, i10, pendingIntent, str);
    }
}
