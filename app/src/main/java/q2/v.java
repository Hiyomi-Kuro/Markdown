package q2;

import android.os.Trace;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q1.g f16719a = new q1.g(0.0f, 0.0f, 10.0f, 10.0f);

    public static final p.m a(u uVar, int i10) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            r rVarD = uVar.d();
            if (rVarD.s().u() && rVarD.s().f()) {
                p.f0 f0Var = new p.f0(48);
                c0 c0VarA = d0.a();
                c0VarA.a(f3.s.b(rVarD.k()));
                b(c0VarA, rVarD, i10, f0Var, rVarD, d0.a());
                return f0Var;
            }
            return p.n.a();
        } finally {
            Trace.endSection();
        }
    }

    private static final void b(c0 c0Var, r rVar, int i10, p.f0 f0Var, r rVar2, c0 c0Var2) {
        h2.u uVarR;
        c0 c0Var3;
        r rVar3;
        int i11;
        p.f0 f0Var2;
        c0 c0Var4;
        boolean z10 = (rVar2.s().u() && rVar2.s().f()) ? false : true;
        if (!c0Var.isEmpty() || rVar2.q() == rVar.q()) {
            if (!z10 || rVar2.z()) {
                f3.r rVarB = f3.s.b(rVar2.x());
                c0Var2.a(rVarB);
                int iQ = rVar2.q() == rVar.q() ? i10 : rVar2.q();
                if (!c0Var2.c(c0Var)) {
                    if (rVar2.z()) {
                        r rVarT = rVar2.t();
                        f0Var.r(iQ, new t(rVar2, f3.s.b((rVarT == null || (uVarR = rVarT.r()) == null || !uVarR.u()) ? f16719a : rVarT.k())));
                        return;
                    } else {
                        if (iQ == i10) {
                            f0Var.r(iQ, new t(rVar2, c0Var2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                f0Var.r(iQ, new t(rVar2, c0Var2.getBounds()));
                List listV = rVar2.v();
                int size = listV.size() - 1;
                while (-1 < size) {
                    if (((r) listV.get(size)).p().j(w.f16720a.v())) {
                        c0Var3 = c0Var;
                        rVar3 = rVar;
                        i11 = i10;
                        f0Var2 = f0Var;
                        c0Var4 = c0Var2;
                    } else {
                        c0Var3 = c0Var;
                        rVar3 = rVar;
                        i11 = i10;
                        f0Var2 = f0Var;
                        c0Var4 = c0Var2;
                        b(c0Var3, rVar3, i11, f0Var2, (r) listV.get(size), c0Var4);
                    }
                    size--;
                    c0Var = c0Var3;
                    rVar = rVar3;
                    i10 = i11;
                    f0Var = f0Var2;
                    c0Var2 = c0Var4;
                }
                c0 c0Var5 = c0Var;
                if (d(rVar2)) {
                    c0Var5.b(rVarB);
                }
            }
        }
    }

    public static final boolean c(r rVar) {
        if (rVar.B()) {
            return true;
        }
        k kVarY = rVar.y();
        w wVar = w.f16720a;
        return kVarY.j(wVar.k()) || rVar.y().j(wVar.o());
    }

    public static final boolean d(r rVar) {
        if (c(rVar)) {
            return false;
        }
        return rVar.y().x() || rVar.y().m();
    }
}
