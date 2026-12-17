package p;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Collection, Set, n9.b, n9.e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int[] f15260p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object[] f15261q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f15262r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class a extends h {
        public a() {
            super(b.this.p());
        }

        @Override // p.h
        protected Object c(int i10) {
            return b.this.v(i10);
        }

        @Override // p.h
        protected void d(int i10) {
            b.this.r(i10);
        }
    }

    public b() {
        this(0, 1, null);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i10;
        int iC;
        int iP = p();
        if (obj == null) {
            iC = d.d(this);
            i10 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i10 = iHashCode;
            iC = d.c(this, obj, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i11 = ~iC;
        if (iP >= j().length) {
            int i12 = 8;
            if (iP >= 8) {
                i12 = (iP >> 1) + iP;
            } else if (iP < 4) {
                i12 = 4;
            }
            int[] iArrJ = j();
            Object[] objArrH = h();
            d.a(this, i12);
            if (iP != p()) {
                throw new ConcurrentModificationException();
            }
            if (!(j().length == 0)) {
                z8.n.m(iArrJ, j(), 0, 0, iArrJ.length, 6, null);
                z8.n.o(objArrH, h(), 0, 0, objArrH.length, 6, null);
            }
        }
        if (i11 < iP) {
            int i13 = i11 + 1;
            z8.n.i(j(), j(), i13, i11, iP);
            z8.n.k(h(), h(), i13, i11, iP);
        }
        if (iP != p() || i11 >= j().length) {
            throw new ConcurrentModificationException();
        }
        j()[i11] = i10;
        h()[i11] = obj;
        u(p() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        m9.t.e(collection, "elements");
        e(p() + collection.size());
        Iterator it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (p() != 0) {
            t(__nativeprobe.QArrayBridge.emptyIntKeys());
            s(__nativeprobe.QArrayBridge.emptyObjectValues());
            u(0);
        }
        if (p() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        m9.t.e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void e(int i10) {
        int iP = p();
        if (j().length < i10) {
            int[] iArrJ = j();
            Object[] objArrH = h();
            d.a(this, i10);
            if (p() > 0) {
                z8.n.m(iArrJ, j(), 0, 0, p(), 6, null);
                z8.n.o(objArrH, h(), 0, 0, p(), 6, null);
            }
        }
        if (p() != iP) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int iP = p();
            for (int i10 = 0; i10 < iP; i10++) {
                if (!((Set) obj).contains(v(i10))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final Object[] h() {
        return this.f15261q;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrJ = j();
        int iP = p();
        int i10 = 0;
        for (int i11 = 0; i11 < iP; i11++) {
            i10 += iArrJ[i11];
        }
        return i10;
    }

    public final int indexOf(Object obj) {
        return obj == null ? d.d(this) : d.c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return p() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    public final int[] j() {
        return this.f15260p;
    }

    public int m() {
        return this.f15262r;
    }

    public final int p() {
        return this.f15262r;
    }

    public final Object r(int i10) {
        int i11;
        Object[] objArr;
        int iP = p();
        Object obj = h()[i10];
        if (iP <= 1) {
            clear();
            return obj;
        }
        int i12 = iP - 1;
        if (j().length <= 8 || p() >= j().length / 3) {
            if (i10 < i12) {
                int i13 = i10 + 1;
                z8.n.i(j(), j(), i10, i13, iP);
                z8.n.k(h(), h(), i10, i13, iP);
            }
            h()[i12] = null;
        } else {
            int iP2 = p() > 8 ? p() + (p() >> 1) : 8;
            int[] iArrJ = j();
            Object[] objArrH = h();
            d.a(this, iP2);
            if (i10 > 0) {
                z8.n.m(iArrJ, j(), 0, 0, i10, 6, null);
                objArr = objArrH;
                z8.n.o(objArr, h(), 0, 0, i10, 6, null);
                i11 = i10;
            } else {
                i11 = i10;
                objArr = objArrH;
            }
            if (i11 < i12) {
                int i14 = i11 + 1;
                z8.n.i(iArrJ, j(), i11, i14, iP);
                z8.n.k(objArr, h(), i11, i14, iP);
            }
        }
        if (iP != p()) {
            throw new ConcurrentModificationException();
        }
        u(i12);
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        r(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        m9.t.e(collection, "elements");
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        m9.t.e(collection, "elements");
        boolean z10 = false;
        for (int iP = p() - 1; -1 < iP; iP--) {
            if (!z8.u.V(collection, h()[iP])) {
                r(iP);
                z10 = true;
            }
        }
        return z10;
    }

    public final void s(Object[] objArr) {
        m9.t.e(objArr, "<set-?>");
        this.f15261q = objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return m();
    }

    public final void t(int[] iArr) {
        m9.t.e(iArr, "<set-?>");
        this.f15260p = iArr;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return z8.n.p(this.f15261q, 0, this.f15262r);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(p() * 14);
        sb2.append('{');
        int iP = p();
        for (int i10 = 0; i10 < iP; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object objV = v(i10);
            if (objV != this) {
                sb2.append(objV);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        m9.t.d(string, "toString(...)");
        return string;
    }

    public final void u(int i10) {
        this.f15262r = i10;
    }

    public final Object v(int i10) {
        return h()[i10];
    }

    public b(int i10) {
        this.f15260p = __nativeprobe.QArrayBridge.emptyIntKeys();
        this.f15261q = __nativeprobe.QArrayBridge.emptyObjectValues();
        if (i10 > 0) {
            d.a(this, i10);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        m9.t.e(objArr, "array");
        Object[] objArrA = c.a(objArr, this.f15262r);
        z8.n.k(this.f15261q, objArrA, 0, 0, this.f15262r);
        m9.t.b(objArrA);
        return objArrA;
    }

    public /* synthetic */ b(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
