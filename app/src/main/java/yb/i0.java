package yb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i0 extends l2 implements cc.g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c1 f23918q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c1 f23919r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(c1 c1Var, c1 c1Var2) {
        super(null);
        m9.t.e(c1Var, "lowerBound");
        m9.t.e(c1Var2, "upperBound");
        this.f23918q = c1Var;
        this.f23919r = c1Var2;
    }

    @Override // yb.r0
    public List R0() {
        return a1().R0();
    }

    @Override // yb.r0
    public q1 S0() {
        return a1().S0();
    }

    @Override // yb.r0
    public u1 T0() {
        return a1().T0();
    }

    @Override // yb.r0
    public boolean U0() {
        return a1().U0();
    }

    public abstract c1 a1();

    public final c1 b1() {
        return this.f23918q;
    }

    public final c1 c1() {
        return this.f23919r;
    }

    public abstract String d1(jb.n nVar, jb.y yVar);

    public String toString() {
        return jb.n.f12997k.S(this);
    }

    @Override // yb.r0
    public rb.k u() {
        return a1().u();
    }
}
