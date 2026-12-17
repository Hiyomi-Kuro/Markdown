package ha;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import m9.t;
import z8.n;
import z9.o;
import za.x;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f11649a = new c();

    private c() {
    }

    private final mb.f a(Class cls) {
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
            t.d(cls, "getComponentType(...)");
        }
        if (cls.isPrimitive()) {
            if (t.a(cls, Void.TYPE)) {
                return new mb.f(gb.b.f10911d.c(o.a.f24444f.m()), i10);
            }
            z9.l lVarL = pb.e.f(cls.getName()).l();
            t.d(lVarL, "getPrimitiveType(...)");
            return i10 > 0 ? new mb.f(gb.b.f10911d.c(lVarL.j()), i10 - 1) : new mb.f(gb.b.f10911d.c(lVarL.m()), i10);
        }
        gb.b bVarE = ia.f.e(cls);
        gb.b bVarM = ba.c.f6289a.m(bVarE.a());
        if (bVarM != null) {
            bVarE = bVarM;
        }
        return new mb.f(bVarE, i10);
    }

    private final <T extends Throwable> void c(Class cls, x.d dVar) throws T {
        Constructor<?>[] constructorArr;
        int i10;
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        t.d(declaredConstructors, "getDeclaredConstructors(...)");
        int length = declaredConstructors.length;
        int i11 = 0;
        while (i11 < length) {
            Constructor<?> constructor = declaredConstructors[i11];
            gb.f fVar = gb.h.f10941j;
            m mVar = m.f11663a;
            t.b(constructor);
            x.e eVarB = dVar.b(fVar, mVar.a(constructor));
            if (eVarB == null) {
                constructorArr = declaredConstructors;
                i10 = length;
            } else {
                Annotation[] declaredAnnotations = constructor.getDeclaredAnnotations();
                t.d(declaredAnnotations, "getDeclaredAnnotations(...)");
                for (Annotation annotation : declaredAnnotations) {
                    t.b(annotation);
                    f11649a.<T>f(eVarB, annotation);
                }
                Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                t.b(parameterAnnotations);
                if (!(parameterAnnotations.length == 0)) {
                    int length2 = constructor.getParameterTypes().length - parameterAnnotations.length;
                    int length3 = parameterAnnotations.length;
                    for (int i12 = 0; i12 < length3; i12++) {
                        Annotation[] annotationArr = parameterAnnotations[i12];
                        t.b(annotationArr);
                        int length4 = annotationArr.length;
                        int i13 = 0;
                        while (i13 < length4) {
                            Annotation annotation2 = annotationArr[i13];
                            Class clsB = k9.a.b(k9.a.a(annotation2));
                            Constructor<?>[] constructorArr2 = declaredConstructors;
                            gb.b bVarE = ia.f.e(clsB);
                            int i14 = length;
                            t.b(annotation2);
                            x.a aVarC = eVarB.c(i12 + length2, bVarE, new b(annotation2));
                            if (aVarC != null) {
                                f11649a.<T>h(aVarC, annotation2, clsB);
                            }
                            i13++;
                            declaredConstructors = constructorArr2;
                            length = i14;
                        }
                    }
                }
                constructorArr = declaredConstructors;
                i10 = length;
                eVarB.a();
            }
            i11++;
            declaredConstructors = constructorArr;
            length = i10;
        }
    }

    private final <T extends Throwable> void d(Class cls, x.d dVar) throws T {
        Field[] declaredFields = cls.getDeclaredFields();
        t.d(declaredFields, "getDeclaredFields(...)");
        for (Field field : declaredFields) {
            gb.f fVarL = gb.f.l(field.getName());
            t.d(fVarL, "identifier(...)");
            m mVar = m.f11663a;
            t.b(field);
            x.c cVarA = dVar.a(fVarL, mVar.b(field), null);
            if (cVarA != null) {
                Annotation[] declaredAnnotations = field.getDeclaredAnnotations();
                t.d(declaredAnnotations, "getDeclaredAnnotations(...)");
                for (Annotation annotation : declaredAnnotations) {
                    t.b(annotation);
                    f11649a.<T>f(cVarA, annotation);
                }
                cVarA.a();
            }
        }
    }

    private final <T extends Throwable> void e(Class cls, x.d dVar) throws T {
        Method[] declaredMethods = cls.getDeclaredMethods();
        t.d(declaredMethods, "getDeclaredMethods(...)");
        for (Method method : declaredMethods) {
            gb.f fVarL = gb.f.l(method.getName());
            t.d(fVarL, "identifier(...)");
            m mVar = m.f11663a;
            t.b(method);
            x.e eVarB = dVar.b(fVarL, mVar.c(method));
            if (eVarB != null) {
                Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                t.d(declaredAnnotations, "getDeclaredAnnotations(...)");
                for (Annotation annotation : declaredAnnotations) {
                    t.b(annotation);
                    f11649a.<T>f(eVarB, annotation);
                }
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                t.d(parameterAnnotations, "getParameterAnnotations(...)");
                Annotation[][] annotationArr = parameterAnnotations;
                int length = annotationArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    Annotation[] annotationArr2 = annotationArr[i10];
                    t.b(annotationArr2);
                    for (Annotation annotation2 : annotationArr2) {
                        Class clsB = k9.a.b(k9.a.a(annotation2));
                        gb.b bVarE = ia.f.e(clsB);
                        t.b(annotation2);
                        x.a aVarC = eVarB.c(i10, bVarE, new b(annotation2));
                        if (aVarC != null) {
                            f11649a.<T>h(aVarC, annotation2, clsB);
                        }
                    }
                }
                eVarB.a();
            }
        }
    }

    private final <T extends Throwable> void f(x.c cVar, Annotation annotation) throws T {
        Class clsB = k9.a.b(k9.a.a(annotation));
        x.a aVarB = cVar.b(ia.f.e(clsB), new b(annotation));
        if (aVarB != null) {
            f11649a.<T>h(aVarB, annotation, clsB);
        }
    }

    private final <T extends Throwable> void g(x.a aVar, gb.f fVar, Object obj) throws T {
        Class<?> enclosingClass = obj.getClass();
        if (t.a(enclosingClass, Class.class)) {
            t.c(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            aVar.d(fVar, a((Class) obj));
            return;
        }
        if (i.a().contains(enclosingClass)) {
            aVar.f(fVar, obj);
            return;
        }
        if (ia.f.l(enclosingClass)) {
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            t.b(enclosingClass);
            gb.b bVarE = ia.f.e(enclosingClass);
            t.c(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
            gb.f fVarL = gb.f.l(((Enum) obj).name());
            t.d(fVarL, "identifier(...)");
            aVar.c(fVar, bVarE, fVarL);
            return;
        }
        if (Annotation.class.isAssignableFrom(enclosingClass)) {
            Class<?>[] interfaces = enclosingClass.getInterfaces();
            t.d(interfaces, "getInterfaces(...)");
            Class cls = (Class) n.p0(interfaces);
            t.b(cls);
            x.a aVarB = aVar.b(fVar, ia.f.e(cls));
            if (aVarB == null) {
                return;
            }
            t.c(obj, "null cannot be cast to non-null type kotlin.Annotation");
            f11649a.<T>h(aVarB, (Annotation) obj, cls);
            return;
        }
        if (!enclosingClass.isArray()) {
            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + obj);
        }
        x.b bVarE2 = aVar.e(fVar);
        if (bVarE2 == null) {
            return;
        }
        Class<?> componentType = enclosingClass.getComponentType();
        int i10 = 0;
        if (componentType.isEnum()) {
            t.b(componentType);
            gb.b bVarE3 = ia.f.e(componentType);
            t.c(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            while (i10 < length) {
                Object obj2 = objArr[i10];
                t.c(obj2, "null cannot be cast to non-null type kotlin.Enum<*>");
                gb.f fVarL2 = gb.f.l(((Enum) obj2).name());
                t.d(fVarL2, "identifier(...)");
                bVarE2.d(bVarE3, fVarL2);
                i10++;
            }
        } else if (t.a(componentType, Class.class)) {
            t.c(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr2 = (Object[]) obj;
            int length2 = objArr2.length;
            while (i10 < length2) {
                Object obj3 = objArr2[i10];
                t.c(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                bVarE2.b(a((Class) obj3));
                i10++;
            }
        } else if (Annotation.class.isAssignableFrom(componentType)) {
            t.c(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr3 = (Object[]) obj;
            int length3 = objArr3.length;
            while (i10 < length3) {
                Object obj4 = objArr3[i10];
                t.b(componentType);
                x.a aVarE = bVarE2.e(ia.f.e(componentType));
                if (aVarE != null) {
                    t.c(obj4, "null cannot be cast to non-null type kotlin.Annotation");
                    f11649a.<T>h(aVarE, (Annotation) obj4, componentType);
                }
                i10++;
            }
        } else {
            t.c(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr4 = (Object[]) obj;
            int length4 = objArr4.length;
            while (i10 < length4) {
                bVarE2.c(objArr4[i10]);
                i10++;
            }
        }
        bVarE2.a();
    }

    private final <T extends Throwable> void h(x.a aVar, Annotation annotation, Class cls) throws T {
        Method[] declaredMethods = cls.getDeclaredMethods();
        t.d(declaredMethods, "getDeclaredMethods(...)");
        for (Method method : declaredMethods) {
            Object objInvoke;
            try {
                objInvoke = method.invoke(annotation, null);
            } catch (IllegalAccessException unused) {
                continue;
            } catch (InvocationTargetException failure) {
                throw (T) failure;
            }
            t.b(objInvoke);
            gb.f fVarL = gb.f.l(method.getName());
            t.d(fVarL, "identifier(...)");
            f11649a.<T>g(aVar, fVarL, objInvoke);
        }
        aVar.a();
    }

    public final void b(Class cls, x.c cVar) {
        t.e(cls, "klass");
        t.e(cVar, "visitor");
        Annotation[] declaredAnnotations = cls.getDeclaredAnnotations();
        t.d(declaredAnnotations, "getDeclaredAnnotations(...)");
        for (Annotation annotation : declaredAnnotations) {
            t.b(annotation);
            f(cVar, annotation);
        }
        cVar.a();
    }

    public final void i(Class cls, x.d dVar) {
        t.e(cls, "klass");
        t.e(dVar, "memberVisitor");
        e(cls, dVar);
        c(cls, dVar);
        d(cls, dVar);
    }
}
