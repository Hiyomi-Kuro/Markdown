package x9;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import m9.t;
import m9.t0;
import y8.n0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i implements x9.h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f23154e = new d(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Member f23155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f23156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f23157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f23158d;

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }

    private static Type checkedGenericFieldType(Field field) {
        Type genericType = field.getGenericType();
        t.d(genericType, "getGenericType(...)");
        return genericType;
    }

    private static Class checkedVoidType() {
        Class cls = Void.TYPE;
        t.d(cls, "TYPE");
        return cls;
    }

    private static Type checkedGenericReturnType(Method method) {
        Type genericReturnType = method.getGenericReturnType();
        t.d(genericReturnType, "getGenericReturnType(...)");
        return genericReturnType;
    }

    private static Type[] checkedMethodParametersWithoutReceiver(Method method) {
        t.e(method, "method");
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        t.d(genericParameterTypes, "getGenericParameterTypes(...)");
        return genericParameterTypes.length <= 1 ? new Type[0] : (Type[]) z8.n.p(genericParameterTypes, 1, genericParameterTypes.length);
    }

    private static Type[] checkedBoundMethodParameters(Method method, Object[] boundReceiverComponents) {
        t.e(method, "method");
        t.e(boundReceiverComponents, "boundReceiverComponents");
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        t.d(genericParameterTypes, "getGenericParameterTypes(...)");
        return (Type[]) z8.n.M(genericParameterTypes, boundReceiverComponents.length).toArray(new Type[0]);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */

    private static final class ConstructorInfo {
        final Constructor constructor;
        final Class declaringClass;
        final Class owner;
        final Type[] parameterTypes;

        ConstructorInfo(Constructor constructor, Class declaringClass, Class owner, Type[] parameterTypes) {
            this.constructor = constructor;
            this.declaringClass = declaringClass;
            this.owner = owner;
            this.parameterTypes = parameterTypes;
        }
    }

    private static ConstructorInfo prepareBoundInnerConstructor(Constructor constructor) {
        t.e(constructor, "constructor");
        Class declaringClass = constructor.getDeclaringClass();
        t.d(declaringClass, "getDeclaringClass(...)");
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        t.d(genericParameterTypes, "getGenericParameterTypes(...)");
        Type[] parameterTypes = genericParameterTypes.length <= 2 ? new Type[0] : (Type[]) z8.n.p(genericParameterTypes, 1, genericParameterTypes.length - 1);
        return new ConstructorInfo(constructor, declaringClass, null, parameterTypes);
    }

    private static ConstructorInfo prepareUnboundInnerConstructor(Constructor constructor) {
        t.e(constructor, "constructor");
        Class declaringClass = constructor.getDeclaringClass();
        t.d(declaringClass, "getDeclaringClass(...)");
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        t.d(genericParameterTypes, "getGenericParameterTypes(...)");
        Type[] parameterTypes = genericParameterTypes.length <= 1 ? new Type[0] : (Type[]) z8.n.p(genericParameterTypes, 0, genericParameterTypes.length - 1);
        return new ConstructorInfo(constructor, declaringClass, null, parameterTypes);
    }

    private static ConstructorInfo prepareConstructor(Constructor constructor) {
        t.e(constructor, "constructor");
        Class declaringClass = constructor.getDeclaringClass();
        t.d(declaringClass, "getDeclaringClass(...)");
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        t.d(genericParameterTypes, "getGenericParameterTypes(...)");
        return new ConstructorInfo(constructor, declaringClass, null, genericParameterTypes);
    }

    private static ConstructorInfo prepareEnclosingConstructor(Constructor constructor) {
        t.e(constructor, "constructor");
        Class declaringClass = constructor.getDeclaringClass();
        t.d(declaringClass, "getDeclaringClass(...)");
        Class declaringClass2 = constructor.getDeclaringClass();
        Class<?> declaringClass3 = declaringClass2.getDeclaringClass();
        Class owner = (declaringClass3 == null || Modifier.isStatic(declaringClass2.getModifiers())) ? null : declaringClass3;
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        t.d(genericParameterTypes, "getGenericParameterTypes(...)");
        return new ConstructorInfo(constructor, declaringClass, owner, genericParameterTypes);
    }

    public static final class a extends i implements x9.g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Object f23159f;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Constructor constructor, Object obj) {
            this(i.prepareBoundInnerConstructor(constructor), obj);
        }

        private a(ConstructorInfo info, Object obj) {
            super(info.constructor, info.declaringClass, null, info.parameterTypes, null);
            this.f23159f = obj;
        }

        @Override // x9.h
        public Object c(Object[] objArr) {
            t.e(objArr, "args");
            e(objArr);
            Constructor constructor = (Constructor) b();
            t0 t0Var = new t0(3);
            t0Var.a(this.f23159f);
            t0Var.b(objArr);
            t0Var.a(null);
            try {
                return constructor.newInstance(t0Var.d(new Object[t0Var.c()]));
            } catch (ReflectiveOperationException failure) {
                x9.i.<RuntimeException>throwUnchecked(failure);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends i {
        /* JADX WARN: Illegal instructions before constructor call */
        public b(Constructor constructor) {
            this(i.prepareUnboundInnerConstructor(constructor));
        }

        private b(ConstructorInfo info) {
            super(info.constructor, info.declaringClass, null, info.parameterTypes, null);
        }

        @Override // x9.h
        public Object c(Object[] objArr) {
            t.e(objArr, "args");
            e(objArr);
            Constructor constructor = (Constructor) b();
            t0 t0Var = new t0(2);
            t0Var.b(objArr);
            t0Var.a(null);
            try {
                return constructor.newInstance(t0Var.d(new Object[t0Var.c()]));
            } catch (ReflectiveOperationException failure) {
                x9.i.<RuntimeException>throwUnchecked(failure);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends i implements x9.g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Object f23160f;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(Constructor constructor, Object obj) {
            this(i.prepareConstructor(constructor), obj);
        }

        private c(ConstructorInfo info, Object obj) {
            super(info.constructor, info.declaringClass, null, info.parameterTypes, null);
            this.f23160f = obj;
        }

        @Override // x9.h
        public Object c(Object[] objArr) {
            t.e(objArr, "args");
            e(objArr);
            Constructor constructor = (Constructor) b();
            t0 t0Var = new t0(2);
            t0Var.a(this.f23160f);
            t0Var.b(objArr);
            try {
                return constructor.newInstance(t0Var.d(new Object[t0Var.c()]));
            } catch (ReflectiveOperationException failure) {
                x9.i.<RuntimeException>throwUnchecked(failure);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d {
        public /* synthetic */ d(m9.k kVar) {
            this();
        }

        private d() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e extends i {
        /* JADX WARN: Illegal instructions before constructor call */
        public e(Constructor constructor) {
            this(i.prepareEnclosingConstructor(constructor));
        }

        private e(ConstructorInfo info) {
            super(info.constructor, info.declaringClass, info.owner, info.parameterTypes, null);
        }

        @Override // x9.h
        public Object c(Object[] objArr) {
            t.e(objArr, "args");
            e(objArr);
            try {
                return ((Constructor) b()).newInstance(Arrays.copyOf(objArr, objArr.length));
            } catch (ReflectiveOperationException failure) {
                x9.i.<RuntimeException>throwUnchecked(failure);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class f extends i {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a extends f implements x9.g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final Object f23161f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, Object obj) {
                super(field, false, null);
                t.e(field, "field");
                this.f23161f = obj;
            }

            @Override // x9.i.f, x9.h
            public Object c(Object[] objArr) {
                t.e(objArr, "args");
                e(objArr);
                try {
                return ((Field) b()).get(this.f23161f);
            } catch (IllegalAccessException failure) {
                x9.i.<RuntimeException>throwUnchecked(failure);
                return null;
            }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b extends f implements x9.g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Field field) {
                super(field, false, null);
                t.e(field, "field");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class c extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Field field) {
                super(field, true, null);
                t.e(field, "field");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class d extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Field field) {
                super(field, true, null);
                t.e(field, "field");
            }

            @Override // x9.i
            public void e(Object[] objArr) {
                t.e(objArr, "args");
                super.e(objArr);
                f(z8.n.R(objArr));
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class e extends f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Field field) {
                super(field, false, null);
                t.e(field, "field");
            }
        }

        public /* synthetic */ f(Field field, boolean z10, m9.k kVar) {
            this(field, z10);
        }

        @Override // x9.h
        public Object c(Object[] objArr) {
            t.e(objArr, "args");
            e(objArr);
            try {
                return ((Field) b()).get(j() != null ? z8.n.Q(objArr) : null);
            } catch (IllegalAccessException failure) {
                x9.i.<RuntimeException>throwUnchecked(failure);
                return null;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private f(Field field, boolean z10) {
            super(field, i.checkedGenericFieldType(field), z10 ? field.getDeclaringClass() : null, new Type[0], null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class g extends i {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f23162f;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a extends g implements x9.g {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final Object f23163g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Field field, boolean z10, Object obj) {
                super(field, z10, false, null);
                t.e(field, "field");
                this.f23163g = obj;
            }

            @Override // x9.i.g, x9.h
            public Object c(Object[] objArr) {
                t.e(objArr, "args");
                e(objArr);
                try {
                    ((Field) b()).set(this.f23163g, z8.n.Q(objArr));
                } catch (IllegalAccessException exception) {
                    x9.i.<RuntimeException>throwUnchecked(exception);
                }
                return n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b extends g implements x9.g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Field field, boolean z10) {
                super(field, z10, false, null);
                t.e(field, "field");
            }

            @Override // x9.i.g, x9.h
            public Object c(Object[] objArr) {
                t.e(objArr, "args");
                e(objArr);
                try {
                    ((Field) b()).set(null, z8.n.k0(objArr));
                } catch (IllegalAccessException exception) {
                    x9.i.<RuntimeException>throwUnchecked(exception);
                }
                return n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class c extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Field field, boolean z10) {
                super(field, z10, true, null);
                t.e(field, "field");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class d extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Field field, boolean z10) {
                super(field, z10, true, null);
                t.e(field, "field");
            }

            @Override // x9.i.g, x9.i
            public void e(Object[] objArr) {
                t.e(objArr, "args");
                super.e(objArr);
                f(z8.n.R(objArr));
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class e extends g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Field field, boolean z10) {
                super(field, z10, false, null);
                t.e(field, "field");
            }
        }

        public /* synthetic */ g(Field field, boolean z10, boolean z11, m9.k kVar) {
            this(field, z10, z11);
        }

        @Override // x9.h
        public Object c(Object[] objArr) {
            t.e(objArr, "args");
            e(objArr);
            try {
                ((Field) b()).set(j() != null ? z8.n.Q(objArr) : null, z8.n.k0(objArr));
            } catch (IllegalAccessException exception) {
                x9.i.<RuntimeException>throwUnchecked(exception);
            }
            return n0.f23721a;
        }

        @Override // x9.i
        public void e(Object[] objArr) {
            t.e(objArr, "args");
            super.e(objArr);
            if (this.f23162f && z8.n.k0(objArr) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private g(Field field, boolean z10, boolean z11) {
            super(field, i.checkedVoidType(), z11 ? field.getDeclaringClass() : null, new Type[]{i.checkedGenericFieldType(field)}, null);
            this.f23162f = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class h extends i {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f23164f;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a extends h implements x9.g {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final Object f23165g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Method method, Object obj) {
                super(method, false, null, 4, null);
                t.e(method, "method");
                this.f23165g = obj;
            }

            @Override // x9.h
            public Object c(Object[] objArr) {
                t.e(objArr, "args");
                e(objArr);
                return k(this.f23165g, objArr);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b extends h implements x9.g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Method method) {
                super(method, false, null, 4, null);
                t.e(method, "method");
            }

            @Override // x9.h
            public Object c(Object[] objArr) {
                t.e(objArr, "args");
                e(objArr);
                return k(null, objArr);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class c extends h implements x9.g {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final boolean f23166g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private final Object f23167h;

            /* JADX WARN: Illegal instructions before constructor call */
            public c(Method method, boolean z10, Object obj) {
                super(method, false, i.checkedMethodParametersWithoutReceiver(method), null);
                this.f23166g = z10;
                this.f23167h = obj;
            }

            @Override // x9.h
            public Object c(Object[] objArr) {
                t.e(objArr, "args");
                e(objArr);
                t0 t0Var = new t0(2);
                t0Var.a(this.f23167h);
                t0Var.b(objArr);
                return k(null, t0Var.d(new Object[t0Var.c()]));
            }

            public final Object l() {
                return this.f23167h;
            }

            public final boolean m() {
                return this.f23166g;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class d extends h implements x9.g {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final Object[] f23168g;

            /* JADX WARN: Illegal instructions before constructor call */
            public d(Method method, Object[] objArr) {
                super(method, false, i.checkedBoundMethodParameters(method, objArr), null);
                this.f23168g = objArr;
            }

            @Override // x9.h
            public Object c(Object[] objArr) {
                t.e(objArr, "args");
                e(objArr);
                t0 t0Var = new t0(2);
                t0Var.b(this.f23168g);
                t0Var.b(objArr);
                return k(null, t0Var.d(new Object[t0Var.c()]));
            }

            public final Object[] l() {
                return this.f23168g;
            }

            public final int m() {
                return this.f23168g.length;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class e extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Method method) {
                super(method, false, null, 6, null);
                t.e(method, "method");
            }

            @Override // x9.h
            public Object c(Object[] objArr) {
                t.e(objArr, "args");
                e(objArr);
                return k(objArr[0], objArr.length <= 1 ? new Object[0] : z8.n.p(objArr, 1, objArr.length));
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class f extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(Method method) {
                super(method, true, null, 4, null);
                t.e(method, "method");
            }

            @Override // x9.h
            public Object c(Object[] objArr) {
                t.e(objArr, "args");
                e(objArr);
                f(z8.n.R(objArr));
                return k(null, objArr.length <= 1 ? new Object[0] : z8.n.p(objArr, 1, objArr.length));
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class g extends h {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(Method method) {
                super(method, false, null, 6, null);
                t.e(method, "method");
            }

            @Override // x9.h
            public Object c(Object[] objArr) {
                t.e(objArr, "args");
                e(objArr);
                return k(null, objArr);
            }
        }

        public /* synthetic */ h(Method method, boolean z10, Type[] typeArr, m9.k kVar) {
            this(method, z10, typeArr);
        }

        protected final Object k(Object obj, Object[] objArr) {
            t.e(objArr, "args");
            try {
                return this.f23164f ? n0.f23721a : ((Method) b()).invoke(obj, Arrays.copyOf(objArr, objArr.length));
            } catch (ReflectiveOperationException failure) {
                x9.i.<RuntimeException>throwUnchecked(failure);
                return null;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private static Type[] __r808CheckedGenericTypes(Type[] types) {
            t.d(types, "getGenericParameterTypes(...)");
            return types;
        }

        public /* synthetic */ h(Method method, boolean z10, Type[] typeArr, int i10, m9.k kVar) {
            this(method,
                    (i10 & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z10,
                    (i10 & 4) != 0 ? __r808CheckedGenericTypes(method.getGenericParameterTypes()) : typeArr,
                    null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private h(Method method, boolean z10, Type[] typeArr) {
            super(method, i.checkedGenericReturnType(method), z10 ? method.getDeclaringClass() : null, typeArr, null);
            this.f23164f = t.a(g(), Void.TYPE);
        }
    }

    public /* synthetic */ i(Member member, Type type, Class cls, Type[] typeArr, m9.k kVar) {
        this(member, type, cls, typeArr);
    }

    @Override // x9.h
    public List a() {
        return this.f23158d;
    }

    @Override // x9.h
    public final Member b() {
        return this.f23155a;
    }

    @Override // x9.h
    public /* bridge */ boolean d() {
        return i();
    }

    public /* bridge */ void e(Object[] objArr) {
        h(objArr);
    }

    protected final void f(Object obj) {
        if (obj == null || !this.f23155a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // x9.h
    public final Type g() {
        return this.f23156b;
    }

    public void h(Object[] objArr) {
        t.e(objArr, "args");
        if (j.a(this) == objArr.length) {
            return;
        }
        throw new IllegalArgumentException("Callable expects " + j.a(this) + " arguments, but " + objArr.length + " were provided.");
    }

    public boolean i() {
        return false;
    }

    public final Class j() {
        return this.f23157c;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0027  */
    private i(Member member, Type type, Class cls, Type[] typeArr) {
        List listB0 = null;
        this.f23155a = member;
        this.f23156b = type;
        this.f23157c = cls;
        if (cls != null) {
            t0 t0Var = new t0(2);
            t0Var.a(cls);
            t0Var.b(typeArr);
            listB0 = u.o(t0Var.d(new Type[t0Var.c()]));
            listB0 = listB0 == null ? z8.n.B0(typeArr) : listB0;
        }
        this.f23158d = listB0;
    }
}
