package ya;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class g implements da.h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final gb.c f23773p;

    public g(gb.c cVar) {
        m9.t.e(cVar, "fqNameToMatch");
        this.f23773p = cVar;
    }

    @Override // da.h
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public f b(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        if (m9.t.a(cVar, this.f23773p)) {
            return f.f23766a;
        }
        return null;
    }

    @Override // da.h
    public /* bridge */ boolean i(gb.c cVar) {
        return da.h.b.b(this, cVar);
    }

    @Override // da.h
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return z8.u.l().iterator();
    }
}
