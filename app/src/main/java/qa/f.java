package qa;

import ca.f1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends u0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f16897o = new f();

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(f1 f1Var, ca.b bVar) {
        m9.t.e(bVar, "it");
        return u0.f16995a.j().containsKey(za.c0.d(f1Var));
    }

    public final gb.f j(f1 f1Var) {
        m9.t.e(f1Var, "functionDescriptor");
        Map mapJ = u0.f16995a.j();
        String strD = za.c0.d(f1Var);
        if (strD == null) {
            return null;
        }
        return (gb.f) mapJ.get(strD);
    }

    public final boolean k(f1 f1Var) {
        m9.t.e(f1Var, "functionDescriptor");
        return z9.i.h0(f1Var) && ob.e.i(f1Var, false, new e(f1Var), 1, null) != null;
    }

    public final boolean m(f1 f1Var) {
        m9.t.e(f1Var, "<this>");
        return m9.t.a(f1Var.getName().f(), "removeAt") && m9.t.a(za.c0.d(f1Var), u0.f16995a.h().d());
    }
}
