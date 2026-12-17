package cd;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 extends o0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ad.f f7295c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(yc.b bVar, yc.b bVar2) {
        super(bVar, bVar2, null);
        m9.t.e(bVar, "kSerializer");
        m9.t.e(bVar2, "vSerializer");
        this.f7295c = new h0(bVar.a(), bVar2.a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected LinkedHashMap A(Map map) {
        m9.t.e(map, "<this>");
        LinkedHashMap linkedHashMap = map instanceof LinkedHashMap ? (LinkedHashMap) map : null;
        return linkedHashMap == null ? new LinkedHashMap(map) : linkedHashMap;
    }

    @Override
    public Object p(Object value) {
        return A((Map) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected Map B(LinkedHashMap linkedHashMap) {
        m9.t.e(linkedHashMap, "<this>");
        return linkedHashMap;
    }

    @Override
    public Object q(Object value) {
        return B((LinkedHashMap) value);
    }

    @Override // cd.o0, yc.b, yc.j, yc.a
    public ad.f a() {
        return this.f7295c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public LinkedHashMap f() {
        return new LinkedHashMap();
    }

    protected int w(LinkedHashMap linkedHashMap) {
        m9.t.e(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

public int g(Object value) {
        return w((LinkedHashMap) value);
    }

    protected void x(LinkedHashMap linkedHashMap, int i10) {
        m9.t.e(linkedHashMap, "<this>");
    }

public void h(Object value, int size) {
        x((LinkedHashMap) value, size);
    }

    protected Iterator y(Map map) {
        m9.t.e(map, "<this>");
        return map.entrySet().iterator();
    }

public Iterator i(Object value) {
        return y((Map) value);
    }

    protected int z(Map map) {
        m9.t.e(map, "<this>");
        return map.size();
    }

public int j(Object value) {
        return z((Map) value);
    }
}
