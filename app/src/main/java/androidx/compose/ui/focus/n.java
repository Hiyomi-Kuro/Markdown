package androidx.compose.ui.focus;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class n extends k1.n.c implements p1.n {
    private k D;

    public n(k kVar) {
        this.D = kVar;
    }

    @Override // k1.n.c
    public void L1() {
        super.L1();
        this.D.e().b(this);
    }

    @Override // k1.n.c
    public void N1() {
        this.D.e().r(this);
        super.N1();
    }

    public final k e2() {
        return this.D;
    }

    public final void f2(k kVar) {
        this.D = kVar;
    }
}
