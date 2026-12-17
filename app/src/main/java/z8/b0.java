package z8;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0 extends a0 {
    public static boolean B(Collection collection, Iterable iterable) {
        m9.t.e(collection, "<this>");
        m9.t.e(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean C(Collection collection, Object[] objArr) {
        m9.t.e(collection, "<this>");
        m9.t.e(objArr, "elements");
        return collection.addAll(q.d(objArr));
    }

    public static final Collection D(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : f0.J0(iterable);
    }

    private static final boolean E(Iterable iterable, l9.l lVar, boolean z10) {
        Iterator it = iterable.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (((Boolean) lVar.m(it.next())).booleanValue() == z10) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    public static Object F(List list) {
        m9.t.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    public static Object G(List list) {
        m9.t.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(w.n(list));
    }

    public static Object H(List list) {
        m9.t.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(w.n(list));
    }

    public static boolean I(Iterable iterable, l9.l lVar) {
        m9.t.e(iterable, "<this>");
        m9.t.e(lVar, "predicate");
        return E(iterable, lVar, false);
    }

    public static final boolean J(Collection collection, Iterable iterable) {
        m9.t.e(collection, "<this>");
        m9.t.e(iterable, "elements");
        return collection.retainAll(D(iterable));
    }
}
