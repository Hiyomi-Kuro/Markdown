package ua;

import ca.e1;
import ca.j1;
import ca.l1;
import ca.p1;
import ca.w1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import yb.c2;
import yb.h2;
import yb.m2;
import yb.q1;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n extends fa.j implements sa.c {
    public static final a N = new a(null);
    private static final Set O = z8.x0.g("equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString");
    private final ta.k A;
    private final y8.o B;
    private final ca.f C;
    private final ca.e0 D;
    private final w1 E;
    private final boolean F;
    private final b G;
    private final z H;
    private final e1 I;
    private final rb.g J;
    private final z0 K;
    private final da.h L;
    private final xb.i M;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ta.k f20357x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final xa.g f20358y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ca.e f20359z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b extends yb.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final xb.i f20360d;

        public b() {
            super(n.this.A.e());
            this.f20360d = n.this.A.e().f(new o(n.this));
        }

        private final yb.r0 L() {
            gb.c cVarB;
            ArrayList arrayList;
            gb.c cVarM = M();
            if (cVarM == null || cVarM.c() || !cVarM.h(z9.o.A)) {
                cVarM = null;
            }
            if (cVarM == null) {
                cVarB = qa.r.f16987a.b(ob.e.o(n.this));
                if (cVarB == null) {
                    return null;
                }
            } else {
                cVarB = cVarM;
            }
            ca.e eVarB = ob.e.B(n.this.A.d(), cVarB, ka.d.FROM_JAVA_LOADER);
            if (eVarB == null) {
                return null;
            }
            int size = eVarB.o().a().size();
            List listA = n.this.o().a();
            m9.t.d(listA, "getParameters(...)");
            int size2 = listA.size();
            if (size2 == size) {
                arrayList = new ArrayList(z8.u.w(listA, 10));
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    arrayList.add(new c2(m2.INVARIANT, ((l1) it.next()).w()));
                }
            } else {
                if (size2 != 1 || size <= 1 || cVarM != null) {
                    return null;
                }
                c2 c2Var = new c2(m2.INVARIANT, ((l1) z8.u.x0(listA)).w());
                s9.f fVar = new s9.f(1, size);
                ArrayList arrayList2 = new ArrayList(z8.u.w(fVar, 10));
                Iterator it2 = fVar.iterator();
                while (it2.hasNext()) {
                    ((z8.o0) it2).nextInt();
                    arrayList2.add(c2Var);
                }
                arrayList = arrayList2;
            }
            return yb.u0.h(q1.f23977q.k(), eVarB, arrayList);
        }

        private final gb.c M() {
            String str;
            da.h annotations = n.this.getAnnotations();
            gb.c cVar = qa.j0.f16936r;
            m9.t.d(cVar, "PURELY_IMPLEMENTS_ANNOTATION");
            da.c cVarB = annotations.b(cVar);
            if (cVarB == null) {
                return null;
            }
            Object objY0 = z8.u.y0(cVarB.a().values());
            mb.x xVar = objY0 instanceof mb.x ? (mb.x) objY0 : null;
            if (xVar == null || (str = (String) xVar.b()) == null || !gb.e.e(str)) {
                return null;
            }
            return new gb.c(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List N(n nVar) {
            return p1.g(nVar);
        }

        @Override // yb.v, yb.u1
        /* JADX INFO: renamed from: J */
        public ca.e d() {
            return n.this;
        }

        @Override // yb.u1
        public List a() {
            return (List) this.f20360d.b();
        }

        @Override // yb.u1
        public boolean e() {
            return true;
        }

        @Override // yb.p
        protected Collection s() {
            Collection collectionC = n.this.Y0().c();
            ArrayList arrayList = new ArrayList(collectionC.size());
            ArrayList<xa.x> arrayList2 = new ArrayList(0);
            yb.r0 r0VarL = L();
            Iterator it = collectionC.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                xa.j jVar = (xa.j) it.next();
                yb.r0 r0VarQ = n.this.A.a().r().q(n.this.A.g().p(jVar, va.b.b(h2.SUPERTYPE, false, false, null, 7, null)), n.this.A);
                if (r0VarQ.T0().d() instanceof ca.m0.b) {
                    arrayList2.add(jVar);
                }
                if (!m9.t.a(r0VarQ.T0(), r0VarL != null ? r0VarL.T0() : null) && !z9.i.c0(r0VarQ)) {
                    arrayList.add(r0VarQ);
                }
            }
            ca.e eVar = n.this.f20359z;
            ic.a.a(arrayList, eVar != null ? ba.y.a(eVar, n.this).c().q(eVar.w(), m2.INVARIANT) : null);
            ic.a.a(arrayList, r0VarL);
            if (!arrayList2.isEmpty()) {
                ub.w wVarC = n.this.A.a().c();
                ca.e eVarD = d();
                ArrayList arrayList3 = new ArrayList(z8.u.w(arrayList2, 10));
                for (xa.x xVar : arrayList2) {
                    m9.t.c(xVar, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList3.add(((xa.j) xVar).q());
                }
                wVarC.b(eVarD, arrayList3);
            }
            return !arrayList.isEmpty() ? z8.u.J0(arrayList) : z8.u.e(n.this.A.d().i().i());
        }

        public String toString() {
            String strF = n.this.getName().f();
            m9.t.d(strF, "asString(...)");
            return strF;
        }

        @Override // yb.p
        protected j1 w() {
            return n.this.A.a().v();
        }
    }

    public /* synthetic */ n(ta.k kVar, ca.m mVar, xa.g gVar, ca.e eVar, int i10, m9.k kVar2) {
        this(kVar, mVar, gVar, (i10 & 8) != 0 ? null : eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List W0(n nVar) {
        List<xa.y> typeParameters = nVar.f20358y.getTypeParameters();
        ArrayList arrayList = new ArrayList(z8.u.w(typeParameters, 10));
        for (xa.y yVar : typeParameters) {
            l1 l1VarA = nVar.A.f().a(yVar);
            if (l1VarA == null) {
                throw new AssertionError("Parameter " + yVar + " surely belongs to class " + nVar.f20358y + ", so it must be resolved");
            }
            arrayList.add(l1VarA);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c1(n nVar) {
        gb.b bVarN = ob.e.n(nVar);
        if (bVarN != null) {
            return nVar.f20357x.a().f().a(bVarN);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z d1(n nVar, zb.g gVar) {
        m9.t.e(gVar, "it");
        return new z(nVar.A, nVar, nVar.f20358y, nVar.f20359z != null, nVar.H);
    }

    @Override // ca.e
    public boolean E() {
        return false;
    }

    @Override // fa.a, ca.e
    public rb.k E0() {
        return this.J;
    }

    @Override // ca.e
    public ca.q1 F0() {
        return null;
    }

    @Override // ca.e
    public boolean I() {
        return false;
    }

    @Override // ca.d0
    public boolean K0() {
        return false;
    }

    @Override // ca.d0
    public boolean O() {
        return false;
    }

    @Override // ca.e
    public boolean O0() {
        return false;
    }

    @Override // ca.i
    public boolean P() {
        return this.F;
    }

    @Override // ca.e
    public ca.d U() {
        return null;
    }

    @Override // ca.e
    public rb.k V() {
        return this.K;
    }

    public final n V0(ra.j jVar, ca.e eVar) {
        m9.t.e(jVar, "javaResolverCache");
        ta.k kVar = this.A;
        ta.k kVarM = ta.c.m(kVar, kVar.a().x(jVar));
        ca.m mVarB = b();
        m9.t.d(mVarB, "getContainingDeclaration(...)");
        return new n(kVarM, mVarB, this.f20358y, eVar);
    }

    @Override // ca.e
    public ca.e X() {
        return null;
    }

    @Override // ca.e
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public List r() {
        return (List) this.H.a1().b();
    }

    public final xa.g Y0() {
        return this.f20358y;
    }

    public final List Z0() {
        return (List) this.B.getValue();
    }

    @Override // fa.a, ca.e
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public z J0() {
        rb.k kVarJ0 = super.J0();
        m9.t.c(kVarJ0, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (z) kVarJ0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // fa.z
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public z h0(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        return (z) this.I.c(gVar);
    }

    @Override // da.a
    public da.h getAnnotations() {
        return this.L;
    }

    @Override // ca.e, ca.d0, ca.q
    public ca.u h() {
        if (!m9.t.a(this.E, ca.t.f7185a) || this.f20358y.k() != null) {
            return qa.v0.d(this.E);
        }
        ca.u uVar = qa.y.f17038a;
        m9.t.b(uVar);
        return uVar;
    }

    @Override // ca.e
    public ca.f k() {
        return this.C;
    }

    @Override // ca.e
    public boolean m() {
        return false;
    }

    @Override // ca.h
    public u1 o() {
        return this.G;
    }

    @Override // ca.e, ca.d0
    public ca.e0 q() {
        return this.D;
    }

    @Override // ca.e
    public boolean s() {
        return false;
    }

    public String toString() {
        return "Lazy Java class " + ob.e.p(this);
    }

    @Override // ca.e, ca.i
    public List z() {
        return (List) this.M.b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ta.k kVar, ca.m mVar, xa.g gVar, ca.e eVar) {
        super(kVar.e(), mVar, gVar.getName(), kVar.a().t().a(gVar), false);
        ca.f fVar;
        ca.e0 e0VarA;
        m9.t.e(kVar, "outerContext");
        m9.t.e(mVar, "containingDeclaration");
        m9.t.e(gVar, "jClass");
        this.f20357x = kVar;
        this.f20358y = gVar;
        this.f20359z = eVar;
        ta.k kVarF = ta.c.f(kVar, this, gVar, 0, 4, null);
        this.A = kVarF;
        kVarF.a().h().d(gVar, this);
        gVar.L();
        this.B = y8.p.a(new k(this));
        if (gVar.s()) {
            fVar = ca.f.ANNOTATION_CLASS;
        } else if (gVar.J()) {
            fVar = ca.f.INTERFACE;
        } else {
            fVar = gVar.D() ? ca.f.ENUM_CLASS : ca.f.CLASS;
        }
        this.C = fVar;
        if (gVar.s() || gVar.D()) {
            e0VarA = ca.e0.FINAL;
        } else {
            e0VarA = ca.e0.f7138p.a(gVar.G(), gVar.G() || gVar.K() || gVar.J(), !gVar.p());
        }
        this.D = e0VarA;
        this.E = gVar.h();
        this.F = (gVar.k() == null || gVar.S()) ? false : true;
        this.G = new b();
        z zVar = new z(kVarF, this, gVar, eVar != null, null, 16, null);
        this.H = zVar;
        this.I = e1.f7145e.a(this, kVarF.e(), kVarF.a().k().d(), new l(this));
        this.J = new rb.g(zVar);
        this.K = new z0(kVarF, gVar, this);
        this.L = ta.h.a(kVarF, gVar);
        this.M = kVarF.e().f(new m(this));
    }
}
