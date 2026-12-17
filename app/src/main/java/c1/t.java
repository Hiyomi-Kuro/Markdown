package c1;

import java.util.Arrays;
import x0.a3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f6970e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f6971f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final t f6972g = new t(0, 0, new Object[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e1.e f6975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object[] f6976d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final t a() {
            return t.f6972g;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private t f6977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f6978b;

        public b(t tVar, int i10) {
            this.f6977a = tVar;
            this.f6978b = i10;
        }

        public final t a() {
            return this.f6977a;
        }

        public final int b() {
            return this.f6978b;
        }

        public final void c(t tVar) {
            this.f6977a = tVar;
        }
    }

    public t(int i10, int i11, Object[] objArr, e1.e eVar) {
        this.f6973a = i10;
        this.f6974b = i11;
        this.f6975c = eVar;
        this.f6976d = objArr;
    }

    private final t A(int i10, f fVar) {
        fVar.p(fVar.size() - 1);
        fVar.n(W(i10));
        if (this.f6976d.length == 2) {
            return null;
        }
        if (this.f6975c != fVar.k()) {
            return new t(0, 0, x.h(this.f6976d, i10), fVar.k());
        }
        this.f6976d = x.h(this.f6976d, i10);
        return this;
    }

    private final t B(int i10, Object obj, Object obj2, e1.e eVar) {
        int iN = n(i10);
        if (this.f6975c != eVar) {
            return new t(i10 | this.f6973a, this.f6974b, x.g(this.f6976d, iN, obj, obj2), eVar);
        }
        this.f6976d = x.g(this.f6976d, iN, obj, obj2);
        this.f6973a = i10 | this.f6973a;
        return this;
    }

    private final t C(int i10, int i11, int i12, Object obj, Object obj2, int i13, e1.e eVar) {
        if (this.f6975c != eVar) {
            return new t(this.f6973a ^ i11, i11 | this.f6974b, d(i10, i11, i12, obj, obj2, i13, eVar), eVar);
        }
        this.f6976d = d(i10, i11, i12, obj, obj2, i13, eVar);
        this.f6973a ^= i11;
        this.f6974b |= i11;
        return this;
    }

    private final t F(t tVar, int i10, int i11, e1.b bVar, f fVar) {
        if (r(i10)) {
            t tVarN = N(O(i10));
            if (tVar.r(i10)) {
                return tVarN.E(tVar.N(tVar.O(i10)), i11 + 5, bVar, fVar);
            }
            if (!tVar.q(i10)) {
                return tVarN;
            }
            int iN = tVar.n(i10);
            Object objT = tVar.t(iN);
            Object objW = tVar.W(iN);
            int size = fVar.size();
            t tVarD = tVarN.D(objT != null ? objT.hashCode() : 0, objT, objW, i11 + 5, fVar);
            if (fVar.size() == size) {
                bVar.c(bVar.a() + 1);
            }
            return tVarD;
        }
        if (!tVar.r(i10)) {
            int iN2 = n(i10);
            Object objT2 = t(iN2);
            Object objW2 = W(iN2);
            int iN3 = tVar.n(i10);
            Object objT3 = tVar.t(iN3);
            return u(objT2 != null ? objT2.hashCode() : 0, objT2, objW2, objT3 != null ? objT3.hashCode() : 0, objT3, tVar.W(iN3), i11 + 5, fVar.k());
        }
        t tVarN2 = tVar.N(tVar.O(i10));
        if (!q(i10)) {
            return tVarN2;
        }
        int iN4 = n(i10);
        Object objT4 = t(iN4);
        int i12 = i11 + 5;
        if (tVarN2.k(objT4 != null ? objT4.hashCode() : 0, objT4, i12)) {
            bVar.c(bVar.a() + 1);
            return tVarN2;
        }
        return tVarN2.D(objT4 != null ? objT4.hashCode() : 0, objT4, W(iN4), i12, fVar);
    }

    private final t I(int i10, int i11, f fVar) {
        fVar.p(fVar.size() - 1);
        fVar.n(W(i10));
        if (this.f6976d.length == 2) {
            return null;
        }
        if (this.f6975c != fVar.k()) {
            return new t(i11 ^ this.f6973a, this.f6974b, x.h(this.f6976d, i10), fVar.k());
        }
        this.f6976d = x.h(this.f6976d, i10);
        this.f6973a ^= i11;
        return this;
    }

    private final t J(int i10, int i11, e1.e eVar) {
        Object[] objArr = this.f6976d;
        if (objArr.length == 1) {
            return null;
        }
        if (this.f6975c != eVar) {
            return new t(this.f6973a, i11 ^ this.f6974b, x.i(objArr, i10), eVar);
        }
        this.f6976d = x.i(objArr, i10);
        this.f6974b ^= i11;
        return this;
    }

    private final t K(t tVar, t tVar2, int i10, int i11, e1.e eVar) {
        if (tVar2 == null) {
            return J(i10, i11, eVar);
        }
        return (this.f6975c == eVar || tVar != tVar2) ? L(i10, tVar2, eVar) : this;
    }

    private final t L(int i10, t tVar, e1.e eVar) {
        Object[] objArr = this.f6976d;
        if (objArr.length == 1 && tVar.f6976d.length == 2 && tVar.f6974b == 0) {
            tVar.f6973a = this.f6974b;
            return tVar;
        }
        if (this.f6975c == eVar) {
            objArr[i10] = tVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        m9.t.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = tVar;
        return new t(this.f6973a, this.f6974b, objArrCopyOf, eVar);
    }

    private final t M(int i10, Object obj, f fVar) {
        if (this.f6975c == fVar.k()) {
            this.f6976d[i10 + 1] = obj;
            return this;
        }
        fVar.m(fVar.h() + 1);
        Object[] objArr = this.f6976d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        m9.t.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10 + 1] = obj;
        return new t(this.f6973a, this.f6974b, objArrCopyOf, fVar.k());
    }

    private final t R(int i10, int i11) {
        Object[] objArr = this.f6976d;
        if (objArr.length == 2) {
            return null;
        }
        return new t(i11 ^ this.f6973a, this.f6974b, x.h(objArr, i10));
    }

    private final t S(int i10, int i11) {
        Object[] objArr = this.f6976d;
        if (objArr.length == 1) {
            return null;
        }
        return new t(this.f6973a, i11 ^ this.f6974b, x.i(objArr, i10));
    }

    private final t T(t tVar, t tVar2, int i10, int i11) {
        if (tVar2 == null) {
            return S(i10, i11);
        }
        return tVar != tVar2 ? U(i10, i11, tVar2) : this;
    }

    private final t U(int i10, int i11, t tVar) {
        Object[] objArr = tVar.f6976d;
        if (objArr.length != 2 || tVar.f6974b != 0) {
            Object[] objArr2 = this.f6976d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            m9.t.d(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[i10] = tVar;
            return new t(this.f6973a, this.f6974b, objArrCopyOf);
        }
        if (this.f6976d.length == 1) {
            tVar.f6973a = this.f6974b;
            return tVar;
        }
        return new t(this.f6973a ^ i11, i11 ^ this.f6974b, x.k(this.f6976d, i10, n(i11), objArr[0], objArr[1]));
    }

    private final t V(int i10, Object obj) {
        Object[] objArr = this.f6976d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        m9.t.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10 + 1] = obj;
        return new t(this.f6973a, this.f6974b, objArrCopyOf);
    }

    private final Object W(int i10) {
        return this.f6976d[i10 + 1];
    }

    private final b b() {
        return new b(this, 1);
    }

    private final b c() {
        return new b(this, 0);
    }

    private final Object[] d(int i10, int i11, int i12, Object obj, Object obj2, int i13, e1.e eVar) {
        Object objT = t(i10);
        return x.j(this.f6976d, i10, O(i11) + 1, u(objT != null ? objT.hashCode() : 0, objT, W(i10), i12, obj, obj2, i13 + 5, eVar));
    }

    private final int e() {
        if (this.f6974b == 0) {
            return this.f6976d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f6973a);
        int length = this.f6976d.length;
        for (int i10 = iBitCount * 2; i10 < length; i10++) {
            iBitCount += N(i10).e();
        }
        return iBitCount;
    }

    private final boolean f(Object obj) {
        s9.d dVarO = s9.g.o(s9.g.p(0, this.f6976d.length), 2);
        int iH = dVarO.h();
        int iJ = dVarO.j();
        int iM = dVarO.m();
        if ((iM > 0 && iH <= iJ) || (iM < 0 && iJ <= iH)) {
            while (!m9.t.a(obj, this.f6976d[iH])) {
                if (iH != iJ) {
                    iH += iM;
                }
            }
            return true;
        }
        return false;
    }

    private final Object g(Object obj) {
        s9.d dVarO = s9.g.o(s9.g.p(0, this.f6976d.length), 2);
        int iH = dVarO.h();
        int iJ = dVarO.j();
        int iM = dVarO.m();
        if ((iM <= 0 || iH > iJ) && (iM >= 0 || iJ > iH)) {
            return null;
        }
        while (!m9.t.a(obj, t(iH))) {
            if (iH == iJ) {
                return null;
            }
            iH += iM;
        }
        return W(iH);
    }

    private final b h(Object obj, Object obj2) {
        s9.d dVarO = s9.g.o(s9.g.p(0, this.f6976d.length), 2);
        int iH = dVarO.h();
        int iJ = dVarO.j();
        int iM = dVarO.m();
        if ((iM > 0 && iH <= iJ) || (iM < 0 && iJ <= iH)) {
            while (!m9.t.a(obj, t(iH))) {
                if (iH != iJ) {
                    iH += iM;
                }
            }
            if (obj2 == W(iH)) {
                return null;
            }
            Object[] objArr = this.f6976d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            m9.t.d(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[iH + 1] = obj2;
            return new t(0, 0, objArrCopyOf).c();
        }
        return new t(0, 0, x.g(this.f6976d, 0, obj, obj2)).b();
    }

    private final t i(Object obj) {
        s9.d dVarO = s9.g.o(s9.g.p(0, this.f6976d.length), 2);
        int iH = dVarO.h();
        int iJ = dVarO.j();
        int iM = dVarO.m();
        if ((iM > 0 && iH <= iJ) || (iM < 0 && iJ <= iH)) {
            while (!m9.t.a(obj, t(iH))) {
                if (iH != iJ) {
                    iH += iM;
                }
            }
            return j(iH);
        }
        return this;
    }

    private final t j(int i10) {
        Object[] objArr = this.f6976d;
        if (objArr.length == 2) {
            return null;
        }
        return new t(0, 0, x.h(objArr, i10));
    }

    private final boolean l(t tVar) {
        if (this == tVar) {
            return true;
        }
        if (this.f6974b != tVar.f6974b || this.f6973a != tVar.f6973a) {
            return false;
        }
        int length = this.f6976d.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f6976d[i10] != tVar.f6976d[i10]) {
                return false;
            }
        }
        return true;
    }

    private final boolean r(int i10) {
        return (i10 & this.f6974b) != 0;
    }

    private final t s(int i10, Object obj, Object obj2) {
        return new t(i10 | this.f6973a, this.f6974b, x.g(this.f6976d, n(i10), obj, obj2));
    }

    private final Object t(int i10) {
        return this.f6976d[i10];
    }

    private final t u(int i10, Object obj, Object obj2, int i11, Object obj3, Object obj4, int i12, e1.e eVar) {
        if (i12 > 30) {
            return new t(0, 0, new Object[]{obj, obj2, obj3, obj4}, eVar);
        }
        int iF = x.f(i10, i12);
        int iF2 = x.f(i11, i12);
        if (iF != iF2) {
            return new t((1 << iF) | (1 << iF2), 0, iF < iF2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, eVar);
        }
        return new t(0, 1 << iF, new Object[]{u(i10, obj, obj2, i11, obj3, obj4, i12 + 5, eVar)}, eVar);
    }

    private final t v(int i10, int i11, int i12, Object obj, Object obj2, int i13) {
        return new t(this.f6973a ^ i11, this.f6974b | i11, d(i10, i11, i12, obj, obj2, i13, null));
    }

    private final t w(Object obj, Object obj2, f fVar) {
        s9.d dVarO = s9.g.o(s9.g.p(0, this.f6976d.length), 2);
        int iH = dVarO.h();
        int iJ = dVarO.j();
        int iM = dVarO.m();
        if ((iM > 0 && iH <= iJ) || (iM < 0 && iJ <= iH)) {
            while (!m9.t.a(obj, t(iH))) {
                if (iH != iJ) {
                    iH += iM;
                }
            }
            fVar.n(W(iH));
            if (this.f6975c == fVar.k()) {
                this.f6976d[iH + 1] = obj2;
                return this;
            }
            fVar.m(fVar.h() + 1);
            Object[] objArr = this.f6976d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            m9.t.d(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[iH + 1] = obj2;
            return new t(0, 0, objArrCopyOf, fVar.k());
        }
        fVar.p(fVar.size() + 1);
        return new t(0, 0, x.g(this.f6976d, 0, obj, obj2), fVar.k());
    }

    private final t x(t tVar, e1.b bVar, e1.e eVar) {
        e1.a.a(this.f6974b == 0);
        e1.a.a(this.f6973a == 0);
        e1.a.a(tVar.f6974b == 0);
        e1.a.a(tVar.f6973a == 0);
        Object[] objArr = this.f6976d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + tVar.f6976d.length);
        m9.t.d(objArrCopyOf, "copyOf(...)");
        int length = this.f6976d.length;
        s9.d dVarO = s9.g.o(s9.g.p(0, tVar.f6976d.length), 2);
        int iH = dVarO.h();
        int iJ = dVarO.j();
        int iM = dVarO.m();
        if ((iM > 0 && iH <= iJ) || (iM < 0 && iJ <= iH)) {
            while (true) {
                if (f(tVar.f6976d[iH])) {
                    bVar.c(bVar.a() + 1);
                } else {
                    Object[] objArr2 = tVar.f6976d;
                    objArrCopyOf[length] = objArr2[iH];
                    objArrCopyOf[length + 1] = objArr2[iH + 1];
                    length += 2;
                }
                if (iH == iJ) {
                    break;
                }
                iH += iM;
            }
        }
        if (length == this.f6976d.length) {
            return this;
        }
        if (length == tVar.f6976d.length) {
            return tVar;
        }
        if (length == objArrCopyOf.length) {
            return new t(0, 0, objArrCopyOf, eVar);
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
        m9.t.d(objArrCopyOf2, "copyOf(...)");
        return new t(0, 0, objArrCopyOf2, eVar);
    }

    private final t y(Object obj, f fVar) {
        s9.d dVarO = s9.g.o(s9.g.p(0, this.f6976d.length), 2);
        int iH = dVarO.h();
        int iJ = dVarO.j();
        int iM = dVarO.m();
        if ((iM > 0 && iH <= iJ) || (iM < 0 && iJ <= iH)) {
            while (!m9.t.a(obj, t(iH))) {
                if (iH != iJ) {
                    iH += iM;
                }
            }
            return A(iH, fVar);
        }
        return this;
    }

    private final t z(Object obj, Object obj2, f fVar) {
        s9.d dVarO = s9.g.o(s9.g.p(0, this.f6976d.length), 2);
        int iH = dVarO.h();
        int iJ = dVarO.j();
        int iM = dVarO.m();
        if ((iM > 0 && iH <= iJ) || (iM < 0 && iJ <= iH)) {
            while (true) {
                if (m9.t.a(obj, t(iH)) && m9.t.a(obj2, W(iH))) {
                    return A(iH, fVar);
                }
                if (iH != iJ) {
                    iH += iM;
                }
            }
        }
        return this;
    }

    public final t D(int i10, Object obj, Object obj2, int i11, f fVar) {
        f fVar2;
        t tVarD;
        int iF = 1 << x.f(i10, i11);
        if (q(iF)) {
            int iN = n(iF);
            if (m9.t.a(obj, t(iN))) {
                fVar.n(W(iN));
                return W(iN) == obj2 ? this : M(iN, obj2, fVar);
            }
            fVar.p(fVar.size() + 1);
            return C(iN, iF, i10, obj, obj2, i11, fVar.k());
        }
        if (!r(iF)) {
            fVar.p(fVar.size() + 1);
            return B(iF, obj, obj2, fVar.k());
        }
        int iO = O(iF);
        t tVarN = N(iO);
        if (i11 == 30) {
            tVarD = tVarN.w(obj, obj2, fVar);
            fVar2 = fVar;
        } else {
            fVar2 = fVar;
            tVarD = tVarN.D(i10, obj, obj2, i11 + 5, fVar2);
        }
        return tVarN == tVarD ? this : L(iO, tVarD, fVar2.k());
    }

    public final t E(t tVar, int i10, e1.b bVar, f fVar) {
        if (this == tVar) {
            bVar.b(e());
            return this;
        }
        int i11 = i10;
        if (i11 > 30) {
            return x(tVar, bVar, fVar.k());
        }
        int i12 = this.f6974b | tVar.f6974b;
        int i13 = this.f6973a;
        int i14 = tVar.f6973a;
        int i15 = (i13 ^ i14) & (~i12);
        int i16 = i13 & i14;
        while (i16 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i16);
            if (m9.t.a(t(n(iLowestOneBit)), tVar.t(tVar.n(iLowestOneBit)))) {
                i15 |= iLowestOneBit;
            } else {
                i12 |= iLowestOneBit;
            }
            i16 ^= iLowestOneBit;
        }
        int i17 = 0;
        if (!((i12 & i15) == 0)) {
            a3.b("Check failed.");
        }
        t tVar2 = (m9.t.a(this.f6975c, fVar.k()) && this.f6973a == i15 && this.f6974b == i12) ? this : new t(i15, i12, new Object[(Integer.bitCount(i15) * 2) + Integer.bitCount(i12)]);
        int i18 = i12;
        int i19 = 0;
        while (i18 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i18);
            Object[] objArr = tVar2.f6976d;
            objArr[(objArr.length - 1) - i19] = F(tVar, iLowestOneBit2, i11, bVar, fVar);
            i19++;
            i18 ^= iLowestOneBit2;
            i11 = i10;
        }
        while (i15 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i15);
            int i20 = i17 * 2;
            if (tVar.q(iLowestOneBit3)) {
                int iN = tVar.n(iLowestOneBit3);
                tVar2.f6976d[i20] = tVar.t(iN);
                tVar2.f6976d[i20 + 1] = tVar.W(iN);
                if (q(iLowestOneBit3)) {
                    bVar.c(bVar.a() + 1);
                }
            } else {
                int iN2 = n(iLowestOneBit3);
                tVar2.f6976d[i20] = t(iN2);
                tVar2.f6976d[i20 + 1] = W(iN2);
            }
            i17++;
            i15 ^= iLowestOneBit3;
        }
        if (l(tVar2)) {
            return this;
        }
        return tVar.l(tVar2) ? tVar : tVar2;
    }

    public final t G(int i10, Object obj, int i11, f fVar) {
        int iF = 1 << x.f(i10, i11);
        if (q(iF)) {
            int iN = n(iF);
            if (m9.t.a(obj, t(iN))) {
                return I(iN, iF, fVar);
            }
        } else if (r(iF)) {
            int iO = O(iF);
            t tVarN = N(iO);
            return K(tVarN, i11 == 30 ? tVarN.y(obj, fVar) : tVarN.G(i10, obj, i11 + 5, fVar), iO, iF, fVar.k());
        }
        return this;
    }

    public final t H(int i10, Object obj, Object obj2, int i11, f fVar) {
        int iF = 1 << x.f(i10, i11);
        if (q(iF)) {
            int iN = n(iF);
            if (m9.t.a(obj, t(iN)) && m9.t.a(obj2, W(iN))) {
                return I(iN, iF, fVar);
            }
        } else if (r(iF)) {
            int iO = O(iF);
            t tVarN = N(iO);
            return K(tVarN, i11 == 30 ? tVarN.z(obj, obj2, fVar) : tVarN.H(i10, obj, obj2, i11 + 5, fVar), iO, iF, fVar.k());
        }
        return this;
    }

    public final t N(int i10) {
        Object obj = this.f6976d[i10];
        m9.t.c(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (t) obj;
    }

    public final int O(int i10) {
        return (this.f6976d.length - 1) - Integer.bitCount((i10 - 1) & this.f6974b);
    }

    public final b P(int i10, Object obj, Object obj2, int i11) {
        b bVarP;
        int iF = 1 << x.f(i10, i11);
        if (q(iF)) {
            int iN = n(iF);
            if (!m9.t.a(obj, t(iN))) {
                return v(iN, iF, i10, obj, obj2, i11).b();
            }
            if (W(iN) == obj2) {
                return null;
            }
            return V(iN, obj2).c();
        }
        if (!r(iF)) {
            return s(iF, obj, obj2).b();
        }
        int iO = O(iF);
        t tVarN = N(iO);
        if (i11 == 30) {
            bVarP = tVarN.h(obj, obj2);
            if (bVarP == null) {
                return null;
            }
        } else {
            bVarP = tVarN.P(i10, obj, obj2, i11 + 5);
            if (bVarP == null) {
                return null;
            }
        }
        bVarP.c(U(iO, iF, bVarP.a()));
        return bVarP;
    }

    public final t Q(int i10, Object obj, int i11) {
        int iF = 1 << x.f(i10, i11);
        if (q(iF)) {
            int iN = n(iF);
            if (m9.t.a(obj, t(iN))) {
                return R(iN, iF);
            }
        } else if (r(iF)) {
            int iO = O(iF);
            t tVarN = N(iO);
            return T(tVarN, i11 == 30 ? tVarN.i(obj) : tVarN.Q(i10, obj, i11 + 5), iO, iF);
        }
        return this;
    }

    public final boolean k(int i10, Object obj, int i11) {
        int iF = 1 << x.f(i10, i11);
        if (q(iF)) {
            return m9.t.a(obj, t(n(iF)));
        }
        if (!r(iF)) {
            return false;
        }
        t tVarN = N(O(iF));
        return i11 == 30 ? tVarN.f(obj) : tVarN.k(i10, obj, i11 + 5);
    }

    public final int m() {
        return Integer.bitCount(this.f6973a);
    }

    public final int n(int i10) {
        return Integer.bitCount((i10 - 1) & this.f6973a) * 2;
    }

    public final Object o(int i10, Object obj, int i11) {
        int iF = 1 << x.f(i10, i11);
        if (q(iF)) {
            int iN = n(iF);
            if (m9.t.a(obj, t(iN))) {
                return W(iN);
            }
            return null;
        }
        if (!r(iF)) {
            return null;
        }
        t tVarN = N(O(iF));
        return i11 == 30 ? tVarN.g(obj) : tVarN.o(i10, obj, i11 + 5);
    }

    public final Object[] p() {
        return this.f6976d;
    }

    public final boolean q(int i10) {
        return (i10 & this.f6973a) != 0;
    }

    public t(int i10, int i11, Object[] objArr) {
        this(i10, i11, objArr, null);
    }
}
