package q6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import k6.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f16825h = k.f("BrdcstRcvrCnstrntTrckr");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f16826g;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                c.this.h(context, intent);
            }
        }
    }

    public c(Context context, u6.a aVar) {
        super(context, aVar);
        this.f16826g = new a();
    }

    @Override // q6.d
    public void e() {
        k.c().a(f16825h, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f16830b.registerReceiver(this.f16826g, g());
    }

    @Override // q6.d
    public void f() {
        k.c().a(f16825h, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f16830b.unregisterReceiver(this.f16826g);
    }

    public abstract IntentFilter g();

    public abstract void h(Context context, Intent intent);
}
