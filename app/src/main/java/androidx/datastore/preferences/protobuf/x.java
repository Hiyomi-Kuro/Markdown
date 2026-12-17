package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class x implements Iterator {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Iterator f4200p;

    public x(Iterator it) {
        this.f4200p = it;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        Map.Entry entry = (Map.Entry) this.f4200p.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4200p.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f4200p.remove();
    }
}
