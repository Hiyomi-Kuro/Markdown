package j2;

import g2.__NativeProbeChecks;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_x0_bf2635 extends w0 implements h2.b0 {
    private final __NativeAlias_h1_bf2635 F;
    private Map H;
    private h2.e0 J;
    private long G = f3.p.f10005b.b();
    private final h2.__NativeAlias_z_bf1c36 I = new h2.__NativeAlias_z_bf1c36(this);
    private final p.k0 K = p.s0.b();

    public static final void L1(__NativeAlias_x0_bf2635 owner, long value) {
        ((androidx.compose.ui.layout.s) owner).M0(value);
    }

    public static final void M1(__NativeAlias_x0_bf2635 owner, h2.e0 value) {
        owner.Y1(value);
    }

    public __NativeAlias_x0_bf2635(__NativeAlias_h1_bf2635 h1Var) {
        this.F = h1Var;
    }

    private final void U1(long j10) {
        if (!f3.p.f(y1(), j10)) {
            X1(j10);
            y0 y0VarU = q1().d0().u();
            if (y0VarU != null) {
                y0VarU.H1();
            }
            A1(this.F);
        }
        if (D1()) {
            return;
        }
        f1(r1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y1(h2.e0 e0Var) {
        Map map;
        if (e0Var != null) {
            J0(f3.t.c((((long) e0Var.a()) & 4294967295L) | (((long) e0Var.c()) << 32)));
        } else {
            J0(f3.t.f10015b.a());
        }
        if (!m9.t.a(this.J, e0Var) && e0Var != null && ((((map = this.H) != null && !map.isEmpty()) || !e0Var.h().isEmpty()) && !m9.t.a(e0Var.h(), this.H))) {
            N1().h().m();
            Map linkedHashMap = this.H;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.H = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(e0Var.h());
        }
        this.J = e0Var;
    }

    public abstract int B(int i10);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.s
    public final void H0(long j10, float f10, l9.l lVar) {
        U1(j10);
        if (E1()) {
            return;
        }
        T1();
    }

    @Override // j2.w0
    public void H1() {
        H0(y1(), 0.0f, null);
    }

    @Override // f3.n
    public float L0() {
        return this.F.L0();
    }

    public j2.b N1() {
        j2.b bVarO = this.F.q1().d0().o();
        m9.t.b(bVarO);
        return bVarO;
    }

    @Override // j2.w0, h2.m
    public boolean O0() {
        return true;
    }

    public final int O1(h2.a aVar) {
        return this.K.e(aVar, IntCompanionObject.MIN_VALUE);
    }

    protected final p.k0 P1() {
        return this.K;
    }

    public final long Q1() {
        return D0();
    }

    public abstract int R(int i10);

    public final __NativeAlias_h1_bf2635 R1() {
        return this.F;
    }

    public abstract int S(int i10);

    public final h2.__NativeAlias_z_bf1c36 S1() {
        return this.I;
    }

    protected void T1() {
        r1().i();
    }

    public final void V1(long j10) {
        U1(f3.p.k(j10, u0()));
    }

    public final long W1(__NativeAlias_x0_bf2635 x0Var, boolean z10) {
        long jB = f3.p.f10005b.b();
        __NativeAlias_x0_bf2635 x0VarR2 = this;
        while (!m9.t.a(x0VarR2, x0Var)) {
            if (!x0VarR2.C1() || !z10) {
                jB = f3.p.k(jB, x0VarR2.y1());
            }
            __NativeAlias_h1_bf2635 h1VarY2 = x0VarR2.F.y2();
            m9.t.b(h1VarY2);
            x0VarR2 = h1VarY2.r2();
            m9.t.b(x0VarR2);
        }
        return jB;
    }

    public void X1(long j10) {
        this.G = j10;
    }

    @Override // androidx.compose.ui.layout.s, h2.l
    public Object Y() {
        return this.F.Y();
    }

    @Override // f3.e
    public float getDensity() {
        return this.F.getDensity();
    }

    @Override // h2.m
    public f3.v getLayoutDirection() {
        return this.F.getLayoutDirection();
    }

    public abstract int m0(int i10);

    @Override // j2.w0
    public w0 m1() {
        __NativeAlias_h1_bf2635 h1VarX2 = this.F.x2();
        if (h1VarX2 != null) {
            return h1VarX2.r2();
        }
        return null;
    }

    @Override // j2.w0
    public boolean n1() {
        return this.J != null;
    }

    @Override // j2.w0
    public n0 q1() {
        return this.F.q1();
    }

    @Override // j2.w0
    public h2.e0 r1() {
        h2.e0 e0Var = this.J;
        if (e0Var != null) {
            return e0Var;
        }
        __NativeProbeChecks.checkC("LookaheadDelegate has not been measured yet when measureResult is requested.");
        throw new y8.k();
    }

    @Override // j2.w0
    public w0 s1() {
        __NativeAlias_h1_bf2635 h1VarY2 = this.F.y2();
        if (h1VarY2 != null) {
            return h1VarY2.r2();
        }
        return null;
    }

    @Override // j2.w0
    public h2.q t() {
        return this.I;
    }

    @Override // j2.w0
    public long y1() {
        return this.G;
    }
}
