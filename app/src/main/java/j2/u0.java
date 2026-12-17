package j2;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n0 f12597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f12598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f12599c;

    public u0(n0 n0Var, q qVar, List list) {
        this.f12597a = n0Var;
        this.f12598b = qVar;
        this.f12599c = list;
    }

    private final boolean b(n0 n0Var) {
        Object obj;
        n0 n0VarZ0 = n0Var.z0();
        Object obj2 = null;
        n0.e eVarF0 = n0VarZ0 != null ? n0VarZ0.f0() : null;
        if (n0Var.u() || (n0Var.A0() != Integer.MAX_VALUE && n0VarZ0 != null && n0VarZ0.u())) {
            if (n0Var.m0()) {
                List list = this.f12599c;
                int size = list.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        obj = null;
                        break;
                    }
                    obj = list.get(i10);
                    __NativeAlias_z0_bf2635.a aVar = (__NativeAlias_z0_bf2635.a) obj;
                    if (m9.t.a(aVar.a(), n0Var) && !aVar.c()) {
                        break;
                    }
                    i10++;
                }
                if (obj != null) {
                    return true;
                }
            }
            if (n0Var.w()) {
                return true;
            }
            if (n0Var.m0()) {
                return this.f12598b.e(n0Var) || n0Var.f0() == n0.e.LookaheadMeasuring || (n0VarZ0 != null && n0VarZ0.m0()) || ((n0VarZ0 != null && n0VarZ0.h0()) || eVarF0 == n0.e.Measuring);
            }
            if (n0Var.e0()) {
                if (!this.f12598b.e(n0Var) && n0VarZ0 != null && !n0VarZ0.m0() && !n0VarZ0.e0() && eVarF0 != n0.e.Measuring && eVarF0 != n0.e.LayingOut) {
                    List list2 = this.f12599c;
                    int size2 = list2.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        if (!m9.t.a(((__NativeAlias_z0_bf2635.a) list2.get(i11)).a(), n0Var)) {
                        }
                    }
                    if (n0Var.f0() != n0.e.Measuring) {
                        return false;
                    }
                }
                return true;
            }
        }
        if (m9.t.a(n0Var.W0(), Boolean.TRUE)) {
            if (n0Var.h0()) {
                List list3 = this.f12599c;
                int size3 = list3.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    Object obj3 = list3.get(i12);
                    __NativeAlias_z0_bf2635.a aVar2 = (__NativeAlias_z0_bf2635.a) obj3;
                    if (m9.t.a(aVar2.a(), n0Var) && aVar2.c()) {
                        obj2 = obj3;
                        break;
                    }
                }
                if (obj2 != null) {
                    return true;
                }
            }
            if (n0Var.h0()) {
                return this.f12598b.f(n0Var, true) || (n0VarZ0 != null && n0VarZ0.h0()) || eVarF0 == n0.e.LookaheadMeasuring || (n0VarZ0 != null && n0VarZ0.m0() && m9.t.a(n0Var.j0(), n0Var));
            }
            if (n0Var.g0() && !this.f12598b.f(n0Var, true) && n0VarZ0 != null && !n0VarZ0.h0() && !n0VarZ0.g0() && eVarF0 != n0.e.LookaheadMeasuring && eVarF0 != n0.e.LookaheadLayingOut && (!n0VarZ0.e0() || !m9.t.a(n0Var.j0(), n0Var))) {
                return false;
            }
        }
        return true;
    }

    private final boolean c(n0 n0Var) {
        if (!b(n0Var)) {
            return false;
        }
        List listP = n0Var.P();
        int size = listP.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!c((n0) listP.get(i10))) {
                return false;
            }
        }
        return true;
    }

    private final String d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Tree state:");
        m9.t.d(sb2, "append(...)");
        sb2.append('\n');
        m9.t.d(sb2, "append(...)");
        e(this, sb2, this.f12597a, 0);
        return sb2.toString();
    }

    private static final void e(u0 u0Var, StringBuilder sb2, n0 n0Var, int i10) {
        String strF = u0Var.f(n0Var);
        if (strF.length() > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append("..");
            }
            sb2.append(strF);
            m9.t.d(sb2, "append(...)");
            sb2.append('\n');
            m9.t.d(sb2, "append(...)");
            i10++;
        }
        List listP = n0Var.P();
        int size = listP.size();
        for (int i12 = 0; i12 < size; i12++) {
            e(u0Var, sb2, (n0) listP.get(i12), i10);
        }
    }

    private final String f(n0 n0Var) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(n0Var);
        StringBuilder sb3 = new StringBuilder();
        sb3.append('[');
        sb3.append(n0Var.f0());
        sb3.append(']');
        sb2.append(sb3.toString());
        if (!n0Var.u()) {
            sb2.append("[!isPlaced]");
        }
        sb2.append("[measuredByParent=" + n0Var.o0() + ']');
        if (!b(n0Var)) {
            sb2.append("[INCONSISTENT]");
        }
        return sb2.toString();
    }

    public final void a() {
        if (c(this.f12597a)) {
            return;
        }
        System.out.println((Object) d());
        throw new IllegalStateException("Inconsistency found!");
    }
}
