package s5;

import java.util.Map;
import m9.k;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    /* JADX WARN: Multi-variable type inference failed */
    public b() {
        this(null, 1, null);
    }

    @Override // s5.a
    public Object a(a.c cVar) {
        t.e(cVar, "key");
        return b().get(cVar);
    }

    public final void c(a.c cVar, Object obj) {
        t.e(cVar, "key");
        b().put(cVar, obj);
    }

    public b(Map map) {
        t.e(map, "initialExtras");
        b().putAll(map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(a aVar) {
        this(aVar.b());
        t.e(aVar, "initialExtras");
    }

    public /* synthetic */ b(a aVar, int i10, k kVar) {
        this((i10 & 1) != 0 ? a.b.f18182c : aVar);
    }
}
