package androidx.compose.ui.focus;

import java.util.Spliterator;
import j2.f1;
import j2.__NativeAlias_j1_bf2635;
import j2.__NativeAlias_n1_bf2635;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2382a;

        static {
            int[] iArr = new int[p1.p.values().length];
            try {
                iArr[p1.p.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p1.p.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p1.p.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p1.p.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f2382a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ q f2383q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(q qVar) {
            super(0);
            this.f2383q = qVar;
        }

        public final void a() {
            this.f2383q.j2();
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return n0.f23721a;
        }
    }

    private static final boolean a(q qVar, boolean z10, boolean z11) {
        q qVarF = __NativeAlias_s_1c71e6.f(qVar);
        if (qVarF != null) {
            return b(qVarF, z10, z11);
        }
        return true;
    }

    public static final boolean b(q qVar, boolean z10, boolean z11) {
        int i10 = a.f2382a[qVar.g0().ordinal()];
        if (i10 == 1) {
            j2.l.q(qVar).getFocusOwner().o(null);
            if (z11) {
                qVar.i2(p1.p.Active, p1.p.Inactive);
            }
            return true;
        }
        if (i10 == 2) {
            if (z10) {
                j2.l.q(qVar).getFocusOwner().o(null);
                if (z11) {
                    qVar.i2(p1.p.Captured, p1.p.Inactive);
                }
            }
            return z10;
        }
        if (i10 != 3) {
            if (i10 == 4) {
                return true;
            }
            throw new y8.t();
        }
        if (!a(qVar, z10, z11)) {
            return false;
        }
        if (z11) {
            qVar.i2(p1.p.ActiveParent, p1.p.Inactive);
        }
        return true;
    }

    public static /* synthetic */ boolean c(q qVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return b(qVar, z10, z11);
    }

    private static final boolean d(q qVar) {
        __NativeAlias_n1_bf2635.a(qVar, new b(qVar));
        int i10 = a.f2382a[qVar.g0().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3 && i10 != 4) {
                throw new y8.t();
            }
            j2.l.q(qVar).getFocusOwner().o(qVar);
        }
        return true;
    }

    public static final p1.b e(q qVar, int i10) {
        int i11 = a.f2382a[qVar.g0().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return p1.b.Cancelled;
            }
            if (i11 == 3) {
                p1.b bVarE = e(l(qVar), i10);
                if (bVarE == p1.b.None) {
                    bVarE = null;
                }
                return bVarE == null ? g(qVar, i10) : bVarE;
            }
            if (i11 != 4) {
                throw new y8.t();
            }
        }
        return p1.b.None;
    }

    private static final p1.b f(q qVar, int i10) {
        if (!androidx.compose.ui.focus.q.e2(qVar)) {
            androidx.compose.ui.focus.q.g2(qVar, true);
            try {
                i iVarJ2 = qVar.j2();
                p1.a aVar = new p1.a(i10, null);
                p1.k focusOwner = j2.l.q(qVar).getFocusOwner();
                q qVarS = focusOwner.s();
                iVarJ2.s().m(aVar);
                q qVarS2 = focusOwner.s();
                if (aVar.a()) {
                    k.a aVar2 = k.f2371b;
                    k kVarA = aVar2.a();
                    if (kVarA == aVar2.a()) {
                        return p1.b.Cancelled;
                    }
                    if (kVarA == aVar2.c()) {
                        return p1.b.Redirected;
                    }
                    return k.g(kVarA, 0, 1, null) ? p1.b.Redirected : p1.b.RedirectCancelled;
                }
                if (qVarS != qVarS2 && qVarS2 != null) {
                    k.a aVar3 = k.f2371b;
                    k kVarC = aVar3.c();
                    if (kVarC == aVar3.a()) {
                        return p1.b.Cancelled;
                    }
                    if (kVarC == aVar3.c()) {
                        return p1.b.Redirected;
                    }
                    return k.g(kVarC, 0, 1, null) ? p1.b.Redirected : p1.b.RedirectCancelled;
                }
            } finally {
                androidx.compose.ui.focus.q.g2(qVar, false);
            }
        }
        return p1.b.None;
    }

    private static final p1.b g(q qVar, int i10) {
        if (!androidx.compose.ui.focus.q.f2(qVar)) {
            androidx.compose.ui.focus.q.h2(qVar, true);
            try {
                i iVarJ2 = qVar.j2();
                p1.a aVar = new p1.a(i10, null);
                p1.k focusOwner = j2.l.q(qVar).getFocusOwner();
                q qVarS = focusOwner.s();
                iVarJ2.v().m(aVar);
                q qVarS2 = focusOwner.s();
                if (aVar.a()) {
                    k.a aVar2 = k.f2371b;
                    k kVarA = aVar2.a();
                    if (kVarA == aVar2.a()) {
                        return p1.b.Cancelled;
                    }
                    if (kVarA == aVar2.c()) {
                        return p1.b.Redirected;
                    }
                    return k.g(kVarA, 0, 1, null) ? p1.b.Redirected : p1.b.RedirectCancelled;
                }
                if (qVarS != qVarS2 && qVarS2 != null) {
                    k.a aVar3 = k.f2371b;
                    k kVarC = aVar3.c();
                    if (kVarC == aVar3.a()) {
                        return p1.b.Cancelled;
                    }
                    if (kVarC == aVar3.c()) {
                        return p1.b.Redirected;
                    }
                    return k.g(kVarC, 0, 1, null) ? p1.b.Redirected : p1.b.RedirectCancelled;
                }
            } finally {
                androidx.compose.ui.focus.q.h2(qVar, false);
            }
        }
        return p1.b.None;
    }

    public static final p1.b h(q qVar, int i10) {
        k1.n.c cVarI;
        f1 f1VarS0;
        int i11 = a.f2382a[qVar.g0().ordinal()];
        if (i11 == 1 || i11 == 2) {
            return p1.b.None;
        }
        if (i11 == 3) {
            return e(l(qVar), i10);
        }
        if (i11 != 4) {
            throw new y8.t();
        }
        int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        if (!qVar.B().I1()) {
            g2.a.b("visitAncestors called on an unattached node");
        }
        k1.n.c cVarF1 = qVar.B().F1();
        j2.n0 n0VarP = j2.l.p(qVar);
        loop0: while (true) {
            if (n0VarP == null) {
                cVarI = null;
                break;
            }
            if ((n0VarP.s0().k().y1() & iA) != 0) {
                while (cVarF1 != null) {
                    if ((cVarF1.D1() & iA) != 0) {
                        cVarI = cVarF1;
                        z0.c cVar = null;
                        while (cVarI != null) {
                            if (cVarI instanceof q) {
                                break loop0;
                            }
                            if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                int i12 = 0;
                                for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            cVarI = cVarF2;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar.b(cVarI);
                                                cVarI = null;
                                            }
                                            cVar.b(cVarF2);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            cVarI = j2.l.i(cVar);
                        }
                    }
                    cVarF1 = cVarF1.F1();
                }
            }
            n0VarP = n0VarP.z0();
            cVarF1 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
        }
        q qVar2 = (q) cVarI;
        if (qVar2 == null) {
            return p1.b.None;
        }
        int i13 = a.f2382a[qVar2.g0().ordinal()];
        if (i13 == 1) {
            return f(qVar2, i10);
        }
        if (i13 == 2) {
            return p1.b.Cancelled;
        }
        if (i13 == 3) {
            return h(qVar2, i10);
        }
        if (i13 != 4) {
            throw new y8.t();
        }
        p1.b bVarH = h(qVar2, i10);
        p1.b bVar = bVarH != p1.b.None ? bVarH : null;
        return bVar == null ? f(qVar2, i10) : bVar;
    }

    public static final boolean i(q qVar) {
        z0.c cVar;
        int i10;
        f1 f1VarS0;
        f1 f1VarS1;
        p1.k focusOwner = j2.l.q(qVar).getFocusOwner();
        q qVarS = focusOwner.s();
        p1.p pVarG0 = qVar.g0();
        int i11 = 1;
        if (qVarS == qVar) {
            qVar.i2(pVarG0, pVarG0);
            return true;
        }
        z0.c cVar2 = null;
        if (qVarS == null && !k(qVar, null, null, 3, null)) {
            return false;
        }
        int i12 = 16;
        if (qVarS != null) {
            cVar = new z0.c(new q[16], 0);
            int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
            if (!qVarS.B().I1()) {
                g2.a.b("visitAncestors called on an unattached node");
            }
            k1.n.c cVarF1 = qVarS.B().F1();
            j2.n0 n0VarP = j2.l.p(qVarS);
            while (n0VarP != null) {
                if ((n0VarP.s0().k().y1() & iA) != 0) {
                    while (cVarF1 != null) {
                        if ((cVarF1.D1() & iA) != 0) {
                            z0.c cVar3 = cVar2;
                            k1.n.c cVarI = cVarF1;
                            while (cVarI != null) {
                                if (cVarI instanceof q) {
                                    cVar.b((q) cVarI);
                                } else if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                    k1.n.c cVarF2 = ((j2.n) cVarI).f2();
                                    int i13 = 0;
                                    while (cVarF2 != null) {
                                        if ((cVarF2.D1() & iA) != 0) {
                                            i13++;
                                            if (i13 == i11) {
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
                                        cVarF2 = cVarF2.z1();
                                        i11 = 1;
                                    }
                                    if (i13 == i11) {
                                    }
                                }
                                cVarI = j2.l.i(cVar3);
                                i11 = 1;
                            }
                        }
                        cVarF1 = cVarF1.F1();
                        i11 = 1;
                        cVar2 = null;
                    }
                }
                n0VarP = n0VarP.z0();
                cVarF1 = (n0VarP == null || (f1VarS1 = n0VarP.s0()) == null) ? null : f1VarS1.o();
                i11 = 1;
                cVar2 = null;
            }
        } else {
            cVar = null;
        }
        z0.c cVar4 = new z0.c(new q[16], 0);
        int iA2 = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        if (!qVar.B().I1()) {
            g2.a.b("visitAncestors called on an unattached node");
        }
        k1.n.c cVarF3 = qVar.B().F1();
        j2.n0 n0VarP2 = j2.l.p(qVar);
        boolean z10 = true;
        while (n0VarP2 != null) {
            if ((n0VarP2.s0().k().y1() & iA2) != 0) {
                while (cVarF3 != null) {
                    if ((cVarF3.D1() & iA2) != 0) {
                        k1.n.c cVarI2 = cVarF3;
                        z0.c cVar5 = null;
                        while (cVarI2 != null) {
                            if (cVarI2 instanceof q) {
                                q qVar2 = (q) cVarI2;
                                Boolean boolValueOf = cVar != null ? Boolean.valueOf(cVar.r(qVar2)) : null;
                                if (boolValueOf == null || !boolValueOf.booleanValue()) {
                                    cVar4.b(qVar2);
                                }
                                if (qVar2 == qVarS) {
                                    z10 = false;
                                }
                            } else {
                                if ((cVarI2.D1() & iA2) != 0 && (cVarI2 instanceof j2.n)) {
                                    k1.n.c cVarF4 = ((j2.n) cVarI2).f2();
                                    int i14 = 0;
                                    while (cVarF4 != null) {
                                        if ((cVarF4.D1() & iA2) != 0) {
                                            i14++;
                                            if (i14 == 1) {
                                                cVarI2 = cVarF4;
                                            } else {
                                                if (cVar5 == null) {
                                                    cVar5 = new z0.c(new k1.n.c[i12], 0);
                                                }
                                                if (cVarI2 != null) {
                                                    cVar5.b(cVarI2);
                                                    cVarI2 = null;
                                                }
                                                cVar5.b(cVarF4);
                                            }
                                        }
                                        cVarF4 = cVarF4.z1();
                                        i12 = 16;
                                    }
                                    if (i14 == 1) {
                                    }
                                }
                                i12 = 16;
                            }
                            cVarI2 = j2.l.i(cVar5);
                            i12 = 16;
                        }
                    }
                    cVarF3 = cVarF3.F1();
                    i12 = 16;
                }
            }
            n0VarP2 = n0VarP2.z0();
            cVarF3 = (n0VarP2 == null || (f1VarS0 = n0VarP2.s0()) == null) ? null : f1VarS0.o();
            i12 = 16;
        }
        if (!z10 || qVarS == null) {
            i10 = 1;
        } else {
            i10 = 1;
            if (!c(qVarS, false, true, 1, null)) {
                return false;
            }
        }
        d(qVar);
        if (cVar != null) {
            int iN = cVar.n() - i10;
            Object[] objArr = cVar.f24249p;
            if (iN < objArr.length) {
                while (iN >= 0) {
                    q qVar3 = (q) objArr[iN];
                    if (focusOwner.s() != qVar) {
                        return false;
                    }
                    qVar3.i2(p1.p.ActiveParent, p1.p.Inactive);
                    iN--;
                }
            }
        }
        int iN2 = cVar4.n() - 1;
        Object[] objArr2 = cVar4.f24249p;
        if (iN2 < objArr2.length) {
            while (iN2 >= 0) {
                q qVar4 = (q) objArr2[iN2];
                if (focusOwner.s() != qVar) {
                    return false;
                }
                qVar4.i2(qVar4 == qVarS ? p1.p.Active : p1.p.Inactive, p1.p.ActiveParent);
                iN2--;
            }
        }
        if (focusOwner.s() != qVar) {
            return false;
        }
        qVar.i2(pVarG0, p1.p.Active);
        if (focusOwner.s() != qVar) {
            return false;
        }
        if (!k1.i.f13122d || j2.l.p(qVar).Z() != null) {
            return true;
        }
        j(qVar, d.i(d.f2344b.e()), null);
        return true;
    }

    private static final boolean j(q qVar, d dVar, q1.g gVar) {
        return j2.l.q(qVar).getFocusOwner().b(dVar, gVar);
    }

    static /* synthetic */ boolean k(q qVar, d dVar, q1.g gVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dVar = null;
        }
        if ((i10 & 2) != 0) {
            gVar = null;
        }
        return j(qVar, dVar, gVar);
    }

    private static final q l(q qVar) {
        q qVarF = __NativeAlias_s_1c71e6.f(qVar);
        if (qVarF != null) {
            return qVarF;
        }
        throw new IllegalArgumentException("ActiveParent with no focused child");
    }
}
