package mb;

import ca.h0;
import yb.c1;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends e0 {
    public a0(byte b10) {
        super(Byte.valueOf(b10));
    }

    @Override // mb.g
    public r0 a(h0 h0Var) {
        c1 c1VarW;
        m9.t.e(h0Var, "module");
        ca.e eVarB = ca.y.b(h0Var, z9.o.a.D0);
        return (eVarB == null || (c1VarW = eVarB.w()) == null) ? ac.l.d(ac.k.L0, "UByte") : c1VarW;
    }

    @Override // mb.g
    public String toString() {
        return ((Number) b()).intValue() + ".toUByte()";
    }
}
