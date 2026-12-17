package y0;

import l9.p;
import m9.t;
import m9.v0;
import x0.m4;
import x0.y;
import x0.z3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f23341a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f23342b = new i();

    public final void a() {
        this.f23342b.a();
        this.f23341a.a();
    }

    public final void b(l9.a aVar, int i10, x0.b bVar) {
        i iVar = this.f23341a;
        d.o oVar = d.o.f23369c;
        iVar.j(oVar);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), aVar);
        iVarA.f23387c[iVarA.f23388d - iVarA.f23385a[iVarA.f23386b - 1].d()] = i10;
        i.b.b(iVarA, d.t.a(1), bVar);
        iVar.c(oVar);
        i iVar2 = this.f23342b;
        d.u uVar = d.u.f23374c;
        iVar2.j(uVar);
        i iVarA2 = i.b.a(iVar2);
        iVarA2.f23387c[iVarA2.f23388d - iVarA2.f23385a[iVarA2.f23386b - 1].d()] = i10;
        i.b.b(iVarA2, d.t.a(0), bVar);
        iVar2.c(uVar);
    }

    public final void c() {
        if (!this.f23342b.g()) {
            y.t("Cannot end node insertion, there are no pending operations that can be realized.");
        }
        this.f23342b.h(this.f23341a);
    }

    public final void d(x0.e eVar, m4 m4Var, z3 z3Var, f fVar) {
        if (!this.f23342b.f()) {
            y.t("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        this.f23341a.d(eVar, m4Var, z3Var, fVar);
    }

    public final boolean e() {
        return this.f23341a.f();
    }

    public final void f(Object obj, p pVar) {
        i iVar = this.f23341a;
        d.g0 g0Var = d.g0.f23358c;
        iVar.j(g0Var);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), obj);
        int iA = d.t.a(1);
        t.c(pVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        i.b.b(iVarA, iA, (p) v0.d(pVar, 2));
        iVar.c(g0Var);
    }
}
