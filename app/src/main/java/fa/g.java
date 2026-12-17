package fa;

import ca.g1;
import ca.k1;
import ca.l1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import yb.c1;
import yb.i2;
import yb.l2;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends n implements k1 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f10347y = {m9.p0.g(new m9.g0(g.class, "constructors", "getConstructors()Ljava/util/Collection;", 0))};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final xb.n f10348t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ca.u f10349u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final xb.i f10350v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f10351w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final a f10352x;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements u1 {
        final g a;

        a(g gVar) {
            this.a = gVar;
        }

        @Override // yb.u1
        public List a() {
            return this.a.X0();
        }

        @Override // yb.u1
        public u1 b(zb.g gVar) {
            m9.t.e(gVar, "kotlinTypeRefiner");
            return this;
        }

        @Override // yb.u1
        public Collection c() {
            Collection collectionC = d().j0().T0().c();
            m9.t.d(collectionC, "getSupertypes(...)");
            return collectionC;
        }

        @Override // yb.u1
        public boolean e() {
            return true;
        }

        @Override // yb.u1
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public k1 d() {
            return this.a;
        }

        @Override // yb.u1
        public z9.i i() {
            return ob.e.m(d());
        }

        public String toString() {
            return "[typealias " + d().getName().f() + ']';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(xb.n nVar, ca.m mVar, da.h hVar, gb.f fVar, g1 g1Var, ca.u uVar) {
        super(mVar, hVar, fVar, g1Var);
        m9.t.e(nVar, "storageManager");
        m9.t.e(mVar, "containingDeclaration");
        m9.t.e(hVar, "annotations");
        m9.t.e(fVar, "name");
        m9.t.e(g1Var, "sourceElement");
        m9.t.e(uVar, "visibilityImpl");
        this.f10348t = nVar;
        this.f10349u = uVar;
        this.f10350v = nVar.f(new d(this));
        this.f10352x = new a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1 T0(g gVar, zb.g gVar2) {
        ca.h hVarF = gVar2.f(gVar);
        if (hVarF != null) {
            return hVarF.w();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection U0(g gVar) {
        return gVar.W0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public static final Boolean Z0(g gVar, l2 l2Var) {
        boolean z10;
        m9.t.b(l2Var);
        if (yb.v0.a(l2Var)) {
            z10 = false;
        } else {
            ca.h hVarD = l2Var.T0().d();
            if (!(hVarD instanceof l1) || m9.t.a(((l1) hVarD).b(), gVar)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }

    @Override // ca.d0
    public boolean D() {
        return false;
    }

    @Override // ca.d0
    public boolean K0() {
        return false;
    }

    @Override // ca.d0
    public boolean O() {
        return false;
    }

    @Override // ca.i
    public boolean P() {
        return i2.c(j0(), new e(this));
    }

    protected final c1 S0() {
        rb.k kVarJ0;
        ca.e eVarV = v();
        if (eVarV == null || (kVarJ0 = eVarV.J0()) == null) {
            kVarJ0 = rb.k.b.f17382b;
        }
        c1 c1VarU = i2.u(this, kVarJ0, new f(this));
        m9.t.d(c1VarU, "makeUnsubstitutedType(...)");
        return c1VarU;
    }

    @Override // fa.n, fa.m, ca.m
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public k1 a() {
        ca.p pVarA = super.a();
        m9.t.c(pVarA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return (k1) pVarA;
    }

    public final Collection W0() {
        ca.e eVarV = v();
        if (eVarV == null) {
            return z8.u.l();
        }
        Collection<ca.d> collectionR = eVarV.r();
        m9.t.d(collectionR, "getConstructors(...)");
        ArrayList arrayList = new ArrayList();
        for (ca.d dVar : collectionR) {
            s0.a aVar = s0.X;
            xb.n nVar = this.f10348t;
            m9.t.b(dVar);
            q0 q0VarB = aVar.b(nVar, this, dVar);
            if (q0VarB != null) {
                arrayList.add(q0VarB);
            }
        }
        return arrayList;
    }

    protected abstract List X0();

    public final void Y0(List list) {
        m9.t.e(list, "declaredTypeParameters");
        this.f10351w = list;
    }

    @Override // ca.d0, ca.q
    public ca.u h() {
        return this.f10349u;
    }

    protected final xb.n k0() {
        return this.f10348t;
    }

    @Override // ca.h
    public u1 o() {
        return this.f10352x;
    }

    @Override // ca.m
    public Object s0(ca.o oVar, Object obj) {
        m9.t.e(oVar, "visitor");
        return oVar.i(this, obj);
    }

    @Override // fa.m
    public String toString() {
        return "typealias " + getName().f();
    }

    @Override // ca.i
    public List z() {
        List list = this.f10351w;
        if (list != null) {
            return list;
        }
        m9.t.r("declaredTypeParametersImpl");
        return null;
    }
}
