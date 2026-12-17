package q2;

import j2.e2;
import j2.f2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends k1.n.c implements f2 {
    private boolean D;
    private boolean E;
    private l9.l F;

    public b(boolean z10, boolean z11, l9.l lVar) {
        this.D = z10;
        this.E = z11;
        this.F = lVar;
    }

    @Override // j2.f2
    public /* synthetic */ boolean L() {
        return e2.c(this);
    }

    public final void e2(boolean z10) {
        this.D = z10;
    }

    @Override // j2.f2
    public void f0(b0 b0Var) {
        this.F.m(b0Var);
    }

    public final void f2(l9.l lVar) {
        this.F = lVar;
    }

    @Override // j2.f2
    public boolean s1() {
        return this.D;
    }

    @Override // j2.f2
    public boolean t0() {
        return this.E;
    }
}
