package ac;

import ca.a1;
import ca.b1;
import ca.e0;
import ca.g1;
import ca.o;
import ca.t;
import ca.w;
import ca.y0;
import ca.z0;
import fa.k0;
import java.util.Collection;
import java.util.List;
import yb.f2;
import yb.r0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements y0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final /* synthetic */ k0 f922p;

    public f() {
        l lVar = l.f983a;
        k0 k0VarU0 = k0.U0(lVar.h(), da.h.f9348e.b(), e0.OPEN, t.f7189e, true, gb.f.o(b.ERROR_PROPERTY.f()), ca.b.a.DECLARATION, g1.f7161a, false, false, false, false, false, false);
        k0VarU0.h1(lVar.k(), u.l(), null, null, u.l());
        this.f922p = k0VarU0;
    }

    @Override // ca.y0
    public List A() {
        List listA = this.f922p.A();
        m9.t.d(listA, "getAccessors(...)");
        return listA;
    }

    @Override // ca.b
    public ca.b B(ca.m mVar, e0 e0Var, ca.u uVar, ca.b.a aVar, boolean z10) {
        y0 y0VarT0 = this.f922p.B(mVar, e0Var, uVar, aVar, z10);
        m9.t.d(y0VarT0, "copy(...)");
        return y0VarT0;
    }

    @Override // ca.d0
    public boolean D() {
        return this.f922p.D();
    }

    @Override // ca.b
    public void D0(Collection collection) {
        m9.t.e(collection, "overriddenDescriptors");
        this.f922p.D0(collection);
    }

    @Override // ca.t1
    public boolean F() {
        return this.f922p.F();
    }

    @Override // ca.d0
    public boolean K0() {
        return this.f922p.K0();
    }

    @Override // ca.a
    public boolean L() {
        return this.f922p.L();
    }

    @Override // ca.d0
    public boolean O() {
        return this.f922p.O();
    }

    @Override // ca.u1
    public boolean Q() {
        return this.f922p.Q();
    }

    @Override // ca.a
    public Object T(ca.a.InterfaceC0120a interfaceC0120a) {
        return this.f922p.T(interfaceC0120a);
    }

    @Override // ca.m
    public y0 a() {
        y0 y0VarA = this.f922p.a();
        m9.t.d(y0VarA, "getOriginal(...)");
        return y0VarA;
    }

    @Override // ca.t1
    public mb.g a0() {
        return this.f922p.a0();
    }

    @Override // ca.n, ca.m
    public ca.m b() {
        ca.m mVarB = this.f922p.b();
        m9.t.d(mVarB, "getContainingDeclaration(...)");
        return mVarB;
    }

    @Override // ca.i1
    public y0 c(f2 f2Var) {
        m9.t.e(f2Var, "substitutor");
        return this.f922p.c(f2Var);
    }

    @Override // ca.y0
    public z0 d() {
        return this.f922p.d();
    }

    @Override // ca.y0, ca.b, ca.a
    public Collection f() {
        Collection collectionF = this.f922p.f();
        m9.t.d(collectionF, "getOverriddenDescriptors(...)");
        return collectionF;
    }

    @Override // ca.a
    public r0 g() {
        return this.f922p.g();
    }

    @Override // da.a
    public da.h getAnnotations() {
        da.h annotations = this.f922p.getAnnotations();
        m9.t.d(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // ca.j0
    public gb.f getName() {
        gb.f name = this.f922p.getName();
        m9.t.d(name, "getName(...)");
        return name;
    }

    @Override // ca.r1
    public r0 getType() {
        r0 type = this.f922p.getType();
        m9.t.d(type, "getType(...)");
        return type;
    }

    @Override // ca.a
    public List getTypeParameters() {
        List typeParameters = this.f922p.getTypeParameters();
        m9.t.d(typeParameters, "getTypeParameters(...)");
        return typeParameters;
    }

    @Override // ca.q
    public ca.u h() {
        ca.u uVarH = this.f922p.h();
        m9.t.d(uVarH, "getVisibility(...)");
        return uVarH;
    }

    @Override // ca.a
    public b1 i0() {
        return this.f922p.i0();
    }

    @Override // ca.y0
    public a1 j() {
        return this.f922p.j();
    }

    @Override // ca.b
    public ca.b.a k() {
        ca.b.a aVarK = this.f922p.k();
        m9.t.d(aVarK, "getKind(...)");
        return aVarK;
    }

    @Override // ca.a
    public List l() {
        List listL = this.f922p.l();
        m9.t.d(listL, "getValueParameters(...)");
        return listL;
    }

    @Override // ca.t1
    public boolean l0() {
        return this.f922p.l0();
    }

    @Override // ca.p
    public g1 n() {
        g1 g1VarN = this.f922p.n();
        m9.t.d(g1VarN, "getSource(...)");
        return g1VarN;
    }

    @Override // ca.a
    public b1 n0() {
        return this.f922p.n0();
    }

    @Override // ca.y0
    public w p0() {
        return this.f922p.p0();
    }

    @Override // ca.d0
    public e0 q() {
        e0 e0VarQ = this.f922p.q();
        m9.t.d(e0VarQ, "getModality(...)");
        return e0VarQ;
    }

    @Override // ca.m
    public Object s0(o oVar, Object obj) {
        return this.f922p.s0(oVar, obj);
    }

    @Override // ca.y0
    public w t0() {
        return this.f922p.t0();
    }

    @Override // ca.a
    public List v0() {
        List listV0 = this.f922p.v0();
        m9.t.d(listV0, "getContextReceiverParameters(...)");
        return listV0;
    }

    @Override // ca.t1
    public boolean w0() {
        return this.f922p.w0();
    }
}
