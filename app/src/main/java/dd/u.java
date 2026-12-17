package dd;

import lc.i0;
import m9.p0;
import y8.h0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class u implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f9514a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f9515b = ad.k.b("kotlinx.serialization.json.JsonLiteral", ad.d.i.f1006a);

    private u() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f9515b;
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public t e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        h hVarH = q.d(hVar).h();
        if (hVarH instanceof t) {
            return (t) hVarH;
        }
        throw ed.z.e(-1, "Unexpected JSON element, expected JsonLiteral, had " + p0.b(hVarH.getClass()), hVarH.toString());
    }


    @Override
    public void d(bd.j jVar, Object obj) {
        g(jVar, (t) obj);
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void g(bd.j jVar, t tVar) {
        m9.t.e(jVar, "encoder");
        m9.t.e(tVar, "value");
        q.h(jVar);
        if (tVar.j()) {
            jVar.E(tVar.e());
            return;
        }
        if (tVar.h() != null) {
            jVar.x(tVar.h()).E(tVar.e());
            return;
        }
        Long lV = lc.p.v(tVar.e());
        if (lV != null) {
            jVar.B(lV.longValue());
            return;
        }
        h0 h0VarH = i0.h(tVar.e());
        if (h0VarH != null) {
            jVar.x(zc.a.D(h0.f23702q).a()).B(h0VarH.m());
            return;
        }
        Double dR = lc.p.r(tVar.e());
        if (dR != null) {
            jVar.h(dR.doubleValue());
            return;
        }
        Boolean boolM0 = lc.p.M0(tVar.e());
        if (boolM0 != null) {
            jVar.l(boolM0.booleanValue());
        } else {
            jVar.E(tVar.e());
        }
    }
}
