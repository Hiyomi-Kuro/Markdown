package c1;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Iterator, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final g f6964p;

    public i(f fVar) {
        u[] uVarArr = new u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            uVarArr[i10] = new y(this);
        }
        this.f6964p = new g(fVar, uVarArr);
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        return (Map.Entry) this.f6964p.next();
    }

    public final void d(Object obj, Object obj2) {
        this.f6964p.o(obj, obj2);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f6964p.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f6964p.remove();
    }
}
