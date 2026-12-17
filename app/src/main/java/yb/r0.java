package yb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r0 implements da.a, cc.i {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f23979p;

    public /* synthetic */ r0(m9.k kVar) {
        this();
    }

    private final int Q0() {
        return v0.a(this) ? super.hashCode() : (((T0().hashCode() * 31) + R0().hashCode()) * 31) + (U0() ? 1 : 0);
    }

    public abstract List R0();

    public abstract q1 S0();

    public abstract u1 T0();

    public abstract boolean U0();

    public abstract r0 V0(zb.g gVar);

    public abstract l2 W0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return U0() == r0Var.U0() && zb.t.f24667a.a(W0(), r0Var.W0());
    }

    @Override // da.a
    public da.h getAnnotations() {
        return t.a(S0());
    }

    public final int hashCode() {
        int i10 = this.f23979p;
        if (i10 != 0) {
            return i10;
        }
        int iQ0 = Q0();
        this.f23979p = iQ0;
        return iQ0;
    }

    public abstract rb.k u();

    private r0() {
    }
}
