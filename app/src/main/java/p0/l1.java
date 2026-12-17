package p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1 {
    public static final j1 b(t2.s2 s2Var, int i10, int i11, int i12, long j10, boolean z10, boolean z11) {
        return new __NativeAlias_y1_f187ce(z11, 1, 1, z10 ? null : new r0(new r0.a(i1.a(s2Var, t2.v2.n(j10)), t2.v2.n(j10), 1L), new r0.a(i1.a(s2Var, t2.v2.i(j10)), t2.v2.i(j10), 1L), t2.v2.m(j10)), new p0(1L, 1, i10, i11, i12, s2Var));
    }

    public static final boolean c(r0 r0Var, j1 j1Var) {
        if (r0Var == null || j1Var == null) {
            return true;
        }
        if (r0Var.e().d() == r0Var.c().d()) {
            return r0Var.e().c() == r0Var.c().c();
        }
        if ((r0Var.d() ? r0Var.e() : r0Var.c()).c() != 0) {
            return false;
        }
        if (j1Var.d().l() != (r0Var.d() ? r0Var.c() : r0Var.e()).c()) {
            return false;
        }
        final m9.k0 k0Var = new m9.k0();
        k0Var.f14416p = true;
        j1Var.i(new l9.l() { // from class: p0.k1
            @Override // l9.l
            public final Object m(Object obj) {
                return l1.d(k0Var, (p0) obj);
            }
        });
        return k0Var.f14416p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 d(m9.k0 k0Var, p0 p0Var) {
        if (p0Var.c().length() > 0) {
            k0Var.f14416p = false;
        }
        return y8.n0.f23721a;
    }
}
