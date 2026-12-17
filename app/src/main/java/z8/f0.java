package z8;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 extends d0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements kc.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f24329a;

        public a(Iterable iterable) {
            this.f24329a = iterable;
        }

        @Override // kc.h
        public Iterator iterator() {
            return this.f24329a.iterator();
        }
    }

    public static List A0(List list, s9.f fVar) {
        m9.t.e(list, "<this>");
        m9.t.e(fVar, "indices");
        return fVar.isEmpty() ? w.l() : J0(list.subList(fVar.u().intValue(), fVar.t().intValue() + 1));
    }

    public static List B0(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List listK0 = K0(iterable);
            a0.z(listK0);
            return listK0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return J0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        q.B((Comparable[]) array);
        return q.d(array);
    }

    public static List C0(Iterable iterable, Comparator comparator) {
        m9.t.e(iterable, "<this>");
        m9.t.e(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List listK0 = K0(iterable);
            a0.A(listK0, comparator);
            return listK0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return J0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        q.C(array, comparator);
        return q.d(array);
    }

    public static List D0(Iterable iterable, int i10) {
        m9.t.e(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return w.l();
        }
        if (iterable instanceof Collection) {
            if (i10 >= ((Collection) iterable).size()) {
                return J0(iterable);
            }
            if (i10 == 1) {
                return v.e(a0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i10);
        Iterator it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return w.s(arrayList);
    }

    public static List E0(List list, int i10) {
        m9.t.e(list, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return w.l();
        }
        int size = list.size();
        if (i10 >= size) {
            return J0(list);
        }
        if (i10 == 1) {
            return v.e(m0(list));
        }
        ArrayList arrayList = new ArrayList(i10);
        if (list instanceof RandomAccess) {
            for (int i11 = size - i10; i11 < size; i11++) {
                arrayList.add(list.get(i11));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i10);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static boolean[] F0(Collection collection) {
        m9.t.e(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            zArr[i10] = ((Boolean) it.next()).booleanValue();
            i10++;
        }
        return zArr;
    }

    public static final Collection G0(Iterable iterable, Collection collection) {
        m9.t.e(iterable, "<this>");
        m9.t.e(collection, "destination");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    public static HashSet H0(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        return (HashSet) G0(iterable, new HashSet(r0.e(x.w(iterable, 12))));
    }

    public static int[] I0(Collection collection) {
        m9.t.e(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = ((Number) it.next()).intValue();
            i10++;
        }
        return iArr;
    }

    public static List J0(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return w.s(K0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return w.l();
        }
        if (size != 1) {
            return L0(collection);
        }
        return v.e(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static final List K0(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        return iterable instanceof Collection ? L0((Collection) iterable) : (List) G0(iterable, new ArrayList());
    }

    public static <T> List<T> L0(Collection<? extends T> collection) {
        m9.t.e(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Set M0(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) G0(iterable, new LinkedHashSet());
    }

    public static Set N0(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return z0.f((Set) G0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return z0.d();
        }
        if (size != 1) {
            return (Set) G0(iterable, new LinkedHashSet(r0.e(collection.size())));
        }
        return y0.c(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static Set O0(Iterable iterable, Iterable iterable2) {
        m9.t.e(iterable, "<this>");
        m9.t.e(iterable2, "other");
        Set setM0 = M0(iterable);
        b0.B(setM0, iterable2);
        return setM0;
    }

    public static Iterable P0(final Iterable iterable) {
        m9.t.e(iterable, "<this>");
        return new m0(new l9.a() { // from class: z8.e0
            @Override // l9.a
            public final Object b() {
                return f0.Q0(iterable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator Q0(Iterable iterable) {
        return iterable.iterator();
    }

    public static List R0(Iterable iterable, Iterable iterable2) {
        m9.t.e(iterable, "<this>");
        m9.t.e(iterable2, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(x.w(iterable, 10), x.w(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(y8.c0.a(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static boolean T(Iterable iterable, l9.l lVar) {
        m9.t.e(iterable, "<this>");
        m9.t.e(lVar, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!((Boolean) lVar.m(it.next())).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static kc.h U(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        return new a(iterable);
    }

    public static boolean V(Iterable iterable, Object obj) {
        m9.t.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        return f0(iterable, obj) >= 0;
    }

    public static List W(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        return J0(M0(iterable));
    }

    public static List X(Iterable iterable, int i10) {
        ArrayList arrayList;
        m9.t.e(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return J0(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i10;
            if (size <= 0) {
                return w.l();
            }
            if (size == 1) {
                return v.e(l0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i10 < size2) {
                        arrayList.add(list.get(i10));
                        i10++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i10);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i11 = 0;
        for (Object obj : iterable) {
            if (i11 >= i10) {
                arrayList.add(obj);
            } else {
                i11++;
            }
        }
        return w.s(arrayList);
    }

    public static List Y(List list, int i10) {
        m9.t.e(list, "<this>");
        if (i10 >= 0) {
            return D0(list, s9.g.e(list.size() - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static List Z(Iterable iterable, l9.l lVar) {
        m9.t.e(iterable, "<this>");
        m9.t.e(lVar, "predicate");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((Boolean) lVar.m(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object a0(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        if (iterable instanceof List) {
            return b0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object b0(List list) {
        m9.t.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object c0(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object d0(List list) {
        m9.t.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object e0(List list, int i10) {
        m9.t.e(list, "<this>");
        if (i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return list.get(i10);
    }

    public static final int f0(Iterable iterable, Object obj) {
        m9.t.e(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i10 = 0;
        for (Object obj2 : iterable) {
            if (i10 < 0) {
                w.v();
            }
            if (m9.t.a(obj, obj2)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static Set g0(Iterable iterable, Iterable iterable2) {
        m9.t.e(iterable, "<this>");
        m9.t.e(iterable2, "other");
        Set setM0 = M0(iterable);
        b0.J(setM0, iterable2);
        return setM0;
    }

    public static final Appendable h0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar) throws IOException {
        m9.t.e(iterable, "<this>");
        m9.t.e(appendable, "buffer");
        m9.t.e(charSequence, "separator");
        m9.t.e(charSequence2, "prefix");
        m9.t.e(charSequence3, "postfix");
        m9.t.e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i11 = 0;
        for (Object obj : iterable) {
            i11++;
            if (i11 > 1) {
                appendable.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            lc.p.a(appendable, obj, lVar);
        }
        if (i10 >= 0 && i11 > i10) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static /* synthetic */ Appendable i0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar, int i11, Object obj) {
        try {
            return h0(iterable, appendable, (i11 & 2) != 0 ? ", " : charSequence, (i11 & 4) != 0 ? "" : charSequence2, (i11 & 8) != 0 ? "" : charSequence3, (i11 & 16) != 0 ? -1 : i10, (i11 & 32) != 0 ? "..." : charSequence4, (i11 & 64) != 0 ? null : lVar);
        } catch (IOException failure) {
            throw f0.<RuntimeException>nativeRethrow(failure);
        }
    }

    public static final String j0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar) {
        m9.t.e(iterable, "<this>");
        m9.t.e(charSequence, "separator");
        m9.t.e(charSequence2, "prefix");
        m9.t.e(charSequence3, "postfix");
        m9.t.e(charSequence4, "truncated");
        try {
            return ((StringBuilder) h0(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, lVar)).toString();
        } catch (IOException failure) {
            throw f0.<RuntimeException>nativeRethrow(failure);
        }
    }

    public static /* synthetic */ String k0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        l9.l lVar2 = lVar;
        return j0(iterable, charSequence, charSequence2, charSequence3, i10, charSequence5, lVar2);
    }

    public static Object l0(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        if (iterable instanceof List) {
            return m0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object m0(List list) {
        m9.t.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(w.n(list));
    }

    public static Object n0(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object o0(List list) {
        m9.t.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static List p0(Iterable iterable, l9.l lVar) {
        m9.t.e(iterable, "<this>");
        m9.t.e(lVar, "transform");
        ArrayList arrayList = new ArrayList(x.w(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(lVar.m(it.next()));
        }
        return arrayList;
    }

    public static Comparable q0(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static List r0(Iterable iterable, Object obj) {
        m9.t.e(iterable, "<this>");
        ArrayList arrayList = new ArrayList(x.w(iterable, 10));
        boolean z10 = false;
        for (Object obj2 : iterable) {
            boolean z11 = true;
            if (!z10 && m9.t.a(obj2, obj)) {
                z10 = true;
                z11 = false;
            }
            if (z11) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static List s0(Iterable iterable, Iterable iterable2) {
        m9.t.e(iterable, "<this>");
        m9.t.e(iterable2, "elements");
        if (iterable instanceof Collection) {
            return u0((Collection) iterable, iterable2);
        }
        ArrayList arrayList = new ArrayList();
        b0.B(arrayList, iterable);
        b0.B(arrayList, iterable2);
        return arrayList;
    }

    public static List t0(Iterable iterable, Object obj) {
        m9.t.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return v0((Collection) iterable, obj);
        }
        ArrayList arrayList = new ArrayList();
        b0.B(arrayList, iterable);
        arrayList.add(obj);
        return arrayList;
    }

    public static List u0(Collection collection, Iterable iterable) {
        m9.t.e(collection, "<this>");
        m9.t.e(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            b0.B(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static List v0(Collection collection, Object obj) {
        m9.t.e(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static Object w0(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        if (iterable instanceof List) {
            return x0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static Object x0(List list) {
        m9.t.e(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static Object y0(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static Object z0(List list) {
        m9.t.e(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }
    // Source-only adapter for Kotlin unchecked exception propagation.
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException nativeRethrow(Throwable failure) throws E {
        throw (E) failure;
    }

}
