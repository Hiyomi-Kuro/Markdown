package w9;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d3 extends w9.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f22162f = {m9.p0.g(new m9.g0(d3.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0)), m9.p0.g(new m9.g0(d3.class, "arguments", "getArguments()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yb.r0 f22163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l3.a f22165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l3.a f22166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l3.a f22167e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22168a;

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
            f22168a = iArr;
        }
    }

    public d3(yb.r0 r0Var, l9.a aVar, boolean z10) {
        m9.t.e(r0Var, "type");
        this.f22163a = r0Var;
        this.f22164b = z10;
        l3.a aVarC = null;
        l3.a aVar2 = aVar instanceof l3.a ? (l3.a) aVar : null;
        if (aVar2 != null) {
            aVarC = aVar2;
        } else if (aVar != null) {
            aVarC = l3.c(aVar);
        }
        this.f22165c = aVarC;
        this.f22166d = l3.c(new z2(this));
        this.f22167e = l3.c(new a3(this, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o(d3 d3Var, l9.a aVar) {
        t9.q qVarD;
        List listR0 = d3Var.f22163a.R0();
        if (listR0.isEmpty()) {
            return z8.u.l();
        }
        y8.o oVarB = y8.p.b(y8.s.PUBLICATION, new b3(d3Var));
        ArrayList arrayList = new ArrayList(z8.u.w(listR0, 10));
        int i10 = 0;
        for (Object obj : listR0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                z8.u.v();
            }
            yb.a2 a2Var = (yb.a2) obj;
            if (a2Var.c()) {
                qVarD = t9.q.f19464c.c();
            } else {
                yb.r0 type = a2Var.getType();
                m9.t.d(type, "getType(...)");
                d3 d3Var2 = new d3(type, aVar == null ? null : new c3(d3Var, i10, oVarB));
                int i12 = a.f22168a[a2Var.a().ordinal()];
                if (i12 == 1) {
                    qVarD = t9.q.f19464c.d(d3Var2);
                } else if (i12 == 2) {
                    qVarD = t9.q.f19464c.a(d3Var2);
                } else {
                    if (i12 != 3) {
                        throw new y8.t();
                    }
                    qVarD = t9.q.f19464c.b(d3Var2);
                }
            }
            arrayList.add(qVarD);
            i10 = i11;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(d3 d3Var) {
        Type typeA = d3Var.a();
        m9.t.b(typeA);
        return ia.f.h(typeA);
    }

    private static final List q(y8.o oVar) {
        return (List) oVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type r(d3 d3Var, int i10, y8.o oVar) {
        Type typeA = d3Var.a();
        if (typeA instanceof Class) {
            Class cls = (Class) typeA;
            Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            m9.t.b(componentType);
            return componentType;
        }
        if (typeA instanceof GenericArrayType) {
            if (i10 == 0) {
                Type genericComponentType = ((GenericArrayType) typeA).getGenericComponentType();
                m9.t.b(genericComponentType);
                return genericComponentType;
            }
            throw new i3("Array type has been queried for a non-0th argument: " + d3Var);
        }
        if (!(typeA instanceof ParameterizedType)) {
            throw new i3("Non-generic type has been queried for arguments: " + d3Var);
        }
        Type type = (Type) q(oVar).get(i10);
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        m9.t.d(lowerBounds, "getLowerBounds(...)");
        Type type2 = (Type) z8.n.R(lowerBounds);
        if (type2 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            m9.t.d(upperBounds, "getUpperBounds(...)");
            type2 = (Type) z8.n.Q(upperBounds);
        }
        m9.t.b(type2);
        return type2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t9.d s(d3 d3Var) {
        return d3Var.t(d3Var.f22163a);
    }

    private final t9.d t(yb.r0 r0Var) {
        yb.r0 type;
        if (this.f22164b) {
            ca.h hVarD = r0Var.T0().d();
            ca.m0.b bVar = hVarD instanceof ca.m0.b ? (ca.m0.b) hVarD : null;
            if (bVar != null) {
                return new y2(ob.e.o(bVar));
            }
        }
        ca.h hVarD2 = r0Var.T0().d();
        if (!(hVarD2 instanceof ca.e)) {
            if (hVarD2 instanceof ca.l1) {
                return new g3(null, (ca.l1) hVarD2);
            }
            return null;
        }
        Class clsQ = y3.q((ca.e) hVarD2);
        if (clsQ == null) {
            return null;
        }
        if (!z9.i.d0(r0Var)) {
            if (yb.i2.l(r0Var)) {
                return new f0(clsQ);
            }
            Class clsI = ia.f.i(clsQ);
            if (clsI != null) {
                clsQ = clsI;
            }
            return new f0(clsQ);
        }
        yb.a2 a2Var = (yb.a2) z8.u.z0(r0Var.R0());
        if (a2Var == null || (type = a2Var.getType()) == null) {
            return new f0(clsQ);
        }
        t9.d dVarT = t(dc.d.B(type));
        if (dVarT != null) {
            return new f0(y3.f(k9.a.b(v9.c.a(dVarT))));
        }
        throw new i3("Cannot determine classifier for array element type: " + this);
    }

    @Override // m9.u
    public Type a() {
        l3.a aVar = this.f22165c;
        if (aVar != null) {
            return (Type) aVar.b();
        }
        return null;
    }

    @Override // w9.a
    public t9.o b() {
        yb.c1 c1VarB = yb.g1.b(this.f22163a);
        if (c1VarB != null) {
            return new d3(c1VarB, this.f22165c, true);
        }
        return null;
    }

    @Override // w9.a
    public boolean c() {
        return yb.g1.c(this.f22163a);
    }

    @Override // t9.o
    public List d() {
        Object objC = this.f22167e.c(this, f22162f[1]);
        m9.t.d(objC, "getValue(...)");
        return (List) objC;
    }

    @Override // w9.a
    public boolean e() {
        ca.h hVarD = this.f22163a.T0().d();
        ca.e eVar = hVarD instanceof ca.e ? (ca.e) hVarD : null;
        return eVar != null && ba.d.f6309a.c(eVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d3)) {
            return false;
        }
        d3 d3Var = (d3) obj;
        return m9.t.a(this.f22163a, d3Var.f22163a) && m9.t.a(f(), d3Var.f()) && m9.t.a(d(), d3Var.d());
    }

    @Override // t9.o
    public t9.d f() {
        return (t9.d) this.f22166d.c(this, f22162f[0]);
    }

    @Override // t9.o
    public boolean g() {
        return this.f22163a.U0();
    }

    @Override // w9.a
    public boolean h() {
        return z9.i.p0(this.f22163a);
    }

    public int hashCode() {
        int iHashCode = this.f22163a.hashCode() * 31;
        t9.d dVarF = f();
        return ((iHashCode + (dVarF != null ? dVarF.hashCode() : 0)) * 31) + d().hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w9.a
    public w9.a i() {
        yb.l2 l2VarW0 = this.f22163a.W0();
        l9.a aVar = null;
        if (l2VarW0 instanceof yb.i0) {
            return new d3(((yb.i0) l2VarW0).b1(), aVar, 2, null);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w9.a
    public w9.a j() {
        yb.l2 l2VarW0 = this.f22163a.W0();
        l9.a aVar = null;
        if (l2VarW0 instanceof yb.i0) {
            return new d3(((yb.i0) l2VarW0).c1(), aVar, 2, null);
        }
        return null;
    }

    public String toString() {
        return t3.f22333a.y(this);
    }

    public final yb.r0 u() {
        return this.f22163a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d3(yb.r0 r0Var, l9.a aVar) {
        this(r0Var, aVar, false);
        m9.t.e(r0Var, "type");
    }

    public /* synthetic */ d3(yb.r0 r0Var, l9.a aVar, int i10, m9.k kVar) {
        this(r0Var, (i10 & 2) != 0 ? null : aVar);
    }
}
