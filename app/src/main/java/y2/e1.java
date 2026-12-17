package y2;

import t2.s2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y0 f23467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0 f23468b;

    public e1(y0 y0Var, p0 p0Var) {
        this.f23467a = y0Var;
        this.f23468b = p0Var;
    }

    public final void a() {
        this.f23467a.g(this);
    }

    public final boolean b() {
        return m9.t.a(this.f23467a.a(), this);
    }

    public final boolean c(q1.g gVar) {
        boolean zB = b();
        if (zB) {
            this.f23468b.b(gVar);
        }
        return zB;
    }

    public final boolean d(w0 w0Var, w0 w0Var2) {
        boolean zB = b();
        if (zB) {
            this.f23468b.h(w0Var, w0Var2);
        }
        return zB;
    }

    public final boolean e(w0 w0Var, m0 m0Var, s2 s2Var, l9.l lVar, q1.g gVar, q1.g gVar2) {
        boolean zB = b();
        if (zB) {
            this.f23468b.e(w0Var, m0Var, s2Var, lVar, gVar, gVar2);
        }
        return zB;
    }
}
