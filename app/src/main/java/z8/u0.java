package z8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u0 extends t0 {
    public static List w(Map map) {
        m9.t.e(map, "<this>");
        if (map.size() == 0) {
            return w.l();
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return w.l();
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (!it.hasNext()) {
            return v.e(new y8.v(entry.getKey(), entry.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new y8.v(entry.getKey(), entry.getValue()));
        do {
            Map.Entry entry2 = (Map.Entry) it.next();
            arrayList.add(new y8.v(entry2.getKey(), entry2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }
}
