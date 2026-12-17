package va;

import ac.l;
import ca.l1;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Typography;
import m9.t;
import y8.c0;
import y8.v;
import yb.a2;
import yb.c1;
import yb.c2;
import yb.d2;
import yb.f0;
import yb.h2;
import yb.l0;
import yb.m2;
import yb.q1;
import yb.r0;
import yb.u0;
import yb.u1;
import yb.v0;
import yb.z1;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends d2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f20889e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final va.a f20890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final va.a f20891g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f20892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z1 f20893d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    static {
        h2 h2Var = h2.COMMON;
        f20890f = va.b.b(h2Var, false, true, null, 5, null).l(va.c.FLEXIBLE_LOWER_BOUND);
        f20891g = va.b.b(h2Var, false, true, null, 5, null).l(va.c.FLEXIBLE_UPPER_BOUND);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(z1 z1Var) {
        g gVar = new g();
        this.f20892c = gVar;
        if (z1Var == null) {
            z1Var = new z1(gVar, null, 2, null);
        }
        this.f20893d = z1Var;
    }

    private final v j(c1 c1Var, ca.e eVar, va.a aVar) {
        if (c1Var.T0().a().isEmpty()) {
            return c0.a(c1Var, Boolean.FALSE);
        }
        if (z9.i.d0(c1Var)) {
            a2 a2Var = (a2) c1Var.R0().get(0);
            m2 m2VarA = a2Var.a();
            r0 type = a2Var.getType();
            t.d(type, "getType(...)");
            return c0.a(u0.k(c1Var.S0(), c1Var.T0(), u.e(new c2(m2VarA, l(type, aVar))), c1Var.U0(), null, 16, null), Boolean.FALSE);
        }
        if (v0.a(c1Var)) {
            return c0.a(l.d(ac.k.Y, c1Var.T0().toString()), Boolean.FALSE);
        }
        rb.k kVarC = eVar.C(this);
        t.d(kVarC, "getMemberScope(...)");
        q1 q1VarS0 = c1Var.S0();
        u1 u1VarO = eVar.o();
        t.d(u1VarO, "getTypeConstructor(...)");
        List<l1> listA = eVar.o().a();
        t.d(listA, "getParameters(...)");
        ArrayList arrayList = new ArrayList(u.w(listA, 10));
        for (l1 l1Var : listA) {
            g gVar = this.f20892c;
            t.b(l1Var);
            arrayList.add(f0.b(gVar, l1Var, aVar, this.f20893d, null, 8, null));
        }
        return c0.a(u0.n(q1VarS0, u1VarO, arrayList, c1Var.U0(), kVarC, new h(eVar, this, c1Var, aVar)), Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1 k(ca.e eVar, i iVar, c1 c1Var, va.a aVar, zb.g gVar) {
        ca.e eVarB;
        t.e(gVar, "kotlinTypeRefiner");
        gb.b bVarN = ob.e.n(eVar);
        if (bVarN == null || (eVarB = gVar.b(bVarN)) == null || t.a(eVarB, eVar)) {
            return null;
        }
        return (c1) iVar.j(c1Var, eVarB, aVar).c();
    }

    private final r0 l(r0 r0Var, va.a aVar) {
        ca.h hVarD = r0Var.T0().d();
        if (hVarD instanceof l1) {
            return l(this.f20893d.e((l1) hVarD, aVar.j(true)), aVar);
        }
        if (!(hVarD instanceof ca.e)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + hVarD).toString());
        }
        ca.h hVarD2 = l0.d(r0Var).T0().d();
        if (hVarD2 instanceof ca.e) {
            v vVarJ = j(l0.c(r0Var), (ca.e) hVarD, f20890f);
            c1 c1Var = (c1) vVarJ.a();
            boolean zBooleanValue = ((Boolean) vVarJ.b()).booleanValue();
            v vVarJ2 = j(l0.d(r0Var), (ca.e) hVarD2, f20891g);
            c1 c1Var2 = (c1) vVarJ2.a();
            return (zBooleanValue || ((Boolean) vVarJ2.b()).booleanValue()) ? new k(c1Var, c1Var2) : u0.e(c1Var, c1Var2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + hVarD2 + "\" while for lower it's \"" + hVarD + Typography.quote).toString());
    }

    static /* synthetic */ r0 m(i iVar, r0 r0Var, va.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = new va.a(h2.COMMON, null, false, false, null, null, 62, null);
        }
        return iVar.l(r0Var, aVar);
    }

    @Override // yb.d2
    public boolean f() {
        return false;
    }

    @Override // yb.d2
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public c2 e(r0 r0Var) {
        t.e(r0Var, "key");
        return new c2(m(this, r0Var, null, 2, null));
    }

    public /* synthetic */ i(z1 z1Var, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? null : z1Var);
    }
}
