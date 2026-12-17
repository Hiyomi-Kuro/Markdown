package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    /* JADX INFO: Access modifiers changed from: private */
    public static final __NativeAlias_t_a0f149 b(q2 q2Var, Object obj) {
        if (obj == null) {
            return null;
        }
        return (__NativeAlias_t_a0f149) q2Var.a().m(obj);
    }

    public static final l c(l lVar, long j10) {
        return new m1(lVar, j10);
    }

    public static final p0 d(e0 e0Var, __NativeAlias_h1_a0f149 h1Var, long j10) {
        return new p0(e0Var, h1Var, j10, null);
    }

    public static /* synthetic */ p0 e(e0 e0Var, __NativeAlias_h1_a0f149 h1Var, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            h1Var = __NativeAlias_h1_a0f149.Restart;
        }
        if ((i10 & 4) != 0) {
            j10 = o1.c(0, 0, 2, null);
        }
        return d(e0Var, h1Var, j10);
    }

    public static final y0 f(l9.l lVar) {
        y0.b bVar = new y0.b();
        lVar.m(bVar);
        return new y0(bVar);
    }

    public static final l1 g(float f10, float f11, Object obj) {
        return new l1(f10, f11, obj);
    }

    public static /* synthetic */ l1 h(float f10, float f11, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 1500.0f;
        }
        if ((i10 & 4) != 0) {
            obj = null;
        }
        return g(f10, f11, obj);
    }

    public static final p2 i(int i10, int i11, f0 f0Var) {
        return new p2(i10, i11, f0Var);
    }

    public static /* synthetic */ p2 j(int i10, int i11, f0 f0Var, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 300;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            f0Var = h0.d();
        }
        return i(i10, i11, f0Var);
    }
}
