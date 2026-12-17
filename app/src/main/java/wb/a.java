package wb;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class a implements da.h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f22371q = {m9.p0.g(new m9.g0(a.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final xb.i f22372p;

    public a(xb.n nVar, l9.a aVar) {
        m9.t.e(nVar, "storageManager");
        m9.t.e(aVar, "compute");
        this.f22372p = nVar.f(aVar);
    }

    private final List e() {
        return (List) xb.m.a(this.f22372p, this, f22371q[0]);
    }

    @Override // da.h
    public /* bridge */ da.c b(gb.c cVar) {
        return da.h.b.a(this, cVar);
    }

    @Override // da.h
    public /* bridge */ boolean i(gb.c cVar) {
        return da.h.b.b(this, cVar);
    }

    @Override // da.h
    public boolean isEmpty() {
        return e().isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return e().iterator();
    }
}
