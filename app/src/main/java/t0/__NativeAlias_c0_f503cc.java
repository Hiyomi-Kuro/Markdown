package t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
/* R930: `Lt0/c0;` extends `Lj2/n;` and implements `Lj2/h;` + `Lj2/m1;`
 * (app/src/main/smali/t0/c0.smali).  The alias enum only owns the DEX constant
 * aliases `p..t`; `n`/`h` are package `j2` types, so routing them through the
 * alias type was a symbol-resolution error (the two residual
 * `__NativeAlias_j2_f503cc` rows of the R929 probe). */
final class __NativeAlias_c0_f503cc extends j2.n implements j2.h, j2.m1 {
    private final x.j F;
    private final boolean G;
    private final float H;
    private final r1.__NativeAlias_q1_5573e3 I;
    private j2.k J;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a implements r1.__NativeAlias_q1_5573e3 {
        a() {
        }

        @Override // r1.q1
        public final long a() {
            long jA = __NativeAlias_c0_f503cc.this.I.a();
            if (jA != 16) {
                return jA;
            }
            x1 x1Var = (x1) j2.i.a(__NativeAlias_c0_f503cc.this, a2.c());
            return (x1Var == null || x1Var.a() == 16) ? ((r1.o1) j2.i.a(__NativeAlias_c0_f503cc.this, __NativeAlias_s_f503cc.a())).u() : x1Var.a();
        }
    }

    public /* synthetic */ __NativeAlias_c0_f503cc(x.j jVar, boolean z10, float f10, r1.__NativeAlias_q1_5573e3 q1Var, m9.k kVar) {
        this(jVar, z10, f10, q1Var);
    }

    private final void n2() {
        this.J = e2(s0.j.c(this.F, this.G, this.H, new a(), new l9.a() { // from class: t0.a0
            @Override // l9.a
            public final Object b() {
                return __NativeAlias_c0_f503cc.o2(__NativeAlias_c0_f503cc.this);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s0.c o2(__NativeAlias_c0_f503cc c0Var) {
        s0.c cVarB;
        x1 x1Var = (x1) j2.i.a(c0Var, a2.c());
        return (x1Var == null || (cVarB = x1Var.b()) == null) ? y1.f19074a.a() : cVarB;
    }

    private final void p2() {
        j2.k kVar = this.J;
        if (kVar != null) {
            h2(kVar);
        }
        this.J = null;
    }

    private final void q2() {
        j2.__NativeAlias_n1_bf2635.a(this, new l9.a() { // from class: t0.b0
            @Override // l9.a
            public final Object b() {
                return __NativeAlias_c0_f503cc.r2(__NativeAlias_c0_f503cc.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 r2(__NativeAlias_c0_f503cc c0Var) {
        if (((x1) j2.i.a(c0Var, a2.c())) == null) {
            c0Var.p2();
        } else if (c0Var.J == null) {
            c0Var.n2();
        }
        return y8.n0.f23721a;
    }


    public void L1() {
        q2();
    }

    @Override // j2.m1
    public void Y0() {
        q2();
    }

    private __NativeAlias_c0_f503cc(x.j jVar, boolean z10, float f10, r1.__NativeAlias_q1_5573e3 q1Var) {
        this.F = jVar;
        this.G = z10;
        this.H = f10;
        this.I = q1Var;
    }
}
