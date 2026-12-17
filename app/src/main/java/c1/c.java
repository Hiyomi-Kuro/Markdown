package c1;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c extends b implements Map.Entry, n9.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final i f6943r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Object f6944s;

    public c(i iVar, Object obj, Object obj2) {
        super(obj, obj2);
        this.f6943r = iVar;
        this.f6944s = obj2;
    }

    public void a(Object obj) {
        this.f6944s = obj;
    }

    @Override // c1.b, java.util.Map.Entry
    public Object getValue() {
        return this.f6944s;
    }

    @Override // c1.b, java.util.Map.Entry
    public Object setValue(Object obj) {
        Object value = getValue();
        a(obj);
        this.f6943r.d(getKey(), obj);
        return value;
    }
}
