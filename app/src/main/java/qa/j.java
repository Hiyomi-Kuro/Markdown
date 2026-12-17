package qa;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f16913a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f16914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f16915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f16916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f16917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set f16918f;

    static {
        gb.d dVar = z9.o.a.f24470s;
        y8.v vVarA = y8.c0.a(k.d(dVar, "name"), z9.o.f24420m);
        y8.v vVarA2 = y8.c0.a(k.d(dVar, "ordinal"), gb.f.l("ordinal"));
        y8.v vVarA3 = y8.c0.a(k.c(z9.o.a.X, "size"), gb.f.l("size"));
        gb.c cVar = z9.o.a.f24437b0;
        Map mapL = z8.p0.l(vVarA, vVarA2, vVarA3, y8.c0.a(k.c(cVar, "size"), gb.f.l("size")), y8.c0.a(k.d(z9.o.a.f24446g, "length"), gb.f.l("length")), y8.c0.a(k.c(cVar, "keys"), gb.f.l("keySet")), y8.c0.a(k.c(cVar, "values"), gb.f.l("values")), y8.c0.a(k.c(cVar, "entries"), gb.f.l("entrySet")), y8.c0.a(k.c(z9.o.a.P0, "size"), gb.f.l("length")), y8.c0.a(k.c(z9.o.a.Q0, "size"), gb.f.l("length")), y8.c0.a(k.c(z9.o.a.R0, "size"), gb.f.l("length")));
        f16914b = mapL;
        Set<Map.Entry> setEntrySet = mapL.entrySet();
        ArrayList<y8.v> arrayList = new ArrayList(z8.u.w(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new y8.v(((gb.c) entry.getKey()).f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (y8.v vVar : arrayList) {
            gb.f fVar = (gb.f) vVar.d();
            Object arrayList2 = linkedHashMap.get(fVar);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(fVar, arrayList2);
            }
            ((List) arrayList2).add((gb.f) vVar.c());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(z8.p0.e(linkedHashMap.size()));
        for (Map.Entry entry2 : (Set<Map.Entry>) linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), z8.u.W((Iterable) entry2.getValue()));
        }
        f16915c = linkedHashMap2;
        Map map = f16914b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : (Set<Map.Entry>) map.entrySet()) {
            gb.b bVarN = ba.c.f6289a.n(((gb.c) entry3.getKey()).d().i());
            m9.t.b(bVarN);
            linkedHashSet.add(bVarN.a().b((gb.f) entry3.getValue()));
        }
        f16916d = linkedHashSet;
        Set setKeySet = f16914b.keySet();
        f16917e = setKeySet;
        Set set = setKeySet;
        ArrayList arrayList3 = new ArrayList(z8.u.w(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList3.add(((gb.c) it.next()).f());
        }
        f16918f = z8.u.N0(arrayList3);
    }

    private j() {
    }

    public final Map a() {
        return f16914b;
    }

    public final List b(gb.f fVar) {
        m9.t.e(fVar, "name1");
        List list = (List) f16915c.get(fVar);
        return list == null ? z8.u.l() : list;
    }

    public final Set c() {
        return f16917e;
    }

    public final Set d() {
        return f16918f;
    }
}
