package wb;

import ca.f1;
import ca.g1;
import java.util.Spliterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 extends fa.o0 implements b {
    private final bb.j T;
    private final db.d U;
    private final db.h V;
    private final db.j W;
    private final s X;

    public /* synthetic */ o0(ca.m mVar, f1 f1Var, da.h hVar, gb.f fVar, ca.b.a aVar, bb.j jVar, db.d dVar, db.h hVar2, db.j jVar2, s sVar, g1 g1Var, int i10, m9.k kVar) {
        this(mVar, f1Var, hVar, fVar, aVar, jVar, dVar, hVar2, jVar2, sVar, (i10 & Spliterator.IMMUTABLE) != 0 ? null : g1Var);
    }

    @Override // fa.o0, fa.s
    protected fa.s R0(ca.m mVar, ca.z zVar, ca.b.a aVar, gb.f fVar, da.h hVar, g1 g1Var) {
        gb.f fVar2;
        m9.t.e(mVar, "newOwner");
        m9.t.e(aVar, "kind");
        m9.t.e(hVar, "annotations");
        m9.t.e(g1Var, "source");
        f1 f1Var = (f1) zVar;
        if (fVar == null) {
            gb.f name = getName();
            m9.t.d(name, "getName(...)");
            fVar2 = name;
        } else {
            fVar2 = fVar;
        }
        o0 o0Var = new o0(mVar, f1Var, hVar, fVar2, aVar, J(), c0(), W(), w1(), f0(), g1Var);
        o0Var.e1(W0());
        return o0Var;
    }

    @Override // wb.t
    public db.h W() {
        return this.V;
    }

    @Override // wb.t
    public db.d c0() {
        return this.U;
    }

    @Override // wb.t
    public s f0() {
        return this.X;
    }

    @Override // wb.t
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public bb.j J() {
        return this.T;
    }

    public db.j w1() {
        return this.W;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(ca.m mVar, f1 f1Var, da.h hVar, gb.f fVar, ca.b.a aVar, bb.j jVar, db.d dVar, db.h hVar2, db.j jVar2, s sVar, g1 g1Var) {
        super(mVar, f1Var, hVar, fVar, aVar, g1Var == null ? g1.f7161a : g1Var);
        m9.t.e(mVar, "containingDeclaration");
        m9.t.e(hVar, "annotations");
        m9.t.e(fVar, "name");
        m9.t.e(aVar, "kind");
        m9.t.e(jVar, "proto");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(hVar2, "typeTable");
        m9.t.e(jVar2, "versionRequirementTable");
        this.T = jVar;
        this.U = dVar;
        this.V = hVar2;
        this.W = jVar2;
        this.X = sVar;
    }
}
