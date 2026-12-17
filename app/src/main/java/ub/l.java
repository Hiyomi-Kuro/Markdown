package ub;

import ca.g1;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f20477c = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f20478d = z8.x0.c(gb.b.f10911d.c(z9.o.a.f24440d.m()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f20479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f20480b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final gb.b f20481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i f20482b;

        public a(gb.b bVar, i iVar) {
            m9.t.e(bVar, "classId");
            this.f20481a = bVar;
            this.f20482b = iVar;
        }

        public final i a() {
            return this.f20482b;
        }

        public final gb.b b() {
            return this.f20481a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && m9.t.a(this.f20481a, ((a) obj).f20481a);
        }

        public int hashCode() {
            return this.f20481a.hashCode();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public final Set a() {
            return l.f20478d;
        }

        private b() {
        }
    }

    public l(n nVar) {
        m9.t.e(nVar, "components");
        this.f20479a = nVar;
        this.f20480b = nVar.u().a(new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.e c(l lVar, a aVar) {
        m9.t.e(aVar, "key");
        return lVar.d(aVar);
    }

    private final ca.e d(a aVar) {
        Object next;
        p pVarA;
        ca.n0 n0Var;
        gb.b bVarB = aVar.b();
        Iterator it = this.f20479a.l().iterator();
        while (it.hasNext()) {
            ca.e eVarB = ((ea.b) it.next()).b(bVarB);
            if (eVarB != null) {
                return eVarB;
            }
        }
        if (f20478d.contains(bVarB)) {
            return null;
        }
        i iVarA = aVar.a();
        if (iVarA == null && (iVarA = this.f20479a.e().a(bVarB)) == null) {
            return null;
        }
        db.d dVarA = iVarA.a();
        bb.c cVarB = iVarA.b();
        db.a aVarC = iVarA.c();
        g1 g1VarD = iVarA.d();
        gb.b bVarE = bVarB.e();
        if (bVarE != null) {
            ca.e eVarF = f(this, bVarE, null, 2, null);
            wb.m mVar = eVarF instanceof wb.m ? (wb.m) eVarF : null;
            if (mVar == null || !mVar.q1(bVarB.h())) {
                return null;
            }
            pVarA = mVar.j1();
        } else {
            Iterator it2 = ca.s0.c(this.f20479a.s(), bVarB.f()).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                n0Var = (ca.n0) next;
                if (!(n0Var instanceof r)) {
                    break;
                }
            } while (!((r) n0Var).Q0(bVarB.h()));
            ca.n0 n0Var2 = (ca.n0) next;
            if (n0Var2 == null) {
                return null;
            }
            n nVar = this.f20479a;
            bb.u uVarD1 = cVarB.d1();
            m9.t.d(uVarD1, "getTypeTable(...)");
            db.h hVar = new db.h(uVarD1);
            db.j.a aVar2 = db.j.f9462b;
            bb.x xVarF1 = cVarB.f1();
            m9.t.d(xVarF1, "getVersionRequirementTable(...)");
            pVarA = nVar.a(n0Var2, dVarA, hVar, aVar2.a(xVarF1), aVarC, null);
            aVarC = aVarC;
        }
        return new wb.m(pVarA, cVarB, dVarA, aVarC, g1VarD);
    }

    public static /* synthetic */ ca.e f(l lVar, gb.b bVar, i iVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iVar = null;
        }
        return lVar.e(bVar, iVar);
    }

    public final ca.e e(gb.b bVar, i iVar) {
        m9.t.e(bVar, "classId");
        return (ca.e) this.f20480b.m(new a(bVar, iVar));
    }
}
