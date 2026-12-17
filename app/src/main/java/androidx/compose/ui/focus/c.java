package androidx.compose.ui.focus;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c extends k1.n.c implements p1.d {
    private l9.l D;
    private p1.o E;

    public c(l9.l lVar) {
        this.D = lVar;
    }

    @Override // p1.d
    public void H0(p1.o oVar) {
        if (m9.t.a(this.E, oVar)) {
            return;
        }
        this.E = oVar;
        this.D.m(oVar);
    }

    public final void e2(l9.l lVar) {
        this.D = lVar;
    }
}
