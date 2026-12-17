package p;

import java.util.Arrays;
import q.a;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class x implements Cloneable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ boolean f15409p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ long[] f15410q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object[] f15411r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ int f15412s;

    public x() {
        this(0, 1, null);
    }

    public void a(long j10, Object obj) {
        int i10 = this.f15412s;
        if (i10 != 0 && j10 <= this.f15410q[i10 - 1]) {
            l(j10, obj);
            return;
        }
        if (this.f15409p) {
            long[] jArr = this.f15410q;
            if (i10 >= jArr.length) {
                Object[] objArr = this.f15411r;
                int i11 = 0;
                for (int i12 = 0; i12 < i10; i12++) {
                    Object obj2 = objArr[i12];
                    if (obj2 != y.a()) {
                        if (i12 != i11) {
                            jArr[i11] = jArr[i12];
                            objArr[i11] = obj2;
                            objArr[i12] = null;
                        }
                        i11++;
                    }
                }
                this.f15409p = false;
                this.f15412s = i11;
            }
        }
        int i13 = this.f15412s;
        if (i13 >= this.f15410q.length) {
            int iF = a.f(i13 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f15410q, iF);
            m9.t.d(jArrCopyOf, "copyOf(...)");
            this.f15410q = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f15411r, iF);
            m9.t.d(objArrCopyOf, "copyOf(...)");
            this.f15411r = objArrCopyOf;
        }
        this.f15410q[i13] = j10;
        this.f15411r[i13] = obj;
        this.f15412s = i13 + 1;
    }

    public void b() {
        int i10 = this.f15412s;
        Object[] objArr = this.f15411r;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f15412s = 0;
        this.f15409p = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public x clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        m9.t.c(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        x xVar = (x) objClone;
        xVar.f15410q = (long[]) this.f15410q.clone();
        xVar.f15411r = (Object[]) this.f15411r.clone();
        return xVar;
    }

    public boolean d(long j10) {
        return i(j10) >= 0;
    }

    public Object f(long j10) {
        int iB = a.b(this.f15410q, this.f15412s, j10);
        if (iB < 0 || this.f15411r[iB] == y.a()) {
            return null;
        }
        return this.f15411r[iB];
    }

    public Object g(long j10, Object obj) {
        int iB = a.b(this.f15410q, this.f15412s, j10);
        return (iB < 0 || this.f15411r[iB] == y.a()) ? obj : this.f15411r[iB];
    }

    public int i(long j10) {
        if (this.f15409p) {
            int i10 = this.f15412s;
            long[] jArr = this.f15410q;
            Object[] objArr = this.f15411r;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != y.a()) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f15409p = false;
            this.f15412s = i11;
        }
        return a.b(this.f15410q, this.f15412s, j10);
    }

    public boolean j() {
        return o() == 0;
    }

    public long k(int i10) {
        if (!(i10 >= 0 && i10 < this.f15412s)) {
            q.d.a("Expected index to be within 0..size()-1, but was " + i10);
        }
        if (this.f15409p) {
            int i11 = this.f15412s;
            long[] jArr = this.f15410q;
            Object[] objArr = this.f15411r;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != y.a()) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f15409p = false;
            this.f15412s = i12;
        }
        return this.f15410q[i10];
    }

    public void l(long j10, Object obj) {
        int iB = a.b(this.f15410q, this.f15412s, j10);
        if (iB >= 0) {
            this.f15411r[iB] = obj;
            return;
        }
        int i10 = ~iB;
        if (i10 < this.f15412s && this.f15411r[i10] == y.a()) {
            this.f15410q[i10] = j10;
            this.f15411r[i10] = obj;
            return;
        }
        if (this.f15409p) {
            int i11 = this.f15412s;
            long[] jArr = this.f15410q;
            if (i11 >= jArr.length) {
                Object[] objArr = this.f15411r;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj2 = objArr[i13];
                    if (obj2 != y.a()) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj2;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.f15409p = false;
                this.f15412s = i12;
                i10 = ~a.b(this.f15410q, i12, j10);
            }
        }
        int i14 = this.f15412s;
        if (i14 >= this.f15410q.length) {
            int iF = a.f(i14 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f15410q, iF);
            m9.t.d(jArrCopyOf, "copyOf(...)");
            this.f15410q = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f15411r, iF);
            m9.t.d(objArrCopyOf, "copyOf(...)");
            this.f15411r = objArrCopyOf;
        }
        int i15 = this.f15412s;
        if (i15 - i10 != 0) {
            long[] jArr2 = this.f15410q;
            int i16 = i10 + 1;
            z8.n.j(jArr2, jArr2, i16, i10, i15);
            Object[] objArr2 = this.f15411r;
            z8.n.k(objArr2, objArr2, i16, i10, this.f15412s);
        }
        this.f15410q[i10] = j10;
        this.f15411r[i10] = obj;
        this.f15412s++;
    }

    public void m(long j10) {
        int iB = a.b(this.f15410q, this.f15412s, j10);
        if (iB < 0 || this.f15411r[iB] == y.a()) {
            return;
        }
        this.f15411r[iB] = y.a();
        this.f15409p = true;
    }

    public void n(int i10) {
        if (this.f15411r[i10] != y.a()) {
            this.f15411r[i10] = y.a();
            this.f15409p = true;
        }
    }

    public int o() {
        if (this.f15409p) {
            int i10 = this.f15412s;
            long[] jArr = this.f15410q;
            Object[] objArr = this.f15411r;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != y.a()) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f15409p = false;
            this.f15412s = i11;
        }
        return this.f15412s;
    }

    public Object p(int i10) {
        if (!(i10 >= 0 && i10 < this.f15412s)) {
            q.d.a("Expected index to be within 0..size()-1, but was " + i10);
        }
        if (this.f15409p) {
            int i11 = this.f15412s;
            long[] jArr = this.f15410q;
            Object[] objArr = this.f15411r;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != y.a()) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f15409p = false;
            this.f15412s = i12;
        }
        return this.f15411r[i10];
    }

    public String toString() {
        if (o() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f15412s * 28);
        sb2.append('{');
        int i10 = this.f15412s;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(k(i11));
            sb2.append('=');
            Object objP = p(i11);
            if (objP != sb2) {
                sb2.append(objP);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        m9.t.d(string, "toString(...)");
        return string;
    }

    public x(int i10) {
        if (i10 == 0) {
            this.f15410q = a.f16594b;
            this.f15411r = a.f16595c;
        } else {
            int iF = a.f(i10);
            this.f15410q = new long[iF];
            this.f15411r = new Object[iF];
        }
    }

    public /* synthetic */ x(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
