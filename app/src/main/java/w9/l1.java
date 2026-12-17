package w9;

import migration.probe.alias.__NativeAliasRootC;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class l1 extends c0 implements m9.o, t9.f, l9.a, l9.l, l9.b, l9.c, l9.d, l9.e, l9.f, l9.g, l9.h, l9.i, l9.j, l9.k, l9.p, l9.m, l9.n, l9.o, l9.q, l9.r, l9.s, l9.t, l9.u, l9.v, l9.w, t9.b {
    static final /* synthetic */ t9.k[] C = {m9.p0.g(new m9.g0(l1.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0))};
    private final y8.o A;
    private final y8.o B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final g1 f22258w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f22259x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Object f22260y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final l3.a f22261z;

    private l1(g1 g1Var, String str, String str2, ca.z zVar, Object obj) {
        this.f22258w = g1Var;
        this.f22259x = str2;
        this.f22260y = obj;
        this.f22261z = l3.b(zVar, new i1(this, str));
        y8.s sVar = y8.s.PUBLICATION;
        this.A = y8.p.b(sVar, new j1(this));
        this.B = y8.p.b(sVar, new k1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x9.h e0(l1 l1Var) {
        Object objD;
        x9.h hVarH0;
        n nVarG = u3.f22340a.g(l1Var.b0());
        if (nVarG instanceof n.d) {
            if (l1Var.Y()) {
                Class clsE = l1Var.T().e();
                List listA = l1Var.a();
                ArrayList arrayList = new ArrayList(z8.u.w(listA, 10));
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    String name = ((t9.j) it.next()).getName();
                    m9.t.b(name);
                    arrayList.add(name);
                }
                return new x9.a(clsE, arrayList, x9.a.EnumC0394a.POSITIONAL_CALL, x9.a.b.KOTLIN, null, 16, null);
            }
            objD = l1Var.T().l(((n.d) nVarG).b());
        } else if (nVarG instanceof n.e) {
            ca.z zVarB0 = l1Var.b0();
            ca.m mVarB = zVarB0.b();
            m9.t.d(mVarB, "getContainingDeclaration(...)");
            if (kb.k.d(mVarB) && (zVarB0 instanceof ca.l) && ((ca.l) zVarB0).G()) {
                ca.z zVarB1 = l1Var.b0();
                g1 g1VarT = l1Var.T();
                String strB = ((n.e) nVarG).b();
                List listL = l1Var.b0().l();
                m9.t.d(listL, "getValueParameters(...)");
                return new x9.n.b(zVarB1, g1VarT, strB, listL);
            }
            n.e eVar = (n.e) nVarG;
            objD = l1Var.T().q(eVar.c(), eVar.b());
        } else if (nVarG instanceof n.c) {
            objD = ((n.c) nVarG).b();
            m9.t.c(objD, "null cannot be cast to non-null type java.lang.reflect.Member");
        } else {
            if (!(nVarG instanceof n.b)) {
                if (!(nVarG instanceof n.a)) {
                    throw new y8.t();
                }
                List listD = ((n.a) nVarG).d();
                Class clsE2 = l1Var.T().e();
                ArrayList arrayList2 = new ArrayList(z8.u.w(listD, 10));
                Iterator it2 = listD.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new x9.a(clsE2, arrayList2, x9.a.EnumC0394a.POSITIONAL_CALL, x9.a.b.JAVA, listD);
            }
            objD = ((n.b) nVarG).d();
            m9.t.c(objD, "null cannot be cast to non-null type java.lang.reflect.Member");
        }
        if (objD instanceof Constructor) {
            hVarH0 = l1Var.f0((Constructor) objD, l1Var.b0(), false);
        } else {
            if (!(objD instanceof Method)) {
                throw new i3("Could not compute caller for function: " + l1Var.b0() + " (member = " + objD + ')');
            }
            Method method = (Method) objD;
            if (Modifier.isStatic(method.getModifiers())) {
                hVarH0 = l1Var.b0().getAnnotations().b(y3.j()) != null ? l1Var.h0(method) : l1Var.i0(method, false);
            } else {
                hVarH0 = l1Var.g0(method);
            }
        }
        return x9.o.j(hVarH0, l1Var.b0(), false, 2, null);
    }

    private final x9.i f0(Constructor constructor, ca.z zVar, boolean z10) {
        if (z10 || !pb.b.f(zVar)) {
            return Z() ? new x9.i.c(constructor, r0()) : new x9.i.e(constructor);
        }
        return Z() ? new x9.i.a(constructor, r0()) : new x9.i.b(constructor);
    }

    private final x9.i.h g0(Method method) {
        return Z() ? new x9.i.h.a(method, r0()) : new x9.i.h.e(method);
    }

    private final x9.i.h h0(Method method) {
        return Z() ? new x9.i.h.b(method) : new x9.i.h.f(method);
    }

    private final x9.h i0(Method method, boolean z10) {
        if (Z()) {
            return new x9.i.h.c(method, z10, u0(method) ? this.f22260y : r0());
        }
        return new x9.i.h.g(method);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x0176  */
    public static final x9.h p0(l1 l1Var) {
        GenericDeclaration genericDeclarationM;
        x9.h hVarI0;
        u3 u3Var = u3.f22340a;
        n nVarG = u3Var.g(l1Var.b0());
        if (nVarG instanceof n.e) {
            ca.z zVarB0 = l1Var.b0();
            ca.m mVarB = zVarB0.b();
            m9.t.d(mVarB, "getContainingDeclaration(...)");
            if (kb.k.d(mVarB) && (zVarB0 instanceof ca.l) && ((ca.l) zVarB0).G()) {
                throw new i3(l1Var.b0().b() + " cannot have default arguments");
            }
            ca.z zVarT0 = l1Var.t0(l1Var.b0());
            if (zVarT0 != null) {
                n nVarG2 = u3Var.g(zVarT0);
                m9.t.c(nVarG2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinFunction");
                n.e eVar = (n.e) nVarG2;
                genericDeclarationM = l1Var.T().n(eVar.c(), eVar.b(), true);
            } else {
                g1 g1VarT = l1Var.T();
                n.e eVar2 = (n.e) nVarG;
                String strC = eVar2.c();
                String strB = eVar2.b();
                Member memberB = l1Var.S().b();
                m9.t.b(memberB);
                genericDeclarationM = g1VarT.n(strC, strB, !Modifier.isStatic(memberB.getModifiers()));
            }
        } else if (nVarG instanceof n.d) {
            if (l1Var.Y()) {
                Class clsE = l1Var.T().e();
                List listA = l1Var.a();
                ArrayList arrayList = new ArrayList(z8.u.w(listA, 10));
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    String name = ((t9.j) it.next()).getName();
                    m9.t.b(name);
                    arrayList.add(name);
                }
                return new x9.a(clsE, arrayList, x9.a.EnumC0394a.CALL_BY_NAME, x9.a.b.KOTLIN, null, 16, null);
            }
            genericDeclarationM = l1Var.T().m(((n.d) nVarG).b());
        } else {
            if (nVarG instanceof n.a) {
                List listD = ((n.a) nVarG).d();
                Class clsE2 = l1Var.T().e();
                ArrayList arrayList2 = new ArrayList(z8.u.w(listD, 10));
                Iterator it2 = listD.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new x9.a(clsE2, arrayList2, x9.a.EnumC0394a.CALL_BY_NAME, x9.a.b.JAVA, listD);
            }
            genericDeclarationM = null;
        }
        if (genericDeclarationM instanceof Constructor) {
            hVarI0 = l1Var.f0((Constructor) genericDeclarationM, l1Var.b0(), true);
        } else if (!(genericDeclarationM instanceof Method)) {
            hVarI0 = null;
        } else if (l1Var.b0().getAnnotations().b(y3.j()) != null) {
            ca.m mVarB2 = l1Var.b0().b();
            m9.t.c(mVarB2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (((ca.e) mVarB2).E()) {
                hVarI0 = l1Var.i0((Method) genericDeclarationM, l1Var.S().d());
            } else {
                hVarI0 = l1Var.h0((Method) genericDeclarationM);
            }
        } else {
            hVarI0 = l1Var.i0((Method) genericDeclarationM, l1Var.S().d());
        }
        if (hVarI0 != null) {
            return x9.o.i(hVarI0, l1Var.b0(), true);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.z q0(l1 l1Var, String str) {
        return l1Var.T().o(str, l1Var.f22259x);
    }

    private final Object r0() {
        return x9.o.h(this.f22260y, b0());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0094 A[EDGE_INSN: B:40:0x0094->B:32:0x0094 BREAK  A[LOOP:0: B:18:0x005b->B:41:0x005b, LOOP_LABEL: LOOP:0: B:18:0x005b->B:41:0x005b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:1: B:26:0x0080->B:44:?, LOOP_END, SYNTHETIC] */
    private final ca.z t0(ca.z zVar) {
        ca.m mVarB;
        Member memberB;
        Iterator it;
        Object next;
        List listL;
        Iterator it2;
        List listL2 = zVar.l();
        m9.t.d(listL2, "getValueParameters(...)");
        if (__NativeAliasRootC.a(listL2) && listL2.isEmpty()) {
            mVarB = zVar.b();
            m9.t.d(mVarB, "getContainingDeclaration(...)");
            if (kb.k.g(mVarB)) {
                memberB = S().b();
                m9.t.b(memberB);
                if (Modifier.isStatic(memberB.getModifiers())) {
                    it = ob.e.z(zVar, false).iterator();
                    loop0: while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        listL = ((ca.b) next).l();
                        m9.t.d(listL, "getValueParameters(...)");
                        if (__NativeAliasRootC.a(listL)) {
                        }
                        it2 = listL.iterator();
                        while (it2.hasNext()) {
                            if (((ca.s1) it2.next()).y0()) {
                                break loop0;
                            }
                        }
                    }
                    if (next instanceof ca.z) {
                        return (ca.z) next;
                    }
                }
            }
        } else {
            Iterator it3 = listL2.iterator();
            while (it3.hasNext()) {
                if (((ca.s1) it3.next()).y0()) {
                    return null;
                }
            }
            mVarB = zVar.b();
            m9.t.d(mVarB, "getContainingDeclaration(...)");
            if (kb.k.g(mVarB)) {
                memberB = S().b();
                m9.t.b(memberB);
                if (Modifier.isStatic(memberB.getModifiers())) {
                    it = ob.e.z(zVar, false).iterator();
                    loop0: while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        listL = ((ca.b) next).l();
                        m9.t.d(listL, "getValueParameters(...)");
                        if (__NativeAliasRootC.a(listL) || !listL.isEmpty()) {
                            it2 = listL.iterator();
                            while (it2.hasNext()) {
                                if (((ca.s1) it2.next()).y0()) {
                                    break loop0;
                                }
                            }
                        }
                    }
                    if (next instanceof ca.z) {
                        return (ca.z) next;
                    }
                }
            }
        }
        return null;
    }

    private final boolean u0(Method method) {
        yb.r0 type;
        ca.b1 b1VarI0 = b0().i0();
        if (b1VarI0 == null || (type = b1VarI0.getType()) == null || !kb.k.c(type)) {
            return false;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        m9.t.d(parameterTypes, "getParameterTypes(...)");
        Class cls = (Class) z8.n.R(parameterTypes);
        return cls != null && cls.isInterface();
    }

    @Override // w9.c0
    public x9.h S() {
        return (x9.h) this.A.getValue();
    }

    @Override // w9.c0
    public g1 T() {
        return this.f22258w;
    }

    @Override // w9.c0
    public x9.h U() {
        return (x9.h) this.B.getValue();
    }

    @Override // w9.c0
    public boolean Z() {
        return this.f22260y != m9.f.f14402v;
    }

    @Override // l9.a
    public /* bridge */ Object b() {
        return j0();
    }

    @Override // m9.o
    public int e() {
        return x9.j.a(S());
    }

    public boolean equals(Object obj) {
        l1 l1VarC = y3.c(obj);
        return l1VarC != null && m9.t.a(T(), l1VarC.T()) && m9.t.a(getName(), l1VarC.getName()) && m9.t.a(this.f22259x, l1VarC.f22259x) && m9.t.a(this.f22260y, l1VarC.f22260y);
    }

    @Override // t9.b
    public String getName() {
        String strF = b0().getName().f();
        m9.t.d(strF, "asString(...)");
        return strF;
    }

    public int hashCode() {
        return (((T().hashCode() * 31) + getName().hashCode()) * 31) + this.f22259x.hashCode();
    }

    public Object j0() {
        return c(new Object[0]);
    }

    public Object k0(Object obj) {
        return c(obj);
    }

    @Override // l9.q
    public /* bridge */ Object l(Object obj, Object obj2, Object obj3) {
        return m0(obj, obj2, obj3);
    }

    public Object l0(Object obj, Object obj2) {
        return c(obj, obj2);
    }

    @Override // l9.l
    public /* bridge */ Object m(Object obj) {
        return k0(obj);
    }

    public Object m0(Object obj, Object obj2, Object obj3) {
        return c(obj, obj2, obj3);
    }

    public Object n0(Object obj, Object obj2, Object obj3, Object obj4) {
        return c(obj, obj2, obj3, obj4);
    }

    public Object o0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return c(obj, obj2, obj3, obj4, obj5);
    }

    @Override // l9.r
    public /* bridge */ Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        return n0(obj, obj2, obj3, obj4);
    }

    @Override // w9.c0
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public ca.z b0() {
        Object objC = this.f22261z.c(this, C[0]);
        m9.t.d(objC, "getValue(...)");
        return (ca.z) objC;
    }

    public String toString() {
        return t3.f22333a.q(this);
    }

    @Override // l9.p
    public /* bridge */ Object u(Object obj, Object obj2) {
        return l0(obj, obj2);
    }

    @Override // l9.s
    public /* bridge */ Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return o0(obj, obj2, obj3, obj4, obj5);
    }

    @Override // t9.b
    public boolean x() {
        return b0().x();
    }

    /* synthetic */ l1(g1 g1Var, String str, String str2, ca.z zVar, Object obj, int i10, m9.k kVar) {
        this(g1Var, str, str2, zVar, (i10 & 16) != 0 ? m9.f.f14402v : obj);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l1(g1 g1Var, String str, String str2, Object obj) {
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

    private static String __r808DescriptorName(ca.z descriptor) {
        m9.t.e(descriptor, "descriptor");
        String value = descriptor.getName().f();
        m9.t.d(value, "asString(...)");
        return value;
    }

    public l1(g1 g1Var, ca.z zVar) {
        this(__r808RequireParameter(g1Var, "container"), __r808DescriptorName(zVar),
                u3.f22340a.g(zVar).a(), zVar, null, 16, null);
    }
}
