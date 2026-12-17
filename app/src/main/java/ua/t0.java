package ua;

import u.__NativeAlias_w_51e698;

import ca.f1;
import ca.l1;
import ca.t1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import yb.h2;
import yb.i2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t0 extends rb.l {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f20377m = {m9.p0.g(new m9.g0(t0.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0)), m9.p0.g(new m9.g0(t0.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0)), m9.p0.g(new m9.g0(t0.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ta.k f20378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t0 f20379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final xb.i f20380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final xb.i f20381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final xb.g f20382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final xb.h f20383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final xb.g f20384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final xb.i f20385i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final xb.i f20386j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final xb.i f20387k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final xb.g f20388l;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    protected static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final yb.r0 f20389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final yb.r0 f20390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f20391c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f20392d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f20393e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List f20394f;

        public a(yb.r0 r0Var, yb.r0 r0Var2, List list, List list2, boolean z10, List list3) {
            m9.t.e(r0Var, "returnType");
            m9.t.e(list, "valueParameters");
            m9.t.e(list2, "typeParameters");
            m9.t.e(list3, "errors");
            this.f20389a = r0Var;
            this.f20390b = r0Var2;
            this.f20391c = list;
            this.f20392d = list2;
            this.f20393e = z10;
            this.f20394f = list3;
        }

        public final List a() {
            return this.f20394f;
        }

        public final boolean b() {
            return this.f20393e;
        }

        public final yb.r0 c() {
            return this.f20390b;
        }

        public final yb.r0 d() {
            return this.f20389a;
        }

        public final List e() {
            return this.f20392d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m9.t.a(this.f20389a, aVar.f20389a) && m9.t.a(this.f20390b, aVar.f20390b) && m9.t.a(this.f20391c, aVar.f20391c) && m9.t.a(this.f20392d, aVar.f20392d) && this.f20393e == aVar.f20393e && m9.t.a(this.f20394f, aVar.f20394f);
        }

        public final List f() {
            return this.f20391c;
        }

        public int hashCode() {
            int iHashCode = this.f20389a.hashCode() * 31;
            yb.r0 r0Var = this.f20390b;
            return ((((((((iHashCode + (r0Var == null ? 0 : r0Var.hashCode())) * 31) + this.f20391c.hashCode()) * 31) + this.f20392d.hashCode()) * 31) + __NativeAlias_w_51e698.a(this.f20393e)) * 31) + this.f20394f.hashCode();
        }

        public String toString() {
            return "MethodSignatureData(returnType=" + this.f20389a + ", receiverType=" + this.f20390b + ", valueParameters=" + this.f20391c + ", typeParameters=" + this.f20392d + ", hasStableParameterNames=" + this.f20393e + ", errors=" + this.f20394f + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    protected static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f20395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f20396b;

        public b(List list, boolean z10) {
            m9.t.e(list, "descriptors");
            this.f20395a = list;
            this.f20396b = z10;
        }

        public final List a() {
            return this.f20395a;
        }

        public final boolean b() {
            return this.f20396b;
        }
    }

    public t0(ta.k kVar, t0 t0Var) {
        m9.t.e(kVar, "c");
        this.f20378b = kVar;
        this.f20379c = t0Var;
        this.f20380d = kVar.e().g(new h0(this), z8.u.l());
        this.f20381e = kVar.e().f(new k0(this));
        this.f20382f = kVar.e().e(new l0(this));
        this.f20383g = kVar.e().a(new m0(this));
        this.f20384h = kVar.e().e(new n0(this));
        this.f20385i = kVar.e().f(new o0(this));
        this.f20386j = kVar.e().f(new p0(this));
        this.f20387k = kVar.e().f(new q0(this));
        this.f20388l = kVar.e().e(new r0(this));
    }

    private final fa.k0 E(xa.n nVar) {
        sa.f fVarL1 = sa.f.l1(R(), ta.h.a(this.f20378b, nVar), ca.e0.FINAL, qa.v0.d(nVar.h()), !nVar.p(), nVar.getName(), this.f20378b.a().t().a(nVar), U(nVar));
        m9.t.d(fVarL1, "create(...)");
        return fVarL1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.y0 F(t0 t0Var, gb.f fVar) {
        m9.t.e(fVar, "name");
        t0 t0Var2 = t0Var.f20379c;
        if (t0Var2 != null) {
            return (ca.y0) t0Var2.f20383g.m(fVar);
        }
        xa.n nVarB = ((c) t0Var.f20381e.b()).b(fVar);
        if (nVarB == null || nVarB.I()) {
            return null;
        }
        return t0Var.a0(nVarB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection G(t0 t0Var, gb.f fVar) {
        m9.t.e(fVar, "name");
        t0 t0Var2 = t0Var.f20379c;
        if (t0Var2 != null) {
            return (Collection) t0Var2.f20382f.m(fVar);
        }
        ArrayList arrayList = new ArrayList();
        for (xa.r rVar : (java.lang.Iterable<xa.r>) ((c) t0Var.f20381e.b()).d(fVar)) {
            sa.e eVarZ = t0Var.Z(rVar);
            if (t0Var.V(eVarZ)) {
                t0Var.f20378b.a().h().c(rVar, eVarZ);
                arrayList.add(eVarZ);
            }
        }
        t0Var.y(arrayList, fVar);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c H(t0 t0Var) {
        return t0Var.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set I(t0 t0Var) {
        return t0Var.x(rb.d.f17360v, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection J(t0 t0Var, gb.f fVar) {
        m9.t.e(fVar, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) t0Var.f20382f.m(fVar));
        t0Var.e0(linkedHashSet);
        t0Var.B(linkedHashSet, fVar);
        return z8.u.J0(t0Var.f20378b.a().r().p(t0Var.f20378b, linkedHashSet));
    }

    private final Set M() {
        return (Set) xb.m.a(this.f20387k, this, f20377m[2]);
    }

    private final Set P() {
        return (Set) xb.m.a(this.f20385i, this, f20377m[0]);
    }

    private final Set S() {
        return (Set) xb.m.a(this.f20386j, this, f20377m[1]);
    }

    private final yb.r0 T(xa.n nVar) {
        yb.r0 r0VarP = this.f20378b.g().p(nVar.getType(), va.b.b(h2.COMMON, false, false, null, 7, null));
        if ((!z9.i.t0(r0VarP) && !z9.i.w0(r0VarP)) || !U(nVar) || !nVar.Q()) {
            return r0VarP;
        }
        yb.r0 r0VarN = i2.n(r0VarP);
        m9.t.d(r0VarN, "makeNotNullable(...)");
        return r0VarN;
    }

    private final boolean U(xa.n nVar) {
        return nVar.p() && nVar.S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List W(t0 t0Var, gb.f fVar) {
        m9.t.e(fVar, "name");
        ArrayList arrayList = new ArrayList();
        ic.a.a(arrayList, t0Var.f20383g.m(fVar));
        t0Var.C(fVar, arrayList);
        return kb.i.t(t0Var.R()) ? z8.u.J0(arrayList) : z8.u.J0(t0Var.f20378b.a().r().p(t0Var.f20378b, arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set X(t0 t0Var) {
        return t0Var.D(rb.d.f17361w, null);
    }

    private final ca.y0 a0(xa.n nVar) {
        m9.o0 o0Var = new m9.o0();
        fa.k0 k0VarE = E(nVar);
        o0Var.f14422p = k0VarE;
        k0VarE.b1(null, null, null, null);
        ((fa.k0) o0Var.f14422p).h1(T(nVar), z8.u.l(), O(), null, z8.u.l());
        ca.m mVarR = R();
        ca.e eVar = mVarR instanceof ca.e ? (ca.e) mVarR : null;
        if (eVar != null) {
            o0Var.f14422p = this.f20378b.a().w().f(eVar, (fa.k0) o0Var.f14422p, this.f20378b);
        }
        Object obj = o0Var.f14422p;
        if (kb.i.K((t1) obj, ((fa.k0) obj).getType())) {
            ((fa.k0) o0Var.f14422p).R0(new i0(this, nVar, o0Var));
        }
        this.f20378b.a().h().e(nVar, (ca.y0) o0Var.f14422p);
        return (ca.y0) o0Var.f14422p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final xb.j b0(t0 t0Var, xa.n nVar, m9.o0 o0Var) {
        return t0Var.f20378b.e().h(new j0(t0Var, nVar, o0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mb.g c0(t0 t0Var, xa.n nVar, m9.o0 o0Var) {
        return t0Var.f20378b.a().g().a(nVar, (ca.y0) o0Var.f14422p);
    }

    private final void e0(Set set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            String strC = za.c0.c((f1) obj, false, false, 2, null);
            Object arrayList = linkedHashMap.get(strC);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strC, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (List list : (java.lang.Iterable<List>) linkedHashMap.values()) {
            if (list.size() != 1) {
                Collection collectionB = kb.r.b(list, s0.f20374p);
                set.removeAll(list);
                set.addAll(collectionB);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.a f0(f1 f1Var) {
        m9.t.e(f1Var, "$this$selectMostSpecificInEachOverridableGroup");
        return f1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection t(t0 t0Var) {
        return t0Var.w(rb.d.f17353o, rb.k.f17379a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set u(t0 t0Var) {
        return t0Var.v(rb.d.f17358t, null);
    }

    protected final yb.r0 A(xa.r rVar, ta.k kVar) {
        m9.t.e(rVar, "method");
        m9.t.e(kVar, "c");
        return kVar.g().p(rVar.g(), va.b.b(h2.COMMON, rVar.R().s(), false, null, 6, null));
    }

    protected abstract void B(Collection collection, gb.f fVar);

    protected abstract void C(gb.f fVar, Collection collection);

    protected abstract Set D(rb.d dVar, l9.l lVar);

    protected final xb.i K() {
        return this.f20380d;
    }

    protected final ta.k L() {
        return this.f20378b;
    }

    protected final xb.i N() {
        return this.f20381e;
    }

    protected abstract ca.b1 O();

    protected final t0 Q() {
        return this.f20379c;
    }

    protected abstract ca.m R();

    protected boolean V(sa.e eVar) {
        m9.t.e(eVar, "<this>");
        return true;
    }

    protected abstract a Y(xa.r rVar, List list, yb.r0 r0Var, List list2);

    protected final sa.e Z(xa.r rVar) {
        m9.t.e(rVar, "method");
        sa.e eVarV1 = sa.e.v1(R(), ta.h.a(this.f20378b, rVar), rVar.getName(), this.f20378b.a().t().a(rVar), ((c) this.f20381e.b()).c(rVar.getName()) != null && rVar.l().isEmpty());
        m9.t.d(eVarV1, "createJavaMethod(...)");
        ta.k kVarI = ta.c.i(this.f20378b, eVarV1, rVar, 0, 4, null);
        List typeParameters = rVar.getTypeParameters();
        List arrayList = new ArrayList(z8.u.w(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            l1 l1VarA = kVarI.f().a((xa.y) it.next());
            m9.t.b(l1VarA);
            arrayList.add(l1VarA);
        }
        b bVarD0 = d0(kVarI, eVarV1, rVar.l());
        a aVarY = Y(rVar, arrayList, A(rVar, kVarI), bVarD0.a());
        yb.r0 r0VarC = aVarY.c();
        eVarV1.u1(r0VarC != null ? kb.h.i(eVarV1, r0VarC, da.h.f9348e.b()) : null, O(), z8.u.l(), aVarY.e(), aVarY.f(), aVarY.d(), ca.e0.f7138p.a(false, rVar.K(), !rVar.p()), qa.v0.d(rVar.h()), aVarY.c() != null ? z8.p0.f(y8.c0.a(sa.e.V, z8.u.b0(bVarD0.a()))) : z8.p0.i());
        eVarV1.y1(aVarY.b(), bVarD0.b());
        if (!aVarY.a().isEmpty()) {
            kVarI.a().s().b(eVarV1, aVarY.a());
        }
        return eVarV1;
    }

    @Override // rb.l, rb.k
    public Set a() {
        return P();
    }

    @Override // rb.l, rb.k
    public Collection b(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return !c().contains(fVar) ? z8.u.l() : (Collection) this.f20388l.m(fVar);
    }

    @Override // rb.l, rb.k
    public Set c() {
        return S();
    }

    @Override // rb.l, rb.k
    public Collection d(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return !a().contains(fVar) ? z8.u.l() : (Collection) this.f20384h.m(fVar);
    }

    protected final b d0(ta.k kVar, ca.z zVar, List list) {
        y8.v vVarA;
        gb.f name;
        m9.t.e(kVar, "c");
        ca.z zVar2 = zVar;
        m9.t.e(zVar2, "function");
        m9.t.e(list, "jValueParameters");
        Iterable<z8.l0> iterableP0 = z8.u.P0(list);
        ArrayList arrayList = new ArrayList(z8.u.w(iterableP0, 10));
        boolean z10 = false;
        for (z8.l0 l0Var : iterableP0) {
            int iA = l0Var.a();
            xa.b0 b0Var = (xa.b0) l0Var.b();
            da.h hVarA = ta.h.a(kVar, b0Var);
            va.a aVarB = va.b.b(h2.COMMON, false, false, null, 7, null);
            if (b0Var.a()) {
                xa.x type = b0Var.getType();
                xa.f fVar = type instanceof xa.f ? (xa.f) type : null;
                if (fVar == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + b0Var);
                }
                yb.r0 r0VarL = kVar.g().l(fVar, aVarB, true);
                vVarA = y8.c0.a(r0VarL, kVar.d().i().k(r0VarL));
            } else {
                vVarA = y8.c0.a(kVar.g().p(b0Var.getType(), aVarB), null);
            }
            yb.r0 r0Var = (yb.r0) vVarA.a();
            yb.r0 r0Var2 = (yb.r0) vVarA.b();
            if (m9.t.a(zVar2.getName().f(), "equals") && list.size() == 1 && m9.t.a(kVar.d().i().J(), r0Var)) {
                name = gb.f.l("other");
            } else {
                name = b0Var.getName();
                if (name == null) {
                    z10 = true;
                }
                if (name == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('p');
                    sb2.append(iA);
                    name = gb.f.l(sb2.toString());
                    m9.t.d(name, "identifier(...)");
                }
            }
            boolean z11 = z10;
            m9.t.b(name);
            arrayList.add(new fa.u0(zVar2, null, iA, hVarA, name, r0Var, false, false, false, r0Var2, kVar.a().t().a(b0Var)));
            zVar2 = zVar;
            z10 = z11;
        }
        return new b(z8.u.J0(arrayList), z10);
    }

    @Override // rb.l, rb.n
    public Collection f(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        return (Collection) this.f20380d.b();
    }

    @Override // rb.l, rb.k
    public Set g() {
        return M();
    }

    public String toString() {
        return "Lazy scope for " + R();
    }

    protected abstract Set v(rb.d dVar, l9.l lVar);

    protected final List w(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        ka.d dVar2 = ka.d.WHEN_GET_ALL_DESCRIPTORS;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (dVar.a(rb.d.f17341c.c())) {
            for (gb.f fVar : (java.lang.Iterable<gb.f>) v(dVar, lVar)) {
                if (((Boolean) lVar.m(fVar)).booleanValue()) {
                    ic.a.a(linkedHashSet, e(fVar, dVar2));
                }
            }
        }
        if (dVar.a(rb.d.f17341c.d()) && !dVar.l().contains(rb.c.a.f17338a)) {
            for (gb.f fVar2 : (java.lang.Iterable<gb.f>) x(dVar, lVar)) {
                if (((Boolean) lVar.m(fVar2)).booleanValue()) {
                    linkedHashSet.addAll(d(fVar2, dVar2));
                }
            }
        }
        if (dVar.a(rb.d.f17341c.i()) && !dVar.l().contains(rb.c.a.f17338a)) {
            for (gb.f fVar3 : (java.lang.Iterable<gb.f>) D(dVar, lVar)) {
                if (((Boolean) lVar.m(fVar3)).booleanValue()) {
                    linkedHashSet.addAll(b(fVar3, dVar2));
                }
            }
        }
        return z8.u.J0(linkedHashSet);
    }

    protected abstract Set x(rb.d dVar, l9.l lVar);

    protected void y(Collection collection, gb.f fVar) {
        m9.t.e(collection, "result");
        m9.t.e(fVar, "name");
    }

    protected abstract c z();

    public /* synthetic */ t0(ta.k kVar, t0 t0Var, int i10, m9.k kVar2) {
        this(kVar, (i10 & 2) != 0 ? null : t0Var);
    }
}
