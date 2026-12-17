package d2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends g {
    private final String H;

    public p0(y yVar, boolean z10, j2.t tVar) {
        super(yVar, z10, tVar);
        this.H = "androidx.compose.ui.input.pointer.StylusHoverIcon";
    }

    @Override // d2.g
    public void g2(y yVar) {
        a0 a0VarN2 = n2();
        if (a0VarN2 != null) {
            a0VarN2.c(yVar);
        }
    }

    @Override // d2.g
    public boolean o2(int i10) {
        m0.a aVar = m0.f9120a;
        return m0.g(i10, aVar.c()) || m0.g(i10, aVar.a());
    }

    @Override // j2.n2
    /* JADX INFO: renamed from: u2, reason: merged with bridge method [inline-methods] */
    public String T() {
        return this.H;
    }
}
