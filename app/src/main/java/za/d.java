package za;

import ca.g1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ub.o0;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends e implements ub.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final xb.g f24516c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements x.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final za.d f24517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HashMap f24518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ x f24519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ HashMap f24520d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ HashMap f24521e;

        /* JADX INFO: renamed from: za.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public final class C0418a extends b implements x.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f24522d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0418a(a aVar, a0 a0Var) {
                super(aVar, a0Var);
                m9.t.e(a0Var, "signature");
                this.f24522d = aVar;
            }

            @Override // za.x.e
            public x.a c(int i10, gb.b bVar, g1 g1Var) {
                m9.t.e(bVar, "classId");
                m9.t.e(g1Var, "source");
                a0 a0VarE = a0.f24512b.e(d(), i10);
                List arrayList = (List) this.f24522d.f24518b.get(a0VarE);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f24522d.f24518b.put(a0VarE, arrayList);
                }
                return this.f24522d.f24517a.A(bVar, g1Var, arrayList);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public class b implements x.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final a0 f24523a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ArrayList f24524b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f24525c;

            public b(a aVar, a0 a0Var) {
                m9.t.e(a0Var, "signature");
                this.f24525c = aVar;
                this.f24523a = a0Var;
                this.f24524b = new ArrayList();
            }

            @Override // za.x.c
            public void a() {
                if (this.f24524b.isEmpty()) {
                    return;
                }
                this.f24525c.f24518b.put(this.f24523a, this.f24524b);
            }

            @Override // za.x.c
            public x.a b(gb.b bVar, g1 g1Var) {
                m9.t.e(bVar, "classId");
                m9.t.e(g1Var, "source");
                return this.f24525c.f24517a.A(bVar, g1Var, this.f24524b);
            }

            protected final a0 d() {
                return this.f24523a;
            }
        }

        a(za.d dVar, HashMap map, x xVar, HashMap map2, HashMap map3) {
            this.f24517a = dVar;
            this.f24518b = map;
            this.f24519c = xVar;
            this.f24520d = map2;
            this.f24521e = map3;
        }

        @Override // za.x.d
        public x.c a(gb.f fVar, String str, Object obj) {
            Object objL;
            m9.t.e(fVar, "name");
            m9.t.e(str, "desc");
            a0.a aVar = a0.f24512b;
            String strF = fVar.f();
            m9.t.d(strF, "asString(...)");
            a0 a0VarA = aVar.a(strF, str);
            if (obj != null && (objL = this.f24517a.L(str, obj)) != null) {
                this.f24521e.put(a0VarA, objL);
            }
            return new b(this, a0VarA);
        }

        @Override // za.x.d
        public x.e b(gb.f fVar, String str) {
            m9.t.e(fVar, "name");
            m9.t.e(str, "desc");
            a0.a aVar = a0.f24512b;
            String strF = fVar.f();
            m9.t.d(strF, "asString(...)");
            return new C0418a(this, aVar.d(strF, str));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(xb.n nVar, v vVar) {
        super(vVar);
        m9.t.e(nVar, "storageManager");
        m9.t.e(vVar, "kotlinClassFinder");
        this.f24516c = nVar.e(new za.a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object J(g gVar, a0 a0Var) {
        m9.t.e(gVar, "$this$loadConstantFromProperty");
        m9.t.e(a0Var, "it");
        return gVar.b().get(a0Var);
    }

    private final g K(x xVar) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        xVar.d(new a(this, map, xVar, map3, map2), s(xVar));
        return new g(map, map2, map3);
    }

    private final Object M(o0 o0Var, bb.o oVar, ub.d dVar, r0 r0Var, l9.p pVar) {
        Object objU;
        x xVarQ = q(o0Var, e.f24527b.a(o0Var, true, true, db.b.D.d(oVar.H0()), fb.h.f(oVar), w(), x()));
        if (xVarQ == null) {
            return null;
        }
        a0 a0VarT = t(oVar, o0Var.b(), o0Var.d(), dVar, xVarQ.b().d().d(n.f24598b.a()));
        if (a0VarT == null || (objU = pVar.u(this.f24516c.m(xVarQ), a0VarT)) == null) {
            return null;
        }
        return z9.s.d(r0Var) ? P(objU) : objU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object N(g gVar, a0 a0Var) {
        m9.t.e(gVar, "$this$loadConstantFromProperty");
        m9.t.e(a0Var, "it");
        return gVar.c().get(a0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g O(za.d dVar, x xVar) {
        m9.t.e(xVar, "kotlinClass");
        return dVar.K(xVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // za.e
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public g r(x xVar) {
        m9.t.e(xVar, "binaryClass");
        return (g) this.f24516c.m(xVar);
    }

    protected final boolean I(gb.b bVar, Map map) {
        m9.t.e(bVar, "annotationClassId");
        m9.t.e(map, "arguments");
        if (!m9.t.a(bVar, y9.a.f23740a.a())) {
            return false;
        }
        Object obj = map.get(gb.f.l("value"));
        mb.s sVar = obj instanceof mb.s ? (mb.s) obj : null;
        if (sVar == null) {
            return false;
        }
        Object objB = sVar.b();
        mb.s.b.C0272b c0272b = objB instanceof mb.s.b.C0272b ? (mb.s.b.C0272b) objB : null;
        if (c0272b == null) {
            return false;
        }
        return y(c0272b.b());
    }

    protected abstract Object L(String str, Object obj);

    protected abstract Object P(Object obj);

    @Override // ub.e
    public Object c(o0 o0Var, bb.o oVar, r0 r0Var) {
        m9.t.e(o0Var, "container");
        m9.t.e(oVar, "proto");
        m9.t.e(r0Var, "expectedType");
        return M(o0Var, oVar, ub.d.PROPERTY, r0Var, c.f24515p);
    }

    @Override // ub.e
    public Object g(o0 o0Var, bb.o oVar, r0 r0Var) {
        m9.t.e(o0Var, "container");
        m9.t.e(oVar, "proto");
        m9.t.e(r0Var, "expectedType");
        return M(o0Var, oVar, ub.d.PROPERTY_GETTER, r0Var, za.b.f24514p);
    }
}
