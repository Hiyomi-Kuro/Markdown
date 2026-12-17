package aa;

import java.util.List;
import m9.t;
import xb.n;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends rb.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n nVar, aa.b bVar) {
        super(nVar, bVar);
        t.e(nVar, "storageManager");
        t.e(bVar, "containingClass");
    }

    @Override // rb.f
    protected List j() {
        ca.e eVarM = m();
        t.c(eVarM, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        f fVarA1 = ((aa.b) (Object) eVarM).a1();
        if (t.a(fVarA1, f.a.f854f)) {
            return u.e(e.T.a((aa.b) (Object) m(), false));
        }
        return t.a(fVarA1, f.d.f857f) ? u.e(e.T.a((aa.b) (Object) m(), true)) : u.l();
    }
}
