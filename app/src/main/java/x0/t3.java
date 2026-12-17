package x0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t3 extends a0 {
    public static final a C = new a(null);
    public static final int D = 8;
    private static final rc.r E = rc.g0.a(a1.a.b());
    private static final AtomicReference F = new AtomicReference(Boolean.FALSE);
    private p.l0 A;
    private final c B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f22820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f22821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f22822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private oc.q1 f22823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Throwable f22824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f22825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f22826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p.p0 f22827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final z0.c f22828i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f22829j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f22830k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p.o0 f22831l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final i2 f22832m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p.o0 f22833n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p.o0 f22834o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f22835p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Set f22836q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private oc.m f22837r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f22838s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f22839t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b f22840u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f22841v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final rc.r f22842w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final f1.q f22843x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final oc.y f22844y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final c9.i f22845z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(c cVar) {
            a1.g gVar;
            a1.g gVarAdd;
            do {
                gVar = (a1.g) t3.E.getValue();
                gVarAdd = gVar.__r971Add((Object) cVar);
                if (gVar == gVarAdd) {
                    return;
                }
            } while (!t3.E.i(gVar, gVarAdd));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(c cVar) {
            a1.g gVar;
            a1.g gVarRemove;
            do {
                gVar = (a1.g) t3.E.getValue();
                gVarRemove = gVar.__r971Remove((Object) cVar);
                if (gVar == gVarRemove) {
                    return;
                }
            } while (!t3.E.i(gVar, gVarRemove));
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f22846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f22847b;

        public b(boolean z10, Throwable th) {
            this.f22846a = z10;
            this.f22847b = th;
        }

        public Throwable a() {
            return this.f22847b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class c {
        public c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum d {
        ShutDown,
        ShuttingDown,
        Inactive,
        InactivePendingWork,
        Idle,
        PendingWork;


        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ f9.a f22856w = f9.b.a(values());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f22857t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f22858u;

        e(c9.e eVar) {
            super(2, eVar);
        }

        @Override
        public final Object u(Object state, Object continuation) {
            return u((d) state, (c9.e) continuation);
        }
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(d dVar, c9.e eVar) {
            return ((e) a(dVar, eVar)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            e eVar2 = new e(eVar);
            eVar2.f22858u = obj;
            return eVar2;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f22857t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            return e9.b.a(((d) this.f22858u) == d.ShutDown);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class __Nested_f_r971 extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f22859t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f22860u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f22861v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ l9.q f22863x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ u1 f22864y;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f22865t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private /* synthetic */ Object f22866u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ l9.q f22867v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ u1 f22868w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(l9.q qVar, u1 u1Var, c9.e eVar) {
                super(2, eVar);
                this.f22867v = qVar;
                this.f22868w = u1Var;
            }

            @Override
            public final Object u(Object scope, Object continuation) {
                return u((oc.j0) scope, (c9.e) continuation);
            }
            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(oc.j0 j0Var, c9.e eVar) {
                return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                a aVar = new a(this.f22867v, this.f22868w, eVar);
                aVar.f22866u = obj;
                return aVar;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f22865t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    oc.j0 j0Var = (oc.j0) this.f22866u;
                    l9.q qVar = this.f22867v;
                    u1 u1Var = this.f22868w;
                    this.f22865t = 1;
                    if (qVar.l(j0Var, u1Var, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                return y8.n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        __Nested_f_r971(l9.q qVar, u1 u1Var, c9.e eVar) {
            super(2, eVar);
            this.f22863x = qVar;
            this.f22864y = u1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x007a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x007c A[Catch: all -> 0x006f, LOOP:0: B:11:0x0033->B:28:0x007c, LOOP_END, TryCatch #0 {all -> 0x006f, blocks: (B:4:0x0007, B:6:0x0019, B:8:0x0022, B:11:0x0033, B:13:0x0043, B:15:0x004f, B:17:0x0058, B:19:0x0061, B:24:0x0071, B:25:0x0074, B:28:0x007c, B:38:0x00a5, B:29:0x007f, B:30:0x0085, B:32:0x008b, B:34:0x0093, B:37:0x00a1), top: B:48:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x00a5 A[EDGE_INSN: B:51:0x00a5->B:38:0x00a5 BREAK  A[LOOP:0: B:11:0x0033->B:28:0x007c], SYNTHETIC] */
        public static final y8.n0 F(t3 t3Var, Set set, h1.l lVar) {
            oc.m mVarI0;
            synchronized (t3Var.f22822c) {
                try {
                    if (((d) t3Var.f22842w.getValue()).compareTo(d.Idle) >= 0) {
                        p.p0 p0Var = t3Var.f22827h;
                        if (set instanceof z0.e) {
                            p.a1 a1VarE = ((z0.e) set).e();
                            Object[] objArr = a1VarE.f15256b;
                            long[] jArr = a1VarE.f15255a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i10 = 0;
                                while (true) {
                                    long j10 = jArr[i10];
                                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i10 != length) {
                                            break;
                                        }
                                        i10++;
                                    } else {
                                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                                        for (int i12 = 0; i12 < i11; i12++) {
                                            if ((255 & j10) < 128) {
                                                Object obj = objArr[(i10 << 3) + i12];
                                                if (!(obj instanceof h1.n0) || ((h1.n0) obj).l(h1.h.a(1))) {
                                                    p0Var.h(obj);
                                                }
                                            }
                                            j10 >>= 8;
                                        }
                                        if (i11 != 8) {
                                            break;
                                        }
                                        if (i10 != length) {
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                            }
                        } else {
                            for (Object obj2 : set) {
                                if (!(obj2 instanceof h1.n0) || ((h1.n0) obj2).l(h1.h.a(1))) {
                                    p0Var.h(obj2);
                                }
                            }
                        }
                        mVarI0 = t3Var.i0();
                    } else {
                        mVarI0 = null;
                    }
                } catch (Throwable th) {
                    throw t3.<RuntimeException>sneakyThrow(th);
                }
            }
            if (mVarI0 != null) {
                y8.x.a aVar = y8.x.f23732q;
                mVarI0.o(y8.x.b(y8.n0.f23721a));
            }
            return y8.n0.f23721a;
        }

        @Override
        public final Object u(Object scope, Object continuation) {
            return u((oc.j0) scope, (c9.e) continuation);
        }
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((__Nested_f_r971) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            __Nested_f_r971 fVar = t3.this.new __Nested_f_r971(this.f22863x, this.f22864y, eVar);
            fVar.f22861v = obj;
            return fVar;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0096 A[Catch: all -> 0x009a, TryCatch #3 {all -> 0x009a, blocks: (B:24:0x0090, B:26:0x0096, B:29:0x009c), top: B:54:0x0090 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00c2 A[Catch: all -> 0x00c6, TryCatch #0 {all -> 0x00c6, blocks: (B:37:0x00bc, B:39:0x00c2, B:42:0x00c8), top: B:48:0x00bc }] */
        /* JADX WARN: Code duplicated, block: B:48:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:54:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // e9.a
        public final Object z(Object obj) {
            oc.q1 q1VarK;
            h1.g gVar;
            Throwable th;
            Object obj2;
            t3 t3Var;
            Object obj3;
            t3 t3Var2;
            Object objF = d9.b.f();
            int i10 = this.f22860u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                gVar = (h1.g) this.f22859t;
                q1VarK = (oc.q1) this.f22861v;
                try {
                    y8.y.b(obj);
                    gVar.a();
                    obj3 = t3.this.f22822c;
                    t3Var2 = t3.this;
                    synchronized (obj3) {
                        try {
                            if (t3Var2.f22823d == q1VarK) {
                                t3Var2.f22823d = null;
                            }
                            t3Var2.i0();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    t3.C.d(t3.this.B);
                    return y8.n0.f23721a;
                } catch (Throwable th3) {
                    th = th3;
                    gVar.a();
                    obj2 = t3.this.f22822c;
                    t3Var = t3.this;
                    synchronized (obj2) {
                        try {
                            if (t3Var.f22823d == q1VarK) {
                                t3Var.f22823d = null;
                            }
                            t3Var.i0();
                            t3.C.d(t3.this.B);
                            throw t3.<RuntimeException>sneakyThrow(th);
                        } catch (Throwable th4) {
                            throw t3.<RuntimeException>sneakyThrow(th4);
                        }
                    }
                }
            }
            y8.y.b(obj);
            q1VarK = oc.u1.k(((oc.j0) this.f22861v).getCoroutineContext());
            t3.this.K0(q1VarK);
            h1.l.a aVar = h1.l.f11412e;
            final t3 t3Var3 = t3.this;
            h1.g gVarH = aVar.h(new l9.p() { // from class: x0.u3
                @Override // l9.p
                public final Object u(Object obj4, Object obj5) {
                    return t3.__Nested_f_r971.F(t3Var3, (Set) obj4, (h1.l) obj5);
                }
            });
            t3.C.c(t3.this.B);
            try {
                List listU0 = t3.this.u0();
                int size = listU0.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((r0) listU0.get(i11)).D();
                }
                a aVar2 = new a(this.f22863x, this.f22864y, null);
                this.f22861v = q1VarK;
                this.f22859t = gVarH;
                this.f22860u = 1;
                if (oc.k0.f(aVar2, this) == objF) {
                    return objF;
                }
                gVar = gVarH;
                gVar.a();
                obj3 = t3.this.f22822c;
                t3Var2 = t3.this;
                synchronized (obj3) {
                    if (t3Var2.f22823d == q1VarK) {
                        t3Var2.f22823d = null;
                    }
                    t3Var2.i0();
                    t3.C.d(t3.this.B);
                    return y8.n0.f23721a;
                }
            } catch (Throwable th5) {
                gVar = gVarH;
                th = th5;
                gVar.a();
                obj2 = t3.this.f22822c;
                t3Var = t3.this;
                synchronized (obj2) {
                    if (t3Var.f22823d == q1VarK) {
                        t3Var.f22823d = null;
                    }
                    t3Var.i0();
                }
                t3.C.d(t3.this.B);
                throw t3.<RuntimeException>sneakyThrow(th);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class g extends e9.m implements l9.q {
        Object A;
        int B;
        /* synthetic */ Object C;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f22869t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f22870u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f22871v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f22872w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f22873x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Object f22874y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        Object f22875z;

        g(c9.e eVar) {
            super(3, eVar);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0077 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:22:0x0079 A[Catch: all -> 0x002b, LOOP:1: B:12:0x0043->B:22:0x0079, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000d, B:6:0x001a, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0071, B:24:0x0084, B:27:0x0091, B:29:0x009c, B:31:0x00a6, B:33:0x00ac, B:34:0x00b6, B:37:0x00be, B:38:0x00c1, B:41:0x00d1, B:43:0x00dc, B:45:0x00e6, B:47:0x00ec, B:48:0x00f9, B:51:0x0101, B:52:0x0104, B:22:0x0079), top: B:57:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00bc A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:37:0x00be A[Catch: all -> 0x002b, LOOP:3: B:27:0x0091->B:37:0x00be, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000d, B:6:0x001a, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0071, B:24:0x0084, B:27:0x0091, B:29:0x009c, B:31:0x00a6, B:33:0x00ac, B:34:0x00b6, B:37:0x00be, B:38:0x00c1, B:41:0x00d1, B:43:0x00dc, B:45:0x00e6, B:47:0x00ec, B:48:0x00f9, B:51:0x0101, B:52:0x0104, B:22:0x0079), top: B:57:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:50:0x00ff A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:51:0x0101 A[Catch: all -> 0x002b, LOOP:5: B:41:0x00d1->B:51:0x0101, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000d, B:6:0x001a, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0071, B:24:0x0084, B:27:0x0091, B:29:0x009c, B:31:0x00a6, B:33:0x00ac, B:34:0x00b6, B:37:0x00be, B:38:0x00c1, B:41:0x00d1, B:43:0x00dc, B:45:0x00e6, B:47:0x00ec, B:48:0x00f9, B:51:0x0101, B:52:0x0104, B:22:0x0079), top: B:57:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:61:0x0084 A[EDGE_INSN: B:61:0x0084->B:24:0x0084 BREAK  A[LOOP:1: B:12:0x0043->B:22:0x0079], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:0x00c1 A[EDGE_INSN: B:66:0x00c1->B:38:0x00c1 BREAK  A[LOOP:3: B:27:0x0091->B:37:0x00be], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:71:0x0104 A[EDGE_INSN: B:71:0x0104->B:52:0x0104 BREAK  A[LOOP:5: B:41:0x00d1->B:51:0x0101], SYNTHETIC] */
        private static final void F(t3 t3Var, List list, List list2, List list3, p.p0 p0Var, p.p0 p0Var2, p.p0 p0Var3, p.p0 p0Var4) {
            char c10;
            long j10;
            long j11;
            synchronized (t3Var.f22822c) {
                try {
                    list.clear();
                    list2.clear();
                    int size = list3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        r0 r0Var = (r0) list3.get(i10);
                        r0Var.z();
                        t3Var.I0(r0Var);
                    }
                    list3.clear();
                    Object[] objArr = p0Var.f15256b;
                    long[] jArr = p0Var.f15255a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i11 = 0;
                        j10 = 255;
                        while (true) {
                            long j12 = jArr[i11];
                            c10 = 7;
                            j11 = -9187201950435737472L;
                            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i11 != length) {
                                    break;
                                }
                                i11++;
                            } else {
                                int i12 = 8 - ((~(i11 - length)) >>> 31);
                                for (int i13 = 0; i13 < i12; i13++) {
                                    if ((j12 & 255) < 128) {
                                        r0 r0Var2 = (r0) objArr[(i11 << 3) + i13];
                                        r0Var2.z();
                                        t3Var.I0(r0Var2);
                                    }
                                    j12 >>= 8;
                                }
                                if (i12 != 8) {
                                    break;
                                } else if (i11 != length) {
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                        }
                    } else {
                        c10 = 7;
                        j10 = 255;
                        j11 = -9187201950435737472L;
                    }
                    p0Var.m();
                    Object[] objArr2 = p0Var2.f15256b;
                    long[] jArr2 = p0Var2.f15255a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i14 = 0;
                        while (true) {
                            long j13 = jArr2[i14];
                            if ((((~j13) << c10) & j13 & j11) == j11) {
                                if (i14 != length2) {
                                    break;
                                }
                                i14++;
                            } else {
                                int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                for (int i16 = 0; i16 < i15; i16++) {
                                    if ((j13 & j10) < 128) {
                                        ((r0) objArr2[(i14 << 3) + i16]).A();
                                    }
                                    j13 >>= 8;
                                }
                                if (i15 != 8) {
                                    break;
                                } else if (i14 != length2) {
                                    break;
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    p0Var2.m();
                    p0Var3.m();
                    Object[] objArr3 = p0Var4.f15256b;
                    long[] jArr3 = p0Var4.f15255a;
                    int length3 = jArr3.length - 2;
                    if (length3 >= 0) {
                        int i17 = 0;
                        while (true) {
                            long j14 = jArr3[i17];
                            if ((((~j14) << c10) & j14 & j11) == j11) {
                                if (i17 != length3) {
                                    break;
                                }
                                i17++;
                            } else {
                                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                                for (int i19 = 0; i19 < i18; i19++) {
                                    if ((j14 & j10) < 128) {
                                        r0 r0Var3 = (r0) objArr3[(i17 << 3) + i19];
                                        r0Var3.z();
                                        t3Var.I0(r0Var3);
                                    }
                                    j14 >>= 8;
                                }
                                if (i18 != 8) {
                                    break;
                                } else if (i17 != length3) {
                                    break;
                                } else {
                                    i17++;
                                }
                            }
                        }
                    }
                    p0Var4.m();
                    y8.n0 n0Var = y8.n0.f23721a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private static final void G(List list, t3 t3Var) {
            list.clear();
            synchronized (t3Var.f22822c) {
                try {
                    List list2 = t3Var.f22830k;
                    int size = list2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        list.add((z1) list2.get(i10));
                    }
                    t3Var.f22830k.clear();
                    y8.n0 n0Var = y8.n0.f23721a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:111:0x01e9 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:112:0x01eb A[LOOP:4: B:99:0x01ba->B:112:0x01eb, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:248:0x01ee A[EDGE_INSN: B:248:0x01ee->B:113:0x01ee BREAK  A[LOOP:4: B:99:0x01ba->B:112:0x01eb], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:253:0x0172 A[EDGE_INSN: B:253:0x0172->B:81:0x0172 BREAK  A[LOOP:6: B:66:0x0139->B:79:0x016d], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:78:0x016b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:79:0x016d A[LOOP:6: B:66:0x0139->B:79:0x016d, LOOP_END] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r26v0, types: [p.a1, p.p0] */
        /* JADX WARN: Type inference failed for: r4v15, types: [int] */
        /* JADX WARN: Type inference failed for: r4v23 */
        /* JADX WARN: Type inference failed for: r4v24 */
        public static final y8.n0 I(t3 t3Var, p.p0 p0Var, p.p0 p0Var2, List list, List list2, p.p0 p0Var3, List list3, p.p0 p0Var4, Set set, long j10) {
            boolean z10;
            char c10;
            long j11;
            long j12;
            t3 t3Var2 = t3Var;
            List list4 = list;
            List list5 = list3;
            p0Var4 = p0Var4;
            if (t3Var2.o0()) {
                f1.w wVar = f1.w.f9977a;
                Object objA = wVar.a("Recomposer:animation");
                try {
                    t3Var2.f22821b.o(j10);
                    h1.l.f11412e.m();
                    y8.n0 n0Var = y8.n0.f23721a;
                    wVar.b(objA);
                } catch (Throwable th) {
                    f1.w.f9977a.b(objA);
                    throw th;
                }
            }
            Object objA2 = f1.w.f9977a.a("Recomposer:recompose");
            try {
                t3Var2.H0();
                synchronized (t3Var2.f22822c) {
                    try {
                        z0.c cVar = t3Var2.f22828i;
                        Object[] objArr = cVar.f24249p;
                        int iN = cVar.n();
                        z10 = false;
                        for (int i10 = 0; i10 < iN; i10++) {
                            list4.add((r0) objArr[i10]);
                        }
                        t3Var2.f22828i.k();
                        y8.n0 n0Var2 = y8.n0.f23721a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                p0Var.m();
                p0Var2.m();
                while (true) {
                    if (list4.isEmpty() && list2.isEmpty()) {
                        break;
                    }
                    List list6 = list4;
                    List list7 = list5;
                    try {
                        int size = list6.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            r0 r0Var = (r0) list6.get(i11);
                            r0 r0VarA0 = t3Var2.A0(r0Var, p0Var);
                            if (r0VarA0 != null) {
                                list7.add(r0VarA0);
                                y8.n0 n0Var3 = y8.n0.f23721a;
                            }
                            p0Var2.h(r0Var);
                        }
                        list6.clear();
                        if (p0Var.e() || t3Var2.f22828i.n() != 0) {
                            synchronized (t3Var2.f22822c) {
                                try {
                                    List listV0 = t3Var2.v0();
                                    int size2 = listV0.size();
                                    for (int i12 = 0; i12 < size2; i12++) {
                                        r0 r0Var2 = (r0) listV0.get(i12);
                                        if (!p0Var2.a(r0Var2) && r0Var2.c(set)) {
                                            list6.add(r0Var2);
                                        }
                                    }
                                    z0.c cVar2 = t3Var2.f22828i;
                                    int iN2 = cVar2.n();
                                    int i13 = 0;
                                    for (int i14 = 0; i14 < iN2; i14++) {
                                        r0 r0Var3 = (r0) cVar2.f24249p[i14];
                                        if (!p0Var2.a(r0Var3) && !list6.contains(r0Var3)) {
                                            list6.add(r0Var3);
                                            i13++;
                                        } else if (i13 > 0) {
                                            Object[] objArr2 = cVar2.f24249p;
                                            objArr2[i14 - i13] = objArr2[i14];
                                        }
                                    }
                                    int i15 = iN2 - i13;
                                    z8.n.s(cVar2.f24249p, null, i15, iN2);
                                    cVar2.y(i15);
                                    y8.n0 n0Var4 = y8.n0.f23721a;
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                        }
                        if (list6.isEmpty()) {
                            try {
                                G(list2, t3Var2);
                                while (!list2.isEmpty()) {
                                    p0Var3.v(t3Var2.z0(list2, p0Var));
                                    G(list2, t3Var2);
                                }
                                list4 = list6;
                                list5 = list7;
                                z10 = false;
                            } catch (Throwable th4) {
                                t3.D0(t3Var2, th4, null, true, 2, null);
                                F(t3Var, list6, list2, list7, p0Var3, p0Var4, p0Var, p0Var2);
                                y8.n0 n0Var5 = y8.n0.f23721a;
                                f1.w.f9977a.b(objA2);
                                return n0Var5;
                            }
                        } else {
                            t3Var2 = t3Var;
                            list4 = list;
                            list5 = list3;
                            z10 = false;
                        }
                    } catch (Throwable th5) {
                        try {
                            t3.D0(t3Var, th5, null, true, 2, null);
                            F(t3Var, list, list2, list3, p0Var3, p0Var4, p0Var, p0Var2);
                            y8.n0 n0Var6 = y8.n0.f23721a;
                            list.clear();
                            f1.w.f9977a.b(objA2);
                            return n0Var6;
                        } catch (Throwable th6) {
                            list.clear();
                            throw th6;
                        }
                    }
                    f1.w.f9977a.b(objA2);
                }
                h1.l lVarC = h1.l.f11412e.c();
                h1.l q0Var = lVarC instanceof h1.d ? new h1.q0((h1.d) lVarC, null, null, true, false) : new h1.r0(lVarC, null, true, z10);
                try {
                    h1.l lVarL = q0Var.l();
                    try {
                        if (!list5.isEmpty()) {
                            t3Var2.f22820a = t3Var2.m0() + 1;
                            try {
                                int size3 = list5.size();
                                for (int i16 = 0; i16 < size3; i16++) {
                                    p0Var4.h((r0) list5.get(i16));
                                }
                                int size4 = list5.size();
                                for (int i17 = 0; i17 < size4; i17++) {
                                    ((r0) list5.get(i17)).n();
                                }
                                list5.clear();
                            } catch (Throwable th7) {
                                try {
                                    t3.D0(t3Var2, th7, null, false, 6, null);
                                    F(t3Var, list4, list2, list5, p0Var3, p0Var4, p0Var, p0Var2);
                                    y8.n0 n0Var7 = y8.n0.f23721a;
                                    list3.clear();
                                    q0Var.s(lVarL);
                                    q0Var.d();
                                    f1.w.f9977a.b(objA2);
                                    return n0Var7;
                                } catch (Throwable th8) {
                                    list3.clear();
                                    throw th8;
                                }
                            }
                        }
                        if (p0Var3.e()) {
                            try {
                                p0Var4.x(p0Var3);
                                Object[] objArr3 = p0Var3.f15256b;
                                long[] jArr = p0Var3.f15255a;
                                c10 = 7;
                                int length = jArr.length - 2;
                                j11 = 128;
                                int r10 = 0;
                                if (length >= 0) {
                                    while (true) {
                                        long j13 = jArr[r10];
                                        j12 = 255;
                                        if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                                            if (r10 != length) {
                                                break;
                                            }
                                            r10++;
                                        } else {
                                            int i18 = 8 - ((~(r10 - length)) >>> 31);
                                            for (int i19 = 0; i19 < i18; i19++) {
                                                if ((j13 & 255) < 128) {
                                                    ((r0) objArr3[(r10 << 3) + i19]).e();
                                                }
                                                j13 >>= 8;
                                            }
                                            if (i18 != 8) {
                                                break;
                                            }
                                            if (r10 != length) {
                                                break;
                                            }
                                            r10++;
                                        }
                                    }
                                } else {
                                    j12 = 255;
                                }
                                p0Var3.m();
                            } catch (Throwable th9) {
                                try {
                                    t3.D0(t3Var, th9, null, false, 6, null);
                                    F(t3Var, list, list2, list3, p0Var3, p0Var4, p0Var, p0Var2);
                                    y8.n0 n0Var8 = y8.n0.f23721a;
                                    p0Var3.m();
                                    q0Var.s(lVarL);
                                    q0Var.d();
                                    f1.w.f9977a.b(objA2);
                                    return n0Var8;
                                } catch (Throwable th10) {
                                    p0Var3.m();
                                    throw th10;
                                }
                            }
                        } else {
                            c10 = 7;
                            j11 = 128;
                            j12 = 255;
                        }
                        if (p0Var4.e()) {
                            try {
                                Object[] objArr4 = p0Var4.f15256b;
                                long[] jArr2 = p0Var4.f15255a;
                                int length2 = jArr2.length - 2;
                                if (length2 >= 0) {
                                    int i20 = 0;
                                    while (true) {
                                        long j14 = jArr2[i20];
                                        if ((((~j14) << c10) & j14 & (-9187201950435737472L)) == -9187201950435737472L) {
                                            if (i20 != length2) {
                                                break;
                                            }
                                            i20++;
                                        } else {
                                            int i21 = 8 - ((~(i20 - length2)) >>> 31);
                                            for (int i22 = 0; i22 < i21; i22++) {
                                                if ((j14 & j12) < j11) {
                                                    ((r0) objArr4[(i20 << 3) + i22]).A();
                                                }
                                                j14 >>= 8;
                                            }
                                            if (i21 != 8) {
                                                break;
                                            }
                                            if (i20 != length2) {
                                                break;
                                            }
                                            i20++;
                                        }
                                    }
                                }
                                p0Var4.m();
                            } catch (Throwable th11) {
                                try {
                                    t3.D0(t3Var, th11, null, false, 6, null);
                                    F(t3Var, list, list2, list3, p0Var3, p0Var4, p0Var, p0Var2);
                                    y8.n0 n0Var9 = y8.n0.f23721a;
                                    p0Var4.m();
                                    q0Var.s(lVarL);
                                    q0Var.d();
                                    f1.w.f9977a.b(objA2);
                                    return n0Var9;
                                } catch (Throwable th12) {
                                    p0Var4.m();
                                    throw th12;
                                }
                            }
                        }
                        y8.n0 n0Var10 = y8.n0.f23721a;
                        q0Var.s(lVarL);
                        q0Var.d();
                        synchronized (t3Var.f22822c) {
                            t3Var.i0();
                        }
                        h1.l.f11412e.f();
                        p0Var2.m();
                        p0Var.m();
                        t3Var.f22836q = null;
                        f1.w.f9977a.b(objA2);
                        return y8.n0.f23721a;
                    } catch (Throwable th13) {
                        q0Var.s(lVarL);
                        throw th13;
                    }
                } catch (Throwable th14) {
                    q0Var.d();
                    throw th14;
                }
            } catch (Throwable th15) {
                f1.w.f9977a.b(objA2);
                throw t3.<RuntimeException>sneakyThrow(th15);
            }
        }

        @Override
        public final Object l(Object scope, Object value, Object continuation) {
            return l((oc.j0) scope, (u1) value, (c9.e) continuation);
        }
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object l(oc.j0 j0Var, u1 u1Var, c9.e eVar) {
            g gVar = t3.this.new g(eVar);
            gVar.C = u1Var;
            return gVar.z(y8.n0.f23721a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:17:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:20:0x00df  */
        /* JADX WARN: Code duplicated, block: B:23:0x0101  */
        /* JADX WARN: Code duplicated, block: B:25:0x010f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0101 -> B:24:0x0109). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x010f -> B:12:0x00ac). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            int label = this.B;
            u1 frameClock;
            List pendingChanges;
            List recompositionChanges;
            List movableContent;
            p.p0 pendingComposition;
            p.p0 invalidations;
            p.p0 changes;
            Set removed;
            p.p0 sideEffects;
            boolean checkForWork = true;

            if (label == 0) {
                y8.y.b(obj);
                frameClock = (u1) this.C;
                pendingChanges = new ArrayList();
                recompositionChanges = new ArrayList();
                movableContent = new ArrayList();
                pendingComposition = p.b1.b();
                invalidations = p.b1.b();
                changes = new p.p0(0, 1, null);
                removed = z0.f.a(changes);
                sideEffects = p.b1.b();
            } else if (label == 1) {
                sideEffects = (p.p0) this.A;
                removed = (Set) this.f22875z;
                changes = (p.p0) this.f22874y;
                invalidations = (p.p0) this.f22873x;
                pendingComposition = (p.p0) this.f22872w;
                movableContent = (List) this.f22871v;
                recompositionChanges = (List) this.f22870u;
                pendingChanges = (List) this.f22869t;
                frameClock = (u1) this.C;
                y8.y.b(obj);
                checkForWork = false;
            } else if (label == 2) {
                sideEffects = (p.p0) this.A;
                removed = (Set) this.f22875z;
                changes = (p.p0) this.f22874y;
                invalidations = (p.p0) this.f22873x;
                pendingComposition = (p.p0) this.f22872w;
                movableContent = (List) this.f22871v;
                recompositionChanges = (List) this.f22870u;
                pendingChanges = (List) this.f22869t;
                frameClock = (u1) this.C;
                y8.y.b(obj);
                t3.this.j0();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            while (true) {
                if (checkForWork) {
                    if (!t3.this.s0()) {
                        return y8.n0.f23721a;
                    }
                    this.C = frameClock;
                    this.f22869t = pendingChanges;
                    this.f22870u = recompositionChanges;
                    this.f22871v = movableContent;
                    this.f22872w = pendingComposition;
                    this.f22873x = invalidations;
                    this.f22874y = changes;
                    this.f22875z = removed;
                    this.A = sideEffects;
                    this.B = 1;
                    Object work = t3.this.e0(this);
                    if (work == suspended) {
                        return work;
                    }
                }

                checkForWork = false;
                if (!t3.this.H0()) {
                    return suspended;
                }
                v3 frameCallback = new v3(
                        t3.this,
                        changes,
                        sideEffects,
                        pendingChanges,
                        recompositionChanges,
                        pendingComposition,
                        movableContent,
                        invalidations,
                        removed);
                this.C = frameClock;
                this.f22869t = pendingChanges;
                this.f22870u = recompositionChanges;
                this.f22871v = movableContent;
                this.f22872w = pendingComposition;
                this.f22873x = invalidations;
                this.f22874y = changes;
                this.f22875z = removed;
                this.A = sideEffects;
                this.B = 2;
                Object frame = frameClock.p(frameCallback, this);
                if (frame == suspended) {
                    return frame;
                }
                t3.this.j0();
                checkForWork = true;
            }
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public t3(c9.i iVar) {
        f fVar = new f(new l9.a() { // from class: x0.o3
            @Override // l9.a
            public final Object b() {
                return t3.f0(t3.this);
            }
        });
        this.f22821b = fVar;
        this.f22822c = new Object();
        this.f22825f = new ArrayList();
        this.f22827h = new p.p0(0, 1, null);
        this.f22828i = new z0.c(new r0[16], 0);
        this.f22829j = new ArrayList();
        this.f22830k = new ArrayList();
        this.f22831l = z0.b.e(null, 1, null);
        this.f22832m = new i2();
        this.f22833n = p.z0.b();
        this.f22834o = z0.b.e(null, 1, null);
        this.f22842w = rc.g0.a(d.Inactive);
        this.f22843x = new f1.q();
        oc.y yVarA = oc.u1.a((oc.q1) iVar.c(oc.q1.f15017k));
        yVarA.V(new l9.l() { // from class: x0.p3
            @Override // l9.l
            public final Object m(Object obj) {
                return t3.k0(t3.this, (Throwable) obj);
            }
        });
        this.f22844y = yVarA;
        this.f22845z = iVar.y(fVar).y(yVarA);
        this.B = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final r0 A0(final r0 r0Var, final p.p0 p0Var) {
        Set set;
        if (r0Var.p() || r0Var.k() || ((set = this.f22836q) != null && set.contains(r0Var))) {
            return null;
        }
        h1.d dVarN = h1.l.f11412e.n(E0(r0Var), P0(r0Var, p0Var));
        try {
            h1.l lVarL = dVarN.l();
            if (p0Var != null) {
                try {
                    if (p0Var.e()) {
                        r0Var.o(new l9.a() { // from class: x0.s3
                            @Override // l9.a
                            public final Object b() {
                                return t3.B0(p0Var, r0Var);
                            }
                        });
                    }
                } catch (Throwable th) {
                    dVarN.s(lVarL);
                    throw th;
                }
            }
            boolean zC = r0Var.C();
            dVarN.s(lVarL);
            d0(dVarN);
            if (zC) {
                return r0Var;
            }
            return null;
        } catch (Throwable th2) {
            d0(dVarN);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x003e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0040 A[LOOP:0: B:5:0x000b->B:15:0x0040, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[EDGE_INSN: B:19:0x0043->B:16:0x0043 BREAK  A[LOOP:0: B:5:0x000b->B:15:0x0040], SYNTHETIC] */
    public static final y8.n0 B0(p.p0 p0Var, r0 r0Var) {
        Object[] objArr = p0Var.f15256b;
        long[] jArr = p0Var.f15255a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            r0Var.u(objArr[(i10 << 3) + i12]);
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 != length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return y8.n0.f23721a;
    }

    private final void C0(Throwable th, r0 r0Var, boolean z10) throws Throwable {
        if (!((Boolean) F.get()).booleanValue() || (th instanceof l)) {
            synchronized (this.f22822c) {
                b bVar = this.f22840u;
                if (bVar != null) {
                    throw bVar.a();
                }
                this.f22840u = new b(false, th);
                y8.n0 n0Var = y8.n0.f23721a;
            }
            throw th;
        }
        synchronized (this.f22822c) {
            try {
                f1.x.a("Error was captured in composition while live edit was enabled.", th);
                this.f22829j.clear();
                this.f22828i.k();
                this.f22827h = new p.p0(0, 1, null);
                this.f22830k.clear();
                z0.b.c(this.f22831l);
                this.f22833n.k();
                this.f22840u = new b(z10, th);
                if (r0Var != null) {
                    I0(r0Var);
                }
                i0();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static /* synthetic */ void D0(t3 t3Var, Throwable th, r0 r0Var, boolean z10, int i10, Object obj) throws Throwable {
        if ((i10 & 2) != 0) {
            r0Var = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        t3Var.C0(th, r0Var, z10);
    }

    private final l9.l E0(final r0 r0Var) {
        return new l9.l() { // from class: x0.n3
            @Override // l9.l
            public final Object m(Object obj) {
                return t3.F0(r0Var, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 F0(r0 r0Var, Object obj) {
        r0Var.b(obj);
        return y8.n0.f23721a;
    }

    private final Object G0(l9.q qVar, c9.e eVar) {
        Object objG = oc.i.g(this.f22821b, new __Nested_f_r971(qVar, w1.a(eVar.getContext()), null), eVar);
        return objG == d9.b.f() ? objG : y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean H0() {
        boolean zQ0;
        z8.u.l();
        synchronized (this.f22822c) {
            if (this.f22827h.d()) {
                return q0();
            }
            List listV0 = v0();
            Set setA = z0.f.a(this.f22827h);
            this.f22827h = new p.p0(0, 1, null);
            try {
                int size = listV0.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((r0) listV0.get(i10)).m(setA);
                    if (((d) this.f22842w.getValue()).compareTo(d.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (this.f22822c) {
                    if (i0() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zQ0 = q0();
                }
                return zQ0;
            } catch (Throwable th) {
                synchronized (this.f22822c) {
                    this.f22827h.i(setA);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I0(r0 r0Var) {
        List arrayList = this.f22835p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f22835p = arrayList;
        }
        if (!arrayList.contains(r0Var)) {
            arrayList.add(r0Var);
        }
        L0(r0Var);
    }

    private final void J0(r0 r0Var) {
        p.l0 l0Var = this.A;
        if (l0Var != null) {
            Object[] objArr = l0Var.f15388a;
            int i10 = l0Var.f15389b;
            for (int i11 = 0; i11 < i10; i11++) {
                androidx.appcompat.app.g0.a(objArr[i11]);
                if (r0Var instanceof j1.r) {
                    throw null;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K0(oc.q1 q1Var) {
        synchronized (this.f22822c) {
            Throwable th = this.f22824e;
            if (th != null) {
                throw t3.<RuntimeException>sneakyThrow(th);
            }
            if (((d) this.f22842w.getValue()).compareTo(d.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (this.f22823d != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            this.f22823d = q1Var;
            i0();
        }
    }

    private final void L0(r0 r0Var) {
        if (this.f22825f.remove(r0Var)) {
            this.f22826g = null;
            O0(r0Var);
        }
    }

    private final void O0(r0 r0Var) {
        p.l0 l0Var = this.A;
        if (l0Var != null) {
            Object[] objArr = l0Var.f15388a;
            int i10 = l0Var.f15389b;
            for (int i11 = 0; i11 < i10; i11++) {
                androidx.appcompat.app.g0.a(objArr[i11]);
                if (r0Var instanceof j1.r) {
                    throw null;
                }
            }
        }
    }

    private final l9.l P0(final r0 r0Var, final p.p0 p0Var) {
        return new l9.l() { // from class: x0.q3
            @Override // l9.l
            public final Object m(Object obj) {
                return t3.Q0(r0Var, p0Var, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 Q0(r0 r0Var, p.p0 p0Var, Object obj) {
        r0Var.u(obj);
        if (p0Var != null) {
            p0Var.h(obj);
        }
        return y8.n0.f23721a;
    }

    private final void c0(r0 r0Var) {
        this.f22825f.add(r0Var);
        this.f22826g = null;
    }

    private final void d0(h1.d dVar) {
        try {
            if (dVar.C() instanceof h1.n.a) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            dVar.d();
        } catch (Throwable th) {
            dVar.d();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object e0(c9.e eVar) {
        oc.n nVar;
        if (r0()) {
            return y8.n0.f23721a;
        }
        oc.n nVar2 = new oc.n(d9.b.c(eVar), 1);
        nVar2.C();
        synchronized (this.f22822c) {
            if (r0()) {
                nVar = nVar2;
            } else {
                this.f22837r = nVar2;
                nVar = null;
            }
        }
        if (nVar != null) {
            y8.x.a aVar = y8.x.f23732q;
            nVar.o(y8.x.b(y8.n0.f23721a));
        }
        Object objV = nVar2.v();
        if (objV == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objV == d9.b.f() ? objV : y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 f0(t3 t3Var) {
        oc.m mVarI0;
        synchronized (t3Var.f22822c) {
            mVarI0 = t3Var.i0();
            if (((d) t3Var.f22842w.getValue()).compareTo(d.ShuttingDown) <= 0) {
                throw oc.h1.a("Recomposer shutdown; frame clock awaiter will never resume", t3Var.f22824e);
            }
        }
        if (mVarI0 != null) {
            y8.x.a aVar = y8.x.f23732q;
            mVarI0.o(y8.x.b(y8.n0.f23721a));
        }
        return y8.n0.f23721a;
    }

    private final void h0() {
        Iterator it = v0().iterator();
        while (it.hasNext()) {
            O0((r0) it.next());
        }
        this.f22825f.clear();
        this.f22826g = z8.u.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final oc.m i0() {
        d dVar;
        if (((d) this.f22842w.getValue()).compareTo(d.ShuttingDown) <= 0) {
            h0();
            this.f22827h = new p.p0(0, 1, null);
            this.f22828i.k();
            this.f22829j.clear();
            this.f22830k.clear();
            this.f22835p = null;
            oc.m mVar = this.f22837r;
            if (mVar != null) {
                oc.m.a.a(mVar, null, 1, null);
            }
            this.f22837r = null;
            this.f22840u = null;
            return null;
        }
        if (this.f22840u != null) {
            dVar = d.Inactive;
        } else if (this.f22823d == null) {
            this.f22827h = new p.p0(0, 1, null);
            this.f22828i.k();
            dVar = p0() ? d.InactivePendingWork : d.Inactive;
        } else {
            dVar = (this.f22828i.n() == 0 && !this.f22827h.e() && this.f22829j.isEmpty() && this.f22830k.isEmpty() && this.f22838s <= 0 && !p0() && !z0.b.j(this.f22831l)) ? d.Idle : d.PendingWork;
        }
        this.f22842w.setValue(dVar);
        if (dVar != d.PendingWork) {
            return null;
        }
        oc.m mVar2 = this.f22837r;
        this.f22837r = null;
        return mVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j0() {
        int i10;
        p.t0 t0VarF;
        synchronized (this.f22822c) {
            try {
                if (z0.b.j(this.f22831l)) {
                    p.t0 t0VarP = z0.b.p(this.f22831l);
                    z0.b.c(this.f22831l);
                    this.f22832m.b();
                    z0.b.c(this.f22834o);
                    p.l0 l0Var = new p.l0(t0VarP.e());
                    Object[] objArr = t0VarP.f15388a;
                    int i11 = t0VarP.f15389b;
                    for (int i12 = 0; i12 < i11; i12++) {
                        z1 z1Var = (z1) objArr[i12];
                        l0Var.n(y8.c0.a(z1Var, this.f22833n.e(z1Var)));
                    }
                    this.f22833n.k();
                    t0VarF = l0Var;
                } else {
                    t0VarF = p.u0.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object[] objArr2 = t0VarF.f15388a;
        int i13 = t0VarF.f15389b;
        for (i10 = 0; i10 < i13; i10++) {
            y8.v vVar = (y8.v) objArr2[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 k0(final t3 t3Var, final Throwable th) {
        oc.m mVar;
        oc.m mVar2;
        CancellationException cancellationExceptionA = oc.h1.a("Recomposer effect job completed", th);
        synchronized (t3Var.f22822c) {
            try {
                oc.q1 q1Var = t3Var.f22823d;
                mVar = null;
                if (q1Var != null) {
                    t3Var.f22842w.setValue(d.ShuttingDown);
                    if (t3Var.f22839t) {
                        mVar2 = t3Var.f22837r;
                        if (mVar2 != null) {
                        }
                        t3Var.f22837r = null;
                        q1Var.V(new l9.l() { // from class: x0.r3
                            @Override // l9.l
                            public final Object m(Object obj) {
                                return t3.l0(t3Var, th, (Throwable) obj);
                            }
                        });
                        mVar = mVar2;
                    } else {
                        q1Var.d(cancellationExceptionA);
                    }
                    mVar2 = null;
                    t3Var.f22837r = null;
                    q1Var.V(new l9.l() { // from class: x0.r3
                        @Override // l9.l
                        public final Object m(Object obj) {
                            return t3.l0(t3Var, th, (Throwable) obj);
                        }
                    });
                    mVar = mVar2;
                } else {
                    t3Var.f22824e = cancellationExceptionA;
                    t3Var.f22842w.setValue(d.ShutDown);
                    y8.n0 n0Var = y8.n0.f23721a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (mVar != null) {
            y8.x.a aVar = y8.x.f23732q;
            mVar.o(y8.x.b(y8.n0.f23721a));
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 l0(t3 t3Var, Throwable th, Throwable th2) {
        synchronized (t3Var.f22822c) {
            if (th == null) {
                th = null;
            } else if (th2 != null) {
                try {
                    if (th2 instanceof CancellationException) {
                        th2 = null;
                    }
                    if (th2 != null) {
                        y8.g.a(th, th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            t3Var.f22824e = th;
            t3Var.f22842w.setValue(d.ShutDown);
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o0() {
        boolean zP0;
        synchronized (this.f22822c) {
            zP0 = p0();
        }
        return zP0;
    }

    private final boolean p0() {
        return !this.f22841v && this.f22821b.n();
    }

    private final boolean q0() {
        return this.f22828i.n() != 0 || p0() || z0.b.j(this.f22831l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r0() {
        boolean z10;
        synchronized (this.f22822c) {
            z10 = this.f22827h.e() || this.f22828i.n() != 0 || p0();
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s0() {
        boolean z10;
        synchronized (this.f22822c) {
            z10 = this.f22839t;
        }
        if (!z10) {
            return true;
        }
        Iterator it = this.f22844y.q().iterator();
        while (it.hasNext()) {
            if (((oc.q1) it.next()).b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List u0() {
        List listV0;
        synchronized (this.f22822c) {
            listV0 = v0();
        }
        return listV0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List v0() {
        List list = this.f22826g;
        if (list != null) {
            return list;
        }
        List list2 = this.f22825f;
        List listL = list2.isEmpty() ? z8.u.l() : new ArrayList(list2);
        this.f22826g = listL;
        return listL;
    }

    private final void x0(r0 r0Var) {
        synchronized (this.f22822c) {
            List list = this.f22830k;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (m9.t.a(((z1) list.get(i10)).b(), r0Var)) {
                    y8.n0 n0Var = y8.n0.f23721a;
                    ArrayList arrayList = new ArrayList();
                    y0(arrayList, this, r0Var);
                    while (!arrayList.isEmpty()) {
                        z0(arrayList, null);
                        y0(arrayList, this, r0Var);
                    }
                    return;
                }
            }
        }
    }

    private static final void y0(List list, t3 t3Var, r0 r0Var) {
        list.clear();
        synchronized (t3Var.f22822c) {
            try {
                Iterator it = t3Var.f22830k.iterator();
                while (it.hasNext()) {
                    z1 z1Var = (z1) it.next();
                    if (m9.t.a(z1Var.b(), r0Var)) {
                        list.add(z1Var);
                        it.remove();
                    }
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List z0(List list, p.p0 p0Var) {
        ArrayList<y8.v> arrayList;
        HashMap<r0, List<z1>> map = new HashMap<>(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            z1 obj = (z1) list.get(i10);
            r0 r0VarB = obj.b();
            List<z1> listForOwner = map.get(r0VarB);
            if (listForOwner == null) {
                listForOwner = new ArrayList<>();
                map.put(r0VarB, listForOwner);
            }
            listForOwner.add(obj);
        }
        for (Map.Entry<r0, List<z1>> entry : map.entrySet()) {
            r0 r0Var = entry.getKey();
            List<z1> list2 = entry.getValue();
            if (r0Var.p()) {
                y.t("Check failed");
            }
            h1.d dVarN = h1.l.f11412e.n(E0(r0Var), P0(r0Var, p0Var));
            try {
                h1.l lVarL = dVarN.l();
                try {
                    synchronized (this.f22822c) {
                        try {
                            arrayList = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i11 = 0; i11 < size2; i11++) {
                                z1 z1Var = (z1) list2.get(i11);
                                p.o0 o0Var = this.f22831l;
                                z1Var.c();
                                Object objL = z0.b.l(o0Var, null);
                                z1 z1Var2 = (z1) objL;
                                if (z1Var2 != null) {
                                    this.f22832m.e(z1Var2);
                                }
                                arrayList.add(y8.c0.a(z1Var, objL));
                            }
                            if (m.f22721b) {
                                int size3 = arrayList.size();
                                for (int i12 = 0; i12 < size3; i12++) {
                                    y8.v vVar = (y8.v) arrayList.get(i12);
                                    if (vVar.d() == null) {
                                        i2 i2Var = this.f22832m;
                                        ((z1) vVar.c()).c();
                                        if (i2Var.c(null)) {
                                            ArrayList arrayList3 = new ArrayList(z8.u.w(arrayList, 10));
                                            for (y8.v vVar2 : arrayList) {
                                                if (vVar2.d() == null) {
                                                    i2 i2Var2 = this.f22832m;
                                                    ((z1) vVar2.c()).c();
                                                    i2Var2.d(null);
                                                }
                                                arrayList3.add(vVar2);
                                            }
                                            arrayList = arrayList3;
                                            break;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    int size4 = arrayList.size();
                    for (int i13 = 0; i13 < size4; i13++) {
                        if (((y8.v) arrayList.get(i13)).d() != null) {
                            int size5 = arrayList.size();
                            for (int i14 = 0; i14 < size5; i14++) {
                                if (((y8.v) arrayList.get(i14)).d() == null) {
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i15 = 0; i15 < size6; i15++) {
                                        y8.v vVar3 = (y8.v) arrayList.get(i15);
                                        z1 z1Var3 = vVar3.d() == null ? (z1) vVar3.c() : null;
                                        if (z1Var3 != null) {
                                            arrayList4.add(z1Var3);
                                        }
                                    }
                                    synchronized (this.f22822c) {
                                        z8.u.B(this.f22830k, arrayList4);
                                        y8.n0 n0Var = y8.n0.f23721a;
                                    }
                                    ArrayList arrayList5 = new ArrayList(arrayList.size());
                                    int size7 = arrayList.size();
                                    for (int i16 = 0; i16 < size7; i16++) {
                                        Object obj2 = arrayList.get(i16);
                                        if (((y8.v) obj2).d() != null) {
                                            arrayList5.add(obj2);
                                        }
                                    }
                                    arrayList = arrayList5;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    r0Var.r(arrayList);
                    y8.n0 n0Var2 = y8.n0.f23721a;
                    dVarN.s(lVarL);
                    d0(dVarN);
                } catch (Throwable th2) {
                    dVarN.s(lVarL);
                    throw th2;
                }
            } catch (Throwable th3) {
                d0(dVarN);
                throw th3;
            }
        }
        return z8.u.J0(map.keySet());
    }

    public final void M0() {
        oc.m mVarI0;
        synchronized (this.f22822c) {
            if (this.f22841v) {
                this.f22841v = false;
                mVarI0 = i0();
            } else {
                mVarI0 = null;
            }
        }
        if (mVarI0 != null) {
            y8.x.a aVar = y8.x.f23732q;
            mVarI0.o(y8.x.b(y8.n0.f23721a));
        }
    }

    public final Object N0(c9.e eVar) {
        Object objG0 = G0(new g(null), eVar);
        return objG0 == d9.b.f() ? objG0 : y8.n0.f23721a;
    }

    @Override // x0.a0
    public void a(r0 r0Var, l9.p pVar) {
        Throwable th;
        boolean z10;
        Throwable th2;
        boolean zP = r0Var.p();
        synchronized (this.f22822c) {
            try {
                d dVar = (d) this.f22842w.getValue();
                d dVar2 = d.ShuttingDown;
                if (dVar.compareTo(dVar2) > 0) {
                    try {
                        boolean zContains = v0().contains(r0Var);
                        z10 = !zContains;
                        if (!zContains) {
                            J0(r0Var);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                } else {
                    z10 = true;
                }
                try {
                    h1.l.a aVar = h1.l.f11412e;
                    h1.d dVarN = aVar.n(E0(r0Var), P0(r0Var, null));
                    try {
                        h1.l lVarL = dVarN.l();
                        try {
                            r0Var.h(pVar);
                            y8.n0 n0Var = y8.n0.f23721a;
                            dVarN.s(lVarL);
                            d0(dVarN);
                            synchronized (this.f22822c) {
                                try {
                                    if (((d) this.f22842w.getValue()).compareTo(dVar2) > 0) {
                                        try {
                                            if (!v0().contains(r0Var)) {
                                                c0(r0Var);
                                            }
                                        } catch (Throwable th4) {
                                            th2 = th4;
                                            throw th2;
                                        }
                                    } else {
                                        O0(r0Var);
                                    }
                                    if (!zP) {
                                        aVar.f();
                                    }
                                    try {
                                        x0(r0Var);
                                        try {
                                            r0Var.n();
                                            r0Var.e();
                                            if (zP) {
                                                return;
                                            }
                                            aVar.f();
                                        } catch (Throwable th5) {
                                            D0(this, th5, null, false, 6, null);
                                        }
                                    } catch (Throwable th6) {
                                        C0(th6, r0Var, true);
                                    }
                                } catch (Throwable th7) {
                                    th2 = th7;
                                }
                            }
                        } catch (Throwable th8) {
                            try {
                                dVarN.s(lVarL);
                                throw th8;
                            } catch (Throwable th9) {
                                th = th9;
                                Throwable th10 = th;
                                try {
                                    d0(dVarN);
                                    throw th10;
                                } catch (Throwable th11) {
                                    th = th11;
                                    Throwable th12 = th;
                                    if (z10) {
                                        synchronized (this.f22822c) {
                                            O0(r0Var);
                                            y8.n0 n0Var2 = y8.n0.f23721a;
                                        }
                                    }
                                    C0(th12, r0Var, true);
                                }
                            }
                        }
                    } catch (Throwable th13) {
                        th = th13;
                    }
                } catch (Throwable th14) {
                    th = th14;
                }
            } catch (Throwable th15) {
                th = th15;
            }
        }
    }

    @Override // x0.a0
    public p.a1 b(r0 r0Var, h4 h4Var, l9.p pVar) {
        try {
            h4 h4VarJ = r0Var.j(h4Var);
            try {
                a(r0Var, pVar);
                p.a1 a1VarA = (p.p0) this.f22843x.a();
                if (a1VarA == null) {
                    a1VarA = p.b1.a();
                }
                r0Var.j(h4VarJ);
                this.f22843x.b(null);
                return a1VarA;
            } catch (Throwable th) {
                r0Var.j(h4VarJ);
                throw th;
            }
        } catch (Throwable th2) {
            this.f22843x.b(null);
            throw th2;
        }
    }

    @Override // x0.a0
    public boolean d() {
        return ((Boolean) F.get()).booleanValue();
    }

    @Override // x0.a0
    public boolean e() {
        return false;
    }

    @Override // x0.a0
    public boolean f() {
        return y.B();
    }

    @Override // x0.a0
    public long g() {
        return 1000;
    }

    public final void g0() {
        synchronized (this.f22822c) {
            try {
                if (((d) this.f22842w.getValue()).compareTo(d.Idle) >= 0) {
                    this.f22842w.setValue(d.ShuttingDown);
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
        oc.q1.a.a(this.f22844y, null, 1, null);
    }

    @Override // x0.a0
    public z h() {
        return null;
    }

    @Override // x0.a0
    public c9.i j() {
        return this.f22845z;
    }

    @Override // x0.a0
    public void l(z1 z1Var) {
        oc.m mVarI0;
        synchronized (this.f22822c) {
            this.f22830k.add(z1Var);
            mVarI0 = i0();
        }
        if (mVarI0 != null) {
            y8.x.a aVar = y8.x.f23732q;
            mVarI0.o(y8.x.b(y8.n0.f23721a));
        }
    }

    @Override // x0.a0
    public void m(r0 r0Var) {
        oc.m mVarI0;
        synchronized (this.f22822c) {
            if (this.f22828i.l(r0Var)) {
                mVarI0 = null;
            } else {
                this.f22828i.b(r0Var);
                mVarI0 = i0();
            }
        }
        if (mVarI0 != null) {
            y8.x.a aVar = y8.x.f23732q;
            mVarI0.o(y8.x.b(y8.n0.f23721a));
        }
    }

    public final long m0() {
        return this.f22820a;
    }

    @Override // x0.a0
    public y1 n(z1 z1Var) {
        y1 y1Var;
        synchronized (this.f22822c) {
            y1Var = (y1) this.f22833n.u(z1Var);
        }
        return y1Var;
    }

    public final rc.e0 n0() {
        return this.f22842w;
    }

    @Override // x0.a0
    public p.a1 o(r0 r0Var, h4 h4Var, p.a1 a1Var) {
        try {
            H0();
            r0Var.m(z0.f.a(a1Var));
            h4 h4VarJ = r0Var.j(h4Var);
            try {
                r0 r0VarA0 = A0(r0Var, null);
                if (r0VarA0 != null) {
                    x0(r0Var);
                    r0VarA0.n();
                    r0VarA0.e();
                }
                p.a1 a1VarA = (p.p0) this.f22843x.a();
                if (a1VarA == null) {
                    a1VarA = p.b1.a();
                }
                r0Var.j(h4VarJ);
                this.f22843x.b(null);
                return a1VarA;
            } catch (Throwable th) {
                r0Var.j(h4VarJ);
                throw th;
            }
        } catch (Throwable th2) {
            this.f22843x.b(null);
            throw th2;
        }
    }

    @Override // x0.a0
    public void p(Set set) {
    }

    @Override // x0.a0
    public void r(k3 k3Var) {
        p.p0 p0VarB = (p.p0) this.f22843x.a();
        if (p0VarB == null) {
            p0VarB = p.b1.b();
            this.f22843x.b(p0VarB);
        }
        p0VarB.h(k3Var);
    }

    @Override // x0.a0
    public void s(r0 r0Var) {
        synchronized (this.f22822c) {
            try {
                Set linkedHashSet = this.f22836q;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f22836q = linkedHashSet;
                }
                linkedHashSet.add(r0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object t0(c9.e eVar) {
        Object objM = rc.f.m(n0(), new e(null), eVar);
        return objM == d9.b.f() ? objM : y8.n0.f23721a;
    }

    @Override // x0.a0
    public void v(r0 r0Var) {
        synchronized (this.f22822c) {
            L0(r0Var);
            this.f22828i.r(r0Var);
            this.f22829j.remove(r0Var);
            y8.n0 n0Var = y8.n0.f23721a;
        }
    }

    public final void w0() {
        synchronized (this.f22822c) {
            this.f22841v = true;
            y8.n0 n0Var = y8.n0.f23721a;
        }
    }
}
