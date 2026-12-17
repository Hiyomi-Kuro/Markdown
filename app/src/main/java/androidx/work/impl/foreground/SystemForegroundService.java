package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.t;
import k6.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends t implements androidx.work.impl.foreground.a.b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f5903u = k.f("SystemFgService");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static SystemForegroundService f5904v = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Handler f5905q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f5906r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    androidx.work.impl.foreground.a f5907s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    NotificationManager f5908t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f5909p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Notification f5910q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f5911r;

        a(int i10, Notification notification, int i11) {
            this.f5909p = i10;
            this.f5910q = notification;
            this.f5911r = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT >= 29) {
                SystemForegroundService.this.startForeground(this.f5909p, this.f5910q, this.f5911r);
            } else {
                SystemForegroundService.this.startForeground(this.f5909p, this.f5910q);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f5913p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Notification f5914q;

        b(int i10, Notification notification) {
            this.f5913p = i10;
            this.f5914q = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f5908t.notify(this.f5913p, this.f5914q);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f5916p;

        c(int i10) {
            this.f5916p = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f5908t.cancel(this.f5916p);
        }
    }

    private void f() {
        this.f5905q = new Handler(Looper.getMainLooper());
        this.f5908t = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.a aVar = new androidx.work.impl.foreground.a(getApplicationContext());
        this.f5907s = aVar;
        aVar.m(this);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void c(int i10, int i11, Notification notification) {
        this.f5905q.post(new a(i10, notification, i11));
    }

    @Override // androidx.work.impl.foreground.a.b
    public void d(int i10, Notification notification) {
        this.f5905q.post(new b(i10, notification));
    }

    @Override // androidx.work.impl.foreground.a.b
    public void e(int i10) {
        this.f5905q.post(new c(i10));
    }

    @Override // androidx.lifecycle.t, android.app.Service
    public void onCreate() {
        super.onCreate();
        f5904v = this;
        f();
    }

    @Override // androidx.lifecycle.t, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f5907s.k();
    }

    @Override // androidx.lifecycle.t, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f5906r) {
            k.c().d(f5903u, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.f5907s.k();
            f();
            this.f5906r = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f5907s.l(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.a.b
    public void stop() {
        this.f5906r = true;
        k.c().a(f5903u, "All commands completed.", new Throwable[0]);
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f5904v = null;
        stopSelf();
    }
}
