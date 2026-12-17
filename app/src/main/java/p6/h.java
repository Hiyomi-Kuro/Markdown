package p6;

import android.content.Context;
import q6.i;
import s6.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class h extends c {
    public h(Context context, u6.a aVar) {
        super(i.c(context, aVar).e());
    }

    @Override // p6.c
    boolean b(p pVar) {
        return pVar.f18228j.i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(Boolean bool) {
        return !bool.booleanValue();
    }

    @Override
    boolean c(Object value) {
        return c((Boolean) value);
    }
}
