package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f5577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f5578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f5579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final androidx.room.e f5580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final androidx.room.e.c f5581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    androidx.room.c f5582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Executor f5583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final androidx.room.b f5584h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final AtomicBoolean f5585i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ServiceConnection f5586j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Runnable f5587k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Runnable f5588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Runnable f5589m;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends androidx.room.b.a {

        /* JADX INFO: renamed from: androidx.room.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class RunnableC0088a implements Runnable {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ String[] f5591p;

            RunnableC0088a(String[] strArr) {
                this.f5591p = strArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.f5580d.e(this.f5591p);
            }
        }

        a() {
        }

        @Override // androidx.room.b
        public void a(String[] strArr) {
            f.this.f5583g.execute(new RunnableC0088a(strArr));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            f.this.f5582f = androidx.room.c.a.q(iBinder);
            f fVar = f.this;
            fVar.f5583g.execute(fVar.f5587k);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            f fVar = f.this;
            fVar.f5583g.execute(fVar.f5588l);
            f.this.f5582f = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f fVar = f.this;
                androidx.room.c cVar = fVar.f5582f;
                if (cVar != null) {
                    fVar.f5579c = cVar.b(fVar.f5584h, fVar.f5578b);
                    f fVar2 = f.this;
                    fVar2.f5580d.a(fVar2.f5581e);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            fVar.f5580d.g(fVar.f5581e);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            fVar.f5580d.g(fVar.f5581e);
            try {
                f fVar2 = f.this;
                androidx.room.c cVar = fVar2.f5582f;
                if (cVar != null) {
                    cVar.p(fVar2.f5584h, fVar2.f5579c);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e10);
            }
            f fVar3 = f.this;
            fVar3.f5577a.unbindService(fVar3.f5586j);
        }
    }

    /* JADX INFO: renamed from: androidx.room.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class C0089f extends androidx.room.e.c {
        C0089f(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.e.c
        boolean a() {
            return true;
        }

        @Override // androidx.room.e.c
        public void b(Set set) {
            if (f.this.f5585i.get()) {
                return;
            }
            try {
                f fVar = f.this;
                androidx.room.c cVar = fVar.f5582f;
                if (cVar != null) {
                    cVar.m(fVar.f5579c, (String[]) set.toArray(new String[0]));
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot broadcast invalidation", e10);
            }
        }
    }

    f(Context context, String str, androidx.room.e eVar, Executor executor) {
        b bVar = new b();
        this.f5586j = bVar;
        this.f5587k = new c();
        this.f5588l = new d();
        this.f5589m = new e();
        Context applicationContext = context.getApplicationContext();
        this.f5577a = applicationContext;
        this.f5578b = str;
        this.f5580d = eVar;
        this.f5583g = executor;
        this.f5581e = new C0089f((String[]) eVar.f5554a.keySet().toArray(new String[0]));
        applicationContext.bindService(new Intent(applicationContext, (Class<?>) MultiInstanceInvalidationService.class), bVar, 1);
    }
}
