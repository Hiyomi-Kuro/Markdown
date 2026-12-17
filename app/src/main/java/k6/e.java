package k6;

import android.app.Notification;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Notification f13298c;

    public e(int i10, Notification notification, int i11) {
        this.f13296a = i10;
        this.f13298c = notification;
        this.f13297b = i11;
    }

    public int a() {
        return this.f13297b;
    }

    public Notification b() {
        return this.f13298c;
    }

    public int c() {
        return this.f13296a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f13296a == eVar.f13296a && this.f13297b == eVar.f13297b) {
            return this.f13298c.equals(eVar.f13298c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f13296a * 31) + this.f13297b) * 31) + this.f13298c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f13296a + ", mForegroundServiceType=" + this.f13297b + ", mNotification=" + this.f13298c + '}';
    }
}
