package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class f0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static f0 f1142d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f1144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f1145c = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f1146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f1147b;

        a() {
        }
    }

    f0(Context context, LocationManager locationManager) {
        this.f1143a = context;
        this.f1144b = locationManager;
    }

    static f0 a(Context context) {
        if (f1142d == null) {
            Context applicationContext = context.getApplicationContext();
            f1142d = new f0(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f1142d;
    }

    private Location b() {
        Location locationC = r3.e.b(this.f1143a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = r3.e.b(this.f1143a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        if (locationC2 == null || locationC == null) {
            return locationC2 != null ? locationC2 : locationC;
        }
        return locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f1144b.isProviderEnabled(str)) {
                return this.f1144b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e10) {
            Log.d("TwilightManager", "Failed to get last known location", e10);
            return null;
        }
    }

    private boolean e() {
        return this.f1145c.f1147b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j10;
        a aVar = this.f1145c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        e0 e0VarB = e0.b();
        e0VarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        e0VarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = e0VarB.f1132c == 1;
        long j11 = e0VarB.f1131b;
        long j12 = e0VarB.f1130a;
        e0VarB.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j13 = e0VarB.f1131b;
        if (j11 == -1 || j12 == -1) {
            j10 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j12) {
                j11 = j13;
            } else if (jCurrentTimeMillis > j11) {
                j11 = j12;
            }
            j10 = j11 + 60000;
        }
        aVar.f1146a = z10;
        aVar.f1147b = j10;
    }

    boolean d() {
        a aVar = this.f1145c;
        if (e()) {
            return aVar.f1146a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f1146a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }
}
