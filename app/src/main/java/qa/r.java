package qa;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f16987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f16988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f16989c;

    static {
        r rVar = new r();
        f16987a = rVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f16988b = linkedHashMap;
        gb.i iVar = gb.i.f10951a;
        rVar.c(iVar.m(), rVar.a("java.util.ArrayList", "java.util.LinkedList"));
        rVar.c(iVar.o(), rVar.a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        rVar.c(iVar.n(), rVar.a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        gb.b.a aVar = gb.b.f10911d;
        rVar.c(aVar.c(new gb.c("java.util.function.Function")), rVar.a("java.util.function.UnaryOperator"));
        rVar.c(aVar.c(new gb.c("java.util.function.BiFunction")), rVar.a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : (java.util.Set<Map.Entry>) linkedHashMap.entrySet()) {
            arrayList.add(y8.c0.a(((gb.b) entry.getKey()).a(), ((gb.b) entry.getValue()).a()));
        }
        f16989c = z8.p0.r(arrayList);
    }

    private r() {
    }

    private final List a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(gb.b.f10911d.c(new gb.c(str)));
        }
        return arrayList;
    }

    private final void c(gb.b bVar, List list) {
        Map map = f16988b;
        for (Object obj : list) {
            map.put(obj, bVar);
        }
    }

    public final gb.c b(gb.c cVar) {
        m9.t.e(cVar, "classFqName");
        return (gb.c) f16989c.get(cVar);
    }
}
