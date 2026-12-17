package w9;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.text.Typography;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q2 extends c0 implements t9.k {
    public static final b C = new b(null);
    private static final Object D = new Object();
    private final y8.o A;
    private final l3.a B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final g1 f22307w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f22308x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final String f22309y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Object f22310z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a extends c0 implements t9.f, t9.k.a {
        @Override // w9.c0
        public g1 T() {
            return f().T();
        }

        @Override // w9.c0
        public x9.h U() {
            return null;
        }

        @Override // w9.c0
        public boolean Z() {
            return f().Z();
        }

        public abstract ca.x0 b0();

        /* JADX INFO: renamed from: c0 */
        public abstract q2 f();

        @Override // t9.b
        public boolean x() {
            return b0().x();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class c extends a implements t9.k.b {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        static final /* synthetic */ t9.k[] f22311y = {m9.p0.g(new m9.g0(c.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", 0))};

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final l3.a f22312w = l3.c(new r2(this));

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final y8.o f22313x = y8.p.b(y8.s.PUBLICATION, new s2(this));

        /* JADX INFO: Access modifiers changed from: private */
        public static final x9.h f0(c cVar) {
            return v2.b(cVar, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ca.z0 g0(c cVar) {
            ca.z0 z0VarD = cVar.f().b0().d();
            if (z0VarD != null) {
                return z0VarD;
            }
            fa.l0 l0VarD = kb.h.d(cVar.f().b0(), da.h.f9348e.b());
            m9.t.d(l0VarD, "createDefaultGetter(...)");
            return l0VarD;
        }

        @Override // w9.c0
        public x9.h S() {
            return (x9.h) this.f22313x.getValue();
        }

        public boolean equals(Object obj) {
            return (obj instanceof c) && m9.t.a(f(), ((c) obj).f());
        }

        @Override // t9.b
        public String getName() {
            return "<get-" + f().getName() + Typography.greater;
        }

        @Override // w9.q2.a
        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public ca.z0 b0() {
            Object objC = this.f22312w.c(this, f22311y[0]);
            m9.t.d(objC, "getValue(...)");
            return (ca.z0) objC;
        }

        public int hashCode() {
            return f().hashCode();
        }

        public String toString() {
            return "getter of " + f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class d extends a implements t9.g.a {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        static final /* synthetic */ t9.k[] f22314y = {m9.p0.g(new m9.g0(d.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", 0))};

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final l3.a f22315w = l3.c(new t2(this));

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final y8.o f22316x = y8.p.b(y8.s.PUBLICATION, new u2(this));

        /* JADX INFO: Access modifiers changed from: private */
        public static final x9.h f0(d dVar) {
            return v2.b(dVar, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ca.a1 g0(d dVar) {
            ca.a1 a1VarJ = dVar.f().b0().j();
            if (a1VarJ != null) {
                return a1VarJ;
            }
            ca.y0 y0VarB0 = dVar.f().b0();
            da.h.a aVar = da.h.f9348e;
            fa.m0 m0VarE = kb.h.e(y0VarB0, aVar.b(), aVar.b());
            m9.t.d(m0VarE, "createDefaultSetter(...)");
            return m0VarE;
        }

        @Override // w9.c0
        public x9.h S() {
            return (x9.h) this.f22316x.getValue();
        }

        public boolean equals(Object obj) {
            return (obj instanceof d) && m9.t.a(f(), ((d) obj).f());
        }

        @Override // t9.b
        public String getName() {
            return "<set-" + f().getName() + Typography.greater;
        }

        @Override // w9.q2.a
        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
        public ca.a1 b0() {
            Object objC = this.f22315w.c(this, f22314y[0]);
            m9.t.d(objC, "getValue(...)");
            return (ca.a1) objC;
        }

        public int hashCode() {
            return f().hashCode();
        }

        public String toString() {
            return "setter of " + f();
        }
    }

    private q2(g1 g1Var, String str, String str2, ca.y0 y0Var, Object obj) {
        this.f22307w = g1Var;
        this.f22308x = str;
        this.f22309y = str2;
        this.f22310z = obj;
        this.A = y8.p.b(y8.s.PUBLICATION, new o2(this));
        l3.a aVarB = l3.b(y0Var, new p2(this));
        m9.t.d(aVarB, "lazySoft(...)");
        this.B = aVarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.y0 b0(q2 q2Var) {
        return q2Var.T().r(q2Var.getName(), q2Var.f22309y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Field c0(q2 q2Var) {
        Class<?> enclosingClass;
        p pVarF = u3.f22340a.f(q2Var.b0());
        if (!(pVarF instanceof p.c)) {
            if (pVarF instanceof p.a) {
                return ((p.a) pVarF).b();
            }
            if ((pVarF instanceof p.b) || (pVarF instanceof p.d)) {
                return null;
            }
            throw new y8.t();
        }
        p.c cVar = (p.c) pVarF;
        ca.y0 y0VarB = cVar.b();
        fb.d.a aVarD = fb.h.d(fb.h.f10520a, cVar.e(), cVar.d(), cVar.g(), false, 8, null);
        if (aVarD == null) {
            return null;
        }
        if (qa.o.e(y0VarB) || fb.h.f(cVar.e())) {
            enclosingClass = q2Var.T().e().getEnclosingClass();
        } else {
            ca.m mVarB = y0VarB.b();
            enclosingClass = mVarB instanceof ca.e ? y3.q((ca.e) mVarB) : q2Var.T().e();
        }
        if (enclosingClass == null) {
            return null;
        }
        try {
            return enclosingClass.getDeclaredField(aVarD.e());
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    @Override // w9.c0
    public x9.h S() {
        return j0().S();
    }

    @Override // w9.c0
    public g1 T() {
        return this.f22307w;
    }

    @Override // w9.c0
    public x9.h U() {
        return j0().U();
    }

    @Override // w9.c0
    public boolean Z() {
        return this.f22310z != m9.f.f14402v;
    }

    public boolean equals(Object obj) {
        q2 q2VarD = y3.d(obj);
        return q2VarD != null && m9.t.a(T(), q2VarD.T()) && m9.t.a(getName(), q2VarD.getName()) && m9.t.a(this.f22309y, q2VarD.f22309y) && m9.t.a(this.f22310z, q2VarD.f22310z);
    }

    protected final Member f0() {
        if (!b0().Q()) {
            return null;
        }
        p pVarF = u3.f22340a.f(b0());
        if (pVarF instanceof p.c) {
            p.c cVar = (p.c) pVarF;
            if (cVar.f().E()) {
                eb.a.c cVarZ = cVar.f().z();
                if (!cVarZ.z() || !cVarZ.y()) {
                    return null;
                }
                return T().q(cVar.d().getString(cVarZ.x()), cVar.d().getString(cVarZ.w()));
            }
        }
        return k0();
    }

    public final Object g0() {
        return x9.o.h(this.f22310z, b0());
    }

    @Override // t9.b
    public String getName() {
        return this.f22308x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final <T extends Throwable> Object h0(Member member, Object obj, Object obj2) throws u9.b, T {
        try {
            Object obj3 = D;
            if ((obj == obj3 || obj2 == obj3) && b0().n0() == null) {
                String message = new StringBuilder().append('\'').append((Object) this).append("' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead").toString();
                throw new RuntimeException(message);
            }
            Object objG0 = Z() ? g0() : obj;
            if (objG0 == obj3) {
                objG0 = null;
            }
            if (!Z()) {
                obj = obj2;
            }
            if (obj == obj3) {
                obj = null;
            }
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(v9.a.a(this));
            }
            if (member == null) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(objG0);
            }
            if (!(member instanceof Method)) {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
            int length = ((Method) member).getParameterTypes().length;
            if (length == 0) {
                return ((Method) member).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) member;
                if (objG0 == null) {
                    Class<?> cls = ((Method) member).getParameterTypes()[0];
                    m9.t.d(cls, "get(...)");
                    objG0 = y3.g(cls);
                }
                return method.invoke(null, objG0);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) member;
            if (obj == null) {
                Class<?> cls2 = ((Method) member).getParameterTypes()[1];
                m9.t.d(cls2, "get(...)");
                obj = y3.g(cls2);
            }
            return method2.invoke(null, objG0, obj);
        } catch (IllegalAccessException e10) {
            throw new u9.b(e10);
        } catch (java.lang.reflect.InvocationTargetException failure) {
            throw (T) failure;
        }
    }

    public int hashCode() {
        return (((T().hashCode() * 31) + getName().hashCode()) * 31) + this.f22309y.hashCode();
    }

    @Override // w9.c0
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public ca.y0 b0() {
        Object objB = this.B.b();
        m9.t.d(objB, "invoke(...)");
        return (ca.y0) objB;
    }

    public abstract c j0();

    public final Field k0() {
        return (Field) this.A.getValue();
    }

    public final String l0() {
        return this.f22309y;
    }

    public String toString() {
        return t3.f22333a.w(this);
    }

    @Override // t9.b
    public boolean x() {
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q2(g1 g1Var, String str, String str2, Object obj) {
        this(g1Var, str, str2, null, obj);
        m9.t.e(g1Var, "container");
        m9.t.e(str, "name");
        m9.t.e(str2, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private static <T> T __r808RequireParameter(T value, String name) {
        m9.t.e(value, name);
        return value;
    }

    private static String __r808DescriptorName(ca.y0 descriptor) {
        m9.t.e(descriptor, "descriptor");
        String value = descriptor.getName().f();
        m9.t.d(value, "asString(...)");
        return value;
    }

    public q2(g1 g1Var, ca.y0 y0Var) {
        this(__r808RequireParameter(g1Var, "container"), __r808DescriptorName(y0Var),
                u3.f22340a.f(y0Var).a(), y0Var, m9.f.f14402v);
    }
}
