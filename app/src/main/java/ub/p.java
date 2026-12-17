package ub;

import java.util.List;
import kotlin.text.Typography;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f20524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final db.d f20525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ca.m f20526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final db.h f20527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final db.j f20528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final db.a f20529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final wb.s f20530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x0 f20531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l0 f20532i;

    public p(n nVar, db.d dVar, ca.m mVar, db.h hVar, db.j jVar, db.a aVar, wb.s sVar, x0 x0Var, List list) {
        String strC;
        m9.t.e(nVar, "components");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(mVar, "containingDeclaration");
        m9.t.e(hVar, "typeTable");
        m9.t.e(jVar, "versionRequirementTable");
        m9.t.e(aVar, "metadataVersion");
        m9.t.e(list, "typeParameters");
        this.f20524a = nVar;
        this.f20525b = dVar;
        this.f20526c = mVar;
        this.f20527d = hVar;
        this.f20528e = jVar;
        this.f20529f = aVar;
        this.f20530g = sVar;
        this.f20531h = new x0(this, x0Var, list, "Deserializer for \"" + mVar.getName() + Typography.quote, (sVar == null || (strC = sVar.c()) == null) ? "[container not found]" : strC);
        this.f20532i = new l0(this);
    }

    public static /* synthetic */ p b(p pVar, ca.m mVar, List list, db.d dVar, db.h hVar, db.j jVar, db.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            dVar = pVar.f20525b;
        }
        db.d dVar2 = dVar;
        if ((i10 & 8) != 0) {
            hVar = pVar.f20527d;
        }
        db.h hVar2 = hVar;
        if ((i10 & 16) != 0) {
            jVar = pVar.f20528e;
        }
        db.j jVar2 = jVar;
        if ((i10 & 32) != 0) {
            aVar = pVar.f20529f;
        }
        return pVar.a(mVar, list, dVar2, hVar2, jVar2, aVar);
    }

    public final p a(ca.m mVar, List list, db.d dVar, db.h hVar, db.j jVar, db.a aVar) {
        m9.t.e(mVar, "descriptor");
        m9.t.e(list, "typeParameterProtos");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(hVar, "typeTable");
        m9.t.e(jVar, "versionRequirementTable");
        m9.t.e(aVar, "metadataVersion");
        return new p(this.f20524a, dVar, mVar, hVar, db.k.b(aVar) ? jVar : this.f20528e, aVar, this.f20530g, this.f20531h, list);
    }

    public final n c() {
        return this.f20524a;
    }

    public final wb.s d() {
        return this.f20530g;
    }

    public final ca.m e() {
        return this.f20526c;
    }

    public final l0 f() {
        return this.f20532i;
    }

    public final db.d g() {
        return this.f20525b;
    }

    public final xb.n h() {
        return this.f20524a.u();
    }

    public final x0 i() {
        return this.f20531h;
    }

    public final db.h j() {
        return this.f20527d;
    }

    public final db.j k() {
        return this.f20528e;
    }
}
