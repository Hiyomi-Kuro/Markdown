package wb;

import ca.e1;
import ca.f1;
import ca.g1;
import ca.j1;
import ca.p1;
import ca.q1;
import ca.s1;
import ca.y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ub.z0;
import yb.c1;
import yb.u1;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m extends fa.a implements ca.m {
    private final ca.f A;
    private final ub.p B;
    private final boolean C;
    private final rb.l D;
    private final b E;
    private final e1 F;
    private final c G;
    private final ca.m H;
    private final xb.j I;
    private final xb.i J;
    private final xb.j K;
    private final xb.i L;
    private final xb.j M;
    private final ub.o0.a N;
    private final da.h O;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final bb.c f22398u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final db.a f22399v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final g1 f22400w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final gb.b f22401x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ca.e0 f22402y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ca.u f22403z;

    private static ub.p checkedOwnerContext(m mVar, zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        return mVar.j1();
    }

    private static List checkedFunctionList(m mVar) {
        List list = mVar.k1().K0();
        m9.t.d(list, "getFunctionList(...)");
        return list;
    }

    private static List checkedPropertyList(m mVar) {
        List list = mVar.k1().R0();
        m9.t.d(list, "getPropertyList(...)");
        return list;
    }

    private static List checkedTypeAliasList(m mVar) {
        List list = mVar.k1().Z0();
        m9.t.d(list, "getTypeAliasList(...)");
        return list;
    }

    private static j checkedNestedClassNames(m mVar) {
        List listO0 = mVar.k1().O0();
        m9.t.d(listO0, "getNestedClassNameList(...)");
        db.d dVarG = mVar.j1().g();
        ArrayList arrayList = new ArrayList(z8.u.w(listO0, 10));
        Iterator it = listO0.iterator();
        while (it.hasNext()) {
            arrayList.add(ub.m0.b(dVarG, ((Number) it.next()).intValue()));
        }
        return new j(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends w {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final zb.g f22404g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final xb.i f22405h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final xb.i f22406i;

        /* JADX INFO: renamed from: wb.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0381a extends kb.m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f22408a;

            C0381a(List list) {
                this.f22408a = list;
            }

            @Override // kb.n
            public void a(ca.b bVar) {
                m9.t.e(bVar, "fakeOverride");
                kb.o.K(bVar, null);
                this.f22408a.add(bVar);
            }

            @Override // kb.m
            protected void e(ca.b bVar, ca.b bVar2) {
                m9.t.e(bVar, "fromSuper");
                m9.t.e(bVar2, "fromCurrent");
                if (bVar2 instanceof fa.s) {
                    ((fa.s) bVar2).a1(ca.v.f7202a, bVar);
                }
            }
        }

        public a(zb.g gVar) {
            super(checkedOwnerContext(m.this, gVar), checkedFunctionList(m.this), checkedPropertyList(m.this), checkedTypeAliasList(m.this), checkedNestedClassNames(m.this));
            this.f22404g = gVar;
            this.f22405h = s().h().f(new k(this));
            this.f22406i = s().h().f(new l(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List B(List list) {
            return list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection F(a aVar) {
            return aVar.m(rb.d.f17353o, rb.k.f17379a.c(), ka.d.WHEN_GET_ALL_DESCRIPTORS);
        }

        private final void G(gb.f fVar, Collection collection, List list) {
            s().c().n().a().v(fVar, collection, new ArrayList(list), H(), new C0381a(list));
        }

        private final m H() {
            return m.this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection J(a aVar) {
            return aVar.f22404g.g(aVar.H());
        }

        @Override // wb.w
        protected boolean A(f1 f1Var) {
            m9.t.e(f1Var, "function");
            return s().c().t().e(m.this, f1Var);
        }

        public void I(gb.f fVar, ka.b bVar) {
            m9.t.e(fVar, "name");
            m9.t.e(bVar, "location");
            ja.a.a(s().c().p(), bVar, H(), fVar);
        }

        @Override // wb.w, rb.l, rb.k
        public Collection b(gb.f fVar, ka.b bVar) {
            m9.t.e(fVar, "name");
            m9.t.e(bVar, "location");
            I(fVar, bVar);
            return super.b(fVar, bVar);
        }

        @Override // wb.w, rb.l, rb.k
        public Collection d(gb.f fVar, ka.b bVar) {
            m9.t.e(fVar, "name");
            m9.t.e(bVar, "location");
            I(fVar, bVar);
            return super.d(fVar, bVar);
        }

        @Override // wb.w, rb.l, rb.n
        public ca.h e(gb.f fVar, ka.b bVar) {
            ca.e eVarI;
            m9.t.e(fVar, "name");
            m9.t.e(bVar, "location");
            I(fVar, bVar);
            m.c cVar = H().G;
            return (cVar == null || (eVarI = cVar.i(fVar)) == null) ? super.e(fVar, bVar) : eVarI;
        }

        @Override // rb.l, rb.n
        public Collection f(rb.d dVar, l9.l lVar) {
            m9.t.e(dVar, "kindFilter");
            m9.t.e(lVar, "nameFilter");
            return (Collection) this.f22405h.b();
        }

        @Override // wb.w
        protected void j(Collection collection, l9.l lVar) {
            m9.t.e(collection, "result");
            m9.t.e(lVar, "nameFilter");
            m.c cVar = H().G;
            Collection collectionD = cVar != null ? cVar.d() : null;
            if (collectionD == null) {
                collectionD = z8.u.l();
            }
            collection.addAll(collectionD);
        }

        @Override // wb.w
        protected void n(gb.f fVar, List list) {
            m9.t.e(fVar, "name");
            m9.t.e(list, "functions");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Collection) this.f22406i.b()).iterator();
            while (it.hasNext()) {
                arrayList.addAll(((yb.r0) it.next()).u().d(fVar, ka.d.FOR_ALREADY_TRACKED));
            }
            list.addAll(s().c().c().b(fVar, m.this));
            G(fVar, arrayList, list);
        }

        @Override // wb.w
        protected void o(gb.f fVar, List list) {
            m9.t.e(fVar, "name");
            m9.t.e(list, "descriptors");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Collection) this.f22406i.b()).iterator();
            while (it.hasNext()) {
                arrayList.addAll(((yb.r0) it.next()).u().b(fVar, ka.d.FOR_ALREADY_TRACKED));
            }
            G(fVar, arrayList, list);
        }

        @Override // wb.w
        protected gb.b p(gb.f fVar) {
            m9.t.e(fVar, "name");
            return m.this.f22401x.d(fVar);
        }

        @Override // wb.w
        protected Set v() {
            List listC = H().E.c();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                Set setG = ((yb.r0) it.next()).u().g();
                if (setG == null) {
                    return null;
                }
                z8.u.B(linkedHashSet, setG);
            }
            return linkedHashSet;
        }

        @Override // wb.w
        protected Set w() {
            List listC = H().E.c();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                z8.u.B(linkedHashSet, ((yb.r0) it.next()).u().a());
            }
            linkedHashSet.addAll(s().c().c().c(m.this));
            return linkedHashSet;
        }

        @Override // wb.w
        protected Set x() {
            List listC = H().E.c();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                z8.u.B(linkedHashSet, ((yb.r0) it.next()).u().c());
            }
            return linkedHashSet;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b extends yb.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final xb.i f22409d;

        public b() {
            super(m.this.j1().h());
            this.f22409d = m.this.j1().h().f(new n(m.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List M(m mVar) {
            return p1.g(mVar);
        }

        @Override // yb.v, yb.u1
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public m d() {
            return m.this;
        }

        @Override // yb.u1
        public List a() {
            return (List) this.f22409d.b();
        }

        @Override // yb.u1
        public boolean e() {
            return true;
        }

        @Override // yb.p
        protected Collection s() {
            String strF;
            gb.c cVarA;
            List listP = db.g.p(m.this.k1(), m.this.j1().j());
            m mVar = m.this;
            ArrayList arrayList = new ArrayList(z8.u.w(listP, 10));
            Iterator it = listP.iterator();
            while (it.hasNext()) {
                arrayList.add(mVar.j1().i().u((bb.r) it.next()));
            }
            List listU0 = z8.u.u0(arrayList, m.this.j1().c().c().a(m.this));
            ArrayList<ca.m0.b> arrayList2 = new ArrayList();
            Iterator it2 = listU0.iterator();
            while (it2.hasNext()) {
                ca.h hVarD = ((yb.r0) it2.next()).T0().d();
                ca.m0.b bVar = hVarD instanceof ca.m0.b ? (ca.m0.b) hVarD : null;
                if (bVar != null) {
                    arrayList2.add(bVar);
                }
            }
            if (!arrayList2.isEmpty()) {
                ub.w wVarJ = m.this.j1().c().j();
                m mVar2 = m.this;
                ArrayList arrayList3 = new ArrayList(z8.u.w(arrayList2, 10));
                for (ca.m0.b bVar2 : arrayList2) {
                    gb.b bVarN = ob.e.n(bVar2);
                    if (bVarN == null || (cVarA = bVarN.a()) == null || (strF = cVarA.a()) == null) {
                        strF = bVar2.getName().f();
                        m9.t.d(strF, "asString(...)");
                    }
                    arrayList3.add(strF);
                }
                wVarJ.b(mVar2, arrayList3);
            }
            return z8.u.J0(listU0);
        }

        public String toString() {
            String string = m.this.getName().toString();
            m9.t.d(string, "toString(...)");
            return string;
        }

        @Override // yb.p
        protected j1 w() {
            return j1.a.f7166a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f22411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final xb.h f22412b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final xb.i f22413c;

        public c() {
            List listF0 = m.this.k1().F0();
            m9.t.d(listF0, "getEnumEntryList(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(s9.g.e(z8.p0.e(z8.u.w(listF0, 10)), 16));
            for (Object obj : listF0) {
                linkedHashMap.put(ub.m0.b(m.this.j1().g(), ((bb.h) obj).K()), obj);
            }
            this.f22411a = linkedHashMap;
            this.f22412b = m.this.j1().h().a(new o(this, m.this));
            this.f22413c = m.this.j1().h().f(new p(this));
        }

        private final Set e() {
            HashSet hashSet = new HashSet();
            Iterator it = m.this.o().c().iterator();
            while (it.hasNext()) {
                for (ca.m mVar : (java.lang.Iterable<ca.m>) rb.n.a.a(((yb.r0) it.next()).u(), null, null, 3, null)) {
                    if ((mVar instanceof f1) || (mVar instanceof y0)) {
                        hashSet.add(((ca.b) mVar).getName());
                    }
                }
            }
            List listK0 = m.this.k1().K0();
            m9.t.d(listK0, "getFunctionList(...)");
            m mVar2 = m.this;
            Iterator it2 = listK0.iterator();
            while (it2.hasNext()) {
                hashSet.add(ub.m0.b(mVar2.j1().g(), ((bb.j) it2.next()).w0()));
            }
            List listR0 = m.this.k1().R0();
            m9.t.d(listR0, "getPropertyList(...)");
            m mVar3 = m.this;
            Iterator it3 = listR0.iterator();
            while (it3.hasNext()) {
                hashSet.add(ub.m0.b(mVar3.j1().g(), ((bb.o) it3.next()).M0()));
            }
            return x0.j(hashSet, hashSet);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ca.e f(c cVar, m mVar, gb.f fVar) {
            m9.t.e(fVar, "name");
            bb.h hVar = (bb.h) cVar.f22411a.get(fVar);
            if (hVar != null) {
                return fa.q.R0(mVar.j1().h(), mVar, fVar, cVar.f22413c, new wb.a(mVar.j1().h(), new q(mVar, hVar)), g1.f7161a);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List g(m mVar, bb.h hVar) {
            return z8.u.J0(mVar.j1().c().d().e(mVar.o1(), hVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set h(c cVar) {
            return cVar.e();
        }

        public final Collection d() {
            Set setKeySet = this.f22411a.keySet();
            ArrayList arrayList = new ArrayList();
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                ca.e eVarI = i((gb.f) it.next());
                if (eVarI != null) {
                    arrayList.add(eVarI);
                }
            }
            return arrayList;
        }

        public final ca.e i(gb.f fVar) {
            m9.t.e(fVar, "name");
            return (ca.e) this.f22412b.m(fVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class d extends m9.a implements l9.l {
        d(Object obj) {
            super(1, obj, ub.x0.class, "simpleType", "simpleType(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;Z)Lorg/jetbrains/kotlin/types/SimpleType;", 0);
        }

        public final c1 a(bb.r rVar) {
            m9.t.e(rVar, "p0");
            return ub.x0.q((ub.x0) this.f14389p, rVar, false, 2, null);
        }

        @Override
        public Object m(Object value) {
            return a((bb.r) value);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class e extends m9.q implements l9.l {
        e(Object obj) {
            super(1, obj, m.class, "getValueClassPropertyType", "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;", 0);
        }

        public final c1 y(gb.f fVar) {
            m9.t.e(fVar, "p0");
            return ((m) this.f14404q).p1(fVar);
        }

        @Override
        public Object m(Object value) {
            return y((gb.f) value);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class f extends m9.q implements l9.l {
        f(Object obj) {
            super(1, obj, a.class, "<init>", "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V", 0);
        }

        public final a y(zb.g gVar) {
            m9.t.e(gVar, "p0");
            return ((m) this.f14404q).new a(gVar);
        }

        @Override
        public Object m(Object value) {
            return y((zb.g) value);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ub.p pVar, bb.c cVar, db.d dVar, db.a aVar, g1 g1Var) {
        super(pVar.h(), ub.m0.a(dVar, cVar.H0()).h());
        rb.l qVar;
        m9.t.e(pVar, "outerContext");
        m9.t.e(cVar, "classProto");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(aVar, "metadataVersion");
        m9.t.e(g1Var, "sourceElement");
        this.f22398u = cVar;
        this.f22399v = aVar;
        this.f22400w = g1Var;
        this.f22401x = ub.m0.a(dVar, cVar.H0());
        ub.p0 p0Var = ub.p0.f20533a;
        this.f22402y = p0Var.b((bb.l) db.b.f9416e.d(cVar.G0()));
        this.f22403z = ub.q0.a(p0Var, (bb.y) db.b.f9415d.d(cVar.G0()));
        ca.f fVarA = p0Var.a((bb.c.EnumC0108c) db.b.f9417f.d(cVar.G0()));
        this.A = fVarA;
        List listC1 = cVar.c1();
        m9.t.d(listC1, "getTypeParameterList(...)");
        bb.u uVarD1 = cVar.d1();
        m9.t.d(uVarD1, "getTypeTable(...)");
        db.h hVar = new db.h(uVarD1);
        db.j.a aVar2 = db.j.f9462b;
        bb.x xVarF1 = cVar.f1();
        m9.t.d(xVarF1, "getVersionRequirementTable(...)");
        ub.p pVarA = pVar.a(this, listC1, dVar, hVar, aVar2.a(xVarF1), aVar);
        this.B = pVarA;
        Boolean boolD = db.b.f9424m.d(cVar.G0());
        m9.t.d(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        this.C = zBooleanValue;
        ca.f fVar = ca.f.ENUM_CLASS;
        if (fVarA == fVar) {
            qVar = new rb.q(pVarA.h(), this, zBooleanValue || m9.t.a(pVarA.c().i().a(), Boolean.TRUE));
        } else {
            qVar = rb.k.b.f17382b;
        }
        this.D = qVar;
        this.E = new b();
        this.F = e1.f7145e.a(this, pVarA.h(), pVarA.c().n().d(), new f(this));
        this.G = fVarA == fVar ? new c() : null;
        ca.m mVarE = pVar.e();
        this.H = mVarE;
        this.I = pVarA.h().h(new wb.d(this));
        this.J = pVarA.h().f(new wb.e(this));
        this.K = pVarA.h().h(new wb.f(this));
        this.L = pVarA.h().f(new g(this));
        this.M = pVarA.h().h(new h(this));
        db.d dVarG = pVarA.g();
        db.h hVarJ = pVarA.j();
        m mVar = mVarE instanceof m ? (m) mVarE : null;
        this.N = new ub.o0.a(cVar, dVarG, hVarJ, g1Var, mVar != null ? mVar.N : null);
        this.O = !db.b.f9414c.d(cVar.G0()).booleanValue() ? da.h.f9348e.b() : new s0(pVarA.h(), new i(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List a1(m mVar) {
        return z8.u.J0(mVar.B.c().d().h(mVar.N));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.e b1(m mVar) {
        return mVar.c1();
    }

    private final ca.e c1() {
        if (!this.f22398u.g1()) {
            return null;
        }
        ca.h hVarE = l1().e(ub.m0.b(this.B.g(), this.f22398u.r0()), ka.d.FROM_DESERIALIZATION);
        if (hVarE instanceof ca.e) {
            return (ca.e) hVarE;
        }
        return null;
    }

    private final Collection d1() {
        return z8.u.u0(z8.u.u0(f1(), z8.u.p(U())), this.B.c().c().d(this));
    }

    private final ca.d e1() {
        Object next;
        if (this.A.f()) {
            fa.i iVarL = kb.h.l(this, g1.f7161a);
            iVarL.m1(w());
            return iVarL;
        }
        List listW0 = this.f22398u.w0();
        m9.t.d(listW0, "getConstructorList(...)");
        Iterator it = listW0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (db.b.f9425n.d(((bb.e) next).S()).booleanValue());
        bb.e eVar = (bb.e) next;
        if (eVar != null) {
            return this.B.f().u(eVar, true);
        }
        return null;
    }

    private final List f1() {
        List listW0 = this.f22398u.w0();
        m9.t.d(listW0, "getConstructorList(...)");
        ArrayList<bb.e> arrayList = new ArrayList();
        for (Object obj : listW0) {
            Boolean boolD = db.b.f9425n.d(((bb.e) obj).S());
            m9.t.d(boolD, "get(...)");
            if (boolD.booleanValue()) {
                arrayList.add((bb.e) obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(z8.u.w(arrayList, 10));
        for (bb.e eVar : arrayList) {
            ub.l0 l0VarF = this.B.f();
            m9.t.b(eVar);
            arrayList2.add(l0VarF.u(eVar, false));
        }
        return arrayList2;
    }

    private final Collection g1() {
        if (this.f22402y != ca.e0.SEALED) {
            return z8.u.l();
        }
        List<Integer> listS0 = this.f22398u.S0();
        m9.t.b(listS0);
        if (listS0.isEmpty()) {
            return kb.a.f13385a.a(this, false);
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : listS0) {
            ub.n nVarC = this.B.c();
            db.d dVarG = this.B.g();
            m9.t.b(num);
            ca.e eVarB = nVarC.b(ub.m0.a(dVarG, num.intValue()));
            if (eVarB != null) {
                arrayList.add(eVarB);
            }
        }
        return arrayList;
    }

    private final q1 h1() {
        if (!m() && !s()) {
            return null;
        }
        boolean zC = this.f22399v.c(1, 5, 1);
        q1 q1VarA = z0.a(this.f22398u, zC, this.B.g(), this.B.j(), new d(this.B.i()), new e(this));
        if (q1VarA != null) {
            return q1VarA;
        }
        if (zC) {
            return null;
        }
        ca.d dVarU = U();
        if (dVarU == null) {
            throw new IllegalStateException(("Inline class has no primary constructor: " + this).toString());
        }
        List listL = dVarU.l();
        m9.t.d(listL, "getValueParameters(...)");
        gb.f name = ((s1) z8.u.b0(listL)).getName();
        m9.t.d(name, "getName(...)");
        c1 c1VarP1 = p1(name);
        if (c1VarP1 != null) {
            return new ca.a0(name, c1VarP1);
        }
        throw new IllegalStateException(("Value class has no underlying property: " + this).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection i1(m mVar) {
        return mVar.d1();
    }

    private final a l1() {
        return (a) this.F.c(this.B.c().n().d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c1 p1(gb.f fVar) {
        Iterator it = l1().b(fVar, ka.d.FROM_DESERIALIZATION).iterator();
        boolean z10 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((y0) next).n0() == null) {
                if (!z10) {
                    z10 = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        y0 y0Var = (y0) obj;
        return (c1) (y0Var != null ? y0Var.getType() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.d r1(m mVar) {
        return mVar.e1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection s1(m mVar) {
        return mVar.g1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1 t1(m mVar) {
        return mVar.h1();
    }

    @Override // ca.d0
    public boolean D() {
        Boolean boolD = db.b.f9420i.d(this.f22398u.G0());
        m9.t.d(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // ca.e
    public boolean E() {
        return db.b.f9417f.d(this.f22398u.G0()) == bb.c.EnumC0108c.COMPANION_OBJECT;
    }

    @Override // ca.e
    public q1 F0() {
        return (q1) this.M.b();
    }

    @Override // ca.e
    public boolean I() {
        Boolean boolD = db.b.f9423l.d(this.f22398u.G0());
        m9.t.d(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // ca.d0
    public boolean K0() {
        return false;
    }

    @Override // fa.a, ca.e
    public List M0() {
        List listB = db.g.b(this.f22398u, this.B.j());
        ArrayList arrayList = new ArrayList(z8.u.w(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new fa.n0(P0(), new sb.b(this, this.B.i().u((bb.r) it.next()), null, null), da.h.f9348e.b()));
        }
        return arrayList;
    }

    @Override // ca.d0
    public boolean O() {
        Boolean boolD = db.b.f9421j.d(this.f22398u.G0());
        m9.t.d(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // ca.e
    public boolean O0() {
        Boolean boolD = db.b.f9419h.d(this.f22398u.G0());
        m9.t.d(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // ca.i
    public boolean P() {
        Boolean boolD = db.b.f9418g.d(this.f22398u.G0());
        m9.t.d(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // ca.e
    public ca.d U() {
        return (ca.d) this.I.b();
    }

    @Override // ca.e
    public ca.e X() {
        return (ca.e) this.K.b();
    }

    @Override // ca.e, ca.n, ca.m
    public ca.m b() {
        return this.H;
    }

    @Override // da.a
    public da.h getAnnotations() {
        return this.O;
    }

    @Override // ca.e, ca.d0, ca.q
    public ca.u h() {
        return this.f22403z;
    }

    @Override // fa.z
    protected rb.k h0(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        return this.F.c(gVar);
    }

    public final ub.p j1() {
        return this.B;
    }

    @Override // ca.e
    public ca.f k() {
        return this.A;
    }

    public final bb.c k1() {
        return this.f22398u;
    }

    @Override // ca.e
    public boolean m() {
        return db.b.f9422k.d(this.f22398u.G0()).booleanValue() && this.f22399v.e(1, 4, 1);
    }

    public final db.a m1() {
        return this.f22399v;
    }

    @Override // ca.p
    public g1 n() {
        return this.f22400w;
    }

    @Override // ca.e
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public rb.l V() {
        return this.D;
    }

    @Override // ca.h
    public u1 o() {
        return this.E;
    }

    public final ub.o0.a o1() {
        return this.N;
    }

    @Override // ca.e, ca.d0
    public ca.e0 q() {
        return this.f22402y;
    }

    public final boolean q1(gb.f fVar) {
        m9.t.e(fVar, "name");
        return l1().t().contains(fVar);
    }

    @Override // ca.e
    public Collection r() {
        return (Collection) this.J.b();
    }

    @Override // ca.e
    public boolean s() {
        return db.b.f9422k.d(this.f22398u.G0()).booleanValue() && this.f22399v.c(1, 4, 2);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("deserialized ");
        sb2.append(O() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }

    @Override // ca.e, ca.i
    public List z() {
        return this.B.i().m();
    }
}
