package w9;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f22270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f22271b;

        /* JADX INFO: renamed from: w9.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0380a implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return b9.a.d(((Method) obj).getName(), ((Method) obj2).getName());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls) {
            super(null);
            m9.t.e(cls, "jClass");
            this.f22270a = cls;
            Method[] declaredMethods = cls.getDeclaredMethods();
            m9.t.d(declaredMethods, "getDeclaredMethods(...)");
            this.f22271b = z8.n.s0(declaredMethods, new C0380a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence c(Method method) {
            Class<?> returnType = method.getReturnType();
            m9.t.d(returnType, "getReturnType(...)");
            return ia.f.f(returnType);
        }

        @Override // w9.n
        public String a() {
            return z8.u.k0(this.f22271b, "", "<init>(", ")V", 0, null, m.f22266p, 24, null);
        }

        public final List d() {
            return this.f22271b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Constructor f22272a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Constructor constructor) {
            super(null);
            m9.t.e(constructor, "constructor");
            this.f22272a = constructor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence c(Class cls) {
            m9.t.b(cls);
            return ia.f.f(cls);
        }

        @Override // w9.n
        public String a() {
            Class<?>[] parameterTypes = this.f22272a.getParameterTypes();
            m9.t.d(parameterTypes, "getParameterTypes(...)");
            return z8.n.j0(parameterTypes, "", "<init>(", ")V", 0, null, o.f22282p, 24, null);
        }

        public final Constructor d() {
            return this.f22272a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f22273a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Method method) {
            super(null);
            m9.t.e(method, "method");
            this.f22273a = method;
        }

        @Override // w9.n
        public String a() {
            return w3.d(this.f22273a);
        }

        public final Method b() {
            return this.f22273a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final fb.d.b f22274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f22275b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(fb.d.b bVar) {
            super(null);
            m9.t.e(bVar, "signature");
            this.f22274a = bVar;
            this.f22275b = bVar.a();
        }

        @Override // w9.n
        public String a() {
            return this.f22275b;
        }

        public final String b() {
            return this.f22274a.d();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final fb.d.b f22276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f22277b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(fb.d.b bVar) {
            super(null);
            m9.t.e(bVar, "signature");
            this.f22276a = bVar;
            this.f22277b = bVar.a();
        }

        @Override // w9.n
        public String a() {
            return this.f22277b;
        }

        public final String b() {
            return this.f22276a.d();
        }

        public final String c() {
            return this.f22276a.e();
        }
    }

    public /* synthetic */ n(m9.k kVar) {
        this();
    }

    public abstract String a();

    private n() {
    }
}
