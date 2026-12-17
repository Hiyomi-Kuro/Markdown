package ed;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f9882a = r.a(16);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
    }

    public final Object a(ad.f fVar, a aVar) {
        m9.t.e(fVar, "descriptor");
        m9.t.e(aVar, "key");
        Map map = (Map) this.f9882a.get(fVar);
        Object obj = map != null ? map.get(aVar) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public final Object b(ad.f fVar, a aVar, l9.a aVar2) {
        m9.t.e(fVar, "descriptor");
        m9.t.e(aVar, "key");
        m9.t.e(aVar2, "defaultValue");
        Object objA = a(fVar, aVar);
        if (objA != null) {
            return objA;
        }
        Object objB = aVar2.b();
        c(fVar, aVar, objB);
        return objB;
    }

    public final void c(ad.f fVar, a aVar, Object obj) {
        m9.t.e(fVar, "descriptor");
        m9.t.e(aVar, "key");
        m9.t.e(obj, "value");
        Map map = this.f9882a;
        Object objA = map.get(fVar);
        if (objA == null) {
            objA = r.a(2);
            map.put(fVar, objA);
        }
        ((Map) objA).put(aVar, obj);
    }
}
