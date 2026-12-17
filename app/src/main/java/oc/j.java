package oc;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class j {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    public static final Object a(c9.i iVar, l9.p pVar) {
        c1 c1VarA;
        c9.i iVarE;
        Thread threadCurrentThread = Thread.currentThread();
        c9.f fVar = (c9.f) iVar.c(c9.f.f7118d);
        if (fVar == null) {
            c1VarA = o2.f15010a.b();
            iVarE = e0.e(j1.f14988p, iVar.y(c1VarA));
        } else {
            c1 c1Var = fVar instanceof c1 ? (c1) fVar : null;
            if (c1Var == null) {
                c1VarA = o2.f15010a.a();
            } else {
                c1 c1Var2 = c1Var.p0() ? c1Var : null;
                if (c1Var2 == null) {
                    c1VarA = o2.f15010a.a();
                } else {
                    c1VarA = c1Var2;
                }
            }
            iVarE = e0.e(j1.f14988p, iVar);
        }
        g gVar = new g(iVarE, threadCurrentThread, c1VarA);
        gVar.g1(l0.DEFAULT, gVar, pVar);
        return gVar.h1();
    }

    public static /* synthetic */ Object b(c9.i iVar, l9.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = c9.j.f7120p;
        }
        return i.e(iVar, pVar);
    }
}
