package kb;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w {
    public static final ca.b a(Collection collection) {
        Integer numD;
        m9.t.e(collection, "descriptors");
        collection.isEmpty();
        Iterator it = collection.iterator();
        ca.b bVar = null;
        while (it.hasNext()) {
            ca.b bVar2 = (ca.b) it.next();
            if (bVar == null || ((numD = ca.t.d(bVar.h(), bVar2.h())) != null && numD.intValue() < 0)) {
                bVar = bVar2;
            }
        }
        m9.t.b(bVar);
        return bVar;
    }
}
