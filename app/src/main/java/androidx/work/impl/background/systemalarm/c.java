package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k6.k;
import s6.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5866e = k.f("ConstraintsCmdHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f5869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o6.d f5870d;

    c(Context context, int i10, e eVar) {
        this.f5867a = context;
        this.f5868b = i10;
        this.f5869c = eVar;
        this.f5870d = new o6.d(context, eVar.f(), null);
    }

    void a() {
        List<p> listG = this.f5869c.g().q().B().g();
        ConstraintProxy.a(this.f5867a, listG);
        this.f5870d.d(listG);
        ArrayList arrayList = new ArrayList(listG.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (p pVar : listG) {
            String str = pVar.f18219a;
            if (jCurrentTimeMillis >= pVar.a() && (!pVar.b() || this.f5870d.c(str))) {
                arrayList.add(pVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = ((p) it.next()).f18219a;
            Intent intentB = b.b(this.f5867a, str2);
            k.c().a(f5866e, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            e eVar = this.f5869c;
            eVar.k(new e.b(eVar, intentB, this.f5868b));
        }
        this.f5870d.e();
    }
}
