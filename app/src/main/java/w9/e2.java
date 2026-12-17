package w9;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e2 implements t9.j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f22172f = {m9.p0.g(new m9.g0(e2.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0)), m9.p0.g(new m9.g0(e2.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0 f22173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t9.j.a f22175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l3.a f22176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l3.a f22177e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements Type {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Type[] f22178p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f22179q;

        public a(Type[] typeArr) {
            m9.t.e(typeArr, "types");
            this.f22178p = typeArr;
            this.f22179q = Arrays.hashCode(typeArr);
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Arrays.equals(this.f22178p, ((a) obj).f22178p);
        }

        @Override // java.lang.reflect.Type
        public String getTypeName() {
            return z8.n.j0(this.f22178p, ", ", "[", "]", 0, null, null, 56, null);
        }

        public int hashCode() {
            return this.f22179q;
        }

        public String toString() {
            return getTypeName();
        }
    }

    public e2(c0 c0Var, int i10, t9.j.a aVar, l9.a aVar2) {
        m9.t.e(c0Var, "callable");
        m9.t.e(aVar, "kind");
        m9.t.e(aVar2, "computeDescriptor");
        this.f22173a = c0Var;
        this.f22174b = i10;
        this.f22175c = aVar;
        this.f22176d = l3.c(aVar2);
        this.f22177e = l3.c(new c2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type c(e2 e2Var) {
        List listA0;
        ca.v0 v0VarI = e2Var.i();
        if ((v0VarI instanceof ca.b1) && m9.t.a(y3.i(e2Var.f22173a.b0()), v0VarI) && e2Var.f22173a.b0().k() == ca.b.a.FAKE_OVERRIDE) {
            ca.m mVarB = e2Var.f22173a.b0().b();
            m9.t.c(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Class clsQ = y3.q((ca.e) mVarB);
            if (clsQ != null) {
                return clsQ;
            }
            throw new i3("Cannot determine receiver Java type of inherited declaration: " + v0VarI);
        }
        x9.h hVarS = e2Var.f22173a.S();
        if (!(hVarS instanceof x9.n)) {
            if (!(hVarS instanceof x9.n.b)) {
                return (Type) hVarS.a().get(e2Var.getIndex());
            }
            Class[] clsArr = (Class[]) ((Collection) ((x9.n.b) hVarS).h().get(e2Var.getIndex())).toArray(new Class[0]);
            return e2Var.g((Type[]) Arrays.copyOf(clsArr, clsArr.length));
        }
        if (e2Var.f22173a.Z()) {
            x9.n nVar = (x9.n) hVarS;
            s9.f fVarH = nVar.h(e2Var.getIndex() + 1);
            int iJ = nVar.h(0).j() + 1;
            listA0 = z8.u.A0(nVar.a(), new s9.f(fVarH.h() - iJ, fVarH.j() - iJ));
        } else {
            x9.n nVar2 = (x9.n) hVarS;
            listA0 = z8.u.A0(nVar2.a(), nVar2.h(e2Var.getIndex()));
        }
        Type[] typeArr = (Type[]) listA0.toArray(new Type[0]);
        return e2Var.g((Type[]) Arrays.copyOf(typeArr, typeArr.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(e2 e2Var) {
        return y3.e(e2Var.i());
    }

    private final Type g(Type... typeArr) {
        int length = typeArr.length;
        if (length != 0) {
            return length != 1 ? new a(typeArr) : (Type) z8.n.p0(typeArr);
        }
        throw new k9.b("Expected at least 1 type for compound type");
    }

    private final ca.v0 i() {
        Object objC = this.f22176d.c(this, f22172f[0]);
        m9.t.d(objC, "getValue(...)");
        return (ca.v0) objC;
    }

    @Override // t9.j
    public boolean a() {
        ca.v0 v0VarI = i();
        return (v0VarI instanceof ca.s1) && ((ca.s1) v0VarI).m0() != null;
    }

    @Override // t9.j
    public boolean b() {
        ca.v0 v0VarI = i();
        ca.s1 s1Var = v0VarI instanceof ca.s1 ? (ca.s1) v0VarI : null;
        if (s1Var != null) {
            return ob.e.f(s1Var);
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        return m9.t.a(this.f22173a, e2Var.f22173a) && getIndex() == e2Var.getIndex();
    }

    @Override // t9.j
    public int getIndex() {
        return this.f22174b;
    }

    @Override // t9.j
    public String getName() {
        ca.v0 v0VarI = i();
        ca.s1 s1Var = v0VarI instanceof ca.s1 ? (ca.s1) v0VarI : null;
        if (s1Var == null || s1Var.b().L()) {
            return null;
        }
        gb.f name = s1Var.getName();
        m9.t.d(name, "getName(...)");
        if (name.m()) {
            return null;
        }
        return name.f();
    }

    @Override // t9.j
    public t9.o getType() {
        yb.r0 type = i().getType();
        m9.t.d(type, "getType(...)");
        return new d3(type, new d2(this));
    }

    public final c0 h() {
        return this.f22173a;
    }

    public int hashCode() {
        return (this.f22173a.hashCode() * 31) + getIndex();
    }

    @Override // t9.j
    public t9.j.a k() {
        return this.f22175c;
    }

    public String toString() {
        return t3.f22333a.v(this);
    }
}
