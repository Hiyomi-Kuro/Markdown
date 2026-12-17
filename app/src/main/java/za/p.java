package za;

import yb.c1;
import yb.r0;
import yb.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements ub.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f24607a = new p();

    private p() {
    }

    @Override // ub.x
    public r0 a(bb.r rVar, String str, c1 c1Var, c1 c1Var2) {
        m9.t.e(rVar, "proto");
        m9.t.e(str, "flexibleId");
        m9.t.e(c1Var, "lowerBound");
        m9.t.e(c1Var2, "upperBound");
        if (m9.t.a(str, "kotlin.jvm.PlatformType")) {
            return rVar.x(eb.a.f9713g) ? new va.k(c1Var, c1Var2) : u0.e(c1Var, c1Var2);
        }
        return ac.l.d(ac.k.X, str, c1Var.toString(), c1Var2.toString());
    }
}
