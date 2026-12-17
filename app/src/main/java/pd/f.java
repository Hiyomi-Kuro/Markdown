package pd;

import android.service.quicksettings.TileService;
import t8.g;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends TileService implements v8.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile g f16590p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f16591q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f16592r = false;

    public final g a() {
        if (this.f16590p == null) {
            synchronized (this.f16591q) {
                try {
                    if (this.f16590p == null) {
                        this.f16590p = b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f16590p;
    }

    protected g b() {
        return new g(this);
    }

    protected void c() {
        if (this.f16592r) {
            return;
        }
        this.f16592r = true;
        ((d) d()).a((c) v8.d.a(this));
    }

    @Override // v8.b
    public final Object d() {
        return a().d();
    }

    @Override // android.app.Service
    public void onCreate() {
        c();
        super.onCreate();
    }
}
