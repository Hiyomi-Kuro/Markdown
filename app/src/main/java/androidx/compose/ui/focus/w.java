package androidx.compose.ui.focus;

import androidx.appcompat.app.g0;
import java.util.Spliterator;
import j2.__NativeAlias_j1_bf2635;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2397a;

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
            f2397a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ q f2398q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ q f2399r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ q1.g f2400s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f2401t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ l9.l f2402u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(q qVar, q qVar2, q1.g gVar, int i10, l9.l lVar) {
            super(1);
            this.f2398q = qVar;
            this.f2399r = qVar2;
            this.f2400s = gVar;
            this.f2401t = i10;
            this.f2402u = lVar;
        }

        public final Boolean a(h2.c.a aVar) {
            if (this.f2398q != j2.l.q(this.f2399r).getFocusOwner().s()) {
                return Boolean.TRUE;
            }
            boolean zR = w.r(this.f2399r, this.f2400s, this.f2401t, this.f2402u);
            Boolean boolValueOf = Boolean.valueOf(zR);
            if (zR || !aVar.a()) {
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

    private static final q b(q qVar) {
        if (qVar.g0() != p1.p.ActiveParent) {
            throw new IllegalStateException("Searching for active node in inactive hierarchy");
        }
        q qVarB = __NativeAlias_s_1c71e6.b(qVar);
        if (qVarB != null) {
            return qVarB;
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    private static final boolean c(q1.g gVar, q1.g gVar2, q1.g gVar3, int i10) {
        if (d(gVar3, i10, gVar) || !d(gVar2, i10, gVar)) {
            return false;
        }
        if (!e(gVar3, i10, gVar)) {
            return true;
        }
        d.a aVar = d.f2344b;
        return d.l(i10, aVar.d()) || d.l(i10, aVar.g()) || f(gVar2, i10, gVar) < g(gVar3, i10, gVar);
    }

    private static final boolean d(q1.g gVar, int i10, q1.g gVar2) {
        d.a aVar = d.f2344b;
        if (d.l(i10, aVar.d()) || d.l(i10, aVar.g())) {
            return gVar.e() > gVar2.k() && gVar.k() < gVar2.e();
        }
        if (d.l(i10, aVar.h()) || d.l(i10, aVar.a())) {
            return gVar.i() > gVar2.h() && gVar.h() < gVar2.i();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    private static final boolean e(q1.g gVar, int i10, q1.g gVar2) {
        d.a aVar = d.f2344b;
        if (d.l(i10, aVar.d())) {
            return gVar2.h() >= gVar.i();
        }
        if (d.l(i10, aVar.g())) {
            return gVar2.i() <= gVar.h();
        }
        if (d.l(i10, aVar.h())) {
            return gVar2.k() >= gVar.e();
        }
        if (d.l(i10, aVar.a())) {
            return gVar2.e() <= gVar.k();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[RETURN] */
    private static final float f(q1.g gVar, int i10, q1.g gVar2) {
        float fK;
        float fE;
        float fK2;
        float fE2;
        float f10;
        d.a aVar = d.f2344b;
        if (!d.l(i10, aVar.d())) {
            if (d.l(i10, aVar.g())) {
                fK = gVar.h();
                fE = gVar2.i();
            } else if (d.l(i10, aVar.h())) {
                fK = gVar2.k();
                fE = gVar.e();
            } else {
                if (!d.l(i10, aVar.a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fK = gVar.k();
                fE = gVar2.e();
            }
            f10 = fK - fE;
            if (f10 < 0.0f) {
                return 0.0f;
            }
            return f10;
        }
        fK2 = gVar2.h();
        fE2 = gVar.i();
        f10 = fK2 - fE2;
        if (f10 < 0.0f) {
            return 0.0f;
        }
        return f10;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[RETURN] */
    private static final float g(q1.g gVar, int i10, q1.g gVar2) {
        float fE;
        float fE2;
        float fK;
        float fK2;
        float f10;
        d.a aVar = d.f2344b;
        if (!d.l(i10, aVar.d())) {
            if (d.l(i10, aVar.g())) {
                fE = gVar.i();
                fE2 = gVar2.i();
            } else if (d.l(i10, aVar.h())) {
                fE = gVar2.k();
                fE2 = gVar.k();
            } else {
                if (!d.l(i10, aVar.a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fE = gVar.e();
                fE2 = gVar2.e();
            }
            f10 = fE - fE2;
            if (f10 < 1.0f) {
                return 1.0f;
            }
            return f10;
        }
        fK = gVar2.h();
        fK2 = gVar.h();
        f10 = fK - fK2;
        if (f10 < 1.0f) {
            return 1.0f;
        }
        return f10;
    }

    private static final q1.g h(q1.g gVar) {
        return new q1.g(gVar.i(), gVar.e(), gVar.i(), gVar.e());
    }

    private static final void i(j2.k kVar, z0.c cVar) {
        int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        if (!kVar.B().I1()) {
            g2.a.b("visitChildren called on an unattached node");
        }
        z0.c cVar2 = new z0.c(new k1.n.c[16], 0);
        k1.n.c cVarZ1 = kVar.B().z1();
        if (cVarZ1 == null) {
            j2.l.c(cVar2, kVar.B(), false);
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
                                q qVar = (q) cVarI;
                                if (qVar.I1() && !j2.l.p(qVar).w()) {
                                    if (qVar.j2().q()) {
                                        cVar.b(qVar);
                                    } else {
                                        i(qVar, cVar);
                                    }
                                }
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
    }

    private static final q j(z0.c cVar, q1.g gVar, int i10) {
        q1.g gVarQ;
        d.a aVar = d.f2344b;
        if (d.l(i10, aVar.d())) {
            gVarQ = gVar.q((gVar.i() - gVar.h()) + 1, 0.0f);
        } else if (d.l(i10, aVar.g())) {
            gVarQ = gVar.q(-((gVar.i() - gVar.h()) + 1), 0.0f);
        } else if (d.l(i10, aVar.h())) {
            gVarQ = gVar.q(0.0f, (gVar.e() - gVar.k()) + 1);
        } else {
            if (!d.l(i10, aVar.a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            gVarQ = gVar.q(0.0f, -((gVar.e() - gVar.k()) + 1));
        }
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        q qVar = null;
        for (int i11 = 0; i11 < iN; i11++) {
            q qVar2 = (q) objArr[i11];
            if (__NativeAlias_s_1c71e6.g(qVar2)) {
                q1.g gVarD = __NativeAlias_s_1c71e6.d(qVar2);
                if (m(gVarD, gVarQ, gVar, i10)) {
                    qVar = qVar2;
                    gVarQ = gVarD;
                }
            }
        }
        return qVar;
    }

    public static final boolean k(q qVar, int i10, l9.l lVar) {
        q1.g gVarS;
        z0.c cVar = new z0.c(new q[16], 0);
        i(qVar, cVar);
        if (cVar.n() <= 1) {
            q qVar2 = (q) (cVar.n() == 0 ? null : cVar.f24249p[0]);
            if (qVar2 != null) {
                return ((Boolean) lVar.m(qVar2)).booleanValue();
            }
            return false;
        }
        d.a aVar = d.f2344b;
        if (d.l(i10, aVar.b())) {
            i10 = aVar.g();
        }
        if (d.l(i10, aVar.g()) || d.l(i10, aVar.a())) {
            gVarS = s(__NativeAlias_s_1c71e6.d(qVar));
        } else {
            if (!d.l(i10, aVar.d()) && !d.l(i10, aVar.h())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            gVarS = h(__NativeAlias_s_1c71e6.d(qVar));
        }
        q qVarJ = j(cVar, gVarS, i10);
        if (qVarJ != null) {
            return ((Boolean) lVar.m(qVarJ)).booleanValue();
        }
        return false;
    }

    private static final boolean l(q qVar, q1.g gVar, int i10, l9.l lVar) {
        if (r(qVar, gVar, i10, lVar)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.a.a(qVar, i10, new b(j2.l.q(qVar).getFocusOwner().s(), qVar, gVar, i10, lVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean m(q1.g gVar, q1.g gVar2, q1.g gVar3, int i10) {
        if (!n(gVar, i10, gVar3)) {
            return false;
        }
        if (n(gVar2, i10, gVar3) && !c(gVar3, gVar, gVar2, i10)) {
            return !c(gVar3, gVar2, gVar, i10) && q(i10, gVar3, gVar) < q(i10, gVar3, gVar2);
        }
        return true;
    }

    private static final boolean n(q1.g gVar, int i10, q1.g gVar2) {
        d.a aVar = d.f2344b;
        if (d.l(i10, aVar.d())) {
            return (gVar2.i() > gVar.i() || gVar2.h() >= gVar.i()) && gVar2.h() > gVar.h();
        }
        if (d.l(i10, aVar.g())) {
            return (gVar2.h() < gVar.h() || gVar2.i() <= gVar.h()) && gVar2.i() < gVar.i();
        }
        if (d.l(i10, aVar.h())) {
            return (gVar2.e() > gVar.e() || gVar2.k() >= gVar.e()) && gVar2.k() > gVar.k();
        }
        if (d.l(i10, aVar.a())) {
            return (gVar2.k() < gVar.k() || gVar2.e() <= gVar.k()) && gVar2.e() < gVar.e();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[RETURN] */
    private static final float o(q1.g gVar, int i10, q1.g gVar2) {
        float fK;
        float fE;
        float fK2;
        float fE2;
        float f10;
        d.a aVar = d.f2344b;
        if (!d.l(i10, aVar.d())) {
            if (d.l(i10, aVar.g())) {
                fK = gVar.h();
                fE = gVar2.i();
            } else if (d.l(i10, aVar.h())) {
                fK = gVar2.k();
                fE = gVar.e();
            } else {
                if (!d.l(i10, aVar.a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fK = gVar.k();
                fE = gVar2.e();
            }
            f10 = fK - fE;
            if (f10 < 0.0f) {
                return 0.0f;
            }
            return f10;
        }
        fK2 = gVar2.h();
        fE2 = gVar.i();
        f10 = fK2 - fE2;
        if (f10 < 0.0f) {
            return 0.0f;
        }
        return f10;
    }

    private static final float p(q1.g gVar, int i10, q1.g gVar2) {
        float f10;
        float f11;
        float fK;
        float fE;
        float fK2;
        d.a aVar = d.f2344b;
        if (d.l(i10, aVar.d()) || d.l(i10, aVar.g())) {
            float fK3 = gVar2.k();
            float fE2 = gVar2.e() - gVar2.k();
            f10 = 2;
            f11 = fK3 + (fE2 / f10);
            fK = gVar.k();
            fE = gVar.e();
            fK2 = gVar.k();
        } else {
            if (!d.l(i10, aVar.h()) && !d.l(i10, aVar.a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float fH = gVar2.h();
            float fI = gVar2.i() - gVar2.h();
            f10 = 2;
            f11 = fH + (fI / f10);
            fK = gVar.h();
            fE = gVar.i();
            fK2 = gVar.h();
        }
        return f11 - (fK + ((fE - fK2) / f10));
    }

    private static final long q(int i10, q1.g gVar, q1.g gVar2) {
        long jO = (long) o(gVar2, i10, gVar);
        long jP = (long) p(gVar2, i10, gVar);
        return (((long) 13) * jO * jO) + (jP * jP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(q qVar, q1.g gVar, int i10, l9.l lVar) {
        q qVarJ;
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
                                q qVar2 = (q) cVarI;
                                if (qVar2.I1()) {
                                    cVar.b(qVar2);
                                }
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
        while (cVar.n() != 0 && (qVarJ = j(cVar, gVar, i10)) != null) {
            if (qVarJ.j2().q()) {
                return ((Boolean) lVar.m(qVarJ)).booleanValue();
            }
            if (l(qVarJ, gVar, i10, lVar)) {
                return true;
            }
            cVar.r(qVarJ);
        }
        return false;
    }

    private static final q1.g s(q1.g gVar) {
        return new q1.g(gVar.h(), gVar.k(), gVar.h(), gVar.k());
    }

    public static final Boolean t(q qVar, int i10, q1.g gVar, l9.l lVar) {
        p1.p pVarG0 = qVar.g0();
        int[] iArr = a.f2397a;
        int i11 = iArr[pVarG0.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                return Boolean.valueOf(k(qVar, i10, lVar));
            }
            if (i11 != 4) {
                throw new y8.t();
            }
            if (qVar.j2().q()) {
                return (Boolean) lVar.m(qVar);
            }
            return gVar == null ? Boolean.valueOf(k(qVar, i10, lVar)) : Boolean.valueOf(r(qVar, gVar, i10, lVar));
        }
        q qVarF = __NativeAlias_s_1c71e6.f(qVar);
        if (qVarF == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i12 = iArr[qVarF.g0().ordinal()];
        if (i12 == 1) {
            Boolean boolT = t(qVarF, i10, gVar, lVar);
            if (!m9.t.a(boolT, Boolean.FALSE)) {
                return boolT;
            }
            if (gVar == null) {
                gVar = __NativeAlias_s_1c71e6.d(b(qVarF));
            }
            return Boolean.valueOf(l(qVar, gVar, i10, lVar));
        }
        if (i12 == 2 || i12 == 3) {
            if (gVar == null) {
                gVar = __NativeAlias_s_1c71e6.d(qVarF);
            }
            return Boolean.valueOf(l(qVar, gVar, i10, lVar));
        }
        if (i12 != 4) {
            throw new y8.t();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }
}
