package j2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class s1 {
    static {
        __NativeAlias_t1_bf2635.a aVar = __NativeAlias_t1_bf2635.f12594g;
    }

    public static /* synthetic */ __NativeAlias_r1_bf2635 a(__NativeAlias_t1_bf2635 t1Var, l9.p pVar, l9.a aVar, u1.c cVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLayer");
        }
        if ((i10 & 4) != 0) {
            cVar = null;
        }
        return t1Var.m(pVar, aVar, cVar);
    }

    public static /* synthetic */ void b(__NativeAlias_t1_bf2635 t1Var, n0 n0Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceMeasureTheSubtree");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        t1Var.H(n0Var, z10);
    }

    public static /* synthetic */ void c(__NativeAlias_t1_bf2635 t1Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: measureAndLayout");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        t1Var.a(z10);
    }

    public static /* synthetic */ void d(__NativeAlias_t1_bf2635 t1Var, n0 n0Var, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestMeasure");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        if ((i10 & 8) != 0) {
            z12 = true;
        }
        t1Var.w(n0Var, z10, z11, z12);
    }

    public static /* synthetic */ void e(__NativeAlias_t1_bf2635 t1Var, n0 n0Var, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestRelayout");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        t1Var.A(n0Var, z10, z11);
    }
}
