package yb;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xb.i f23965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23966c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a implements u1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final zb.g f23967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y8.o f23968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p f23969c;

        public a(p pVar, zb.g gVar) {
            m9.t.e(gVar, "kotlinTypeRefiner");
            this.f23969c = pVar;
            this.f23967a = gVar;
            this.f23968b = y8.p.b(y8.s.PUBLICATION, new o(this, pVar));
        }

        private final List h() {
            return (List) this.f23968b.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List k(a aVar, p pVar) {
            return zb.h.b(aVar.f23967a, pVar.c());
        }

        @Override // yb.u1
        public List a() {
            List listA = this.f23969c.a();
            m9.t.d(listA, "getParameters(...)");
            return listA;
        }

        @Override // yb.u1
        public u1 b(zb.g gVar) {
            m9.t.e(gVar, "kotlinTypeRefiner");
            return this.f23969c.b(gVar);
        }

        @Override // yb.u1
        public ca.h d() {
            return this.f23969c.d();
        }

        @Override // yb.u1
        public boolean e() {
            return this.f23969c.e();
        }

        public boolean equals(Object obj) {
            return this.f23969c.equals(obj);
        }

        public int hashCode() {
            return this.f23969c.hashCode();
        }

        @Override // yb.u1
        public z9.i i() {
            z9.i iVarI = this.f23969c.i();
            m9.t.d(iVarI, "getBuiltIns(...)");
            return iVarI;
        }

        @Override // yb.u1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public List c() {
            return h();
        }

        public String toString() {
            return this.f23969c.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Collection f23970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f23971b;

        public b(Collection collection) {
            m9.t.e(collection, "allSupertypes");
            this.f23970a = collection;
            this.f23971b = z8.u.e(ac.l.f983a.l());
        }

        public final Collection a() {
            return this.f23970a;
        }

        public final List b() {
            return this.f23971b;
        }

        public final void c(List list) {
            m9.t.e(list, "<set-?>");
            this.f23971b = list;
        }
    }

    public p(xb.n nVar) {
        m9.t.e(nVar, "storageManager");
        this.f23965b = nVar.c(new h(this), i.f23917p, new j(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b B(p pVar) {
        return new b(pVar.s());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b C(boolean z10) {
        return new b(z8.u.e(ac.l.f983a.l()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 D(p pVar, b bVar) {
        m9.t.e(bVar, "supertypes");
        Collection collectionA = pVar.w().a(pVar, bVar.a(), new k(pVar), new l(pVar));
        if (collectionA.isEmpty()) {
            r0 r0VarT = pVar.t();
            collectionA = r0VarT != null ? z8.u.e(r0VarT) : null;
            if (collectionA == null) {
                collectionA = z8.u.l();
            }
        }
        if (pVar.v()) {
            pVar.w().a(pVar, collectionA, new m(pVar), new n(pVar));
        }
        List listJ0 = collectionA instanceof List ? (List) collectionA : null;
        if (listJ0 == null) {
            listJ0 = z8.u.J0(collectionA);
        }
        bVar.c(pVar.y(listJ0));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable E(p pVar, u1 u1Var) {
        m9.t.e(u1Var, "it");
        return pVar.r(u1Var, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 F(p pVar, r0 r0Var) {
        m9.t.e(r0Var, "it");
        pVar.A(r0Var);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable G(p pVar, u1 u1Var) {
        m9.t.e(u1Var, "it");
        return pVar.r(u1Var, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 H(p pVar, r0 r0Var) {
        m9.t.e(r0Var, "it");
        pVar.z(r0Var);
        return y8.n0.f23721a;
    }

    private final Collection r(u1 u1Var, boolean z10) {
        List listU0;
        p pVar = u1Var instanceof p ? (p) u1Var : null;
        if (pVar != null && (listU0 = z8.u.u0(((b) pVar.f23965b.b()).a(), pVar.u(z10))) != null) {
            return listU0;
        }
        Collection collectionC = u1Var.c();
        m9.t.d(collectionC, "getSupertypes(...)");
        return collectionC;
    }

    protected void A(r0 r0Var) {
        m9.t.e(r0Var, "type");
    }

    @Override // yb.u1
    public u1 b(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        return new a(this, gVar);
    }

    protected abstract Collection s();

    protected abstract r0 t();

    protected Collection u(boolean z10) {
        return z8.u.l();
    }

    protected boolean v() {
        return this.f23966c;
    }

    protected abstract ca.j1 w();

    @Override // yb.u1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public List c() {
        return ((b) this.f23965b.b()).b();
    }

    protected List y(List list) {
        m9.t.e(list, "supertypes");
        return list;
    }

    protected void z(r0 r0Var) {
        m9.t.e(r0Var, "type");
    }
}
