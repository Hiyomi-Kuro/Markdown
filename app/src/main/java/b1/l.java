package b1;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends c implements a1.d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f6021r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f6022s = 8;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final l f6023t = new l(new Object[0]);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object[] f6024q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final l a() {
            return l.f6023t;
        }

        private a() {
        }
    }

    public l(Object[] objArr) {
        this.f6024q = objArr;
        e1.a.a(objArr.length <= 32);
    }

    private final Object[] t(int i10) {
        return new Object[i10];
    }

    public a1.f addPersistent(Object obj) {
        if (size() >= 32) {
            return new f(this.f6024q, n.c(obj), size() + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f6024q, size() + 1);
        t.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[size()] = obj;
        return new l(objArrCopyOf);
    }

    public a1.f addAllPersistent(Collection collection) {
        if (size() + collection.size() > 32) {
            a1.f.a aVarBuilder = builder();
            aVarBuilder.addAll(collection);
            return aVarBuilder.build();
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f6024q, size() + collection.size());
        t.d(objArrCopyOf, "copyOf(...)");
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[size] = it.next();
            size++;
        }
        return new l(objArrCopyOf);
    }

    @Override // a1.f
    public a1.f.a builder() {
        return new h(this, null, this.f6024q, 0);
    }

    @Override // a1.f
    public a1.f g(int i10) {
        e1.d.a(i10, size());
        if (size() == 1) {
            return f6023t;
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f6024q, size() - 1);
        t.d(objArrCopyOf, "copyOf(...)");
        z8.n.k(this.f6024q, objArrCopyOf, i10, i10 + 1, size());
        return new l(objArrCopyOf);
    }

    @Override // z8.d, java.util.List
    public Object get(int i10) {
        e1.d.a(i10, size());
        return this.f6024q[i10];
    }

    @Override // z8.b
    public int h() {
        return this.f6024q.length;
    }

    @Override // z8.d, java.util.List
    public int indexOf(Object obj) {
        return z8.n.b0(this.f6024q, obj);
    }

    @Override // z8.d, java.util.List
    public int lastIndexOf(Object obj) {
        return z8.n.m0(this.f6024q, obj);
    }

    @Override // z8.d, java.util.List
    public ListIterator listIterator(int i10) {
        e1.d.b(i10, size());
        return new d(this.f6024q, i10, size());
    }

    @Override // a1.f
    public a1.f q(l9.l lVar) {
        Object[] objArrCopyOf = this.f6024q;
        int size = size();
        int size2 = size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size2; i10++) {
            Object obj = this.f6024q[i10];
            if (((Boolean) lVar.m(obj)).booleanValue()) {
                if (!z10) {
                    Object[] objArr = this.f6024q;
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    t.d(objArrCopyOf, "copyOf(...)");
                    z10 = true;
                    size = i10;
                }
            } else if (z10) {
                objArrCopyOf[size] = obj;
                size++;
            }
        }
        if (size == size()) {
            return this;
        }
        return size == 0 ? f6023t : new l(z8.n.p(objArrCopyOf, 0, size));
    }

    @Override // z8.d, java.util.List, a1.f
    public a1.f set(int i10, Object obj) {
        e1.d.a(i10, size());
        Object[] objArr = this.f6024q;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        t.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = obj;
        return new l(objArrCopyOf);
    }

    public a1.f addPersistent(int i10, Object obj) {
        e1.d.b(i10, size());
        if (i10 == size()) {
            return addPersistent(obj);
        }
        if (size() < 32) {
            Object[] objArrT = t(size() + 1);
            z8.n.o(this.f6024q, objArrT, 0, 0, i10, 6, null);
            z8.n.k(this.f6024q, objArrT, i10 + 1, i10, size());
            objArrT[i10] = obj;
            return new l(objArrT);
        }
        Object[] objArr = this.f6024q;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        t.d(objArrCopyOf, "copyOf(...)");
        z8.n.k(this.f6024q, objArrCopyOf, i10 + 1, i10, size() - 1);
        objArrCopyOf[i10] = obj;
        return new f(objArrCopyOf, n.c(this.f6024q[31]), size() + 1, 0);
    }
}
