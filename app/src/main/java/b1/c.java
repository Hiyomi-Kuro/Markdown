package b1;

import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends z8.d implements a1.f {
    @Override
    public abstract a1.f set(int i10, Object obj);
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(Collection collection, Object obj) {
        return collection.contains(obj);
    }

    public a1.f addAllPersistent(Collection collection) {
        a1.f.a aVarBuilder = builder();
        aVarBuilder.addAll(collection);
        return aVarBuilder.build();
    }

    @Override // z8.b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // z8.b, java.util.Collection, java.util.List
    public boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // z8.d, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator();
    }

    @Override // z8.d, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // z8.d, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public a1.d subList(int i10, int i11) {
        return a1.c.a(this, i10, i11);
    }

    public a1.f removePersistent(Object obj) {
        int iIndexOf = indexOf(obj);
        return iIndexOf != -1 ? g(iIndexOf) : this;
    }

    public a1.f removeAllPersistent(final Collection collection) {
        return q(new l9.l() { // from class: b1.b
            @Override // l9.l
            public final Object m(Object obj) {
                return Boolean.valueOf(c.p(collection, obj));
            }
        });
    }
}
