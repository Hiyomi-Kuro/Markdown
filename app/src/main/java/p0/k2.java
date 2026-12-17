package p0;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k2 extends j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final y2.w0 f15585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d0.r3 f15586k;

    public k2(y2.w0 w0Var, y2.m0 m0Var, d0.r3 r3Var, n3 n3Var) {
        super(w0Var.i(), w0Var.k(), r3Var != null ? r3Var.f() : null, m0Var, n3Var, null);
        this.f15585j = w0Var;
        this.f15586k = r3Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    private final int b0(d0.r3 r3Var, int i10) {
        q1.g gVarA;
        h2.q qVarC = r3Var.c();
        if (qVarC != null) {
            h2.q qVarB = r3Var.b();
            gVarA = qVarB != null ? h2.p.a(qVarB, qVarC, false, 2, null) : null;
            if (gVarA == null) {
                gVarA = q1.g.f16611e.a();
            }
        } else {
            gVarA = q1.g.f16611e.a();
        }
        q1.g gVarE = r3Var.f().e(p().b(t2.v2.i(this.f15585j.k())));
        return p().a(r3Var.f().x(q1.e.e((((long) Float.floatToRawIntBits(gVarE.h())) << 32) | (((long) Float.floatToRawIntBits(gVarE.k() + (Float.intBitsToFloat((int) (gVarA.j() & 4294967295L)) * i10))) & 4294967295L))));
    }

    public final List Z(l9.l lVar) {
        if (!t2.v2.h(v())) {
            return z8.u.o(new y2.a("", 0), new y2.t0(t2.v2.l(v()), t2.v2.l(v())));
        }
        y2.i iVar = (y2.i) lVar.m(this);
        if (iVar != null) {
            return z8.u.e(iVar);
        }
        return null;
    }

    public final y2.w0 a0() {
        return y2.w0.h(this.f15585j, e(), v(), null, 4, null);
    }

    public final k2 c0() {
        d0.r3 r3Var;
        if (x().length() > 0 && (r3Var = this.f15586k) != null) {
            U(b0(r3Var, 1));
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final k2 d0() {
        d0.r3 r3Var;
        if (x().length() > 0 && (r3Var = this.f15586k) != null) {
            U(b0(r3Var, -1));
        }
        m9.t.c(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }
}
