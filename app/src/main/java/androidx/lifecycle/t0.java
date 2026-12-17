package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f5040b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s5.a.c f5041c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s5.d f5042a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public static /* synthetic */ t0 c(b bVar, w0 w0Var, c cVar, s5.a aVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                cVar = t5.h.f19371a.b(w0Var);
            }
            if ((i10 & 4) != 0) {
                aVar = t5.h.f19371a.a(w0Var);
            }
            return bVar.b(w0Var, cVar, aVar);
        }

        public final t0 a(v0 v0Var, c cVar, s5.a aVar) {
            m9.t.e(v0Var, "store");
            m9.t.e(cVar, "factory");
            m9.t.e(aVar, "extras");
            return new t0(v0Var, cVar, aVar);
        }

        public final t0 b(w0 w0Var, c cVar, s5.a aVar) {
            m9.t.e(w0Var, "owner");
            m9.t.e(cVar, "factory");
            m9.t.e(aVar, "extras");
            return new t0(w0Var.n(), cVar, aVar);
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface c {
        q0 a(Class cls);

        q0 b(Class cls, s5.a aVar);

        q0 c(t9.c cVar, s5.a aVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class d implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static d f5048b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5047a = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final s5.a.c f5049c = t0.f5041c;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {
            public /* synthetic */ a(m9.k kVar) {
                this();
            }

            public final d a() {
                if (d.f5048b == null) {
                    d.f5048b = new d();
                }
                d dVar = d.f5048b;
                m9.t.b(dVar);
                return dVar;
            }

            private a() {
            }
        }

        @Override // androidx.lifecycle.t0.c
        public q0 a(Class cls) {
            m9.t.e(cls, "modelClass");
            try {
                return t5.e.f19366a.a(cls);
            } catch (InvocationTargetException invocationTargetException) {
                throw d.<RuntimeException>rethrowInvocationTarget(invocationTargetException);
            }
        }

        @SuppressWarnings("unchecked")
        private static <T extends Throwable> RuntimeException rethrowInvocationTarget(Throwable throwable) throws T {
            throw (T) throwable;
        }

        @Override // androidx.lifecycle.t0.c
        public q0 b(Class cls, s5.a aVar) {
            m9.t.e(cls, "modelClass");
            m9.t.e(aVar, "extras");
            return a(cls);
        }

        @Override // androidx.lifecycle.t0.c
        public q0 c(t9.c cVar, s5.a aVar) {
            m9.t.e(cVar, "modelClass");
            m9.t.e(aVar, "extras");
            return b(k9.a.b(cVar), aVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class e {
        public abstract void d(q0 q0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class f implements s5.a.c {
    }

    static {
        s5.a.C0337a c0337a = s5.a.f18180b;
        f5041c = new f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t0(v0 v0Var, c cVar) {
        this(v0Var, cVar, null, 4, null);
        m9.t.e(v0Var, "store");
        m9.t.e(cVar, "factory");
    }

    public q0 a(Class cls) {
        m9.t.e(cls, "modelClass");
        return c(k9.a.e(cls));
    }

    public final q0 b(String str, t9.c cVar) {
        m9.t.e(str, "key");
        m9.t.e(cVar, "modelClass");
        return this.f5042a.d(cVar, str);
    }

    public final q0 c(t9.c cVar) {
        m9.t.e(cVar, "modelClass");
        return s5.d.e(this.f5042a, cVar, null, 2, null);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a extends d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final C0078a f5043e = new C0078a(null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static t0.a f5044f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final s5.a.c f5045g;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Application f5046d;

        /* JADX INFO: renamed from: androidx.lifecycle.t0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0078a {
            public /* synthetic */ C0078a(m9.k kVar) {
                this();
            }

            public final t0.a a(Application application) {
                m9.t.e(application, "application");
                if (t0.a.f5044f == null) {
                    t0.a.f5044f = new t0.a(application);
                }
                t0.a aVar = t0.a.f5044f;
                m9.t.b(aVar);
                return aVar;
            }

            private C0078a() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b implements s5.a.c {
        }

        static {
            s5.a.C0337a c0337a = s5.a.f18180b;
            f5045g = new b();
        }

        private a(Application application, int i10) {
            this.f5046d = application;
        }

        private final q0 h(Class cls, Application application) {
            if (!androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                q0 q0Var = (q0) cls.getConstructor(Application.class).newInstance(application);
                m9.t.b(q0Var);
                return q0Var;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        }

        @Override // androidx.lifecycle.t0.d, androidx.lifecycle.t0.c
        public q0 a(Class cls) {
            m9.t.e(cls, "modelClass");
            Application application = this.f5046d;
            if (application != null) {
                return h(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.t0.d, androidx.lifecycle.t0.c
        public q0 b(Class cls, s5.a aVar) {
            m9.t.e(cls, "modelClass");
            m9.t.e(aVar, "extras");
            if (this.f5046d != null) {
                return a(cls);
            }
            Application application = (Application) aVar.a(f5045g);
            if (application != null) {
                return h(cls, application);
            }
            if (androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.a(cls);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            m9.t.e(application, "application");
        }
    }

    private t0(s5.d dVar) {
        this.f5042a = dVar;
    }

    public /* synthetic */ t0(v0 v0Var, c cVar, s5.a aVar, int i10, m9.k kVar) {
        this(v0Var, cVar, (i10 & 4) != 0 ? s5.a.b.f18182c : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t0(v0 v0Var, c cVar, s5.a aVar) {
        this(new s5.d(v0Var, cVar, aVar));
        m9.t.e(v0Var, "store");
        m9.t.e(cVar, "factory");
        m9.t.e(aVar, "defaultCreationExtras");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t0(w0 w0Var, c cVar) {
        this(w0Var.n(), cVar, t5.h.f19371a.a(w0Var));
        m9.t.e(w0Var, "owner");
        m9.t.e(cVar, "factory");
    }
}
