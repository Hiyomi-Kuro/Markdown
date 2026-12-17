package androidx.work.impl.background.systemalarm;

import android.content.Context;
import k6.k;
import s6.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class f implements l6.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f5897q = k.f("SystemAlarmScheduler");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Context f5898p;

    public f(Context context) {
        this.f5898p = context.getApplicationContext();
    }

    private void b(p pVar) {
        k.c().a(f5897q, String.format("Scheduling work with workSpecId %s", pVar.f18219a), new Throwable[0]);
        this.f5898p.startService(b.f(this.f5898p, pVar.f18219a));
    }

    @Override // l6.e
    public boolean a() {
        return true;
    }

    @Override // l6.e
    public void d(String str) {
        this.f5898p.startService(b.g(this.f5898p, str));
    }

    @Override // l6.e
    public void f(p... pVarArr) {
        for (p pVar : pVarArr) {
            b(pVar);
        }
    }
}
