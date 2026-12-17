package yb;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f23903a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f23904b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f23906b;

        static {
            int[] iArr = new int[cc.x.values().length];
            try {
                iArr[cc.x.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[cc.x.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[cc.x.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23905a = iArr;
            int[] iArr2 = new int[t1.b.values().length];
            try {
                iArr2[t1.b.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[t1.b.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[t1.b.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f23906b = iArr2;
        }
    }

    private g() {
    }

    private final boolean A(cc.s sVar, cc.i iVar, cc.i iVar2, cc.p pVar) {
        cc.j jVarE = cc.t.e(sVar, iVar);
        if (jVarE instanceof cc.d) {
            cc.d dVar = (cc.d) jVarE;
            if (cc.t.I(sVar, dVar) || !cc.t.K(sVar, cc.t.U(sVar, cc.t.X(sVar, dVar))) || cc.t.g(sVar, dVar) != cc.b.FOR_SUBTYPING) {
                return false;
            }
            cc.t.Y(sVar, iVar2);
        }
        return false;
    }

    private final List B(cc.s sVar, List list) {
        if (list.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                cc.l lVarB = cc.t.b(sVar, (cc.j) obj);
                int iX0 = sVar.x0(lVarB);
                int i10 = 0;
                while (true) {
                    if (i10 >= iX0) {
                        arrayList.add(obj);
                        break;
                    }
                    cc.i iVarM = cc.t.m(sVar, sVar.i0(lVarB, i10));
                    if ((iVarM != null ? cc.t.d(sVar, iVarM) : null) != null) {
                        break;
                    }
                    i10++;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return list;
    }

    private final Boolean c(t1 t1Var, cc.s sVar, cc.j jVar, cc.j jVar2) {
        if (!cc.t.C(sVar, jVar) && !cc.t.C(sVar, jVar2)) {
            return null;
        }
        if (f(sVar, jVar) && f(sVar, jVar2)) {
            return Boolean.TRUE;
        }
        if (cc.t.C(sVar, jVar)) {
            if (g(sVar, t1Var, jVar, jVar2, false)) {
                return Boolean.TRUE;
            }
        } else if (cc.t.C(sVar, jVar2) && (e(sVar, jVar) || g(sVar, t1Var, jVar2, jVar, true))) {
            return Boolean.TRUE;
        }
        return null;
    }

    private static final boolean d(cc.s sVar, cc.j jVar) {
        cc.i iVarM;
        cc.j jVarA0;
        return (jVar instanceof cc.d) && (iVarM = cc.t.m(sVar, cc.t.U(sVar, cc.t.X(sVar, (cc.d) jVar)))) != null && (jVarA0 = cc.t.a0(sVar, iVarM)) != null && cc.t.C(sVar, jVarA0);
    }

    private static final boolean e(cc.s sVar, cc.j jVar) {
        cc.p pVarZ = cc.t.Z(sVar, jVar);
        if (!(pVarZ instanceof cc.h)) {
            return false;
        }
        Collection collectionW = cc.t.W(sVar, pVarZ);
        if ((collectionW instanceof Collection) && collectionW.isEmpty()) {
            return false;
        }
        Iterator it = collectionW.iterator();
        while (it.hasNext()) {
            cc.j jVarE = cc.t.e(sVar, (cc.i) it.next());
            if (jVarE != null && cc.t.C(sVar, jVarE)) {
                return true;
            }
        }
        return false;
    }

    private static final boolean f(cc.s sVar, cc.j jVar) {
        return cc.t.C(sVar, jVar) || d(sVar, jVar);
    }

    private static final boolean g(cc.s sVar, t1 t1Var, cc.j jVar, cc.j jVar2, boolean z10) {
        t1 t1Var2;
        cc.j jVar3;
        Collection<cc.i> collectionT = cc.t.T(sVar, jVar);
        if ((collectionT instanceof Collection) && collectionT.isEmpty()) {
            return false;
        }
        for (cc.i iVar : collectionT) {
            if (m9.t.a(cc.t.Y(sVar, iVar), cc.t.Z(sVar, jVar2))) {
                return true;
            }
            if (z10) {
                t1Var2 = t1Var;
                jVar3 = jVar2;
                if (w(f23903a, t1Var2, jVar3, iVar, false, 8, null)) {
                    return true;
                }
            } else {
                t1Var2 = t1Var;
                jVar3 = jVar2;
            }
            t1Var = t1Var2;
            jVar2 = jVar3;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x011d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0123  */
    private final Boolean h(t1 t1Var, cc.s sVar, cc.j jVar, cc.j jVar2) {
        cc.q qVarP;
        boolean z10 = false;
        if (cc.t.z(sVar, jVar) || cc.t.z(sVar, jVar2)) {
            if (t1Var.n()) {
                return Boolean.TRUE;
            }
            return (!cc.t.F(sVar, jVar) || cc.t.F(sVar, jVar2)) ? Boolean.valueOf(d.f23873a.b(sVar, cc.t.c0(sVar, jVar, false), cc.t.c0(sVar, jVar2, false))) : Boolean.FALSE;
        }
        if (cc.t.M(sVar, jVar) && cc.t.M(sVar, jVar2)) {
            return Boolean.valueOf(s(sVar, jVar, jVar2) || t1Var.o());
        }
        if (cc.t.L(sVar, jVar) || cc.t.L(sVar, jVar2)) {
            return Boolean.valueOf(t1Var.o());
        }
        cc.d dVarC = cc.t.c(sVar, jVar2);
        cc.i iVarP = dVarC != null ? cc.t.P(sVar, dVarC) : null;
        if (dVarC != null && iVarP != null) {
            if (cc.t.F(sVar, jVar2)) {
                iVarP = cc.t.b0(sVar, iVarP, true);
            } else if (cc.t.w(sVar, jVar2)) {
                iVarP = cc.t.Q(sVar, iVarP);
            }
            int i10 = a.f23906b[t1Var.g(jVar, dVarC).ordinal()];
            if (i10 == 1) {
                return Boolean.valueOf(w(this, t1Var, jVar, iVarP, false, 8, null));
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new y8.t();
                }
            } else if (w(this, t1Var, jVar, iVarP, false, 8, null)) {
                return Boolean.TRUE;
            }
        }
        cc.p pVarZ = cc.t.Z(sVar, jVar2);
        if (cc.t.E(sVar, pVarZ)) {
            cc.t.F(sVar, jVar2);
            Collection collectionW = cc.t.W(sVar, pVarZ);
            if ((collectionW instanceof Collection) && collectionW.isEmpty()) {
                z10 = true;
            } else {
                Iterator it = collectionW.iterator();
                while (it.hasNext()) {
                    if (!w(f23903a, t1Var, jVar, (cc.i) it.next(), false, 8, null)) {
                    }
                }
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
        cc.p pVarZ2 = cc.t.Z(sVar, jVar);
        if (jVar instanceof cc.d) {
            qVarP = p(sVar, jVar2, jVar);
            if (qVarP != null && cc.t.p(sVar, qVarP, cc.t.Z(sVar, jVar2))) {
                return Boolean.TRUE;
            }
        } else if (cc.t.E(sVar, pVarZ2)) {
            Collection collectionW2 = cc.t.W(sVar, pVarZ2);
            if ((collectionW2 instanceof Collection) && collectionW2.isEmpty()) {
                qVarP = p(sVar, jVar2, jVar);
                if (qVarP != null) {
                    return Boolean.TRUE;
                }
            } else {
                Iterator it2 = collectionW2.iterator();
                while (it2.hasNext()) {
                    if (!(((cc.i) it2.next()) instanceof cc.d)) {
                    }
                }
                qVarP = p(sVar, jVar2, jVar);
                if (qVarP != null) {
                    return Boolean.TRUE;
                }
            }
        }
        return null;
    }

    private final List i(t1 t1Var, cc.s sVar, cc.j jVar, cc.p pVar) {
        t1.c cVarZ;
        List listH = cc.t.h(sVar, jVar, pVar);
        if (listH != null) {
            return listH;
        }
        if (!cc.t.t(sVar, pVar) && cc.t.s(sVar, jVar)) {
            return z8.u.l();
        }
        if (cc.t.u(sVar, pVar)) {
            if (!sVar.B(cc.t.Z(sVar, jVar), pVar)) {
                return z8.u.l();
            }
            cc.j jVarA0 = sVar.A0(jVar, cc.b.FOR_SUBTYPING);
            if (jVarA0 != null) {
                jVar = jVarA0;
            }
            return z8.u.e(jVar);
        }
        ic.j jVar2 = new ic.j();
        t1Var.k();
        ArrayDeque arrayDequeH = t1Var.h();
        m9.t.b(arrayDequeH);
        Set setI = t1Var.i();
        m9.t.b(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            cc.j jVar3 = (cc.j) arrayDequeH.pop();
            m9.t.b(jVar3);
            if (setI.add(jVar3)) {
                cc.j jVarA1 = sVar.A0(jVar3, cc.b.FOR_SUBTYPING);
                if (jVarA1 == null) {
                    jVarA1 = jVar3;
                }
                if (sVar.B(cc.t.Z(sVar, jVarA1), pVar)) {
                    jVar2.add(jVarA1);
                    cVarZ = t1.c.C0407c.f24010a;
                } else {
                    cVarZ = cc.t.a(sVar, jVarA1) == 0 ? t1.c.b.f24009a : t1Var.j().Z(jVarA1);
                }
                if (m9.t.a(cVarZ, t1.c.C0407c.f24010a)) {
                    cVarZ = null;
                }
                if (cVarZ != null) {
                    cc.s sVarJ = t1Var.j();
                    Iterator it = sVarJ.M0(sVarJ.g(jVar3)).iterator();
                    while (it.hasNext()) {
                        arrayDequeH.add(cVarZ.a(t1Var, (cc.i) it.next()));
                    }
                }
            }
        }
        t1Var.e();
        return jVar2;
    }

    private final List j(t1 t1Var, cc.s sVar, cc.j jVar, cc.p pVar) {
        return B(sVar, i(t1Var, sVar, jVar, pVar));
    }

    private final boolean k(t1 t1Var, cc.s sVar, cc.i iVar, cc.i iVar2, boolean z10) {
        cc.i iVarP = t1Var.p(t1Var.q(iVar));
        cc.i iVarP2 = t1Var.p(t1Var.q(iVar2));
        if (t1Var.m() && cc.t.A(sVar, iVarP) && cc.t.v(sVar, iVarP2)) {
            cc.g gVarD = cc.t.d(sVar, iVarP);
            m9.t.b(gVarD);
            cc.j jVarN = cc.t.N(sVar, gVarD);
            cc.j jVarE = cc.t.e(sVar, iVarP2);
            m9.t.b(jVarE);
            return k(t1Var, sVar, jVarN, cc.t.R(sVar, jVarE), z10);
        }
        Boolean boolH = h(t1Var, sVar, cc.t.O(sVar, iVarP), cc.t.a0(sVar, iVarP2));
        if (boolH == null) {
            Boolean boolC = t1Var.c(iVarP, iVarP2, z10);
            return boolC != null ? boolC.booleanValue() : x(t1Var, sVar, cc.t.O(sVar, iVarP), cc.t.a0(sVar, iVarP2));
        }
        boolean zBooleanValue = boolH.booleanValue();
        t1Var.c(iVarP, iVarP2, z10);
        return zBooleanValue;
    }

    private final cc.q p(cc.s sVar, cc.i iVar, cc.i iVar2) {
        cc.i iVarM;
        int iA = cc.t.a(sVar, iVar);
        int i10 = 0;
        while (true) {
            if (i10 >= iA) {
                return null;
            }
            cc.m mVarJ = cc.t.j(sVar, iVar, i10);
            cc.m mVar = cc.t.K(sVar, mVarJ) ? null : mVarJ;
            if (mVar != null && (iVarM = cc.t.m(sVar, mVar)) != null) {
                boolean z10 = cc.t.r(sVar, cc.t.O(sVar, iVarM)) && cc.t.r(sVar, cc.t.O(sVar, iVar2));
                if (m9.t.a(iVarM, iVar2) || (z10 && m9.t.a(cc.t.Y(sVar, iVarM), cc.t.Y(sVar, iVar2)))) {
                    return cc.t.l(sVar, cc.t.Y(sVar, iVar), i10);
                }
                cc.q qVarP = p(sVar, iVarM, iVar2);
                if (qVarP != null) {
                    return qVarP;
                }
            }
            i10++;
        }
    }

    private final boolean q(t1 t1Var, cc.s sVar, cc.j jVar) {
        cc.p pVarZ = cc.t.Z(sVar, jVar);
        if (cc.t.t(sVar, pVarZ)) {
            return cc.t.H(sVar, pVarZ);
        }
        if (cc.t.H(sVar, cc.t.Z(sVar, jVar))) {
            return true;
        }
        t1Var.k();
        ArrayDeque arrayDequeH = t1Var.h();
        m9.t.b(arrayDequeH);
        Set setI = t1Var.i();
        m9.t.b(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            cc.j jVar2 = (cc.j) arrayDequeH.pop();
            m9.t.b(jVar2);
            if (setI.add(jVar2)) {
                t1.c cVar = cc.t.s(sVar, jVar2) ? t1.c.C0407c.f24010a : t1.c.b.f24009a;
                if (m9.t.a(cVar, t1.c.C0407c.f24010a)) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    cc.s sVarJ = t1Var.j();
                    Iterator it = sVarJ.M0(sVarJ.g(jVar2)).iterator();
                    while (it.hasNext()) {
                        cc.j jVarA = cVar.a(t1Var, (cc.i) it.next());
                        if (cc.t.H(sVar, cc.t.Z(sVar, jVarA))) {
                            t1Var.e();
                            return true;
                        }
                        arrayDequeH.add(jVarA);
                    }
                }
            }
        }
        t1Var.e();
        return false;
    }

    private final boolean r(cc.s sVar, cc.i iVar) {
        return (!cc.t.x(sVar, cc.t.Y(sVar, iVar)) || cc.t.y(sVar, iVar) || cc.t.v(sVar, iVar) || cc.t.G(sVar, iVar) || cc.t.B(sVar, iVar)) ? false : true;
    }

    private final boolean s(cc.s sVar, cc.j jVar, cc.j jVar2) {
        if (cc.t.Z(sVar, jVar) != cc.t.Z(sVar, jVar2)) {
            return false;
        }
        if (cc.t.w(sVar, jVar) || !cc.t.w(sVar, jVar2)) {
            return !cc.t.F(sVar, jVar) || cc.t.F(sVar, jVar2);
        }
        return false;
    }

    public static /* synthetic */ boolean w(g gVar, t1 t1Var, cc.i iVar, cc.i iVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return gVar.v(t1Var, iVar, iVar2, z10);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    private final boolean x(t1 t1Var, cc.s sVar, cc.j jVar, cc.j jVar2) {
        Collection<cc.j> arrayList;
        cc.j jVarE;
        cc.p pVar;
        cc.i iVarM;
        if (f23904b) {
            if (!cc.t.J(sVar, jVar) && !cc.t.E(sVar, cc.t.Z(sVar, jVar))) {
                t1Var.l(jVar);
            }
            if (!cc.t.J(sVar, jVar2)) {
                t1Var.l(jVar2);
            }
        }
        if (!c.f23870a.d(t1Var, jVar, jVar2)) {
            return false;
        }
        Boolean boolC = c(t1Var, sVar, jVar, jVar2);
        if (boolC != null) {
            boolean zBooleanValue = boolC.booleanValue();
            t1.d(t1Var, jVar, jVar2, false, 4, null);
            return zBooleanValue;
        }
        cc.p pVarZ = cc.t.Z(sVar, jVar2);
        if ((sVar.B(cc.t.Z(sVar, jVar), pVarZ) && cc.t.S(sVar, pVarZ) == 0) || cc.t.q(sVar, cc.t.Z(sVar, jVar2))) {
            return true;
        }
        List<cc.j> listN = n(t1Var, jVar, pVarZ);
        int i10 = 10;
        boolean z11 = false;
        if (listN.size() > 1) {
            cc.s sVarJ = t1Var.j();
            cc.v vVar = sVarJ instanceof cc.v ? (cc.v) sVarJ : null;
            z11 = vVar != null && vVar.n0();
        }
        if (z11) {
            arrayList = new LinkedHashSet();
            for (cc.j jVar4 : listN) {
                cc.j jVarE2 = cc.t.e(sVar, t1Var.p(jVar4));
                if (jVarE2 != null) {
                    jVar4 = jVarE2;
                }
                arrayList.add(jVar4);
            }
        } else {
            arrayList = new ArrayList(z8.u.w(listN, 10));
            for (cc.j jVar3 : listN) {
                jVarE = cc.t.e(sVar, t1Var.p(jVar3));
                if (jVarE != null) {
                    jVar3 = jVarE;
                }
                arrayList.add(jVar3);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return q(t1Var, sVar, jVar);
        }
        if (size == 1) {
            return t(t1Var, sVar, cc.t.b(sVar, (cc.j) z8.u.a0(arrayList)), jVar2);
        }
        cc.a aVar = new cc.a(cc.t.S(sVar, pVarZ));
        int iS = cc.t.S(sVar, pVarZ);
        int i11 = 0;
        boolean z10 = false;
        while (i11 < iS) {
            z10 = z10 || cc.t.o(sVar, cc.t.l(sVar, pVarZ, i11)) != cc.x.OUT;
            if (z10) {
                pVar = pVarZ;
            } else {
                ArrayList arrayList2 = new ArrayList(z8.u.w(arrayList, i10));
                for (cc.j jVar5 : arrayList) {
                    cc.m mVarK = cc.t.k(sVar, jVar5, i11);
                    if (mVarK != null) {
                        cc.p pVar2 = pVarZ;
                        if (cc.t.n(sVar, mVarK) != cc.x.INV) {
                            mVarK = null;
                        }
                        if (mVarK != null && (iVarM = cc.t.m(sVar, mVarK)) != null) {
                            arrayList2.add(iVarM);
                            pVarZ = pVar2;
                        }
                    }
                    throw new IllegalStateException(("Incorrect type: " + jVar5 + ", subType: " + jVar + ", superType: " + jVar2).toString());
                }
                pVar = pVarZ;
                aVar.add(cc.t.f(sVar, sVar.h0(arrayList2)));
            }
            i11++;
            pVarZ = pVar;
            i10 = 10;
        }
        if (z10 || !t(t1Var, sVar, aVar, jVar2)) {
            return t1Var.r(new e(arrayList, t1Var, sVar, jVar2));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 y(Collection collection, t1 t1Var, cc.s sVar, cc.j jVar, t1.a aVar) {
        m9.t.e(aVar, "$this$runForkingPoint");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            aVar.a(new f(t1Var, sVar, (cc.j) it.next(), jVar));
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(t1 t1Var, cc.s sVar, cc.j jVar, cc.j jVar2) {
        return f23903a.t(t1Var, sVar, cc.t.b(sVar, jVar), jVar2);
    }

    public final cc.x l(cc.x xVar, cc.x xVar2) {
        m9.t.e(xVar, "declared");
        m9.t.e(xVar2, "useSite");
        cc.x xVar3 = cc.x.INV;
        if (xVar == xVar3) {
            return xVar2;
        }
        if (xVar2 == xVar3 || xVar == xVar2) {
            return xVar;
        }
        return null;
    }

    public final boolean m(t1 t1Var, cc.i iVar, cc.i iVar2) {
        m9.t.e(t1Var, "state");
        m9.t.e(iVar, "a");
        m9.t.e(iVar2, "b");
        cc.s sVarJ = t1Var.j();
        if (iVar == iVar2) {
            return true;
        }
        g gVar = f23903a;
        if (gVar.r(sVarJ, iVar) && gVar.r(sVarJ, iVar2)) {
            cc.i iVarP = t1Var.p(t1Var.q(iVar));
            cc.i iVarP2 = t1Var.p(t1Var.q(iVar2));
            cc.j jVarL0 = sVarJ.l0(iVarP);
            if (!sVarJ.B(sVarJ.g0(iVarP), sVarJ.g0(iVarP2))) {
                return false;
            }
            if (sVarJ.z0(jVarL0) == 0) {
                return sVarJ.r(iVarP) || sVarJ.r(iVarP2) || sVarJ.v0(jVarL0) == sVarJ.v0(sVarJ.l0(iVarP2));
            }
        }
        return w(gVar, t1Var, iVar, iVar2, false, 8, null) && w(gVar, t1Var, iVar2, iVar, false, 8, null);
    }

    public final List n(t1 t1Var, cc.j jVar, cc.p pVar) {
        m9.t.e(t1Var, "state");
        m9.t.e(jVar, "subType");
        m9.t.e(pVar, "superConstructor");
        return f23903a.o(t1Var, t1Var.j(), jVar, pVar);
    }

    public final List o(t1 t1Var, cc.s sVar, cc.j jVar, cc.p pVar) {
        t1.c cVar;
        m9.t.e(t1Var, "state");
        m9.t.e(sVar, "c");
        m9.t.e(jVar, "subType");
        m9.t.e(pVar, "superConstructor");
        if (cc.t.s(sVar, jVar)) {
            return j(t1Var, sVar, jVar, pVar);
        }
        if (!cc.t.t(sVar, pVar) && !cc.t.D(sVar, pVar)) {
            return i(t1Var, sVar, jVar, pVar);
        }
        ic.j jVar2 = new ic.j();
        t1Var.k();
        ArrayDeque arrayDequeH = t1Var.h();
        m9.t.b(arrayDequeH);
        Set setI = t1Var.i();
        m9.t.b(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            cc.j jVar3 = (cc.j) arrayDequeH.pop();
            m9.t.b(jVar3);
            if (setI.add(jVar3)) {
                if (cc.t.s(sVar, jVar3)) {
                    jVar2.add(jVar3);
                    cVar = t1.c.C0407c.f24010a;
                } else {
                    cVar = t1.c.b.f24009a;
                }
                if (m9.t.a(cVar, t1.c.C0407c.f24010a)) {
                    cVar = null;
                }
                if (cVar != null) {
                    cc.s sVarJ = t1Var.j();
                    Iterator it = sVarJ.M0(sVarJ.g(jVar3)).iterator();
                    while (it.hasNext()) {
                        arrayDequeH.add(cVar.a(t1Var, (cc.i) it.next()));
                    }
                }
            }
        }
        t1Var.e();
        ArrayList arrayList = new ArrayList();
        for (cc.j jVar4 : (Iterable<cc.j>) jVar2) {
            g gVar = f23903a;
            m9.t.b(jVar4);
            z8.u.B(arrayList, gVar.j(t1Var, sVar, jVar4, pVar));
        }
        return arrayList;
    }

    public final boolean t(t1 t1Var, cc.s sVar, cc.l lVar, cc.j jVar) {
        boolean zM;
        t1 t1Var2 = t1Var;
        m9.t.e(t1Var2, "state");
        m9.t.e(sVar, "c");
        m9.t.e(lVar, "capturedSubArguments");
        m9.t.e(jVar, "superType");
        cc.p pVarZ = cc.t.Z(sVar, jVar);
        int iV = cc.t.V(sVar, lVar);
        int iS = cc.t.S(sVar, pVarZ);
        if (iV != iS || iV != cc.t.a(sVar, jVar)) {
            return false;
        }
        for (int i10 = 0; i10 < iS; i10++) {
            cc.m mVarJ = cc.t.j(sVar, jVar, i10);
            cc.i iVarM = cc.t.m(sVar, mVarJ);
            if (iVarM != null) {
                cc.m mVarI = cc.t.i(sVar, lVar, i10);
                cc.t.n(sVar, mVarI);
                cc.x xVar = cc.x.INV;
                cc.i iVarM2 = cc.t.m(sVar, mVarI);
                m9.t.b(iVarM2);
                cc.x xVarL = l(cc.t.o(sVar, cc.t.l(sVar, pVarZ, i10)), cc.t.n(sVar, mVarJ));
                if (xVarL == null) {
                    return t1Var2.n();
                }
                if (xVarL != xVar || (!A(sVar, iVarM2, iVarM, pVarZ) && !A(sVar, iVarM, iVarM2, pVarZ))) {
                    if (t1.a(t1Var2) > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + iVarM2).toString());
                    }
                    t1.b(t1Var2, t1.a(t1Var2) + 1);
                    int i11 = a.f23905a[xVarL.ordinal()];
                    if (i11 == 1) {
                        zM = f23903a.m(t1Var2, iVarM2, iVarM);
                    } else if (i11 == 2) {
                        t1Var2 = t1Var;
                        zM = w(f23903a, t1Var2, iVarM2, iVarM, false, 8, null);
                    } else {
                        if (i11 != 3) {
                            throw new y8.t();
                        }
                        zM = w(f23903a, t1Var2, iVarM, iVarM2, false, 8, null);
                        t1Var2 = t1Var;
                    }
                    t1.b(t1Var2, t1.a(t1Var2) - 1);
                    if (!zM) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean u(t1 t1Var, cc.i iVar, cc.i iVar2) {
        m9.t.e(t1Var, "state");
        m9.t.e(iVar, "subType");
        m9.t.e(iVar2, "superType");
        return w(this, t1Var, iVar, iVar2, false, 8, null);
    }

    public final boolean v(t1 t1Var, cc.i iVar, cc.i iVar2, boolean z10) {
        m9.t.e(t1Var, "state");
        m9.t.e(iVar, "subType");
        m9.t.e(iVar2, "superType");
        if (iVar == iVar2) {
            return true;
        }
        if (!t1Var.f(iVar, iVar2)) {
            return false;
        }
        return f23903a.k(t1Var, t1Var.j(), iVar, iVar2, z10);
    }
}
