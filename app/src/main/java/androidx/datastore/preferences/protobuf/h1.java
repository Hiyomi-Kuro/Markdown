package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h1 f4006f = new h1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f4008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f4009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4011e;

    private h1() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i10) {
        int[] iArr = this.f4008b;
        if (i10 > iArr.length) {
            int i11 = this.f4007a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f4008b = Arrays.copyOf(iArr, i10);
            this.f4009c = Arrays.copyOf(this.f4009c, i10);
        }
    }

    public static h1 c() {
        return f4006f;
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

    static h1 j(h1 h1Var, h1 h1Var2) {
        int i10 = h1Var.f4007a + h1Var2.f4007a;
        int[] iArrCopyOf = Arrays.copyOf(h1Var.f4008b, i10);
        System.arraycopy(h1Var2.f4008b, 0, iArrCopyOf, h1Var.f4007a, h1Var2.f4007a);
        Object[] objArrCopyOf = Arrays.copyOf(h1Var.f4009c, i10);
        System.arraycopy(h1Var2.f4009c, 0, objArrCopyOf, h1Var.f4007a, h1Var2.f4007a);
        return new h1(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static h1 k() {
        return new h1();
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

    private static void q(int i10, Object obj, m1 m1Var) throws java.io.IOException {
        int iA = l1.a(i10);
        int iB = l1.b(i10);
        if (iB == 0) {
            m1Var.n(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            m1Var.h(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            m1Var.L(iA, (f) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(v.e());
            }
            m1Var.d(iA, ((Integer) obj).intValue());
        } else if (m1Var.i() == m1.a.ASCENDING) {
            m1Var.q(iA);
            ((h1) obj).r(m1Var);
            m1Var.B(iA);
        } else {
            m1Var.B(iA);
            ((h1) obj).r(m1Var);
            m1Var.q(iA);
        }
    }

    void a() {
        if (!this.f4011e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iR;
        int i10 = this.f4010d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f4007a; i12++) {
            int i13 = this.f4008b[i12];
            int iA = l1.a(i13);
            int iB = l1.b(i13);
            if (iB == 0) {
                iR = i.R(iA, ((Long) this.f4009c[i12]).longValue());
            } else if (iB == 1) {
                iR = i.n(iA, ((Long) this.f4009c[i12]).longValue());
            } else if (iB == 2) {
                iR = i.f(iA, (f) this.f4009c[i12]);
            } else if (iB == 3) {
                iR = (i.O(iA) * 2) + ((h1) this.f4009c[i12]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(v.e());
                }
                iR = i.l(iA, ((Integer) this.f4009c[i12]).intValue());
            }
            i11 += iR;
        }
        this.f4010d = i11;
        return i11;
    }

    public int e() {
        int i10 = this.f4010d;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.f4007a; i11++) {
            iD += i.D(l1.a(this.f4008b[i11]), (f) this.f4009c[i11]);
        }
        this.f4010d = iD;
        return iD;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        int i10 = this.f4007a;
        return i10 == h1Var.f4007a && o(this.f4008b, h1Var.f4008b, i10) && l(this.f4009c, h1Var.f4009c, this.f4007a);
    }

    public void h() {
        if (this.f4011e) {
            this.f4011e = false;
        }
    }

    public int hashCode() {
        int i10 = this.f4007a;
        return ((((527 + i10) * 31) + f(this.f4008b, i10)) * 31) + g(this.f4009c, this.f4007a);
    }

    h1 i(h1 h1Var) {
        if (h1Var.equals(c())) {
            return this;
        }
        a();
        int i10 = this.f4007a + h1Var.f4007a;
        b(i10);
        System.arraycopy(h1Var.f4008b, 0, this.f4008b, this.f4007a, h1Var.f4007a);
        System.arraycopy(h1Var.f4009c, 0, this.f4009c, this.f4007a, h1Var.f4007a);
        this.f4007a = i10;
        return this;
    }

    final void m(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f4007a; i11++) {
            m0.d(sb2, i10, String.valueOf(l1.a(this.f4008b[i11])), this.f4009c[i11]);
        }
    }

    void n(int i10, Object obj) {
        a();
        b(this.f4007a + 1);
        int[] iArr = this.f4008b;
        int i11 = this.f4007a;
        iArr[i11] = i10;
        this.f4009c[i11] = obj;
        this.f4007a = i11 + 1;
    }

    void p(m1 m1Var) throws java.io.IOException {
        if (m1Var.i() == m1.a.DESCENDING) {
            for (int i10 = this.f4007a - 1; i10 >= 0; i10--) {
                m1Var.c(l1.a(this.f4008b[i10]), this.f4009c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f4007a; i11++) {
            m1Var.c(l1.a(this.f4008b[i11]), this.f4009c[i11]);
        }
    }

    public void r(m1 m1Var) throws java.io.IOException {
        if (this.f4007a == 0) {
            return;
        }
        if (m1Var.i() == m1.a.ASCENDING) {
            for (int i10 = 0; i10 < this.f4007a; i10++) {
                q(this.f4008b[i10], this.f4009c[i10], m1Var);
            }
            return;
        }
        for (int i11 = this.f4007a - 1; i11 >= 0; i11--) {
            q(this.f4008b[i11], this.f4009c[i11], m1Var);
        }
    }

    private h1(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f4010d = -1;
        this.f4007a = i10;
        this.f4008b = iArr;
        this.f4009c = objArr;
        this.f4011e = z10;
    }
}
