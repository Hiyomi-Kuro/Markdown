package kc;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u extends s {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterable, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ h f13474p;

        public a(h hVar) {
            this.f13474p = hVar;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f13474p.iterator();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class b extends m9.q implements l9.l {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final b f13475y = new b();

        b() {
            super(1, h.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // l9.l
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final Object m(Object value) {
            return y((h) value);
        }

        public final Iterator y(h hVar) {
            m9.t.e(hVar, "p0");
            return hVar.iterator();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(Object obj) {
        return obj == null;
    }

    public static Object B(h hVar) {
        m9.t.e(hVar, "<this>");
        Iterator it = hVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static h C(h hVar, l9.l lVar) {
        m9.t.e(hVar, "<this>");
        m9.t.e(lVar, "transform");
        return new f(hVar, lVar, b.f13475y);
    }

    public static final Appendable D(h hVar, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar) throws IOException {
        m9.t.e(hVar, "<this>");
        m9.t.e(appendable, "buffer");
        m9.t.e(charSequence, "separator");
        m9.t.e(charSequence2, "prefix");
        m9.t.e(charSequence3, "postfix");
        m9.t.e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i11 = 0;
        Iterator iterator = hVar.iterator();
        while (iterator.hasNext()) {
            Object obj = iterator.next();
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

    public static final String E(h hVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar) {
        m9.t.e(hVar, "<this>");
        m9.t.e(charSequence, "separator");
        m9.t.e(charSequence2, "prefix");
        m9.t.e(charSequence3, "postfix");
        m9.t.e(charSequence4, "truncated");
        try {
            return ((StringBuilder) D(hVar, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, lVar)).toString();
        } catch (IOException failure) {
            throw u.<RuntimeException>nativeRethrow(failure);
        }
    }

    public static /* synthetic */ String F(h hVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar, int i11, Object obj) {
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
        return E(hVar, charSequence, charSequence2, charSequence3, i10, charSequence5, lVar2);
    }

    public static Object G(h hVar) {
        m9.t.e(hVar, "<this>");
        Iterator it = hVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static h H(h hVar, l9.l lVar) {
        m9.t.e(hVar, "<this>");
        m9.t.e(lVar, "transform");
        return new w(hVar, lVar);
    }

    public static h I(h hVar, l9.l lVar) {
        m9.t.e(hVar, "<this>");
        m9.t.e(lVar, "transform");
        return z(new w(hVar, lVar));
    }

    public static h J(h hVar, Iterable iterable) {
        m9.t.e(hVar, "<this>");
        m9.t.e(iterable, "elements");
        return r.j(r.s(hVar, z8.u.U(iterable)));
    }

    public static h K(h hVar, Object obj) {
        m9.t.e(hVar, "<this>");
        return r.j(r.s(hVar, r.r(obj)));
    }

    public static h L(h hVar, h hVar2) {
        m9.t.e(hVar, "<this>");
        m9.t.e(hVar2, "elements");
        return r.j(r.s(hVar, hVar2));
    }

    public static h M(h hVar, l9.l lVar) {
        m9.t.e(hVar, "<this>");
        m9.t.e(lVar, "predicate");
        return new v(hVar, lVar);
    }

    public static final Collection N(h hVar, Collection collection) {
        m9.t.e(hVar, "<this>");
        m9.t.e(collection, "destination");
        Iterator it = hVar.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    public static List O(h hVar) {
        m9.t.e(hVar, "<this>");
        Iterator it = hVar.iterator();
        if (!it.hasNext()) {
            return z8.u.l();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return z8.u.e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static List P(h hVar) {
        m9.t.e(hVar, "<this>");
        return (List) N(hVar, new ArrayList());
    }

    public static Iterable u(h hVar) {
        m9.t.e(hVar, "<this>");
        return new a(hVar);
    }

    public static int v(h hVar) {
        m9.t.e(hVar, "<this>");
        Iterator it = hVar.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            i10++;
            if (i10 < 0) {
                z8.u.u();
            }
        }
        return i10;
    }

    public static h w(h hVar, int i10) {
        m9.t.e(hVar, "<this>");
        if (i10 >= 0) {
            if (i10 == 0) {
                return hVar;
            }
            return hVar instanceof kc.c ? ((kc.c) hVar).a(i10) : new kc.b(hVar, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static h x(h hVar, l9.l lVar) {
        m9.t.e(hVar, "<this>");
        m9.t.e(lVar, "predicate");
        return new e(hVar, true, lVar);
    }

    public static h y(h hVar, l9.l lVar) {
        m9.t.e(hVar, "<this>");
        m9.t.e(lVar, "predicate");
        return new e(hVar, false, lVar);
    }

    public static h z(h hVar) {
        m9.t.e(hVar, "<this>");
        h hVarY = y(hVar, new l9.l() { // from class: kc.t
            @Override // l9.l
            public final Object m(Object obj) {
                return Boolean.valueOf(u.A(obj));
            }
        });
        m9.t.c(hVarY, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return hVarY;
    }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException nativeRethrow(Throwable failure) throws E {
        throw (E) failure;
    }

}
