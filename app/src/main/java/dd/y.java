package dd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class y implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f9517a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f9518b = ad.k.d("kotlinx.serialization.json.JsonNull", ad.l.b.f1024a, new ad.f[0], null, 8, null);

    private y() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f9518b;
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public x e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        q.g(hVar);
        if (hVar.u()) {
            throw new ed.v("Expected 'null' literal");
        }
        hVar.m();
        return x.INSTANCE;
    }


    @Override
    public void d(bd.j jVar, Object obj) {
        g(jVar, (x) obj);
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void g(bd.j jVar, x xVar) {
        m9.t.e(jVar, "encoder");
        m9.t.e(xVar, "value");
        q.h(jVar);
        jVar.e();
    }
}
