package z9;

import java.util.Set;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static final boolean a(d dVar, ca.e eVar) {
        t.e(dVar, "<this>");
        t.e(eVar, "classDescriptor");
        if (!kb.i.x(eVar)) {
            return false;
        }
        Set setB = dVar.b();
        gb.b bVarN = ob.e.n(eVar);
        return u.V(setB, bVarN != null ? bVarN.e() : null);
    }
}
