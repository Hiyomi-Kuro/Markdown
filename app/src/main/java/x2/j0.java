package x2;

import x0.n5;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b3.s f23046a = new b3.s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p.z f23047b = new p.z(16);

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 c(j0 j0Var, h0 h0Var, k0 k0Var) {
        synchronized (j0Var.f23046a) {
            try {
                if (k0Var.f()) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return n0.f23721a;
    }

    public final n5 b(final h0 h0Var, l9.l lVar) {
        synchronized (this.f23046a) {
            k0 k0Var = (k0) this.f23047b.c(h0Var);
            if (k0Var != null) {
                if (k0Var.f()) {
                    return k0Var;
                }
            }
            try {
                k0 k0Var2 = (k0) lVar.m(new l9.l() { // from class: x2.i0
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return j0.c(j0.this, h0Var, (k0) obj);
                    }
                });
                synchronized (this.f23046a) {
                    try {
                        if (this.f23047b.c(h0Var) == null && k0Var2.f()) {
                            this.f23047b.d(h0Var, k0Var2);
                        }
                        n0 n0Var = n0.f23721a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return k0Var2;
            } catch (Exception e10) {
                throw new IllegalStateException("Could not load font", e10);
            }
        }
    }
}
