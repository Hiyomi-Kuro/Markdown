package oc;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class k {
    public static final q0 a(j0 j0Var, c9.i iVar, l0 l0Var, l9.p pVar) {
        c9.i iVarE = e0.e(j0Var, iVar);
        r0 z1Var = l0Var.g() ? new z1(iVarE, pVar) : new r0(iVarE, true);
        z1Var.g1(l0Var, z1Var, pVar);
        return z1Var;
    }

    public static /* synthetic */ q0 b(j0 j0Var, c9.i iVar, l0 l0Var, l9.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = c9.j.f7120p;
        }
        if ((i10 & 2) != 0) {
            l0Var = l0.DEFAULT;
        }
        return i.a(j0Var, iVar, l0Var, pVar);
    }

    public static final q1 c(j0 j0Var, c9.i iVar, l0 l0Var, l9.p pVar) {
        c9.i iVarE = e0.e(j0Var, iVar);
        j2 a2Var = l0Var.g() ? new a2(iVarE, pVar) : new j2(iVarE, true);
        a2Var.g1(l0Var, a2Var, pVar);
        return a2Var;
    }

    public static /* synthetic */ q1 d(j0 j0Var, c9.i iVar, l0 l0Var, l9.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = c9.j.f7120p;
        }
        if ((i10 & 2) != 0) {
            l0Var = l0.DEFAULT;
        }
        return i.c(j0Var, iVar, l0Var, pVar);
    }

    public static final Object e(c9.i iVar, l9.p pVar, c9.e eVar) throws Throwable {
        Object objH1;
        c9.i context = eVar.getContext();
        c9.i iVarD = e0.d(context, iVar);
        u1.i(iVarD);
        if (iVarD == context) {
            tc.b0 b0Var = new tc.b0(iVarD, eVar);
            objH1 = uc.b.b(b0Var, b0Var, pVar);
        } else {
            c9.f.b bVar = c9.f.f7118d;
            if (m9.t.a(iVarD.c(bVar), context.c(bVar))) {
                t2 t2Var = new t2(iVarD, eVar);
                c9.i context2 = t2Var.getContext();
                Object objC = tc.j0.c(context2, null);
                try {
                    Object objB = uc.b.b(t2Var, t2Var, pVar);
                    tc.j0.a(context2, objC);
                    objH1 = objB;
                } catch (Throwable th) {
                    tc.j0.a(context2, objC);
                    throw th;
                }
            } else {
                u0 u0Var = new u0(iVarD, eVar);
                uc.a.d(pVar, u0Var, u0Var, null, 4, null);
                objH1 = u0Var.h1();
            }
        }
        if (objH1 == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objH1;
    }
}
