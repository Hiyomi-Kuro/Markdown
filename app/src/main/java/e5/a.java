package e5;

import a5.g;
import android.content.Context;
import c9.e;
import k5.b;
import k5.c;
import l9.p;
import y4.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Object a(Context context, c cVar, n nVar, e eVar) {
        if (nVar instanceof a5.e) {
            return b.f13236a.a(context, cVar, g.b(((a5.e) nVar).a()), eVar);
        }
        throw new IllegalArgumentException("The glance ID is not the one of an App Widget");
    }

    public static final Object b(Context context, c cVar, n nVar, p pVar, e eVar) {
        if (nVar instanceof a5.e) {
            return b.f13236a.e(context, cVar, g.b(((a5.e) nVar).a()), pVar, eVar);
        }
        throw new IllegalArgumentException("The glance ID is not the one of an App Widget");
    }
}
