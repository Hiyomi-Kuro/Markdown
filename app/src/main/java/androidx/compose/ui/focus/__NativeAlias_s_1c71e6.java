package androidx.compose.ui.focus;

import java.util.Spliterator;
import j2.f1;
import j2.__NativeAlias_h1_bf2635;
import j2.__NativeAlias_j1_bf2635;
import j2.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_s_1c71e6 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f2385b;

        static {
            int[] iArr = new int[f3.v.values().length];
            try {
                iArr[f3.v.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f3.v.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2384a = iArr;
            int[] iArr2 = new int[p1.p.values().length];
            try {
                iArr2[p1.p.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[p1.p.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[p1.p.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[p1.p.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f2385b = iArr2;
        }
    }

    public static final k a(q qVar, int i10, f3.v vVar) {
        k kVarW;
        k kVar;
        k kVarP;
        i iVarJ2 = qVar.j2();
        d.a aVar = d.f2344b;
        if (d.l(i10, aVar.e())) {
            return iVarJ2.u();
        }
        if (d.l(i10, aVar.f())) {
            return iVarJ2.r();
        }
        if (d.l(i10, aVar.h())) {
            return iVarJ2.t();
        }
        if (d.l(i10, aVar.a())) {
            return iVarJ2.x();
        }
        if (d.l(i10, aVar.d())) {
            int i11 = a.f2384a[vVar.ordinal()];
            if (i11 == 1) {
                kVarP = iVarJ2.p();
            } else {
                if (i11 != 2) {
                    throw new y8.t();
                }
                kVarP = iVarJ2.w();
            }
            kVar = kVarP != k.f2371b.b() ? kVarP : null;
            return kVar == null ? iVarJ2.h() : kVar;
        }
        if (d.l(i10, aVar.g())) {
            int i12 = a.f2384a[vVar.ordinal()];
            if (i12 == 1) {
                kVarW = iVarJ2.w();
            } else {
                if (i12 != 2) {
                    throw new y8.t();
                }
                kVarW = iVarJ2.p();
            }
            kVar = kVarW != k.f2371b.b() ? kVarW : null;
            return kVar == null ? iVarJ2.o() : kVar;
        }
        if (!d.l(i10, aVar.b()) && !d.l(i10, aVar.c())) {
            throw new IllegalStateException("invalid FocusDirection");
        }
        p1.a aVar2 = new p1.a(i10, null);
        p1.k focusOwner = j2.l.q(qVar).getFocusOwner();
        q qVarS = focusOwner.s();
        if (d.l(i10, aVar.b())) {
            iVarJ2.s().m(aVar2);
        } else {
            iVarJ2.v().m(aVar2);
        }
        if (aVar2.a()) {
            return k.f2371b.a();
        }
        return qVarS != focusOwner.s() ? k.f2371b.c() : k.f2371b.b();
    }

    public static final q b(q qVar) {
        q qVarS = j2.l.q(qVar).getFocusOwner().s();
        if (qVarS == null || !qVarS.I1()) {
            return null;
        }
        return qVarS;
    }

    private static final q c(q qVar) {
        f1 f1VarS0;
        int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        if (!qVar.B().I1()) {
            g2.a.b("visitAncestors called on an unattached node");
        }
        k1.n.c cVarF1 = qVar.B().F1();
        n0 n0VarP = j2.l.p(qVar);
        while (n0VarP != null) {
            if ((n0VarP.s0().k().y1() & iA) != 0) {
                while (cVarF1 != null) {
                    if ((cVarF1.D1() & iA) != 0) {
                        k1.n.c cVarI = cVarF1;
                        z0.c cVar = null;
                        while (cVarI != null) {
                            if (cVarI instanceof q) {
                                q qVar2 = (q) cVarI;
                                if (qVar2.j2().q()) {
                                    return qVar2;
                                }
                            } else if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                int i10 = 0;
                                for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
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
                                if (i10 == 1) {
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
        return null;
    }

    public static final q1.g d(q qVar) {
        q1.g gVarX;
        __NativeAlias_h1_bf2635 h1VarA1 = qVar.A1();
        return (h1VarA1 == null || (gVarX = h2.r.d(h1VarA1).X(h1VarA1, false)) == null) ? q1.g.f16611e.a() : gVarX;
    }

    public static final Boolean e(q qVar, int i10, f3.v vVar, q1.g gVar, l9.l lVar) {
        int iG;
        d.a aVar = d.f2344b;
        if (d.l(i10, aVar.e()) || d.l(i10, aVar.f())) {
            return Boolean.valueOf(v.f(qVar, i10, lVar));
        }
        if (d.l(i10, aVar.d()) || d.l(i10, aVar.g()) || d.l(i10, aVar.h()) || d.l(i10, aVar.a())) {
            return w.t(qVar, i10, gVar, lVar);
        }
        if (!d.l(i10, aVar.b())) {
            if (d.l(i10, aVar.c())) {
                q qVarB = b(qVar);
                q qVarC = qVarB != null ? c(qVarB) : null;
                return Boolean.valueOf((qVarC == null || m9.t.a(qVarC, qVar)) ? false : ((Boolean) lVar.m(qVarC)).booleanValue());
            }
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) d.n(i10))).toString());
        }
        int i11 = a.f2384a[vVar.ordinal()];
        if (i11 == 1) {
            iG = aVar.g();
        } else {
            if (i11 != 2) {
                throw new y8.t();
            }
            iG = aVar.d();
        }
        q qVarB2 = b(qVar);
        if (qVarB2 != null) {
            return w.t(qVarB2, iG, gVar, lVar);
        }
        return null;
    }

    public static final q f(q qVar) {
        if (!qVar.B().I1()) {
            return null;
        }
        int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        if (!qVar.B().I1()) {
            g2.a.b("visitChildren called on an unattached node");
        }
        z0.c cVar = new z0.c(new k1.n.c[16], 0);
        k1.n.c cVarZ1 = qVar.B().z1();
        if (cVarZ1 == null) {
            j2.l.c(cVar, qVar.B(), false);
        } else {
            cVar.b(cVarZ1);
        }
        while (cVar.n() != 0) {
            k1.n.c cVarI = (k1.n.c) cVar.t(cVar.n() - 1);
            if ((cVarI.y1() & iA) == 0) {
                j2.l.c(cVar, cVarI, false);
            } else {
                while (cVarI != null) {
                    if ((cVarI.D1() & iA) != 0) {
                        z0.c cVar2 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof q) {
                                q qVar2 = (q) cVarI;
                                if (qVar2.B().I1()) {
                                    int i10 = a.f2385b[qVar2.g0().ordinal()];
                                    if (i10 == 1 || i10 == 2 || i10 == 3) {
                                        return qVar2;
                                    }
                                    if (i10 != 4) {
                                        throw new y8.t();
                                    }
                                }
                            } else if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                int i11 = 0;
                                for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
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
                                if (i11 == 1) {
                                }
                            }
                            cVarI = j2.l.i(cVar2);
                        }
                        break;
                    }
                    cVarI = cVarI.z1();
                }
            }
        }
        return null;
    }

    public static final boolean g(q qVar) {
        n0 n0VarQ1;
        __NativeAlias_h1_bf2635 h1VarA1;
        n0 n0VarQ2;
        __NativeAlias_h1_bf2635 h1VarA2 = qVar.A1();
        return (h1VarA2 == null || (n0VarQ1 = h1VarA2.q1()) == null || !n0VarQ1.u() || (h1VarA1 = qVar.A1()) == null || (n0VarQ2 = h1VarA1.q1()) == null || !n0VarQ2.f()) ? false : true;
    }
}
