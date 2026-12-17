package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g3 extends f0 {
    public g3(l9.a aVar) {
        super(aVar, null);
    }

    private final s5 f(h3 h3Var) {
        if (!h3Var.i()) {
            if (h3Var.c() != null) {
                return new q0(h3Var.c());
            }
            return h3Var.f() != null ? new __NativeAlias_a1_2c7c1a(h3Var.f()) : new p5(h3Var.d());
        }
        g2 g2VarF = h3Var.f();
        if (g2VarF == null) {
            Object objG = h3Var.g();
            z4 z4VarE = h3Var.e();
            if (z4VarE == null) {
                z4VarE = a5.n();
            }
            g2VarF = a5.f(objG, z4VarE);
        }
        return new __NativeAlias_a1_2c7c1a(g2VarF);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[PHI: r5
  0x0034: PHI (r5v2 x0.s5) = (r5v5 x0.s5), (r5v6 x0.s5) binds: [B:17:0x0044, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // x0.f0
    public s5 b(h3 h3Var, s5 s5Var) {
        s5 retained = null;
        if (s5Var instanceof __NativeAlias_a1_2c7c1a) {
            if (h3Var.i()) {
                __NativeAlias_a1_2c7c1a state = (__NativeAlias_a1_2c7c1a) s5Var;
                state.b().setValue(h3Var.d());
                retained = state;
            }
        } else if (s5Var instanceof p5) {
            if (h3Var.j()) {
                p5 state = (p5) s5Var;
                if (m9.t.a(h3Var.d(), state.b())) {
                    retained = state;
                }
            }
        } else if (s5Var instanceof q0) {
            q0 state = (q0) s5Var;
            if (h3Var.c() == state.b()) {
                retained = state;
            }
        }
        return retained == null ? f(h3Var) : retained;
    }

    public abstract h3 c(Object obj);

    public final h3 d(Object obj) {
        return c(obj);
    }

    public final h3 e(Object obj) {
        return c(obj).h();
    }
}
