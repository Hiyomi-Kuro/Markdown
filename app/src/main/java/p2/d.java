package p2;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.View;
import java.util.function.Consumer;
import kotlin.jvm.internal.IntCompanionObject;
import l9.p;
import m9.v;
import oc.d2;
import oc.j0;
import oc.k0;
import q2.r;
import q2.w;
import r1.p3;
import x0.w1;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f15799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f3.r f15800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f15801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final View f15802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j0 f15803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f15804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15805g;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15806t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Runnable f15808v;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final d f15807u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(d dVar, Runnable runnable, c9.e eVar) {
            super(2, eVar);
            this.f15807u = dVar;
            this.f15808v = runnable;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, c9.e eVar) {
            return ((b) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new b(this.f15807u, this.f15808v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f15806t;
            if (i10 == 0) {
                y.b(obj);
                h hVar = this.f15807u.f15804f;
                this.f15806t = 1;
                if (hVar.g(0.0f, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
            }
            this.f15807u.f15801c.b();
            this.f15808v.run();
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15809t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ ScrollCaptureSession f15811v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Rect f15812w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Consumer f15813x;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final d f15810u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(d dVar, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, c9.e eVar) {
            super(2, eVar);
            this.f15810u = dVar;
            this.f15811v = scrollCaptureSession;
            this.f15812w = rect;
            this.f15813x = consumer;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, c9.e eVar) {
            return ((c) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new c(this.f15810u, this.f15811v, this.f15812w, this.f15813x, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f15809t;
            if (i10 == 0) {
                y.b(obj);
                d dVar = this.f15810u;
                ScrollCaptureSession scrollCaptureSession = this.f15811v;
                f3.r rVarD = p3.d(this.f15812w);
                this.f15809t = 1;
                obj = dVar.e(scrollCaptureSession, rVarD, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
            }
            this.f15813x.accept(p3.a((f3.r) obj));
            return n0.f23721a;
        }
    }

    /* JADX INFO: renamed from: p2.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0300d extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f15814s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f15815t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15816u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f15817v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f15818w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f15820y;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final d f15819x;

        C0300d(d dVar, c9.e eVar) {
            super(eVar);
            this.f15819x = dVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f15818w = obj;
            this.f15820y |= IntCompanionObject.MIN_VALUE;
            return this.f15819x.e(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f15821q = new e();

        e() {
            super(1);
        }

        public final void a(long j10) {
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a(((Number) obj).longValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends e9.m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f15822t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15823u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ float f15824v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final d f15825w;

        f(d dVar, c9.e eVar) {
            super(2, eVar);
            this.f15825w = dVar;
        }

        public final Object D(float f10, c9.e eVar) {
            return ((f) a(Float.valueOf(f10), eVar)).z(n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            f fVar = new f(this.f15825w, eVar);
            fVar.f15824v = ((Number) obj).floatValue();
            return fVar;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D(((Number) obj).floatValue(), (c9.e) obj2);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            boolean z10;
            Object objF = d9.b.f();
            int i10 = this.f15823u;
            if (i10 == 0) {
                y.b(obj);
                float f10 = this.f15824v;
                p pVarC = n.c(this.f15825w.f15799a);
                if (pVarC == null) {
                    g2.a.c("Required value was null.");
                    throw new y8.k();
                }
                boolean zB = ((q2.h) this.f15825w.f15799a.y().r(w.f16720a.M())).b();
                if (zB) {
                    f10 = -f10;
                }
                q1.e eVarD = q1.e.d(q1.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)));
                this.f15822t = zB;
                this.f15823u = 1;
                obj = pVarC.u(eVarD, this);
                if (obj == objF) {
                    return objF;
                }
                z10 = zB;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = this.f15822t;
                y.b(obj);
            }
            long jT = ((q1.e) obj).t();
            return e9.b.b(z10 ? -Float.intBitsToFloat((int) (jT & 4294967295L)) : Float.intBitsToFloat((int) (jT & 4294967295L)));
        }
    }

    public d(r rVar, f3.r rVar2, j0 j0Var, a aVar, View view) {
        this.f15799a = rVar;
        this.f15800b = rVar2;
        this.f15801c = aVar;
        this.f15802d = view;
        this.f15803e = k0.i(j0Var, g.f15828p);
        this.f15804f = new h(rVar2.e(), new f(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object e(ScrollCaptureSession scrollCaptureSession, f3.r rVar, c9.e eVar) {
        C0300d c0300d;
        if (eVar instanceof C0300d) {
            c0300d = (C0300d) eVar;
            int labelBits = c0300d.f15820y;
            if ((labelBits & IntCompanionObject.MIN_VALUE) != 0) {
                c0300d.f15820y = labelBits - IntCompanionObject.MIN_VALUE;
            } else {
                c0300d = new C0300d(this, eVar);
            }
        } else {
            c0300d = new C0300d(this, eVar);
        }
        Object result = c0300d.f15818w;
        Object suspended = d9.b.f();
        int label = c0300d.f15820y;
        int i10;
        int i11;
        if (label == 0) {
            y.b(result);
            i10 = rVar.h();
            i11 = rVar.d();
            c0300d.f15814s = scrollCaptureSession;
            c0300d.f15815t = rVar;
            c0300d.f15816u = i10;
            c0300d.f15817v = i11;
            c0300d.f15820y = 1;
            if (this.f15804f.f(i10, i11, c0300d) == suspended) {
                return suspended;
            }
        } else if (label == 1) {
            i11 = c0300d.f15817v;
            i10 = c0300d.f15816u;
            rVar = (f3.r) c0300d.f15815t;
            scrollCaptureSession = p2.a.a(c0300d.f15814s);
            y.b(result);
        } else if (label == 2) {
            i11 = c0300d.f15817v;
            i10 = c0300d.f15816u;
            rVar = (f3.r) c0300d.f15815t;
            scrollCaptureSession = p2.a.a(c0300d.f15814s);
            y.b(result);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (label != 2) {
            c0300d.f15814s = scrollCaptureSession;
            c0300d.f15815t = rVar;
            c0300d.f15816u = i10;
            c0300d.f15817v = i11;
            c0300d.f15820y = 2;
            if (w1.c(e.f15821q, c0300d) == suspended) {
                return suspended;
            }
        }
        int iC = this.f15804f.c(i10);
        int iC2 = this.f15804f.c(i11);
        f3.r rVarC = f3.r.c(rVar, 0, iC, 0, iC2, 5, null);
        if (iC == iC2) {
            return f3.r.f10009e.a();
        }
        Canvas canvas = scrollCaptureSession.getSurface().lockHardwareCanvas();
        try {
            canvas.save();
            canvas.translate(-rVarC.f(), -rVarC.h());
            canvas.translate(-this.f15800b.f(), -this.f15800b.h());
            this.f15802d.getRootView().draw(canvas);
            return rVarC.l(0, o9.a.b(this.f15804f.b()));
        } finally {
            scrollCaptureSession.getSurface().unlockCanvasAndPost(canvas);
        }
    }

    public void onScrollCaptureEnd(Runnable runnable) {
        oc.k.d(this.f15803e, d2.f14960q, null, new b(this, runnable, null), 2, null);
    }

    public void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        p2.f.c(this.f15803e, cancellationSignal, new c(this, scrollCaptureSession, rect, consumer, null));
    }

    public void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(p3.a(this.f15800b));
    }

    public void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f15804f.d();
        this.f15805g = 0;
        this.f15801c.a();
        runnable.run();
    }
}
