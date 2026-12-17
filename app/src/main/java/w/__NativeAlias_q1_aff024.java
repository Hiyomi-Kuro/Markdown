package w;

import kotlin.jvm.internal.IntCompanionObject;
import s.k3;
import s.m3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_q1_aff024 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f21294f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f21295g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final s.__NativeAlias_p_a0f149 f21296h = new s.__NativeAlias_p_a0f149(0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m3 f21297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f21298b = Long.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private s.__NativeAlias_p_a0f149 f21299c = f21296h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f21301e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final boolean a(float f10) {
            return Math.abs(f10) < 0.01f;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f21302s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f21303t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        float f21304u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f21305v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f21307x;

        b(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21305v = obj;
            this.f21307x |= IntCompanionObject.MIN_VALUE;
            return __NativeAlias_q1_aff024.this.c(null, null, this);
        }
    }

    public __NativeAlias_q1_aff024(s.l lVar) {
        this.f21297a = lVar.a(k3.P(m9.m.f14419a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 d(__NativeAlias_q1_aff024 q1Var, float f10, l9.l lVar, long j10) {
        if (q1Var.f21298b == Long.MIN_VALUE) {
            q1Var.f21298b = j10;
        }
        s.__NativeAlias_p_a0f149 pVar = new s.__NativeAlias_p_a0f149(q1Var.f21301e);
        long jB = f10 == 0.0f ? q1Var.f21297a.b(new s.__NativeAlias_p_a0f149(q1Var.f21301e), f21296h, q1Var.f21299c) : o9.a.d((j10 - q1Var.f21298b) / f10);
        m3 m3Var = q1Var.f21297a;
        s.__NativeAlias_p_a0f149 pVar2 = f21296h;
        float f11 = ((s.__NativeAlias_p_a0f149) m3Var.d(jB, pVar, pVar2, q1Var.f21299c)).f();
        q1Var.f21299c = (s.__NativeAlias_p_a0f149) q1Var.f21297a.c(jB, pVar, pVar2, q1Var.f21299c);
        q1Var.f21298b = j10;
        float f12 = q1Var.f21301e - f11;
        q1Var.f21301e = f11;
        lVar.m(Float.valueOf(f12));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 e(__NativeAlias_q1_aff024 q1Var, l9.l lVar, long j10) {
        float f10 = q1Var.f21301e;
        q1Var.f21301e = 0.0f;
        lVar.m(Float.valueOf(f10));
        return y8.n0.f23721a;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0077 A[Catch: all -> 0x0035, PHI: r12 r13 r14
  0x0077: PHI (r12v4 float) = (r12v2 float), (r12v5 float) binds: [B:29:0x0071, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x0077: PHI (r13v6 l9.l) = (r13v2 l9.l), (r13v7 l9.l) binds: [B:29:0x0071, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x0077: PHI (r14v16 l9.a) = (r14v8 l9.a), (r14v17 l9.a) binds: [B:29:0x0071, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:43:0x00bb, B:20:0x004a, B:35:0x0095, B:30:0x0077, B:32:0x0081, B:37:0x009c, B:40:0x00a8), top: B:48:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:43:0x00bb, B:20:0x004a, B:35:0x0095, B:30:0x0077, B:32:0x0081, B:37:0x009c, B:40:0x00a8), top: B:48:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    /* JADX WARN: Code duplicated, block: B:35:0x0095 A[Catch: all -> 0x0035, PHI: r12 r13 r14
  0x0095: PHI (r12v5 float) = (r12v4 float), (r12v9 float) binds: [B:33:0x0092, B:21:0x004d] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r13v7 l9.l) = (r13v6 l9.l), (r13v10 l9.l) binds: [B:33:0x0092, B:21:0x004d] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r14v17 l9.a) = (r14v16 l9.a), (r14v18 l9.a) binds: [B:33:0x0092, B:21:0x004d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:43:0x00bb, B:20:0x004a, B:35:0x0095, B:30:0x0077, B:32:0x0081, B:37:0x009c, B:40:0x00a8), top: B:48:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009c A[Catch: all -> 0x0035, PHI: r13 r14
  0x009c: PHI (r13v3 l9.l) = (r13v6 l9.l), (r13v7 l9.l) binds: [B:31:0x007f, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r14v11 l9.a) = (r14v16 l9.a), (r14v17 l9.a) binds: [B:31:0x007f, B:36:0x009a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:43:0x00bb, B:20:0x004a, B:35:0x0095, B:30:0x0077, B:32:0x0081, B:37:0x009c, B:40:0x00a8), top: B:48:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:43:0x00bb, B:20:0x004a, B:35:0x0095, B:30:0x0077, B:32:0x0081, B:37:0x009c, B:40:0x00a8), top: B:48:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0092 -> B:35:0x0095). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(l9.l r12, l9.a r13, c9.e r14) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w.q1.c(l9.l, l9.a, c9.e):java.lang.Object");
    }

    public final void f(float f10) {
        this.f21301e = f10;
    }
}
