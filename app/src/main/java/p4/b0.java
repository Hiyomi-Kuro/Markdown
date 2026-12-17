package p4;

import kotlin.jvm.internal.IntCompanionObject;
import oc.q1;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.j0 f15899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.p f15900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final qc.d f15901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p4.b f15902d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.l f15903q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b0 f15904r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ l9.p f15905s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l9.l lVar, b0 b0Var, l9.p pVar) {
            super(1);
            this.f15903q = lVar;
            this.f15904r = b0Var;
            this.f15905s = pVar;
        }

        public final void a(Throwable th) {
            n0 n0Var;
            this.f15903q.m(th);
            this.f15904r.f15901c.m(th);
            do {
                Object objF = qc.h.f(this.f15904r.f15901c.j());
                if (objF != null) {
                    this.f15905s.u(objF, th);
                    n0Var = n0.f23721a;
                } else {
                    n0Var = null;
                }
            } while (n0Var != null);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f15906t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15907u;

        b(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((b) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return b0.this.new b(eVar);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0051 A[PHI: r1 r6
  0x0051: PHI (r1v1 l9.p) = (r1v2 l9.p), (r1v4 l9.p) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
  0x0051: PHI (r6v5 java.lang.Object) = (r6v12 java.lang.Object), (r6v0 java.lang.Object) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            if (r1.u(r6, r5) == r0) goto L17;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005a -> B:18:0x005d). Please report as a decompilation issue!!! */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            l9.p pVar;
            Object objF = d9.b.f();
            int i10 = this.f15907u;
            if (i10 == 0) {
                y8.y.b(obj);
                if (b0.this.f15902d.b() <= 0) {
                    throw new IllegalStateException("Check failed.");
                }
                oc.k0.g(b0.this.f15899a);
                pVar = b0.this.f15900b;
                qc.d dVar = b0.this.f15901c;
                this.f15906t = pVar;
                this.f15907u = 1;
                obj = dVar.k(this);
                if (obj != objF) {
                    this.f15906t = null;
                    this.f15907u = 2;
                }
                return objF;
            }
            if (i10 == 1) {
                pVar = (l9.p) this.f15906t;
                y8.y.b(obj);
                this.f15906t = null;
                this.f15907u = 2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            if (b0.this.f15902d.a() == 0) {
                return n0.f23721a;
            }
            oc.k0.g(b0.this.f15899a);
            pVar = b0.this.f15900b;
            qc.d dVar2 = b0.this.f15901c;
            this.f15906t = pVar;
            this.f15907u = 1;
            obj = dVar2.k(this);
            if (obj != objF) {
                this.f15906t = null;
                this.f15907u = 2;
            }
            return objF;
        }
    }

    public b0(oc.j0 j0Var, l9.l lVar, l9.p pVar, l9.p pVar2) {
        m9.t.e(j0Var, "scope");
        m9.t.e(lVar, "onComplete");
        m9.t.e(pVar, "onUndeliveredElement");
        m9.t.e(pVar2, "consumeMessage");
        this.f15899a = j0Var;
        this.f15900b = pVar2;
        this.f15901c = qc.g.b(IntCompanionObject.MAX_VALUE, null, null, 6, null);
        this.f15902d = new p4.b(0);
        q1 q1Var = (q1) j0Var.getCoroutineContext().c(q1.f15017k);
        if (q1Var != null) {
            q1Var.V(new a(lVar, this, pVar));
        }
    }

    public final void e(Object obj) {
        Object objN = this.f15901c.n(obj);
        if (objN instanceof qc.h.a) {
            Throwable thE = qc.h.e(objN);
            if (thE != null) {
                p4.b0.<RuntimeException>sneakyThrow(thE);
                throw new AssertionError(thE);
            }
            throw new qc.n("Channel was closed normally");
        }
        if (!qc.h.i(objN)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f15902d.c() == 0) {
            oc.k.d(this.f15899a, null, null, new b(null), 3, null);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void sneakyThrow(Throwable failure) throws T {
        throw (T) failure;
    }
}
