package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t extends androidx.glance.appwidget.protobuf.a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, t> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected f1 unknownFields = f1.c();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a extends androidx.glance.appwidget.protobuf.a.AbstractC0071a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final t f4875p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        protected t f4876q;

        protected a(t tVar) {
            this.f4875p = tVar;
            if (tVar.C()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f4876q = r();
        }

        private static void q(Object obj, Object obj2) {
            u0.a().d(obj).a(obj, obj2);
        }

        private t r() {
            return this.f4875p.I();
        }

        public final t j() {
            t tVarE = e();
            if (tVarE.A()) {
                return tVarE;
            }
            throw androidx.glance.appwidget.protobuf.a.AbstractC0071a.i(tVarE);
        }

        @Override // androidx.glance.appwidget.protobuf.j0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public t e() {
            if (!this.f4876q.C()) {
                return this.f4876q;
            }
            this.f4876q.D();
            return this.f4876q;
        }

        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVarC = a().c();
            aVarC.f4876q = e();
            return aVarC;
        }

        protected final void m() {
            if (this.f4876q.C()) {
                return;
            }
            n();
        }

        protected void n() {
            t tVarR = r();
            q(tVarR, this.f4876q);
            this.f4876q = tVarR;
        }

        @Override // androidx.glance.appwidget.protobuf.k0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public t a() {
            return this.f4875p;
        }

        public a p(t tVar) {
            if (a().equals(tVar)) {
                return this;
            }
            m();
            q(this.f4876q, tVar);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    protected static class b extends androidx.glance.appwidget.protobuf.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t f4877b;

        public b(t tVar) {
            this.f4877b = tVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class c extends k {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum d {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static final boolean B(t tVar, boolean z10) {
        byte bByteValue = ((Byte) tVar.q(d.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zC = u0.a().d(tVar).c(tVar);
        if (z10) {
            tVar.r(d.SET_MEMOIZED_IS_INITIALIZED, zC ? tVar : null);
        }
        return zC;
    }

    protected static u.d F(u.d dVar) {
        int size = dVar.size();
        return dVar.d(size == 0 ? 10 : size * 2);
    }

    protected static Object H(j0 j0Var, String str, Object[] objArr) {
        return new w0(j0Var, str, objArr);
    }

    protected static <T extends Throwable> t J(t tVar, InputStream inputStream) throws T {
        try {
            return k(K(tVar, g.g(inputStream), m.b()));
        } catch (Throwable failure) {
            throw (T) failure;
        }
    }

    static <T extends Throwable> t K(t tVar, g gVar, m mVar) throws T {
        t tVarI = tVar.I();
        try {
            y0 y0VarD = u0.a().d(tVarI);
            y0VarD.i(tVarI, h.O(gVar), mVar);
            y0VarD.b(tVarI);
            return tVarI;
        } catch (Throwable failure) {
            if (failure instanceof v) {
                v e11 = (v) failure;
                if (e11.a()) {
                    e11 = new v(e11);
                }
                throw (T) e11.k(tVarI);
            }
            if (failure instanceof d1) {
                throw (T) ((d1) failure).a().k(tVarI);
            }
            if (failure instanceof IOException) {
                IOException e12 = (IOException) failure;
                if (e12.getCause() instanceof v) {
                    throw (T) ((v) e12.getCause());
                }
                throw (T) new v(e12).k(tVarI);
            }
            if (failure instanceof RuntimeException) {
                RuntimeException e13 = (RuntimeException) failure;
                if (e13.getCause() instanceof v) {
                    throw (T) ((v) e13.getCause());
                }
                throw (T) e13;
            }
            throw (T) failure;
        }
    }

    protected static void L(Class cls, t tVar) {
        tVar.E();
        defaultInstanceMap.put(cls, tVar);
    }

    private static t k(t tVar) throws v {
        if (tVar == null || tVar.A()) {
            return tVar;
        }
        throw tVar.h().a().k(tVar);
    }

    private int o(y0 y0Var) {
        return y0Var == null ? u0.a().d(this).e(this) : y0Var.e(this);
    }

    protected static u.d t() {
        return v0.j();
    }

    static t u(Class cls) {
        t tVar = defaultInstanceMap.get(cls);
        if (tVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                tVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (tVar != null) {
            return tVar;
        }
        t tVarA = ((t) h1.i(cls)).a();
        if (tVarA == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, tVarA);
        return tVarA;
    }

    static Object z(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public final boolean A() {
        return B(this, true);
    }

    boolean C() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    protected void D() {
        u0.a().d(this).b(this);
        E();
    }

    void E() {
        this.memoizedSerializedSize &= IntCompanionObject.MAX_VALUE;
    }

    @Override // androidx.glance.appwidget.protobuf.j0
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public final a c() {
        return (a) q(d.NEW_BUILDER);
    }

    t I() {
        return (t) q(d.NEW_MUTABLE_INSTANCE);
    }

    void M(int i10) {
        this.memoizedHashCode = i10;
    }

    void N(int i10) {
        if (i10 >= 0) {
            this.memoizedSerializedSize = (i10 & IntCompanionObject.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    public final a O() {
        return ((a) q(d.NEW_BUILDER)).p(this);
    }

    @Override // androidx.glance.appwidget.protobuf.j0
    public int b() {
        return g(null);
    }

    @Override // androidx.glance.appwidget.protobuf.j0
    public void d(i iVar) {
        u0.a().d(this).h(this, j.P(iVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return u0.a().d(this).d(this, (t) obj);
        }
        return false;
    }

    @Override // androidx.glance.appwidget.protobuf.a
    int g(y0 y0Var) {
        if (!C()) {
            if (x() != Integer.MAX_VALUE) {
                return x();
            }
            int iO = o(y0Var);
            N(iO);
            return iO;
        }
        int iO2 = o(y0Var);
        if (iO2 >= 0) {
            return iO2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iO2);
    }

    public int hashCode() {
        if (C()) {
            return n();
        }
        if (y()) {
            M(n());
        }
        return w();
    }

    Object j() {
        return q(d.BUILD_MESSAGE_INFO);
    }

    void l() {
        this.memoizedHashCode = 0;
    }

    void m() {
        N(IntCompanionObject.MAX_VALUE);
    }

    int n() {
        return u0.a().d(this).g(this);
    }

    protected final a p() {
        return (a) q(d.NEW_BUILDER);
    }

    protected Object q(d dVar) {
        return s(dVar, null, null);
    }

    protected Object r(d dVar, Object obj) {
        return s(dVar, obj, null);
    }

    protected abstract Object s(d dVar, Object obj, Object obj2);

    public String toString() {
        return l0.f(this, super.toString());
    }

    @Override // androidx.glance.appwidget.protobuf.k0
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final t a() {
        return (t) q(d.GET_DEFAULT_INSTANCE);
    }

    int w() {
        return this.memoizedHashCode;
    }

    int x() {
        return this.memoizedSerializedSize & IntCompanionObject.MAX_VALUE;
    }

    boolean y() {
        return w() == 0;
    }
}
