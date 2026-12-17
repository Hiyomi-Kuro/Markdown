package yb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n2 extends r0 {
    public n2() {
        super(null);
    }

    @Override // yb.r0
    public List R0() {
        return X0().R0();
    }

    @Override // yb.r0
    public q1 S0() {
        return X0().S0();
    }

    @Override // yb.r0
    public u1 T0() {
        return X0().T0();
    }

    @Override // yb.r0
    public boolean U0() {
        return X0().U0();
    }

    @Override // yb.r0
    public final l2 W0() {
        r0 r0VarX0 = X0();
        while (r0VarX0 instanceof n2) {
            r0VarX0 = ((n2) r0VarX0).X0();
        }
        m9.t.c(r0VarX0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (l2) r0VarX0;
    }

    protected abstract r0 X0();

    public abstract boolean Y0();

    public String toString() {
        return Y0() ? X0().toString() : "<Not computed yet>";
    }

    @Override // yb.r0
    public rb.k u() {
        return X0().u();
    }
}
