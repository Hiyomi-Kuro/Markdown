package b1;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import m9.t;
import x0.a3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends z8.h implements a1.f.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a1.f f6006p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object[] f6007q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object[] f6008r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6009s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private e1.e f6010t = new e1.e();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Object[] f6011u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Object[] f6012v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6013w;

    public h(a1.f fVar, Object[] objArr, Object[] objArr2, int i10) {
        this.f6006p = fVar;
        this.f6007q = objArr;
        this.f6008r = objArr2;
        this.f6009s = i10;
        this.f6011u = this.f6007q;
        this.f6012v = this.f6008r;
        this.f6013w = this.f6006p.size();
    }

    private final Object[] A(Object[] objArr) {
        if (objArr == null) {
            return C();
        }
        return y(objArr) ? objArr : z8.n.o(objArr, C(), 0, 0, s9.g.h(objArr.length, 32), 6, null);
    }

    private final Object[] B(Object[] objArr, int i10) {
        return y(objArr) ? z8.n.k(objArr, objArr, i10, 0, 32 - i10) : z8.n.k(objArr, C(), i10, 0, 32 - i10);
    }

    private final Object[] C() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f6010t;
        return objArr;
    }

    private final Object[] D(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f6010t;
        return objArr;
    }

    private final Object[] E(Object[] objArr, int i10, int i11) {
        if (!(i11 >= 0)) {
            a3.a("shift should be positive");
        }
        if (i11 == 0) {
            return objArr;
        }
        int iA = n.a(i10, i11);
        Object obj = objArr[iA];
        t.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objE = E((Object[]) obj, i10, i11 - 5);
        if (iA < 31) {
            int i12 = iA + 1;
            if (objArr[i12] != null) {
                if (y(objArr)) {
                    z8.n.s(objArr, null, i12, 32);
                }
                objArr = z8.n.k(objArr, C(), 0, 0, i12);
            }
        }
        if (objE == objArr[iA]) {
            return objArr;
        }
        Object[] objArrA = A(objArr);
        objArrA[iA] = objE;
        return objArrA;
    }

    private final Object[] F(Object[] objArr, int i10, int i11, e eVar) {
        Object[] objArrF;
        int iA = n.a(i11 - 1, i10);
        if (i10 == 5) {
            eVar.b(objArr[iA]);
            objArrF = null;
        } else {
            Object obj = objArr[iA];
            t.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrF = F((Object[]) obj, i10 - 5, i11, eVar);
        }
        if (objArrF == null && iA == 0) {
            return null;
        }
        Object[] objArrA = A(objArr);
        objArrA[iA] = objArrF;
        return objArrA;
    }

    private final void G(Object[] objArr, int i10, int i11) {
        if (i11 == 0) {
            this.f6011u = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f6012v = objArr;
            this.f6013w = i10;
            this.f6009s = i11;
            return;
        }
        e eVar = new e(null);
        t.b(objArr);
        Object[] objArrF = F(objArr, i11, i10, eVar);
        t.b(objArrF);
        Object objA = eVar.a();
        t.c(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f6012v = (Object[]) objA;
        this.f6013w = i10;
        if (objArrF[1] == null) {
            this.f6011u = (Object[]) objArrF[0];
            this.f6009s = i11 - 5;
        } else {
            this.f6011u = objArrF;
            this.f6009s = i11;
        }
    }

    private final Object[] H(Object[] objArr, int i10, int i11, Iterator it) {
        if (!it.hasNext()) {
            a3.a("invalid buffersIterator");
        }
        if (!(i11 >= 0)) {
            a3.a("negative shift");
        }
        if (i11 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrA = A(objArr);
        int iA = n.a(i10, i11);
        int i12 = i11 - 5;
        objArrA[iA] = H((Object[]) objArrA[iA], i10, i12, it);
        while (true) {
            iA++;
            if (iA >= 32 || !it.hasNext()) {
                break;
            }
            objArrA[iA] = H((Object[]) objArrA[iA], 0, i12, it);
        }
        return objArrA;
    }

    private final Object[] I(Object[] objArr, int i10, Object[][] objArr2) {
        Iterator itA = m9.c.a(objArr2);
        int i11 = i10 >> 5;
        int i12 = this.f6009s;
        Object[] objArrH = i11 < (1 << i12) ? H(objArr, i10, i12, itA) : A(objArr);
        while (itA.hasNext()) {
            this.f6009s += 5;
            objArrH = D(objArrH);
            int i13 = this.f6009s;
            H(objArrH, 1 << i13, i13, itA);
        }
        return objArrH;
    }

    private final void J(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i10 = this.f6009s;
        if (size > (1 << i10)) {
            this.f6011u = K(D(objArr), objArr2, this.f6009s + 5);
            this.f6012v = objArr3;
            this.f6009s += 5;
            this.f6013w = size() + 1;
            return;
        }
        if (objArr == null) {
            this.f6011u = objArr2;
            this.f6012v = objArr3;
            this.f6013w = size() + 1;
        } else {
            this.f6011u = K(objArr, objArr2, i10);
            this.f6012v = objArr3;
            this.f6013w = size() + 1;
        }
    }

    private final Object[] K(Object[] objArr, Object[] objArr2, int i10) {
        int iA = n.a(size() - 1, i10);
        Object[] objArrA = A(objArr);
        if (i10 == 5) {
            objArrA[iA] = objArr2;
            return objArrA;
        }
        objArrA[iA] = K((Object[]) objArrA[iA], objArr2, i10 - 5);
        return objArrA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int L(l9.l lVar, Object[] objArr, int i10, int i11, e eVar, List list, List list2) {
        if (y(objArr)) {
            list.add(objArr);
        }
        Object objA = eVar.a();
        t.c(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) objA;
        Object[] objArrC = objArr2;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (!((Boolean) lVar.m(obj)).booleanValue()) {
                if (i11 == 32) {
                    objArrC = !list.isEmpty() ? (Object[]) list.remove(list.size() - 1) : C();
                    i11 = 0;
                }
                objArrC[i11] = obj;
                i11++;
            }
        }
        eVar.b(objArrC);
        if (objArr2 != eVar.a()) {
            list2.add(objArr2);
        }
        return i11;
    }

    private final int M(l9.l lVar, Object[] objArr, int i10, e eVar) {
        Object[] objArrA = objArr;
        int i11 = i10;
        boolean z10 = false;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (((Boolean) lVar.m(obj)).booleanValue()) {
                if (!z10) {
                    objArrA = A(objArr);
                    z10 = true;
                    i11 = i12;
                }
            } else if (z10) {
                objArrA[i11] = obj;
                i11++;
            }
        }
        eVar.b(objArrA);
        return i11;
    }

    private final boolean N(l9.l lVar) {
        Object[] objArrH;
        int iY = Y();
        e eVar = new e(null);
        if (this.f6011u == null) {
            return P(lVar, iY, eVar) != iY;
        }
        ListIterator listIteratorZ = z(0);
        int iM = 32;
        while (iM == 32 && listIteratorZ.hasNext()) {
            iM = M(lVar, (Object[]) listIteratorZ.next(), 32, eVar);
        }
        if (iM == 32) {
            e1.a.a(!listIteratorZ.hasNext());
            int iP = P(lVar, iY, eVar);
            if (iP == 0) {
                G(this.f6011u, size(), this.f6009s);
            }
            return iP != iY;
        }
        int iPreviousIndex = listIteratorZ.previousIndex() << 5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iL = iM;
        while (listIteratorZ.hasNext()) {
            iL = L(lVar, (Object[]) listIteratorZ.next(), 32, iL, eVar, arrayList2, arrayList);
        }
        int iL2 = L(lVar, this.f6012v, iY, iL, eVar, arrayList2, arrayList);
        Object objA = eVar.a();
        t.c(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) objA;
        z8.n.s(objArr, null, iL2, 32);
        if (arrayList.isEmpty()) {
            objArrH = this.f6011u;
            t.b(objArrH);
        } else {
            objArrH = H(this.f6011u, iPreviousIndex, this.f6009s, arrayList.iterator());
        }
        int size = iPreviousIndex + (arrayList.size() << 5);
        this.f6011u = T(objArrH, size);
        this.f6012v = objArr;
        this.f6013w = size + iL2;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O(Collection collection, Object obj) {
        return collection.contains(obj);
    }

    private final int P(l9.l lVar, int i10, e eVar) {
        int iM = M(lVar, this.f6012v, i10, eVar);
        if (iM == i10) {
            e1.a.a(eVar.a() == this.f6012v);
            return i10;
        }
        Object objA = eVar.a();
        t.c(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) objA;
        z8.n.s(objArr, null, iM, i10);
        this.f6012v = objArr;
        this.f6013w = size() - (i10 - iM);
        return iM;
    }

    private final Object[] R(Object[] objArr, int i10, int i11, e eVar) {
        int iA = n.a(i11, i10);
        if (i10 == 0) {
            Object obj = objArr[iA];
            Object[] objArrK = z8.n.k(objArr, A(objArr), iA, iA + 1, 32);
            objArrK[31] = eVar.a();
            eVar.b(obj);
            return objArrK;
        }
        int iA2 = objArr[31] == null ? n.a(U() - 1, i10) : 31;
        Object[] objArrA = A(objArr);
        int i12 = i10 - 5;
        int i13 = iA + 1;
        if (i13 <= iA2) {
            while (true) {
                Object obj2 = objArrA[iA2];
                t.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrA[iA2] = R((Object[]) obj2, i12, 0, eVar);
                if (iA2 == i13) {
                    break;
                }
                iA2--;
            }
        }
        Object obj3 = objArrA[iA];
        t.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrA[iA] = R((Object[]) obj3, i12, i11, eVar);
        return objArrA;
    }

    private final Object S(Object[] objArr, int i10, int i11, int i12) {
        int size = size() - i10;
        e1.a.a(i12 < size);
        if (size == 1) {
            Object obj = this.f6012v[0];
            G(objArr, i10, i11);
            return obj;
        }
        Object[] objArr2 = this.f6012v;
        Object obj2 = objArr2[i12];
        Object[] objArrK = z8.n.k(objArr2, A(objArr2), i12, i12 + 1, size);
        objArrK[size - 1] = null;
        this.f6011u = objArr;
        this.f6012v = objArrK;
        this.f6013w = (i10 + size) - 1;
        this.f6009s = i11;
        return obj2;
    }

    private final Object[] T(Object[] objArr, int i10) {
        if (!((i10 & 31) == 0)) {
            a3.a("invalid size");
        }
        if (i10 == 0) {
            this.f6009s = 0;
            return null;
        }
        int i11 = i10 - 1;
        while (true) {
            int i12 = this.f6009s;
            if ((i11 >> i12) != 0) {
                return E(objArr, i11, i12);
            }
            this.f6009s = i12 - 5;
            Object objArr2 = objArr[0];
            t.c(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = (Object[]) objArr2;
        }
    }

    private final int U() {
        if (size() <= 32) {
            return 0;
        }
        return n.d(size());
    }

    private final Object[] V(Object[] objArr, int i10, int i11, Object obj, e eVar) {
        int iA = n.a(i11, i10);
        Object[] objArrA = A(objArr);
        if (i10 != 0) {
            Object obj2 = objArrA[iA];
            t.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrA[iA] = V((Object[]) obj2, i10 - 5, i11, obj, eVar);
            return objArrA;
        }
        if (objArrA != objArr) {
            this.modCount++;
        }
        eVar.b(objArrA[iA]);
        objArrA[iA] = obj;
        return objArrA;
    }

    private final Object[] W(int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        if (this.f6011u == null) {
            throw new IllegalStateException("root is null");
        }
        ListIterator listIteratorZ = z(U() >> 5);
        while (listIteratorZ.previousIndex() != i10) {
            Object[] objArr3 = (Object[]) listIteratorZ.previous();
            z8.n.k(objArr3, objArr2, 0, 32 - i11, 32);
            objArr2 = B(objArr3, i11);
            i12--;
            objArr[i12] = objArr2;
        }
        return (Object[]) listIteratorZ.previous();
    }

    private final void X(Collection collection, int i10, Object[] objArr, int i11, Object[][] objArr2, int i12, Object[] objArr3) {
        Object[] objArrC;
        if (!(i12 >= 1)) {
            a3.a("requires at least one nullBuffer");
        }
        Object[] objArrA = A(objArr);
        objArr2[0] = objArrA;
        int i13 = i10 & 31;
        int size = ((i10 + collection.size()) - 1) & 31;
        int i14 = (i11 - i13) + size;
        if (i14 < 32) {
            z8.n.k(objArrA, objArr3, size + 1, i13, i11);
        } else {
            int i15 = i14 - 31;
            if (i12 == 1) {
                objArrC = objArrA;
            } else {
                objArrC = C();
                i12--;
                objArr2[i12] = objArrC;
            }
            int i16 = i11 - i15;
            z8.n.k(objArrA, objArr3, 0, i16, i11);
            z8.n.k(objArrA, objArrC, size + 1, i13, i16);
            objArr3 = objArrC;
        }
        Iterator it = collection.iterator();
        p(objArrA, i13, it);
        for (int i17 = 1; i17 < i12; i17++) {
            objArr2[i17] = p(C(), 0, it);
        }
        p(objArr3, 0, it);
    }

    private final int Y() {
        return Z(size());
    }

    private final int Z(int i10) {
        return i10 <= 32 ? i10 : i10 - n.d(i10);
    }

    private final Object[] m(int i10) {
        if (U() <= i10) {
            return this.f6012v;
        }
        Object[] objArr = this.f6011u;
        t.b(objArr);
        for (int i11 = this.f6009s; i11 > 0; i11 -= 5) {
            Object objArr2 = objArr[n.a(i10, i11)];
            t.c(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = (Object[]) objArr2;
        }
        return objArr;
    }

    private final Object[] p(Object[] objArr, int i10, Iterator it) {
        while (i10 < 32 && it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return objArr;
    }

    private final void v(Collection collection, int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        Object[] objArr3;
        if (this.f6011u == null) {
            throw new IllegalStateException("root is null");
        }
        int i13 = i10 >> 5;
        Object[] objArrW = W(i13, i11, objArr, i12, objArr2);
        int iU = i12 - (((U() >> 5) - 1) - i13);
        if (iU < i12) {
            Object[] objArr4 = objArr[iU];
            t.b(objArr4);
            objArr3 = objArr4;
        } else {
            objArr3 = objArr2;
        }
        X(collection, i10, objArrW, 32, objArr, iU, objArr3);
    }

    private final Object[] w(Object[] objArr, int i10, int i11, Object obj, e eVar) {
        Object obj2;
        int iA = n.a(i11, i10);
        if (i10 == 0) {
            eVar.b(objArr[31]);
            Object[] objArrK = z8.n.k(objArr, A(objArr), iA + 1, iA, 31);
            objArrK[iA] = obj;
            return objArrK;
        }
        Object[] objArrA = A(objArr);
        int i12 = i10 - 5;
        Object obj3 = objArrA[iA];
        t.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrA[iA] = w((Object[]) obj3, i12, i11, obj, eVar);
        while (true) {
            iA++;
            if (iA >= 32 || (obj2 = objArrA[iA]) == null) {
                break;
            }
            t.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrA[iA] = w((Object[]) obj2, i12, 0, eVar.a(), eVar);
        }
        return objArrA;
    }

    private final void x(Object[] objArr, int i10, Object obj) {
        int iY = Y();
        Object[] objArrA = A(this.f6012v);
        if (iY < 32) {
            z8.n.k(this.f6012v, objArrA, i10 + 1, i10, iY);
            objArrA[i10] = obj;
            this.f6011u = objArr;
            this.f6012v = objArrA;
            this.f6013w = size() + 1;
            return;
        }
        Object[] objArr2 = this.f6012v;
        Object obj2 = objArr2[31];
        z8.n.k(objArr2, objArrA, i10 + 1, i10, 31);
        objArrA[i10] = obj;
        J(objArr, objArrA, D(obj2));
    }

    private final boolean y(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f6010t;
    }

    private final ListIterator z(int i10) {
        Object[] objArr = this.f6011u;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iU = U() >> 5;
        e1.d.b(i10, iU);
        int i11 = this.f6009s;
        return i11 == 0 ? new k(objArr, i10) : new m(objArr, i10, iU, i11 / 5);
    }

    public final boolean Q(l9.l lVar) {
        boolean zN = N(lVar);
        if (zN) {
            this.modCount++;
        }
        return zN;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        this.modCount++;
        int iY = Y();
        if (iY < 32) {
            Object[] objArrA = A(this.f6012v);
            objArrA[iY] = obj;
            this.f6012v = objArrA;
            this.f6013w = size() + 1;
        } else {
            J(this.f6011u, this.f6012v, D(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        this.modCount++;
        int iY = Y();
        Iterator it = collection.iterator();
        if (32 - iY >= collection.size()) {
            this.f6012v = p(A(this.f6012v), iY, it);
            this.f6013w = size() + collection.size();
        } else {
            int size = ((collection.size() + iY) - 1) / 32;
            Object[][] objArr = new Object[size][];
            objArr[0] = p(A(this.f6012v), iY, it);
            for (int i10 = 1; i10 < size; i10++) {
                objArr[i10] = p(C(), 0, it);
            }
            this.f6011u = I(this.f6011u, U(), objArr);
            this.f6012v = p(C(), 0, it);
            this.f6013w = size() + collection.size();
        }
        return true;
    }

    @Override // a1.f.a
    public a1.f build() {
        a1.f fVar;
        if (this.f6011u == this.f6007q && this.f6012v == this.f6008r) {
            fVar = this.f6006p;
        } else {
            this.f6010t = new e1.e();
            Object[] objArr = this.f6011u;
            this.f6007q = objArr;
            Object[] objArr2 = this.f6012v;
            this.f6008r = objArr2;
            if (objArr != null) {
                Object[] objArr3 = this.f6011u;
                t.b(objArr3);
                fVar = new f(objArr3, this.f6012v, size(), this.f6009s);
            } else if (objArr2.length == 0) {
                fVar = n.b();
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.f6012v, size());
                t.d(objArrCopyOf, "copyOf(...)");
                fVar = new l(objArrCopyOf);
            }
        }
        this.f6006p = fVar;
        return fVar;
    }

    @Override // z8.h
    public int e() {
        return this.f6013w;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        e1.d.a(i10, size());
        return m(i10)[i10 & 31];
    }

    @Override // z8.h
    public Object h(int i10) {
        e1.d.a(i10, size());
        this.modCount++;
        int iU = U();
        if (i10 >= iU) {
            return S(this.f6011u, iU, this.f6009s, i10 - iU);
        }
        e eVar = new e(this.f6012v[0]);
        Object[] objArr = this.f6011u;
        t.b(objArr);
        S(R(objArr, this.f6009s, i10, eVar), iU, this.f6009s, 0);
        return eVar.a();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    public final int r() {
        return this.modCount;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(final Collection collection) {
        return Q(new l9.l() { // from class: b1.g
            @Override // l9.l
            public final Object m(Object obj) {
                return Boolean.valueOf(h.O(collection, obj));
            }
        });
    }

    public final Object[] s() {
        return this.f6011u;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        e1.d.a(i10, size());
        if (U() > i10) {
            e eVar = new e(null);
            Object[] objArr = this.f6011u;
            t.b(objArr);
            this.f6011u = V(objArr, this.f6009s, i10, obj, eVar);
            return eVar.a();
        }
        Object[] objArrA = A(this.f6012v);
        if (objArrA != this.f6012v) {
            this.modCount++;
        }
        int i11 = i10 & 31;
        Object obj2 = objArrA[i11];
        objArrA[i11] = obj;
        this.f6012v = objArrA;
        return obj2;
    }

    public final int t() {
        return this.f6009s;
    }

    public final Object[] u() {
        return this.f6012v;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        e1.d.b(i10, size());
        return new j(this, i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        e1.d.b(i10, size());
        if (i10 == size()) {
            add(obj);
            return;
        }
        this.modCount++;
        int iU = U();
        if (i10 >= iU) {
            x(this.f6011u, i10 - iU, obj);
            return;
        }
        e eVar = new e(null);
        Object[] objArr = this.f6011u;
        t.b(objArr);
        x(w(objArr, this.f6009s, i10, obj, eVar), 0, eVar.a());
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        h hVar;
        Collection collection2;
        Object[] objArrK;
        Object[][] objArr;
        e1.d.b(i10, size());
        if (i10 == size()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        this.modCount++;
        int i11 = (i10 >> 5) << 5;
        int size = (((size() - i11) + collection.size()) - 1) / 32;
        if (size == 0) {
            e1.a.a(i10 >= U());
            int i12 = i10 & 31;
            int size2 = ((i10 + collection.size()) - 1) & 31;
            Object[] objArr2 = this.f6012v;
            Object[] objArrK2 = z8.n.k(objArr2, A(objArr2), size2 + 1, i12, Y());
            p(objArrK2, i12, collection.iterator());
            this.f6012v = objArrK2;
            this.f6013w = size() + collection.size();
            return true;
        }
        Object[][] objArr3 = new Object[size][];
        int iY = Y();
        int iZ = Z(size() + collection.size());
        if (i10 >= U()) {
            objArrK = C();
            objArr = objArr3;
            hVar = this;
            collection2 = collection;
            hVar.X(collection2, i10, this.f6012v, iY, objArr, size, objArrK);
        } else {
            hVar = this;
            collection2 = collection;
            if (iZ > iY) {
                int i13 = iZ - iY;
                Object[] objArrB = B(hVar.f6012v, i13);
                hVar.v(collection2, i10, i13, objArr3, size, objArrB);
                objArr = objArr3;
                objArrK = objArrB;
            } else {
                int i14 = iY - iZ;
                objArrK = z8.n.k(hVar.f6012v, C(), 0, i14, iY);
                int i15 = 32 - i14;
                Object[] objArrB2 = B(hVar.f6012v, i15);
                int i16 = size - 1;
                objArr3[i16] = objArrB2;
                hVar.v(collection2, i10, i15, objArr3, i16, objArrB2);
                collection2 = collection2;
                objArr = objArr3;
                hVar = hVar;
            }
        }
        hVar.f6011u = I(hVar.f6011u, i11, objArr);
        hVar.f6012v = objArrK;
        hVar.f6013w = size() + collection2.size();
        return true;
    }
}
