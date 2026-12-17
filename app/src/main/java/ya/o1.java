package ya;

import yb.i2;
import yb.k2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class o1 extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final da.a f23831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ta.k f23833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final qa.c f23834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f23835e;

    public o1(da.a aVar, boolean z10, ta.k kVar, qa.c cVar, boolean z11) {
        m9.t.e(kVar, "containerContext");
        m9.t.e(cVar, "containerApplicabilityType");
        this.f23831a = aVar;
        this.f23832b = z10;
        this.f23833c = kVar;
        this.f23834d = cVar;
        this.f23835e = z11;
    }

    @Override // ya.e
    public gb.d A(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        ca.e eVarF = i2.f((yb.r0) iVar);
        if (eVarF != null) {
            return kb.i.m(eVarF);
        }
        return null;
    }

    @Override // ya.e
    public boolean D() {
        return this.f23835e;
    }

    @Override // ya.e
    public boolean F(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        return z9.i.f0((yb.r0) iVar);
    }

    @Override // ya.e
    public boolean G() {
        return this.f23832b;
    }

    @Override // ya.e
    public boolean H(cc.i iVar, cc.i iVar2) {
        m9.t.e(iVar, "<this>");
        m9.t.e(iVar2, "other");
        return this.f23833c.a().k().b((yb.r0) iVar, (yb.r0) iVar2);
    }

    @Override // ya.e
    public boolean I(cc.q qVar) {
        m9.t.e(qVar, "<this>");
        return qVar instanceof ua.b1;
    }

    @Override // ya.e
    public boolean J(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        return ((yb.r0) iVar).W0() instanceof k;
    }


    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public boolean o(da.c cVar, cc.i iVar) {
        m9.t.e(cVar, "<this>");
        if ((cVar instanceof sa.g) && ((sa.g) cVar).j()) {
            return true;
        }
        if ((cVar instanceof ua.j) && !x() && (((ua.j) cVar).l() || t() == qa.c.TYPE_PARAMETER_BOUNDS)) {
            return true;
        }
        return iVar != null && z9.i.r0((yb.r0) iVar) && p().p(cVar) && !this.f23833c.a().q().c();
    }

    @Override // ya.e
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public qa.d p() {
        return this.f23833c.a().a();
    }

    @Override // ya.e
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public yb.r0 y(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        return k2.a((yb.r0) iVar);
    }

    @Override // ya.e
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public cc.v E() {
        return zb.__NativeAlias_s_c65d8a.f24666a;
    }

    @Override // ya.e
    public Iterable q(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        return ((yb.r0) iVar).getAnnotations();
    }

    @Override // ya.e
    public Iterable s() {
        da.h annotations;
        da.a aVar = this.f23831a;
        return (aVar == null || (annotations = aVar.getAnnotations()) == null) ? z8.u.l() : annotations;
    }

    @Override // ya.e
    public qa.c t() {
        return this.f23834d;
    }

    @Override // ya.e
    public qa.f0 u() {
        return this.f23833c.b();
    }

    @Override // ya.e
    public boolean v() {
        da.a aVar = this.f23831a;
        return (aVar instanceof ca.s1) && ((ca.s1) aVar).m0() != null;
    }

    @Override // ya.e
    protected m w(m mVar, qa.w wVar) {
        m mVarB;
        if (mVar != null && (mVarB = m.b(mVar, l.NOT_NULL, false, 2, null)) != null) {
            return mVarB;
        }
        if (wVar != null) {
            return wVar.d();
        }
        return null;
    }

    @Override // ya.e
    public boolean x() {
        return this.f23833c.a().q().d();
    }

    public /* synthetic */ o1(da.a aVar, boolean z10, ta.k kVar, qa.c cVar, boolean z11, int i10, m9.k kVar2) {
        this(aVar, z10, kVar, cVar, (i10 & 16) != 0 ? false : z11);
    }


    @Override
    public boolean o(Object value, cc.i other) {
        return o((da.c) value, other);
    }
}
