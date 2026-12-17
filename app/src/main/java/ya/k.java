package ya;

import yb.i2;
import yb.k2;
import yb.l2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends yb.a0 implements yb.z0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final yb.c1 f23803q;

    public k(yb.c1 c1Var) {
        m9.t.e(c1Var, "delegate");
        this.f23803q = c1Var;
    }

    private final yb.c1 f1(yb.c1 c1Var) {
        yb.c1 c1VarX0 = c1Var.a1(false);
        return !dc.d.y(c1Var) ? c1VarX0 : new k(c1VarX0);
    }

    @Override // yb.w
    public boolean G0() {
        return true;
    }

    @Override // yb.a0, yb.r0
    public boolean U0() {
        return false;
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: a1 */
    public yb.c1 X0(boolean z10) {
        return z10 ? c1().a1(true) : this;
    }

    public yb.c1 a1(boolean z10) {
        return X0(z10);
    }

    @Override // yb.a0
    protected yb.c1 c1() {
        return this.f23803q;
    }

    @Override // yb.c1
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public k Z0(yb.q1 q1Var) {
        m9.t.e(q1Var, "newAttributes");
        return new k(c1().b1(q1Var));
    }

    public yb.c1 b1(yb.q1 q1Var) {
        return Z0(q1Var);
    }

    @Override // yb.w
    public yb.r0 h0(yb.r0 r0Var) {
        m9.t.e(r0Var, "replacement");
        l2 l2VarW0 = r0Var.W0();
        if (!dc.d.y(l2VarW0) && !i2.l(l2VarW0)) {
            return l2VarW0;
        }
        if (l2VarW0 instanceof yb.c1) {
            return f1((yb.c1) l2VarW0);
        }
        if (!(l2VarW0 instanceof yb.i0)) {
            throw new y8.t();
        }
        yb.i0 i0Var = (yb.i0) l2VarW0;
        return k2.d(yb.u0.e(f1(i0Var.b1()), f1(i0Var.c1())), k2.a(l2VarW0));
    }

    @Override // yb.a0
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public k e1(yb.c1 c1Var) {
        m9.t.e(c1Var, "delegate");
        return new k(c1Var);
    }
}
