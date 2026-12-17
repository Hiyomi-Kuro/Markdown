package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p.o0 f22637a = z0.b.e(null, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p.o0 f22638b = z0.b.e(null, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(z1 z1Var, j2 j2Var) {
        return m9.t.a(j2Var.a(), z1Var);
    }

    public final void b() {
        z0.b.c(this.f22637a);
        z0.b.c(this.f22638b);
    }

    public final boolean c(x1 x1Var) {
        return z0.b.f(this.f22637a, x1Var);
    }

    public final j2 d(x1 x1Var) {
        j2 j2Var = (j2) z0.b.l(this.f22637a, x1Var);
        if (z0.b.i(this.f22637a)) {
            z0.b.c(this.f22638b);
        }
        return j2Var;
    }

    public final void e(final z1 z1Var) {
        Object objE = this.f22638b.e(z1Var);
        if (objE != null) {
            if (!(objE instanceof p.l0)) {
                m9.t.c(objE, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                androidx.appcompat.app.g0.a(objE);
                z0.b.m(this.f22637a, null, new l9.l() { // from class: x0.h2
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return Boolean.valueOf(i2.f(z1Var, (j2) obj));
                    }
                });
                return;
            }
            p.t0 t0Var = (p.t0) objE;
            Object[] objArr = t0Var.f15388a;
            int i10 = t0Var.f15389b;
            for (int i11 = 0; i11 < i10; i11++) {
                Object obj = objArr[i11];
                m9.t.c(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                androidx.appcompat.app.g0.a(obj);
                z0.b.m(this.f22637a, null, new l9.l() { // from class: x0.h2
                    @Override // l9.l
                    public final Object m(Object obj2) {
                        return Boolean.valueOf(i2.f(z1Var, (j2) obj2));
                    }
                });
            }
        }
    }
}
