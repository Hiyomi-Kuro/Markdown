package mb;

import ca.h0;
import kotlin.text.Typography;
import yb.c1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(String str) {
        super(str);
        m9.t.e(str, "value");
    }

    @Override // mb.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public c1 a(h0 h0Var) {
        m9.t.e(h0Var, "module");
        c1 c1VarX = h0Var.i().X();
        m9.t.d(c1VarX, "getStringType(...)");
        return c1VarX;
    }

    @Override // mb.g
    public String toString() {
        return Typography.quote + ((String) b()) + Typography.quote;
    }
}
