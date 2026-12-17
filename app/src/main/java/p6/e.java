package p6;

import android.content.Context;
import android.os.Build;
import k6.k;
import k6.l;
import q6.i;
import s6.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class e extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16160e = k.f("NetworkMeteredCtrlr");

    public e(Context context, u6.a aVar) {
        super(i.c(context, aVar).d());
    }

    @Override // p6.c
    boolean b(p pVar) {
        return pVar.f18228j.b() == l.METERED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(o6.b bVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            return (bVar.a() && bVar.b()) ? false : true;
        }
        k.c().a(f16160e, "Metered network constraint is not supported before API 26, only checking for connected state.", new Throwable[0]);
        return !bVar.a();
    }

    @Override
    boolean c(Object value) {
        return c((o6.b) value);
    }
}
