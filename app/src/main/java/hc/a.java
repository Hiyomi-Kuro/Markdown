package hc;

import ic.j;
import java.util.Collection;
import java.util.LinkedHashSet;
import m9.t;
import rb.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final Collection a(Collection collection, Collection collection2) {
        t.e(collection2, "collection");
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == null) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    public static final j b(Iterable iterable) {
        t.e(iterable, "scopes");
        j jVar = new j();
        for (Object obj : iterable) {
            k kVar = (k) obj;
            if (kVar != null && kVar != k.b.f17382b) {
                jVar.add(obj);
            }
        }
        return jVar;
    }
}
