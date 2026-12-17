package ia;

import ca.v1;
import ca.w1;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import m9.t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends u implements j, a0, xa.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f12001a;

    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
        throw (T) failure;
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class a extends m9.q implements l9.l {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f12002y = new a();

        a() {
            super(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final Boolean y(Member member) {
            m9.t.e(member, "p0");
            return Boolean.valueOf(member.isSynthetic());
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return y((java.lang.reflect.Member) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class b extends m9.q implements l9.l {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final b f12003y = new b();

        b() {
            super(1, t.class, "<init>", "<init>(Ljava/lang/reflect/Constructor;)V", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final t y(Constructor constructor) {
            m9.t.e(constructor, "p0");
            return new t(constructor);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return y((java.lang.reflect.Constructor) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class c extends m9.q implements l9.l {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final c f12004y = new c();

        c() {
            super(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final Boolean y(Member member) {
            m9.t.e(member, "p0");
            return Boolean.valueOf(member.isSynthetic());
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return y((java.lang.reflect.Member) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class d extends m9.q implements l9.l {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final d f12005y = new d();

        d() {
            super(1, w.class, "<init>", "<init>(Ljava/lang/reflect/Field;)V", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final w y(Field field) {
            m9.t.e(field, "p0");
            return new w(field);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return y((java.lang.reflect.Field) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class e extends m9.q implements l9.l {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final e f12006y = new e();

        e() {
            super(1, z.class, "<init>", "<init>(Ljava/lang/reflect/Method;)V", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final z y(Method method) {
            m9.t.e(method, "p0");
            return new z(method);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return y((java.lang.reflect.Method) obj);
        }
    }

    public q(Class cls) {
        m9.t.e(cls, "klass");
        this.f12001a = cls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T(Class cls) {
        String simpleName = cls.getSimpleName();
        m9.t.d(simpleName, "getSimpleName(...)");
        return simpleName.length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gb.f U(Class cls) {
        String simpleName = cls.getSimpleName();
        if (!gb.f.n(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return gb.f.l(simpleName);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V(q qVar, Method method) {
        if (method.isSynthetic()) {
            return false;
        }
        if (!qVar.D()) {
            return true;
        }
        m9.t.b(method);
        return !qVar.f0(method);
    }

    private final boolean f0(Method method) {
        String name = method.getName();
        if (m9.t.a(name, "values")) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            m9.t.d(parameterTypes, "getParameterTypes(...)");
            return parameterTypes.length == 0;
        }
        if (m9.t.a(name, "valueOf")) {
            return Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
        }
        return false;
    }

    @Override // xa.g
    public boolean D() {
        return this.f12001a.isEnum();
    }

    @Override // xa.g
    public boolean G() {
        Boolean boolF;
        try {
            boolF = ia.b.f11959a.f(this.f12001a);
        } catch (IllegalAccessException | InvocationTargetException exception) {
            throw throwUnchecked(exception);
        }
        if (boolF != null) {
            return boolF.booleanValue();
        }
        return false;
    }

    @Override // xa.g
    public boolean J() {
        return this.f12001a.isInterface();
    }

    @Override // xa.s
    public boolean K() {
        return Modifier.isAbstract(getModifiers());
    }

    @Override // xa.g
    public xa.d0 L() {
        return null;
    }

    @Override // xa.s
    public boolean S() {
        return Modifier.isStatic(getModifiers());
    }

    @Override // xa.g
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public List r() {
        Constructor<?>[] declaredConstructors = this.f12001a.getDeclaredConstructors();
        m9.t.d(declaredConstructors, "getDeclaredConstructors(...)");
        return kc.k.O(kc.k.H(kc.k.y(z8.n.G(declaredConstructors), a.f12002y), b.f12003y));
    }

    @Override // ia.j
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public Class y() {
        return this.f12001a;
    }


    @Override // xa.g
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public List F() {
        Field[] declaredFields = this.f12001a.getDeclaredFields();
        m9.t.d(declaredFields, "getDeclaredFields(...)");
        return kc.k.O(kc.k.H(kc.k.y(z8.n.G(declaredFields), c.f12004y), d.f12005y));
    }

    @Override // xa.g
    public Collection c() {
        if (m9.t.a(this.f12001a, Object.class)) {
            return z8.u.l();
        }
        t0 t0Var = new t0(2);
        Type genericSuperclass = this.f12001a.getGenericSuperclass();
        t0Var.a(genericSuperclass != null ? genericSuperclass : Object.class);
        t0Var.b(this.f12001a.getGenericInterfaces());
        List listO = z8.u.o(t0Var.d(new Type[t0Var.c()]));
        ArrayList arrayList = new ArrayList(z8.u.w(listO, 10));
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add(new s((Type) it.next()));
        }
        return arrayList;
    }

    @Override // xa.g
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public List N() {
        Class<?>[] declaredClasses = this.f12001a.getDeclaredClasses();
        m9.t.d(declaredClasses, "getDeclaredClasses(...)");
        return kc.k.O(kc.k.I(kc.k.y(z8.n.G(declaredClasses), n.f11998p), o.f11999p));
    }

    @Override // xa.g
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public List P() {
        Method[] declaredMethods = this.f12001a.getDeclaredMethods();
        m9.t.d(declaredMethods, "getDeclaredMethods(...)");
        return kc.k.O(kc.k.H(kc.k.x(z8.n.G(declaredMethods), new p(this)), e.f12006y));
    }

    @Override // xa.g
    public gb.c e() {
        return f.e(this.f12001a).a();
    }

    @Override // xa.g
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public q k() {
        Class<?> declaringClass = this.f12001a.getDeclaringClass();
        if (declaringClass != null) {
            return new q(declaringClass);
        }
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof q) && m9.t.a(this.f12001a, ((q) obj).f12001a);
    }


    @Override // ia.a0
    public int getModifiers() {
        return this.f12001a.getModifiers();
    }

    @Override // xa.t
    public gb.f getName() {
        if (!this.f12001a.isAnonymousClass()) {
            gb.f fVarL = gb.f.l(this.f12001a.getSimpleName());
            m9.t.b(fVarL);
            return fVarL;
        }
        String name = this.f12001a.getName();
        m9.t.d(name, "getName(...)");
        gb.f fVarL2 = gb.f.l(lc.p.F0(name, ".", null, 2, null));
        m9.t.b(fVarL2);
        return fVarL2;
    }

    @Override // xa.z
    public List getTypeParameters() {
        TypeVariable[] typeParameters = this.f12001a.getTypeParameters();
        m9.t.d(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new f0(typeVariable));
        }
        return arrayList;
    }

    @Override // xa.s
    public w1 h() {
        int modifiers = getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return v1.h.f7213c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return v1.e.f7210c;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? ga.c.f10902c : ga.b.f10901c;
        }
        return ga.a.f10900c;
    }

    public int hashCode() {
        return this.f12001a.hashCode();
    }

    @Override // xa.g
    public Collection m() {
        Object[] objArrD = ia.b.f11959a.d(this.f12001a);
        if (objArrD == null) {
            objArrD = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArrD.length);
        for (Object obj : objArrD) {
            arrayList.add(new d0(obj));
        }
        return arrayList;
    }

    @Override // xa.d
    public boolean n() {
        return false;
    }

    @Override // xa.s
    public boolean p() {
        return Modifier.isFinal(getModifiers());
    }

    @Override // xa.g
    public boolean s() {
        return this.f12001a.isAnnotation();
    }

    public String toString() {
        return q.class.getName() + ": " + this.f12001a;
    }

    @Override // xa.g
    public boolean u() {
        Boolean boolE;
        try {
            boolE = ia.b.f11959a.e(this.f12001a);
        } catch (IllegalAccessException | InvocationTargetException exception) {
            throw throwUnchecked(exception);
        }
        if (boolE != null) {
            return boolE.booleanValue();
        }
        return false;
    }

    @Override // xa.g
    public boolean w() {
        return false;
    }

    @Override // ia.j, xa.d
    public g b(gb.c cVar) {
        Annotation[] declaredAnnotations;
        m9.t.e(cVar, "fqName");
        AnnotatedElement annotatedElementY = y();
        if (annotatedElementY == null || (declaredAnnotations = annotatedElementY.getDeclaredAnnotations()) == null) {
            return null;
        }
        return k.a(declaredAnnotations, cVar);
    }

    @Override // ia.j, xa.d
    public List getAnnotations() {
        Annotation[] declaredAnnotations;
        List listB;
        AnnotatedElement annotatedElementY = y();
        return (annotatedElementY == null || (declaredAnnotations = annotatedElementY.getDeclaredAnnotations()) == null || (listB = k.b(declaredAnnotations)) == null) ? z8.u.l() : listB;
    }
}
