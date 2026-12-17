package ua;

import ca.g1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import yb.c1;
import yb.h2;
import yb.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 extends fa.b {
    private final xa.y A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ta.k f20304z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(ta.k kVar, xa.y yVar, int i10, ca.m mVar) {
        super(kVar.e(), mVar, new ta.g(kVar, yVar, false, 4, null), yVar.getName(), m2.INVARIANT, false, i10, g1.f7161a, kVar.a().v());
        m9.t.e(kVar, "c");
        m9.t.e(yVar, "javaTypeParameter");
        m9.t.e(mVar, "containingDeclaration");
        this.f20304z = kVar;
        this.A = yVar;
    }

    private final List S0() {
        Collection upperBounds = this.A.getUpperBounds();
        if (upperBounds.isEmpty()) {
            c1 c1VarI = this.f20304z.d().i().i();
            m9.t.d(c1VarI, "getAnyType(...)");
            c1 c1VarJ = this.f20304z.d().i().J();
            m9.t.d(c1VarJ, "getNullableAnyType(...)");
            return z8.u.e(yb.u0.e(c1VarI, c1VarJ));
        }
        Collection collection = upperBounds;
        ArrayList arrayList = new ArrayList(z8.u.w(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f20304z.g().p((xa.j) it.next(), va.b.b(h2.COMMON, false, false, this, 3, null)));
        }
        return arrayList;
    }

    @Override // fa.h
    protected List L0(List list) {
        m9.t.e(list, "bounds");
        return this.f20304z.a().r().r(this, list, this.f20304z);
    }

    @Override // fa.h
    protected void Q0(yb.r0 r0Var) {
        m9.t.e(r0Var, "type");
    }

    @Override // fa.h
    protected List R0() {
        return S0();
    }
}
