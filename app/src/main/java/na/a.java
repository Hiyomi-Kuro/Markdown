package na;

import java.util.Collection;
import java.util.Iterator;
import la.s;
import la.v;
import la.x;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final b a(la.g gVar, f fVar) {
        t.e(gVar, "<this>");
        t.e(fVar, "type");
        return (b) g(gVar.h(), fVar);
    }

    public static final c b(la.j jVar, f fVar) {
        t.e(jVar, "<this>");
        t.e(fVar, "type");
        return (c) g(jVar.b(), fVar);
    }

    public static final g c(s sVar, f fVar) {
        t.e(sVar, "<this>");
        t.e(fVar, "type");
        return (g) g(sVar.d(), fVar);
    }

    public static final h d(la.t tVar, f fVar) {
        t.e(tVar, "<this>");
        t.e(fVar, "type");
        return (h) g(tVar.f(), fVar);
    }

    public static final j e(v vVar, f fVar) {
        t.e(vVar, "<this>");
        t.e(fVar, "type");
        return (j) g(vVar.c(), fVar);
    }

    public static final k f(x xVar, f fVar) {
        t.e(xVar, "<this>");
        t.e(fVar, "type");
        return (k) g(xVar.a(), fVar);
    }

    private static final e g(Collection collection, f fVar) {
        Iterator it = collection.iterator();
        e eVar = null;
        while (it.hasNext()) {
            e eVar2 = (e) it.next();
            if (t.a(eVar2.getType(), fVar)) {
                if (eVar != null) {
                    throw new IllegalStateException("Multiple extensions handle the same extension type: " + fVar);
                }
                eVar = eVar2;
            }
        }
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalStateException("No extensions handle the extension type: " + fVar);
    }
}
