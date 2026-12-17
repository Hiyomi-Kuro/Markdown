package za;

import ca.h1;
import wb.t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements wb.s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pb.d f24608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pb.d f24609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final pb.d f24610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ub.y f24611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t0 f24612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final wb.r f24613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x f24614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f24615i;

    public r(pb.d dVar, pb.d dVar2, pb.d dVar3, bb.m mVar, db.d dVar4, ub.y yVar, t0 t0Var, wb.r rVar, x xVar) {
        String string;
        m9.t.e(dVar, "className");
        m9.t.e(mVar, "packageProto");
        m9.t.e(dVar4, "nameResolver");
        m9.t.e(t0Var, "preReleaseInfo");
        m9.t.e(rVar, "abiStability");
        this.f24608b = dVar;
        this.f24609c = dVar2;
        this.f24610d = dVar3;
        this.f24611e = yVar;
        this.f24612f = t0Var;
        this.f24613g = rVar;
        this.f24614h = xVar;
        ib.i.f fVar = eb.a.f9719m;
        m9.t.d(fVar, "packageModuleName");
        Integer num = (Integer) db.f.a(mVar, fVar);
        this.f24615i = (num == null || (string = dVar4.getString(num.intValue())) == null) ? "main" : string;
    }

    @Override // ca.g1
    public h1 a() {
        h1 h1Var = h1.f7162a;
        m9.t.d(h1Var, "NO_SOURCE_FILE");
        return h1Var;
    }

    @Override // wb.s
    public String c() {
        return "Class '" + d().a().a() + '\'';
    }

    public final gb.b d() {
        gb.c cVarG = e().g();
        m9.t.d(cVarG, "getPackageFqName(...)");
        return new gb.b(cVarG, h());
    }

    public pb.d e() {
        return this.f24608b;
    }

    public pb.d f() {
        return this.f24609c;
    }

    public final x g() {
        return this.f24614h;
    }

    public final gb.f h() {
        String strF = e().f();
        m9.t.d(strF, "getInternalName(...)");
        gb.f fVarL = gb.f.l(lc.p.E0(strF, '/', null, 2, null));
        m9.t.d(fVarL, "identifier(...)");
        return fVarL;
    }

    public String toString() {
        return r.class.getSimpleName() + ": " + e();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private static pb.d __r808ClassId(x value, bb.m proto, db.d resolver, wb.r stability) {
        m9.t.e(value, "kotlinClass");
        m9.t.e(proto, "packageProto");
        m9.t.e(resolver, "nameResolver");
        m9.t.e(stability, "abiStability");
        pb.d classId = pb.d.b(value.i());
        m9.t.d(classId, "byClassId(...)");
        return classId;
    }

    private static pb.d __r808PackageName(x value) {
        String name = value.b().e();
        return name != null && name.length() > 0 ? pb.d.d(name) : null;
    }

    public r(x xVar, bb.m mVar, db.d dVar, ub.y yVar, boolean z10, wb.r rVar) {
        this(__r808ClassId(xVar, mVar, dVar, rVar), __r808PackageName(xVar), null,
                mVar, dVar, yVar, new t0(z10, null, 2, null), rVar, xVar);
    }
}
