package w9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g3 implements t9.p, b1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f22227s = {m9.p0.g(new m9.g0(g3.class, "upperBounds", "getUpperBounds()Ljava/util/List;", 0)), m9.p0.g(new m9.g0(g3.class, "container", "getContainer()Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", 0))};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ca.l1 f22228p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final l3.a f22229q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l3.a f22230r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22231a;

        static {
            int[] iArr = new int[yb.m2.values().length];
            try {
                iArr[yb.m2.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yb.m2.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[yb.m2.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f22231a = iArr;
        }
    }

    public g3(h3 h3Var, ca.l1 l1Var) {
        m9.t.e(l1Var, "descriptor");
        this.f22228p = l1Var;
        this.f22229q = l3.c(new e3(this));
        this.f22230r = l3.c(new f3(h3Var, this));
    }

    static h3 f(h3 h3Var, g3 g3Var) {
        return g(h3Var, g3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final h3 g(h3 h3Var, g3 g3Var) {
        f0 f0VarK;
        Object objS0;
        if (h3Var != null) {
            return h3Var;
        }
        ca.m mVarB = g3Var.a().b();
        m9.t.d(mVarB, "getContainingDeclaration(...)");
        if (mVarB instanceof ca.e) {
            objS0 = g3Var.k((ca.e) mVarB);
        } else {
            if (!(mVarB instanceof ca.b)) {
                throw new i3("Unknown type parameter container: " + mVarB);
            }
            ca.m mVarB2 = ((ca.b) mVarB).b();
            m9.t.d(mVarB2, "getContainingDeclaration(...)");
            if (mVarB2 instanceof ca.e) {
                f0VarK = g3Var.k((ca.e) mVarB2);
            } else {
                wb.t tVar = mVarB instanceof wb.t ? (wb.t) mVarB : null;
                if (tVar == null) {
                    throw new i3("Non-class callable descriptor must be deserialized: " + mVarB);
                }
                t9.c cVarE = k9.a.e(g3Var.i(tVar));
                m9.t.c(cVarE, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                f0VarK = (f0) cVarE;
            }
            objS0 = mVarB.s0(new k(f0VarK), y8.n0.f23721a);
        }
        return (h3) objS0;
    }

    private final h3 h() {
        Object objC = this.f22230r.c(this, f22227s[1]);
        m9.t.d(objC, "getValue(...)");
        return (h3) objC;
    }

    private final Class i(wb.t tVar) {
        Class clsE;
        wb.s sVarF0 = tVar.f0();
        za.r rVar = sVarF0 instanceof za.r ? (za.r) sVarF0 : null;
        za.x xVarG = rVar != null ? rVar.g() : null;
        ha.f fVar = xVarG instanceof ha.f ? (ha.f) xVarG : null;
        if (fVar != null && (clsE = fVar.e()) != null) {
            return clsE;
        }
        throw new i3("Container of deserialized member is not resolved: " + tVar);
    }

    private final f0 k(ca.e eVar) {
        Class clsQ = y3.q(eVar);
        f0 f0Var = (f0) (clsQ != null ? k9.a.e(clsQ) : null);
        if (f0Var != null) {
            return f0Var;
        }
        throw new i3("Type parameter container is not resolved: " + eVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final List l(g3 g3Var) {
        List upperBounds = g3Var.a().getUpperBounds();
        m9.t.d(upperBounds, "getUpperBounds(...)");
        ArrayList arrayList = new ArrayList(z8.u.w(upperBounds, 10));
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(new d3((yb.r0) it.next(), null, 2, null));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g3)) {
            return false;
        }
        g3 g3Var = (g3) obj;
        return m9.t.a(h(), g3Var.h()) && m9.t.a(getName(), g3Var.getName());
    }

    @Override // t9.p
    public String getName() {
        String strF = a().getName().f();
        m9.t.d(strF, "asString(...)");
        return strF;
    }

    @Override // t9.p
    public List getUpperBounds() {
        Object objC = this.f22229q.c(this, f22227s[0]);
        m9.t.d(objC, "getValue(...)");
        return (List) objC;
    }

    public int hashCode() {
        return (h().hashCode() * 31) + getName().hashCode();
    }

    @Override // w9.b1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public ca.l1 a() {
        return this.f22228p;
    }

    @Override // t9.p
    public t9.r t() {
        int i10 = a.f22231a[a().t().ordinal()];
        if (i10 == 1) {
            return t9.r.INVARIANT;
        }
        if (i10 == 2) {
            return t9.r.IN;
        }
        if (i10 == 3) {
            return t9.r.OUT;
        }
        throw new y8.t();
    }

    public String toString() {
        return m9.w0.f14433p.a(this);
    }
}
