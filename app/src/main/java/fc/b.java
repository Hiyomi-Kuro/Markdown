package fc;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public final g a(ca.z zVar) {
        m9.t.e(zVar, "functionDescriptor");
        for (h hVar : (java.lang.Iterable<h>) b()) {
            if (hVar.b(zVar)) {
                return hVar.a(zVar);
            }
        }
        return g.a.f10535b;
    }

    public abstract List b();
}
