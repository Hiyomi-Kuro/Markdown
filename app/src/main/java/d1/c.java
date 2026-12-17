package d1;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c implements Iterator, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Object f9044p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map f9045q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9046r;

    public c(Object obj, Map map) {
        this.f9044p = obj;
        this.f9045q = map;
    }

    private final void c() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f9046r < this.f9045q.size();
    }

    @Override // java.util.Iterator
    public Object next() {
        c();
        Object obj = this.f9044p;
        this.f9046r++;
        Object obj2 = this.f9045q.get(obj);
        if (obj2 != null) {
            this.f9044p = ((a) obj2).c();
            return obj;
        }
        throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
