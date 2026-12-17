package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t extends Service implements p {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final o0 f5039p = new o0(this);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        m9.t.e(intent, "intent");
        this.f5039p.b();
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f5039p.c();
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f5039p.d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i10) {
        this.f5039p.e();
        super.onStart(intent, i10);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        return super.onStartCommand(intent, i10, i11);
    }

    @Override // androidx.lifecycle.p
    public l w() {
        return this.f5039p.a();
    }
}
