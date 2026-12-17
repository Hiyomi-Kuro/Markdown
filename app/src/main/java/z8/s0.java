package z8;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s0 extends r0 {
    public static Map i() {
        i0 i0Var = i0.f24332p;
        m9.t.c(i0Var, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return i0Var;
    }

    public static Object j(Map map, Object obj) {
        m9.t.e(map, "<this>");
        return q0.a(map, obj);
    }

    public static HashMap k(y8.v... vVarArr) {
        m9.t.e(vVarArr, "pairs");
        HashMap map = new HashMap(r0.e(vVarArr.length));
        q(map, vVarArr);
        return map;
    }

    public static Map l(y8.v... vVarArr) {
        m9.t.e(vVarArr, "pairs");
        return vVarArr.length > 0 ? u(vVarArr, new LinkedHashMap(r0.e(vVarArr.length))) : i();
    }

    public static Map m(y8.v... vVarArr) {
        m9.t.e(vVarArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(r0.e(vVarArr.length));
        q(linkedHashMap, vVarArr);
        return linkedHashMap;
    }

    public static final Map n(Map map) {
        m9.t.e(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : r0.g(map);
        }
        return i();
    }

    public static Map o(Map map, Map map2) {
        m9.t.e(map, "<this>");
        m9.t.e(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final void p(Map map, Iterable iterable) {
        m9.t.e(map, "<this>");
        m9.t.e(iterable, "pairs");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            y8.v vVar = (y8.v) it.next();
            map.put(vVar.a(), vVar.b());
        }
    }

    public static final void q(Map map, y8.v[] vVarArr) {
        m9.t.e(map, "<this>");
        m9.t.e(vVarArr, "pairs");
        for (y8.v vVar : vVarArr) {
            map.put(vVar.a(), vVar.b());
        }
    }

    public static Map r(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return n(s(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return i();
        }
        if (size != 1) {
            return s(iterable, new LinkedHashMap(r0.e(collection.size())));
        }
        return r0.f((y8.v) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    public static final Map s(Iterable iterable, Map map) {
        m9.t.e(iterable, "<this>");
        m9.t.e(map, "destination");
        p(map, iterable);
        return map;
    }

    public static Map t(Map map) {
        m9.t.e(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? v(map) : r0.g(map);
        }
        return i();
    }

    public static final Map u(y8.v[] vVarArr, Map map) {
        m9.t.e(vVarArr, "<this>");
        m9.t.e(map, "destination");
        q(map, vVarArr);
        return map;
    }

    public static Map v(Map map) {
        m9.t.e(map, "<this>");
        return new LinkedHashMap(map);
    }
}
