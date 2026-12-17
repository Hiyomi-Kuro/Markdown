package t8;

import android.app.Application;
import android.app.Service;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements v8.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Service f19455p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object f19456q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
        r8.c a();
    }

    public g(Service service) {
        this.f19455p = service;
    }

    private Object a() {
        Application application = this.f19455p.getApplication();
        v8.c.b(application instanceof v8.b, "Hilt service must be attached to an @HiltAndroidApp Application. Found: %s", application.getClass());
        return ((a) n8.a.a(application, a.class)).a().a(this.f19455p).build();
    }

    @Override // v8.b
    public Object d() {
        if (this.f19456q == null) {
            this.f19456q = a();
        }
        return this.f19456q;
    }
}
