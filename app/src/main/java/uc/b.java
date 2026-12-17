package uc;

import c9.e;
import c9.i;
import e9.h;
import l9.p;
import m9.v0;
import oc.a0;
import oc.p2;
import oc.y1;
import tc.b0;
import tc.j0;
import y8.x;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final void a(p pVar, Object obj, e eVar) {
        e eVarA = h.a(eVar);
        try {
            i context = eVar.getContext();
            Object objC = j0.c(context, null);
            try {
                Object objD = !(pVar instanceof e9.a) ? d9.b.d(pVar, obj, eVarA) : ((p) v0.d(pVar, 2)).u(obj, eVarA);
                j0.a(context, objC);
                if (objD != d9.b.f()) {
                    eVarA.o(x.b(objD));
                }
            } catch (Throwable th) {
                j0.a(context, objC);
                throw th;
            }
        } catch (Throwable th2) {
            x.a aVar = x.f23732q;
            eVarA.o(x.b(y.a(th2)));
        }
    }

    public static final <T extends Throwable> Object b(b0 b0Var, Object obj, p pVar) throws T {
        Object a0Var;
        try {
            a0Var = !(pVar instanceof e9.a) ? d9.b.d(pVar, obj, b0Var) : ((p) v0.d(pVar, 2)).u(obj, b0Var);
        } catch (Throwable th) {
            a0Var = new a0(th, false, 2, null);
        }
        if (a0Var == d9.b.f()) {
            return d9.b.f();
        }
        Object objG0 = b0Var.G0(a0Var);
        if (objG0 == y1.f15062b) {
            return d9.b.f();
        }
        if (objG0 instanceof a0) {
            throw (T) ((a0) objG0).f14941a;
        }
        return y1.h(objG0);
    }

    public static final <T extends Throwable> Object c(b0 b0Var, Object obj, p pVar) throws T {
        Object a0Var;
        try {
            a0Var = !(pVar instanceof e9.a) ? d9.b.d(pVar, obj, b0Var) : ((p) v0.d(pVar, 2)).u(obj, b0Var);
        } catch (Throwable th) {
            a0Var = new a0(th, false, 2, null);
        }
        if (a0Var == d9.b.f()) {
            return d9.b.f();
        }
        Object objG0 = b0Var.G0(a0Var);
        if (objG0 == y1.f15062b) {
            return d9.b.f();
        }
        if (objG0 instanceof a0) {
            Throwable th2 = ((a0) objG0).f14941a;
            if (!(th2 instanceof p2) || ((p2) th2).f15015p != b0Var) {
                throw (T) th2;
            }
            if (a0Var instanceof a0) {
                throw (T) ((a0) a0Var).f14941a;
            }
        } else {
            a0Var = y1.h(objG0);
        }
        return a0Var;
    }
}
