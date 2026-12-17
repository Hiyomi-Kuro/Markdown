package w9;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends g1 implements t9.c, b1, h3 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f22182u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Set f22183v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Class f22184s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final y8.o f22185t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class b extends g1.b {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        static final /* synthetic */ t9.k[] f22186x = {m9.p0.g(new m9.g0(b.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), m9.p0.g(new m9.g0(b.class, "annotations", "getAnnotations()Ljava/util/List;", 0)), m9.p0.g(new m9.g0(b.class, "simpleName", "getSimpleName()Ljava/lang/String;", 0)), m9.p0.g(new m9.g0(b.class, "qualifiedName", "getQualifiedName()Ljava/lang/String;", 0)), m9.p0.g(new m9.g0(b.class, "constructors", "getConstructors()Ljava/util/Collection;", 0)), m9.p0.g(new m9.g0(b.class, "nestedClasses", "getNestedClasses()Ljava/util/Collection;", 0)), m9.p0.g(new m9.g0(b.class, "typeParameters", "getTypeParameters()Ljava/util/List;", 0)), m9.p0.g(new m9.g0(b.class, "supertypes", "getSupertypes()Ljava/util/List;", 0)), m9.p0.g(new m9.g0(b.class, "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;", 0)), m9.p0.g(new m9.g0(b.class, "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;", 0)), m9.p0.g(new m9.g0(b.class, "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;", 0)), m9.p0.g(new m9.g0(b.class, "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;", 0)), m9.p0.g(new m9.g0(b.class, "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;", 0)), m9.p0.g(new m9.g0(b.class, "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;", 0)), m9.p0.g(new m9.g0(b.class, "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;", 0)), m9.p0.g(new m9.g0(b.class, "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;", 0)), m9.p0.g(new m9.g0(b.class, "allMembers", "getAllMembers()Ljava/util/Collection;", 0))};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final y8.o f22187d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final l3.a f22188e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final l3.a f22189f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final l3.a f22190g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final l3.a f22191h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final l3.a f22192i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final l3.a f22193j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final y8.o f22194k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final l3.a f22195l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final l3.a f22196m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final l3.a f22197n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final l3.a f22198o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final l3.a f22199p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final l3.a f22200q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final l3.a f22201r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final l3.a f22202s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final l3.a f22203t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final l3.a f22204u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final l3.a f22205v;

        public b() {
            super();
            y8.s sVar = y8.s.PUBLICATION;
            this.f22187d = y8.p.b(sVar, new g0(this));
            this.f22188e = l3.c(new r0(f0.this));
            this.f22189f = l3.c(new t0(f0.this));
            this.f22190g = l3.c(new u0(f0.this, this));
            this.f22191h = l3.c(new v0(f0.this));
            this.f22192i = l3.c(new w0(f0.this));
            this.f22193j = l3.c(new x0(this, f0.this));
            this.f22194k = y8.p.b(sVar, new y0(this, f0.this));
            this.f22195l = l3.c(new z0(this, f0.this));
            this.f22196m = l3.c(new a1(this, f0.this));
            this.f22197n = l3.c(new h0(f0.this, this));
            this.f22198o = l3.c(new i0(f0.this));
            this.f22199p = l3.c(new j0(f0.this));
            this.f22200q = l3.c(new k0(f0.this));
            this.f22201r = l3.c(new l0(f0.this));
            this.f22202s = l3.c(new m0(this));
            this.f22203t = l3.c(new n0(this));
            this.f22204u = l3.c(new o0(this));
            this.f22205v = l3.c(new p0(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List A(b bVar) {
            return z8.u.u0(bVar.L(), bVar.O());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List B(f0 f0Var) {
            Annotation[] annotations = f0Var.e().getAnnotations();
            m9.t.d(annotations, "getAnnotations(...)");
            ArrayList arrayList = new ArrayList();
            for (Annotation annotation : annotations) {
                if (!f0.f22183v.contains(k9.a.b(k9.a.a(annotation)).getName())) {
                    arrayList.add(annotation);
                }
            }
            return y3.s(arrayList);
        }

        private final String C(Class cls) {
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                m9.t.b(simpleName);
                return lc.p.B0(simpleName, enclosingMethod.getName() + Typography.dollar, null, 2, null);
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                m9.t.b(simpleName);
                return lc.p.A0(simpleName, Typography.dollar, null, 2, null);
            }
            m9.t.b(simpleName);
            return lc.p.B0(simpleName, enclosingConstructor.getName() + Typography.dollar, null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List D(f0 f0Var) {
            Collection collectionX = f0Var.x();
            ArrayList arrayList = new ArrayList(z8.u.w(collectionX, 10));
            Iterator it = collectionX.iterator();
            while (it.hasNext()) {
                arrayList.add(new l1(f0Var, (ca.l) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List E(b bVar) {
            return z8.u.u0(bVar.K(), bVar.L());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection F(f0 f0Var) {
            return f0Var.A(f0Var.W(), g1.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection G(f0 f0Var) {
            return f0Var.A(f0Var.X(), g1.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ca.e H(f0 f0Var) {
            gb.b bVarQ = f0Var.Q();
            ha.k kVarB = ((b) f0Var.S().getValue()).b();
            ca.e eVarB = (bVarQ.i() && f0Var.e().isAnnotationPresent(Metadata.class)) ? kVarB.a().b(bVarQ) : ca.y.b(kVarB.b(), bVarQ);
            return eVarB == null ? f0Var.O(bVarQ, kVarB) : eVarB;
        }

        private final Collection L() {
            Object objC = this.f22199p.c(this, f22186x[10]);
            m9.t.d(objC, "getValue(...)");
            return (Collection) objC;
        }

        private final Collection N() {
            Object objC = this.f22200q.c(this, f22186x[11]);
            m9.t.d(objC, "getValue(...)");
            return (Collection) objC;
        }

        private final Collection O() {
            Object objC = this.f22201r.c(this, f22186x[12]);
            m9.t.d(objC, "getValue(...)");
            return (Collection) objC;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection T(f0 f0Var) {
            return f0Var.A(f0Var.W(), g1.d.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection U(f0 f0Var) {
            return f0Var.A(f0Var.X(), g1.d.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final la.g V(b bVar) {
            ca.e eVarM = bVar.M();
            wb.m mVar = eVarM instanceof wb.m ? (wb.m) eVarM : null;
            if (mVar != null) {
                return ma.g.j(mVar.k1(), mVar.j1().g(), false, null, 6, null);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List W(b bVar, f0 f0Var) {
            la.g gVarP = bVar.P();
            if (gVarP == null) {
                Class<?>[] declaredClasses = f0Var.e().getDeclaredClasses();
                m9.t.d(declaredClasses, "getDeclaredClasses(...)");
                ArrayList arrayList = new ArrayList();
                for (Class<?> cls : declaredClasses) {
                    m9.t.b(cls);
                    t9.c cVarE = k9.a.e(cls);
                    if (cVarE != null) {
                        arrayList.add(cVarE);
                    }
                }
                return arrayList;
            }
            gb.b bVarB = j3.b(gVarP.l());
            ClassLoader classLoaderJ = ia.f.j(f0Var.e());
            List listM = gVarP.m();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listM.iterator();
            while (it.hasNext()) {
                gb.f fVarL = gb.f.l((String) it.next());
                m9.t.d(fVarL, "identifier(...)");
                Class clsO = y3.o(classLoaderJ, bVarB.d(fVarL), 0, 2, null);
                t9.c cVarE2 = clsO != null ? k9.a.e(clsO) : null;
                if (cVarE2 != null) {
                    arrayList2.add(cVarE2);
                }
            }
            return arrayList2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        private static final <T extends Throwable> Object X(b bVar, f0 f0Var) throws T {
            try {
                            la.g gVarP = bVar.P();
                            if (gVarP == null || !(la.a.a(gVarP) == la.b.OBJECT || la.a.a(gVarP) == la.b.COMPANION_OBJECT)) {
                                return null;
                            }
                            Object obj = ((la.a.a(gVarP) != la.b.COMPANION_OBJECT || z8.u.V(z9.d.f24361a.b(), j3.b(gVarP.l()).e())) ? f0Var.e().getDeclaredField("INSTANCE") : f0Var.e().getEnclosingClass().getDeclaredField(j3.c(gVarP.l()))).get(null);
                            m9.t.c(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
                            return obj;
        
            } catch (ReflectiveOperationException failure) {
                throw (T) failure;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        static Object v(b bVar, f0 f0Var) {
            return X(bVar, f0Var);
        }

        public static final String Y(f0 f0Var) {
            if (f0Var.e().isAnonymousClass()) {
                return null;
            }
            gb.b bVarQ = f0Var.Q();
            if (bVarQ.i()) {
                return null;
            }
            return bVarQ.a().a();
        }

        /* R967 B80: source form of DEX synthetic accessor f(Lw9/f0;Lw9/f0$b;)Ljava/util/List;. */
        @SuppressWarnings("unchecked")
        static <T extends Throwable> List f(f0 f0Var, b bVar) throws T {
            try {
                return Z(f0Var, bVar);
            } catch (IllegalAccessException | InvocationTargetException failure) {
                throw (T) failure;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List Z(f0 f0Var, b bVar) throws IllegalAccessException, InvocationTargetException {
            List listL;
            ClassLoader classLoaderJ = ia.f.j(f0Var.e());
            la.g gVarP = bVar.P();
            if (gVarP != null) {
                List listN = gVarP.n();
                listL = new ArrayList();
                Iterator it = listN.iterator();
                while (it.hasNext()) {
                    t9.c cVarA = j3.a(classLoaderJ, (String) it.next());
                    if (cVarA != null) {
                        listL.add(cVarA);
                    }
                }
            } else {
                ia.b bVar2 = ia.b.f11959a;
                if (m9.t.a(bVar2.f(f0Var.e()), Boolean.TRUE)) {
                    Class[] clsArrC = bVar2.c(f0Var.e());
                    if (clsArrC != null) {
                        listL = new ArrayList(clsArrC.length);
                        for (Class cls : clsArrC) {
                            listL.add(k9.a.e(cls));
                        }
                    } else {
                        listL = null;
                    }
                    if (listL == null) {
                        listL = z8.u.l();
                    }
                } else {
                    listL = z8.u.l();
                }
            }
            m9.t.c(listL, "null cannot be cast to non-null type kotlin.collections.List<kotlin.reflect.KClass<out T of kotlin.reflect.jvm.internal.KClassImpl>>");
            return listL;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String a0(f0 f0Var, b bVar) {
            if (f0Var.e().isAnonymousClass()) {
                return null;
            }
            gb.b bVarQ = f0Var.Q();
            if (bVarQ.i()) {
                return bVar.C(f0Var.e());
            }
            String strF = bVarQ.h().f();
            m9.t.d(strF, "asString(...)");
            return strF;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List b0(b bVar, f0 f0Var) {
            Collection<yb.r0> collectionC = bVar.M().o().c();
            m9.t.d(collectionC, "getSupertypes(...)");
            ArrayList arrayList = new ArrayList(collectionC.size());
            for (yb.r0 r0Var : collectionC) {
                m9.t.b(r0Var);
                arrayList.add(new d3(r0Var, new q0(r0Var, bVar, f0Var)));
            }
            if (!z9.i.v0(bVar.M())) {
                if (arrayList.isEmpty()) {
                    yb.c1 c1VarI = ob.e.m(bVar.M()).i();
                    m9.t.d(c1VarI, "getAnyType(...)");
                    arrayList.add(new d3(c1VarI, s0.f22325p));
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ca.f fVarK = kb.i.e(((d3) it.next()).u()).k();
                        m9.t.d(fVarK, "getKind(...)");
                        if (fVarK == ca.f.INTERFACE || fVarK == ca.f.ANNOTATION_CLASS) {
                        }
                    }
                    yb.c1 c1VarI2 = ob.e.m(bVar.M()).i();
                    m9.t.d(c1VarI2, "getAnyType(...)");
                    arrayList.add(new d3(c1VarI2, s0.f22325p));
                }
            }
            return ic.a.c(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Type c0(yb.r0 r0Var, b bVar, f0 f0Var) {
            ca.h hVarD = r0Var.T0().d();
            if (!(hVarD instanceof ca.e)) {
                throw new i3("Supertype not a class: " + hVarD);
            }
            Class clsQ = y3.q((ca.e) hVarD);
            if (clsQ == null) {
                throw new i3("Unsupported superclass of " + bVar + ": " + hVarD);
            }
            if (m9.t.a(f0Var.e().getSuperclass(), clsQ)) {
                Type genericSuperclass = f0Var.e().getGenericSuperclass();
                m9.t.b(genericSuperclass);
                return genericSuperclass;
            }
            Class<?>[] interfaces = f0Var.e().getInterfaces();
            m9.t.d(interfaces, "getInterfaces(...)");
            int iB0 = z8.n.b0(interfaces, clsQ);
            if (iB0 >= 0) {
                Type type = f0Var.e().getGenericInterfaces()[iB0];
                m9.t.b(type);
                return type;
            }
            throw new i3("No superclass of " + bVar + " in Java reflection for " + hVarD);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Type d0() {
            return Object.class;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List e0(b bVar, f0 f0Var) {
            List<ca.l1> listZ = bVar.M().z();
            m9.t.d(listZ, "getDeclaredTypeParameters(...)");
            ArrayList arrayList = new ArrayList(z8.u.w(listZ, 10));
            for (ca.l1 l1Var : listZ) {
                m9.t.b(l1Var);
                arrayList.add(new g3(f0Var, l1Var));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List y(b bVar) {
            return z8.u.u0(bVar.I(), bVar.J());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List z(b bVar) {
            return z8.u.u0(bVar.K(), bVar.N());
        }

        public final Collection I() {
            Object objC = this.f22202s.c(this, f22186x[13]);
            m9.t.d(objC, "getValue(...)");
            return (Collection) objC;
        }

        public final Collection J() {
            Object objC = this.f22203t.c(this, f22186x[14]);
            m9.t.d(objC, "getValue(...)");
            return (Collection) objC;
        }

        public final Collection K() {
            Object objC = this.f22198o.c(this, f22186x[9]);
            m9.t.d(objC, "getValue(...)");
            return (Collection) objC;
        }

        public final ca.e M() {
            Object objC = this.f22188e.c(this, f22186x[0]);
            m9.t.d(objC, "getValue(...)");
            return (ca.e) objC;
        }

        public final la.g P() {
            return (la.g) this.f22187d.getValue();
        }

        public final String Q() {
            return (String) this.f22191h.c(this, f22186x[3]);
        }

        public final String R() {
            return (String) this.f22190g.c(this, f22186x[2]);
        }

        public final List S() {
            Object objC = this.f22195l.c(this, f22186x[6]);
            m9.t.d(objC, "getValue(...)");
            return (List) objC;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22207a;

        static {
            int[] iArr = new int[ab.a.EnumC0013a.values().length];
            try {
                iArr[ab.a.EnumC0013a.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ab.a.EnumC0013a.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ab.a.EnumC0013a.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ab.a.EnumC0013a.SYNTHETIC_CLASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ab.a.EnumC0013a.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ab.a.EnumC0013a.CLASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f22207a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends rb.f {
        d(fa.k kVar, xb.n nVar) {
            super(nVar, kVar);
        }

        @Override // rb.f
        protected List j() {
            return z8.u.l();
        }
    }

    static {
        Set setB = y9.a.f23740a.b();
        HashSet hashSet = new HashSet();
        Iterator it = setB.iterator();
        while (it.hasNext()) {
            hashSet.add(((gb.b) it.next()).a().toString());
        }
        f22183v = hashSet;
    }

    public f0(Class cls) {
        m9.t.e(cls, "jClass");
        this.f22184s = cls;
        this.f22185t = y8.p.b(y8.s.PUBLICATION, new d0(this));
    }

    private final ca.e N(gb.b bVar, ha.k kVar) {
        fa.k kVar2 = new fa.k(new fa.p(kVar.b(), bVar.f()), bVar.h(), ca.e0.FINAL, ca.f.CLASS, z8.u.e(kVar.b().i().h().w()), ca.g1.f7161a, false, kVar.a().u());
        kVar2.Q0(new d(kVar2, kVar.a().u()), z8.x0.d(), null);
        return kVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ca.e O(gb.b bVar, ha.k kVar) {
        ab.a aVarB;
        if (e().isSynthetic()) {
            return N(bVar, kVar);
        }
        ha.f fVarA = ha.f.f11651c.a(e());
        ab.a.EnumC0013a enumC0013aC = (fVarA == null || (aVarB = fVarA.b()) == null) ? null : aVarB.c();
        switch (enumC0013aC == null ? -1 : c.f22207a[enumC0013aC.ordinal()]) {
            case UInt.MAX_VALUE /* -1 */:
            case 6:
                throw new i3("Unresolved class: " + e() + " (kind = " + enumC0013aC + ')');
            case 0:
            default:
                throw new y8.t();
            case 1:
            case 2:
            case 3:
            case 4:
                return N(bVar, kVar);
            case 5:
                throw new i3("Unknown class: " + e() + " (kind = " + enumC0013aC + ')');
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b P(f0 f0Var) {
        return f0Var.new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final gb.b Q() {
        return u3.f22340a.c(e());
    }

    private final la.g U() {
        return ((b) this.f22185t.getValue()).P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.y0 V(ub.l0 l0Var, bb.o oVar) {
        m9.t.e(l0Var, "$this$deserializeToDescriptor");
        m9.t.e(oVar, "proto");
        return l0Var.x(oVar, true);
    }

    @Override // w9.g1
    public Collection C(gb.f fVar) {
        m9.t.e(fVar, "name");
        rb.k kVarW = W();
        ka.d dVar = ka.d.FROM_REFLECTION;
        return z8.u.u0(kVarW.b(fVar, dVar), X().b(fVar, dVar));
    }

    public final la.b R() {
        la.b bVarA;
        la.g gVarU = U();
        if (gVarU != null && (bVarA = la.a.a(gVarU)) != null) {
            return bVarA;
        }
        if (e().isAnnotation()) {
            return la.b.ANNOTATION_CLASS;
        }
        if (e().isInterface()) {
            return la.b.INTERFACE;
        }
        if (e().isEnum()) {
            return la.b.ENUM_CLASS;
        }
        return e().getSuperclass().isEnum() ? la.b.ENUM_ENTRY : la.b.CLASS;
    }

    public final y8.o S() {
        return this.f22185t;
    }

    @Override // w9.b1
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public ca.e a() {
        return ((b) this.f22185t.getValue()).M();
    }

    public final rb.k W() {
        return a().w().u();
    }

    public final rb.k X() {
        rb.k kVarV = a().V();
        m9.t.d(kVarV, "getStaticScope(...)");
        return kVarV;
    }

    public final boolean Y() {
        la.g gVarU = U();
        return (gVarU != null ? gVarU.j() : null) != null;
    }

    @Override // t9.c
    public String b() {
        return ((b) this.f22185t.getValue()).Q();
    }

    @Override // t9.c
    public String c() {
        return ((b) this.f22185t.getValue()).R();
    }

    @Override // t9.c
    public boolean d(Object obj) {
        Integer numG = ia.f.g(e());
        if (numG != null) {
            return m9.v0.i(obj, numG.intValue());
        }
        Class clsK = ia.f.k(e());
        if (clsK == null) {
            clsK = e();
        }
        return clsK.isInstance(obj);
    }

    @Override // m9.h
    public Class e() {
        return this.f22184s;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f0) && m9.t.a(k9.a.c(this), k9.a.c((t9.c) obj));
    }

    @Override // t9.c
    public List getTypeParameters() {
        return ((b) this.f22185t.getValue()).S();
    }

    @Override // t9.c
    public int hashCode() {
        return k9.a.c(this).hashCode();
    }

    @Override // t9.c
    public boolean s() {
        la.g gVarU = U();
        return gVarU != null && la.a.b(gVarU);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("class ");
        gb.b bVarQ = Q();
        gb.c cVarF = bVarQ.f();
        if (cVarF.c()) {
            str = "";
        } else {
            str = cVarF.a() + '.';
        }
        sb2.append(str + lc.p.H(bVarQ.g().a(), '.', Typography.dollar, false, 4, null));
        return sb2.toString();
    }

    @Override // w9.g1
    public Collection x() {
        ca.e eVarA = a();
        if (eVarA.k() == ca.f.INTERFACE || eVarA.k() == ca.f.OBJECT) {
            return z8.u.l();
        }
        Collection collectionR = eVarA.r();
        m9.t.d(collectionR, "getConstructors(...)");
        return collectionR;
    }

    @Override // w9.g1
    public Collection y(gb.f fVar) {
        m9.t.e(fVar, "name");
        rb.k kVarW = W();
        ka.d dVar = ka.d.FROM_REFLECTION;
        return z8.u.u0(kVarW.d(fVar, dVar), X().d(fVar, dVar));
    }

    @Override // w9.g1
    public ca.y0 z(int i10) {
        Class<?> declaringClass;
        if (m9.t.a(e().getSimpleName(), "DefaultImpls") && (declaringClass = e().getDeclaringClass()) != null && declaringClass.isInterface()) {
            t9.c cVarE = k9.a.e(declaringClass);
            m9.t.c(cVarE, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((f0) cVarE).z(i10);
        }
        ca.e eVarA = a();
        wb.m mVar = eVarA instanceof wb.m ? (wb.m) eVarA : null;
        if (mVar != null) {
            bb.c cVarK1 = mVar.k1();
            ib.i.f fVar = eb.a.f9716j;
            m9.t.d(fVar, "classLocalVariable");
            bb.o oVar = (bb.o) db.f.b(cVarK1, fVar, i10);
            if (oVar != null) {
                return (ca.y0) y3.h(e(), oVar, mVar.j1().g(), mVar.j1().j(), mVar.m1(), e0.f22170p);
            }
        }
        return null;
    }
}
