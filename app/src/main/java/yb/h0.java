package yb;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23911a;

        static {
            int[] iArr = new int[cc.x.values().length];
            try {
                iArr[cc.x.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f23911a = iArr;
        }
    }

    private static final cc.q a(g2 g2Var, cc.i iVar) {
        return g2Var.w(g2Var.g0(iVar));
    }

    private static final cc.q b(g2 g2Var, cc.i iVar) {
        cc.i iVarY;
        cc.q qVarA = a(g2Var, iVar);
        if (qVarA != null) {
            return qVarA;
        }
        if (g2Var.B0(iVar) && (iVarY = g2Var.Y((cc.m) z8.u.x0(g2Var.u0(iVar)))) != null) {
            return b(g2Var, iVarY);
        }
        return null;
    }

    public static final cc.i c(g2 g2Var, cc.i iVar) {
        m9.t.e(g2Var, "<this>");
        m9.t.e(iVar, "inlineClassType");
        return d(g2Var, iVar, new HashSet());
    }

    private static final cc.i d(g2 g2Var, cc.i iVar, HashSet hashSet) {
        cc.i iVarD;
        cc.p pVarG0 = g2Var.g0(iVar);
        if (!hashSet.add(pVarG0)) {
            return null;
        }
        cc.q qVarW = g2Var.w(pVarG0);
        if (qVarW != null) {
            cc.i iVarC = g2Var.C(qVarW);
            cc.i iVarD2 = d(g2Var, iVarC, hashSet);
            if (iVarD2 == null) {
                return null;
            }
            boolean z10 = g2Var.o0(g2Var.g0(iVarC)) || ((iVarC instanceof cc.k) && g2Var.Q((cc.k) iVarC));
            if ((iVarD2 instanceof cc.k) && g2Var.Q((cc.k) iVarD2) && g2Var.v(iVar) && z10) {
                return g2Var.J(iVarC);
            }
            return (g2Var.v(iVarD2) || !g2Var.v0(iVar)) ? iVarD2 : g2Var.J(iVarD2);
        }
        if (g2Var.o0(pVarG0)) {
            cc.i iVarE = e(g2Var, iVar);
            if (iVarE == null || (iVarD = d(g2Var, iVarE, hashSet)) == null) {
                return null;
            }
            if (!g2Var.v(iVar)) {
                return iVarD;
            }
            if (!g2Var.v(iVarD) && (!(iVarD instanceof cc.k) || !g2Var.Q((cc.k) iVarD))) {
                return g2Var.J(iVarD);
            }
        }
        return iVar;
    }

    private static final cc.i e(g2 g2Var, cc.i iVar) {
        List listP0 = g2Var.p0(g2Var.g0(iVar));
        List listU0 = g2Var.u0(iVar);
        ArrayList arrayList = new ArrayList(z8.u.w(listU0, 10));
        int i10 = 0;
        for (Object obj : listU0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                z8.u.v();
            }
            cc.i iVarY = g2Var.Y((cc.m) obj);
            if (iVarY == null) {
                iVarY = g2Var.C((cc.q) listP0.get(i10));
            }
            arrayList.add(iVarY);
            i10 = i11;
        }
        ArrayList arrayList2 = new ArrayList(z8.u.w(listP0, 10));
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            arrayList2.add(g2Var.G((cc.q) it.next()));
        }
        cc.r rVarY0 = g2Var.y0(z8.p0.r(z8.u.R0(arrayList2, arrayList)));
        cc.i iVarS = g2Var.s(iVar);
        if (iVarS == null) {
            return null;
        }
        cc.q qVarB = b(g2Var, iVarS);
        return qVarB == null ? g2Var.q0(rVarY0, iVarS) : f(g2Var, iVarS, g2Var.q0(rVarY0, g2Var.C(qVarB)));
    }

    private static final cc.i f(g2 g2Var, cc.i iVar, cc.i iVar2) {
        cc.i iVarF;
        if (a(g2Var, iVar) != null) {
            return g2Var.v(iVar) ? g2Var.J(iVar2) : iVar2;
        }
        cc.m mVar = (cc.m) z8.u.x0(g2Var.u0(iVar));
        if (a.f23911a[g2Var.c0(mVar).ordinal()] == 1) {
            iVarF = g2Var.t();
        } else {
            cc.i iVarY = g2Var.Y(mVar);
            m9.t.b(iVarY);
            iVarF = f(g2Var, iVarY, iVar2);
        }
        cc.k kVarL0 = g2Var.L0(iVarF);
        return g2Var.v(iVar) ? g2Var.J(kVarL0) : kVarL0;
    }
}
