package ob;

import androidx.appcompat.app.g0;
import ca.a0;
import ca.h0;
import ca.i0;
import ca.m;
import ca.n0;
import ca.q1;
import ca.s1;
import ca.x0;
import ca.y0;
import gb.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kc.h;
import kc.k;
import l9.l;
import m9.o0;
import m9.q;
import m9.t;
import yb.r0;
import z8.u;
import z9.i;
import zb.g;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f14935a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class a extends q implements l {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f14936y = new a();

        a() {
            super(1, s1.class, "declaresDefaultValue", "declaresDefaultValue()Z", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final Boolean y(s1 s1Var) {
            t.e(s1Var, "p0");
            return Boolean.valueOf(s1Var.y0());
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return y((s1) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ic.b.AbstractC0217b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o0 f14937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f14938b;

        b(o0 o0Var, l lVar) {
            this.f14937a = o0Var;
            this.f14938b = lVar;
        }


        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void d(ca.b bVar) {
            t.e(bVar, "current");
            if (this.f14937a.f14422p == null && ((Boolean) this.f14938b.m(bVar)).booleanValue()) {
                this.f14937a.f14422p = bVar;
            }
        }


        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean e(ca.b bVar) {
            t.e(bVar, "current");
            return this.f14937a.f14422p == null;
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public ca.b f() {
            return (ca.b) this.f14937a.f14422p;
        }

        @Override // ic.b.d
        public Object a() {
            return f();
        }

        @Override // ic.b.d
        public void b(Object obj) {
            d((ca.b) obj);
        }

        @Override // ic.b.d
        public boolean c(Object obj) {
            return e((ca.b) obj);
        }
    }

    static {
        f fVarL = f.l("value");
        t.d(fVarL, "identifier(...)");
        f14935a = fVarL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h A(boolean z10, ca.b bVar) {
        t.b(bVar);
        return z(bVar, z10);
    }

    public static final ca.e B(h0 h0Var, gb.c cVar, ka.b bVar) {
        t.e(h0Var, "<this>");
        t.e(cVar, "topLevelClassFqName");
        t.e(bVar, "location");
        cVar.c();
        ca.h hVarE = h0Var.z0(cVar.d()).u().e(cVar.f(), bVar);
        if (hVarE instanceof ca.e) {
            return (ca.e) hVarE;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m a(m mVar) {
        t.e(mVar, "it");
        return mVar.b();
    }

    public static final boolean f(s1 s1Var) {
        t.e(s1Var, "<this>");
        Boolean boolE = ic.b.e(u.e(s1Var), ob.a.f14931a, a.f14936y);
        t.d(boolE, "ifAny(...)");
        return boolE.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable g(s1 s1Var) {
        Collection collectionF = s1Var.f();
        ArrayList arrayList = new ArrayList(u.w(collectionF, 10));
        Iterator it = collectionF.iterator();
        while (it.hasNext()) {
            arrayList.add(((s1) it.next()).a());
        }
        return arrayList;
    }

    public static final ca.b h(ca.b bVar, boolean z10, l lVar) {
        t.e(bVar, "<this>");
        t.e(lVar, "predicate");
        return (ca.b) ic.b.b(u.e(bVar), new c(z10), new b(new o0(), lVar));
    }

    public static /* synthetic */ ca.b i(ca.b bVar, boolean z10, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return h(bVar, z10, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable j(boolean z10, ca.b bVar) {
        Collection collectionF;
        if (z10) {
            bVar = bVar != null ? bVar.a() : null;
        }
        return (bVar == null || (collectionF = bVar.f()) == null) ? u.l() : collectionF;
    }

    public static final gb.c k(m mVar) {
        t.e(mVar, "<this>");
        gb.d dVarP = p(mVar);
        if (!dVarP.f()) {
            dVarP = null;
        }
        if (dVarP != null) {
            return dVarP.m();
        }
        return null;
    }

    public static final ca.e l(da.c cVar) {
        t.e(cVar, "<this>");
        ca.h hVarD = cVar.getType().T0().d();
        if (hVarD instanceof ca.e) {
            return (ca.e) hVarD;
        }
        return null;
    }

    public static final i m(m mVar) {
        t.e(mVar, "<this>");
        return s(mVar).i();
    }

    public static final gb.b n(ca.h hVar) {
        m mVarB;
        gb.b bVarN;
        if (hVar != null && (mVarB = hVar.b()) != null) {
            if (mVarB instanceof n0) {
                gb.c cVarE = ((n0) mVarB).e();
                f name = hVar.getName();
                t.d(name, "getName(...)");
                return new gb.b(cVarE, name);
            }
            if ((mVarB instanceof ca.i) && (bVarN = n((ca.h) mVarB)) != null) {
                f name2 = hVar.getName();
                t.d(name2, "getName(...)");
                return bVarN.d(name2);
            }
        }
        return null;
    }

    public static final gb.c o(m mVar) {
        t.e(mVar, "<this>");
        gb.c cVarN = kb.i.n(mVar);
        t.d(cVarN, "getFqNameSafe(...)");
        return cVarN;
    }

    public static final gb.d p(m mVar) {
        t.e(mVar, "<this>");
        gb.d dVarM = kb.i.m(mVar);
        t.d(dVarM, "getFqName(...)");
        return dVarM;
    }

    public static final a0 q(ca.e eVar) {
        q1 q1VarF0 = eVar != null ? eVar.F0() : null;
        if (q1VarF0 instanceof a0) {
            return (a0) q1VarF0;
        }
        return null;
    }

    public static final g r(h0 h0Var) {
        t.e(h0Var, "<this>");
        g0.a(h0Var.u0(zb.h.a()));
        return g.a.f24641a;
    }

    public static final h0 s(m mVar) {
        t.e(mVar, "<this>");
        h0 h0VarG = kb.i.g(mVar);
        t.d(h0VarG, "getContainingModule(...)");
        return h0VarG;
    }

    public static final i0 t(ca.e eVar) {
        q1 q1VarF0 = eVar != null ? eVar.F0() : null;
        if (q1VarF0 instanceof i0) {
            return (i0) q1VarF0;
        }
        return null;
    }

    public static final h u(m mVar) {
        t.e(mVar, "<this>");
        return k.w(v(mVar), 1);
    }

    public static final h v(m mVar) {
        t.e(mVar, "<this>");
        return k.n(mVar, ob.b.f14932p);
    }

    public static final ca.b w(ca.b bVar) {
        t.e(bVar, "<this>");
        if (!(bVar instanceof x0)) {
            return bVar;
        }
        y0 y0VarH0 = ((x0) bVar).H0();
        t.d(y0VarH0, "getCorrespondingProperty(...)");
        return y0VarH0;
    }

    public static final ca.e x(ca.e eVar) {
        t.e(eVar, "<this>");
        for (r0 r0Var : (java.lang.Iterable<r0>) eVar.w().T0().c()) {
            if (!i.c0(r0Var)) {
                ca.h hVarD = r0Var.T0().d();
                if (kb.i.w(hVarD)) {
                    t.c(hVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    return (ca.e) hVarD;
                }
            }
        }
        return null;
    }

    public static final boolean y(h0 h0Var) {
        t.e(h0Var, "<this>");
        g0.a(h0Var.u0(zb.h.a()));
        return false;
    }

    public static final h z(ca.b bVar, boolean z10) {
        t.e(bVar, "<this>");
        if (z10) {
            bVar = bVar.a();
        }
        h hVarS = k.s(bVar);
        Collection collectionF = bVar.f();
        t.d(collectionF, "getOverriddenDescriptors(...)");
        return k.L(hVarS, k.C(u.U(collectionF), new d(z10)));
    }
}
