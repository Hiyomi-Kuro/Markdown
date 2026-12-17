package bd;

import cd.q0;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements j, f {
    @Override // bd.j
    public abstract void A(int i10);

    @Override // bd.j
    public abstract void B(long j10);

    @Override // bd.f
    public final void C(ad.f fVar, int i10, short s10) {
        t.e(fVar, "descriptor");
        if (F(fVar, i10)) {
            i(s10);
        }
    }

    @Override // bd.f
    public void D(ad.f fVar, int i10, yc.j jVar, Object obj) {
        t.e(fVar, "descriptor");
        t.e(jVar, "serializer");
        if (F(fVar, i10)) {
            m(jVar, obj);
        }
    }

    @Override // bd.j
    public abstract void E(String str);

    public boolean F(ad.f fVar, int i10) {
        t.e(fVar, "descriptor");
        return true;
    }

    public /* synthetic */ void G(yc.j jVar, Object obj) {
        i.c(this, jVar, obj);
    }

    @Override // bd.f
    public void a(ad.f fVar) {
        t.e(fVar, "descriptor");
    }

    @Override // bd.j
    public f c(ad.f fVar) {
        t.e(fVar, "descriptor");
        return this;
    }

    @Override // bd.f
    public final void f(ad.f fVar, int i10, byte b10) {
        t.e(fVar, "descriptor");
        if (F(fVar, i10)) {
            k(b10);
        }
    }

    @Override // bd.f
    public final void g(ad.f fVar, int i10, float f10) {
        t.e(fVar, "descriptor");
        if (F(fVar, i10)) {
            o(f10);
        }
    }

    @Override // bd.j
    public abstract void h(double d10);

    @Override // bd.j
    public abstract void i(short s10);

    @Override // bd.f
    public final void j(ad.f fVar, int i10, char c10) {
        t.e(fVar, "descriptor");
        if (F(fVar, i10)) {
            r(c10);
        }
    }

    @Override // bd.j
    public abstract void k(byte b10);

    @Override // bd.j
    public abstract void l(boolean z10);

    @Override // bd.j
    public /* synthetic */ void m(yc.j jVar, Object obj) {
        i.d(this, jVar, obj);
    }

    @Override // bd.f
    public final j n(ad.f fVar, int i10) {
        t.e(fVar, "descriptor");
        return F(fVar, i10) ? x(fVar.t(i10)) : q0.f7331a;
    }

    @Override // bd.j
    public abstract void o(float f10);

    @Override // bd.j
    public /* synthetic */ f p(ad.f fVar, int i10) {
        return i.a(this, fVar, i10);
    }

    @Override // bd.f
    public final void q(ad.f fVar, int i10, boolean z10) {
        t.e(fVar, "descriptor");
        if (F(fVar, i10)) {
            l(z10);
        }
    }

    @Override // bd.j
    public abstract void r(char c10);

    @Override // bd.j
    public /* synthetic */ void s() {
        i.b(this);
    }

    @Override // bd.f
    public /* synthetic */ boolean t(ad.f fVar, int i10) {
        return e.a(this, fVar, i10);
    }

    @Override // bd.f
    public final void u(ad.f fVar, int i10, String str) {
        t.e(fVar, "descriptor");
        t.e(str, "value");
        if (F(fVar, i10)) {
            E(str);
        }
    }

    @Override // bd.f
    public final void v(ad.f fVar, int i10, int i11) {
        t.e(fVar, "descriptor");
        if (F(fVar, i10)) {
            A(i11);
        }
    }

    @Override // bd.f
    public final void w(ad.f fVar, int i10, double d10) {
        t.e(fVar, "descriptor");
        if (F(fVar, i10)) {
            h(d10);
        }
    }

    @Override // bd.j
    public j x(ad.f fVar) {
        t.e(fVar, "descriptor");
        return this;
    }

    @Override // bd.f
    public void y(ad.f fVar, int i10, yc.j jVar, Object obj) {
        t.e(fVar, "descriptor");
        t.e(jVar, "serializer");
        if (F(fVar, i10)) {
            G(jVar, obj);
        }
    }

    @Override // bd.f
    public final void z(ad.f fVar, int i10, long j10) {
        t.e(fVar, "descriptor");
        if (F(fVar, i10)) {
            B(j10);
        }
    }
}
