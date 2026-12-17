package ua;

import ca.f1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class z0 extends a1 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final xa.g f20416n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final sa.c f20417o;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends ic.b.AbstractC0217b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ca.e f20418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f20419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l9.l f20420c;

        a(ca.e eVar, Set set, l9.l lVar) {
            this.f20418a = eVar;
            this.f20419b = set;
            this.f20420c = lVar;
        }

        @Override // ic.b.d
        public /* bridge */ /* synthetic */ Object a() {
            e();
            return y8.n0.f23721a;
        }


        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean d(ca.e eVar) {
            m9.t.e(eVar, "current");
            if (eVar == this.f20418a) {
                return true;
            }
            rb.k kVarV = eVar.V();
            m9.t.d(kVarV, "getStaticScope(...)");
            if (!(kVarV instanceof a1)) {
                return true;
            }
            this.f20419b.addAll((Collection) this.f20420c.m(kVarV));
            return false;
        }

        @Override // ic.b.d
        public boolean c(Object obj) {
            return d((ca.e) obj);
        }

        public void e() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(ta.k kVar, xa.g gVar, sa.c cVar) {
        super(kVar);
        m9.t.e(kVar, "c");
        m9.t.e(gVar, "jClass");
        m9.t.e(cVar, "ownerDescriptor");
        this.f20416n = gVar;
        this.f20417o = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m0(xa.q qVar) {
        m9.t.e(qVar, "it");
        return qVar.S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection n0(gb.f fVar, rb.k kVar) {
        m9.t.e(kVar, "it");
        return kVar.b(fVar, ka.d.WHEN_GET_SUPER_MEMBERS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection o0(rb.k kVar) {
        m9.t.e(kVar, "it");
        return kVar.c();
    }

    private final Set p0(ca.e eVar, Set set, l9.l lVar) {
        ic.b.b(z8.u.e(eVar), x0.f20405a, new a(eVar, set, lVar));
        return set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable q0(ca.e eVar) {
        Collection collectionC = eVar.o().c();
        m9.t.d(collectionC, "getSupertypes(...)");
        return kc.k.u(kc.k.I(z8.u.U(collectionC), y0.f20407p));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.e r0(yb.r0 r0Var) {
        ca.h hVarD = r0Var.T0().d();
        if (hVarD instanceof ca.e) {
            return (ca.e) hVarD;
        }
        return null;
    }

    private final ca.y0 t0(ca.y0 y0Var) {
        if (y0Var.k().a()) {
            return y0Var;
        }
        Collection collectionF = y0Var.f();
        m9.t.d(collectionF, "getOverriddenDescriptors(...)");
        Collection<ca.y0> collection = collectionF;
        ArrayList arrayList = new ArrayList(z8.u.w(collection, 10));
        for (ca.y0 y0Var2 : collection) {
            m9.t.b(y0Var2);
            arrayList.add(t0(y0Var2));
        }
        return (ca.y0) z8.u.x0(z8.u.W(arrayList));
    }

    private final Set u0(gb.f fVar, ca.e eVar) {
        z0 z0VarB = sa.h.b(eVar);
        return z0VarB == null ? z8.x0.d() : z8.u.N0(z0VarB.d(fVar, ka.d.WHEN_GET_SUPER_MEMBERS));
    }

    @Override // ua.t0
    protected void B(Collection collection, gb.f fVar) {
        m9.t.e(collection, "result");
        m9.t.e(fVar, "name");
        Collection collectionE = ra.a.e(fVar, u0(fVar, R()), collection, R(), L().a().c(), L().a().k().a());
        m9.t.d(collectionE, "resolveOverridesForStaticMembers(...)");
        collection.addAll(collectionE);
        if (this.f20416n.D()) {
            if (m9.t.a(fVar, z9.o.f24413f)) {
                f1 f1VarG = kb.h.g(R());
                m9.t.d(f1VarG, "createEnumValueOfMethod(...)");
                collection.add(f1VarG);
            } else if (m9.t.a(fVar, z9.o.f24411d)) {
                f1 f1VarH = kb.h.h(R());
                m9.t.d(f1VarH, "createEnumValuesMethod(...)");
                collection.add(f1VarH);
            }
        }
    }

    @Override // ua.a1, ua.t0
    protected void C(gb.f fVar, Collection collection) {
        gb.f fVar2;
        Collection collection2;
        m9.t.e(fVar, "name");
        m9.t.e(collection, "result");
        Set setP0 = p0(R(), new LinkedHashSet(), new w0(fVar));
        if (collection.isEmpty()) {
            fVar2 = fVar;
            collection2 = collection;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : setP0) {
                ca.y0 y0VarT0 = t0((ca.y0) obj);
                Object arrayList = linkedHashMap.get(y0VarT0);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(y0VarT0, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collectionE = ra.a.e(fVar2, (Collection) ((Map.Entry) it.next()).getValue(), collection2, R(), L().a().c(), L().a().k().a());
                m9.t.d(collectionE, "resolveOverridesForStaticMembers(...)");
                z8.u.B(arrayList2, collectionE);
            }
            collection2.addAll(arrayList2);
        } else {
            fVar2 = fVar;
            collection2 = collection;
            Collection collectionE2 = ra.a.e(fVar2, setP0, collection2, R(), L().a().c(), L().a().k().a());
            m9.t.d(collectionE2, "resolveOverridesForStaticMembers(...)");
            collection2.addAll(collectionE2);
        }
        if (this.f20416n.D() && m9.t.a(fVar2, z9.o.f24412e)) {
            ic.a.a(collection2, kb.h.f(R()));
        }
    }

    @Override // ua.t0
    protected Set D(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        Set setM0 = z8.u.M0(((c) N().b()).f());
        p0(R(), setM0, v0.f20401p);
        if (this.f20416n.D()) {
            setM0.add(z9.o.f24412e);
        }
        return setM0;
    }

    @Override // rb.l, rb.n
    public ca.h e(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */

    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    protected ua.b l0() {
        return new ua.b(this.f20416n, u0.f20398p);
    }

    @Override // ua.t0
    public ua.c z() {
        return l0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ua.t0
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public sa.c R() {
        return this.f20417o;
    }

    @Override // ua.t0
    protected Set v(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        return z8.x0.d();
    }

    @Override // ua.t0
    protected Set x(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        Set setM0 = z8.u.M0(((c) N().b()).a());
        z0 z0VarB = sa.h.b(R());
        Set setA = z0VarB != null ? z0VarB.a() : null;
        if (setA == null) {
            setA = z8.x0.d();
        }
        setM0.addAll(setA);
        if (this.f20416n.D()) {
            setM0.addAll(z8.u.o(z9.o.f24413f, z9.o.f24411d));
        }
        setM0.addAll(L().a().w().g(R(), L()));
        return setM0;
    }

    @Override // ua.t0
    protected void y(Collection collection, gb.f fVar) {
        m9.t.e(collection, "result");
        m9.t.e(fVar, "name");
        L().a().w().a(R(), fVar, collection, L());
    }
}
