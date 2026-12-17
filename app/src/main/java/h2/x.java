package h2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class x extends k1.n.c implements j2.i0 {
    private l9.q D;

    public x(l9.q qVar) {
        this.D = qVar;
    }

    @Override // j2.i0
    public /* synthetic */ int H(m mVar, l lVar, int i10) {
        return j2.h0.d(this, mVar, lVar, i10);
    }

    public final void e2(l9.q qVar) {
        this.D = qVar;
    }

    @Override // j2.i0
    public e0 f(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        return (e0) this.D.l(lVar, b0Var, f3.b.a(j10));
    }

    @Override // j2.i0
    public /* synthetic */ int o(m mVar, l lVar, int i10) {
        return j2.h0.a(this, mVar, lVar, i10);
    }

    public String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.D + ')';
    }

    @Override // j2.i0
    public /* synthetic */ int u(m mVar, l lVar, int i10) {
        return j2.h0.c(this, mVar, lVar, i10);
    }

    @Override // j2.i0
    public /* synthetic */ int y(m mVar, l lVar, int i10) {
        return j2.h0.b(this, mVar, lVar, i10);
    }
}
