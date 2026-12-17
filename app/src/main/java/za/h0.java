package za;

import java.util.Collection;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f24566a = new h0();

    private h0() {
    }

    @Override // za.g0
    public String a(ca.e eVar) {
        m9.t.e(eVar, "classDescriptor");
        return null;
    }

    @Override // za.g0
    public void b(r0 r0Var, ca.e eVar) {
        m9.t.e(r0Var, "kotlinType");
        m9.t.e(eVar, "descriptor");
    }

    @Override // za.g0
    public r0 d(Collection collection) {
        m9.t.e(collection, "types");
        throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + z8.u.k0(collection, null, null, null, 0, null, null, 63, null));
    }

    @Override // za.g0
    public r0 e(r0 r0Var) {
        m9.t.e(r0Var, "kotlinType");
        return null;
    }

    @Override // za.g0
    public String f(ca.e eVar) {
        m9.t.e(eVar, "classDescriptor");
        return null;
    }

    @Override // za.g0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public s c(ca.e eVar) {
        m9.t.e(eVar, "classDescriptor");
        return null;
    }

    @Override // za.g0
    public z9.i i() {
        return null;
    }
}
