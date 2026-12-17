package rc;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.IntCompanionObject;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class f0 extends sc.b implements r, d, sc.m {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17437u = AtomicReferenceFieldUpdater.newUpdater(f0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f17438t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f17439s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f17440t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f17441u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f17442v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f17443w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f17444x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f17446z;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f17444x = obj;
            this.f17446z |= IntCompanionObject.MIN_VALUE;
            return f0.this.a(null, this);
        }
    }

    public f0(Object obj) {
        this._state$volatile = obj;
    }

    private final boolean s(Object obj, Object obj2) {
        int i10;
        sc.d[] dVarArrL;
        synchronized (this) {
            Object obj3 = f17437u.get(this);
            if (obj != null && !m9.t.a(obj3, obj)) {
                return false;
            }
            if (m9.t.a(obj3, obj2)) {
                return true;
            }
            f17437u.set(this, obj2);
            int i11 = this.f17438t;
            if ((i11 & 1) != 0) {
                this.f17438t = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.f17438t = i12;
            sc.d[] dVarArrL2 = l();
            n0 n0Var = n0.f23721a;
            while (true) {
                h0[] h0VarArr = (h0[]) dVarArrL2;
                if (h0VarArr != null) {
                    for (h0 h0Var : h0VarArr) {
                        if (h0Var != null) {
                            h0Var.g();
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.f17438t;
                    if (i10 == i12) {
                        this.f17438t = i12 + 1;
                        return true;
                    }
                    dVarArrL = l();
                    n0 n0Var2 = n0.f23721a;
                }
                dVarArrL2 = dVarArrL;
                i12 = i10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[Catch: all -> 0x0042, PHI: r2 r6 r7 r8 r11
  0x008f: PHI (r2v4 oc.q1) = (r2v2 oc.q1), (r2v3 oc.q1), (r2v3 oc.q1), (r2v9 oc.q1) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x008f: PHI (r6v4 rc.h0) = (r6v2 rc.h0), (r6v3 rc.h0), (r6v3 rc.h0), (r6v10 rc.h0) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x008f: PHI (r7v2 rc.e) = (r7v0 rc.e), (r7v1 rc.e), (r7v1 rc.e), (r7v6 rc.e) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x008f: PHI (r8v4 rc.f0) = (r8v2 rc.f0), (r8v3 rc.f0), (r8v3 rc.f0), (r8v10 rc.f0) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x008f: PHI (r11v5 java.lang.Object) = (r11v3 java.lang.Object), (r11v4 java.lang.Object), (r11v4 java.lang.Object), (r11v18 java.lang.Object) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0099 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x009e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c3 -> B:29:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d5 -> B:29:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // rc.u, rc.d
    public java.lang.Object a(rc.e r11, c9.e r12) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rc.f0.a(rc.e, c9.e):java.lang.Object");
    }

    @Override // sc.m
    public d b(c9.i iVar, int i10, qc.a aVar) {
        return g0.d(this, iVar, i10, aVar);
    }

    @Override // rc.q, rc.e
    public Object c(Object obj, c9.e eVar) {
        setValue(obj);
        return n0.f23721a;
    }

    @Override // rc.r, rc.e0
    public Object getValue() {
        tc.f0 f0Var = sc.p.f18366a;
        Object obj = f17437u.get(this);
        if (obj == f0Var) {
            return null;
        }
        return obj;
    }

    @Override // rc.r
    public boolean i(Object obj, Object obj2) {
        if (obj == null) {
            obj = sc.p.f18366a;
        }
        if (obj2 == null) {
            obj2 = sc.p.f18366a;
        }
        return s(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // sc.b
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public h0 g() {
        return new h0();
    }

    @Override // rc.q
    public void n() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // sc.b
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public h0[] h(int i10) {
        return new h0[i10];
    }

    @Override // rc.q
    public boolean p(Object obj) {
        setValue(obj);
        return true;
    }

    @Override // rc.r
    public void setValue(Object obj) {
        if (obj == null) {
            obj = sc.p.f18366a;
        }
        s(null, obj);
    }
}
