package fc;

import c.j0;
import ca.s1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class m implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f10553a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f10554b = "should not have varargs or parameters with default values";

    private m() {
    }

    @Override // fc.f
    public /* bridge */ String a(ca.z zVar) {
        return f.a.a(this, zVar);
    }

    @Override // fc.f
    public boolean b(ca.z zVar) {
        m9.t.e(zVar, "functionDescriptor");
        List<s1> listL = zVar.l();
        m9.t.d(listL, "getValueParameters(...)");
        if (j0.a(listL) && listL.isEmpty()) {
            return true;
        }
        for (s1 s1Var : listL) {
            m9.t.b(s1Var);
            if (ob.e.f(s1Var) || s1Var.m0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // fc.f
    public String getDescription() {
        return f10554b;
    }
}
