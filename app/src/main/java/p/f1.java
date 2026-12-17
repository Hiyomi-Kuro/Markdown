package p;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class f1 implements Cloneable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ boolean f15287p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ int[] f15288q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object[] f15289r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ int f15290s;

    public f1() {
        this(0, 1, null);
    }

    public void a(int i10, Object obj) {
        int i11 = this.f15290s;
        if (i11 != 0 && i10 <= this.f15288q[i11 - 1]) {
            l(i10, obj);
            return;
        }
        if (this.f15287p && i11 >= this.f15288q.length) {
            g1.e(this);
        }
        int i12 = this.f15290s;
        if (i12 >= this.f15288q.length) {
            int iE = __nativeprobe.QArrayBridge.nextArraySize(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f15288q, iE);
            m9.t.d(iArrCopyOf, "copyOf(...)");
            this.f15288q = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f15289r, iE);
            m9.t.d(objArrCopyOf, "copyOf(...)");
            this.f15289r = objArrCopyOf;
        }
        this.f15288q[i12] = i10;
        this.f15289r[i12] = obj;
        this.f15290s = i12 + 1;
    }

    public void b() {
        int i10 = this.f15290s;
        Object[] objArr = this.f15289r;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f15290s = 0;
        this.f15287p = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f1 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        m9.t.c(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        f1 f1Var = (f1) objClone;
        f1Var.f15288q = (int[]) this.f15288q.clone();
        f1Var.f15289r = (Object[]) this.f15289r.clone();
        return f1Var;
    }

    public boolean d(int i10) {
        return i(i10) >= 0;
    }

    public Object f(int i10) {
        return g1.c(this, i10);
    }

    public Object g(int i10, Object obj) {
        return g1.d(this, i10, obj);
    }

    public int i(int i10) {
        if (this.f15287p) {
            g1.e(this);
        }
        return __nativeprobe.QArrayBridge.indexOfHash(this.f15288q, this.f15290s, i10);
    }

    public int j(Object obj) {
        if (this.f15287p) {
            g1.e(this);
        }
        int i10 = this.f15290s;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f15289r[i11] == obj) {
                return i11;
            }
        }
        return -1;
    }

    public int k(int i10) {
        if (this.f15287p) {
            g1.e(this);
        }
        return this.f15288q[i10];
    }

    public void l(int i10, Object obj) {
        int iA = __nativeprobe.QArrayBridge.indexOfHash(this.f15288q, this.f15290s, i10);
        if (iA >= 0) {
            this.f15289r[iA] = obj;
            return;
        }
        int i11 = ~iA;
        if (i11 < this.f15290s && this.f15289r[i11] == g1.b()) {
            this.f15288q[i11] = i10;
            this.f15289r[i11] = obj;
            return;
        }
        if (this.f15287p && this.f15290s >= this.f15288q.length) {
            g1.e(this);
            i11 = ~__nativeprobe.QArrayBridge.indexOfHash(this.f15288q, this.f15290s, i10);
        }
        int i12 = this.f15290s;
        if (i12 >= this.f15288q.length) {
            int iE = __nativeprobe.QArrayBridge.nextArraySize(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f15288q, iE);
            m9.t.d(iArrCopyOf, "copyOf(...)");
            this.f15288q = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f15289r, iE);
            m9.t.d(objArrCopyOf, "copyOf(...)");
            this.f15289r = objArrCopyOf;
        }
        int i13 = this.f15290s;
        if (i13 - i11 != 0) {
            int[] iArr = this.f15288q;
            int i14 = i11 + 1;
            z8.n.i(iArr, iArr, i14, i11, i13);
            Object[] objArr = this.f15289r;
            z8.n.k(objArr, objArr, i14, i11, this.f15290s);
        }
        this.f15288q[i11] = i10;
        this.f15289r[i11] = obj;
        this.f15290s++;
    }

    public int m() {
        if (this.f15287p) {
            g1.e(this);
        }
        return this.f15290s;
    }

    public Object n(int i10) {
        if (this.f15287p) {
            g1.e(this);
        }
        Object[] objArr = this.f15289r;
        if (i10 < objArr.length) {
            return objArr[i10];
        }
        e eVar = e.f15272a;
        throw new ArrayIndexOutOfBoundsException();
    }

    public String toString() {
        if (m() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f15290s * 28);
        sb2.append('{');
        int i10 = this.f15290s;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(k(i11));
            sb2.append('=');
            Object objN = n(i11);
            if (objN != this) {
                sb2.append(objN);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        m9.t.d(string, "toString(...)");
        return string;
    }

    public f1(int i10) {
        if (i10 == 0) {
            this.f15288q = __nativeprobe.QArrayBridge.emptyIntKeys();
            this.f15289r = __nativeprobe.QArrayBridge.emptyObjectValues();
        } else {
            int iE = __nativeprobe.QArrayBridge.nextArraySize(i10);
            this.f15288q = new int[iE];
            this.f15289r = new Object[iE];
        }
    }

    public /* synthetic */ f1(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
