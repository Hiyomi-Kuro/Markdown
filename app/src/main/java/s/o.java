package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final n a(float f10, float f11, long j10, long j11, boolean z10) {
        return new n(k3.P(m9.m.f14419a), Float.valueOf(f10), u.a(f11), j10, j11, z10);
    }

    public static /* synthetic */ n b(float f10, float f11, long j10, long j11, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            j10 = Long.MIN_VALUE;
        }
        if ((i10 & 8) != 0) {
            j11 = Long.MIN_VALUE;
        }
        return a(f10, f11, j10, j11, (i10 & 16) != 0 ? false : z10);
    }

    public static final n c(n nVar, float f10, float f11, long j10, long j11, boolean z10) {
        return new n(nVar.l(), Float.valueOf(f10), u.a(f11), j10, j11, z10);
    }

    public static final n d(n nVar, Object obj, __NativeAlias_t_a0f149 tVar, long j10, long j11, boolean z10) {
        return new n(nVar.l(), obj, tVar, j10, j11, z10);
    }

    public static /* synthetic */ n e(n nVar, float f10, float f11, long j10, long j11, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = ((Number) nVar.getValue()).floatValue();
        }
        if ((i10 & 2) != 0) {
            f11 = ((__NativeAlias_p_a0f149) nVar.p()).f();
        }
        if ((i10 & 4) != 0) {
            j10 = nVar.j();
        }
        if ((i10 & 8) != 0) {
            j11 = nVar.e();
        }
        if ((i10 & 16) != 0) {
            z10 = nVar.r();
        }
        boolean z11 = z10;
        long j12 = j11;
        return c(nVar, f10, f11, j10, j12, z11);
    }

    public static /* synthetic */ n f(n nVar, Object obj, __NativeAlias_t_a0f149 tVar, long j10, long j11, boolean z10, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = nVar.getValue();
        }
        if ((i10 & 2) != 0) {
            tVar = u.e(nVar.p());
        }
        if ((i10 & 4) != 0) {
            j10 = nVar.j();
        }
        if ((i10 & 8) != 0) {
            j11 = nVar.e();
        }
        if ((i10 & 16) != 0) {
            z10 = nVar.r();
        }
        boolean z11 = z10;
        long j12 = j11;
        return d(nVar, obj, tVar, j10, j12, z11);
    }

    public static final __NativeAlias_t_a0f149 g(q2 q2Var, Object obj) {
        __NativeAlias_t_a0f149 tVar = (__NativeAlias_t_a0f149) q2Var.a().m(obj);
        tVar.d();
        return tVar;
    }
}
