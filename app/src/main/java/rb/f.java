package rb;

import ca.f1;
import ca.y0;
import ca.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import m9.g0;
import m9.p0;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f17370d = {p0.g(new g0(f.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ca.e f17371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final xb.i f17372c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends kb.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f17373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f17374b;

        a(ArrayList arrayList, f fVar) {
            this.f17373a = arrayList;
            this.f17374b = fVar;
        }

        @Override // kb.n
        public void a(ca.b bVar) {
            m9.t.e(bVar, "fakeOverride");
            kb.o.K(bVar, null);
            this.f17373a.add(bVar);
        }

        @Override // kb.m
        protected void e(ca.b bVar, ca.b bVar2) {
            m9.t.e(bVar, "fromSuper");
            m9.t.e(bVar2, "fromCurrent");
            throw new IllegalStateException(("Conflict in scope of " + this.f17374b.m() + ": " + bVar + " vs " + bVar2).toString());
        }
    }

    public f(xb.n nVar, ca.e eVar) {
        m9.t.e(nVar, "storageManager");
        m9.t.e(eVar, "containingClass");
        this.f17371b = eVar;
        this.f17372c = nVar.f(new e(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i(f fVar) {
        List listJ = fVar.j();
        return z8.u.u0(listJ, fVar.k(listJ));
    }

    private final List k(List list) {
        Collection collectionL;
        ArrayList arrayList = new ArrayList(3);
        Collection collectionC = this.f17371b.o().c();
        m9.t.d(collectionC, "getSupertypes(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = collectionC.iterator();
        while (it.hasNext()) {
            z8.u.B(arrayList2, n.a.a(((r0) it.next()).u(), null, null, 3, null));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (obj instanceof ca.b) {
                arrayList3.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList3) {
            gb.f name = ((ca.b) obj2).getName();
            Object arrayList4 = linkedHashMap.get(name);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(name, arrayList4);
            }
            ((List) arrayList4).add(obj2);
        }
        for (Object entryObject : linkedHashMap.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            Object key = entry.getKey();
            m9.t.d(key, "component1(...)");
            gb.f fVar = (gb.f) key;
            List list2 = (List) entry.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj3 : list2) {
                Boolean boolValueOf = Boolean.valueOf(((ca.b) obj3) instanceof z);
                Object arrayList5 = linkedHashMap2.get(boolValueOf);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap2.put(boolValueOf, arrayList5);
                }
                ((List) arrayList5).add(obj3);
            }
            for (Object entryObject2 : linkedHashMap2.entrySet()) {
                Map.Entry entry2 = (Map.Entry) entryObject2;
                boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                List list3 = (List) entry2.getValue();
                kb.o oVar = kb.o.f13409f;
                if (zBooleanValue) {
                    collectionL = new ArrayList();
                    for (Object obj4 : list) {
                        if (m9.t.a(((z) obj4).getName(), fVar)) {
                            collectionL.add(obj4);
                        }
                    }
                } else {
                    collectionL = z8.u.l();
                }
                oVar.v(fVar, list3, collectionL, this.f17371b, new a(arrayList, this));
            }
        }
        return ic.a.c(arrayList);
    }

    private final List l() {
        return (List) xb.m.a(this.f17372c, this, f17370d[0]);
    }

    @Override // rb.l, rb.k
    public Collection b(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        List listL = l();
        if (listL.isEmpty()) {
            return z8.u.l();
        }
        ic.j jVar = new ic.j();
        for (Object obj : listL) {
            if ((obj instanceof y0) && m9.t.a(((y0) obj).getName(), fVar)) {
                jVar.add(obj);
            }
        }
        return jVar;
    }

    @Override // rb.l, rb.k
    public Collection d(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        List listL = l();
        if (listL.isEmpty()) {
            return z8.u.l();
        }
        ic.j jVar = new ic.j();
        for (Object obj : listL) {
            if ((obj instanceof f1) && m9.t.a(((f1) obj).getName(), fVar)) {
                jVar.add(obj);
            }
        }
        return jVar;
    }

    @Override // rb.l, rb.n
    public Collection f(d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        return !dVar.a(d.f17354p.m()) ? z8.u.l() : l();
    }

    protected abstract List j();

    protected final ca.e m() {
        return this.f17371b;
    }
}
