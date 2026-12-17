package androidx.compose.ui.platform;
import z3.f;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends oc.f0 {
    public static final c B = new c(null);
    public static final int C = 8;
    private static final y8.o D = y8.p.a(a.f3149q);
    private static final ThreadLocal E = new b();
    private final x0.u1 A;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Choreographer f3140r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Handler f3141s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Object f3142t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final z8.m f3143u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f3144v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f3145w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f3146x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f3147y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final d f3148z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f3149q = new a();

        /* JADX INFO: renamed from: androidx.compose.ui.platform.v0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0042a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f3150t;

            C0042a(c9.e eVar) {
                super(2, eVar);
            }


            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(oc.j0 j0Var, c9.e eVar) {
                return ((C0042a) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override
            public Object u(Object obj, Object obj2) {
                return u((oc.j0) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new C0042a(eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                d9.b.f();
                if (this.f3150t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                return Choreographer.getInstance();
            }
        }

        a() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c9.i b() {
            v0 v0Var = new v0(w0.b() ? Choreographer.getInstance() : (Choreographer) oc.i.e(oc.x0.c(), new C0042a(null)), f.a(Looper.getMainLooper()), null);
            return v0Var.y(v0Var.n0());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ThreadLocal {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c9.i initialValue() {
            Choreographer choreographer = Choreographer.getInstance();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                throw new IllegalStateException("no Looper on this thread");
            }
            v0 v0Var = new v0(choreographer, f.a(looperMyLooper), null);
            return v0Var.y(v0Var.n0());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c {
        public /* synthetic */ c(m9.k kVar) {
            this();
        }

        public final c9.i a() {
            if (w0.b()) {
                return b();
            }
            c9.i iVar = (c9.i) v0.E.get();
            if (iVar != null) {
                return iVar;
            }
            throw new IllegalStateException("no AndroidUiDispatcher for this thread");
        }

        public final c9.i b() {
            return (c9.i) v0.D.getValue();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d implements Choreographer.FrameCallback, Runnable {
        final /* synthetic */ v0 p;

        d(v0 v0Var) {
            this.p = v0Var;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            this.p.f3141s.removeCallbacks(this);
            this.p.q0();
            this.p.p0(j10);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.p.q0();
            Object obj = this.p.f3142t;
            v0 v0Var = this.p;
            synchronized (obj) {
                try {
                    if (v0Var.f3144v.isEmpty()) {
                        v0Var.m0().removeFrameCallback(this);
                        v0Var.f3147y = false;
                    }
                    y8.n0 n0Var = y8.n0.f23721a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public /* synthetic */ v0(Choreographer choreographer, Handler handler, m9.k kVar) {
        this(choreographer, handler);
    }

    private final Runnable o0() {
        Runnable runnable;
        synchronized (this.f3142t) {
            runnable = (Runnable) this.f3143u.y();
        }
        return runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p0(long j10) {
        synchronized (this.f3142t) {
            if (this.f3147y) {
                this.f3147y = false;
                List list = this.f3144v;
                this.f3144v = this.f3145w;
                this.f3145w = list;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((Choreographer.FrameCallback) list.get(i10)).doFrame(j10);
                }
                list.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0() {
        boolean z10;
        do {
            Runnable runnableO0 = o0();
            while (runnableO0 != null) {
                runnableO0.run();
                runnableO0 = o0();
            }
            synchronized (this.f3142t) {
                if (this.f3143u.isEmpty()) {
                    z10 = false;
                    this.f3146x = false;
                } else {
                    z10 = true;
                }
            }
        } while (z10);
    }

    @Override // oc.f0
    public void a0(c9.i iVar, Runnable runnable) {
        synchronized (this.f3142t) {
            try {
                this.f3143u.addLast(runnable);
                if (!this.f3146x) {
                    this.f3146x = true;
                    this.f3141s.post(this.f3148z);
                    if (!this.f3147y) {
                        this.f3147y = true;
                        this.f3140r.postFrameCallback(this.f3148z);
                    }
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Choreographer m0() {
        return this.f3140r;
    }

    public final x0.u1 n0() {
        return this.A;
    }

    public final void r0(Choreographer.FrameCallback frameCallback) {
        synchronized (this.f3142t) {
            try {
                this.f3144v.add(frameCallback);
                if (!this.f3147y) {
                    this.f3147y = true;
                    this.f3140r.postFrameCallback(this.f3148z);
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s0(Choreographer.FrameCallback frameCallback) {
        synchronized (this.f3142t) {
            this.f3144v.remove(frameCallback);
        }
    }

    private v0(Choreographer choreographer, Handler handler) {
        this.f3140r = choreographer;
        this.f3141s = handler;
        this.f3142t = new Object();
        this.f3143u = new z8.m();
        this.f3144v = new ArrayList();
        this.f3145w = new ArrayList();
        this.f3148z = new d(this);
        this.A = new __NativeAlias_x0_7ca6ee(choreographer, this);
    }
}
