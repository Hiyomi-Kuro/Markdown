package p2;

import f3.s;
import h2.q;
import j2.__NativeAlias_h1_bf2635;
import java.util.List;
import l9.p;
import q2.r;
import q2.v;
import q2.w;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    private static final boolean a(r rVar) {
        p pVarC = c(rVar);
        q2.h hVar = (q2.h) q2.l.a(rVar.y(), w.f16720a.M());
        return (pVarC == null || hVar == null || ((Number) hVar.a().b()).floatValue() <= 0.0f) ? false : true;
    }

    private static final List b(r rVar) {
        return rVar.n(false, false, false);
    }

    public static final p c(r rVar) {
        return (p) q2.l.a(rVar.y(), q2.j.f16671a.v());
    }

    private static final void d(r rVar, int i10, l9.l lVar) {
        z0.c cVar = new z0.c(new r[16], 0);
        List listB = b(rVar);
        while (true) {
            cVar.g(cVar.n(), listB);
            while (cVar.n() != 0) {
                r rVar2 = (r) cVar.t(cVar.n() - 1);
                if (!v.c(rVar2) && !rVar2.y().j(w.f16720a.f())) {
                    __NativeAlias_h1_bf2635 h1VarF = rVar2.f();
                    if (h1VarF == null) {
                        g2.a.c("Expected semantics node to have a coordinator.");
                        throw new y8.k();
                    }
                    q qVarT = h1VarF.t();
                    f3.r rVarB = s.b(h2.r.c(qVarT));
                    if (rVarB.k()) {
                        continue;
                    } else if (a(rVar2)) {
                        int i11 = i10 + 1;
                        lVar.m(new m(rVar2, i11, rVarB, qVarT));
                        d(rVar2, i11, lVar);
                    } else {
                        listB = b(rVar2);
                    }
                }
            }
            return;
        }
    }

    static /* synthetic */ void e(r rVar, int i10, l9.l lVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        d(rVar, i10, lVar);
    }
}
