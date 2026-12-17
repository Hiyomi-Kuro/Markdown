package mb;

import ca.h0;
import java.util.List;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class z extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r0 f14496c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(List list, r0 r0Var) {
        super(list, new y(r0Var));
        m9.t.e(list, "value");
        m9.t.e(r0Var, "type");
        this.f14496c = r0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 c(r0 r0Var, h0 h0Var) {
        m9.t.e(h0Var, "it");
        return r0Var;
    }

    public final r0 e() {
        return this.f14496c;
    }
}
