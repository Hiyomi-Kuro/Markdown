package c1;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends z8.b implements a1.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final d f6969p;

    public r(d dVar) {
        this.f6969p = dVar;
    }

    @Override // z8.b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f6969p.containsValue(obj);
    }

    @Override // z8.b
    public int h() {
        return this.f6969p.size();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new s(this.f6969p.t());
    }
}
