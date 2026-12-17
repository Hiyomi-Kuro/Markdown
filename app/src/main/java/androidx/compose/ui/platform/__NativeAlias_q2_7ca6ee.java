package androidx.compose.ui.platform;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_q2_7ca6ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final __NativeAlias_q2_7ca6ee a = new __NativeAlias_q2_7ca6ee();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int d = 8;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ qc.d w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(qc.d dVar, c9.e eVar) {
            super(2, eVar);
            this.w = dVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return D((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new a(this.w, eVar);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0037 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0040 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:17:0x0038, B:19:0x0040, B:14:0x002b, B:20:0x0054, B:13:0x0026), top: B:27:0x0007 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0035 -> B:17:0x0038). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object result) {
            Object suspended = d9.b.f();
            int label = this.v;
            if (label == 0) {
                y8.y.b(result);
            } else if (label != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            qc.s channel;
            qc.f iterator;
            boolean resumed = label == 1;
            Object nextResult = result;
            if (resumed) {
                channel = (qc.s) this.t;
                iterator = (qc.f) this.u;
            } else {
                channel = this.w;
                iterator = null;
            }

            try {
                if (!resumed) {
                    iterator = channel.iterator();
                } else {
                    y8.y.b(nextResult);
                }
                for (;;) {
                    if (!resumed) {
                        this.t = channel;
                        this.u = iterator;
                        this.v = 1;
                        nextResult = iterator.b(this);
                        if (nextResult == suspended) {
                            return suspended;
                        }
                    }
                    resumed = false;
                    if (!((Boolean) nextResult).booleanValue()) {
                        break;
                    }
                    y8.n0 consumed = (y8.n0) iterator.next();
                    __NativeAlias_q2_7ca6ee.a().set(false);
                    h1.l.f11412e.m();
                }
            } catch (Throwable failure) {
                qc.k.a(channel, failure);
                throw failure;
            }

            qc.k.a(channel, null);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ qc.d q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(qc.d dVar) {
            super(1);
            this.q = dVar;
        }

        public final void a(Object obj) {
            if (__NativeAlias_q2_7ca6ee.a().compareAndSet(false, true)) {
                this.q.n(y8.n0.f23721a);
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a(obj);
            return y8.n0.f23721a;
        }
    }

    private __NativeAlias_q2_7ca6ee() {
    }

    public static final AtomicBoolean a() {
        return c;
    }

    public final void b() {
        if (b.compareAndSet(false, true)) {
            qc.d dVarB = qc.g.b(1, null, null, 6, null);
            oc.k.d(oc.k0.a(v0.B.b()), null, null, new a(dVarB, null), 3, null);
            h1.l.f11412e.j(new b(dVarB));
        }
    }
}
