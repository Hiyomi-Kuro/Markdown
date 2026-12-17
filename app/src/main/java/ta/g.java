package ta;

import java.util.Iterator;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements da.h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final k f19515p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final xa.d f19516q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f19517r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final xb.h f19518s;

    public g(k kVar, xa.d dVar, boolean z10) {
        t.e(kVar, "c");
        t.e(dVar, "annotationOwner");
        this.f19515p = kVar;
        this.f19516q = dVar;
        this.f19517r = z10;
        this.f19518s = kVar.a().u().a(new f(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final da.c h(g gVar, xa.a aVar) {
        t.e(aVar, "annotation");
        return ra.d.f17308a.e(aVar, gVar.f19515p, gVar.f19517r);
    }

    @Override // da.h
    public da.c b(gb.c cVar) {
        da.c cVar2;
        t.e(cVar, "fqName");
        xa.a aVarB = this.f19516q.b(cVar);
        return (aVarB == null || (cVar2 = (da.c) this.f19518s.m(aVarB)) == null) ? ra.d.f17308a.a(cVar, this.f19516q, this.f19515p) : cVar2;
    }

    @Override // da.h
    public /* bridge */ boolean i(gb.c cVar) {
        return da.h.b.b(this, cVar);
    }

    @Override // da.h
    public boolean isEmpty() {
        return this.f19516q.getAnnotations().isEmpty() && !this.f19516q.n();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return kc.k.z(kc.k.K(kc.k.H(u.U(this.f19516q.getAnnotations()), this.f19518s), ra.d.f17308a.a(z9.o.a.f24482y, this.f19516q, this.f19515p))).iterator();
    }

    public /* synthetic */ g(k kVar, xa.d dVar, boolean z10, int i10, m9.k kVar2) {
        this(kVar, dVar, (i10 & 4) != 0 ? false : z10);
    }
}
