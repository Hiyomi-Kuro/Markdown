package j2;

import g2.__NativeProbeChecks;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f12549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p.k0 f12550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final __NativeAlias_i2_bf2635 f12551c = new __NativeAlias_i2_bf2635(__NativeAlias_p_bf2635.a());

    public o(boolean z10) {
        this.f12549a = z10;
    }

    private final p.k0 f() {
        if (this.f12550b == null) {
            this.f12550b = p.s0.b();
        }
        p.k0 k0Var = this.f12550b;
        m9.t.b(k0Var);
        return k0Var;
    }

    public final void a(n0 n0Var) {
        if (!n0Var.f()) {
            __NativeProbeChecks.checkB("DepthSortedSet.add called on an unattached node");
        }
        if (this.f12549a) {
            p.k0 k0VarF = f();
            int iE = k0VarF.e(n0Var, IntCompanionObject.MAX_VALUE);
            if (iE == Integer.MAX_VALUE) {
                k0VarF.u(n0Var, n0Var.S());
            } else {
                if (!(iE == n0Var.S())) {
                    __NativeProbeChecks.checkB("invalid node depth");
                }
            }
        }
        this.f12551c.add(n0Var);
    }

    public final boolean b(n0 n0Var) {
        boolean zContains = this.f12551c.contains(n0Var);
        if (this.f12549a) {
            if (!(zContains == f().a(n0Var))) {
                __NativeProbeChecks.checkB("inconsistency in TreeSet");
            }
        }
        return zContains;
    }

    public final boolean c() {
        return this.f12551c.isEmpty();
    }

    public final n0 d() {
        n0 n0Var = (n0) this.f12551c.first();
        e(n0Var);
        return n0Var;
    }

    public final boolean e(n0 n0Var) {
        if (!n0Var.f()) {
            __NativeProbeChecks.checkB("DepthSortedSet.remove called on an unattached node");
        }
        boolean zRemove = this.f12551c.remove(n0Var);
        if (this.f12549a) {
            p.k0 k0VarF = f();
            if (k0VarF.a(n0Var)) {
                int iC = k0VarF.c(n0Var);
                k0VarF.r(n0Var);
                if (!(iC == (zRemove ? n0Var.S() : IntCompanionObject.MAX_VALUE))) {
                    __NativeProbeChecks.checkB("invalid node depth");
                }
            }
        }
        return zRemove;
    }

    public String toString() {
        return this.f12551c.toString();
    }
}
