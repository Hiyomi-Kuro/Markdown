package ba;

import ca.e0;
import ca.g1;
import fa.o0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends rb.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0103a f6285e = new C0103a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gb.f f6286f;

    /* JADX INFO: renamed from: ba.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0103a {
        public /* synthetic */ C0103a(m9.k kVar) {
            this();
        }

        public final gb.f a() {
            return ba.a.f6286f;
        }

        private C0103a() {
        }
    }

    static {
        gb.f fVarL = gb.f.l("clone");
        m9.t.d(fVarL, "identifier(...)");
        f6286f = fVarL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(xb.n nVar, ca.e eVar) {
        super(nVar, eVar);
        m9.t.e(nVar, "storageManager");
        m9.t.e(eVar, "containingClass");
    }

    @Override // rb.f
    protected List j() {
        o0 o0VarR1 = o0.r1(m(), da.h.f9348e.b(), f6286f, ca.b.a.DECLARATION, g1.f7161a);
        o0VarR1.X0(null, m().P0(), z8.u.l(), z8.u.l(), z8.u.l(), ob.e.m(m()).i(), e0.OPEN, ca.t.f7187c);
        return z8.u.e(o0VarR1);
    }
}
