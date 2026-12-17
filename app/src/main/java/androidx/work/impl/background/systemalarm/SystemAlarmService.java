package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.t;
import k6.k;
import t6.o;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends t implements e.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f5858s = k.f("SystemAlarmService");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private e f5859q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f5860r;

    private void f() {
        e eVar = new e(this);
        this.f5859q = eVar;
        eVar.m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.e.c
    public void a() {
        this.f5860r = true;
        k.c().a(f5858s, "All commands completed in dispatcher", new Throwable[0]);
        o.a();
        stopSelf();
    }

    @Override // androidx.lifecycle.t, android.app.Service
    public void onCreate() {
        super.onCreate();
        f();
        this.f5860r = false;
    }

    @Override // androidx.lifecycle.t, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f5860r = true;
        this.f5859q.j();
    }

    @Override // androidx.lifecycle.t, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f5860r) {
            k.c().d(f5858s, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f5859q.j();
            f();
            this.f5860r = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f5859q.a(intent, i11);
        return 3;
    }
}
