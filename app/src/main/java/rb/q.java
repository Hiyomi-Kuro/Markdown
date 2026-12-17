package rb;

import ca.f1;
import ca.y0;
import java.util.Collection;
import java.util.List;
import m9.g0;
import m9.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f17385f = {p0.g(new g0(q.class, "functions", "getFunctions()Ljava/util/List;", 0)), p0.g(new g0(q.class, "properties", "getProperties()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ca.e f17386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f17387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final xb.i f17388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final xb.i f17389e;

    public q(xb.n nVar, ca.e eVar, boolean z10) {
        m9.t.e(nVar, "storageManager");
        m9.t.e(eVar, "containingClass");
        this.f17386b = eVar;
        this.f17387c = z10;
        eVar.k();
        ca.f fVar = ca.f.CLASS;
        this.f17388d = nVar.f(new o(this));
        this.f17389e = nVar.f(new p(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j(q qVar) {
        return z8.u.o(kb.h.g(qVar.f17386b), kb.h.h(qVar.f17386b));
    }

    private final List n() {
        return (List) xb.m.a(this.f17388d, this, f17385f[0]);
    }

    private final List o() {
        return (List) xb.m.a(this.f17389e, this, f17385f[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(q qVar) {
        return qVar.f17387c ? z8.u.p(kb.h.f(qVar.f17386b)) : z8.u.l();
    }

    @Override // rb.l, rb.k
    public Collection b(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        List listO = o();
        ic.j jVar = new ic.j();
        for (Object obj : listO) {
            if (m9.t.a(((y0) obj).getName(), fVar)) {
                jVar.add(obj);
            }
        }
        return jVar;
    }

    @Override // rb.l, rb.n
    public /* bridge */ /* synthetic */ ca.h e(gb.f fVar, ka.b bVar) {
        return (ca.h) (Object) k(fVar, bVar);
    }

    public Void k(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return null;
    }

    @Override // rb.l, rb.n
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public List f(d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        return z8.u.u0(n(), o());
    }

    @Override // rb.l, rb.k
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ic.j d(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        List listN = n();
        ic.j jVar = new ic.j();
        for (Object obj : listN) {
            if (m9.t.a(((f1) obj).getName(), fVar)) {
                jVar.add(obj);
            }
        }
        return jVar;
    }
}
