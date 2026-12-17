package y0;

import java.util.List;
import l9.l;
import l9.p;
import m9.t;
import m9.v0;
import x0.a0;
import x0.b4;
import x0.j4;
import x0.k3;
import x0.m4;
import x0.y1;
import x0.z;
import x0.z1;
import x0.z3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f23326a = new i();

    public final void A() {
        this.f23326a.i(d.z.f23379c);
    }

    public final void B(l9.a aVar) {
        i iVar = this.f23326a;
        d.a0 a0Var = d.a0.f23346c;
        iVar.j(a0Var);
        i.b.b(i.b.a(iVar), d.t.a(0), aVar);
        iVar.c(a0Var);
    }

    public final void C() {
        this.f23326a.i(d.b0.f23348c);
    }

    public final void D(k3 k3Var) {
        i iVar = this.f23326a;
        d.c0 c0Var = d.c0.f23350c;
        iVar.j(c0Var);
        i.b.b(i.b.a(iVar), d.t.a(0), k3Var);
        iVar.c(c0Var);
    }

    public final void E(int i10) {
        i iVar = this.f23326a;
        d.d0 d0Var = d.d0.f23352c;
        iVar.j(d0Var);
        i iVarA = i.b.a(iVar);
        iVarA.f23387c[iVarA.f23388d - iVarA.f23385a[iVarA.f23386b - 1].d()] = i10;
        iVar.c(d0Var);
    }

    public final void F(Object obj, x0.b bVar, int i10) {
        i iVar = this.f23326a;
        d.e0 e0Var = d.e0.f23354c;
        iVar.j(e0Var);
        i iVarA = i.b.a(iVar);
        i.b.c(iVarA, d.t.a(0), obj, d.t.a(1), bVar);
        iVarA.f23387c[iVarA.f23388d - iVarA.f23385a[iVarA.f23386b - 1].d()] = i10;
        iVar.c(e0Var);
    }

    public final void G(Object obj) {
        i iVar = this.f23326a;
        d.f0 f0Var = d.f0.f23356c;
        iVar.j(f0Var);
        i.b.b(i.b.a(iVar), d.t.a(0), obj);
        iVar.c(f0Var);
    }

    public final void H(Object obj, p pVar) {
        i iVar = this.f23326a;
        d.g0 g0Var = d.g0.f23358c;
        iVar.j(g0Var);
        i iVarA = i.b.a(iVar);
        int iA = d.t.a(0);
        int iA2 = d.t.a(1);
        t.c(pVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        i.b.c(iVarA, iA, obj, iA2, (p) v0.d(pVar, 2));
        iVar.c(g0Var);
    }

    public final void I(Object obj, int i10) {
        i iVar = this.f23326a;
        d.h0 h0Var = d.h0.f23360c;
        iVar.j(h0Var);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), obj);
        iVarA.f23387c[iVarA.f23388d - iVarA.f23385a[iVarA.f23386b - 1].d()] = i10;
        iVar.c(h0Var);
    }

    public final void J(int i10) {
        i iVar = this.f23326a;
        d.i0 i0Var = d.i0.f23362c;
        iVar.j(i0Var);
        i iVarA = i.b.a(iVar);
        iVarA.f23387c[iVarA.f23388d - iVarA.f23385a[iVarA.f23386b - 1].d()] = i10;
        iVar.c(i0Var);
    }

    public final void K(Object obj) {
        if (obj instanceof x0.j) {
            this.f23326a.i(d.j0.f23364c);
        }
    }

    public final void a() {
        this.f23326a.a();
    }

    public final void b(x0.e eVar, m4 m4Var, z3 z3Var, f fVar) {
        this.f23326a.d(eVar, m4Var, z3Var, fVar);
    }

    public final boolean c() {
        return this.f23326a.f();
    }

    public final boolean d() {
        return this.f23326a.g();
    }

    public final void e(int i10) {
        i iVar = this.f23326a;
        d.a aVar = d.a.f23345c;
        iVar.j(aVar);
        i iVarA = i.b.a(iVar);
        iVarA.f23387c[iVarA.f23388d - iVarA.f23385a[iVarA.f23386b - 1].d()] = i10;
        iVar.c(aVar);
    }

    public final void f(x0.b bVar, Object obj) {
        i iVar = this.f23326a;
        d.b bVar2 = d.b.f23347c;
        iVar.j(bVar2);
        i.b.c(i.b.a(iVar), d.t.a(0), bVar, d.t.a(1), obj);
        iVar.c(bVar2);
    }

    public final void g(List list, f1.j jVar) {
        if (list.isEmpty()) {
            return;
        }
        i iVar = this.f23326a;
        d.C0402d c0402d = d.C0402d.f23351c;
        iVar.j(c0402d);
        i.b.c(i.b.a(iVar), d.t.a(1), list, d.t.a(0), jVar);
        iVar.c(c0402d);
    }

    public final void h(y1 y1Var, a0 a0Var, z1 z1Var, z1 z1Var2) {
        i iVar = this.f23326a;
        d.e eVar = d.e.f23353c;
        iVar.j(eVar);
        i.b.d(i.b.a(iVar), d.t.a(0), y1Var, d.t.a(1), a0Var, d.t.a(3), z1Var2, d.t.a(2), z1Var);
        iVar.c(eVar);
    }

    public final void i() {
        this.f23326a.i(d.f.f23355c);
    }

    public final void j(f1.j jVar, x0.b bVar) {
        i iVar = this.f23326a;
        d.g gVar = d.g.f23357c;
        iVar.j(gVar);
        i.b.c(i.b.a(iVar), d.t.a(0), jVar, d.t.a(1), bVar);
        iVar.c(gVar);
    }

    public final void k(Object[] objArr) {
        if (objArr.length == 0) {
            return;
        }
        i iVar = this.f23326a;
        d.h hVar = d.h.f23359c;
        iVar.j(hVar);
        i.b.b(i.b.a(iVar), d.t.a(0), objArr);
        iVar.c(hVar);
    }

    public final void l(l lVar, z zVar) {
        i iVar = this.f23326a;
        d.i iVar2 = d.i.f23361c;
        iVar.j(iVar2);
        i.b.c(i.b.a(iVar), d.t.a(0), lVar, d.t.a(1), zVar);
        iVar.c(iVar2);
    }

    public final void m() {
        this.f23326a.i(d.j.f23363c);
    }

    public final void n() {
        this.f23326a.i(d.k.f23365c);
    }

    public final void o(k3 k3Var) {
        i iVar = this.f23326a;
        d.l lVar = d.l.f23366c;
        iVar.j(lVar);
        i.b.b(i.b.a(iVar), d.t.a(0), k3Var);
        iVar.c(lVar);
    }

    public final void p(x0.b bVar) {
        i iVar = this.f23326a;
        d.m mVar = d.m.f23367c;
        iVar.j(mVar);
        i.b.b(i.b.a(iVar), d.t.a(0), bVar);
        iVar.c(mVar);
    }

    public final void q() {
        this.f23326a.i(d.n.f23368c);
    }

    public final void r(a aVar, f1.j jVar) {
        if (aVar.d()) {
            i iVar = this.f23326a;
            d.c cVar = d.c.f23349c;
            iVar.j(cVar);
            i.b.c(i.b.a(iVar), d.t.a(0), aVar, d.t.a(1), jVar);
            iVar.c(cVar);
        }
    }

    public final void s(x0.b bVar, j4 j4Var) {
        i iVar = this.f23326a;
        d.p pVar = d.p.f23370c;
        iVar.j(pVar);
        i.b.c(i.b.a(iVar), d.t.a(0), bVar, d.t.a(1), j4Var);
        iVar.c(pVar);
    }

    public final void t(x0.b bVar, j4 j4Var, c cVar) {
        i iVar = this.f23326a;
        d.q qVar = d.q.f23371c;
        iVar.j(qVar);
        i.b.e(i.b.a(iVar), d.t.a(0), bVar, d.t.a(1), j4Var, d.t.a(2), cVar);
        iVar.c(qVar);
    }

    public final void u(int i10) {
        i iVar = this.f23326a;
        d.r rVar = d.r.f23372c;
        iVar.j(rVar);
        i iVarA = i.b.a(iVar);
        iVarA.f23387c[iVarA.f23388d - iVarA.f23385a[iVarA.f23386b - 1].d()] = i10;
        iVar.c(rVar);
    }

    public final void v(int i10, int i11, int i12) {
        i iVar = this.f23326a;
        d.s sVar = d.s.f23373c;
        iVar.j(sVar);
        i iVarA = i.b.a(iVar);
        int iD = iVarA.f23388d - iVarA.f23385a[iVarA.f23386b - 1].d();
        int[] iArr = iVarA.f23387c;
        iArr[iD + 1] = i10;
        iArr[iD] = i11;
        iArr[iD + 2] = i12;
        iVar.c(sVar);
    }

    public final void w(b4 b4Var) {
        i iVar = this.f23326a;
        d.v vVar = d.v.f23375c;
        iVar.j(vVar);
        i.b.b(i.b.a(iVar), d.t.a(0), b4Var);
        iVar.c(vVar);
    }

    public final void x(k3 k3Var) {
        i iVar = this.f23326a;
        d.w wVar = d.w.f23376c;
        iVar.j(wVar);
        i.b.b(i.b.a(iVar), d.t.a(0), k3Var);
        iVar.c(wVar);
    }

    public final void y() {
        this.f23326a.i(d.x.f23377c);
    }

    public final void z(int i10, int i11) {
        i iVar = this.f23326a;
        d.y yVar = d.y.f23378c;
        iVar.j(yVar);
        i iVarA = i.b.a(iVar);
        int iD = iVarA.f23388d - iVarA.f23385a[iVarA.f23386b - 1].d();
        int[] iArr = iVarA.f23387c;
        iArr[iD] = i10;
        iArr[iD + 1] = i11;
        iVar.c(yVar);
    }
}
