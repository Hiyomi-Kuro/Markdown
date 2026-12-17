package t9;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19479a;

        static {
            int[] iArr = new int[r.values().length];
            try {
                iArr[r.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f19479a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class b extends m9.q implements l9.l {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final b f19480y = new b();

        b() {
            super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final Class y(Class cls) {
            m9.t.e(cls, "p0");
            return cls.getComponentType();
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return y((Class) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type c(o oVar, boolean z10) {
        d dVarF = oVar.f();
        if (dVarF instanceof p) {
            return (Type) (Object) new t((p) dVarF);
        }
        if (!(dVarF instanceof c)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + oVar);
        }
        c cVar = (c) dVarF;
        Class clsC = z10 ? k9.a.c(cVar) : k9.a.b(cVar);
        List listD = oVar.d();
        if (listD.isEmpty()) {
            return clsC;
        }
        if (!clsC.isArray()) {
            return e(clsC, listD);
        }
        if (clsC.getComponentType().isPrimitive()) {
            return clsC;
        }
        q qVar = (q) z8.u.z0(listD);
        if (qVar == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + oVar);
        }
        r rVarA = qVar.a();
        o oVarB = qVar.b();
        int i10 = rVarA == null ? -1 : a.f19479a[rVarA.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return clsC;
        }
        if (i10 != 2 && i10 != 3) {
            throw new y8.t();
        }
        m9.t.b(oVarB);
        Type typeD = d(oVarB, false, 1, null);
        return typeD instanceof Class ? clsC : new t9.a(typeD);
    }

    static /* synthetic */ Type d(o oVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return c(oVar, z10);
    }

    private static final Type e(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(z8.u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(g((q) it.next()));
            }
            return new s(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(z8.u.w(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(g((q) it2.next()));
            }
            return new s(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeE = e(declaringClass, list.subList(length, list.size()));
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(z8.u.w(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(g((q) it3.next()));
        }
        return new s(cls, typeE, arrayList3);
    }

    public static final Type f(o oVar) {
        Type typeA;
        m9.t.e(oVar, "<this>");
        return (!(oVar instanceof m9.u) || (typeA = ((m9.u) oVar).a()) == null) ? d(oVar, false, 1, null) : typeA;
    }

    private static final Type g(q qVar) {
        r rVarD = qVar.d();
        if (rVarD == null) {
            return v.f19481r.a();
        }
        o oVarC = qVar.c();
        m9.t.b(oVarC);
        int i10 = a.f19479a[rVarD.ordinal()];
        if (i10 == 1) {
            return new v(null, c(oVarC, true));
        }
        if (i10 == 2) {
            return c(oVarC, true);
        }
        if (i10 == 3) {
            return new v(c(oVarC, true), null);
        }
        throw new y8.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            String name = cls.getName();
            m9.t.d(name, "getName(...)");
            return name;
        }
        kc.h hVarN = kc.k.n(type, b.f19480y);
        return ((Class) kc.k.G(hVarN)).getName() + lc.p.E("[]", kc.k.v(hVarN));
    }
}
