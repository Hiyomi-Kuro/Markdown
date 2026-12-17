package p6;

import android.content.Context;
import android.os.Build;
import k6.l;
import q6.i;
import s6.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class g extends c {
    public g(Context context, u6.a aVar) {
        super(i.c(context, aVar).d());
    }

    @Override // p6.c
    boolean b(p pVar) {
        if (pVar.f18228j.b() != l.UNMETERED) {
            return Build.VERSION.SDK_INT >= 30 && pVar.f18228j.b() == l.TEMPORARILY_UNMETERED;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(o6.b bVar) {
        return !bVar.a() || bVar.b();
    }

    @Override
    boolean c(Object value) {
        return c((o6.b) value);
    }
}
