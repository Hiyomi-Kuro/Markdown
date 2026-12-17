package k8;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.appcompat.app.g0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map f13357o = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f13359b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f13365h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ServiceConnection f13369l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IInterface f13370m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final j8.i f13371n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f13361d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f13362e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f13363f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f13367j = new IBinder.DeathRecipient() { // from class: k8.l
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            t.h(t.this);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f13368k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f13360c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WeakReference f13366i = new WeakReference(null);

    public t(Context context, i iVar, String str, Intent intent, j8.i iVar2, o oVar, byte[] bArr) {
        this.f13358a = context;
        this.f13359b = iVar;
        this.f13365h = intent;
        this.f13371n = iVar2;
    }

    public static /* synthetic */ void h(t tVar) {
        tVar.f13359b.d("reportBinderDeath", new Object[0]);
        g0.a(tVar.f13366i.get());
        tVar.f13359b.d("%s : Binder has died.", tVar.f13360c);
        Iterator it = tVar.f13361d.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(tVar.s());
        }
        tVar.f13361d.clear();
        tVar.t();
    }

    static /* bridge */ /* synthetic */ void m(t tVar, j jVar) {
        if (tVar.f13370m != null || tVar.f13364g) {
            if (!tVar.f13364g) {
                jVar.run();
                return;
            } else {
                tVar.f13359b.d("Waiting to bind to the service.", new Object[0]);
                tVar.f13361d.add(jVar);
                return;
            }
        }
        tVar.f13359b.d("Initiate binding to the service.", new Object[0]);
        tVar.f13361d.add(jVar);
        __NativeAlias_s_a312ea sVar = new __NativeAlias_s_a312ea(tVar, null);
        tVar.f13369l = sVar;
        tVar.f13364g = true;
        if (tVar.f13358a.bindService(tVar.f13365h, sVar, 1)) {
            return;
        }
        tVar.f13359b.d("Failed to bind to the service.", new Object[0]);
        tVar.f13364g = false;
        Iterator it = tVar.f13361d.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(new u());
        }
        tVar.f13361d.clear();
    }

    static /* bridge */ /* synthetic */ void n(t tVar) {
        tVar.f13359b.d("linkToDeath", new Object[0]);
        try {
            tVar.f13370m.asBinder().linkToDeath(tVar.f13367j, 0);
        } catch (RemoteException e10) {
            tVar.f13359b.c(e10, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void o(t tVar) {
        tVar.f13359b.d("unlinkToDeath", new Object[0]);
        tVar.f13370m.asBinder().unlinkToDeath(tVar.f13367j, 0);
    }

    private final RemoteException s() {
        return new RemoteException(String.valueOf(this.f13360c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        synchronized (this.f13363f) {
            try {
                Iterator it = this.f13362e.iterator();
                while (it.hasNext()) {
                    ((o7.g) it.next()).b(s());
                }
                this.f13362e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Handler c() {
        Handler handler;
        Map map = f13357o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f13360c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f13360c, 10);
                    handlerThread.start();
                    map.put(this.f13360c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f13360c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f13370m;
    }

    public final void p(j jVar, final o7.g gVar) {
        synchronized (this.f13363f) {
            this.f13362e.add(gVar);
            gVar.a().a(new o7.b() { // from class: k8.k
                @Override // o7.b
                public final void a(o7.f fVar) {
                    t.this.q(gVar, fVar);
                }
            });
        }
        synchronized (this.f13363f) {
            try {
                if (this.f13368k.getAndIncrement() > 0) {
                    this.f13359b.a("Already connected to the service.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c().post(new m(this, jVar.b(), jVar));
    }

    final /* synthetic */ void q(o7.g gVar, o7.f fVar) {
        synchronized (this.f13363f) {
            this.f13362e.remove(gVar);
        }
    }

    public final void r(o7.g gVar) {
        synchronized (this.f13363f) {
            this.f13362e.remove(gVar);
        }
        synchronized (this.f13363f) {
            try {
                if (this.f13368k.get() > 0 && this.f13368k.decrementAndGet() > 0) {
                    this.f13359b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                } else {
                    c().post(new n(this));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ Context a(t tVar) {
        return tVar.f13358a;
    }

    static /* bridge */ /* synthetic */ ServiceConnection b(t tVar) {
        return tVar.f13369l;
    }

    static /* bridge */ /* synthetic */ IInterface d(t tVar) {
        return tVar.f13370m;
    }

    static /* bridge */ /* synthetic */ i f(t tVar) {
        return tVar.f13359b;
    }

    static /* bridge */ /* synthetic */ List g(t tVar) {
        return tVar.f13361d;
    }

    static /* bridge */ /* synthetic */ void i(t tVar, ServiceConnection serviceConnection) {
        tVar.f13369l = serviceConnection;
    }

    static /* bridge */ /* synthetic */ void j(t tVar, boolean z10) {
        tVar.f13364g = z10;
    }

    static /* bridge */ /* synthetic */ void k(t tVar, IInterface iInterface) {
        tVar.f13370m = iInterface;
    }

}
