package androidx.compose.ui.focus;

import androidx.appcompat.app.g0;
import java.util.Spliterator;
import j2.f1;
import j2.__NativeAlias_j1_bf2635;
import j2.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2391a;

        static {
            int[] iArr = new int[p1.p.values().length];
            try {
                iArr[p1.p.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p1.p.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p1.p.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p1.p.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f2391a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ q f2392q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ q f2393r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ q f2394s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f2395t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ l9.l f2396u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(q qVar, q qVar2, q qVar3, int i10, l9.l lVar) {
            super(1);
            this.f2392q = qVar;
            this.f2393r = qVar2;
            this.f2394s = qVar3;
            this.f2395t = i10;
            this.f2396u = lVar;
        }

        public final Boolean a(h2.c.a aVar) {
            if (this.f2392q != j2.l.q(this.f2393r).getFocusOwner().s()) {
                return Boolean.TRUE;
            }
            boolean zI = v.i(this.f2393r, this.f2394s, this.f2395t, this.f2396u);
            Boolean boolValueOf = Boolean.valueOf(zI);
            if (zI || !aVar.a()) {
                return boolValueOf;
            }
            return null;
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            g0.a(obj);
            return a(null);
        }
    }

    private static final boolean b(q qVar, l9.l lVar) {
        p1.p pVarG0 = qVar.g0();
        int[] iArr = a.f2391a;
        int i10 = iArr[pVarG0.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return g(qVar, lVar);
            }
            if (i10 != 4) {
                throw new y8.t();
            }
            if (!g(qVar, lVar)) {
                if (!(qVar.j2().q() ? ((Boolean) lVar.m(qVar)).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        q qVarF = __NativeAlias_s_1c71e6.f(qVar);
        if (qVarF == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i11 = iArr[qVarF.g0().ordinal()];
        if (i11 == 1) {
            return b(qVarF, lVar) || d(qVar, qVarF, d.f2344b.f(), lVar) || (qVarF.j2().q() && ((Boolean) lVar.m(qVarF)).booleanValue());
        }
        if (i11 == 2 || i11 == 3) {
            return d(qVar, qVarF, d.f2344b.f(), lVar);
        }
        if (i11 != 4) {
            throw new y8.t();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    private static final boolean c(q qVar, l9.l lVar) {
        int i10 = a.f2391a[qVar.g0().ordinal()];
        if (i10 == 1) {
            q qVarF = __NativeAlias_s_1c71e6.f(qVar);
            if (qVarF != null) {
                return c(qVarF, lVar) || d(qVar, qVarF, d.f2344b.e(), lVar);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (i10 == 2 || i10 == 3) {
            return h(qVar, lVar);
        }
        if (i10 == 4) {
            return qVar.j2().q() ? ((Boolean) lVar.m(qVar)).booleanValue() : h(qVar, lVar);
        }
        throw new y8.t();
    }

    private static final boolean d(q qVar, q qVar2, int i10, l9.l lVar) {
        if (i(qVar, qVar2, i10, lVar)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.a.a(qVar, i10, new b(j2.l.q(qVar).getFocusOwner().s(), qVar, qVar2, i10, lVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private static final boolean e(q qVar) {
        k1.n.c cVar;
        f1 f1VarS0;
        int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        if (!qVar.B().I1()) {
            g2.a.b("visitAncestors called on an unattached node");
        }
        k1.n.c cVarF1 = qVar.B().F1();
        n0 n0VarP = j2.l.p(qVar);
        loop0: while (true) {
            cVar = null;
            if (n0VarP == null) {
                break;
            }
            if ((n0VarP.s0().k().y1() & iA) != 0) {
                while (cVarF1 != null) {
                    if ((cVarF1.D1() & iA) != 0) {
                        k1.n.c cVarI = cVarF1;
                        z0.c cVar2 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof q) {
                                cVar = cVarI;
                                break loop0;
                            }
                            if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                int i10 = 0;
                                for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVarI = cVarF2;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar2.b(cVarI);
                                                cVarI = null;
                                            }
                                            cVar2.b(cVarF2);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            cVarI = j2.l.i(cVar2);
                        }
                    }
                    cVarF1 = cVarF1.F1();
                }
            }
            n0VarP = n0VarP.z0();
            cVarF1 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
        }
        return cVar == null;
    }

    public static final boolean f(q qVar, int i10, l9.l lVar) {
        d.a aVar = d.f2344b;
        if (d.l(i10, aVar.e())) {
            return c(qVar, lVar);
        }
        if (d.l(i10, aVar.f())) {
            return b(qVar, lVar);
        }
        throw new IllegalStateException("This function should only be used for 1-D focus search");
    }

    private static final boolean g(q qVar, l9.l lVar) {
        z0.c cVar = new z0.c(new q[16], 0);
        int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        if (!qVar.B().I1()) {
            g2.a.b("visitChildren called on an unattached node");
        }
        z0.c cVar2 = new z0.c(new k1.n.c[16], 0);
        k1.n.c cVarZ1 = qVar.B().z1();
        if (cVarZ1 == null) {
            j2.l.c(cVar2, qVar.B(), false);
        } else {
            cVar2.b(cVarZ1);
        }
        while (cVar2.n() != 0) {
            k1.n.c cVarI = (k1.n.c) cVar2.t(cVar2.n() - 1);
            if ((cVarI.y1() & iA) == 0) {
                j2.l.c(cVar2, cVarI, false);
            } else {
                while (cVarI != null) {
                    if ((cVarI.D1() & iA) != 0) {
                        z0.c cVar3 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof q) {
                                cVar.b((q) cVarI);
                            } else if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                int i10 = 0;
                                for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVarI = cVarF2;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar3.b(cVarI);
                                                cVarI = null;
                                            }
                                            cVar3.b(cVarF2);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            cVarI = j2.l.i(cVar3);
                        }
                        break;
                    }
                    cVarI = cVarI.z1();
                }
            }
        }
        cVar.z(u.f2390a);
        int iN = cVar.n() - 1;
        Object[] objArr = cVar.f24249p;
        if (iN < objArr.length) {
            while (iN >= 0) {
                q qVar2 = (q) objArr[iN];
                if (__NativeAlias_s_1c71e6.g(qVar2) && b(qVar2, lVar)) {
                    return true;
                }
                iN--;
            }
        }
        return false;
    }

    private static final boolean h(q qVar, l9.l lVar) {
        z0.c cVar = new z0.c(new q[16], 0);
        int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        if (!qVar.B().I1()) {
            g2.a.b("visitChildren called on an unattached node");
        }
        z0.c cVar2 = new z0.c(new k1.n.c[16], 0);
        k1.n.c cVarZ1 = qVar.B().z1();
        if (cVarZ1 == null) {
            j2.l.c(cVar2, qVar.B(), false);
        } else {
            cVar2.b(cVarZ1);
        }
        while (cVar2.n() != 0) {
            k1.n.c cVarI = (k1.n.c) cVar2.t(cVar2.n() - 1);
            if ((cVarI.y1() & iA) == 0) {
                j2.l.c(cVar2, cVarI, false);
            } else {
                while (cVarI != null) {
                    if ((cVarI.D1() & iA) != 0) {
                        z0.c cVar3 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof q) {
                                cVar.b((q) cVarI);
                            } else if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                int i10 = 0;
                                for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVarI = cVarF2;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar3.b(cVarI);
                                                cVarI = null;
                                            }
                                            cVar3.b(cVarF2);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            cVarI = j2.l.i(cVar3);
                        }
                        break;
                    }
                    cVarI = cVarI.z1();
                }
            }
        }
        cVar.z(u.f2390a);
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        for (int i11 = 0; i11 < iN; i11++) {
            q qVar2 = (q) objArr[i11];
            if (__NativeAlias_s_1c71e6.g(qVar2) && c(qVar2, lVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(q qVar, q qVar2, int i10, l9.l lVar) {
        if (qVar.g0() != p1.p.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        z0.c cVar = new z0.c(new q[16], 0);
        int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        if (!qVar.B().I1()) {
            g2.a.b("visitChildren called on an unattached node");
        }
        z0.c cVar2 = new z0.c(new k1.n.c[16], 0);
        k1.n.c cVarZ1 = qVar.B().z1();
        if (cVarZ1 == null) {
            j2.l.c(cVar2, qVar.B(), false);
        } else {
            cVar2.b(cVarZ1);
        }
        while (cVar2.n() != 0) {
            k1.n.c cVarI = (k1.n.c) cVar2.t(cVar2.n() - 1);
            if ((cVarI.y1() & iA) == 0) {
                j2.l.c(cVar2, cVarI, false);
            } else {
                while (cVarI != null) {
                    if ((cVarI.D1() & iA) != 0) {
                        z0.c cVar3 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof q) {
                                cVar.b((q) cVarI);
                            } else if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                int i11 = 0;
                                for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarI = cVarF2;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar3.b(cVarI);
                                                cVarI = null;
                                            }
                                            cVar3.b(cVarF2);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarI = j2.l.i(cVar3);
                        }
                        break;
                    }
                    cVarI = cVarI.z1();
                }
            }
        }
        cVar.z(u.f2390a);
        d.a aVar = d.f2344b;
        if (d.l(i10, aVar.e())) {
            s9.f fVarP = s9.g.p(0, cVar.n());
            int iH = fVarP.h();
            int iJ = fVarP.j();
            if (iH <= iJ) {
                boolean z10 = false;
                while (true) {
                    if (z10) {
                        q qVar3 = (q) cVar.f24249p[iH];
                        if (__NativeAlias_s_1c71e6.g(qVar3) && c(qVar3, lVar)) {
                            return true;
                        }
                    }
                    if (m9.t.a(cVar.f24249p[iH], qVar2)) {
                        z10 = true;
                    }
                    if (iH == iJ) {
                        break;
                    }
                    iH++;
                }
            }
        } else {
            if (!d.l(i10, aVar.f())) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            s9.f fVarP2 = s9.g.p(0, cVar.n());
            int iH2 = fVarP2.h();
            int iJ2 = fVarP2.j();
            if (iH2 <= iJ2) {
                boolean z11 = false;
                while (true) {
                    if (z11) {
                        q qVar4 = (q) cVar.f24249p[iJ2];
                        if (__NativeAlias_s_1c71e6.g(qVar4) && b(qVar4, lVar)) {
                            return true;
                        }
                    }
                    if (m9.t.a(cVar.f24249p[iJ2], qVar2)) {
                        z11 = true;
                    }
                    if (iJ2 == iH2) {
                        break;
                    }
                    iJ2--;
                }
            }
        }
        if (d.l(i10, d.f2344b.e()) || !qVar.j2().q() || e(qVar)) {
            return false;
        }
        return ((Boolean) lVar.m(qVar)).booleanValue();
    }
}
