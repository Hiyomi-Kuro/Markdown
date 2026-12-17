package k8;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_s_a312ea implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ t f13356a;

    /* synthetic */ __NativeAlias_s_a312ea(t tVar, r rVar) {
        this.f13356a = tVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        t.f(this.f13356a).d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f13356a.c().post(new p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        t.f(this.f13356a).d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f13356a.c().post(new q(this));
    }
}
