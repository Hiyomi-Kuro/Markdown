package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s1 {
    public static final w a(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        cc.i iVarW0 = r0Var.W0();
        w wVar = iVarW0 instanceof w ? (w) iVarW0 : null;
        if (wVar == null || !wVar.G0()) {
            return null;
        }
        return wVar;
    }

    public static final boolean b(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        cc.i iVarW0 = r0Var.W0();
        w wVar = iVarW0 instanceof w ? (w) iVarW0 : null;
        if (wVar != null) {
            return wVar.G0();
        }
        return false;
    }
}
