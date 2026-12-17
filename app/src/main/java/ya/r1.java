package ya;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f23847a;

    public r1(Map map) {
        m9.t.e(map, "map");
        this.f23847a = map;
    }

    public final r1 a() {
        Map map = this.f23847a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(z8.p0.e(map.size()));
        for (Object entryObject : map.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            linkedHashMap.put(entry.getKey(), i.c((i) entry.getValue(), null, null, false, true, 7, null));
        }
        return new r1(linkedHashMap);
    }

    public final Map b() {
        return this.f23847a;
    }
}
