package fd;

import androidx.appcompat.app.g0;
import java.util.List;
import java.util.Map;
import l9.l;
import m9.p0;
import m9.t;
import m9.v0;
import yc.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f10609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f10610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f10611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f10612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f10613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f10614f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Map map, Map map2, Map map3, Map map4, Map map5, boolean z10) {
        super(null);
        t.e(map, "class2ContextualFactory");
        t.e(map2, "polyBase2Serializers");
        t.e(map3, "polyBase2DefaultSerializerProvider");
        t.e(map4, "polyBase2NamedSerializers");
        t.e(map5, "polyBase2DefaultDeserializerProvider");
        this.f10609a = map;
        this.f10610b = map2;
        this.f10611c = map3;
        this.f10612d = map4;
        this.f10613e = map5;
        this.f10614f = z10;
    }

    @Override // fd.b
    public yc.b a(t9.c cVar, List list) {
        t.e(cVar, "kClass");
        t.e(list, "typeArgumentsSerializers");
        g0.a(this.f10609a.get(cVar));
        return null;
    }

    @Override // fd.b
    public yc.a c(t9.c cVar, String str) {
        t.e(cVar, "baseClass");
        Map map = (Map) this.f10612d.get(cVar);
        yc.b bVar = map != null ? (yc.b) map.get(str) : null;
        if (!(bVar instanceof yc.b)) {
            bVar = null;
        }
        if (bVar != null) {
            return bVar;
        }
        Object obj = this.f10613e.get(cVar);
        l lVar = v0.i(obj, 1) ? (l) obj : null;
        if (lVar != null) {
            return (yc.a) lVar.m(str);
        }
        return null;
    }

    @Override // fd.b
    public j d(t9.c cVar, Object obj) {
        t.e(cVar, "baseClass");
        t.e(obj, "value");
        if (!cVar.d(obj)) {
            return null;
        }
        Map map = (Map) this.f10610b.get(cVar);
        yc.b bVar = map != null ? (yc.b) map.get(p0.b(obj.getClass())) : null;
        yc.b bVar2 = bVar instanceof j ? bVar : null;
        if (bVar2 != null) {
            return bVar2;
        }
        Object obj2 = this.f10611c.get(cVar);
        l lVar = v0.i(obj2, 1) ? (l) obj2 : null;
        if (lVar != null) {
            return (j) lVar.m(obj);
        }
        return null;
    }
}
