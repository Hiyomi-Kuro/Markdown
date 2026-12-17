package ua;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a1 extends t0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a1(ta.k kVar) {
        super(kVar, null, 2, null);
        m9.t.e(kVar, "c");
    }

    @Override // ua.t0
    protected void C(gb.f fVar, Collection collection) {
        m9.t.e(fVar, "name");
        m9.t.e(collection, "result");
    }

    @Override // ua.t0
    protected ca.b1 O() {
        return null;
    }

    @Override // ua.t0
    protected t0.a Y(xa.r rVar, List list, yb.r0 r0Var, List list2) {
        m9.t.e(rVar, "method");
        m9.t.e(list, "methodTypeParameters");
        m9.t.e(r0Var, "returnType");
        m9.t.e(list2, "valueParameters");
        return new t0.a(r0Var, null, list2, list, false, z8.u.l());
    }
}
