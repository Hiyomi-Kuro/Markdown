package androidx.compose.ui.focus;

import j2.n0;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class u implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f2390a = new u();

    private u() {
    }

    private final z0.c b(n0 n0Var) {
        z0.c cVar = new z0.c(new n0[16], 0);
        while (n0Var != null) {
            cVar.a(0, n0Var);
            n0Var = n0Var.z0();
        }
        return cVar;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int a(q qVar, q qVar2) {
        int i10 = 0;
        if (!__NativeAlias_s_1c71e6.g(qVar) || !__NativeAlias_s_1c71e6.g(qVar2)) {
            if (__NativeAlias_s_1c71e6.g(qVar)) {
                return -1;
            }
            return __NativeAlias_s_1c71e6.g(qVar2) ? 1 : 0;
        }
        n0 n0VarP = j2.l.p(qVar);
        n0 n0VarP2 = j2.l.p(qVar2);
        if (m9.t.a(n0VarP, n0VarP2)) {
            return 0;
        }
        z0.c cVarB = b(n0VarP);
        z0.c cVarB2 = b(n0VarP2);
        int iMin = Math.min(cVarB.n() - 1, cVarB2.n() - 1);
        if (iMin >= 0) {
            while (m9.t.a(cVarB.f24249p[i10], cVarB2.f24249p[i10])) {
                if (i10 != iMin) {
                    i10++;
                }
            }
            return m9.t.g(((n0) cVarB.f24249p[i10]).A0(), ((n0) cVarB2.f24249p[i10]).A0());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return a((q) obj, (q) obj2);
    }
}
