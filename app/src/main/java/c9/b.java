package c9;

import l9.l;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements i.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final l f7114p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i.c f7115q;

    public b(i.c cVar, l lVar) {
        t.e(cVar, "baseKey");
        t.e(lVar, "safeCast");
        this.f7114p = lVar;
        this.f7115q = cVar instanceof b ? ((b) cVar).f7115q : cVar;
    }

    public final boolean a(i.c cVar) {
        t.e(cVar, "key");
        return cVar == this || this.f7115q == cVar;
    }

    public final i.b b(i.b bVar) {
        t.e(bVar, "element");
        return (i.b) this.f7114p.m(bVar);
    }
}
