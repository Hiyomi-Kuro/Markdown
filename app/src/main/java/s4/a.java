package s4;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Set a(Set set) {
        t.e(set, "set");
        Set setUnmodifiableSet = Collections.unmodifiableSet(u.N0(set));
        t.d(setUnmodifiableSet, "unmodifiableSet(set.toSet())");
        return setUnmodifiableSet;
    }

    public static final Map b(Map map) {
        t.e(map, "map");
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        t.d(mapUnmodifiableMap, "unmodifiableMap(map)");
        return mapUnmodifiableMap;
    }
}
