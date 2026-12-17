package gd;

import android.app.Application;
import md.obsidian.ObsidianApp;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends Application implements v8.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11049p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final t8.d f11050q = new t8.d(new a());

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements t8.e {
        a() {
        }

        @Override // t8.e
        public Object get() {
            return gd.a.a().a(new u8.a(c.this)).b();
        }
    }

    public final t8.d a() {
        return this.f11050q;
    }

    protected void b() {
        if (this.f11049p) {
            return;
        }
        this.f11049p = true;
        ((d) d()).b((ObsidianApp) v8.d.a(this));
    }

    @Override // v8.b
    public final Object d() {
        return a().d();
    }

    @Override // android.app.Application
    public void onCreate() {
        b();
        super.onCreate();
    }
}
