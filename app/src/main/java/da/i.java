package da;

import java.util.Iterator;
import java.util.List;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f9351p;

    public i(List list) {
        t.e(list, "annotations");
        this.f9351p = list;
    }

    @Override // da.h
    public /* bridge */ c b(gb.c cVar) {
        return h.b.a(this, cVar);
    }

    @Override // da.h
    public /* bridge */ boolean i(gb.c cVar) {
        return h.b.b(this, cVar);
    }

    @Override // da.h
    public boolean isEmpty() {
        return this.f9351p.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f9351p.iterator();
    }

    public String toString() {
        return this.f9351p.toString();
    }
}
