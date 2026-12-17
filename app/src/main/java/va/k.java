package va;

import c.j0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jb.n;
import jb.y;
import kotlin.text.Typography;
import lc.p;
import m9.t;
import y8.v;
import yb.a2;
import yb.b1;
import yb.c1;
import yb.i0;
import yb.q1;
import yb.r0;
import yb.z1;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends i0 implements b1 {
    private k(c1 c1Var, c1 c1Var2, boolean z10) {
        super(c1Var, c1Var2);
        if (z10) {
            return;
        }
        zb.e.f24639a.c(c1Var, c1Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence h1(String str) {
        t.e(str, "it");
        return "(raw) " + str;
    }

    private static final boolean i1(String str, String str2) {
        return t.a(str, p.r0(str2, "out ")) || t.a(str2, "*");
    }

    private static final <T extends Throwable> List j1(n nVar, r0 r0Var) throws T {
        List listR0 = r0Var.R0();
        ArrayList arrayList = new ArrayList(u.w(listR0, 10));
        Iterator it = listR0.iterator();
        while (it.hasNext()) {
            a2 typeArgument = (a2) it.next();
            String rendered;
            try {
                rendered = nVar.T(typeArgument);
            } catch (java.io.IOException failure) {
                throw (T) failure;
            }
            arrayList.add(rendered);
        }
        return arrayList;
    }

    private static final String k1(String str, String str2) {
        if (!p.R(str, Typography.less, false, 2, null)) {
            return str;
        }
        return p.I0(str, Typography.less, null, 2, null) + Typography.less + str2 + Typography.greater + p.E0(str, Typography.greater, null, 2, null);
    }

    @Override // yb.i0
    public c1 a1() {
        return b1();
    }

    @Override // yb.i0
    public String d1(n nVar, y yVar) {
        v vVar;
        t.e(nVar, "renderer");
        t.e(yVar, "options");
        String strS = nVar.S(b1());
        String strS2 = nVar.S(c1());
        if (yVar.n()) {
            return "raw (" + strS + ".." + strS2 + ')';
        }
        if (c1().R0().isEmpty()) {
            return nVar.P(strS, strS2, dc.d.n(this));
        }
        List listJ1 = j1(nVar, b1());
        List listJ2 = j1(nVar, c1());
        String strK0 = u.k0(listJ1, ", ", null, null, 0, null, j.f20894p, 30, null);
        List listR0 = u.R0(listJ1, listJ2);
        if (!j0.a(listR0) || !listR0.isEmpty()) {
            Iterator it = listR0.iterator();
            do {
                if (!it.hasNext()) {
                    strS2 = k1(strS2, strK0);
                    break;
                }
                vVar = (v) it.next();
            } while (i1((String) vVar.c(), (String) vVar.d()));
        } else {
            strS2 = k1(strS2, strK0);
        }
        String strK1 = k1(strS, strK0);
        return t.a(strK1, strS2) ? strK1 : nVar.P(strK1, strS2, dc.d.n(this));
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public k X0(boolean z10) {
        return new k(b1().a1(z10), c1().a1(z10));
    }


    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public i0 d1(zb.g gVar) {
        t.e(gVar, "kotlinTypeRefiner");
        r0 r0VarA = gVar.a(b1());
        t.c(r0VarA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        r0 r0VarA2 = gVar.a(c1());
        t.c(r0VarA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new k((c1) r0VarA, (c1) r0VarA2, true);
    }

    @Override
    public yb.r0 V0(zb.g gVar) {
        return d1(gVar);
    }

    @Override
    public yb.l2 Y0(zb.g gVar) {
        return d1(gVar);
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public k Z0(q1 q1Var) {
        t.e(q1Var, "newAttributes");
        return new k(b1().b1(q1Var), c1().b1(q1Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yb.i0, yb.r0
    public rb.k u() {
        ca.h hVarD = T0().d();
        z1 z1Var = null;
        ca.e eVar = hVarD instanceof ca.e ? (ca.e) hVarD : null;
        if (eVar != null) {
            rb.k kVarC = eVar.C(new i(z1Var, 1, null));
            t.d(kVarC, "getMemberScope(...)");
            return kVarC;
        }
        throw new IllegalStateException(("Incorrect classifier: " + T0().d()).toString());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(c1 c1Var, c1 c1Var2) {
        this(c1Var, c1Var2, false);
        t.e(c1Var, "lowerBound");
        t.e(c1Var2, "upperBound");
    }
}
