package z4;

import java.util.Collections;
import java.util.Map;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f24305a;

    public g(Map map) {
        this.f24305a = map;
    }

    @Override // z4.d
    public Map a() {
        return Collections.unmodifiableMap(this.f24305a);
    }

    public Object b(d.a aVar) {
        return this.f24305a.get(aVar);
    }

    public final Object c(d.a aVar) {
        return this.f24305a.remove(aVar);
    }

    public final Object d(d.a aVar, Object obj) {
        Object objB = b(aVar);
        if (obj == null) {
            c(aVar);
            return objB;
        }
        this.f24305a.put(aVar, obj);
        return objB;
    }

    public boolean equals(Object obj) {
        return (obj instanceof g) && t.a(this.f24305a, ((g) obj).f24305a);
    }

    public int hashCode() {
        return this.f24305a.hashCode();
    }

    public String toString() {
        return this.f24305a.toString();
    }
}
