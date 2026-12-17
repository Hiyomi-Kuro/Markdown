package p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r3 {
    public static final float a(t2.s2 s2Var, int i10, boolean z10, boolean z11) {
        return s2Var.j(i10, s2Var.c(((!z10 || z11) && (z10 || !z11)) ? Math.max(i10 + (-1), 0) : i10) == s2Var.y(i10));
    }

    public static final long b(t2.s2 s2Var, int i10, boolean z10, boolean z11) {
        int iQ = s2Var.q(i10);
        if (iQ >= s2Var.n()) {
            return q1.e.f16606b.b();
        }
        return q1.e.e((((long) Float.floatToRawIntBits(s9.g.k(a(s2Var, i10, z10, z11), 0.0f, (int) (s2Var.B() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(s9.g.k(s2Var.m(iQ), 0.0f, (int) (s2Var.B() & 4294967295L)))) & 4294967295L));
    }
}
