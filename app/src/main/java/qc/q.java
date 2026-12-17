package qc;

import oc.h0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class q extends e implements r {
    public q(c9.i iVar, qc.d dVar) {
        super(iVar, dVar, true, true);
    }

    @Override // oc.a, oc.x1, oc.q1
    public boolean b() {
        return super.b();
    }

    @Override // oc.a
    protected void e1(Throwable th, boolean z10) {
        if (h1().m(th) || z10) {
            return;
        }
        h0.a(getContext(), th);
    }

    /* JADX INFO: Access modifiers changed from: protected */

    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public void f1(n0 n0Var) {
        t.a.a(h1(), null, 1, null);
    }
}
