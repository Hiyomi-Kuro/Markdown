package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import k6.e;
import k6.k;
import l6.j;
import o6.c;
import o6.d;
import s6.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a implements c, l6.b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final String f5918z = k.f("SystemFgDispatcher");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Context f5919p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private j f5920q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final u6.a f5921r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final Object f5922s = new Object();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    String f5923t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final Map f5924u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final Map f5925v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final Set f5926w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final d f5927x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private b f5928y;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class RunnableC0093a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ WorkDatabase f5929p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f5930q;

        RunnableC0093a(WorkDatabase workDatabase, String str) {
            this.f5929p = workDatabase;
            this.f5930q = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            p pVarN = this.f5929p.B().n(this.f5930q);
            if (pVarN == null || !pVarN.b()) {
                return;
            }
            synchronized (a.this.f5922s) {
                a.this.f5925v.put(this.f5930q, pVarN);
                a.this.f5926w.add(pVarN);
                a aVar = a.this;
                aVar.f5927x.d(aVar.f5926w);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface b {
        void c(int i10, int i11, Notification notification);

        void d(int i10, Notification notification);

        void e(int i10);

        void stop();
    }

    a(Context context) {
        this.f5919p = context;
        j jVarM = j.m(context);
        this.f5920q = jVarM;
        u6.a aVarR = jVarM.r();
        this.f5921r = aVarR;
        this.f5923t = null;
        this.f5924u = new LinkedHashMap();
        this.f5926w = new HashSet();
        this.f5925v = new HashMap();
        this.f5927x = new d(this.f5919p, aVarR, this);
        this.f5920q.o().d(this);
    }

    public static Intent a(Context context, String str, e eVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", eVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", eVar.a());
        intent.putExtra("KEY_NOTIFICATION", eVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent d(Context context, String str, e eVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", eVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", eVar.a());
        intent.putExtra("KEY_NOTIFICATION", eVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent f(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void g(Intent intent) {
        k.c().d(f5918z, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f5920q.h(UUID.fromString(stringExtra));
    }

    private void h(Intent intent) {
        int iA = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        k.c().a(f5918z, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.f5928y == null) {
            return;
        }
        this.f5924u.put(stringExtra, new e(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.f5923t)) {
            this.f5923t = stringExtra;
            this.f5928y.c(intExtra, intExtra2, notification);
            return;
        }
        this.f5928y.d(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = this.f5924u.entrySet().iterator();
        while (it.hasNext()) {
            iA |= ((e) ((Map.Entry) it.next()).getValue()).a();
        }
        e eVar = (e) this.f5924u.get(this.f5923t);
        if (eVar != null) {
            this.f5928y.c(eVar.c(), iA, eVar.b());
        }
    }

    private void i(Intent intent) {
        k.c().d(f5918z, String.format("Started foreground service %s", intent), new Throwable[0]);
        this.f5921r.b(new RunnableC0093a(this.f5920q.q(), intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // o6.c
    public void b(List list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            k.c().a(f5918z, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            this.f5920q.y(str);
        }
    }

    @Override // l6.b
    public void c(String str, boolean z10) {
        Map.Entry entry;
        synchronized (this.f5922s) {
            try {
                p pVar = (p) this.f5925v.remove(str);
                if (pVar != null ? this.f5926w.remove(pVar) : false) {
                    this.f5927x.d(this.f5926w);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e eVar = (e) this.f5924u.remove(str);
        if (str.equals(this.f5923t) && this.f5924u.size() > 0) {
            Iterator it = this.f5924u.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f5923t = (String) entry.getKey();
            if (this.f5928y != null) {
                e eVar2 = (e) entry.getValue();
                this.f5928y.c(eVar2.c(), eVar2.a(), eVar2.b());
                this.f5928y.e(eVar2.c());
            }
        }
        b bVar = this.f5928y;
        if (eVar == null || bVar == null) {
            return;
        }
        k.c().a(f5918z, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(eVar.c()), str, Integer.valueOf(eVar.a())), new Throwable[0]);
        bVar.e(eVar.c());
    }

    @Override // o6.c
    public void e(List list) {
    }

    void j(Intent intent) {
        k.c().d(f5918z, "Stopping foreground service", new Throwable[0]);
        b bVar = this.f5928y;
        if (bVar != null) {
            bVar.stop();
        }
    }

    void k() {
        this.f5928y = null;
        synchronized (this.f5922s) {
            this.f5927x.e();
        }
        this.f5920q.o().i(this);
    }

    void l(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            i(intent);
            h(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            h(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            g(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            j(intent);
        }
    }

    void m(b bVar) {
        if (this.f5928y != null) {
            k.c().b(f5918z, "A callback already exists.", new Throwable[0]);
        } else {
            this.f5928y = bVar;
        }
    }
}
