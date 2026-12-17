package yb;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f23870a = new c();

    private c() {
    }

    private final boolean c(t1 t1Var, cc.j jVar, cc.p pVar) {
        cc.s sVarJ = t1Var.j();
        if (sVarJ.m0(jVar)) {
            return true;
        }
        if (sVarJ.v0(jVar)) {
            return false;
        }
        if (t1Var.o() && sVarJ.W(jVar)) {
            return true;
        }
        return sVarJ.B(sVarJ.g(jVar), pVar);
    }

    private final boolean e(t1 t1Var, cc.j jVar, cc.j jVar2) {
        cc.s sVarJ = t1Var.j();
        if (g.f23904b) {
            if (!sVarJ.a(jVar) && !sVarJ.y(sVarJ.g(jVar))) {
                t1Var.l(jVar);
            }
            if (!sVarJ.a(jVar2)) {
                t1Var.l(jVar2);
            }
        }
        if (sVarJ.v0(jVar2) || sVarJ.N0(jVar) || sVarJ.S(jVar)) {
            return true;
        }
        if ((jVar instanceof cc.d) && sVarJ.r0((cc.d) jVar)) {
            return true;
        }
        c cVar = f23870a;
        if (cVar.a(t1Var, jVar, t1.c.b.f24009a)) {
            return true;
        }
        if (sVarJ.S(jVar2) || cVar.a(t1Var, jVar2, t1.c.d.f24011a) || sVarJ.D(jVar)) {
            return false;
        }
        return cVar.b(t1Var, jVar, sVarJ.g(jVar2));
    }

    public final boolean a(t1 t1Var, cc.j jVar, t1.c cVar) {
        m9.t.e(t1Var, "<this>");
        m9.t.e(jVar, "type");
        m9.t.e(cVar, "supertypesPolicy");
        cc.s sVarJ = t1Var.j();
        if ((sVarJ.D(jVar) && !sVarJ.v0(jVar)) || sVarJ.S(jVar)) {
            return true;
        }
        t1Var.k();
        ArrayDeque arrayDequeH = t1Var.h();
        m9.t.b(arrayDequeH);
        Set setI = t1Var.i();
        m9.t.b(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            cc.j jVar2 = (cc.j) arrayDequeH.pop();
            m9.t.b(jVar2);
            if (setI.add(jVar2)) {
                t1.c cVar2 = sVarJ.v0(jVar2) ? t1.c.C0407c.f24010a : cVar;
                if (m9.t.a(cVar2, t1.c.C0407c.f24010a)) {
                    cVar2 = null;
                }
                if (cVar2 == null) {
                    continue;
                } else {
                    cc.s sVarJ2 = t1Var.j();
                    Iterator it = sVarJ2.M0(sVarJ2.g(jVar2)).iterator();
                    while (it.hasNext()) {
                        cc.j jVarA = cVar2.a(t1Var, (cc.i) it.next());
                        if ((sVarJ.D(jVarA) && !sVarJ.v0(jVarA)) || sVarJ.S(jVarA)) {
                            t1Var.e();
                            return true;
                        }
                        arrayDequeH.add(jVarA);
                    }
                }
            }
        }
        t1Var.e();
        return false;
    }

    public final boolean b(t1 t1Var, cc.j jVar, cc.p pVar) {
        m9.t.e(t1Var, "state");
        m9.t.e(jVar, "start");
        m9.t.e(pVar, "end");
        cc.s sVarJ = t1Var.j();
        if (f23870a.c(t1Var, jVar, pVar)) {
            return true;
        }
        t1Var.k();
        ArrayDeque arrayDequeH = t1Var.h();
        m9.t.b(arrayDequeH);
        Set setI = t1Var.i();
        m9.t.b(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            cc.j jVar2 = (cc.j) arrayDequeH.pop();
            m9.t.b(jVar2);
            if (setI.add(jVar2)) {
                t1.c cVar = sVarJ.v0(jVar2) ? t1.c.C0407c.f24010a : t1.c.b.f24009a;
                if (m9.t.a(cVar, t1.c.C0407c.f24010a)) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    cc.s sVarJ2 = t1Var.j();
                    Iterator it = sVarJ2.M0(sVarJ2.g(jVar2)).iterator();
                    while (it.hasNext()) {
                        cc.j jVarA = cVar.a(t1Var, (cc.i) it.next());
                        if (f23870a.c(t1Var, jVarA, pVar)) {
                            t1Var.e();
                            return true;
                        }
                        arrayDequeH.add(jVarA);
                    }
                }
            }
        }
        t1Var.e();
        return false;
    }

    public final boolean d(t1 t1Var, cc.j jVar, cc.j jVar2) {
        m9.t.e(t1Var, "state");
        m9.t.e(jVar, "subType");
        m9.t.e(jVar2, "superType");
        return e(t1Var, jVar, jVar2);
    }
}
