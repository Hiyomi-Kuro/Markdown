package ja;

import ca.e;
import ca.n0;
import gb.f;
import ka.b;
import ka.c;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final void a(c cVar, b bVar, e eVar, f fVar) {
        t.e(cVar, "<this>");
        t.e(bVar, "from");
        t.e(eVar, "scopeOwner");
        t.e(fVar, "name");
        if (cVar == c.a.f13373a) {
            return;
        }
        bVar.a();
    }

    public static final void b(c cVar, b bVar, n0 n0Var, f fVar) {
        t.e(cVar, "<this>");
        t.e(bVar, "from");
        t.e(n0Var, "scopeOwner");
        t.e(fVar, "name");
        String strA = n0Var.e().a();
        String strF = fVar.f();
        t.d(strF, "asString(...)");
        c(cVar, bVar, strA, strF);
    }

    public static final void c(c cVar, b bVar, String str, String str2) {
        t.e(cVar, "<this>");
        t.e(bVar, "from");
        t.e(str, "packageFqName");
        t.e(str2, "name");
        if (cVar == c.a.f13373a) {
            return;
        }
        bVar.a();
    }
}
