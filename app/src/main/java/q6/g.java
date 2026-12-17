package q6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import k6.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class g extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f16836j = k.f("NetworkStateTracker");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ConnectivityManager f16837g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f16838h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f16839i;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            k.c().a(g.f16836j, "Network broadcast received", new Throwable[0]);
            g gVar = g.this;
            gVar.d(gVar.g());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b extends ConnectivityManager.NetworkCallback {
        b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            k.c().a(g.f16836j, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            g gVar = g.this;
            gVar.d(gVar.g());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            k.c().a(g.f16836j, "Network connection lost", new Throwable[0]);
            g gVar = g.this;
            gVar.d(gVar.g());
        }
    }

    public g(Context context, u6.a aVar) {
        super(context, aVar);
        this.f16837g = (ConnectivityManager) this.f16830b.getSystemService("connectivity");
        if (j()) {
            this.f16838h = new b();
        } else {
            this.f16839i = new a();
        }
    }

    private static boolean j() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @Override // q6.d
    public void e() {
        if (!j()) {
            k.c().a(f16836j, "Registering broadcast receiver", new Throwable[0]);
            this.f16830b.registerReceiver(this.f16839i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        try {
            k.c().a(f16836j, "Registering network callback", new Throwable[0]);
            this.f16837g.registerDefaultNetworkCallback(this.f16838h);
        } catch (IllegalArgumentException | SecurityException e10) {
            k.c().b(f16836j, "Received exception while registering network callback", e10);
        }
    }

    @Override // q6.d
    public void f() {
        if (!j()) {
            k.c().a(f16836j, "Unregistering broadcast receiver", new Throwable[0]);
            this.f16830b.unregisterReceiver(this.f16839i);
            return;
        }
        try {
            k.c().a(f16836j, "Unregistering network callback", new Throwable[0]);
            this.f16837g.unregisterNetworkCallback(this.f16838h);
        } catch (IllegalArgumentException | SecurityException e10) {
            k.c().b(f16836j, "Received exception while unregistering network callback", e10);
        }
    }

    o6.b g() {
        NetworkInfo activeNetworkInfo = this.f16837g.getActiveNetworkInfo();
        boolean z10 = false;
        boolean z11 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zI = i();
        boolean zA = y3.a.a(this.f16837g);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z10 = true;
        }
        return new o6.b(z11, zI, zA, z10);
    }

    @Override // q6.d
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public o6.b b() {
        return g();
    }

    boolean i() {
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        try {
            NetworkCapabilities networkCapabilities = this.f16837g.getNetworkCapabilities(this.f16837g.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasCapability(16);
        } catch (SecurityException e10) {
            k.c().b(f16836j, "Unable to validate active network", e10);
            return false;
        }
    }
}
