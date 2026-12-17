package androidx.work;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import k6.h;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends h {
    @Override // k6.h
    public b b(List list) {
        b.a aVar = new b.a();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            map.putAll(((b) it.next()).h());
        }
        aVar.d(map);
        return aVar.a();
    }
}
