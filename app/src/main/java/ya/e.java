package ya;

import c.j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final cc.i f23760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final qa.f0 f23761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final cc.q f23762c;

        public a(cc.i iVar, qa.f0 f0Var, cc.q qVar) {
            this.f23760a = iVar;
            this.f23761b = f0Var;
            this.f23762c = qVar;
        }

        public final qa.f0 a() {
            return this.f23761b;
        }

        public final cc.i b() {
            return this.f23760a;
        }

        public final cc.q c() {
            return this.f23762c;
        }
    }

    private final l B(cc.i iVar) {
        cc.s sVarE = E();
        if (sVarE.v0(sVarE.l0(iVar))) {
            return l.NULLABLE;
        }
        if (sVarE.v0(sVarE.T(iVar))) {
            return null;
        }
        return l.NOT_NULL;
    }

    private final m K(m mVar, m mVar2) {
        if (mVar == null) {
            return mVar2;
        }
        return (mVar2 != null && ((mVar.d() && !mVar2.d()) || ((mVar.d() || !mVar2.d()) && (mVar.c().compareTo(mVar2.c()) < 0 || mVar.c().compareTo(mVar2.c()) <= 0)))) ? mVar2 : mVar;
    }

    private final List L(cc.i iVar) {
        return m(new a(iVar, i(iVar, u()), null), new d(this, E()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable M(e eVar, cc.s sVar, a aVar) {
        cc.i iVarB;
        cc.p pVarG0;
        List listP0;
        cc.i iVarB2;
        m9.t.e(aVar, "it");
        if ((eVar.D() && (iVarB2 = aVar.b()) != null && sVar.k0(iVarB2)) || (iVarB = aVar.b()) == null || (pVarG0 = sVar.g0(iVarB)) == null || (listP0 = sVar.p0(pVarG0)) == null) {
            return null;
        }
        List listU0 = sVar.u0(aVar.b());
        Iterator it = listP0.iterator();
        Iterator it2 = listU0.iterator();
        ArrayList arrayList = new ArrayList(Math.min(z8.u.w(listP0, 10), z8.u.w(listU0, 10)));
        while (it.hasNext() && it2.hasNext()) {
            cc.q qVar = (cc.q) it.next();
            cc.i iVarY = sVar.Y((cc.m) it2.next());
            arrayList.add(iVarY == null ? new a(null, aVar.a(), qVar) : new a(iVarY, eVar.i(iVarY, aVar.a()), qVar));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List a(List list, e eVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cc.i iVarY = eVar.y((cc.i) it.next());
            if (iVarY != null) {
                arrayList.add(iVarY);
            }
        }
        return arrayList;
    }

    private static final List b(y8.o oVar) {
        return (List) oVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i h(r1 r1Var, i[] iVarArr, int i10) {
        Map mapB;
        i iVar;
        if (r1Var == null || (mapB = r1Var.b()) == null || (iVar = (i) mapB.get(Integer.valueOf(i10))) == null) {
            return (i10 < 0 || i10 >= iVarArr.length) ? i.f23789e.a() : iVarArr[i10];
        }
        return iVar;
    }

    private final qa.f0 i(cc.i iVar, qa.f0 f0Var) {
        return p().d(f0Var, q(iVar));
    }

    private final i j(cc.i iVar) {
        l lVarB;
        l lVarB2 = B(iVar);
        j jVar = null;
        if (lVarB2 == null) {
            cc.i iVarY = y(iVar);
            lVarB = iVarY != null ? B(iVarY) : null;
        } else {
            lVarB = lVarB2;
        }
        cc.s sVarE = E();
        ba.c cVar = ba.c.f6289a;
        if (cVar.l(A(sVarE.l0(iVar)))) {
            jVar = j.READ_ONLY;
        } else if (cVar.k(A(sVarE.T(iVar)))) {
            jVar = j.MUTABLE;
        }
        return new i(lVarB, jVar, E().n(iVar) || J(iVar), lVarB != lVarB2);
    }

    private final i k(a aVar) {
        Iterable iterableL;
        m mVarR;
        cc.i iVarB;
        cc.p pVarG0;
        if (aVar.b() == null) {
            cc.s sVarE = E();
            cc.q qVarC = aVar.c();
            if ((qVarC != null ? sVarE.J0(qVarC) : null) == cc.x.IN) {
                return i.f23789e.a();
            }
        }
        boolean z10 = false;
        boolean z11 = aVar.c() == null;
        cc.i iVarB2 = aVar.b();
        if (iVarB2 == null || (iterableL = q(iVarB2)) == null) {
            iterableL = z8.u.l();
        }
        cc.s sVarE2 = E();
        cc.i iVarB3 = aVar.b();
        cc.q qVarW = (iVarB3 == null || (pVarG0 = sVarE2.g0(iVarB3)) == null) ? null : sVarE2.w(pVarG0);
        boolean z12 = t() == qa.c.TYPE_PARAMETER_BOUNDS;
        if (z11) {
            if (z12 || !x() || (iVarB = aVar.b()) == null || !F(iVarB)) {
                iterableL = z8.u.s0(s(), iterableL);
            } else {
                Iterable iterableS = s();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterableS) {
                    if (!p().p(obj)) {
                        arrayList.add(obj);
                    }
                }
                iterableL = z8.u.u0(arrayList, iterableL);
            }
        }
        j jVarG = p().g(iterableL);
        m mVarH = p().h(iterableL, new ya.a(this, aVar));
        if (mVarH != null) {
            l lVarC = mVarH.c();
            if (mVarH.c() == l.NOT_NULL && qVarW != null) {
                z10 = true;
            }
            return new i(lVarC, jVarG, z10, mVarH.d());
        }
        qa.c cVarT = (z11 || z12) ? t() : qa.c.TYPE_USE;
        qa.f0 f0VarA = aVar.a();
        qa.w wVarA = f0VarA != null ? f0VarA.a(cVarT) : null;
        m mVarR2 = qVarW != null ? r(qVarW) : null;
        m mVarW = w(mVarR2, wVarA);
        boolean z13 = (mVarR2 != null ? mVarR2.c() : null) == l.NOT_NULL || !(qVarW == null || wVarA == null || !wVarA.c());
        cc.q qVarC2 = aVar.c();
        if (qVarC2 == null || (mVarR = r(qVarC2)) == null) {
            mVarR = null;
        } else if (mVarR.c() == l.NULLABLE) {
            mVarR = m.b(mVarR, l.FORCE_FLEXIBILITY, false, 2, null);
        }
        m mVarK = K(mVarR, mVarW);
        l lVarC2 = mVarK != null ? mVarK.c() : null;
        if (mVarK != null && mVarK.d()) {
            z10 = true;
        }
        return new i(lVarC2, jVarG, z13, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(e eVar, a aVar, Object obj) {
        m9.t.e(obj, "$this$extractNullability");
        return eVar.o(obj, aVar.b());
    }

    private final List m(Object obj, l9.l lVar) {
        ArrayList arrayList = new ArrayList(1);
        n(obj, arrayList, lVar);
        return arrayList;
    }

    private final void n(Object obj, List list, l9.l lVar) {
        list.add(obj);
        Iterable iterable = (Iterable) lVar.m(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                n(it.next(), list, lVar);
            }
        }
    }

    private final m r(cc.q qVar) {
        cc.s sVarE = E();
        if (!I(qVar)) {
            return null;
        }
        List listA0 = sVarE.a0(qVar);
        if (!j0.a(listA0) || !listA0.isEmpty()) {
            for (Object item : listA0) {
                if (!sVarE.w0((cc.i) item)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object candidate : listA0) {
                        if (B((cc.i) candidate) != null) {
                            arrayList.add(candidate);
                        }
                    }
                    y8.o oVarB = y8.p.b(y8.s.NONE, new b(listA0, this));
                    List listB;
                    if (!arrayList.isEmpty()) {
                        boolean found = false;
                        for (Object candidate : arrayList) {
                            if (C((cc.i) candidate)) {
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            return new m(l.FORCE_FLEXIBILITY, false);
                        }
                        listB = listA0;
                    } else {
                        List listB2 = b(oVarB);
                        if (listB2.isEmpty()) {
                            break;
                        }
                        List candidates = b(oVarB);
                        boolean found = false;
                        if (!j0.a(candidates) || !candidates.isEmpty()) {
                            for (Object candidate : candidates) {
                                if (C((cc.i) candidate)) {
                                    found = true;
                                    break;
                                }
                            }
                        }
                        if (!found) {
                            return new m(l.FORCE_FLEXIBILITY, true);
                        }
                        listB = b(oVarB);
                    }
                    l lVar = l.NULLABLE;
                    if (!j0.a(listB) || !listB.isEmpty()) {
                        for (Object candidate : listB) {
                            if (!sVarE.v((cc.i) candidate)) {
                                lVar = l.NOT_NULL;
                                break;
                            }
                        }
                    }
                    return new m(lVar, listB != listA0);
                }
            }
        }
        return null;
    }
    public abstract gb.d A(cc.i iVar);

    public boolean C(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        return true;
    }

    public abstract boolean D();

    public abstract cc.s E();

    public abstract boolean F(cc.i iVar);

    public abstract boolean G();

    public abstract boolean H(cc.i iVar, cc.i iVar2);

    public abstract boolean I(cc.q qVar);

    public abstract boolean J(cc.i iVar);

    public final l9.l g(cc.i iVar, Iterable iterable, r1 r1Var, boolean z10) {
        int size;
        cc.i iVarB;
        m9.t.e(iVar, "<this>");
        m9.t.e(iterable, "overrides");
        List listL = L(iVar);
        ArrayList arrayList = new ArrayList(z8.u.w(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(L((cc.i) it.next()));
        }
        if (z()) {
            size = 1;
        } else {
            if (G() && (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty())) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!H(iVar, (cc.i) it2.next())) {
                            size = 1;
                        }
                    }
                }
            }
            size = listL.size();
        }
        i[] iVarArr = new i[size];
        int i10 = 0;
        while (i10 < size) {
            i iVarK = k((a) listL.get(i10));
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                a aVar = (a) z8.u.e0((List) it3.next(), i10);
                i iVarJ = (aVar == null || (iVarB = aVar.b()) == null) ? null : j(iVarB);
                if (iVarJ != null) {
                    arrayList2.add(iVarJ);
                }
            }
            iVarArr[i10] = t1.a(iVarK, arrayList2, i10 == 0 && G(), i10 == 0 && v(), z10);
            i10++;
        }
        return new c(r1Var, iVarArr);
    }

    public abstract boolean o(Object obj, cc.i iVar);

    public abstract qa.b p();

    public abstract Iterable q(cc.i iVar);

    public abstract Iterable s();

    public abstract qa.c t();

    public abstract qa.f0 u();

    public abstract boolean v();

    protected abstract m w(m mVar, qa.w wVar);

    public abstract boolean x();

    public abstract cc.i y(cc.i iVar);

    public boolean z() {
        return false;
    }
}
