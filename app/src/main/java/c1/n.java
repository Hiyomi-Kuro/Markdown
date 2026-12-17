package c1;

import c.j0;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends z8.k implements a1.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f6967q;

    public n(d dVar) {
        this.f6967q = dVar;
    }

    @Override // z8.b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return m((Map.Entry) obj);
        }
        return false;
    }

    @Override // z8.b
    public int h() {
        return this.f6967q.size();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new o(this.f6967q.t());
    }

    public boolean m(Map.Entry entry) {
        if (!j0.a(entry)) {
            return false;
        }
        Object obj = this.f6967q.get(entry.getKey());
        if (obj != null) {
            return m9.t.a(obj, entry.getValue());
        }
        return entry.getValue() == null && this.f6967q.containsKey(entry.getKey());
    }
}
