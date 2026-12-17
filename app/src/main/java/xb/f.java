package xb;



import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import lc.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class f implements xb.n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f23197d = p.L0(f.class.getCanonicalName(), ".", "");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final xb.n f23198e = new a("NO_LOCKS", InterfaceC0395f.f23207a, xb.e.f23196b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final xb.k f23199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0395f f23200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23201c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends f {
        a(String str, InterfaceC0395f interfaceC0395f, xb.k kVar) {
            super(str, interfaceC0395f, kVar, null);
        }

        private static /* synthetic */ void j(int i10) {
            String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 1 ? 3 : 2];
            if (i10 != 1) {
                objArr[0] = "source";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            }
            if (i10 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            } else {
                objArr[1] = "recursionDetectedDefault";
            }
            if (i10 != 1) {
                objArr[2] = "recursionDetectedDefault";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // xb.f
        protected o p(String str, Object obj) {
            if (str == null) {
                j(0);
            }
            o oVarA = o.a();
            if (oVarA == null) {
                j(1);
            }
            return oVarA;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends j {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Object f23202s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f fVar, l9.a aVar, Object obj) {
            super(fVar, aVar);
            this.f23202s = obj;
        }

        private static /* synthetic */ void a(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"));
        }

        @Override // xb.f.h
        protected o f(boolean z10) {
            o oVarD = o.d(this.f23202s);
            if (oVarD == null) {
                a(0);
            }
            return oVarD;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c extends k {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ l9.l f23204t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ l9.l f23205u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(f fVar, l9.a aVar, l9.l lVar, l9.l lVar2) {
            super(fVar, aVar);
            this.f23204t = lVar;
            this.f23205u = lVar2;
        }

        private static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[i10 != 2 ? 2 : 3];
            if (i10 != 2) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            } else {
                objArr[0] = "value";
            }
            if (i10 != 2) {
                objArr[1] = "recursionDetected";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            }
            if (i10 == 2) {
                objArr[2] = "doPostCompute";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalArgumentException(str2);
            }
        }

        @Override // xb.f.h
        protected o f(boolean z10) {
            l9.l lVar = this.f23204t;
            if (lVar == null) {
                o oVarF = super.f(z10);
                if (oVarF == null) {
                    a(0);
                }
                return oVarF;
            }
            o oVarD = o.d(lVar.m(Boolean.valueOf(z10)));
            if (oVarD == null) {
                a(1);
            }
            return oVarD;
        }

        @Override // xb.f.i
        protected void g(Object obj) {
            if (obj == null) {
                a(2);
            }
            this.f23205u.m(obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d extends e implements xb.a {
        /* synthetic */ d(f fVar, ConcurrentMap concurrentMap, a aVar) {
            this(fVar, concurrentMap);
        }

        private static /* synthetic */ void c(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "computation";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i10 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // xb.f.e, xb.a
        public Object a(Object obj, l9.a aVar) {
            if (aVar == null) {
                c(2);
            }
            Object objA = super.a(obj, aVar);
            if (objA == null) {
                c(3);
            }
            return objA;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private d(f fVar, ConcurrentMap concurrentMap) {
            super(fVar, concurrentMap, null);
            if (fVar == null) {
                c(0);
            }
            if (concurrentMap == null) {
                c(1);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class e extends l implements xb.b {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements l9.l {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Object m(g gVar) {
                return gVar.f23209b.b();
            }

            @Override
            public Object m(Object codexArg1) {
                return m((g) codexArg1);
            }
        }

        /* synthetic */ e(f fVar, ConcurrentMap concurrentMap, a aVar) {
            this(fVar, concurrentMap);
        }

        private static /* synthetic */ void c(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i10 != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public Object a(Object obj, l9.a aVar) {
            if (aVar == null) {
                c(2);
            }
            return m(new g(obj, aVar));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private e(f fVar, ConcurrentMap concurrentMap) {
            super(fVar, concurrentMap, new a());
            if (fVar == null) {
                c(0);
            }
            if (concurrentMap == null) {
                c(1);
            }
        }
    }

    /* JADX INFO: renamed from: xb.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface InterfaceC0395f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final InterfaceC0395f f23207a = new a();

        /* JADX INFO: renamed from: xb.f$f$a */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements InterfaceC0395f {
            a() {
            }

            private static /* synthetic */ void b(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
            }

            @Override // xb.f.InterfaceC0395f
            public RuntimeException a(Throwable th) {
                if (th == null) {
                    b(0);
                }
                throw ic.c.b(th);
            }
        }

        RuntimeException a(Throwable th);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f23208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l9.a f23209b;

        public g(Object obj, l9.a aVar) {
            this.f23208a = obj;
            this.f23209b = aVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f23208a.equals(((g) obj).f23208a);
        }

        public int hashCode() {
            return this.f23208a.hashCode();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class h implements xb.j {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final f f23210p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final l9.a f23211q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private volatile Object f23212r;

        public h(f fVar, l9.a aVar) {
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
            this.f23212r = n.NOT_COMPUTED;
            this.f23210p = fVar;
            this.f23211q = aVar;
        }

        private static /* synthetic */ void a(int i10) {
            String str = (i10 == 2 || i10 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 2 || i10 == 3) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 == 2 || i10 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i10 != 2 && i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x0042 A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x004d A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        @Override // l9.a
        public Object b() {
            Object objB;
            o oVarF;
            Object obj = this.f23212r;
            if (!(obj instanceof n)) {
                return ic.l.f(obj);
            }
            this.f23210p.f23199a.lock();
            try {
                Object obj2 = this.f23212r;
                if (obj2 instanceof n) {
                    n nVar = n.COMPUTING;
                    if (obj2 == nVar) {
                        this.f23212r = n.RECURSION_WAS_DETECTED;
                        o oVarF2 = f(true);
                        if (!oVarF2.c()) {
                            objB = oVarF2.b();
                        } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                            oVarF = f(false);
                            if (oVarF.c()) {
                                this.f23212r = nVar;
                                try {
                                    objB = this.f23211q.b();
                                    c(objB);
                                    this.f23212r = objB;
                                } catch (Throwable th) {
                                    if (ic.c.a(th)) {
                                        this.f23212r = n.NOT_COMPUTED;
                                        throw th;
                                    }
                                    if (this.f23212r == n.COMPUTING) {
                                        this.f23212r = ic.l.c(th);
                                    }
                                    throw this.f23210p.f23200b.a(th);
                                }
                            } else {
                                objB = oVarF.b();
                            }
                        } else {
                            this.f23212r = nVar;
                            objB = this.f23211q.b();
                            c(objB);
                            this.f23212r = objB;
                        }
                    } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                        oVarF = f(false);
                        if (oVarF.c()) {
                            objB = oVarF.b();
                        } else {
                            this.f23212r = nVar;
                            objB = this.f23211q.b();
                            c(objB);
                            this.f23212r = objB;
                        }
                    } else {
                        this.f23212r = nVar;
                        objB = this.f23211q.b();
                        c(objB);
                        this.f23212r = objB;
                    }
                } else {
                    objB = ic.l.f(obj2);
                }
                this.f23210p.f23199a.unlock();
                return objB;
            } catch (Throwable th2) {
                this.f23210p.f23199a.unlock();
                throw th2;
            }
        }

        protected void c(Object obj) {
        }

        protected o f(boolean z10) {
            o oVarP = this.f23210p.p("in a lazy value", null);
            if (oVarP == null) {
                a(2);
            }
            return oVarP;
        }

        public boolean k() {
            return (this.f23212r == n.NOT_COMPUTED || this.f23212r == n.COMPUTING) ? false : true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class i extends h {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private volatile xb.l f23213s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(f fVar, l9.a aVar) {
            super(fVar, aVar);
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
            this.f23213s = null;
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // xb.f.h, l9.a
        public Object b() {
            xb.l lVar = this.f23213s;
            return (lVar == null || !lVar.b()) ? super.b() : lVar.a();
        }

        @Override // xb.f.h
        protected final void c(Object obj) {
            this.f23213s = new xb.l(obj);
            try {
                g(obj);
            } finally {
                this.f23213s = null;
            }
        }

        protected abstract void g(Object obj);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class j extends h implements xb.i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(f fVar, l9.a aVar) {
            super(fVar, aVar);
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
        }

        private static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // xb.f.h, l9.a
        public Object b() {
            Object objB = super.b();
            if (objB == null) {
                a(2);
            }
            return objB;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class k extends i implements xb.i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(f fVar, l9.a aVar) {
            super(fVar, aVar);
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
        }

        private static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // xb.f.i, xb.f.h, l9.a
        public Object b() {
            Object objB = super.b();
            if (objB == null) {
                a(2);
            }
            return objB;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class l implements xb.h {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final f f23214p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ConcurrentMap f23215q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final l9.l f23216r;

        public l(f fVar, ConcurrentMap concurrentMap, l9.l lVar) {
            if (fVar == null) {
                c(0);
            }
            if (concurrentMap == null) {
                c(1);
            }
            if (lVar == null) {
                c(2);
            }
            this.f23214p = fVar;
            this.f23215q = concurrentMap;
            this.f23216r = lVar;
        }

        private static /* synthetic */ void c(int i10) {
            String str = (i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 3 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 == 3 || i10 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        private AssertionError f(Object obj, Object obj2) {
            return (AssertionError) f.q(new AssertionError("Inconsistent key detected. " + n.COMPUTING + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + this.f23214p));
        }

        private AssertionError g(Object obj, Object obj2) {
            AssertionError assertionError = (AssertionError) f.q(new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + this.f23214p));
            if (assertionError == null) {
                c(4);
            }
            return assertionError;
        }

        private AssertionError i(Object obj, Throwable th) {
            return (AssertionError) f.q(new AssertionError("Unable to remove " + obj + " under " + this.f23214p, th));
        }

        protected o h(Object obj, boolean z10) {
            o oVarP = this.f23214p.p("", obj);
            if (oVarP == null) {
                c(3);
            }
            return oVarP;
        }

        @Override // l9.l
        public Object m(Object obj) {
            Object obj2 = this.f23215q.get(obj);
            if (obj2 != null && obj2 != n.COMPUTING) {
                return ic.l.d(obj2);
            }
            this.f23214p.f23199a.lock();
            Object obj3 = null;
            locked: {
                try {
                    Object obj4 = this.f23215q.get(obj);
                    if (obj4 == n.COMPUTING) {
                        obj4 = n.RECURSION_WAS_DETECTED;
                        o oVarH = h(obj, true);
                        if (!oVarH.c()) {
                            obj3 = oVarH.b();
                            break locked;
                        }
                    }
                    if (obj4 == n.RECURSION_WAS_DETECTED) {
                        o oVarH2 = h(obj, false);
                        if (!oVarH2.c()) {
                            obj3 = oVarH2.b();
                            break locked;
                        }
                    }
                    if (obj4 != null) {
                        obj3 = ic.l.d(obj4);
                        break locked;
                    }
                    AssertionError assertionErrorG = null;
                    try {
                        this.f23215q.put(obj, n.COMPUTING);
                        Object objM = this.f23216r.m(obj);
                        Object objPut = this.f23215q.put(obj, ic.l.b(objM));
                        if (objPut == n.COMPUTING) {
                            obj3 = objM;
                            break locked;
                        }
                        assertionErrorG = g(obj, objPut);
                        throw assertionErrorG;
                    } catch (Throwable th) {
                        if (ic.c.a(th)) {
                            Object objRemove;
                            try {
                                objRemove = this.f23215q.remove(obj);
                            } catch (Throwable th2) {
                                throw i(obj, th2);
                            }
                            if (objRemove != n.COMPUTING) {
                                throw f(obj, objRemove);
                            }
                            throw (RuntimeException) th;
                        }
                        if (th == assertionErrorG) {
                            try {
                                this.f23215q.remove(obj);
                            } catch (Throwable th3) {
                                throw i(obj, th3);
                            }
                            throw this.f23214p.f23200b.a(th);
                        }
                        Object objPut2 = this.f23215q.put(obj, ic.l.c(th));
                        if (objPut2 != n.COMPUTING) {
                            throw g(obj, objPut2);
                        }
                        throw this.f23214p.f23200b.a(th);
                    }
                } catch (Throwable th4) {
                    this.f23214p.f23199a.unlock();
                    throw th4;
                }
            }
            this.f23214p.f23199a.unlock();
            return obj3;
        }

        @Override // xb.h
        public boolean s(Object obj) {
            Object obj2 = this.f23215q.get(obj);
            return (obj2 == null || obj2 == n.COMPUTING) ? false : true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class m extends l implements xb.g {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(f fVar, ConcurrentMap concurrentMap, l9.l lVar) {
            super(fVar, concurrentMap, lVar);
            if (fVar == null) {
                c(0);
            }
            if (concurrentMap == null) {
                c(1);
            }
            if (lVar == null) {
                c(2);
            }
        }

        private static /* synthetic */ void c(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // xb.f.l, l9.l
        public Object m(Object obj) {
            Object objM = super.m(obj);
            if (objM == null) {
                c(3);
            }
            return objM;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private enum n {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f23221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f23222b;

        private o(Object obj, boolean z10) {
            this.f23221a = obj;
            this.f23222b = z10;
        }

        public static o a() {
            return new o(null, true);
        }

        public static o d(Object obj) {
            return new o(obj, false);
        }

        public Object b() {
            return this.f23221a;
        }

        public boolean c() {
            return this.f23222b;
        }

        public String toString() {
            return c() ? "FALL_THROUGH" : String.valueOf(this.f23221a);
        }
    }

    /* synthetic */ f(String str, InterfaceC0395f interfaceC0395f, xb.k kVar, a aVar) {
        this(str, interfaceC0395f, kVar);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    private static /* synthetic */ void j(int i10) {
        String str = (i10 == 10 || i10 == 13 || i10 == 20 || i10 == 37) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 10 || i10 == 13 || i10 == 20 || i10 == 37) ? 2 : 3];
        if (i10 == 1 || i10 == 3 || i10 == 5) {
            objArr[0] = "exceptionHandlingStrategy";
        } else if (i10 != 6) {
            switch (i10) {
                case 8:
                    objArr[0] = "exceptionHandlingStrategy";
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                case 14:
                case 16:
                case 19:
                case 21:
                    objArr[0] = "compute";
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                case 13:
                case 20:
                case 37:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                    break;
                case 12:
                case 17:
                case 25:
                case 27:
                    objArr[0] = "onRecursiveCall";
                    break;
                case 15:
                case 18:
                case 22:
                    objArr[0] = "map";
                    break;
                case 23:
                case 24:
                case 26:
                case 28:
                case 30 /* 30 */:
                case 31:
                case 32:
                case 34:
                    objArr[0] = "computable";
                    break;
                case 29:
                case 33:
                    objArr[0] = "postCompute";
                    break;
                case 35:
                    objArr[0] = "source";
                    break;
                case 36:
                    objArr[0] = "throwable";
                    break;
                default:
                    objArr[0] = "debugText";
                    break;
            }
        } else {
            objArr[0] = "lock";
        }
        if (i10 == 10 || i10 == 13) {
            objArr[1] = "createMemoizedFunction";
        } else if (i10 == 20) {
            objArr[1] = "createMemoizedFunctionWithNullableValues";
        } else if (i10 != 37) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        } else {
            objArr[1] = "sanitizeStackTrace";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "<init>";
                break;
            case 7:
            case 8:
                objArr[2] = "replaceExceptionHandling";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createMemoizedFunction";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 13:
            case 20:
            case 37:
                break;
            case 19:
            case 21:
            case 22:
                objArr[2] = "createMemoizedFunctionWithNullableValues";
                break;
            case 23:
            case 24:
            case 25:
                objArr[2] = "createLazyValue";
                break;
            case 26:
            case 27:
                objArr[2] = "createRecursionTolerantLazyValue";
                break;
            case 28:
            case 29:
                objArr[2] = "createLazyValueWithPostCompute";
                break;
            case 30 /* 30 */:
                objArr[2] = "createNullableLazyValue";
                break;
            case 31:
                objArr[2] = "createRecursionTolerantNullableLazyValue";
                break;
            case 32:
            case 33:
                objArr[2] = "createNullableLazyValueWithPostCompute";
                break;
            case 34:
                objArr[2] = "compute";
                break;
            case 35:
                objArr[2] = "recursionDetectedDefault";
                break;
            case 36:
                objArr[2] = "sanitizeStackTrace";
                break;
            default:
                objArr[2] = "createWithExceptionHandling";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 10 && i10 != 13 && i10 != 20 && i10 != 37) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    private static ConcurrentMap m() {
        return new ConcurrentHashMap(3, 1.0f, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Throwable q(Throwable th) {
        if (th == null) {
            j(36);
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i10 = 0;
        while (i10 < length) {
            if (!stackTrace[i10].getClassName().startsWith(f23197d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i10, length);
                th.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
                return th;
            }
            i10++;
        }
        i10 = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i10, length);
        th.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
        return th;
    }

    @Override // xb.n
    public xb.h a(l9.l lVar) {
        if (lVar == null) {
            j(19);
        }
        xb.h hVarO = o(lVar, m());
        if (hVarO == null) {
            j(20);
        }
        return hVarO;
    }

    @Override // xb.n
    public xb.b b() {
        return new e(this, m(), null);
    }

    @Override // xb.n
    public xb.i c(l9.a aVar, l9.l lVar, l9.l lVar2) {
        if (aVar == null) {
            j(28);
        }
        if (lVar2 == null) {
            j(29);
        }
        return new c(this, aVar, lVar, lVar2);
    }

    @Override // xb.n
    public xb.a d() {
        return new d(this, m(), null);
    }

    @Override // xb.n
    public xb.g e(l9.l lVar) {
        if (lVar == null) {
            j(9);
        }
        xb.g gVarN = n(lVar, m());
        if (gVarN == null) {
            j(10);
        }
        return gVarN;
    }

    @Override // xb.n
    public xb.i f(l9.a aVar) {
        if (aVar == null) {
            j(23);
        }
        return new j(this, aVar);
    }

    @Override // xb.n
    public xb.i g(l9.a aVar, Object obj) {
        if (aVar == null) {
            j(26);
        }
        if (obj == null) {
            j(27);
        }
        return new b(this, aVar, obj);
    }

    @Override // xb.n
    public xb.j h(l9.a aVar) {
        if (aVar == null) {
            j(30);
        }
        return new h(this, aVar);
    }

    @Override // xb.n
    public Object i(l9.a aVar) {
        if (aVar == null) {
            j(34);
        }
        this.f23199a.lock();
        try {
            Object objB = aVar.b();
            this.f23199a.unlock();
            return objB;
        } catch (Throwable th) {
            try {
                throw this.f23200b.a(th);
            } catch (Throwable th2) {
                this.f23199a.unlock();
                throw th2;
            }
        }
    }

    public xb.g n(l9.l lVar, ConcurrentMap concurrentMap) {
        if (lVar == null) {
            j(14);
        }
        if (concurrentMap == null) {
            j(15);
        }
        return new m(this, concurrentMap, lVar);
    }

    public xb.h o(l9.l lVar, ConcurrentMap concurrentMap) {
        if (lVar == null) {
            j(21);
        }
        if (concurrentMap == null) {
            j(22);
        }
        return new l(this, concurrentMap, lVar);
    }

    protected o p(String str, Object obj) {
        String str2;
        if (str == null) {
            j(35);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Recursion detected ");
        sb2.append(str);
        if (obj == null) {
            str2 = "";
        } else {
            str2 = "on input: " + obj;
        }
        sb2.append(str2);
        sb2.append(" under ");
        sb2.append(this);
        throw ((AssertionError) q(new AssertionError(sb2.toString())));
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " (" + this.f23201c + ")";
    }

    private f(String str, InterfaceC0395f interfaceC0395f, xb.k kVar) {
        if (str == null) {
            j(4);
        }
        if (interfaceC0395f == null) {
            j(5);
        }
        if (kVar == null) {
            j(6);
        }
        this.f23199a = kVar;
        this.f23200b = interfaceC0395f;
        this.f23201c = str;
    }

    public f(String str) {
        this(str, (Runnable) null, (l9.l) null);
    }

    public f(String str, Runnable runnable, l9.l lVar) {
        this(str, InterfaceC0395f.f23207a, xb.k.f23223a.a(runnable, lVar));
    }
}
