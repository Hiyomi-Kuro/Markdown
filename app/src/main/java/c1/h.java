package c1;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final f f6963p;

    public h(f fVar) {
        this.f6963p = fVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f6963p.clear();
    }

    @Override // z8.j
    public int e() {
        return this.f6963p.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new i(this.f6963p);
    }

    @Override // c1.a
    public boolean j(Map.Entry entry) {
        Object obj = this.f6963p.get(entry.getKey());
        if (obj != null) {
            return m9.t.a(obj, entry.getValue());
        }
        return entry.getValue() == null && this.f6963p.containsKey(entry.getKey());
    }

    @Override // c1.a
    public boolean p(Map.Entry entry) {
        return this.f6963p.remove(entry.getKey(), entry.getValue());
    }


    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public boolean add(Map.Entry entry) {
        throw new UnsupportedOperationException();
    }
}
