package wb;

import ca.g1;
import java.util.Spliterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends fa.i implements b {
    private final bb.e U;
    private final db.d V;
    private final db.h W;
    private final db.j X;
    private final s Y;

    public /* synthetic */ c(ca.e eVar, ca.l lVar, da.h hVar, boolean z10, ca.b.a aVar, bb.e eVar2, db.d dVar, db.h hVar2, db.j jVar, s sVar, g1 g1Var, int i10, m9.k kVar) {
        this(eVar, lVar, hVar, z10, aVar, eVar2, dVar, hVar2, jVar, sVar, (i10 & Spliterator.IMMUTABLE) != 0 ? null : g1Var);
    }

    public db.j A1() {
        return this.X;
    }

    @Override // fa.s, ca.d0
    public boolean D() {
        return false;
    }

    @Override // fa.s, ca.z
    public boolean R() {
        return false;
    }

    @Override // wb.t
    public db.h W() {
        return this.W;
    }

    @Override // wb.t
    public db.d c0() {
        return this.V;
    }

    @Override // wb.t
    public s f0() {
        return this.Y;
    }

    @Override // fa.s, ca.z
    public boolean m() {
        return false;
    }

    @Override // fa.s, ca.z
    public boolean x() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */

    /* JADX INFO: renamed from: y1, reason: merged with bridge method [inline-methods] */
    public wb.c R0(ca.m mVar, ca.z zVar, ca.b.a aVar, gb.f fVar, da.h hVar, g1 g1Var) {
        m9.t.e(mVar, "newOwner");
        m9.t.e(aVar, "kind");
        m9.t.e(hVar, "annotations");
        m9.t.e(g1Var, "source");
        wb.c cVar = new wb.c((ca.e) mVar, (ca.l) zVar, hVar, this.T, aVar, J(), c0(), W(), A1(), f0(), g1Var);
        cVar.e1(W0());
        return cVar;
    }

    @Override // wb.t
    /* JADX INFO: renamed from: z1, reason: merged with bridge method [inline-methods] */
    public bb.e J() {
        return this.U;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ca.e eVar, ca.l lVar, da.h hVar, boolean z10, ca.b.a aVar, bb.e eVar2, db.d dVar, db.h hVar2, db.j jVar, s sVar, g1 g1Var) {
        super(eVar, lVar, hVar, z10, aVar, g1Var == null ? g1.f7161a : g1Var);
        m9.t.e(eVar, "containingDeclaration");
        m9.t.e(hVar, "annotations");
        m9.t.e(aVar, "kind");
        m9.t.e(eVar2, "proto");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(hVar2, "typeTable");
        m9.t.e(jVar, "versionRequirementTable");
        this.U = eVar2;
        this.V = dVar;
        this.W = hVar2;
        this.X = jVar;
        this.Y = sVar;
    }
}
