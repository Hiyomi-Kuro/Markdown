package cd;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yc.b f7329a;

    public /* synthetic */ p(yc.b bVar, m9.k kVar) {
        this(bVar);
    }

    @Override // yc.b, yc.j, yc.a
    public abstract ad.f a();

    @Override // yc.j
    public void d(bd.j jVar, Object obj) {
        m9.t.e(jVar, "encoder");
        int iJ = j(obj);
        ad.f fVarA = a();
        bd.f fVarP = jVar.p(fVarA, iJ);
        Iterator itI = i(obj);
        for (int i10 = 0; i10 < iJ; i10++) {
            fVarP.D(a(), i10, this.f7329a, itI.next());
        }
        fVarP.a(fVarA);
    }

    @Override // cd.a
    protected final void l(bd.d dVar, Object obj, int i10, int i11) {
        m9.t.e(dVar, "decoder");
        if (i11 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            m(dVar, i10 + i12, obj, false);
        }
    }

    @Override // cd.a
    protected void m(bd.d dVar, int i10, Object obj, boolean z10) {
        m9.t.e(dVar, "decoder");
        s(obj, i10, bd.c.c(dVar, a(), i10, this.f7329a, null, 8, null));
    }

    protected abstract void s(Object obj, int i10, Object obj2);

    private p(yc.b bVar) {
        super(null);
        this.f7329a = bVar;
    }
}
