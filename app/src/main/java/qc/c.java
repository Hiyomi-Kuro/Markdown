package qc;

import kotlin.jvm.internal.LongCompanionObject;
import tc.f0;
import tc.i0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f17067a = new j(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f17068b = i0.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f17069c = i0.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f0 f17070d = new f0("BUFFERED");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final f0 f17071e = new f0("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f0 f17072f = new f0("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f0 f17073g = new f0("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final f0 f17074h = new f0("POISONED");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final f0 f17075i = new f0("DONE_RCV");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final f0 f17076j = new f0("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final f0 f17077k = new f0("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final f0 f17078l = new f0("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final f0 f17079m = new f0("SUSPEND");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final f0 f17080n = new f0("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final f0 f17081o = new f0("FAILED");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final f0 f17082p = new f0("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final f0 f17083q = new f0("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final f0 f17084r = new f0("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final f0 f17085s = new f0("NO_CLOSE_CAUSE");

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a extends m9.q implements l9.p {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f17086y = new a();

        a() {
            super(2, c.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return y(((Number) obj).longValue(), (j) obj2);
        }

        public final j y(long j10, j jVar) {
            return c.x(j10, jVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long A(int i10) {
        if (i10 != 0) {
            return i10 != Integer.MAX_VALUE ? i10 : LongCompanionObject.MAX_VALUE;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(oc.m mVar, Object obj, l9.l lVar) {
        Object objW = mVar.W(obj, null, lVar);
        if (objW == null) {
            return false;
        }
        mVar.Y(objW);
        return true;
    }

    static /* synthetic */ boolean C(oc.m mVar, Object obj, l9.l lVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            lVar = null;
        }
        return B(mVar, obj, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(long j10, boolean z10) {
        return (z10 ? 4611686018427387904L : 0L) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(long j10, int i10) {
        return (((long) i10) << 60) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j x(long j10, j jVar) {
        return new j(j10, jVar, jVar.y(), 0);
    }

    public static final j n() {
        return f17067a;
    }

    public static final int g() {
        return f17069c;
    }

    public static final tc.f0 k() {
        return f17071e;
    }

    public static final tc.f0 q() {
        return f17072f;
    }

    public static final tc.f0 p() {
        return f17073g;
    }

    public static final tc.f0 o() {
        return f17074h;
    }

    public static final tc.f0 f() {
        return f17075i;
    }

    public static final tc.f0 j() {
        return f17076j;
    }

    public static final tc.f0 i() {
        return f17077k;
    }

    public static final tc.f0 r() {
        return f17079m;
    }

    public static final tc.f0 s() {
        return f17080n;
    }

    public static final tc.f0 h() {
        return f17081o;
    }

    public static final tc.f0 m() {
        return f17082p;
    }

    public static final tc.f0 d() {
        return f17083q;
    }

    public static final tc.f0 e() {
        return f17084r;
    }

    public static final tc.f0 l() {
        return f17085s;
    }

    public static final t9.f y() {
        return a.f17086y;
    }

    public static final f0 z() {
        return f17078l;
    }
}
