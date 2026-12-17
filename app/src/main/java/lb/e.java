package lb;

import ca.h;
import ca.l1;
import java.util.ArrayList;
import java.util.List;
import m9.t;
import xb.f;
import xb.n;
import y8.v;
import yb.a2;
import yb.c2;
import yb.d2;
import yb.m0;
import yb.m2;
import yb.r0;
import yb.x0;
import yb.z;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends z {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f14152d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d2 d2Var, boolean z10) {
            super(d2Var);
            this.f14152d = z10;
        }

        @Override // yb.d2
        public boolean b() {
            return this.f14152d;
        }

        @Override // yb.z, yb.d2
        public a2 e(r0 r0Var) {
            t.e(r0Var, "key");
            a2 a2VarE = super.e(r0Var);
            if (a2VarE == null) {
                return null;
            }
            h hVarD = r0Var.T0().d();
            return e.c(a2VarE, hVarD instanceof l1 ? (l1) hVarD : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a2 c(a2 a2Var, l1 l1Var) {
        if (l1Var == null || a2Var.a() == m2.INVARIANT) {
            return a2Var;
        }
        if (l1Var.t() != a2Var.a()) {
            return new c2(e(a2Var));
        }
        if (!a2Var.c()) {
            return new c2(a2Var.getType());
        }
        n nVar = f.f23198e;
        t.d(nVar, "NO_LOCKS");
        return new c2(new x0(nVar, new d(a2Var)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 d(a2 a2Var) {
        r0 type = a2Var.getType();
        t.d(type, "getType(...)");
        return type;
    }

    public static final r0 e(a2 a2Var) {
        t.e(a2Var, "typeProjection");
        return new lb.a(a2Var, null, false, null, 14, null);
    }

    public static final boolean f(r0 r0Var) {
        t.e(r0Var, "<this>");
        return r0Var.T0() instanceof b;
    }

    public static final d2 g(d2 d2Var, boolean z10) {
        t.e(d2Var, "<this>");
        if (!(d2Var instanceof m0)) {
            return new a(d2Var, z10);
        }
        m0 m0Var = (m0) d2Var;
        l1[] l1VarArrJ = m0Var.j();
        List<v> listR0 = z8.n.R0(m0Var.i(), m0Var.j());
        ArrayList arrayList = new ArrayList(u.w(listR0, 10));
        for (v vVar : listR0) {
            arrayList.add(c((a2) vVar.c(), (l1) vVar.d()));
        }
        return new m0(l1VarArrJ, (a2[]) arrayList.toArray(new a2[0]), z10);
    }

    public static /* synthetic */ d2 h(d2 d2Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return g(d2Var, z10);
    }
}
