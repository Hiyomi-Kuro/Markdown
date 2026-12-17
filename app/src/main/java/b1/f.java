package b1;

import java.util.Arrays;
import java.util.ListIterator;
import m9.t;
import x0.a3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends c implements a1.f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object[] f6001q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object[] f6002r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f6003s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f6004t;

    public f(Object[] objArr, Object[] objArr2, int i10, int i11) {
        this.f6001q = objArr;
        this.f6002r = objArr2;
        this.f6003s = i10;
        this.f6004t = i11;
        if (!(size() > 32)) {
            a3.a("Trie-based persistent vector should have at least 33 elements, got " + size());
        }
        e1.a.a(size() - n.d(size()) <= s9.g.h(objArr2.length, 32));
    }

    private final Object[] A(Object[] objArr, int i10, int i11, e eVar) {
        Object[] objArrCopyOf;
        int iA = n.a(i11, i10);
        if (i10 == 0) {
            if (iA == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                t.d(objArrCopyOf, "copyOf(...)");
            }
            z8.n.k(objArr, objArrCopyOf, iA, iA + 1, 32);
            objArrCopyOf[31] = eVar.a();
            eVar.b(objArr[iA]);
            return objArrCopyOf;
        }
        int iA2 = objArr[31] == null ? n.a(C() - 1, i10) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        t.d(objArrCopyOf2, "copyOf(...)");
        int i12 = i10 - 5;
        int i13 = iA + 1;
        if (i13 <= iA2) {
            while (true) {
                Object obj = objArrCopyOf2[iA2];
                t.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iA2] = A((Object[]) obj, i12, 0, eVar);
                if (iA2 == i13) {
                    break;
                }
                iA2--;
            }
        }
        Object obj2 = objArrCopyOf2[iA];
        t.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iA] = A((Object[]) obj2, i12, i11, eVar);
        return objArrCopyOf2;
    }

    private final a1.f B(Object[] objArr, int i10, int i11, int i12) {
        int size = size() - i10;
        e1.a.a(i12 < size);
        if (size == 1) {
            return x(objArr, i10, i11);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f6002r, 32);
        t.d(objArrCopyOf, "copyOf(...)");
        int i13 = size - 1;
        if (i12 < i13) {
            z8.n.k(this.f6002r, objArrCopyOf, i12, i12 + 1, size);
        }
        objArrCopyOf[i13] = null;
        return new f(objArr, objArrCopyOf, (i10 + size) - 1, i11);
    }

    private final int C() {
        return n.d(size());
    }

    private final Object[] D(Object[] objArr, int i10, int i11, Object obj) {
        int iA = n.a(i11, i10);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        t.d(objArrCopyOf, "copyOf(...)");
        if (i10 == 0) {
            objArrCopyOf[iA] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iA];
        t.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iA] = D((Object[]) obj2, i10 - 5, i11, obj);
        return objArrCopyOf;
    }

    private final Object[] s(int i10) {
        if (C() <= i10) {
            return this.f6002r;
        }
        Object[] objArr = this.f6001q;
        for (int i11 = this.f6004t; i11 > 0; i11 -= 5) {
            Object objArr2 = objArr[n.a(i10, i11)];
            t.c(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = (Object[]) objArr2;
        }
        return objArr;
    }

    private final Object[] u(Object[] objArr, int i10, int i11, Object obj, e eVar) {
        Object[] objArrCopyOf;
        int iA = n.a(i11, i10);
        if (i10 == 0) {
            if (iA == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                t.d(objArrCopyOf, "copyOf(...)");
            }
            z8.n.k(objArr, objArrCopyOf, iA + 1, iA, 31);
            eVar.b(objArr[31]);
            objArrCopyOf[iA] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        t.d(objArrCopyOf2, "copyOf(...)");
        int i12 = i10 - 5;
        Object obj2 = objArr[iA];
        t.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iA] = u((Object[]) obj2, i12, i11, obj, eVar);
        while (true) {
            iA++;
            if (iA >= 32 || objArrCopyOf2[iA] == null) {
                break;
            }
            Object obj3 = objArr[iA];
            t.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iA] = u((Object[]) obj3, i12, 0, eVar.a(), eVar);
        }
        return objArrCopyOf2;
    }

    private final f v(Object[] objArr, int i10, Object obj) {
        int size = size() - C();
        Object[] objArrCopyOf = Arrays.copyOf(this.f6002r, 32);
        t.d(objArrCopyOf, "copyOf(...)");
        if (size < 32) {
            z8.n.k(this.f6002r, objArrCopyOf, i10 + 1, i10, size);
            objArrCopyOf[i10] = obj;
            return new f(objArr, objArrCopyOf, size() + 1, this.f6004t);
        }
        Object[] objArr2 = this.f6002r;
        Object obj2 = objArr2[31];
        z8.n.k(objArr2, objArrCopyOf, i10 + 1, i10, size - 1);
        objArrCopyOf[i10] = obj;
        return y(objArr, objArrCopyOf, n.c(obj2));
    }

    private final Object[] w(Object[] objArr, int i10, int i11, e eVar) {
        Object[] objArrW;
        int iA = n.a(i11, i10);
        if (i10 == 5) {
            eVar.b(objArr[iA]);
            objArrW = null;
        } else {
            Object obj = objArr[iA];
            t.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrW = w((Object[]) obj, i10 - 5, i11, eVar);
        }
        if (objArrW == null && iA == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        t.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[iA] = objArrW;
        return objArrCopyOf;
    }

    private final a1.f x(Object[] objArr, int i10, int i11) {
        if (i11 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                t.d(objArr, "copyOf(...)");
            }
            return new l(objArr);
        }
        e eVar = new e(null);
        Object[] objArrW = w(objArr, i11, i10 - 1, eVar);
        t.b(objArrW);
        Object objA = eVar.a();
        t.c(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) objA;
        if (objArrW[1] != null) {
            return new f(objArrW, objArr2, i10, i11);
        }
        Object obj = objArrW[0];
        t.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new f((Object[]) obj, objArr2, i10, i11 - 5);
    }

    private final f y(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i10 = this.f6004t;
        if (size <= (1 << i10)) {
            return new f(z(objArr, i10, objArr2), objArr3, size() + 1, this.f6004t);
        }
        Object[] objArrC = n.c(objArr);
        int i11 = this.f6004t + 5;
        return new f(z(objArrC, i11, objArr2), objArr3, size() + 1, i11);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    private final Object[] z(Object[] objArr, int i10, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iA = n.a(size() - 1, i10);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            t.d(objArrCopyOf, "copyOf(...)");
            if (objArrCopyOf == null) {
                objArrCopyOf = new Object[32];
            }
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i10 == 5) {
            objArrCopyOf[iA] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iA] = z((Object[]) objArrCopyOf[iA], i10 - 5, objArr2);
        return objArrCopyOf;
    }

    public a1.f addPersistent(Object obj) {
        int size = size() - C();
        if (size >= 32) {
            return y(this.f6001q, this.f6002r, n.c(obj));
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f6002r, 32);
        t.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[size] = obj;
        return new f(this.f6001q, objArrCopyOf, size() + 1, this.f6004t);
    }

    @Override // a1.f
    public a1.f g(int i10) {
        e1.d.a(i10, size());
        int iC = C();
        return i10 >= iC ? B(this.f6001q, iC, this.f6004t, i10 - iC) : B(A(this.f6001q, this.f6004t, i10, new e(this.f6002r[0])), iC, this.f6004t, 0);
    }

    @Override // z8.d, java.util.List
    public Object get(int i10) {
        e1.d.a(i10, size());
        return s(i10)[i10 & 31];
    }

    @Override // z8.b
    public int h() {
        return this.f6003s;
    }

    @Override // z8.d, java.util.List
    public ListIterator listIterator(int i10) {
        e1.d.b(i10, size());
        return new i(this.f6001q, this.f6002r, i10, size(), (this.f6004t / 5) + 1);
    }

    @Override // a1.f
    public a1.f q(l9.l lVar) {
        h hVarBuilder = builder();
        hVarBuilder.Q(lVar);
        return hVarBuilder.build();
    }

    @Override // z8.d, java.util.List, a1.f
    public a1.f set(int i10, Object obj) {
        e1.d.a(i10, size());
        if (C() > i10) {
            return new f(D(this.f6001q, this.f6004t, i10, obj), this.f6002r, size(), this.f6004t);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f6002r, 32);
        t.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10 & 31] = obj;
        return new f(this.f6001q, objArrCopyOf, size(), this.f6004t);
    }

    @Override // a1.f
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public h builder() {
        return new h(this, this.f6001q, this.f6002r, this.f6004t);
    }

    public a1.f addPersistent(int i10, Object obj) {
        e1.d.b(i10, size());
        if (i10 == size()) {
            return addPersistent(obj);
        }
        int iC = C();
        if (i10 >= iC) {
            return v(this.f6001q, i10 - iC, obj);
        }
        e eVar = new e(null);
        return v(u(this.f6001q, this.f6004t, i10, obj, eVar), 0, eVar.a());
    }
}
