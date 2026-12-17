package rc;

import java.util.Arrays;
import kotlin.jvm.internal.IntCompanionObject;
import oc.q1;
import oc.u1;
import oc.y0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class v extends sc.b implements q, d, sc.m {
    private int A;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f17546t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f17547u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final qc.a f17548v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object[] f17549w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f17550x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f17551y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f17552z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements y0 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final v f17553p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public long f17554q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final Object f17555r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final c9.e f17556s;

        public a(v vVar, long j10, Object obj, c9.e eVar) {
            this.f17553p = vVar;
            this.f17554q = j10;
            this.f17555r = obj;
            this.f17556s = eVar;
        }

        @Override // oc.y0
        public void a() {
            this.f17553p.A(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17557a;

        static {
            int[] iArr = new int[qc.a.values().length];
            try {
                iArr[qc.a.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[qc.a.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[qc.a.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f17557a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class c extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f17558s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f17559t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f17560u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f17561v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f17562w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f17564y;

        c(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f17562w = obj;
            this.f17564y |= IntCompanionObject.MIN_VALUE;
            return v.C(v.this, null, this);
        }
    }

    public v(int i10, int i11, qc.a aVar) {
        this.f17546t = i10;
        this.f17547u = i11;
        this.f17548v = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(a aVar) {
        synchronized (this) {
            if (aVar.f17554q < M()) {
                return;
            }
            Object[] objArr = this.f17549w;
            m9.t.b(objArr);
            if (w.f(objArr, aVar.f17554q) != aVar) {
                return;
            }
            w.g(objArr, aVar.f17554q, w.f17565a);
            B();
            n0 n0Var = n0.f23721a;
        }
    }

    private final void B() {
        if (this.f17547u != 0 || this.A > 1) {
            Object[] objArr = this.f17549w;
            m9.t.b(objArr);
            while (this.A > 0 && w.f(objArr, (M() + ((long) R())) - 1) == w.f17565a) {
                this.A--;
                w.g(objArr, M() + ((long) R()), null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009a A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
    
        if (r10 == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, rc.e] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [sc.b] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, rc.v] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [rc.e] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [sc.d] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, rc.x] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [rc.x] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00be -> B:16:0x003e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ <T extends Throwable> Object C(v vVar, e eVar, c9.e eVar2) throws T {
        c stateMachine;
        if (eVar2 instanceof c) {
            stateMachine = (c) eVar2;
            int previousState = stateMachine.f17564y;
            if ((previousState & IntCompanionObject.MIN_VALUE) != 0) {
                stateMachine.f17564y = previousState - IntCompanionObject.MIN_VALUE;
            } else {
                stateMachine = vVar.new c(eVar2);
            }
        } else {
            stateMachine = vVar.new c(eVar2);
        }

        Object result = stateMachine.f17562w;
        Object suspended = d9.b.f();
        int state = stateMachine.f17564y;

        v owner;
        e collector;
        x subscription;
        q1 job;

        if (state == 0) {
            y8.y.b(result);
            owner = vVar;
            collector = eVar;
            subscription = (x) owner.f();
            try {
                job = (q1) stateMachine.getContext().c(q1.f15017k);
            } catch (Throwable failure) {
                owner.j(subscription);
                throw (T) failure;
            }
        } else if (state == 1) {
            subscription = (x) stateMachine.f17560u;
            collector = (e) stateMachine.f17559t;
            owner = (v) stateMachine.f17558s;
            try {
                y8.y.b(result);
            } catch (Throwable failure) {
                owner.j(subscription);
                throw (T) failure;
            }
            try {
                job = (q1) stateMachine.getContext().c(q1.f15017k);
            } catch (Throwable failure) {
                owner.j(subscription);
                throw (T) failure;
            }
        } else if (state == 2 || state == 3) {
            job = (q1) stateMachine.f17561v;
            subscription = (x) stateMachine.f17560u;
            collector = (e) stateMachine.f17559t;
            owner = (v) stateMachine.f17558s;
            try {
                y8.y.b(result);
            } catch (Throwable failure) {
                owner.j(subscription);
                throw (T) failure;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        while (true) {
            try {
                Object value = owner.W(subscription);
                if (value == w.f17565a) {
                    stateMachine.f17558s = owner;
                    stateMachine.f17559t = collector;
                    stateMachine.f17560u = subscription;
                    stateMachine.f17561v = job;
                    stateMachine.f17564y = 2;
                    if (owner.z(subscription, stateMachine) == suspended) {
                        return suspended;
                    }
                } else {
                    if (job != null) {
                        u1.j(job);
                    }
                    stateMachine.f17558s = owner;
                    stateMachine.f17559t = collector;
                    stateMachine.f17560u = subscription;
                    stateMachine.f17561v = job;
                    stateMachine.f17564y = 3;
                    if (collector.c(value, stateMachine) == suspended) {
                        return suspended;
                    }
                }
            } catch (Throwable failure) {
                owner.j(subscription);
                throw (T) failure;
            }
        }
    }

    private final void D(long j10) {
        sc.d[] dVarArr;
        if (sc.b.d((sc.b) this) != 0 && (dVarArr = sc.b.e((sc.b) this)) != null) {
            for (sc.d dVar : dVarArr) {
                if (dVar != null) {
                    x xVar = (x) dVar;
                    long j11 = xVar.f17566a;
                    if (j11 >= 0 && j11 < j10) {
                        xVar.f17566a = j10;
                    }
                }
            }
        }
        this.f17551y = j10;
    }

    private final void G() {
        Object[] objArr = this.f17549w;
        m9.t.b(objArr);
        w.g(objArr, M(), null);
        this.f17552z--;
        long jM = M() + 1;
        if (this.f17550x < jM) {
            this.f17550x = jM;
        }
        if (this.f17551y < jM) {
            D(jM);
        }
    }

    static /* synthetic */ <T extends Throwable> Object H(v vVar, Object obj, c9.e eVar) throws T {
        if (vVar.p(obj)) {
            return n0.f23721a;
        }
        Object objI = vVar.<T>I(obj, eVar);
        return objI == d9.b.f() ? objI : n0.f23721a;
    }

    private final <T extends Throwable> Object I(Object obj, c9.e eVar) throws T {
        Throwable th;
        c9.e[] eVarArrK;
        a aVar;
        oc.n nVar = new oc.n(d9.b.c(eVar), 1);
        nVar.C();
        c9.e[] eVarArrK2 = sc.c.f18327a;
        synchronized (this) {
            try {
                if (T(obj)) {
                    try {
                        y8.x.a aVar2 = y8.x.f23732q;
                        nVar.o(y8.x.b(n0.f23721a));
                        eVarArrK = K(eVarArrK2);
                        aVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw (T) th;
                    }
                } else {
                    try {
                        aVar = new a(this, M() + ((long) R()), obj, nVar);
                        J(aVar);
                        this.A++;
                        if (this.f17547u == 0) {
                            eVarArrK2 = K(eVarArrK2);
                        }
                        eVarArrK = eVarArrK2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw (T) th;
                    }
                }
                if (aVar != null) {
                    oc.p.a(nVar, aVar);
                }
                for (c9.e eVar2 : eVarArrK) {
                    if (eVar2 != null) {
                        y8.x.a aVar3 = y8.x.f23732q;
                        eVar2.o(y8.x.b(n0.f23721a));
                    }
                }
                Object objV = nVar.v();
                if (objV == d9.b.f()) {
                    e9.h.c(eVar);
                }
                return objV == d9.b.f() ? objV : n0.f23721a;
            } catch (Throwable th4) {
                throw (T) th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(Object obj) {
        int iR = R();
        Object[] objArrS = this.f17549w;
        if (objArrS == null) {
            objArrS = S(null, 0, 2);
        } else if (iR >= objArrS.length) {
            objArrS = S(objArrS, iR, objArrS.length * 2);
        }
        w.g(objArrS, M() + ((long) iR), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [c9.e[]] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final c9.e[] K(c9.e[] eVarArr) {
        sc.d[] dVarArr;
        x xVar;
        c9.e eVar;
        int length = eVarArr.length;
        if (sc.b.d((sc.b) this) != 0 && (dVarArr = sc.b.e((sc.b) this)) != null) {
            int length2 = dVarArr.length;
            int i10 = 0;
            while (i10 < length2) {
                sc.d dVar = dVarArr[i10];
                if (dVar == null || (eVar = (xVar = (x) dVar).f17567b) == null || V(xVar) < 0) {
                    eVarArr = eVarArr;
                } else {
                    if (length >= eVarArr.length) {
                        eVarArr = eVarArr;
                        eVarArr = eVarArr;
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) eVarArr, Math.max(2, eVarArr.length * 2));
                        m9.t.d(objArrCopyOf, "copyOf(...)");
                        eVarArr = (c9.e[]) objArrCopyOf;
                    }
                    eVarArr = eVarArr;
                    eVarArr = eVarArr;
                    ((c9.e[]) eVarArr)[length] = eVar;
                    xVar.f17567b = null;
                    length++;
                }
                i10++;
                eVarArr = eVarArr;
            }
            eVarArr = eVarArr;
        }
        return (c9.e[]) eVarArr;
    }

    private final long L() {
        return M() + ((long) this.f17552z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long M() {
        return Math.min(this.f17551y, this.f17550x);
    }

    private final Object O(long j10) {
        Object[] objArr = this.f17549w;
        m9.t.b(objArr);
        Object objF = w.f(objArr, j10);
        return objF instanceof a ? ((a) objF).f17555r : objF;
    }

    private final long P() {
        return M() + ((long) this.f17552z) + ((long) this.A);
    }

    private final int Q() {
        return (int) ((M() + ((long) this.f17552z)) - this.f17550x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int R() {
        return this.f17552z + this.A;
    }

    private final Object[] S(Object[] objArr, int i10, int i11) {
        if (i11 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i11];
        this.f17549w = objArr2;
        if (objArr != null) {
            long jM = M();
            for (int i12 = 0; i12 < i10; i12++) {
                long j10 = ((long) i12) + jM;
                w.g(objArr2, j10, w.f(objArr, j10));
            }
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean T(Object obj) {
        if (k() == 0) {
            return U(obj);
        }
        if (this.f17552z >= this.f17547u && this.f17551y <= this.f17550x) {
            int i10 = b.f17557a[this.f17548v.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                return true;
            }
        }
        J(obj);
        int i11 = this.f17552z + 1;
        this.f17552z = i11;
        if (i11 > this.f17547u) {
            G();
        }
        if (Q() > this.f17546t) {
            X(this.f17550x + 1, this.f17551y, L(), P());
        }
        return true;
    }

    private final boolean U(Object obj) {
        if (this.f17546t == 0) {
            return true;
        }
        J(obj);
        int i10 = this.f17552z + 1;
        this.f17552z = i10;
        if (i10 > this.f17546t) {
            G();
        }
        this.f17551y = M() + ((long) this.f17552z);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long V(x xVar) {
        long j10 = xVar.f17566a;
        if (j10 >= L() && (this.f17547u > 0 || j10 > M() || this.A == 0)) {
            return -1L;
        }
        return j10;
    }

    private final Object W(x xVar) {
        Object obj;
        c9.e[] eVarArrY = sc.c.f18327a;
        synchronized (this) {
            try {
                long jV = V(xVar);
                if (jV < 0) {
                    obj = w.f17565a;
                } else {
                    long j10 = xVar.f17566a;
                    Object objO = O(jV);
                    xVar.f17566a = jV + 1;
                    eVarArrY = Y(j10);
                    obj = objO;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (c9.e eVar : eVarArrY) {
            if (eVar != null) {
                y8.x.a aVar = y8.x.f23732q;
                eVar.o(y8.x.b(n0.f23721a));
            }
        }
        return obj;
    }

    private final void X(long j10, long j11, long j12, long j13) {
        long jMin = Math.min(j11, j10);
        for (long jM = M(); jM < jMin; jM++) {
            Object[] objArr = this.f17549w;
            m9.t.b(objArr);
            w.g(objArr, jM, null);
        }
        this.f17550x = j10;
        this.f17551y = j11;
        this.f17552z = (int) (j12 - jMin);
        this.A = (int) (j13 - j12);
    }

    private final Object z(x xVar, c9.e eVar) {
        oc.n nVar = new oc.n(d9.b.c(eVar), 1);
        nVar.C();
        synchronized (this) {
            try {
                if (V(xVar) < 0) {
                    xVar.f17567b = nVar;
                } else {
                    y8.x.a aVar = y8.x.f23732q;
                    nVar.o(y8.x.b(n0.f23721a));
                }
                n0 n0Var = n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objV = nVar.v();
        if (objV == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objV == d9.b.f() ? objV : n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // sc.b
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public x g() {
        return new x();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // sc.b
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public x[] h(int i10) {
        return new x[i10];
    }

    protected final Object N() {
        Object[] objArr = this.f17549w;
        m9.t.b(objArr);
        return w.f(objArr, (this.f17550x + ((long) Q())) - 1);
    }

    public final c9.e[] Y(long j10) {
        long j11;
        long j12;
        long j13;
        sc.d[] dVarArr;
        if (j10 > this.f17551y) {
            return sc.c.f18327a;
        }
        long jM = M();
        long j14 = ((long) this.f17552z) + jM;
        if (this.f17547u == 0 && this.A > 0) {
            j14++;
        }
        if (sc.b.d((sc.b) this) != 0 && (dVarArr = sc.b.e((sc.b) this)) != null) {
            for (sc.d dVar : dVarArr) {
                if (dVar != null) {
                    long j15 = ((x) dVar).f17566a;
                    if (j15 >= 0 && j15 < j14) {
                        j14 = j15;
                    }
                }
            }
        }
        if (j14 <= this.f17551y) {
            return sc.c.f18327a;
        }
        long jL = L();
        int iMin = k() > 0 ? Math.min(this.A, this.f17547u - ((int) (jL - j14))) : this.A;
        c9.e[] eVarArr = sc.c.f18327a;
        long j16 = ((long) this.A) + jL;
        if (iMin > 0) {
            eVarArr = new c9.e[iMin];
            Object[] objArr = this.f17549w;
            m9.t.b(objArr);
            j13 = 1;
            long j17 = jL;
            int i10 = 0;
            while (true) {
                if (jL >= j16) {
                    j11 = jM;
                    j12 = j14;
                    jL = j17;
                    break;
                }
                Object objF = w.f(objArr, jL);
                j11 = jM;
                tc.f0 f0Var = w.f17565a;
                if (objF != f0Var) {
                    m9.t.c(objF, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objF;
                    int i11 = i10 + 1;
                    j12 = j14;
                    eVarArr[i10] = aVar.f17556s;
                    w.g(objArr, jL, f0Var);
                    w.g(objArr, j17, aVar.f17555r);
                    long j18 = j17 + 1;
                    if (i11 >= iMin) {
                        jL = j18;
                        break;
                    }
                    i10 = i11;
                    j17 = j18;
                } else {
                    j12 = j14;
                }
                jL++;
                jM = j11;
                j14 = j12;
            }
        } else {
            j11 = jM;
            j12 = j14;
            j13 = 1;
        }
        c9.e[] eVarArr2 = eVarArr;
        int i12 = (int) (jL - j11);
        long j19 = k() == 0 ? jL : j12;
        long jMax = Math.max(this.f17550x, jL - ((long) Math.min(this.f17546t, i12)));
        if (this.f17547u == 0 && jMax < j16) {
            Object[] objArr2 = this.f17549w;
            m9.t.b(objArr2);
            if (m9.t.a(w.f(objArr2, jMax), w.f17565a)) {
                jL += j13;
                jMax += j13;
            }
        }
        X(jMax, j19, jL, j16);
        B();
        return !(eVarArr2.length == 0) ? K(eVarArr2) : eVarArr2;
    }

    public final long Z() {
        long j10 = this.f17550x;
        if (j10 < this.f17551y) {
            this.f17551y = j10;
        }
        return j10;
    }

    @Override // rc.u, rc.d
    public Object a(e eVar, c9.e eVar2) {
        return C(this, eVar, eVar2);
    }

    @Override // sc.m
    public d b(c9.i iVar, int i10, qc.a aVar) {
        return w.e(this, iVar, i10, aVar);
    }

    @Override // rc.q, rc.e
    public Object c(Object obj, c9.e eVar) {
        return H(this, obj, eVar);
    }

    @Override // rc.q
    public void n() {
        synchronized (this) {
            X(L(), this.f17551y, L(), P());
        }
    }

    @Override // rc.q
    public boolean p(Object obj) {
        int i10;
        boolean z10;
        c9.e[] eVarArrK = sc.c.f18327a;
        synchronized (this) {
            if (T(obj)) {
                eVarArrK = K(eVarArrK);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (c9.e eVar : eVarArrK) {
            if (eVar != null) {
                y8.x.a aVar = y8.x.f23732q;
                eVar.o(y8.x.b(n0.f23721a));
            }
        }
        return z10;
    }
}
