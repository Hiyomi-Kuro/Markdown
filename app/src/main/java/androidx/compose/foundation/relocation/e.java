package androidx.compose.foundation.relocation;

import k1.n;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends n.c {
    private b0.a D;
    private final boolean E;

    public e(b0.a aVar) {
        this.E = false;
        this.D = aVar;
    }

    private final void e2() {
        b0.a aVar = this.D;
        if (aVar instanceof b) {
            t.c(aVar, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((b) aVar).d().r(this);
        }
    }

    @Override // k1.n.c
    public boolean G1() {
        return this.E;
    }

    @Override // k1.n.c
    public void L1() {
        f2(this.D);
    }

    @Override // k1.n.c
    public void N1() {
        e2();
    }

    public final void f2(b0.a aVar) {
        e2();
        if (aVar instanceof b) {
            ((b) aVar).d().b(this);
        }
        this.D = aVar;
    }
}
