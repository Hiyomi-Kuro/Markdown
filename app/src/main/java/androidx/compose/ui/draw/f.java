package androidx.compose.ui.draw;

import p.l0;
import p.u0;
import r1.w2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class f implements w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l0 f2323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private w2 f2324b;

    @Override // r1.w2
    public void a(u1.c cVar) {
        w2 w2Var = this.f2324b;
        if (w2Var != null) {
            w2Var.a(cVar);
        }
    }

    @Override // r1.w2
    public u1.c b() {
        w2 w2Var = this.f2324b;
        if (!(w2Var != null)) {
            g2.a.b("GraphicsContext not provided");
        }
        u1.c cVarB = w2Var.b();
        l0 l0Var = this.f2323a;
        if (l0Var == null) {
            this.f2323a = u0.g(cVarB);
            return cVarB;
        }
        l0Var.n(cVarB);
        return cVarB;
    }

    public final w2 c() {
        return this.f2324b;
    }

    public final void d() {
        l0 l0Var = this.f2323a;
        if (l0Var != null) {
            Object[] objArr = l0Var.f15388a;
            int i10 = l0Var.f15389b;
            for (int i11 = 0; i11 < i10; i11++) {
                a((u1.c) objArr[i11]);
            }
            l0Var.u();
        }
    }

    public final void e(w2 w2Var) {
        d();
        this.f2324b = w2Var;
    }
}
