package t2;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g1.k f19195a = g1.n.e(new l9.p() { // from class: t2.b2
        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return h2.i((g1.o) obj, (f0) obj2);
        }
    }, new l9.l() { // from class: t2.c2
        @Override // l9.l
        public final Object m(Object obj) {
            return h2.j(obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g1.k f19196b = g1.n.e(new l9.p() { // from class: t2.d2
        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return h2.g((g1.o) obj, (e3.f) obj2);
        }
    }, new l9.l() { // from class: t2.e2
        @Override // l9.l
        public final Object m(Object obj) {
            return h2.h(obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g1.k f19197c = g1.n.e(new l9.p() { // from class: t2.f2
        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return h2.k((g1.o) obj, (e3.v) obj2);
        }
    }, new l9.l() { // from class: t2.g2
        @Override // l9.l
        public final Object m(Object obj) {
            return h2.l(obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(g1.o oVar, e3.f fVar) {
        return Integer.valueOf(fVar.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e3.f h(Object obj) {
        m9.t.c(obj, "null cannot be cast to non-null type kotlin.Int");
        return e3.f.c(e3.f.d(((Integer) obj).intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object i(g1.o oVar, f0 f0Var) {
        return z8.u.g(a2.Z0(Boolean.valueOf(f0Var.c())), a2.Z0(i.d(f0Var.b())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 j(Object obj) {
        m9.t.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
        m9.t.b(bool);
        boolean zBooleanValue = bool.booleanValue();
        Object obj3 = list.get(1);
        i iVar = obj3 != null ? (i) obj3 : null;
        m9.t.b(iVar);
        return new f0(iVar.j(), zBooleanValue, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(g1.o oVar, e3.v vVar) {
        return z8.u.g(a2.Z0(e3.v.b.d(vVar.b())), a2.Z0(Boolean.valueOf(vVar.c())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e3.v l(Object obj) {
        m9.t.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        e3.v.b bVar = obj2 != null ? (e3.v.b) obj2 : null;
        m9.t.b(bVar);
        int iJ = bVar.j();
        Object obj3 = list.get(1);
        Boolean bool = obj3 != null ? (Boolean) obj3 : null;
        m9.t.b(bool);
        return new e3.v(iJ, bool.booleanValue(), null);
    }

    public static final g1.k m(e3.f.a aVar) {
        return f19196b;
    }

    public static final g1.k n(e3.v.a aVar) {
        return f19197c;
    }

    public static final g1.k o(f0.a aVar) {
        return f19195a;
    }
}
