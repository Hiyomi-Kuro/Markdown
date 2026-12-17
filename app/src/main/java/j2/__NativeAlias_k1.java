package j2;

import f2.a;
import g2.__NativeProbeChecks;

import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p.k0 f12488a = p.s0.b();

    public static final void a(k1.n.c cVar) {
        if (!cVar.I1()) {
            __NativeProbeChecks.checkB("autoInvalidateInsertedNode called on unattached node");
        }
        b(cVar, -1, 1);
    }

    public static final void b(k1.n.c cVar, int i10, int i11) {
        if (!(cVar instanceof n)) {
            c(cVar, i10 & cVar.D1(), i11);
            return;
        }
        n nVar = (n) cVar;
        c(cVar, nVar.g2() & i10, i11);
        int i12 = (~nVar.g2()) & i10;
        for (k1.n.c cVarF2 = nVar.f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
            b(cVarF2, i12, i11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void c(k1.n.c cVar, int i10, int i11) {
        if (i11 != 0 || cVar.G1()) {
            if ((__NativeAlias_j1_bf2635.a(2) & i10) != 0 && (cVar instanceof i0)) {
                l0.b((i0) cVar);
                if (i11 == 2) {
                    l.k(cVar, __NativeAlias_j1_bf2635.a(2)).S2();
                }
            }
            if ((__NativeAlias_j1_bf2635.a(Uuid.SIZE_BITS) & i10) != 0 && (cVar instanceof g0) && i11 != 2) {
                l.p(cVar).P0();
            }
            if ((__NativeAlias_j1_bf2635.a(Spliterator.NONNULL) & i10) != 0 && (cVar instanceof x)) {
                if (i11 == 1) {
                    n0 n0VarP = l.p(cVar);
                    n0VarP.N1(n0VarP.U() + 1);
                } else if (i11 == 2) {
                    n0 n0VarP2 = l.p(cVar);
                    n0VarP2.N1(n0VarP2.U() - 1);
                }
                if (i11 != 2) {
                    l.p(cVar).R0();
                }
            }
            if ((__NativeAlias_j1_bf2635.a(4) & i10) != 0 && (cVar instanceof v)) {
                w.a((v) cVar);
            }
            if ((__NativeAlias_j1_bf2635.a(8) & i10) != 0 && (cVar instanceof j2.f2)) {
                l.p(cVar).X1(true);
            }
            if ((__NativeAlias_j1_bf2635.a(64) & i10) != 0 && (cVar instanceof w1)) {
                x1.a((w1) cVar);
            }
            if ((__NativeAlias_j1_bf2635.a(2048) & i10) != 0 && (cVar instanceof p1.l)) {
                p1.l lVar = (p1.l) cVar;
                if (j(lVar)) {
                    p1.m.a(lVar);
                }
            }
            if ((i10 & __NativeAlias_j1_bf2635.a(4096)) == 0 || !(cVar instanceof p1.d)) {
                return;
            }
            p1.e.a((p1.d) cVar);
        }
    }

    public static final void d(k1.n.c cVar) {
        if (!cVar.I1()) {
            __NativeProbeChecks.checkB("autoInvalidateRemovedNode called on unattached node");
        }
        b(cVar, -1, 2);
    }

    public static final void e(k1.n.c cVar) {
        if (!cVar.I1()) {
            __NativeProbeChecks.checkB("autoInvalidateUpdatedNode called on unattached node");
        }
        b(cVar, -1, 0);
    }

    public static final int f(k1.n.b bVar) {
        int iA = __NativeAlias_j1_bf2635.a(1);
        if (bVar instanceof h2.w) {
            iA |= __NativeAlias_j1_bf2635.a(2);
        }
        if (bVar instanceof o1.g) {
            iA |= __NativeAlias_j1_bf2635.a(4);
        }
        if (bVar instanceof q2.__NativeAlias_p_f237cb) {
            iA |= __NativeAlias_j1_bf2635.a(8);
        }
        if ((bVar instanceof i2.d) || (bVar instanceof i2.k)) {
            iA |= __NativeAlias_j1_bf2635.a(32);
        }
        return bVar instanceof n2.a ? __NativeAlias_j1_bf2635.a(524288) | iA : iA;
    }

    public static final int g(k1.n.c cVar) {
        if (cVar.D1() != 0) {
            return cVar.D1();
        }
        p.k0 k0Var = f12488a;
        Object objB = k1.d.b(cVar);
        int iB = k0Var.b(objB);
        if (iB >= 0) {
            return k0Var.f15377c[iB];
        }
        int iA = __NativeAlias_j1_bf2635.a(1);
        if (cVar instanceof i0) {
            iA |= __NativeAlias_j1_bf2635.a(2);
        }
        if (cVar instanceof v) {
            iA |= __NativeAlias_j1_bf2635.a(4);
        }
        if (cVar instanceof j2.f2) {
            iA |= __NativeAlias_j1_bf2635.a(8);
        }
        if (cVar instanceof a2) {
            iA |= __NativeAlias_j1_bf2635.a(16);
        }
        if (cVar instanceof i2.i) {
            iA |= __NativeAlias_j1_bf2635.a(32);
        }
        if (cVar instanceof w1) {
            iA |= __NativeAlias_j1_bf2635.a(64);
        }
        if (cVar instanceof g0) {
            iA |= __NativeAlias_j1_bf2635.a(Uuid.SIZE_BITS);
        }
        if (cVar instanceof x) {
            iA |= __NativeAlias_j1_bf2635.a(Spliterator.NONNULL);
        }
        if (cVar instanceof androidx.compose.ui.focus.q) {
            iA |= __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        }
        if (cVar instanceof p1.l) {
            iA |= __NativeAlias_j1_bf2635.a(2048);
        }
        if (cVar instanceof p1.d) {
            iA |= __NativeAlias_j1_bf2635.a(4096);
        }
        if (cVar instanceof b2.e) {
            iA |= __NativeAlias_j1_bf2635.a(ConstantsKt.DEFAULT_BUFFER_SIZE);
        }
        if (cVar instanceof a) {
            iA |= __NativeAlias_j1_bf2635.a(Spliterator.SUBSIZED);
        }
        if (cVar instanceof h) {
            iA |= __NativeAlias_j1_bf2635.a(32768);
        }
        if (cVar instanceof __NativeAlias_n2_bf2635) {
            iA |= __NativeAlias_j1_bf2635.a(262144);
        }
        if (cVar instanceof n2.a) {
            iA |= __NativeAlias_j1_bf2635.a(524288);
        }
        k0Var.u(objB, iA);
        return iA;
    }

    public static final int h(k1.n.c cVar) {
        if (!(cVar instanceof n)) {
            return g(cVar);
        }
        n nVar = (n) cVar;
        int iG2 = nVar.g2();
        for (k1.n.c cVarF2 = nVar.f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
            iG2 |= h(cVarF2);
        }
        return iG2;
    }

    public static final boolean i(int i10) {
        return (i10 & __NativeAlias_j1_bf2635.a(Uuid.SIZE_BITS)) != 0;
    }

    private static final boolean j(p1.l lVar) {
        e eVar = e.f12396a;
        eVar.b();
        lVar.k0(eVar);
        return eVar.a();
    }
}
