package androidx.glance.appwidget.protobuf;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f1 f4699f = new f1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f4701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f4702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4704e;

    private f1() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i10) {
        int[] iArr = this.f4701b;
        if (i10 > iArr.length) {
            int i11 = this.f4700a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f4701b = Arrays.copyOf(iArr, i10);
            this.f4702c = Arrays.copyOf(this.f4702c, i10);
        }
    }

    public static f1 c() {
        return f4699f;
    }

    private static int f(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    private static int g(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    static f1 j(f1 f1Var, f1 f1Var2) {
        int i10 = f1Var.f4700a + f1Var2.f4700a;
        int[] iArrCopyOf = Arrays.copyOf(f1Var.f4701b, i10);
        System.arraycopy(f1Var2.f4701b, 0, iArrCopyOf, f1Var.f4700a, f1Var2.f4700a);
        Object[] objArrCopyOf = Arrays.copyOf(f1Var.f4702c, i10);
        System.arraycopy(f1Var2.f4702c, 0, objArrCopyOf, f1Var.f4700a, f1Var2.f4700a);
        return new f1(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static f1 k() {
        return new f1();
    }

    private static boolean l(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    private static void q(int i10, Object obj, k1 k1Var) {
        int iA = j1.a(i10);
        int iB = j1.b(i10);
        if (iB == 0) {
            k1Var.n(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            k1Var.h(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            k1Var.L(iA, (f) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(v.e());
            }
            k1Var.d(iA, ((Integer) obj).intValue());
        } else if (k1Var.i() == k1.a.ASCENDING) {
            k1Var.q(iA);
            ((f1) obj).r(k1Var);
            k1Var.B(iA);
        } else {
            k1Var.B(iA);
            ((f1) obj).r(k1Var);
            k1Var.q(iA);
        }
    }

    void a() {
        if (!this.f4704e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iO;
        int i10 = this.f4703d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f4700a; i12++) {
            int i13 = this.f4701b[i12];
            int iA = j1.a(i13);
            int iB = j1.b(i13);
            if (iB == 0) {
                iO = i.O(iA, ((Long) this.f4702c[i12]).longValue());
            } else if (iB == 1) {
                iO = i.m(iA, ((Long) this.f4702c[i12]).longValue());
            } else if (iB == 2) {
                iO = i.e(iA, (f) this.f4702c[i12]);
            } else if (iB == 3) {
                iO = (i.L(iA) * 2) + ((f1) this.f4702c[i12]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(v.e());
                }
                iO = i.k(iA, ((Integer) this.f4702c[i12]).intValue());
            }
            i11 += iO;
        }
        this.f4703d = i11;
        return i11;
    }

    public int e() {
        int i10 = this.f4703d;
        if (i10 != -1) {
            return i10;
        }
        int iA = 0;
        for (int i11 = 0; i11 < this.f4700a; i11++) {
            iA += i.A(j1.a(this.f4701b[i11]), (f) this.f4702c[i11]);
        }
        this.f4703d = iA;
        return iA;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        int i10 = this.f4700a;
        return i10 == f1Var.f4700a && o(this.f4701b, f1Var.f4701b, i10) && l(this.f4702c, f1Var.f4702c, this.f4700a);
    }

    public void h() {
        if (this.f4704e) {
            this.f4704e = false;
        }
    }

    public int hashCode() {
        int i10 = this.f4700a;
        return ((((527 + i10) * 31) + f(this.f4701b, i10)) * 31) + g(this.f4702c, this.f4700a);
    }

    f1 i(f1 f1Var) {
        if (f1Var.equals(c())) {
            return this;
        }
        a();
        int i10 = this.f4700a + f1Var.f4700a;
        b(i10);
        System.arraycopy(f1Var.f4701b, 0, this.f4701b, this.f4700a, f1Var.f4700a);
        System.arraycopy(f1Var.f4702c, 0, this.f4702c, this.f4700a, f1Var.f4700a);
        this.f4700a = i10;
        return this;
    }

    final void m(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f4700a; i11++) {
            l0.d(sb2, i10, String.valueOf(j1.a(this.f4701b[i11])), this.f4702c[i11]);
        }
    }

    void n(int i10, Object obj) {
        a();
        b(this.f4700a + 1);
        int[] iArr = this.f4701b;
        int i11 = this.f4700a;
        iArr[i11] = i10;
        this.f4702c[i11] = obj;
        this.f4700a = i11 + 1;
    }

    void p(k1 k1Var) {
        if (k1Var.i() == k1.a.DESCENDING) {
            for (int i10 = this.f4700a - 1; i10 >= 0; i10--) {
                k1Var.c(j1.a(this.f4701b[i10]), this.f4702c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f4700a; i11++) {
            k1Var.c(j1.a(this.f4701b[i11]), this.f4702c[i11]);
        }
    }

    public void r(k1 k1Var) {
        if (this.f4700a == 0) {
            return;
        }
        if (k1Var.i() == k1.a.ASCENDING) {
            for (int i10 = 0; i10 < this.f4700a; i10++) {
                q(this.f4701b[i10], this.f4702c[i10], k1Var);
            }
            return;
        }
        for (int i11 = this.f4700a - 1; i11 >= 0; i11--) {
            q(this.f4701b[i11], this.f4702c[i11], k1Var);
        }
    }

    private f1(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f4703d = -1;
        this.f4700a = i10;
        this.f4701b = iArr;
        this.f4702c = objArr;
        this.f4704e = z10;
    }
}
