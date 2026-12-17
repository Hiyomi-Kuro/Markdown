package mb;

import ca.h0;
import yb.c1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends r {
    public t(long j10) {
        super(Long.valueOf(j10));
    }

    @Override // mb.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public c1 a(h0 h0Var) {
        m9.t.e(h0Var, "module");
        c1 c1VarG = h0Var.i().G();
        m9.t.d(c1VarG, "getLongType(...)");
        return c1VarG;
    }

    @Override // mb.g
    public String toString() {
        return ((Number) b()).longValue() + ".toLong()";
    }
}
