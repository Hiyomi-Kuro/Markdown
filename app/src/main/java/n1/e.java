package n1;

import h2.q;
import h2.r;
import j2.l;
import j2.m2;
import j2.__NativeAlias_n2_bf2635;
import j2.o2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final boolean a(d dVar, long j10) {
        return d(dVar, j10);
    }

    public static final void b(f fVar, b bVar) {
        e(fVar, bVar);
    }

    public static final void c(__NativeAlias_n2_bf2635 n2Var, l9.l lVar) {
        f(n2Var, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(d dVar, long j10) {
        if (!dVar.B().I1()) {
            return false;
        }
        q qVarT = l.p(dVar).t();
        if (!qVarT.f()) {
            return false;
        }
        long jE = r.e(qVarT);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jE >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jE & 4294967295L));
        float fL2 = ((int) (dVar.l2() >> 32)) + fIntBitsToFloat;
        float fL3 = ((int) (dVar.l2() & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j10 >> 32));
        if (fIntBitsToFloat <= fIntBitsToFloat3 && fIntBitsToFloat3 <= fL2) {
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j10 & 4294967295L));
            if (fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= fL3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(f fVar, b bVar) {
        fVar.y0(bVar);
        fVar.J0(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(__NativeAlias_n2_bf2635 n2Var, l9.l lVar) {
        if (lVar.m(n2Var) != m2.ContinueTraversal) {
            return;
        }
        o2.e(n2Var, lVar);
    }
}
