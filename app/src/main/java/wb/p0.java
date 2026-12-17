package wb;

import ca.g1;
import ca.k1;
import ca.p1;
import java.util.List;
import yb.c1;
import yb.e2;
import yb.f2;
import yb.m2;
import yb.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class p0 extends fa.g implements t {
    private final db.d A;
    private final db.h B;
    private final db.j C;
    private final s D;
    private c1 E;
    private c1 F;
    private List G;
    private c1 H;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final bb.s f22422z;

    private static g1 validatedSource(xb.n nVar, ca.m mVar, da.h hVar, gb.f fVar, ca.u uVar, bb.s sVar, db.d dVar, db.h hVar2, db.j jVar) {
        m9.t.e(nVar, "storageManager");
        m9.t.e(mVar, "containingDeclaration");
        m9.t.e(hVar, "annotations");
        m9.t.e(fVar, "name");
        m9.t.e(uVar, "visibility");
        m9.t.e(sVar, "proto");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(hVar2, "typeTable");
        m9.t.e(jVar, "versionRequirementTable");
        g1 source = g1.f7161a;
        m9.t.d(source, "NO_SOURCE");
        return source;
    }

    public p0(xb.n nVar, ca.m mVar, da.h hVar, gb.f fVar, ca.u uVar, bb.s sVar, db.d dVar, db.h hVar2, db.j jVar, s sVar2) {
        super(nVar, mVar, hVar, fVar, validatedSource(nVar, mVar, hVar, fVar, uVar, sVar, dVar, hVar2, jVar), uVar);
        this.f22422z = sVar;
        this.A = dVar;
        this.B = hVar2;
        this.C = jVar;
        this.D = sVar2;
    }

    @Override // wb.t
    public db.h W() {
        return this.B;
    }

    @Override // fa.g
    protected List X0() {
        List list = this.G;
        if (list != null) {
            return list;
        }
        m9.t.r("typeConstructorParameters");
        return null;
    }

    @Override // ca.k1
    public c1 Z() {
        c1 c1Var = this.F;
        if (c1Var != null) {
            return c1Var;
        }
        m9.t.r("expandedType");
        return null;
    }

    @Override // wb.t
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public bb.s J() {
        return this.f22422z;
    }

    public db.j b1() {
        return this.C;
    }

    @Override // wb.t
    public db.d c0() {
        return this.A;
    }

    public final void c1(List list, c1 c1Var, c1 c1Var2) {
        m9.t.e(list, "declaredTypeParameters");
        m9.t.e(c1Var, "underlyingType");
        m9.t.e(c1Var2, "expandedType");
        Y0(list);
        this.E = c1Var;
        this.F = c1Var2;
        this.G = p1.g(this);
        this.H = S0();
    }

    @Override // ca.i1
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public k1 c(f2 f2Var) {
        m9.t.e(f2Var, "substitutor");
        if (f2Var.l()) {
            return this;
        }
        xb.n nVarK0 = k0();
        ca.m mVarB = b();
        m9.t.d(mVarB, "getContainingDeclaration(...)");
        da.h annotations = getAnnotations();
        m9.t.d(annotations, "<get-annotations>(...)");
        gb.f name = getName();
        m9.t.d(name, "getName(...)");
        p0 p0Var = new p0(nVarK0, mVarB, annotations, name, h(), J(), c0(), W(), b1(), f0());
        List listZ = z();
        c1 c1VarJ0 = j0();
        m2 m2Var = m2.INVARIANT;
        yb.r0 r0VarO = f2Var.o(c1VarJ0, m2Var);
        m9.t.d(r0VarO, "safeSubstitute(...)");
        c1 c1VarA = e2.a(r0VarO);
        yb.r0 r0VarO2 = f2Var.o(Z(), m2Var);
        m9.t.d(r0VarO2, "safeSubstitute(...)");
        p0Var.c1(listZ, c1VarA, e2.a(r0VarO2));
        return p0Var;
    }

    @Override // wb.t
    public s f0() {
        return this.D;
    }

    @Override // ca.k1
    public c1 j0() {
        c1 c1Var = this.E;
        if (c1Var != null) {
            return c1Var;
        }
        m9.t.r("underlyingType");
        return null;
    }

    @Override // ca.k1
    public ca.e v() {
        if (v0.a(Z())) {
            return null;
        }
        ca.h hVarD = Z().T0().d();
        if (hVarD instanceof ca.e) {
            return (ca.e) hVarD;
        }
        return null;
    }

    @Override // ca.h
    public c1 w() {
        c1 c1Var = this.H;
        if (c1Var != null) {
            return c1Var;
        }
        m9.t.r("defaultTypeImpl");
        return null;
    }

    @Override // ca.d0, source-only Javac shim
    public ca.e0 q() {
        throw new AbstractMethodError();
    }
}
