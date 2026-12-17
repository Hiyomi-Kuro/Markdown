package wb;

import ca.f1;
import ca.k1;
import ca.y0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w extends rb.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f22437f = {m9.p0.g(new m9.g0(w.class, "classNames", "getClassNames$deserialization()Ljava/util/Set;", 0)), m9.p0.g(new m9.g0(w.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ub.p f22438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f22439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final xb.i f22440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final xb.j f22441e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private interface a {
        Set a();

        Collection b(gb.f fVar, ka.b bVar);

        Set c();

        Collection d(gb.f fVar, ka.b bVar);

        k1 e(gb.f fVar);

        void f(Collection collection, rb.d dVar, l9.l lVar, ka.b bVar);

        Set g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b implements a {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final /* synthetic */ t9.k[] f22442o = {m9.p0.g(new m9.g0(b.class, "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;", 0)), m9.p0.g(new m9.g0(b.class, "declaredProperties", "getDeclaredProperties()Ljava/util/List;", 0)), m9.p0.g(new m9.g0(b.class, "allTypeAliases", "getAllTypeAliases()Ljava/util/List;", 0)), m9.p0.g(new m9.g0(b.class, "allFunctions", "getAllFunctions()Ljava/util/List;", 0)), m9.p0.g(new m9.g0(b.class, "allProperties", "getAllProperties()Ljava/util/List;", 0)), m9.p0.g(new m9.g0(b.class, "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;", 0)), m9.p0.g(new m9.g0(b.class, "functionsByName", "getFunctionsByName()Ljava/util/Map;", 0)), m9.p0.g(new m9.g0(b.class, "propertiesByName", "getPropertiesByName()Ljava/util/Map;", 0)), m9.p0.g(new m9.g0(b.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0)), m9.p0.g(new m9.g0(b.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f22443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f22444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f22445c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final xb.i f22446d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final xb.i f22447e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final xb.i f22448f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final xb.i f22449g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final xb.i f22450h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final xb.i f22451i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final xb.i f22452j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final xb.i f22453k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final xb.i f22454l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final xb.i f22455m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ w f22456n;

        public b(w wVar, List list, List list2, List list3) {
            m9.t.e(list, "functionList");
            m9.t.e(list2, "propertyList");
            m9.t.e(list3, "typeAliasList");
            this.f22456n = wVar;
            this.f22443a = list;
            this.f22444b = list2;
            this.f22445c = wVar.s().c().g().f() ? list3 : z8.u.l();
            this.f22446d = wVar.s().h().f(new x(this));
            this.f22447e = wVar.s().h().f(new y(this));
            this.f22448f = wVar.s().h().f(new z(this));
            this.f22449g = wVar.s().h().f(new a0(this));
            this.f22450h = wVar.s().h().f(new b0(this));
            this.f22451i = wVar.s().h().f(new c0(this));
            this.f22452j = wVar.s().h().f(new d0(this));
            this.f22453k = wVar.s().h().f(new e0(this));
            this.f22454l = wVar.s().h().f(new f0(this, wVar));
            this.f22455m = wVar.s().h().f(new g0(this, wVar));
        }

        private final List A() {
            List list = this.f22445c;
            w wVar = this.f22456n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                k1 k1VarD = wVar.s().f().D((bb.s) ((ib.p) it.next()));
                if (k1VarD != null) {
                    arrayList.add(k1VarD);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List B(b bVar) {
            return bVar.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List C(b bVar) {
            return bVar.z();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set D(b bVar, w wVar) {
            List list = bVar.f22443a;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            w wVar2 = bVar.f22456n;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(ub.m0.b(wVar2.s().g(), ((bb.j) ((ib.p) it.next())).w0()));
            }
            return x0.j(linkedHashSet, wVar.w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map E(b bVar) {
            List listF = bVar.F();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listF) {
                gb.f name = ((f1) obj).getName();
                m9.t.d(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        private final List F() {
            return (List) xb.m.a(this.f22449g, this, f22442o[3]);
        }

        private final List G() {
            return (List) xb.m.a(this.f22450h, this, f22442o[4]);
        }

        private final List H() {
            return (List) xb.m.a(this.f22448f, this, f22442o[2]);
        }

        private final List I() {
            return (List) xb.m.a(this.f22446d, this, f22442o[0]);
        }

        private final List J() {
            return (List) xb.m.a(this.f22447e, this, f22442o[1]);
        }

        private final Map K() {
            return (Map) xb.m.a(this.f22452j, this, f22442o[6]);
        }

        private final Map L() {
            return (Map) xb.m.a(this.f22453k, this, f22442o[7]);
        }

        private final Map M() {
            return (Map) xb.m.a(this.f22451i, this, f22442o[5]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map N(b bVar) {
            List listG = bVar.G();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listG) {
                gb.f name = ((y0) obj).getName();
                m9.t.d(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map O(b bVar) {
            List listH = bVar.H();
            LinkedHashMap linkedHashMap = new LinkedHashMap(s9.g.e(z8.p0.e(z8.u.w(listH, 10)), 16));
            for (Object obj : listH) {
                gb.f name = ((k1) obj).getName();
                m9.t.d(name, "getName(...)");
                linkedHashMap.put(name, obj);
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set P(b bVar, w wVar) {
            List list = bVar.f22444b;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            w wVar2 = bVar.f22456n;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(ub.m0.b(wVar2.s().g(), ((bb.o) ((ib.p) it.next())).M0()));
            }
            return x0.j(linkedHashSet, wVar.x());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List r(b bVar) {
            return z8.u.u0(bVar.I(), bVar.u());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List s(b bVar) {
            return z8.u.u0(bVar.J(), bVar.v());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List t(b bVar) {
            return bVar.A();
        }

        private final List u() {
            Set setW = this.f22456n.w();
            ArrayList arrayList = new ArrayList();
            Iterator it = setW.iterator();
            while (it.hasNext()) {
                z8.u.B(arrayList, x((gb.f) it.next()));
            }
            return arrayList;
        }

        private final List v() {
            Set setX = this.f22456n.x();
            ArrayList arrayList = new ArrayList();
            Iterator it = setX.iterator();
            while (it.hasNext()) {
                z8.u.B(arrayList, y((gb.f) it.next()));
            }
            return arrayList;
        }

        private final List w() {
            List list = this.f22443a;
            w wVar = this.f22456n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f1 f1VarV = wVar.s().f().v((bb.j) ((ib.p) it.next()));
                if (!wVar.A(f1VarV)) {
                    f1VarV = null;
                }
                if (f1VarV != null) {
                    arrayList.add(f1VarV);
                }
            }
            return arrayList;
        }

        private final List x(gb.f fVar) {
            List listI = I();
            w wVar = this.f22456n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (m9.t.a(((ca.m) obj).getName(), fVar)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            wVar.n(fVar, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        private final List y(gb.f fVar) {
            List listJ = J();
            w wVar = this.f22456n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listJ) {
                if (m9.t.a(((ca.m) obj).getName(), fVar)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            wVar.o(fVar, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        private final List z() {
            List list = this.f22444b;
            w wVar = this.f22456n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                y0 y0VarY = ub.l0.y(wVar.s().f(), (bb.o) ((ib.p) it.next()), false, 2, null);
                if (y0VarY != null) {
                    arrayList.add(y0VarY);
                }
            }
            return arrayList;
        }

        @Override // wb.w.a
        public Set a() {
            return (Set) xb.m.a(this.f22454l, this, f22442o[8]);
        }

        @Override // wb.w.a
        public Collection b(gb.f fVar, ka.b bVar) {
            m9.t.e(fVar, "name");
            m9.t.e(bVar, "location");
            if (!c().contains(fVar)) {
                return z8.u.l();
            }
            Collection collection = (Collection) L().get(fVar);
            return collection == null ? z8.u.l() : collection;
        }

        @Override // wb.w.a
        public Set c() {
            return (Set) xb.m.a(this.f22455m, this, f22442o[9]);
        }

        @Override // wb.w.a
        public Collection d(gb.f fVar, ka.b bVar) {
            m9.t.e(fVar, "name");
            m9.t.e(bVar, "location");
            if (!a().contains(fVar)) {
                return z8.u.l();
            }
            Collection collection = (Collection) K().get(fVar);
            return collection == null ? z8.u.l() : collection;
        }

        @Override // wb.w.a
        public k1 e(gb.f fVar) {
            m9.t.e(fVar, "name");
            return (k1) M().get(fVar);
        }

        @Override // wb.w.a
        public void f(Collection collection, rb.d dVar, l9.l lVar, ka.b bVar) {
            m9.t.e(collection, "result");
            m9.t.e(dVar, "kindFilter");
            m9.t.e(lVar, "nameFilter");
            m9.t.e(bVar, "location");
            if (dVar.a(rb.d.f17341c.i())) {
                for (Object obj : G()) {
                    gb.f name = ((y0) obj).getName();
                    m9.t.d(name, "getName(...)");
                    if (((Boolean) lVar.m(name)).booleanValue()) {
                        collection.add(obj);
                    }
                }
            }
            if (dVar.a(rb.d.f17341c.d())) {
                for (Object obj2 : F()) {
                    gb.f name2 = ((f1) obj2).getName();
                    m9.t.d(name2, "getName(...)");
                    if (((Boolean) lVar.m(name2)).booleanValue()) {
                        collection.add(obj2);
                    }
                }
            }
        }

        @Override // wb.w.a
        public Set g() {
            List list = this.f22445c;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            w wVar = this.f22456n;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(ub.m0.b(wVar.s().g(), ((bb.s) ((ib.p) it.next())).a0()));
            }
            return linkedHashSet;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class c implements a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final /* synthetic */ t9.k[] f22457j = {m9.p0.g(new m9.g0(c.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0)), m9.p0.g(new m9.g0(c.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f22458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f22459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f22460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final xb.g f22461d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final xb.g f22462e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final xb.h f22463f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final xb.i f22464g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final xb.i f22465h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ w f22466i;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements l9.a {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ ib.r f22467p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ ByteArrayInputStream f22468q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ w f22469r;

            public a(ib.r rVar, ByteArrayInputStream byteArrayInputStream, w wVar) {
                this.f22467p = rVar;
                this.f22468q = byteArrayInputStream;
                this.f22469r = wVar;
            }

            @Override // l9.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ib.p b() {
                try {
                    return (ib.p) this.f22467p.b(this.f22468q, this.f22469r.s().c().k());
                } catch (IOException failure) {
                    throw w.<RuntimeException>r967$rethrow(failure);
                }
            }
        }

        public c(w wVar, List list, List list2, List list3) {
            Map mapI;
            m9.t.e(list, "functionList");
            m9.t.e(list2, "propertyList");
            m9.t.e(list3, "typeAliasList");
            this.f22466i = wVar;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                gb.f fVarB = ub.m0.b(wVar.s().g(), ((bb.j) ((ib.p) obj)).w0());
                Object arrayList = linkedHashMap.get(fVarB);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(fVarB, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f22458a = r(linkedHashMap);
            w wVar2 = this.f22466i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : list2) {
                gb.f fVarB2 = ub.m0.b(wVar2.s().g(), ((bb.o) ((ib.p) obj2)).M0());
                Object arrayList2 = linkedHashMap2.get(fVarB2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(fVarB2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f22459b = r(linkedHashMap2);
            if (this.f22466i.s().c().g().f()) {
                w wVar3 = this.f22466i;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Object obj3 : list3) {
                    gb.f fVarB3 = ub.m0.b(wVar3.s().g(), ((bb.s) ((ib.p) obj3)).a0());
                    Object arrayList3 = linkedHashMap3.get(fVarB3);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap3.put(fVarB3, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                mapI = r(linkedHashMap3);
            } else {
                mapI = z8.p0.i();
            }
            this.f22460c = mapI;
            this.f22461d = this.f22466i.s().h().e(new h0(this));
            this.f22462e = this.f22466i.s().h().e(new i0(this));
            this.f22463f = this.f22466i.s().h().a(new j0(this));
            this.f22464g = this.f22466i.s().h().f(new k0(this, this.f22466i));
            this.f22465h = this.f22466i.s().h().f(new l0(this, this.f22466i));
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002a  */
        private final Collection m(gb.f fVar) {
            List<bb.j> listL;
            Map map = this.f22458a;
            ib.r rVar = bb.j.P;
            m9.t.d(rVar, "PARSER");
            w wVar = this.f22466i;
            byte[] bArr = (byte[]) map.get(fVar);
            if (bArr != null) {
                listL = kc.k.O(kc.k.o(new a(rVar, new ByteArrayInputStream(bArr), this.f22466i)));
                if (listL == null) {
                    listL = z8.u.l();
                }
            } else {
                listL = z8.u.l();
            }
            ArrayList arrayList = new ArrayList(listL.size());
            for (bb.j jVar : listL) {
                ub.l0 l0VarF = wVar.s().f();
                m9.t.b(jVar);
                f1 f1VarV = l0VarF.v(jVar);
                if (!wVar.A(f1VarV)) {
                    f1VarV = null;
                }
                if (f1VarV != null) {
                    arrayList.add(f1VarV);
                }
            }
            wVar.n(fVar, arrayList);
            return ic.a.c(arrayList);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002a  */
        private final Collection n(gb.f fVar) {
            List<bb.o> listL;
            Map map = this.f22459b;
            ib.r rVar = bb.o.T;
            m9.t.d(rVar, "PARSER");
            w wVar = this.f22466i;
            byte[] bArr = (byte[]) map.get(fVar);
            if (bArr != null) {
                listL = kc.k.O(kc.k.o(new a(rVar, new ByteArrayInputStream(bArr), this.f22466i)));
                if (listL == null) {
                    listL = z8.u.l();
                }
            } else {
                listL = z8.u.l();
            }
            ArrayList arrayList = new ArrayList(listL.size());
            for (bb.o oVar : listL) {
                ub.l0 l0VarF = wVar.s().f();
                m9.t.b(oVar);
                y0 y0VarY = ub.l0.y(l0VarF, oVar, false, 2, null);
                if (y0VarY != null) {
                    arrayList.add(y0VarY);
                }
            }
            wVar.o(fVar, arrayList);
            return ic.a.c(arrayList);
        }

        private final <T extends Throwable> k1 o(gb.f fVar) throws T {
            try {
                bb.s sVarR0;
                byte[] bArr = (byte[]) this.f22460c.get(fVar);
                if (bArr == null || (sVarR0 = bb.s.r0(new ByteArrayInputStream(bArr), this.f22466i.s().c().k())) == null) {
                    return null;
                }
                return this.f22466i.s().f().D(sVarR0);
            } catch (IOException failure) {
                throw (T) failure;
            }
        }


        /* JADX INFO: Access modifiers changed from: private */
        public static final Set p(c cVar, w wVar) {
            return x0.j(cVar.f22458a.keySet(), wVar.w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection q(c cVar, gb.f fVar) {
            m9.t.e(fVar, "it");
            return cVar.m(fVar);
        }

        private final <T extends Throwable> Map r(Map map) throws T {
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap(z8.p0.e(map.size()));
                for (Object entryObject : map.entrySet()) {
                    Map.Entry entry = (Map.Entry) entryObject;
                    Object key = entry.getKey();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Iterable iterable = (Iterable) entry.getValue();
                    ArrayList arrayList = new ArrayList(z8.u.w(iterable, 10));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        ((ib.a) it.next()).i(byteArrayOutputStream);
                        arrayList.add(y8.n0.f23721a);
                    }
                    linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
                }
                return linkedHashMap;
            } catch (IOException failure) {
                throw (T) failure;
            }
        }


        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection s(c cVar, gb.f fVar) {
            m9.t.e(fVar, "it");
            return cVar.n(fVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final k1 t(c cVar, gb.f fVar) {
            m9.t.e(fVar, "it");
            return cVar.o(fVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set u(c cVar, w wVar) {
            return x0.j(cVar.f22459b.keySet(), wVar.x());
        }

        @Override // wb.w.a
        public Set a() {
            return (Set) xb.m.a(this.f22464g, this, f22457j[0]);
        }

        @Override // wb.w.a
        public Collection b(gb.f fVar, ka.b bVar) {
            m9.t.e(fVar, "name");
            m9.t.e(bVar, "location");
            return !c().contains(fVar) ? z8.u.l() : (Collection) this.f22462e.m(fVar);
        }

        @Override // wb.w.a
        public Set c() {
            return (Set) xb.m.a(this.f22465h, this, f22457j[1]);
        }

        @Override // wb.w.a
        public Collection d(gb.f fVar, ka.b bVar) {
            m9.t.e(fVar, "name");
            m9.t.e(bVar, "location");
            return !a().contains(fVar) ? z8.u.l() : (Collection) this.f22461d.m(fVar);
        }

        @Override // wb.w.a
        public k1 e(gb.f fVar) {
            m9.t.e(fVar, "name");
            return (k1) this.f22463f.m(fVar);
        }

        @Override // wb.w.a
        public void f(Collection collection, rb.d dVar, l9.l lVar, ka.b bVar) {
            m9.t.e(collection, "result");
            m9.t.e(dVar, "kindFilter");
            m9.t.e(lVar, "nameFilter");
            m9.t.e(bVar, "location");
            if (dVar.a(rb.d.f17341c.i())) {
                Set<gb.f> setC = c();
                ArrayList arrayList = new ArrayList();
                for (gb.f fVar : setC) {
                    if (((Boolean) lVar.m(fVar)).booleanValue()) {
                        arrayList.addAll(b(fVar, bVar));
                    }
                }
                kb.l lVar2 = kb.l.f13407a;
                m9.t.d(lVar2, "INSTANCE");
                z8.u.A(arrayList, lVar2);
                collection.addAll(arrayList);
            }
            if (dVar.a(rb.d.f17341c.d())) {
                Set<gb.f> setA = a();
                ArrayList arrayList2 = new ArrayList();
                for (gb.f fVar2 : setA) {
                    if (((Boolean) lVar.m(fVar2)).booleanValue()) {
                        arrayList2.addAll(d(fVar2, bVar));
                    }
                }
                kb.l lVar3 = kb.l.f13407a;
                m9.t.d(lVar3, "INSTANCE");
                z8.u.A(arrayList2, lVar3);
                collection.addAll(arrayList2);
            }
        }

        @Override // wb.w.a
        public Set g() {
            return this.f22460c.keySet();
        }
    }

    protected w(ub.p pVar, List list, List list2, List list3, l9.a aVar) {
        m9.t.e(pVar, "c");
        m9.t.e(list, "functionList");
        m9.t.e(list2, "propertyList");
        m9.t.e(list3, "typeAliasList");
        m9.t.e(aVar, "classNames");
        this.f22438b = pVar;
        this.f22439c = q(list, list2, list3);
        this.f22440d = pVar.h().f(new u(aVar));
        this.f22441e = pVar.h().h(new v(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set k(l9.a aVar) {
        return z8.u.N0((Iterable) aVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set l(w wVar) {
        Set setV = wVar.v();
        if (setV == null) {
            return null;
        }
        return x0.j(x0.j(wVar.t(), wVar.f22439c.g()), setV);
    }

    private static <T extends Throwable> RuntimeException r967$rethrow(Throwable failure) throws T {
        throw (T) failure;
    }

    private final a q(List list, List list2, List list3) {
        return this.f22438b.c().g().a() ? new b(this, list, list2, list3) : new c(this, list, list2, list3);
    }

    private final ca.e r(gb.f fVar) {
        return this.f22438b.c().b(p(fVar));
    }

    private final Set u() {
        return (Set) xb.m.b(this.f22441e, this, f22437f[1]);
    }

    private final k1 y(gb.f fVar) {
        return this.f22439c.e(fVar);
    }

    protected boolean A(f1 f1Var) {
        m9.t.e(f1Var, "function");
        return true;
    }

    @Override // rb.l, rb.k
    public Set a() {
        return this.f22439c.a();
    }

    @Override // rb.l, rb.k
    public Collection b(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return this.f22439c.b(fVar, bVar);
    }

    @Override // rb.l, rb.k
    public Set c() {
        return this.f22439c.c();
    }

    @Override // rb.l, rb.k
    public Collection d(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return this.f22439c.d(fVar, bVar);
    }

    @Override // rb.l, rb.n
    public ca.h e(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        if (z(fVar)) {
            return r(fVar);
        }
        if (this.f22439c.g().contains(fVar)) {
            return y(fVar);
        }
        return null;
    }

    @Override // rb.l, rb.k
    public Set g() {
        return u();
    }

    protected abstract void j(Collection collection, l9.l lVar);

    protected final Collection m(rb.d dVar, l9.l lVar, ka.b bVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        m9.t.e(bVar, "location");
        ArrayList arrayList = new ArrayList(0);
        rb.d.a aVar = rb.d.f17341c;
        if (dVar.a(aVar.g())) {
            j(arrayList, lVar);
        }
        this.f22439c.f(arrayList, dVar, lVar, bVar);
        if (dVar.a(aVar.c())) {
            for (gb.f fVar : (java.lang.Iterable<gb.f>) t()) {
                if (((Boolean) lVar.m(fVar)).booleanValue()) {
                    ic.a.a(arrayList, r(fVar));
                }
            }
        }
        if (dVar.a(rb.d.f17341c.h())) {
            for (gb.f fVar2 : (java.lang.Iterable<gb.f>) this.f22439c.g()) {
                if (((Boolean) lVar.m(fVar2)).booleanValue()) {
                    ic.a.a(arrayList, this.f22439c.e(fVar2));
                }
            }
        }
        return ic.a.c(arrayList);
    }

    protected void n(gb.f fVar, List list) {
        m9.t.e(fVar, "name");
        m9.t.e(list, "functions");
    }

    protected void o(gb.f fVar, List list) {
        m9.t.e(fVar, "name");
        m9.t.e(list, "descriptors");
    }

    protected abstract gb.b p(gb.f fVar);

    protected final ub.p s() {
        return this.f22438b;
    }

    public final Set t() {
        return (Set) xb.m.a(this.f22440d, this, f22437f[0]);
    }

    protected abstract Set v();

    protected abstract Set w();

    protected abstract Set x();

    protected boolean z(gb.f fVar) {
        m9.t.e(fVar, "name");
        return t().contains(fVar);
    }
}
