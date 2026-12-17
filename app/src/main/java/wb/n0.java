package wb;

import ca.g1;
import ca.y0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 extends fa.k0 implements b {
    private final bb.o R;
    private final db.d S;
    private final db.h T;
    private final db.j U;
    private final s V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(ca.m mVar, y0 y0Var, da.h hVar, ca.e0 e0Var, ca.u uVar, boolean z10, gb.f fVar, ca.b.a aVar, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, bb.o oVar, db.d dVar, db.h hVar2, db.j jVar, s sVar) {
        super(mVar, y0Var, hVar, e0Var, uVar, z10, fVar, aVar, g1.f7161a, z11, z12, z15, false, z13, z14);
        m9.t.e(mVar, "containingDeclaration");
        m9.t.e(hVar, "annotations");
        m9.t.e(e0Var, "modality");
        m9.t.e(uVar, "visibility");
        m9.t.e(fVar, "name");
        m9.t.e(aVar, "kind");
        m9.t.e(oVar, "proto");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(hVar2, "typeTable");
        m9.t.e(jVar, "versionRequirementTable");
        this.R = oVar;
        this.S = dVar;
        this.T = hVar2;
        this.U = jVar;
        this.V = sVar;
    }

    @Override // fa.k0, ca.d0
    public boolean D() {
        Boolean boolD = db.b.G.d(J().H0());
        m9.t.d(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // fa.k0
    protected fa.k0 V0(ca.m mVar, ca.e0 e0Var, ca.u uVar, y0 y0Var, ca.b.a aVar, gb.f fVar, g1 g1Var) {
        m9.t.e(mVar, "newOwner");
        m9.t.e(e0Var, "newModality");
        m9.t.e(uVar, "newVisibility");
        m9.t.e(aVar, "kind");
        m9.t.e(fVar, "newName");
        m9.t.e(g1Var, "source");
        return new n0(mVar, y0Var, getAnnotations(), e0Var, uVar, l0(), fVar, aVar, w0(), F(), D(), Q(), O(), J(), c0(), W(), m1(), f0());
    }

    @Override // wb.t
    public db.h W() {
        return this.T;
    }

    @Override // wb.t
    public db.d c0() {
        return this.S;
    }

    @Override // wb.t
    public s f0() {
        return this.V;
    }

    @Override // wb.t
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public bb.o J() {
        return this.R;
    }

    public db.j m1() {
        return this.U;
    }
}
