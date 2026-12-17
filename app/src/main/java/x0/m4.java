package x0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m4 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f22728y = new a(null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f22729z = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j4 f22730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f22731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f22732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList f22733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap f22734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p.f0 f22735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f22737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22738i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22739j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f22741l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22742m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22743n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22744o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private p.f0 f22748s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f22749t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f22750u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f22752w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p.e0 f22753x;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final i1 f22745p = new i1();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i1 f22746q = new i1();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final i1 f22747r = new i1();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f22751v = -1;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final Object[] k(m4 m4Var) {
        return m4Var.f22732c;
    }

    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List b(m4 m4Var, int i10, m4 m4Var2, boolean z10, boolean z11, boolean z12) {
            boolean zK0;
            List listL;
            int iH0 = m4Var.h0(i10);
            int i11 = i10 + iH0;
            int iN = m4Var.N(i10);
            int iN2 = m4Var.N(i11);
            int i12 = iN2 - iN;
            boolean zK = m4Var.K(i10);
            m4Var2.m0(iH0);
            m4Var2.n0(i12, m4Var2.Z());
            if (m4Var.f22736g < i11) {
                m4Var.v0(i11);
            }
            if (m4Var.f22740k < iN2) {
                m4Var.x0(iN2, i11);
            }
            int[] iArr = m4Var2.f22731b;
            int iZ = m4Var2.Z();
            int i13 = iZ * 5;
            z8.n.i(m4Var.f22731b, iArr, i13, i10 * 5, i11 * 5);
            Object[] objArr = m4Var2.f22732c;
            int i14 = m4Var2.f22738i;
            System.arraycopy(m4Var.f22732c, iN, objArr, i14, i12);
            int iA0 = m4Var2.a0();
            iArr[i13 + 2] = iA0;
            int i15 = iZ - i10;
            int i16 = iZ + iH0;
            int iO = i14 - m4Var2.O(iArr, iZ);
            int i17 = m4Var2.f22742m;
            int i18 = m4Var2.f22741l;
            int length = objArr.length;
            int i19 = i17;
            int i20 = iZ;
            while (true) {
                zK0 = false;
                if (i20 >= i16) {
                    break;
                }
                if (i20 != iZ) {
                    int i21 = (i20 * 5) + 2;
                    iArr[i21] = iArr[i21] + i15;
                }
                int[] iArr2 = iArr;
                iArr2[(i20 * 5) + 4] = m4Var2.Q(m4Var2.O(iArr, i20) + iO, i19 < i20 ? 0 : m4Var2.f22740k, i18, length);
                if (i20 == i19) {
                    i19++;
                }
                i20++;
                iZ = iZ;
                iArr = iArr2;
            }
            int[] iArr3 = iArr;
            m4Var2.f22742m = i19;
            int iQ = l4.q(m4Var.f22733d, i10, m4Var.b0());
            int iQ2 = l4.q(m4Var.f22733d, i11, m4Var.b0());
            if (iQ < iQ2) {
                ArrayList arrayList = m4Var.f22733d;
                ArrayList arrayList2 = new ArrayList(iQ2 - iQ);
                for (int i22 = iQ; i22 < iQ2; i22++) {
                    b bVar = (b) arrayList.get(i22);
                    bVar.c(bVar.a() + i15);
                    arrayList2.add(bVar);
                }
                m4Var2.f22733d.addAll(l4.q(m4Var2.f22733d, m4Var2.Z(), m4Var2.b0()), arrayList2);
                arrayList.subList(iQ, iQ2).clear();
                listL = arrayList2;
            } else {
                listL = z8.u.l();
            }
            if (!listL.isEmpty()) {
                HashMap map = m4Var.f22734e;
                HashMap map2 = m4Var2.f22734e;
                if (map != null && map2 != null) {
                    int size = listL.size();
                    for (int i23 = 0; i23 < size; i23++) {
                    }
                }
            }
            m4Var2.a0();
            m4Var2.b1(iA0);
            int iC0 = m4Var.C0(i10);
            if (z12) {
                if (z10) {
                    zK0 = iC0 >= 0;
                    if (zK0) {
                        m4Var.d1();
                        m4Var.A(iC0 - m4Var.Z());
                        m4Var.d1();
                    }
                    m4Var.A(i10 - m4Var.Z());
                    boolean zJ0 = m4Var.J0();
                    if (zK0) {
                        m4Var.U0();
                        m4Var.R();
                        m4Var.U0();
                        m4Var.R();
                    }
                    zK0 = zJ0;
                } else {
                    zK0 = m4Var.K0(i10, iH0);
                    m4Var.L0(iN, i12, i10 - 1);
                }
            }
            if (zK0) {
                y.t("Unexpectedly removed anchors");
            }
            int i24 = m4Var2.f22744o;
            int i25 = iArr3[i13 + 1];
            m4Var2.f22744o = i24 + ((1073741824 & i25) == 0 ? i25 & 67108863 : 1);
            if (z11) {
                m4Var2.f22749t = i16;
                m4Var2.f22738i = i14 + i12;
            }
            if (zK) {
                m4Var2.m1(iA0);
            }
            return listL;
        }

        static /* synthetic */ List c(a aVar, m4 m4Var, int i10, m4 m4Var2, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
            return aVar.b(m4Var, i10, m4Var2, z10, z11, (i11 & 32) != 0 ? true : z12);
        }

        private a() {
        }
    }

    public m4(j4 j4Var) {
        this.f22730a = j4Var;
        this.f22731b = j4Var.v();
        this.f22732c = j4Var.x();
        this.f22733d = j4Var.t();
        this.f22734e = j4Var.z();
        this.f22735f = j4Var.u();
        this.f22736g = j4Var.w();
        this.f22737h = (this.f22731b.length / 5) - j4Var.w();
        this.f22740k = j4Var.y();
        this.f22741l = this.f22732c.length - j4Var.y();
        this.f22742m = j4Var.w();
        this.f22750u = j4Var.w();
    }

    private final int B0(int[] iArr, int i10) {
        return O(iArr, i10);
    }

    private final int D0(int[] iArr, int i10) {
        return E0(iArr[(e0(i10) * 5) + 2]);
    }

    private final int E(int[] iArr, int i10) {
        return O(iArr, i10) + Integer.bitCount(iArr[(i10 * 5) + 1] >> 29);
    }

    private final int E0(int i10) {
        return i10 > -2 ? i10 : (b0() + i10) - (-2);
    }

    private final int F0(int i10, int i11) {
        return i10 < i11 ? i10 : -((b0() - i10) + 2);
    }

    private final boolean G(int i10) {
        int iH0 = i10 + 1;
        int iH1 = i10 + h0(i10);
        while (iH0 < iH1) {
            if ((this.f22731b[(e0(iH0) * 5) + 1] & 201326592) != 0) {
                return true;
            }
            iH0 += h0(iH0);
        }
        return false;
    }

    private final Object G0(Object obj) {
        Object objS0 = S0();
        R0(obj);
        return objS0;
    }

    private final void H0() {
        p.e0 e0Var = this.f22753x;
        if (e0Var != null) {
            while (d3.d(e0Var)) {
                n1(d3.f(e0Var), e0Var);
            }
        }
    }

    private final void I() {
        int i10 = this.f22740k;
        z8.n.s(this.f22732c, null, i10, this.f22741l + i10);
    }

    private final boolean I0(int i10, int i11, HashMap map) {
        int i12 = i11 + i10;
        int iQ = l4.q(this.f22733d, i12, X() - this.f22737h);
        if (iQ >= this.f22733d.size()) {
            iQ--;
        }
        int i13 = iQ + 1;
        int i14 = 0;
        while (iQ >= 0) {
            b bVar = (b) this.f22733d.get(iQ);
            int iC = C(bVar);
            if (iC < i10) {
                break;
            }
            if (iC < i12) {
                bVar.c(IntCompanionObject.MIN_VALUE);
                if (map != null) {
                }
                if (i14 == 0) {
                    i14 = iQ + 1;
                }
                i13 = iQ;
            }
            iQ--;
        }
        boolean z10 = i13 < i14;
        if (z10) {
            this.f22733d.subList(i13, i14).clear();
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean K(int i10) {
        return i10 >= 0 && (this.f22731b[(e0(i10) * 5) + 1] & 201326592) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean K0(int i10, int i11) {
        boolean zI0 = false;
        if (i11 > 0) {
            ArrayList arrayList = this.f22733d;
            v0(i10);
            zI0 = arrayList.isEmpty() ? false : I0(i10, i11, this.f22734e);
            this.f22736g = i10;
            this.f22737h += i11;
            int i12 = this.f22742m;
            if (i12 > i10) {
                this.f22742m = Math.max(i10, i12 - i11);
            }
            int i13 = this.f22750u;
            if (i13 >= this.f22736g) {
                this.f22750u = i13 - i11;
            }
            int i14 = this.f22751v;
            if (L(i14)) {
                m1(i14);
            }
        }
        return zI0;
    }

    private final boolean L(int i10) {
        return i10 >= 0 && (this.f22731b[(e0(i10) * 5) + 1] & 67108864) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L0(int i10, int i11, int i12) {
        if (i11 > 0) {
            int i13 = this.f22741l;
            int i14 = i10 + i11;
            x0(i14, i12);
            this.f22740k = i10;
            this.f22741l = i13 + i11;
            z8.n.s(this.f22732c, null, i10, i14);
            int i15 = this.f22739j;
            if (i15 >= i10) {
                this.f22739j = i15 - i11;
            }
        }
    }

    private final int M(int i10, int i11, int i12) {
        return i10 < 0 ? (i12 - i11) + i10 + 1 : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int N(int i10) {
        return O(this.f22731b, e0(i10));
    }

    private final int N0() {
        int iX = (X() - this.f22737h) - this.f22746q.g();
        this.f22750u = iX;
        return iX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int O(int[] iArr, int i10) {
        return i10 >= X() ? this.f22732c.length - this.f22741l : M(iArr[(i10 * 5) + 4], this.f22741l, this.f22732c.length);
    }

    private final void O0() {
        this.f22746q.h((X() - this.f22737h) - this.f22750u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int P(int i10) {
        return i10 + (this.f22741l * (i10 < this.f22740k ? 0 : 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Q(int i10, int i11, int i12, int i13) {
        return i10 > i11 ? -(((i13 - i12) - i10) + 1) : i10;
    }

    private final void V(int i10, int i11, int i12) {
        int iF0 = F0(i10, this.f22736g);
        while (i12 < i11) {
            this.f22731b[(e0(i12) * 5) + 2] = iF0;
            int iO = l4.o(this.f22731b, e0(i12)) + i12;
            V(i12, iO, i12 + 1);
            i12 = iO;
        }
    }

    private final int X() {
        return this.f22731b.length / 5;
    }

    private final int X0(int[] iArr, int i10) {
        return i10 >= X() ? this.f22732c.length - this.f22741l : M(l4.t(iArr, i10), this.f22741l, this.f22732c.length);
    }

    private final int e0(int i10) {
        return i10 + (this.f22737h * (i10 < this.f22736g ? 0 : 1));
    }

    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    private final void f1(int i10, Object obj, boolean z10, Object obj2) {
        int iO;
        int i11 = this.f22751v;
        boolean z11 = this.f22743n > 0;
        this.f22747r.h(this.f22744o);
        if (z11) {
            int i12 = this.f22749t;
            int iO2 = O(this.f22731b, e0(i12));
            m0(1);
            this.f22738i = iO2;
            this.f22739j = iO2;
            int iE0 = e0(i12);
            o.a aVar = o.f22761a;
            boolean z12 = obj != aVar.a();
            boolean z13 = !z10 && obj2 != aVar.a();
            int iQ = Q(iO2, this.f22740k, this.f22741l, this.f22732c.length);
            if (iQ >= 0 && this.f22742m < i12) {
                iQ = -(((this.f22732c.length - this.f22741l) - iQ) + 1);
            }
            l4.p(this.f22731b, iE0, i10, z10, z12, z13, this.f22751v, iQ);
            int i13 = (z10 ? 1 : 0) + (z12 ? 1 : 0) + (z13 ? 1 : 0);
            if (i13 > 0) {
                n0(i13, i12);
                Object[] objArr = this.f22732c;
                int i14 = this.f22738i;
                if (z10) {
                    objArr[i14] = obj2;
                    i14++;
                }
                if (z12) {
                    objArr[i14] = obj;
                    i14++;
                }
                if (z13) {
                    objArr[i14] = obj2;
                    i14++;
                }
                this.f22738i = i14;
            }
            this.f22744o = 0;
            iO = i12 + 1;
            this.f22751v = i12;
            this.f22749t = iO;
            if (i11 >= 0) {
                b1(i11);
            }
        } else {
            this.f22745p.h(i11);
            O0();
            int i15 = this.f22749t;
            int iE1 = e0(i15);
            if (!m9.t.a(obj2, o.f22761a.a())) {
                if (z10) {
                    p1(obj2);
                } else {
                    l1(obj2);
                }
            }
            this.f22738i = X0(this.f22731b, iE1);
            this.f22739j = O(this.f22731b, e0(this.f22749t + 1));
            int[] iArr = this.f22731b;
            this.f22744o = iArr[(iE1 * 5) + 1] & 67108863;
            this.f22751v = i15;
            this.f22749t = i15 + 1;
            iO = i15 + l4.o(iArr, iE1);
        }
        this.f22750u = iO;
    }

    private final void k1(int i10, int i11) {
        b bVar;
        int iA;
        b bVar2;
        int iA2;
        int i12;
        int iX = X() - this.f22737h;
        if (i10 >= i11) {
            for (int iQ = l4.q(this.f22733d, i11, iX); iQ < this.f22733d.size() && (iA = (bVar = (b) this.f22733d.get(iQ)).a()) >= 0; iQ++) {
                bVar.c(-(iX - iA));
            }
            return;
        }
        for (int iQ2 = l4.q(this.f22733d, i10, iX); iQ2 < this.f22733d.size() && (iA2 = (bVar2 = (b) this.f22733d.get(iQ2)).a()) < 0 && (i12 = iA2 + iX) < i11; iQ2++) {
            bVar2.c(i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(int i10) {
        if (i10 > 0) {
            int i11 = this.f22749t;
            v0(i11);
            int i12 = this.f22736g;
            int i13 = this.f22737h;
            int[] iArr = this.f22731b;
            int length = iArr.length / 5;
            int i14 = length - i13;
            if (i13 < i10) {
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                int[] iArr2 = new int[iMax * 5];
                int i15 = iMax - i14;
                z8.n.i(iArr, iArr2, 0, 0, i12 * 5);
                z8.n.i(iArr, iArr2, (i12 + i15) * 5, (i13 + i12) * 5, length * 5);
                this.f22731b = iArr2;
                i13 = i15;
            }
            int i16 = this.f22750u;
            if (i16 >= i12) {
                this.f22750u = i16 + i10;
            }
            int i17 = i12 + i10;
            this.f22736g = i17;
            this.f22737h = i13 - i10;
            int iQ = Q(i14 > 0 ? N(i11 + i10) : 0, this.f22742m >= i12 ? this.f22740k : 0, this.f22741l, this.f22732c.length);
            for (int i18 = i12; i18 < i17; i18++) {
                this.f22731b[(i18 * 5) + 4] = iQ;
            }
            int i19 = this.f22742m;
            if (i19 >= i12) {
                this.f22742m = i19 + i10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m1(int i10) {
        if (i10 >= 0) {
            p.e0 e0VarC = this.f22753x;
            if (e0VarC == null) {
                e0VarC = d3.c(null, 1, null);
                this.f22753x = e0VarC;
            }
            d3.a(e0VarC, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(int i10, int i11) {
        if (i10 > 0) {
            x0(this.f22738i, i11);
            int i12 = this.f22740k;
            int i13 = this.f22741l;
            if (i13 < i10) {
                Object[] objArr = this.f22732c;
                int length = objArr.length;
                int i14 = length - i13;
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i15 = 0; i15 < iMax; i15++) {
                    objArr2[i15] = null;
                }
                int i16 = iMax - i14;
                int i17 = i13 + i12;
                System.arraycopy(objArr, 0, objArr2, 0, i12);
                System.arraycopy(objArr, i17, objArr2, i12 + i16, length - i17);
                this.f22732c = objArr2;
                i13 = i16;
            }
            int i18 = this.f22739j;
            if (i18 >= i12) {
                this.f22739j = i18 + i10;
            }
            this.f22740k = i12 + i10;
            this.f22741l = i13 - i10;
        }
    }

    private final void n1(int i10, p.e0 e0Var) {
        int iE0 = e0(i10);
        boolean zG = G(i10);
        int[] iArr = this.f22731b;
        if (((iArr[(iE0 * 5) + 1] & 67108864) != 0) != zG) {
            l4.v(iArr, iE0, zG);
            int iC0 = C0(i10);
            if (iC0 >= 0) {
                d3.a(e0Var, iC0);
            }
        }
    }

    private final void o1(int[] iArr, int i10, int i11) {
        iArr[(i10 * 5) + 4] = Q(i11, this.f22740k, this.f22741l, this.f22732c.length);
    }

    public static /* synthetic */ void r0(m4 m4Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = m4Var.f22751v;
        }
        m4Var.q0(i10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    private final void r1(int i10, Object obj) {
        int iE0 = e0(i10);
        int[] iArr = this.f22731b;
        boolean z10 = iE0 < iArr.length && (iArr[(iE0 * 5) + 1] & 1073741824) != 0;
        if (!z10) {
            y.t("Updating the node of a group at " + i10 + " that was not created with as a node group");
        }
        this.f22732c[P(B0(this.f22731b, iE0))] = obj;
    }

    private final void s0(int i10, int i11, int i12) {
        b bVar;
        int iC;
        int i13 = i12 + i10;
        int iB0 = b0();
        int iQ = l4.q(this.f22733d, i10, iB0);
        ArrayList arrayList = new ArrayList();
        if (iQ >= 0) {
            while (iQ < this.f22733d.size() && (iC = C((bVar = (b) this.f22733d.get(iQ)))) >= i10 && iC < i13) {
                arrayList.add(bVar);
            }
        }
        int i14 = i11 - i10;
        int size = arrayList.size();
        for (int i15 = 0; i15 < size; i15++) {
            b bVar2 = (b) arrayList.get(i15);
            int iC2 = C(bVar2) + i14;
            if (iC2 >= this.f22736g) {
                bVar2.c(-(iB0 - iC2));
            } else {
                bVar2.c(iC2);
            }
            this.f22733d.add(l4.q(this.f22733d, iC2, iB0), bVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v0(int i10) {
        int i11 = this.f22737h;
        int i12 = this.f22736g;
        if (i12 != i10) {
            if (!this.f22733d.isEmpty()) {
                k1(i12, i10);
            }
            if (i11 > 0) {
                int[] iArr = this.f22731b;
                int i13 = i10 * 5;
                int i14 = i11 * 5;
                int i15 = i12 * 5;
                if (i10 < i12) {
                    z8.n.i(iArr, iArr, i14 + i13, i13, i15);
                } else {
                    z8.n.i(iArr, iArr, i15, i15 + i14, i13 + i14);
                }
            }
            if (i10 < i12) {
                i12 = i10 + i11;
            }
            int iX = X();
            if (!(i12 < iX)) {
                y.t("Check failed");
            }
            while (i12 < iX) {
                int i16 = (i12 * 5) + 2;
                int i17 = this.f22731b[i16];
                int iF0 = F0(E0(i17), i10);
                if (iF0 != i17) {
                    this.f22731b[i16] = iF0;
                }
                i12++;
                if (i12 == i10) {
                    i12 += i11;
                }
            }
        }
        this.f22736g = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x0(int i10, int i11) {
        int i12 = this.f22741l;
        int i13 = this.f22740k;
        int i14 = this.f22742m;
        if (i13 != i10) {
            Object[] objArr = this.f22732c;
            if (i10 < i13) {
                System.arraycopy(objArr, i10, objArr, i10 + i12, i13 - i10);
            } else {
                int i15 = i13 + i12;
                System.arraycopy(objArr, i15, objArr, i13, (i10 + i12) - i15);
            }
        }
        int iMin = Math.min(i11 + 1, b0());
        if (i14 != iMin) {
            int length = this.f22732c.length - i12;
            if (iMin < i14) {
                int iE0 = e0(iMin);
                int iE1 = e0(i14);
                int i16 = this.f22736g;
                while (iE0 < iE1) {
                    int i17 = (iE0 * 5) + 4;
                    int i18 = this.f22731b[i17];
                    if (!(i18 >= 0)) {
                        y.t("Unexpected anchor value, expected a positive anchor");
                    }
                    this.f22731b[i17] = -((length - i18) + 1);
                    iE0++;
                    if (iE0 == i16) {
                        iE0 += this.f22737h;
                    }
                }
            } else {
                int iE2 = e0(i14);
                int iE3 = e0(iMin);
                while (iE2 < iE3) {
                    int i19 = (iE2 * 5) + 4;
                    int i20 = this.f22731b[i19];
                    if (!(i20 < 0)) {
                        y.t("Unexpected anchor value, expected a negative anchor");
                    }
                    this.f22731b[i19] = i20 + length + 1;
                    iE2++;
                    if (iE2 == this.f22736g) {
                        iE2 += this.f22737h;
                    }
                }
            }
            this.f22742m = iMin;
        }
        this.f22740k = i10;
    }

    public final void A(int i10) {
        boolean z10 = false;
        if (!(i10 >= 0)) {
            y.t("Cannot seek backwards");
        }
        if (!(this.f22743n <= 0)) {
            a3.b("Cannot call seek() while inserting");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.f22749t + i10;
        if (i11 >= this.f22751v && i11 <= this.f22750u) {
            z10 = true;
        }
        if (!z10) {
            y.t("Cannot seek outside the current group (" + this.f22751v + '-' + this.f22750u + ')');
        }
        this.f22749t = i11;
        int iO = O(this.f22731b, e0(i11));
        this.f22738i = iO;
        this.f22739j = iO;
    }

    public final int A0(int i10) {
        return this.f22731b[(e0(i10) * 5) + 1] & 67108863;
    }

    public final b B(int i10) {
        ArrayList arrayList = this.f22733d;
        int iS = l4.s(arrayList, i10, b0());
        if (iS >= 0) {
            return (b) arrayList.get(iS);
        }
        if (i10 > this.f22736g) {
            i10 = -(b0() - i10);
        }
        b bVar = new b(i10);
        arrayList.add(-(iS + 1), bVar);
        return bVar;
    }

    public final int C(b bVar) {
        int iA = bVar.a();
        return iA < 0 ? b0() + iA : iA;
    }

    public final int C0(int i10) {
        return D0(this.f22731b, i10);
    }

    public final void D(b bVar, Object obj) {
        if (!(this.f22743n == 0)) {
            y.t("Can only append a slot if not current inserting");
        }
        int i10 = this.f22738i;
        int i11 = this.f22739j;
        int iC = C(bVar);
        int iO = O(this.f22731b, e0(iC + 1));
        this.f22738i = iO;
        this.f22739j = iO;
        n0(1, iC);
        if (i10 >= iO) {
            i10++;
            i11++;
        }
        this.f22732c[iO] = obj;
        this.f22738i = i10;
        this.f22739j = i11;
    }

    public final void F() {
        int i10 = this.f22743n;
        this.f22743n = i10 + 1;
        if (i10 == 0) {
            O0();
        }
    }

    public final Object H(int i10) {
        int iP = P(i10);
        Object[] objArr = this.f22732c;
        Object obj = objArr[iP];
        objArr[iP] = o.f22761a.a();
        return obj;
    }

    public final void J(boolean z10) {
        this.f22752w = true;
        if (z10 && this.f22745p.f22636b == 0) {
            v0(b0());
            x0(this.f22732c.length - this.f22741l, this.f22736g);
            I();
            H0();
        }
        this.f22730a.m(this, this.f22731b, this.f22736g, this.f22732c, this.f22740k, this.f22733d, this.f22734e, this.f22735f);
    }

    public final boolean J0() {
        if (!(this.f22743n == 0)) {
            y.t("Cannot remove group while inserting");
        }
        int i10 = this.f22749t;
        int i11 = this.f22738i;
        int iO = O(this.f22731b, e0(i10));
        int iT0 = T0();
        b1(this.f22751v);
        p.e0 e0Var = this.f22753x;
        if (e0Var != null) {
            while (d3.d(e0Var) && d3.e(e0Var) >= i10) {
                d3.f(e0Var);
            }
        }
        boolean zK0 = K0(i10, this.f22749t - i10);
        L0(iO, this.f22738i - iO, i10 - 1);
        this.f22749t = i10;
        this.f22738i = i11;
        this.f22744o -= iT0;
        return zK0;
    }

    public final void M0() {
        if (!(this.f22743n == 0)) {
            y.t("Cannot reset when inserting");
        }
        H0();
        this.f22749t = 0;
        this.f22750u = X() - this.f22737h;
        this.f22738i = 0;
        this.f22739j = 0;
        this.f22744o = 0;
    }

    public final void P0(b bVar) {
        A(bVar.e(this) - this.f22749t);
    }

    public final Object Q0(int i10, int i11, Object obj) {
        int iP = P(Y0(i10, i11));
        Object[] objArr = this.f22732c;
        Object obj2 = objArr[iP];
        objArr[iP] = obj;
        return obj2;
    }

    public final int R() {
        p.l0 l0Var;
        boolean z10 = this.f22743n > 0;
        int i10 = this.f22749t;
        int i11 = this.f22750u;
        int i12 = this.f22751v;
        int iE0 = e0(i12);
        int i13 = this.f22744o;
        int i14 = i10 - i12;
        int i15 = (iE0 * 5) + 1;
        boolean z11 = (this.f22731b[i15] & 1073741824) != 0;
        if (z10) {
            p.f0 f0Var = this.f22748s;
            if (f0Var != null && (l0Var = (p.l0) f0Var.b(i12)) != null) {
                Object[] objArr = l0Var.f15388a;
                int i16 = l0Var.f15389b;
                for (int i17 = 0; i17 < i16; i17++) {
                    G0(objArr[i17]);
                }
            }
            l4.w(this.f22731b, iE0, i14);
            l4.y(this.f22731b, iE0, i13);
            this.f22744o = this.f22747r.g() + (z11 ? 1 : i13);
            int iD0 = D0(this.f22731b, i12);
            this.f22751v = iD0;
            int iB0 = iD0 < 0 ? b0() : e0(iD0 + 1);
            int iO = iB0 >= 0 ? O(this.f22731b, iB0) : 0;
            this.f22738i = iO;
            this.f22739j = iO;
            return i13;
        }
        if (!(i10 == i11)) {
            y.t("Expected to be at the end of a group");
        }
        int iO2 = l4.o(this.f22731b, iE0);
        int[] iArr = this.f22731b;
        int i18 = iArr[i15] & 67108863;
        l4.w(iArr, iE0, i14);
        l4.y(this.f22731b, iE0, i13);
        int iG = this.f22745p.g();
        N0();
        this.f22751v = iG;
        int iD1 = D0(this.f22731b, i12);
        int iG2 = this.f22747r.g();
        this.f22744o = iG2;
        if (iD1 == iG) {
            this.f22744o = iG2 + (z11 ? 0 : i13 - i18);
            return i13;
        }
        int i19 = i14 - iO2;
        int i20 = z11 ? 0 : i13 - i18;
        if (i19 != 0 || i20 != 0) {
            while (iD1 != 0 && iD1 != iG && (i20 != 0 || i19 != 0)) {
                int iE1 = e0(iD1);
                if (i19 != 0) {
                    l4.w(this.f22731b, iE1, l4.o(this.f22731b, iE1) + i19);
                }
                if (i20 != 0) {
                    int[] iArr2 = this.f22731b;
                    l4.y(iArr2, iE1, (iArr2[(iE1 * 5) + 1] & 67108863) + i20);
                }
                int[] iArr3 = this.f22731b;
                if ((iArr3[(iE1 * 5) + 1] & 1073741824) != 0) {
                    i20 = 0;
                }
                iD1 = D0(iArr3, iD1);
            }
        }
        this.f22744o += i20;
        return i13;
    }

    public final void R0(Object obj) {
        if (!(this.f22738i <= this.f22739j)) {
            y.t("Writing to an invalid slot");
        }
        this.f22732c[P(this.f22738i - 1)] = obj;
    }

    public final void S() {
        if (!(this.f22743n > 0)) {
            a3.b("Unbalanced begin/end insert");
        }
        int i10 = this.f22743n - 1;
        this.f22743n = i10;
        if (i10 == 0) {
            if (!(this.f22747r.f22636b == this.f22745p.f22636b)) {
                y.t("startGroup/endGroup mismatch while inserting");
            }
            N0();
        }
    }

    public final Object S0() {
        if (this.f22743n > 0) {
            n0(1, this.f22751v);
        }
        Object[] objArr = this.f22732c;
        int i10 = this.f22738i;
        this.f22738i = i10 + 1;
        return objArr[P(i10)];
    }

    public final void T(int i10) {
        boolean z10 = false;
        if (!(this.f22743n <= 0)) {
            y.t("Cannot call ensureStarted() while inserting");
        }
        int i11 = this.f22751v;
        if (i11 != i10) {
            if (i10 >= i11 && i10 < this.f22750u) {
                z10 = true;
            }
            if (!z10) {
                y.t("Started group at " + i10 + " must be a subgroup of the group at " + i11);
            }
            int i12 = this.f22749t;
            int i13 = this.f22738i;
            int i14 = this.f22739j;
            this.f22749t = i10;
            d1();
            this.f22749t = i12;
            this.f22738i = i13;
            this.f22739j = i14;
        }
    }

    public final int T0() {
        int iE0 = e0(this.f22749t);
        int iO = this.f22749t + l4.o(this.f22731b, iE0);
        this.f22749t = iO;
        this.f22738i = O(this.f22731b, e0(iO));
        int i10 = this.f22731b[(iE0 * 5) + 1];
        if ((1073741824 & i10) != 0) {
            return 1;
        }
        return i10 & 67108863;
    }

    public final void U(b bVar) {
        T(bVar.e(this));
    }

    public final void U0() {
        int i10 = this.f22750u;
        this.f22749t = i10;
        this.f22738i = O(this.f22731b, e0(i10));
    }

    public final Object V0(int i10, int i11) {
        int iX0 = X0(this.f22731b, e0(i10));
        int iO = O(this.f22731b, e0(i10 + 1));
        int i12 = i11 + iX0;
        if (iX0 > i12 || i12 >= iO) {
            return o.f22761a.a();
        }
        return this.f22732c[P(i12)];
    }

    public final void W(int i10, l9.p pVar) {
        int i11;
        b bVarA;
        int iC0 = C0(i10);
        int iB0 = b0();
        int iH0 = h0(i10) + i10;
        m9.k kVar = null;
        int i12 = i10;
        p.g0 g0VarB = null;
        p.e0 e0Var = null;
        while (i12 < iH0) {
            int iN = N(i12);
            int i13 = i12 + 1;
            int iN2 = N(i13);
            while (true) {
                int i14 = 0;
                if (iN >= iN2) {
                    break;
                }
                Object obj = this.f22732c[P(iN)];
                if ((obj instanceof b4) && (bVarA = ((b4) obj).a()) != null && bVarA.b()) {
                    int iC = C(bVarA);
                    if (g0VarB == null) {
                        g0VarB = p.p.b();
                    }
                    if (e0Var == null) {
                        e0Var = new p.e0(i14, 1, kVar);
                    }
                    g0VarB.g(iC);
                    e0Var.i(iC);
                    e0Var.i(iN);
                } else {
                    pVar.u(Integer.valueOf(iN), obj);
                }
                iN++;
            }
            int iC1 = i13 < iB0 ? C0(i13) : -1;
            if (iC1 != i12) {
                while (true) {
                    if (e0Var == null || g0VarB == null || !g0VarB.r(i12)) {
                        i11 = iB0;
                    } else {
                        int i15 = e0Var.f15315b;
                        int i16 = i15 / 2;
                        int i17 = 0;
                        int i18 = 0;
                        while (i18 < i16) {
                            int i19 = i18 * 2;
                            int i20 = iB0;
                            int iD = e0Var.d(i19);
                            if (iD == i12) {
                                int iD2 = e0Var.d(i19 + 1);
                                pVar.u(Integer.valueOf(iD2), this.f22732c[P(iD2)]);
                            } else if (i19 != i17) {
                                int i21 = i17 + 1;
                                e0Var.o(i17, iD);
                                i17 += 2;
                                e0Var.o(i21, e0Var.d(i19 + 1));
                            } else {
                                i17 += 2;
                            }
                            i18++;
                            pVar = pVar;
                            iB0 = i20;
                        }
                        i11 = iB0;
                        if (i17 != i15) {
                            e0Var.n(i17, i15);
                        }
                    }
                    if (i12 == i10 || iC0 == iC1) {
                        break;
                    }
                    i12 = iC0;
                    iB0 = i11;
                    iC0 = C0(iC0);
                    pVar = pVar;
                }
            } else {
                i11 = iB0;
            }
            iC0 = iC1;
            i12 = i13;
            iB0 = i11;
            kVar = null;
        }
    }

    public final Object W0(b bVar, int i10) {
        return V0(C(bVar), i10);
    }

    public final boolean Y() {
        return this.f22752w;
    }

    public final int Y0(int i10, int i11) {
        int iX0 = X0(this.f22731b, e0(i10));
        int i12 = iX0 + i11;
        if (!(i12 >= iX0 && i12 < O(this.f22731b, e0(i10 + 1)))) {
            y.t("Write to an invalid slot index " + i11 + " for group " + i10);
        }
        return i12;
    }

    public final int Z() {
        return this.f22749t;
    }

    public final int Z0(int i10) {
        return O(this.f22731b, e0(i10 + 1));
    }

    public final int a0() {
        return this.f22751v;
    }

    public final int a1(int i10) {
        return X0(this.f22731b, e0(i10));
    }

    public final int b0() {
        return X() - this.f22737h;
    }

    public final __NativeAlias_h1_2c7c1a b1(int i10) {
        b bVarI1;
        HashMap map = this.f22734e;
        if (map == null || (bVarI1 = i1(i10)) == null) {
            return null;
        }
        return (__NativeAlias_h1_2c7c1a) map.get(bVarI1);
    }

    public final j4 c0() {
        return this.f22730a;
    }

    public final void c1(int i10, Object obj, Object obj2) {
        f1(i10, obj, false, obj2);
    }

    public final Object d0(int i10) {
        int iE0 = e0(i10);
        int[] iArr = this.f22731b;
        return (iArr[(iE0 * 5) + 1] & 268435456) != 0 ? this.f22732c[E(iArr, iE0)] : o.f22761a.a();
    }

    public final void d1() {
        if (!(this.f22743n == 0)) {
            y.t("Key must be supplied when inserting");
        }
        o.a aVar = o.f22761a;
        f1(0, aVar.a(), false, aVar.a());
    }

    public final void e1(int i10, Object obj) {
        f1(i10, obj, false, o.f22761a.a());
    }

    public final int f0(int i10) {
        return this.f22731b[e0(i10) * 5];
    }

    public final Object g0(int i10) {
        int iE0 = e0(i10);
        int[] iArr = this.f22731b;
        if ((iArr[(iE0 * 5) + 1] & 536870912) != 0) {
            return this.f22732c[l4.r(iArr, iE0)];
        }
        return null;
    }

    public final void g1(int i10, Object obj) {
        f1(i10, obj, true, o.f22761a.a());
    }

    public final int h0(int i10) {
        return l4.o(this.f22731b, e0(i10));
    }

    public final void h1(int i10) {
        if (!(i10 > 0)) {
            y.t("Check failed");
        }
        int i11 = this.f22751v;
        int iX0 = X0(this.f22731b, e0(i11));
        int iO = O(this.f22731b, e0(i11 + 1)) - i10;
        if (!(iO >= iX0)) {
            y.t("Check failed");
        }
        L0(iO, i10, i11);
        int i12 = this.f22738i;
        if (i12 >= iX0) {
            this.f22738i = i12 - i10;
        }
    }

    public final int i0(int i10) {
        p.l0 l0Var;
        int iA1 = this.f22738i - a1(i10);
        p.f0 f0Var = this.f22748s;
        return iA1 + ((f0Var == null || (l0Var = (p.l0) f0Var.b(i10)) == null) ? 0 : l0Var.e());
    }

    public final b i1(int i10) {
        if (i10 < 0 || i10 >= b0()) {
            return null;
        }
        return l4.n(this.f22733d, i10, b0());
    }

    public final boolean j0(int i10) {
        return k0(i10, this.f22749t);
    }

    public final Object j1(Object obj) {
        if (this.f22743n <= 0 || this.f22738i == this.f22740k) {
            return G0(obj);
        }
        p.f0 f0Var = this.f22748s;
        m9.k kVar = null;
        int i10 = 1;
        int i11 = 0;
        if (f0Var == null) {
            f0Var = new p.f0(i11, i10, kVar);
        }
        this.f22748s = f0Var;
        int i12 = this.f22751v;
        Object objB = f0Var.b(i12);
        if (objB == null) {
            objB = new p.l0(i11, i10, kVar);
            f0Var.r(i12, objB);
        }
        ((p.l0) objB).n(obj);
        return o.f22761a.a();
    }

    public final boolean k0(int i10, int i11) {
        int iB;
        int iX;
        if (i11 == this.f22751v) {
            iX = this.f22750u;
        } else if (i11 <= this.f22745p.f(0) && (iB = this.f22745p.b(i11)) >= 0) {
            iX = (X() - this.f22737h) - this.f22746q.d(iB);
        } else {
            int iH0 = h0(i11);
            iX = iH0 + i11;
        }
        return i10 > i11 && i10 < iX;
    }

    public final boolean l0(int i10) {
        int i11 = this.f22751v;
        if (i10 <= i11 || i10 >= this.f22750u) {
            return i11 == 0 && i10 == 0;
        }
        return true;
    }

    public final void l1(Object obj) {
        int iE0 = e0(this.f22749t);
        if (!((this.f22731b[(iE0 * 5) + 1] & 268435456) != 0)) {
            y.t("Updating the data of a group that was not created with a data slot");
        }
        this.f22732c[P(E(this.f22731b, iE0))] = obj;
    }

    public final boolean o0() {
        int i10 = this.f22749t;
        return i10 < this.f22750u && (this.f22731b[(e0(i10) * 5) + 1] & 1073741824) != 0;
    }

    public final boolean p0(int i10) {
        return (this.f22731b[(e0(i10) * 5) + 1] & 1073741824) != 0;
    }

    public final void p1(Object obj) {
        r1(this.f22749t, obj);
    }

    public final void q0(int i10) {
        int iE0 = e0(i10);
        int[] iArr = this.f22731b;
        int i11 = (iE0 * 5) + 1;
        if ((iArr[i11] & 134217728) != 0) {
            return;
        }
        l4.x(iArr, iE0, true);
        if ((this.f22731b[i11] & 67108864) != 0) {
            return;
        }
        m1(C0(i10));
    }

    public final void q1(b bVar, Object obj) {
        r1(bVar.e(this), obj);
    }

    public final void s1() {
        this.f22734e = this.f22730a.z();
        this.f22735f = this.f22730a.u();
    }

    public final List t0(j4 j4Var, int i10, boolean z10) {
        boolean z11 = false;
        z11 = true;
        if (!(this.f22743n > 0)) {
            y.t("Check failed");
        }
        if (i10 != 0 || this.f22749t != 0 || this.f22730a.w() != 0 || l4.o(j4Var.v(), i10) != j4Var.w()) {
            m4 m4VarE = j4Var.E();
            try {
                return f22728y.b(m4VarE, i10, this, true, true, z10);
            } finally {
                m4VarE.J(z11);
            }
        }
        int[] iArr = this.f22731b;
        Object[] objArr = this.f22732c;
        ArrayList arrayList = this.f22733d;
        HashMap map = this.f22734e;
        p.f0 f0Var = this.f22735f;
        int[] iArrV = j4Var.v();
        int iW = j4Var.w();
        Object[] objArrX = j4Var.x();
        int iY = j4Var.y();
        HashMap mapZ = j4Var.z();
        p.f0 f0VarU = j4Var.u();
        this.f22731b = iArrV;
        this.f22732c = objArrX;
        this.f22733d = j4Var.t();
        this.f22736g = iW;
        this.f22737h = (iArrV.length / 5) - iW;
        this.f22740k = iY;
        this.f22741l = objArrX.length - iY;
        this.f22742m = iW;
        this.f22734e = mapZ;
        this.f22735f = f0VarU;
        j4Var.G(iArr, 0, objArr, 0, arrayList, map, f0Var);
        return this.f22733d;
    }

    public String toString() {
        return "SlotWriter(current = " + this.f22749t + " end=" + this.f22750u + " size = " + b0() + " gap=" + this.f22736g + '-' + (this.f22736g + this.f22737h) + ')';
    }

    public final void u0(int i10) {
        if (!(this.f22743n == 0)) {
            y.t("Cannot move a group while inserting");
        }
        if (!(i10 >= 0)) {
            y.t("Parameter offset is out of bounds");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.f22749t;
        int i12 = this.f22751v;
        int i13 = this.f22750u;
        int iO = i11;
        for (int i14 = i10; i14 > 0; i14--) {
            iO += l4.o(this.f22731b, e0(iO));
            if (!(iO <= i13)) {
                y.t("Parameter offset is out of bounds");
            }
        }
        int iO2 = l4.o(this.f22731b, e0(iO));
        int iO3 = O(this.f22731b, e0(this.f22749t));
        int iO4 = O(this.f22731b, e0(iO));
        int i15 = iO + iO2;
        int iO5 = O(this.f22731b, e0(i15));
        int i16 = iO5 - iO4;
        n0(i16, Math.max(this.f22749t - 1, 0));
        m0(iO2);
        int[] iArr = this.f22731b;
        int iE0 = e0(i15) * 5;
        z8.n.i(iArr, iArr, e0(i11) * 5, iE0, (iO2 * 5) + iE0);
        if (i16 > 0) {
            Object[] objArr = this.f22732c;
            int iP = P(iO4 + i16);
            System.arraycopy(objArr, iP, objArr, iO3, P(iO5 + i16) - iP);
        }
        int i17 = iO4 + i16;
        int i18 = i17 - iO3;
        int i19 = this.f22740k;
        int i20 = this.f22741l;
        int length = this.f22732c.length;
        int i21 = this.f22742m;
        int i22 = i11 + iO2;
        int i23 = i11;
        while (i23 < i22) {
            int iE1 = e0(i23);
            int i24 = i23;
            int i25 = i18;
            o1(iArr, iE1, Q(O(iArr, iE1) - i18, i21 < iE1 ? 0 : i19, i20, length));
            i23 = i24 + 1;
            i18 = i25;
        }
        s0(i15, i11, iO2);
        if (K0(i15, iO2)) {
            y.t("Unexpectedly removed anchors");
        }
        V(i12, this.f22750u, i11);
        if (i16 > 0) {
            L0(i17, i16, i15 - 1);
        }
    }

    public final List w0(int i10, j4 j4Var, int i11) {
        if (!(this.f22743n <= 0 && h0(this.f22749t + i10) == 1)) {
            y.t("Check failed");
        }
        int i12 = this.f22749t;
        int i13 = this.f22738i;
        int i14 = this.f22739j;
        A(i10);
        d1();
        F();
        m4 m4VarE = j4Var.E();
        try {
            List listC = a.c(f22728y, m4VarE, i11, this, false, true, false, 32, null);
            m4VarE.J(true);
            S();
            R();
            this.f22749t = i12;
            this.f22738i = i13;
            this.f22739j = i14;
            return listC;
        } catch (Throwable th) {
            m4VarE.J(false);
            throw th;
        }
    }

    public final Object y0(int i10) {
        int iE0 = e0(i10);
        int[] iArr = this.f22731b;
        if ((iArr[(iE0 * 5) + 1] & 1073741824) != 0) {
            return this.f22732c[P(B0(iArr, iE0))];
        }
        return null;
    }

    public final Object z0(b bVar) {
        return y0(bVar.e(this));
    }
}
