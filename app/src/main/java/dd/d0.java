package dd;

import m9.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f9489a = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f9490b = ad.k.d("kotlinx.serialization.json.JsonPrimitive", ad.d.i.f1006a, new ad.f[0], null, 8, null);

    private d0() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f9490b;
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c0 e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        h hVarH = q.d(hVar).h();
        if (hVarH instanceof c0) {
            return (c0) hVarH;
        }
        throw ed.z.e(-1, "Unexpected JSON element, expected JsonPrimitive, had " + p0.b(hVarH.getClass()), hVarH.toString());
    }


    @Override
    public void d(bd.j jVar, Object obj) {
        g(jVar, (c0) obj);
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void g(bd.j jVar, c0 c0Var) {
        m9.t.e(jVar, "encoder");
        m9.t.e(c0Var, "value");
        q.h(jVar);
        if (c0Var instanceof x) {
            jVar.m(y.f9517a, x.INSTANCE);
        } else {
            jVar.m(u.f9514a, (t) c0Var);
        }
    }
}
