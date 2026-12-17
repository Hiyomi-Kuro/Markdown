package p;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class e1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int[] f15273p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object[] f15274q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f15275r;

    public e1() {
        this(0, 1, null);
    }

    private final int c(Object obj, int i10) {
        int i11 = this.f15275r;
        if (i11 == 0) {
            return -1;
        }
        int iA = __nativeprobe.QArrayBridge.indexOfHash(this.f15273p, i11, i10);
        if (iA < 0 || m9.t.a(obj, this.f15274q[iA << 1])) {
            return iA;
        }
        int i12 = iA + 1;
        while (i12 < i11 && this.f15273p[i12] == i10) {
            if (m9.t.a(obj, this.f15274q[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iA - 1; i13 >= 0 && this.f15273p[i13] == i10; i13--) {
            if (m9.t.a(obj, this.f15274q[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    private final int e() {
        int i10 = this.f15275r;
        if (i10 == 0) {
            return -1;
        }
        int iA = __nativeprobe.QArrayBridge.indexOfHash(this.f15273p, i10, 0);
        if (iA < 0 || this.f15274q[iA << 1] == null) {
            return iA;
        }
        int i11 = iA + 1;
        while (i11 < i10 && this.f15273p[i11] == 0) {
            if (this.f15274q[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iA - 1; i12 >= 0 && this.f15273p[i12] == 0; i12--) {
            if (this.f15274q[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public final int a(Object obj) {
        int i10 = this.f15275r * 2;
        Object[] objArr = this.f15274q;
        if (obj == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (m9.t.a(obj, objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public void b(int i10) {
        int i11 = this.f15275r;
        int[] iArr = this.f15273p;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            m9.t.d(iArrCopyOf, "copyOf(...)");
            this.f15273p = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f15274q, i10 * 2);
            m9.t.d(objArrCopyOf, "copyOf(...)");
            this.f15274q = objArrCopyOf;
        }
        if (this.f15275r != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        if (this.f15275r > 0) {
            this.f15273p = __nativeprobe.QArrayBridge.emptyIntKeys();
            this.f15274q = __nativeprobe.QArrayBridge.emptyObjectValues();
            this.f15275r = 0;
        }
        if (this.f15275r > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public int d(Object obj) {
        return obj == null ? e() : c(obj, obj.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof e1) {
                if (size() != ((e1) obj).size()) {
                    return false;
                }
                e1 e1Var = (e1) obj;
                int i10 = this.f15275r;
                for (int i11 = 0; i11 < i10; i11++) {
                    Object objF = f(i11);
                    Object objJ = j(i11);
                    Object obj2 = e1Var.get(objF);
                    if (objJ == null) {
                        if (obj2 != null || !e1Var.containsKey(objF)) {
                            return false;
                        }
                    } else if (!m9.t.a(objJ, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.f15275r;
            for (int i13 = 0; i13 < i12; i13++) {
                Object objF2 = f(i13);
                Object objJ2 = j(i13);
                Object obj3 = ((Map) obj).get(objF2);
                if (objJ2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objF2)) {
                        return false;
                    }
                } else if (!m9.t.a(objJ2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public Object f(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f15275r) {
            z10 = true;
        }
        if (!z10) {
            q.d.a("Expected index to be within 0..size()-1, but was " + i10);
        }
        return this.f15274q[i10 << 1];
    }

    public void g(e1 e1Var) {
        m9.t.e(e1Var, "map");
        int i10 = e1Var.f15275r;
        b(this.f15275r + i10);
        if (this.f15275r != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(e1Var.f(i11), e1Var.j(i11));
            }
        } else if (i10 > 0) {
            z8.n.i(e1Var.f15273p, this.f15273p, 0, 0, i10);
            z8.n.k(e1Var.f15274q, this.f15274q, 0, 0, i10 << 1);
            this.f15275r = i10;
        }
    }

    public Object get(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return this.f15274q[(iD << 1) + 1];
        }
        return null;
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int iD = d(obj);
        return iD >= 0 ? this.f15274q[(iD << 1) + 1] : obj2;
    }

    public Object h(int i10) {
        if (!(i10 >= 0 && i10 < this.f15275r)) {
            q.d.a("Expected index to be within 0..size()-1, but was " + i10);
        }
        Object[] objArr = this.f15274q;
        int i11 = i10 << 1;
        Object obj = objArr[i11 + 1];
        int i12 = this.f15275r;
        if (i12 <= 1) {
            clear();
            return obj;
        }
        int i13 = i12 - 1;
        int[] iArr = this.f15273p;
        if (iArr.length <= 8 || i12 >= iArr.length / 3) {
            if (i10 < i13) {
                int i14 = i10 + 1;
                z8.n.i(iArr, iArr, i10, i14, i12);
                Object[] objArr2 = this.f15274q;
                z8.n.k(objArr2, objArr2, i11, i14 << 1, i12 << 1);
            }
            Object[] objArr3 = this.f15274q;
            int i15 = i13 << 1;
            objArr3[i15] = null;
            objArr3[i15 + 1] = null;
        } else {
            int i16 = i12 > 8 ? i12 + (i12 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i16);
            m9.t.d(iArrCopyOf, "copyOf(...)");
            this.f15273p = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f15274q, i16 << 1);
            m9.t.d(objArrCopyOf, "copyOf(...)");
            this.f15274q = objArrCopyOf;
            if (i12 != this.f15275r) {
                throw new ConcurrentModificationException();
            }
            if (i10 > 0) {
                z8.n.i(iArr, this.f15273p, 0, 0, i10);
                z8.n.k(objArr, this.f15274q, 0, 0, i11);
            }
            if (i10 < i13) {
                int i17 = i10 + 1;
                z8.n.i(iArr, this.f15273p, i10, i17, i12);
                z8.n.k(objArr, this.f15274q, i11, i17 << 1, i12 << 1);
            }
        }
        if (i12 != this.f15275r) {
            throw new ConcurrentModificationException();
        }
        this.f15275r = i13;
        return obj;
    }

    public int hashCode() {
        int[] iArr = this.f15273p;
        Object[] objArr = this.f15274q;
        int i10 = this.f15275r;
        int i11 = 1;
        int i12 = 0;
        int iHashCode = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return iHashCode;
    }

    public Object i(int i10, Object obj) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f15275r) {
            z10 = true;
        }
        if (!z10) {
            q.d.a("Expected index to be within 0..size()-1, but was " + i10);
        }
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f15274q;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    public boolean isEmpty() {
        return this.f15275r <= 0;
    }

    public Object j(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f15275r) {
            z10 = true;
        }
        if (!z10) {
            q.d.a("Expected index to be within 0..size()-1, but was " + i10);
        }
        return this.f15274q[(i10 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i10 = this.f15275r;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iC = obj != null ? c(obj, iHashCode) : e();
        if (iC >= 0) {
            int i11 = (iC << 1) + 1;
            Object[] objArr = this.f15274q;
            Object obj3 = objArr[i11];
            objArr[i11] = obj2;
            return obj3;
        }
        int i12 = ~iC;
        int[] iArr = this.f15273p;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            m9.t.d(iArrCopyOf, "copyOf(...)");
            this.f15273p = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f15274q, i13 << 1);
            m9.t.d(objArrCopyOf, "copyOf(...)");
            this.f15274q = objArrCopyOf;
            if (i10 != this.f15275r) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.f15273p;
            int i14 = i12 + 1;
            z8.n.i(iArr2, iArr2, i14, i12, i10);
            Object[] objArr2 = this.f15274q;
            z8.n.k(objArr2, objArr2, i14 << 1, i12 << 1, this.f15275r << 1);
        }
        int i15 = this.f15275r;
        if (i10 == i15) {
            int[] iArr3 = this.f15273p;
            if (i12 < iArr3.length) {
                iArr3[i12] = iHashCode;
                Object[] objArr3 = this.f15274q;
                int i16 = i12 << 1;
                objArr3[i16] = obj;
                objArr3[i16 + 1] = obj2;
                this.f15275r = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return h(iD);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD >= 0) {
            return i(iD, obj2);
        }
        return null;
    }

    public int size() {
        return this.f15275r;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f15275r * 28);
        sb2.append('{');
        int i10 = this.f15275r;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object objF = f(i11);
            if (objF != sb2) {
                sb2.append(objF);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object objJ = j(i11);
            if (objJ != sb2) {
                sb2.append(objJ);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        m9.t.d(string, "toString(...)");
        return string;
    }

    public e1(int i10) {
        this.f15273p = i10 == 0 ? __nativeprobe.QArrayBridge.emptyIntKeys() : new int[i10];
        this.f15274q = i10 == 0 ? __nativeprobe.QArrayBridge.emptyObjectValues() : new Object[i10 << 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0 || !m9.t.a(obj2, j(iD))) {
            return false;
        }
        h(iD);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int iD = d(obj);
        if (iD < 0 || !m9.t.a(obj2, j(iD))) {
            return false;
        }
        i(iD, obj3);
        return true;
    }

    public /* synthetic */ e1(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    public e1(e1 e1Var) {
        this(0, 1, null);
        if (e1Var != null) {
            g(e1Var);
        }
    }
}
