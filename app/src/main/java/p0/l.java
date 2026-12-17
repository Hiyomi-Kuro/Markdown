package p0;

import androidx.compose.ui.platform.t4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t4 f15589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d2.d0 f15591c;

    public l(t4 t4Var) {
        this.f15589a = t4Var;
    }

    public final int a() {
        return this.f15590b;
    }

    public final boolean b(d2.d0 d0Var, d2.d0 d0Var2) {
        return e1.i(this.f15589a, d0Var, d0Var2);
    }

    public final boolean c(d2.d0 d0Var, d2.d0 d0Var2) {
        return d0Var2.o() - d0Var.o() < this.f15589a.a();
    }

    public final void d(d2.r rVar) {
        d2.d0 d0Var = this.f15591c;
        d2.d0 d0Var2 = (d2.d0) rVar.c().get(0);
        if (d0Var != null && c(d0Var, d0Var2) && b(d0Var, d0Var2)) {
            this.f15590b++;
        } else {
            this.f15590b = 1;
        }
        this.f15591c = d0Var2;
    }
}
