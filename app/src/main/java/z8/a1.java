package z8;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a1 extends z0 {
    public static Set h(Set set, Iterable iterable) {
        m9.t.e(set, "<this>");
        m9.t.e(iterable, "elements");
        Collection<?> collectionD = b0.D(iterable);
        if (collectionD.isEmpty()) {
            return f0.N0(set);
        }
        if (!(collectionD instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionD);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!((Set) collectionD).contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static Set i(Set set, Object obj) {
        m9.t.e(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(r0.e(set.size()));
        boolean z10 = false;
        for (Object obj2 : set) {
            boolean z11 = true;
            if (!z10 && m9.t.a(obj2, obj)) {
                z10 = true;
                z11 = false;
            }
            if (z11) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static Set j(Set set, Iterable iterable) {
        int size;
        m9.t.e(set, "<this>");
        m9.t.e(iterable, "elements");
        Integer numX = x.x(iterable);
        if (numX != null) {
            size = set.size() + numX.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(r0.e(size));
        linkedHashSet.addAll(set);
        b0.B(linkedHashSet, iterable);
        return linkedHashSet;
    }

    public static Set k(Set set, Object obj) {
        m9.t.e(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(r0.e(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }
}
