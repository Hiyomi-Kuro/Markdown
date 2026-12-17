package mb;

import ca.h0;
import java.util.List;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class b extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f14469b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(List list, l9.l lVar) {
        super(list);
        m9.t.e(list, "value");
        m9.t.e(lVar, "computeType");
        this.f14469b = lVar;
    }

    @Override // mb.g
    public r0 a(h0 h0Var) {
        m9.t.e(h0Var, "module");
        r0 r0Var = (r0) this.f14469b.m(h0Var);
        if (!z9.i.d0(r0Var) && !z9.i.r0(r0Var)) {
            z9.i.E0(r0Var);
        }
        return r0Var;
    }
}
