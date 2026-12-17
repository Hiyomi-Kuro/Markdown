package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t extends androidx.datastore.preferences.protobuf.a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, t> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected h1 unknownFields = h1.c();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a extends androidx.datastore.preferences.protobuf.a.AbstractC0058a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final t f4159p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        protected t f4160q;

        protected a(t tVar) {
            this.f4159p = tVar;
            if (tVar.C()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f4160q = q();
        }

        private static void p(Object obj, Object obj2) {
            v0.a().d(obj).a(obj, obj2);
        }

        private t q() {
            return this.f4159p.I();
        }

        public final t j() {
            t tVarE = e();
            if (tVarE.A()) {
                return tVarE;
            }
            throw androidx.datastore.preferences.protobuf.a.AbstractC0058a.i(tVarE);
        }

        @Override // androidx.datastore.preferences.protobuf.k0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public t e() {
            if (!this.f4160q.C()) {
                return this.f4160q;
            }
            this.f4160q.D();
            return this.f4160q;
        }

        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVarC = a().c();
            aVarC.f4160q = e();
            return aVarC;
        }

        protected final void m() {
            if (this.f4160q.C()) {
                return;
            }
            n();
        }

        protected void n() {
            t tVarQ = q();
            p(tVarQ, this.f4160q);
            this.f4160q = tVarQ;
        }

        @Override // androidx.datastore.preferences.protobuf.l0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public t a() {
            return this.f4159p;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    protected static class b extends androidx.datastore.preferences.protobuf.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t f4161b;

        public b(t tVar) {
            this.f4161b = tVar;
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
        boolean zC = v0.a().d(tVar).c(tVar);
        if (z10) {
            tVar.r(d.SET_MEMOIZED_IS_INITIALIZED, zC ? tVar : null);
        }
        return zC;
    }

    protected static u.b F(u.b bVar) {
        int size = bVar.size();
        return bVar.d(size == 0 ? 10 : size * 2);
    }

    protected static Object H(k0 k0Var, String str, Object[] objArr) {
        return new x0(k0Var, str, objArr);
    }

    protected static t J(t tVar, InputStream inputStream) throws v {
        return k(K(tVar, g.g(inputStream), m.b()));
    }

    static t K(t tVar, g gVar, m mVar) throws v {
        t tVarI = tVar.I();
        try {
            z0 z0VarD = v0.a().d(tVarI);
            z0VarD.h(tVarI, h.O(gVar), mVar);
            z0VarD.b(tVarI);
            return tVarI;
        } catch (f1 e10) {
            throw e10.a().k(tVarI);
        } catch (v e11) {
            if (e11.a()) {
                e11 = new v(e11);
            }
            throw e11.k(tVarI);
        } catch (IOException e12) {
            if (e12.getCause() instanceof v) {
                throw ((v) e12.getCause());
            }
            throw new v(e12).k(tVarI);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof v) {
                throw ((v) e13.getCause());
            }
            throw e13;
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

    private int o(z0 z0Var) {
        return z0Var == null ? v0.a().d(this).e(this) : z0Var.e(this);
    }

    protected static u.b t() {
        return w0.j();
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
        t tVarA = ((t) j1.i(cls)).a();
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
        v0.a().d(this).b(this);
        E();
    }

    void E() {
        this.memoizedSerializedSize &= IntCompanionObject.MAX_VALUE;
    }

    @Override // androidx.datastore.preferences.protobuf.k0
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

    @Override // androidx.datastore.preferences.protobuf.k0
    public int b() {
        return g(null);
    }

    @Override // androidx.datastore.preferences.protobuf.k0
    public void d(i iVar) throws java.io.IOException {
        v0.a().d(this).i(this, j.P(iVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return v0.a().d(this).d(this, (t) obj);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.a
    int g(z0 z0Var) {
        if (!C()) {
            if (x() != Integer.MAX_VALUE) {
                return x();
            }
            int iO = o(z0Var);
            N(iO);
            return iO;
        }
        int iO2 = o(z0Var);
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
        return v0.a().d(this).g(this);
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
        return m0.f(this, super.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.l0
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
