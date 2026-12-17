package ia;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import m9.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f11977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f11978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f11979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f11980d;

    static {
        int i10 = 0;
        List<t9.c> listO = z8.u.o(p0.b(Boolean.TYPE), p0.b(Byte.TYPE), p0.b(Character.TYPE), p0.b(Double.TYPE), p0.b(Float.TYPE), p0.b(Integer.TYPE), p0.b(Long.TYPE), p0.b(Short.TYPE));
        f11977a = listO;
        ArrayList arrayList = new ArrayList(z8.u.w(listO, 10));
        for (t9.c cVar : listO) {
            arrayList.add(y8.c0.a(k9.a.c(cVar), k9.a.d(cVar)));
        }
        f11978b = z8.p0.r(arrayList);
        List<t9.c> list = f11977a;
        ArrayList arrayList2 = new ArrayList(z8.u.w(list, 10));
        for (t9.c cVar2 : list) {
            arrayList2.add(y8.c0.a(k9.a.d(cVar2), k9.a.c(cVar2)));
        }
        f11979c = z8.p0.r(arrayList2);
        List listO2 = z8.u.o(l9.a.class, l9.l.class, l9.p.class, l9.q.class, l9.r.class, l9.s.class, l9.t.class, l9.u.class, l9.v.class, l9.w.class, l9.b.class, l9.c.class, l9.d.class, l9.e.class, l9.f.class, l9.g.class, l9.h.class, l9.i.class, l9.j.class, l9.k.class, l9.m.class, l9.n.class, l9.o.class);
        ArrayList arrayList3 = new ArrayList(z8.u.w(listO2, 10));
        for (Object obj : listO2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                z8.u.v();
            }
            arrayList3.add(y8.c0.a((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f11980d = z8.p0.r(arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterizedType a(ParameterizedType parameterizedType) {
        m9.t.e(parameterizedType, "it");
        Type ownerType = parameterizedType.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kc.h b(ParameterizedType parameterizedType) {
        m9.t.e(parameterizedType, "it");
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        m9.t.d(actualTypeArguments, "getActualTypeArguments(...)");
        return z8.n.G(actualTypeArguments);
    }

    public static final gb.b e(Class cls) {
        gb.b bVarE;
        m9.t.e(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            String simpleName = cls.getSimpleName();
            m9.t.d(simpleName, "getSimpleName(...)");
            if (simpleName.length() != 0) {
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass != null && (bVarE = e(declaringClass)) != null) {
                    gb.f fVarL = gb.f.l(cls.getSimpleName());
                    m9.t.d(fVarL, "identifier(...)");
                    gb.b bVarD = bVarE.d(fVarL);
                    if (bVarD != null) {
                        return bVarD;
                    }
                }
                gb.b.a aVar = gb.b.f10911d;
                String name = cls.getName();
                m9.t.d(name, "getName(...)");
                return aVar.c(new gb.c(name));
            }
        }
        String name2 = cls.getName();
        m9.t.d(name2, "getName(...)");
        gb.c cVar = new gb.c(name2);
        return new gb.b(cVar.d(), gb.c.f10915c.a(cVar.f()), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String f(Class cls) {
        m9.t.e(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String name = cls.getName();
                m9.t.d(name, "getName(...)");
                return lc.p.H(name, '.', '/', false, 4, null);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append('L');
            String name2 = cls.getName();
            m9.t.d(name2, "getName(...)");
            sb2.append(lc.p.H(name2, '.', '/', false, 4, null));
            sb2.append(';');
            return sb2.toString();
        }
        String name3 = cls.getName();
        switch (name3.hashCode()) {
            case -1325958191:
                if (name3.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name3.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name3.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name3.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name3.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name3.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name3.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name3.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name3.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported primitive type: " + cls);
    }

    public static final Integer g(Class cls) {
        m9.t.e(cls, "<this>");
        return (Integer) f11980d.get(cls);
    }

    public static final List h(Type type) {
        m9.t.e(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return z8.u.l();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return kc.k.O(kc.k.C(kc.k.n(type, d.f11973p), e.f11975p));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        m9.t.d(actualTypeArguments, "getActualTypeArguments(...)");
        return z8.n.B0(actualTypeArguments);
    }

    public static final Class i(Class cls) {
        m9.t.e(cls, "<this>");
        return (Class) f11978b.get(cls);
    }

    public static final ClassLoader j(Class cls) {
        m9.t.e(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        m9.t.d(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }

    public static final Class k(Class cls) {
        m9.t.e(cls, "<this>");
        return (Class) f11979c.get(cls);
    }

    public static final boolean l(Class cls) {
        m9.t.e(cls, "<this>");
        return Enum.class.isAssignableFrom(cls);
    }
}
