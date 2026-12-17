package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.a;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f3828a = (IconCompat) aVar.v(remoteActionCompat.f3828a, 1);
        remoteActionCompat.f3829b = aVar.l(remoteActionCompat.f3829b, 2);
        remoteActionCompat.f3830c = aVar.l(remoteActionCompat.f3830c, 3);
        remoteActionCompat.f3831d = (PendingIntent) aVar.r(remoteActionCompat.f3831d, 4);
        remoteActionCompat.f3832e = aVar.h(remoteActionCompat.f3832e, 5);
        remoteActionCompat.f3833f = aVar.h(remoteActionCompat.f3833f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f3828a, 1);
        aVar.D(remoteActionCompat.f3829b, 2);
        aVar.D(remoteActionCompat.f3830c, 3);
        aVar.H(remoteActionCompat.f3831d, 4);
        aVar.z(remoteActionCompat.f3832e, 5);
        aVar.z(remoteActionCompat.f3833f, 6);
    }
}
