package h2;

import j2.__NativeAlias_x0_bf2635;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {
    public static final __NativeAlias_x0_bf2635 a(__NativeAlias_x0_bf2635 x0Var) {
        j2.n0 n0VarQ1 = x0Var.q1();
        while (true) {
            j2.n0 n0VarZ0 = n0VarQ1.z0();
            if ((n0VarZ0 != null ? n0VarZ0.j0() : null) == null) {
                __NativeAlias_x0_bf2635 x0VarR2 = n0VarQ1.v0().r2();
                m9.t.b(x0VarR2);
                return x0VarR2;
            }
            j2.n0 n0VarZ1 = n0VarQ1.z0();
            j2.n0 n0VarJ0 = n0VarZ1 != null ? n0VarZ1.j0() : null;
            m9.t.b(n0VarJ0);
            if (n0VarJ0.X0()) {
                n0VarQ1 = n0VarQ1.z0();
                m9.t.b(n0VarQ1);
            } else {
                j2.n0 n0VarZ2 = n0VarQ1.z0();
                m9.t.b(n0VarZ2);
                n0VarQ1 = n0VarZ2.j0();
                m9.t.b(n0VarQ1);
            }
        }
    }
}
