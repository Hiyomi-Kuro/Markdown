package j5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import java.util.Iterator;
import java.util.List;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f12701b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f12702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final IntentFilter f12703d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.a f12704a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final IntentFilter a() {
            return d.f12703d;
        }

        private a() {
        }
    }

    static {
        List listO = u.o("android.os.action.DEVICE_IDLE_MODE_CHANGED", "android.os.action.LIGHT_DEVICE_IDLE_MODE_CHANGED", "android.os.action.LOW_POWER_STANDBY_ENABLED_CHANGED");
        f12702c = listO;
        IntentFilter intentFilter = new IntentFilter();
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            intentFilter.addAction((String) it.next());
        }
        f12703d = intentFilter;
    }

    public d(l9.a aVar) {
        this.f12704a = aVar;
    }

    public final void b(Context context) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 23) {
            return;
        }
        Object systemService = context.getSystemService("power");
        t.c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager powerManager = (PowerManager) systemService;
        boolean zA = j5.a.f12691a.a(powerManager);
        if (i10 >= 33) {
            zA = zA || b.f12692a.a(powerManager);
        }
        if (zA) {
            this.f12704a.b();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (u.V(f12702c, intent.getAction())) {
            b(context);
        }
    }
}
