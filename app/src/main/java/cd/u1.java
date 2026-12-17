package cd;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u1 implements bd.h, bd.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f7359b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7360c;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object J(u1 u1Var, yc.a aVar, Object obj) {
        return (aVar.a().o() || u1Var.u()) ? u1Var.L(aVar, obj) : u1Var.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object K(u1 u1Var, yc.a aVar, Object obj) {
        return u1Var.L(aVar, obj);
    }

    private final Object b0(Object obj, l9.a aVar) {
        a0(obj);
        Object objB = aVar.b();
        if (!this.f7360c) {
            Z();
        }
        this.f7360c = false;
        return objB;
    }

    @Override // bd.d
    public final String A(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return V(X(fVar, i10));
    }

    @Override // bd.h
    public final byte B() {
        return N(Z());
    }

    @Override // bd.d
    public final bd.h C(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return R(X(fVar, i10), fVar.t(i10));
    }

    @Override // bd.h
    public final short D() {
        return U(Z());
    }

    @Override // bd.h
    public final float E() {
        return Q(Z());
    }

    @Override // bd.d
    public final byte F(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return N(X(fVar, i10));
    }

    @Override // bd.h
    public final double G() {
        return P(Z());
    }

    protected Object L(yc.a aVar, Object obj) {
        m9.t.e(aVar, "deserializer");
        return q(aVar);
    }

    protected abstract boolean M(Object obj);

    protected abstract byte N(Object obj);

    protected abstract char O(Object obj);

    protected abstract double P(Object obj);

    protected abstract float Q(Object obj);

    protected bd.h R(Object obj, ad.f fVar) {
        m9.t.e(fVar, "inlineDescriptor");
        a0(obj);
        return this;
    }

    protected abstract int S(Object obj);

    protected abstract long T(Object obj);

    protected abstract short U(Object obj);

    protected abstract String V(Object obj);

    protected final Object W() {
        return z8.u.o0(this.f7359b);
    }

    protected abstract Object X(ad.f fVar, int i10);

    public final ArrayList Y() {
        return this.f7359b;
    }

    protected final Object Z() {
        ArrayList arrayList = this.f7359b;
        Object objRemove = arrayList.remove(z8.u.n(arrayList));
        this.f7360c = true;
        return objRemove;
    }

    protected final void a0(Object obj) {
        this.f7359b.add(obj);
    }

    @Override // bd.h
    public final boolean e() {
        return M(Z());
    }

    @Override // bd.d
    public final double f(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return P(X(fVar, i10));
    }

    @Override // bd.h
    public final char g() {
        return O(Z());
    }

    @Override // bd.d
    public final char i(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return O(X(fVar, i10));
    }

    @Override // bd.h
    public final int j() {
        return S(Z());
    }

    @Override // bd.d
    public final Object k(ad.f fVar, int i10, final yc.a aVar, final Object obj) {
        m9.t.e(fVar, "descriptor");
        m9.t.e(aVar, "deserializer");
        return b0(X(fVar, i10), new l9.a() { // from class: cd.s1
            @Override // l9.a
            public final Object b() {
                return u1.K(u1.this, aVar, obj);
            }
        });
    }

    @Override // bd.d
    public final long l(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return T(X(fVar, i10));
    }

    @Override // bd.h
    public final Void m() {
        return null;
    }

    @Override // bd.h
    public final String n() {
        return V(Z());
    }

    @Override // bd.h
    public bd.h o(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        return R(Z(), fVar);
    }

    @Override // bd.d
    public final boolean p(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return M(X(fVar, i10));
    }

    @Override // bd.h
    public abstract /* synthetic */ Object q(yc.a aVar);

    @Override // bd.h
    public final long s() {
        return T(Z());
    }

    @Override // bd.d
    public final Object t(ad.f fVar, int i10, final yc.a aVar, final Object obj) {
        m9.t.e(fVar, "descriptor");
        m9.t.e(aVar, "deserializer");
        return b0(X(fVar, i10), new l9.a() { // from class: cd.t1
            @Override // l9.a
            public final Object b() {
                return u1.J(u1.this, aVar, obj);
            }
        });
    }

    @Override // bd.d
    public /* synthetic */ int v(ad.f fVar) {
        return bd.c.a(this, fVar);
    }

    @Override // bd.d
    public /* synthetic */ boolean w() {
        return bd.c.b(this);
    }

    @Override // bd.d
    public final int x(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return S(X(fVar, i10));
    }

    @Override // bd.d
    public final float y(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return Q(X(fVar, i10));
    }

    @Override // bd.d
    public final short z(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return U(X(fVar, i10));
    }
}
