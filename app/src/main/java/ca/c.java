package ca;

import java.util.List;
import yb.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class c implements l1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final l1 f7131p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m f7132q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f7133r;

    public c(l1 l1Var, m mVar, int i10) {
        m9.t.e(l1Var, "originalDescriptor");
        m9.t.e(mVar, "declarationDescriptor");
        this.f7131p = l1Var;
        this.f7132q = mVar;
        this.f7133r = i10;
    }

    @Override // ca.l1
    public boolean K() {
        return this.f7131p.K();
    }

    @Override // ca.n, ca.m
    public m b() {
        return this.f7132q;
    }

    @Override // da.a
    public da.h getAnnotations() {
        return this.f7131p.getAnnotations();
    }

    @Override // ca.l1
    public int getIndex() {
        return this.f7133r + this.f7131p.getIndex();
    }

    @Override // ca.j0
    public gb.f getName() {
        gb.f name = this.f7131p.getName();
        m9.t.d(name, "getName(...)");
        return name;
    }

    @Override // ca.l1
    public List getUpperBounds() {
        List upperBounds = this.f7131p.getUpperBounds();
        m9.t.d(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // ca.l1
    public xb.n k0() {
        xb.n nVarK0 = this.f7131p.k0();
        m9.t.d(nVarK0, "getStorageManager(...)");
        return nVarK0;
    }

    @Override // ca.p
    public g1 n() {
        g1 g1VarN = this.f7131p.n();
        m9.t.d(g1VarN, "getSource(...)");
        return g1VarN;
    }

    @Override // ca.l1, ca.h
    public yb.u1 o() {
        yb.u1 u1VarO = this.f7131p.o();
        m9.t.d(u1VarO, "getTypeConstructor(...)");
        return u1VarO;
    }

    @Override // ca.l1
    public boolean q0() {
        return true;
    }

    @Override // ca.m
    public Object s0(o oVar, Object obj) {
        return this.f7131p.s0(oVar, obj);
    }

    @Override // ca.l1
    public m2 t() {
        m2 m2VarT = this.f7131p.t();
        m9.t.d(m2VarT, "getVariance(...)");
        return m2VarT;
    }

    public String toString() {
        return this.f7131p + "[inner-copy]";
    }

    @Override // ca.h
    public yb.c1 w() {
        yb.c1 c1VarW = this.f7131p.w();
        m9.t.d(c1VarW, "getDefaultType(...)");
        return c1VarW;
    }

    @Override // ca.m
    public l1 a() {
        l1 l1VarA = this.f7131p.a();
        m9.t.d(l1VarA, "getOriginal(...)");
        return l1VarA;
    }
}
