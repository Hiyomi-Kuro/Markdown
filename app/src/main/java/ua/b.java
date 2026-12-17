package ua;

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
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xa.g f20297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f20298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l9.l f20299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f20300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f20301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f20302f;

    public b(xa.g gVar, l9.l lVar) {
        m9.t.e(gVar, "jClass");
        m9.t.e(lVar, "memberFilter");
        this.f20297a = gVar;
        this.f20298b = lVar;
        ua.a aVar = new ua.a(this);
        this.f20299c = aVar;
        kc.h hVarX = kc.k.x(z8.u.U(gVar.P()), aVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        java.util.Iterator __nativeProbeIteratorR846a = hVarX.iterator();
        while (__nativeProbeIteratorR846a.hasNext()) {
            Object obj = __nativeProbeIteratorR846a.next();
            gb.f name = ((xa.r) obj).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f20300d = linkedHashMap;
        kc.h hVarX2 = kc.k.x(z8.u.U(this.f20297a.F()), this.f20298b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        java.util.Iterator __nativeProbeIteratorR846b = hVarX2.iterator();
        while (__nativeProbeIteratorR846b.hasNext()) {
            Object obj2 = __nativeProbeIteratorR846b.next();
            linkedHashMap2.put(((xa.n) obj2).getName(), obj2);
        }
        this.f20301e = linkedHashMap2;
        Collection collectionM = this.f20297a.m();
        l9.l lVar2 = this.f20298b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectionM) {
            if (((Boolean) lVar2.m(obj3)).booleanValue()) {
                arrayList2.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(s9.g.e(z8.p0.e(z8.u.w(arrayList2, 10)), 16));
        for (Object obj4 : arrayList2) {
            linkedHashMap3.put(((xa.w) obj4).getName(), obj4);
        }
        this.f20302f = linkedHashMap3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(b bVar, xa.r rVar) {
        m9.t.e(rVar, "m");
        return ((Boolean) bVar.f20298b.m(rVar)).booleanValue() && !xa.p.c(rVar);
    }

    @Override // ua.c
    public Set a() {
        kc.h hVarX = kc.k.x(z8.u.U(this.f20297a.P()), this.f20299c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = hVarX.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((xa.r) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // ua.c
    public xa.n b(gb.f fVar) {
        m9.t.e(fVar, "name");
        return (xa.n) this.f20301e.get(fVar);
    }

    @Override // ua.c
    public xa.w c(gb.f fVar) {
        m9.t.e(fVar, "name");
        return (xa.w) this.f20302f.get(fVar);
    }

    @Override // ua.c
    public Collection d(gb.f fVar) {
        m9.t.e(fVar, "name");
        List list = (List) this.f20300d.get(fVar);
        return list != null ? list : z8.u.l();
    }

    @Override // ua.c
    public Set e() {
        return this.f20302f.keySet();
    }

    @Override // ua.c
    public Set f() {
        kc.h hVarX = kc.k.x(z8.u.U(this.f20297a.F()), this.f20298b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = hVarX.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((xa.n) it.next()).getName());
        }
        return linkedHashSet;
    }
}
