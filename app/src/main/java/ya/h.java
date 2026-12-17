package ya;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import yb.a2;
import yb.i2;
import yb.k2;
import yb.l2;
import yb.m2;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ta.e f23780a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final yb.r0 f23781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f23782b;

        public a(yb.r0 r0Var, int i10) {
            this.f23781a = r0Var;
            this.f23782b = i10;
        }

        public final int a() {
            return this.f23782b;
        }

        public final yb.r0 b() {
            return this.f23781a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final yb.c1 f23783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f23784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f23785c;

        public b(yb.c1 c1Var, int i10, boolean z10) {
            this.f23783a = c1Var;
            this.f23784b = i10;
            this.f23785c = z10;
        }

        public final boolean a() {
            return this.f23785c;
        }

        public final int b() {
            return this.f23784b;
        }

        public final yb.c1 c() {
            return this.f23783a;
        }
    }

    public h(ta.e eVar) {
        m9.t.e(eVar, "javaResolverSettings");
        this.f23780a = eVar;
    }

    private final b b(yb.c1 c1Var, l9.l lVar, int i10, p1 p1Var, boolean z10, boolean z11) {
        u1 u1VarT0;
        Boolean bool;
        a aVar;
        a2 a2VarS;
        l9.l lVar2 = lVar;
        boolean zA = q1.a(p1Var);
        boolean z12 = (z11 && z10) ? false : true;
        yb.r0 r0Var = null;
        if (!zA && c1Var.R0().isEmpty()) {
            return new b(null, 1, false);
        }
        ca.h hVarD = c1Var.T0().d();
        if (hVarD == null) {
            return new b(null, 1, false);
        }
        i iVar = (i) lVar2.m(Integer.valueOf(i10));
        ca.h hVarF = s1.f(hVarD, iVar, p1Var);
        Boolean boolH = s1.h(iVar, p1Var);
        if (hVarF == null || (u1VarT0 = hVarF.o()) == null) {
            u1VarT0 = c1Var.T0();
        }
        u1 u1Var = u1VarT0;
        int iA = i10 + 1;
        List listR0 = c1Var.R0();
        List listA = u1Var.a();
        m9.t.d(listA, "getParameters(...)");
        Iterator it = listR0.iterator();
        Iterator it2 = listA.iterator();
        ArrayList arrayList = new ArrayList(Math.min(z8.u.w(listR0, 10), z8.u.w(listA, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            ca.l1 l1Var = (ca.l1) it2.next();
            a2 a2Var = (a2) next;
            if (z12) {
                bool = boolH;
                if (!a2Var.c()) {
                    aVar = d(a2Var.getType().W0(), lVar2, iA, z11);
                } else if (((i) lVar2.m(Integer.valueOf(iA))).f() == l.FORCE_FLEXIBILITY) {
                    l2 l2VarW0 = a2Var.getType().W0();
                    aVar = new a(yb.u0.e(yb.l0.c(l2VarW0).a1(false), yb.l0.d(l2VarW0).a1(true)), 1);
                } else {
                    aVar = new a(null, 1);
                }
            } else {
                bool = boolH;
                aVar = new a(r0Var, 0);
            }
            iA += aVar.a();
            if (aVar.b() != null) {
                yb.r0 r0VarB = aVar.b();
                m2 m2VarA = a2Var.a();
                m9.t.d(m2VarA, "getProjectionKind(...)");
                a2VarS = dc.d.k(r0VarB, m2VarA, l1Var);
            } else if (hVarF == null || a2Var.c()) {
                a2VarS = hVarF != null ? i2.s(l1Var) : null;
            } else {
                yb.r0 type = a2Var.getType();
                m9.t.d(type, "getType(...)");
                m2 m2VarA2 = a2Var.a();
                m9.t.d(m2VarA2, "getProjectionKind(...)");
                a2VarS = dc.d.k(type, m2VarA2, l1Var);
            }
            arrayList.add(a2VarS);
            lVar2 = lVar;
            boolH = bool;
            r0Var = null;
        }
        Boolean bool2 = boolH;
        int i11 = iA - i10;
        if (hVarF == null && bool2 == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((a2) it3.next()) == null);
            }
            return new b(null, i11, false);
        }
        da.h annotations = c1Var.getAnnotations();
        g gVar = s1.c();
        if (hVarF == null) {
            gVar = null;
        }
        yb.q1 q1VarB = yb.r1.b(s1.e(z8.u.q(annotations, gVar, bool2 != null ? s1.g() : null)));
        List listR1 = c1Var.R0();
        Iterator it4 = arrayList.iterator();
        Iterator it5 = listR1.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(z8.u.w(arrayList, 10), z8.u.w(listR1, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            a2 a2Var2 = (a2) it5.next();
            a2 a2Var3 = (a2) next2;
            if (a2Var3 != null) {
                a2Var2 = a2Var3;
            }
            arrayList2.add(a2Var2);
        }
        yb.c1 c1VarK = yb.u0.k(q1VarB, u1Var, arrayList2, bool2 != null ? bool2.booleanValue() : c1Var.U0(), null, 16, null);
        if (iVar.d()) {
            c1VarK = e(c1VarK);
        }
        return new b(c1VarK, i11, bool2 != null && iVar.g());
    }

    static /* synthetic */ b c(h hVar, yb.c1 c1Var, l9.l lVar, int i10, p1 p1Var, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        if ((i11 & 16) != 0) {
            z11 = false;
        }
        return hVar.b(c1Var, lVar, i10, p1Var, z10, z11);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    private final a d(l2 l2Var, l9.l lVar, int i10, boolean z10) {
        yb.r0 r0VarC;
        yb.r0 r0VarD = null;
        if (yb.v0.a(l2Var)) {
            return new a(null, 1);
        }
        if (!(l2Var instanceof yb.i0)) {
            if (!(l2Var instanceof yb.c1)) {
                throw new y8.t();
            }
            b bVarC = c(this, (yb.c1) l2Var, lVar, i10, p1.INFLEXIBLE, false, z10, 8, null);
            return new a(bVarC.a() ? k2.d(l2Var, bVarC.c()) : bVarC.c(), bVarC.b());
        }
        boolean z11 = l2Var instanceof yb.b1;
        yb.i0 i0Var = (yb.i0) l2Var;
        b bVarB = b(i0Var.b1(), lVar, i10, p1.FLEXIBLE_LOWER, z11, z10);
        b bVarB2 = b(i0Var.c1(), lVar, i10, p1.FLEXIBLE_UPPER, z11, z10);
        bVarB.b();
        bVarB2.b();
        if (bVarB.c() != null || bVarB2.c() != null) {
            if (bVarB.a() || bVarB2.a()) {
                yb.c1 c1VarC = bVarB2.c();
                if (c1VarC == null) {
                    r0VarC = bVarB.c();
                    m9.t.b(r0VarC);
                } else {
                    yb.c1 c1VarC2 = bVarB.c();
                    if (c1VarC2 == null) {
                        c1VarC2 = c1VarC;
                    }
                    r0VarC = yb.u0.e(c1VarC2, c1VarC);
                    if (r0VarC == null) {
                        r0VarC = bVarB.c();
                        m9.t.b(r0VarC);
                    }
                }
                r0VarD = k2.d(l2Var, r0VarC);
            } else if (z11) {
                yb.c1 c1VarC3 = bVarB.c();
                if (c1VarC3 == null) {
                    c1VarC3 = i0Var.b1();
                }
                yb.c1 c1VarC4 = bVarB2.c();
                if (c1VarC4 == null) {
                    c1VarC4 = i0Var.c1();
                }
                r0VarD = new va.k(c1VarC3, c1VarC4);
            } else {
                yb.c1 c1VarC5 = bVarB.c();
                if (c1VarC5 == null) {
                    c1VarC5 = i0Var.b1();
                }
                yb.c1 c1VarC6 = bVarB2.c();
                if (c1VarC6 == null) {
                    c1VarC6 = i0Var.c1();
                }
                r0VarD = yb.u0.e(c1VarC5, c1VarC6);
            }
        }
        return new a(r0VarD, bVarB.b());
    }

    private final yb.c1 e(yb.c1 c1Var) {
        return this.f23780a.a() ? yb.g1.h(c1Var, true) : new k(c1Var);
    }

    public final yb.r0 a(yb.r0 r0Var, l9.l lVar, boolean z10) {
        m9.t.e(r0Var, "<this>");
        m9.t.e(lVar, "qualifiers");
        return d(r0Var.W0(), lVar, 0, z10).b();
    }
}
