package d2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    public static final boolean a(d0 d0Var) {
        return (d0Var.p() || d0Var.l() || !d0Var.i()) ? false : true;
    }

    public static final boolean b(d0 d0Var) {
        return !d0Var.l() && d0Var.i();
    }

    public static final boolean c(d0 d0Var) {
        return (d0Var.p() || !d0Var.l() || d0Var.i()) ? false : true;
    }

    public static final boolean d(d0 d0Var) {
        return d0Var.l() && !d0Var.i();
    }

    public static final boolean e(d0 d0Var, long j10) {
        long jH = d0Var.h();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jH >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jH & 4294967295L));
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return (fIntBitsToFloat > ((float) i10)) | (fIntBitsToFloat < 0.0f) | (fIntBitsToFloat2 < 0.0f) | (fIntBitsToFloat2 > ((float) i11));
    }

    public static final boolean f(d0 d0Var, long j10, long j11) {
        boolean zG = m0.g(d0Var.n(), m0.f9120a.d());
        long jH = d0Var.h();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jH >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jH & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j11 >> 32));
        float f10 = zG ? 1.0f : 0.0f;
        float f11 = fIntBitsToFloat3 * f10;
        float f12 = ((int) (j10 >> 32)) + f11;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j11 & 4294967295L)) * f10;
        return (fIntBitsToFloat > f12) | (fIntBitsToFloat < (-f11)) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((int) (j10 & 4294967295L)) + fIntBitsToFloat4);
    }

    public static final long g(d0 d0Var) {
        return i(d0Var, false);
    }

    public static final long h(d0 d0Var) {
        return i(d0Var, true);
    }

    private static final long i(d0 d0Var, boolean z10) {
        return (z10 || !d0Var.p()) ? q1.e.p(d0Var.h(), d0Var.k()) : q1.e.f16606b.c();
    }

    public static final boolean j(d0 d0Var) {
        return !q1.e.j(i(d0Var, true), q1.e.f16606b.c());
    }
}
