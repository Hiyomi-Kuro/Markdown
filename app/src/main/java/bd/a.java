package bd;

import m9.p0;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements h, d {
    @Override // bd.d
    public final String A(ad.f fVar, int i10) {
        t.e(fVar, "descriptor");
        return n();
    }

    @Override // bd.h
    public abstract byte B();

    @Override // bd.d
    public h C(ad.f fVar, int i10) {
        t.e(fVar, "descriptor");
        return o(fVar.t(i10));
    }

    @Override // bd.h
    public abstract short D();

    @Override // bd.h
    public float E() {
        Object objI = I();
        t.c(objI, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objI).floatValue();
    }

    @Override // bd.d
    public final byte F(ad.f fVar, int i10) {
        t.e(fVar, "descriptor");
        return B();
    }

    @Override // bd.h
    public double G() {
        Object objI = I();
        t.c(objI, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objI).doubleValue();
    }

    public Object H(yc.a aVar, Object obj) {
        t.e(aVar, "deserializer");
        return q(aVar);
    }

    public Object I() {
        throw new yc.i(p0.b(getClass()) + " can't retrieve untyped values");
    }

    @Override // bd.d
    public void a(ad.f fVar) {
        t.e(fVar, "descriptor");
    }

    @Override // bd.h
    public d c(ad.f fVar) {
        t.e(fVar, "descriptor");
        return this;
    }

    @Override // bd.h
    public boolean e() {
        Object objI = I();
        t.c(objI, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objI).booleanValue();
    }

    @Override // bd.d
    public final double f(ad.f fVar, int i10) {
        t.e(fVar, "descriptor");
        return G();
    }

    @Override // bd.h
    public char g() {
        Object objI = I();
        t.c(objI, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objI).charValue();
    }

    @Override // bd.d
    public final char i(ad.f fVar, int i10) {
        t.e(fVar, "descriptor");
        return g();
    }

    @Override // bd.h
    public abstract int j();

    @Override // bd.d
    public Object k(ad.f fVar, int i10, yc.a aVar, Object obj) {
        t.e(fVar, "descriptor");
        t.e(aVar, "deserializer");
        return H(aVar, obj);
    }

    @Override // bd.d
    public final long l(ad.f fVar, int i10) {
        t.e(fVar, "descriptor");
        return s();
    }

    @Override // bd.h
    public Void m() {
        return null;
    }

    @Override // bd.h
    public String n() {
        Object objI = I();
        t.c(objI, "null cannot be cast to non-null type kotlin.String");
        return (String) objI;
    }

    @Override // bd.h
    public h o(ad.f fVar) {
        t.e(fVar, "descriptor");
        return this;
    }

    @Override // bd.d
    public final boolean p(ad.f fVar, int i10) {
        t.e(fVar, "descriptor");
        return e();
    }

    @Override // bd.h
    public /* synthetic */ Object q(yc.a aVar) {
        return g.a(this, aVar);
    }

    @Override // bd.h
    public abstract long s();

    @Override // bd.d
    public final Object t(ad.f fVar, int i10, yc.a aVar, Object obj) {
        t.e(fVar, "descriptor");
        t.e(aVar, "deserializer");
        return (aVar.a().o() || u()) ? H(aVar, obj) : m();
    }

    @Override // bd.h
    public boolean u() {
        return true;
    }

    @Override // bd.d
    public /* synthetic */ int v(ad.f fVar) {
        return c.a(this, fVar);
    }

    @Override // bd.d
    public /* synthetic */ boolean w() {
        return c.b(this);
    }

    @Override // bd.d
    public final int x(ad.f fVar, int i10) {
        t.e(fVar, "descriptor");
        return j();
    }

    @Override // bd.d
    public final float y(ad.f fVar, int i10) {
        t.e(fVar, "descriptor");
        return E();
    }

    @Override // bd.d
    public final short z(ad.f fVar, int i10) {
        t.e(fVar, "descriptor");
        return D();
    }
}
