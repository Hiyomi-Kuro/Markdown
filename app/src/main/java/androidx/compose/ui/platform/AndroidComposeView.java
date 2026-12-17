package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.draganddrop.AndroidDragAndDropManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import y2.a1;
import y2.p0;
import y2.y0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.jvm.internal.IntCompanionObject;
import x0.n5;
import static p.n.c;
import p.l0;
import p.f0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView extends ViewGroup implements j2.__NativeAlias_t1_bf2635, j2.c2, p1.s, a5, d2.i, androidx.lifecycle.f, j2.__NativeAlias_q1_bf2635 {

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final a f2645e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final int f2646f1 = 8;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private static Class f2647g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private static Method f2648h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static Method f2649i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private static final l0 f2650j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private static Runnable f2651k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private static Method f2652l1;
    private final AndroidDragAndDropManager A;
    private final ViewTreeObserver.OnGlobalLayoutListener A0;
    private final d3 B;
    private final ViewTreeObserver.OnScrollChangedListener B0;
    private boolean C;
    private final ViewTreeObserver.OnTouchModeChangeListener C0;
    private final k1.n D;
    private final a1 D0;
    private final k1.n E;
    private final y0 E0;
    private final r1.h1 F;
    private final AtomicReference F0;
    private final t4 G;
    private final k4 G0;
    private final androidx.compose.ui.layout.f H;
    private final x2.g H0;
    private final j2.n0 I;
    private final x0.g2 I0;
    private final f0 J;
    private int J0;
    private final r2.b K;
    private final x0.g2 K0;
    private final j2.c2 L;
    private final y1.a L0;
    private final q2.u M;
    private final z1.c M0;
    private final androidx.compose.ui.platform.x N;
    private final i2.f N0;
    private m1.b O;
    private final m4 O0;
    private final androidx.compose.ui.platform.j P;
    private MotionEvent P0;
    private final r1.w2 Q;
    private long Q0;
    private final l1.y0 R;
    private final b5 R0;
    private final List S;
    private final l0 S0;
    private List T;
    private float T0;
    private boolean U;
    private float U0;
    private boolean V;
    private final s V0;
    private final d2.j W;
    private final Runnable W0;
    private boolean X0;
    private final l9.a Y0;
    private final s1 Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final d2.h0 f2653a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private boolean f2654a1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private l9.l f2655b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final p2.l f2656b1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final l1.d f2657c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private View f2658c1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final l1.g f2659d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final d2.a0 f2660d1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f2661e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final androidx.compose.ui.platform.l f2662f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final androidx.compose.ui.platform.k f2663g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final j2.v1 f2664h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f2665i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private d1 f2666j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private __NativeAlias_j2_7ca6ee f2667k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private f3.b f2668l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f2669m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final j2.__NativeAlias_z0_bf2635 f2670n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private long f2671o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f2672p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final int[] f2673p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2674q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final float[] f2675q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final j2.p0 f2676r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final float[] f2677r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final x0.g2 f2678s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final float[] f2679s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f2680t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private long f2681t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f2682u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f2683u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final q2.c f2684v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private long f2685v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final EmptySemanticsElement f2686w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f2687w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final bringIntoViewNode$1 f2688x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final x0.g2 f2689x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p1.k f2690y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final n5 f2691y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private c9.i f2692z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private l9.l f2693z0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(AndroidComposeView androidComposeView) {
            if (Build.VERSION.SDK_INT > 28) {
                if (AndroidComposeView.f2651k1 == null) {
                    Runnable runnable = new Runnable() { // from class: androidx.compose.ui.platform.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            AndroidComposeView.a.f();
                        }
                    };
                    AndroidComposeView.f2651k1 = runnable;
                    StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                    try {
                        try {
                            if (AndroidComposeView.f2647g1 == null) {
                                AndroidComposeView.f2647g1 = Class.forName("android.os.SystemProperties");
                            }
                            if (AndroidComposeView.f2649i1 == null) {
                                StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                                Class cls = AndroidComposeView.f2647g1;
                                AndroidComposeView.f2649i1 = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                            }
                            Method method = AndroidComposeView.f2649i1;
                            if (method != null) {
                                method.invoke(null, runnable);
                            }
                        } catch (Throwable th) {
                            StrictMode.setVmPolicy(vmPolicy);
                            throw th;
                        }
                    } catch (Throwable unused) {
                        y8.n0 n0Var = y8.n0.f23721a;
                    }
                    StrictMode.setVmPolicy(vmPolicy);
                }
                synchronized (AndroidComposeView.f2650j1) {
                    AndroidComposeView.f2650j1.n(androidComposeView);
                    y8.n0 n0Var2 = y8.n0.f23721a;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f() {
            synchronized (AndroidComposeView.f2650j1) {
                try {
                    int i10 = 0;
                    if (Build.VERSION.SDK_INT < 30) {
                        l0 l0Var = AndroidComposeView.f2650j1;
                        Object[] objArr = l0Var.f15388a;
                        int i11 = l0Var.f15389b;
                        while (i10 < i11) {
                            AndroidComposeView androidComposeView = (AndroidComposeView) objArr[i10];
                            boolean showLayoutBounds = androidComposeView.getShowLayoutBounds();
                            androidComposeView.setShowLayoutBounds(AndroidComposeView.f2645e1.h());
                            if (showLayoutBounds != androidComposeView.getShowLayoutBounds()) {
                                androidComposeView.y0();
                            }
                            i10++;
                        }
                    } else {
                        l0 l0Var2 = AndroidComposeView.f2650j1;
                        Object[] objArr2 = l0Var2.f15388a;
                        int i12 = l0Var2.f15389b;
                        while (i10 < i12) {
                            ((AndroidComposeView) objArr2[i10]).y0();
                            i10++;
                        }
                    }
                    y8.n0 n0Var = y8.n0.f23721a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean h() {
            try {
                if (AndroidComposeView.f2647g1 == null) {
                    AndroidComposeView.f2647g1 = Class.forName("android.os.SystemProperties");
                }
                if (AndroidComposeView.f2648h1 == null) {
                    Class cls = AndroidComposeView.f2647g1;
                    AndroidComposeView.f2648h1 = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                }
                Method method = AndroidComposeView.f2648h1;
                Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
                return m9.t.a(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
            } catch (Exception unused) {
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void i(AndroidComposeView androidComposeView) {
            if (Build.VERSION.SDK_INT > 28) {
                synchronized (AndroidComposeView.f2650j1) {
                    AndroidComposeView.f2650j1.z(androidComposeView);
                    y8.n0 n0Var = y8.n0.f23721a;
                }
            }
        }

        public final void g(ViewTreeObserver viewTreeObserver) {
            try {
                if (AndroidComposeView.f2652l1 == null) {
                    Method declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    AndroidComposeView.f2652l1 = declaredMethod;
                }
                Method method = AndroidComposeView.f2652l1;
                if (method != null) {
                    method.invoke(viewTreeObserver, null);
                }
            } catch (Exception unused) {
            }
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.lifecycle.p f2694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z5.i f2695b;

        public b(androidx.lifecycle.p pVar, z5.i iVar) {
            this.f2694a = pVar;
            this.f2695b = iVar;
        }

        public final androidx.lifecycle.p a() {
            return this.f2694a;
        }

        public final z5.i b() {
            return this.f2695b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class bringIntoViewNode$1 extends j2.b1 {
        final AndroidComposeView b;

        bringIntoViewNode$1(AndroidComposeView owner) {
            this.b = owner;
        }

        @Override
        public boolean equals(Object other) {
            return other == this;
        }

        @Override
        public int hashCode() {
            return this.b.hashCode();
        }

        public __NativeAlias_r1_7ca6ee j() {
            return new __NativeAlias_r1_7ca6ee(this.b);
        }

        @Override
        public k1.n.c g() {
            return j();
        }

        public void k(__NativeAlias_r1_7ca6ee node) {
            node.e2(this.b);
        }

        @Override
        public void i(k1.n.c node) {
            k((__NativeAlias_r1_7ca6ee) node);
        }
    }

    static final class c extends m9.v implements l9.l {
        final AndroidComposeView q;

        c(AndroidComposeView owner) {
            super(1);

            this.q = owner;
        }

        public final Boolean a(int i10) {
            boolean zRequestFocusFromTouch;
            z1.a.C0414a c0414a = z1.a.f24268b;
            if (z1.a.f(i10, c0414a.b())) {
                zRequestFocusFromTouch = this.q.isInTouchMode();
            } else if (z1.a.f(i10, c0414a.a())) {
                zRequestFocusFromTouch = this.q.isInTouchMode() ? this.q.requestFocusFromTouch() : true;
            } else {
                zRequestFocusFromTouch = false;
            }
            return Boolean.valueOf(zRequestFocusFromTouch);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return a(((z1.a) obj).i());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f2698q = new d();

        d() {
            super(1);
        }

        public final void a(Configuration configuration) {
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Configuration) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* synthetic */ class e extends m9.q implements l9.a {
        e(Object obj) {
            super(0, obj, q0.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final m2.d b() {
            return q0.g((View) this.f14404q);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends m9.v implements l9.a {
        final AndroidComposeView q;


        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ MotionEvent f2700r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(AndroidComposeView owner, MotionEvent motionEvent) {
            super(0);
            this.q = owner;
            this.f2700r = motionEvent;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            return Boolean.valueOf(AndroidComposeView.P(this.q, this.f2700r));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends m9.v implements l9.a {
        final AndroidComposeView q;


        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ KeyEvent f2702r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(AndroidComposeView owner, KeyEvent keyEvent) {
            super(0);
            this.q = owner;
            this.f2702r = keyEvent;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            return Boolean.valueOf(AndroidComposeView.Q(this.q, this.f2702r));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* synthetic */ class h extends m9.q implements l9.q {
        h(Object obj) {
            super(3, obj, AndroidComposeView.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            androidx.appcompat.app.g0.a(obj);
            return y(null, ((q1.k) obj2).m(), (l9.l) obj3);
        }

        public final Boolean y(n1.g gVar, long j10, l9.l lVar) {
            return Boolean.valueOf(((AndroidComposeView) this.f14404q).V0(gVar, j10, lVar));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class i extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ m9.o0 f2703q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(m9.o0 o0Var) {
            super(1);
            this.f2703q = o0Var;
        }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(androidx.compose.ui.focus.q qVar) {
            this.f2703q.f14422p = qVar;
            return Boolean.TRUE;
        }

        @Override
        public Object m(Object obj) {
            return m((androidx.compose.ui.focus.q) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class j extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final j f2704q = new j();

        j() {
            super(1);
        }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(androidx.compose.ui.focus.q qVar) {
            return Boolean.TRUE;
        }

        @Override
        public Object m(Object obj) {
            return m((androidx.compose.ui.focus.q) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class k extends m9.v implements l9.a {
        final AndroidComposeView q;


        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ MotionEvent f2706r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(AndroidComposeView owner, MotionEvent motionEvent) {
            super(0);
            this.q = owner;
            this.f2706r = motionEvent;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            return Boolean.valueOf(AndroidComposeView.P(this.q, this.f2706r));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class l extends m9.v implements l9.l {
        final AndroidComposeView q;


        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends m9.v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.focus.d f2708q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.focus.d dVar) {
                super(1);
                this.f2708q = dVar;
            }

                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean m(androidx.compose.ui.focus.q qVar) {
                return Boolean.valueOf(qVar.K(this.f2708q.o()));
            }

            @Override
            public Object m(Object obj) {
                return m((androidx.compose.ui.focus.q) obj);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends m9.v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.focus.d f2709q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(androidx.compose.ui.focus.d dVar) {
                super(1);
                this.f2709q = dVar;
            }

                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean m(androidx.compose.ui.focus.q qVar) {
                return Boolean.valueOf(qVar.K(this.f2709q.o()));
            }

            @Override
            public Object m(Object obj) {
                return m((androidx.compose.ui.focus.q) obj);
            }
        }

        l(AndroidComposeView owner) {
            super(1);

            this.q = owner;
        }

        public final Boolean a(KeyEvent keyEvent) {
            androidx.compose.ui.focus.d dVarE = androidx.compose.ui.focus.f.e(keyEvent);
            if (dVarE == null || !b2.c.e(b2.d.b(keyEvent), b2.c.f6185a.a())) {
                return Boolean.FALSE;
            }
            Integer numC = androidx.compose.ui.focus.f.c(dVarE.o());
            if (k1.i.f13122d && this.q.hasFocus() && numC != null && this.q.d(dVarE.o())) {
                return Boolean.TRUE;
            }
            q1.g embeddedViewFocusRect = this.q.getEmbeddedViewFocusRect();
            Boolean boolK = this.q.getFocusOwner().k(dVarE.o(), embeddedViewFocusRect, new b(dVarE));
            if (boolK != null ? boolK.booleanValue() : true) {
                return Boolean.TRUE;
            }
            if (!androidx.compose.ui.focus.g.a(dVarE.o())) {
                return Boolean.FALSE;
            }
            if (numC != null) {
                View viewR0 = this.q.r0(numC.intValue());
                if (m9.t.a(viewR0, this.q)) {
                    viewR0 = null;
                }
                if (viewR0 != null) {
                    Rect rectB = embeddedViewFocusRect != null ? r1.p3.b(embeddedViewFocusRect) : null;
                    if (rectB == null) {
                        throw new IllegalStateException("Invalid rect");
                    }
                    View rootView = this.q.getRootView();
                    m9.t.c(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) rootView;
                    viewGroup.offsetDescendantRectToMyCoords(this.q, rectB);
                    viewGroup.offsetRectIntoDescendantCoords(viewR0, rectB);
                    if (androidx.compose.ui.focus.f.b(viewR0, numC, rectB)) {
                        return Boolean.TRUE;
                    }
                }
            }
            if (!this.q.getFocusOwner().j(false, true, false, dVarE.o())) {
                return Boolean.TRUE;
            }
            Boolean boolK2 = this.q.getFocusOwner().k(dVarE.o(), null, new a(dVarE));
            return Boolean.valueOf(boolK2 != null ? boolK2.booleanValue() : true);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return a(((b2.b) obj).f());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class m extends m9.v implements l9.a {
        final AndroidComposeView q;

        m(AndroidComposeView owner) {
            super(0);

            this.q = owner;
        }

        public final long a() {
            return __NativeAlias_g1_7ca6ee.d(this.q);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            return f3.t.b(a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class n implements d2.a0 {
        final AndroidComposeView c;


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d2.y f2711a = d2.y.f9177a.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d2.y f2712b;

        n(AndroidComposeView owner) {

            this.c = owner;
        }

        @Override // d2.a0
        public d2.y a() {
            return this.f2712b;
        }

        @Override // d2.a0
        public void b(d2.y yVar) {
            if (yVar == null) {
                yVar = d2.y.f9177a.a();
            }
            this.f2711a = yVar;
            if (Build.VERSION.SDK_INT >= 24) {
                m0.f2992a.a(this.c, yVar);
            }
        }

        @Override // d2.a0
        public void c(d2.y yVar) {
            this.f2712b = yVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class o extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f2714q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(int i10) {
            super(1);
            this.f2714q = i10;
        }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(androidx.compose.ui.focus.q qVar) {
            return Boolean.valueOf(qVar.K(this.f2714q));
        }

        @Override
        public Object m(Object obj) {
            return m((androidx.compose.ui.focus.q) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class p extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f2715q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(int i10) {
            super(1);
            this.f2715q = i10;
        }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(androidx.compose.ui.focus.q qVar) {
            return Boolean.valueOf(qVar.K(this.f2715q));
        }

        @Override
        public Object m(Object obj) {
            return m((androidx.compose.ui.focus.q) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class q extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ m9.k0 f2716q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f2717r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(m9.k0 k0Var, int i10) {
            super(1);
            this.f2716q = k0Var;
            this.f2717r = i10;
        }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(androidx.compose.ui.focus.q qVar) {
            this.f2716q.f14416p = true;
            return Boolean.valueOf(qVar.K(this.f2717r));
        }

        @Override
        public Object m(Object obj) {
            return m((androidx.compose.ui.focus.q) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class r extends m9.v implements l9.a {
        final AndroidComposeView q;

        r(AndroidComposeView owner) {
            super(0);

            this.q = owner;
        }

        public final void a() {
            MotionEvent motionEvent = this.q.P0;
            if (motionEvent != null) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 7 || actionMasked == 9) {
                    this.q.Q0 = SystemClock.uptimeMillis();
                    AndroidComposeView androidComposeView = this.q;
                    androidComposeView.post(androidComposeView.V0);
                }
            }
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class s implements Runnable {
        final AndroidComposeView p;

        s(AndroidComposeView owner) {

            this.p = owner;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.p.removeCallbacks(this);
            MotionEvent motionEvent = this.p.P0;
            if (motionEvent != null) {
                boolean z10 = motionEvent.getToolType(0) == 3;
                int actionMasked = motionEvent.getActionMasked();
                if (z10) {
                    if (actionMasked == 10 || actionMasked == 1) {
                        return;
                    }
                } else if (actionMasked == 1) {
                    return;
                }
                int i10 = (actionMasked == 7 || actionMasked == 9) ? 7 : 2;
                AndroidComposeView androidComposeView = this.p;
                androidComposeView.T0(motionEvent, i10, androidComposeView.Q0, false);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class t extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final t f2720q = new t();

        t() {
            super(1);
        }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(f2.b bVar) {
            return Boolean.FALSE;
        }

        @Override
        public Object m(Object obj) {
            return m((f2.b) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class u extends m9.v implements l9.l {
        final AndroidComposeView q;

        u(AndroidComposeView owner) {
            super(1);

            this.q = owner;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(l9.a aVar) {
            aVar.b();
        }

        public final void c(final l9.a aVar) {
            Handler handler = this.q.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                aVar.b();
                return;
            }
            Handler handler2 = this.q.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: androidx.compose.ui.platform.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        AndroidComposeView.u.f(aVar);
                    }
                });
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            c((l9.a) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class v extends e9.d {
        final AndroidComposeView t;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f2722s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f2724u;

        v(AndroidComposeView owner, c9.e eVar) {
            super(eVar);

            this.t = owner;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f2722s = obj;
            this.f2724u |= IntCompanionObject.MIN_VALUE;
            return this.t.q(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class w extends m9.v implements l9.l {
        final AndroidComposeView q;

        w(AndroidComposeView owner) {
            super(1);

            this.q = owner;
        }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final t0 m(oc.j0 j0Var) {
            AndroidComposeView androidComposeView = this.q;
            return new t0(androidComposeView, androidComposeView.getTextInputService(), j0Var);
        }

        @Override
        public Object m(Object obj) {
            return m((oc.j0) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class x extends m9.v implements l9.a {
        final AndroidComposeView q;

        x(AndroidComposeView owner) {
            super(0);

            this.q = owner;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b b() {
            return this.q.get_viewTreeOwners();
        }
    }


    private boolean dispatchGenericMotionEventFromOwner(MotionEvent event) {
        return super.dispatchGenericMotionEvent(event);
    }

    private boolean dispatchKeyEventFromOwner(KeyEvent event) {
        return super.dispatchKeyEvent(event);
    }

    public static final boolean P(AndroidComposeView owner, MotionEvent event) {
        return owner.dispatchGenericMotionEventFromOwner(event);
    }

    public static final boolean Q(AndroidComposeView owner, KeyEvent event) {
        return owner.dispatchKeyEventFromOwner(event);
    }


    public static final void K(AndroidComposeView owner, boolean enabled) {
        W0(owner, enabled);
    }

    public static final void M(AndroidComposeView owner) {
        R0(owner);
    }

    public static final void N(AndroidComposeView owner) {
        Q0(owner);
    }

    public static final void O(AndroidComposeView owner) {
        u0(owner);
    }

    static {
        m9.k kVar = null;
        f2645e1 = new a(kVar);
        f2650j1 = new l0(0, 1, kVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.compose.ui.platform.AndroidComposeView$bringIntoViewNode$1, k1.n] */
    public AndroidComposeView(Context context, c9.i iVar) {
        super(context);
        AndroidComposeView androidComposeView;
        l1.g gVar;
        q1.e.a aVar = q1.e.f16606b;
        this.f2672p = aVar.b();
        int i10 = 1;
        this.f2674q = true;
        this.f2676r = new j2.p0(null, i10, null);
        this.f2678s = x0.a5.f(f3.a.a(context), x0.a5.k());
        boolean z10 = false;
        boolean z11 = k1.i.f13128j && Build.VERSION.SDK_INT >= 35;
        this.f2682u = z11;
        q2.c cVar = new q2.c();
        this.f2684v = cVar;
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(cVar);
        this.f2686w = emptySemanticsElement;
        bringIntoViewNode$1 r10 = new bringIntoViewNode$1(this);
        this.f2688x = r10;
        this.f2690y = new FocusOwnerImpl(this, this);
        this.f2692z = iVar;
        this.A = new AndroidDragAndDropManager(new h(this));
        this.B = new d3();
        k1.n nVar = k1.n.f13140a;
        k1.n nVarA = androidx.compose.ui.input.key.a.a(nVar, new l(this));
        this.D = nVarA;
        k1.n nVarA2 = androidx.compose.ui.input.rotary.a.a(nVar, t.f2720q);
        this.E = nVarA2;
        this.F = new r1.h1();
        this.G = new __NativeAlias_z0_7ca6ee(ViewConfiguration.get(context));
        androidx.compose.ui.layout.f fVar = new androidx.compose.ui.layout.f(this);
        this.H = fVar;
        j2.n0 n0Var = new j2.n0(z10, 0, 3, null);
        n0Var.e(androidx.compose.ui.layout.x.f2640b);
        n0Var.a(getDensity());
        n0Var.n(getViewConfiguration());
        n0Var.l((k1.i.f13123e ? androidx.compose.ui.layout.h0.e(nVar, fVar) : nVar).e(emptySemanticsElement).e(nVarA2).e(nVarA).e(getFocusOwner().a()).e(getDragAndDropManager().d()).e(r10));
        this.I = n0Var;
        this.J = __NativeProbeFactories.newIntObjectMap();
        this.K = new r2.b(m0getLayoutNodes());
        this.L = this;
        this.M = new q2.u(getRoot(), cVar, m0getLayoutNodes());
        androidx.compose.ui.platform.x xVar = new androidx.compose.ui.platform.x(this);
        this.N = xVar;
        this.O = new m1.b(this, new e(this));
        this.P = new androidx.compose.ui.platform.j(context);
        this.Q = r1.k0.a(this);
        this.R = new l1.y0();
        this.S = new ArrayList();
        this.W = new d2.j();
        this.f2653a0 = new d2.h0(getRoot());
        this.f2655b0 = d.f2698q;
        this.f2657c0 = k0() ? new l1.d(this, getAutofillTree()) : null;
        if (k0()) {
            AutofillManager autofillManagerA = l1.b.a(context.getSystemService(l1.a.a()));
            if (autofillManagerA == null) {
                g2.a.c("Autofill service could not be located.");
                throw new y8.k();
            }
            androidComposeView = this;
            gVar = new l1.g(new l1.j1(autofillManagerA), getSemanticsOwner(), androidComposeView, getRectManager(), context.getPackageName());
        } else {
            androidComposeView = this;
            gVar = null;
        }
        this.f2659d0 = gVar;
        this.f2662f0 = new androidx.compose.ui.platform.l(context);
        this.f2663g0 = new androidx.compose.ui.platform.k(getClipboardManager());
        this.f2664h0 = new j2.v1(new u(this));
        this.f2670n0 = new j2.__NativeAlias_z0_bf2635(getRoot());
        long j10 = IntCompanionObject.MAX_VALUE;
        this.f2671o0 = f3.p.d((j10 & 4294967295L) | (j10 << 32));
        this.f2673p0 = new int[]{0, 0};
        float[] fArrC = r1.c3.c(null, 1, null);
        this.f2675q0 = fArrC;
        this.f2677r0 = r1.c3.c(null, 1, null);
        this.f2679s0 = r1.c3.c(null, 1, null);
        this.f2681t0 = -1L;
        this.f2685v0 = aVar.a();
        this.f2687w0 = true;
        this.f2689x0 = x0.a5.f(null, x0.a5.n());
        this.f2691y0 = x0.a5.c(new x(this));
        this.A0 = new androidx.compose.ui.platform.n(this);
        this.B0 = new androidx.compose.ui.platform.o(this);
        this.C0 = new androidx.compose.ui.platform.__NativeAlias_p_7ca6ee(this);
        a1 a1Var = new a1(getView(), this);
        this.D0 = a1Var;
        this.E0 = new y0((p0) q0.h().m(a1Var));
        this.F0 = k1.u.a();
        this.G0 = new e2(getTextInputService());
        this.H0 = new s0(context);
        this.I0 = x0.a5.f(x2.n.a(context), x0.a5.k());
        this.J0 = t0(context.getResources().getConfiguration());
        f3.v vVarF = androidx.compose.ui.focus.f.f(context.getResources().getConfiguration().getLayoutDirection());
        this.K0 = x0.a5.f(vVarF == null ? f3.v.Ltr : vVarF, x0.a5.n());
        this.L0 = new y1.c(this);
        this.M0 = new z1.c(isInTouchMode() ? z1.a.f24268b.b() : z1.a.f24268b.a(), new c(this), null);
        this.N0 = new i2.f(this);
        this.O0 = new u0(this);
        this.R0 = new b5();
        this.S0 = new l0(0, i10, null);
        this.V0 = new s(this);
        this.W0 = new androidx.compose.ui.platform.q(this);
        this.Y0 = new r(this);
        int i11 = Build.VERSION.SDK_INT;
        this.Z0 = i11 < 29 ? new __NativeAlias_t1_7ca6ee(fArrC, null) : new v1();
        addOnAttachStateChangeListener(androidComposeView.O);
        setWillNotDraw(false);
        setFocusable(true);
        if (i11 >= 26) {
            androidx.compose.ui.platform.p0.f3022a.a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        f4.u0.o0(this, xVar);
        l9.l lVarA = a5.f2746c.a();
        if (lVarA != null) {
            lVarA.m(this);
        }
        setOnDragListener(getDragAndDropManager());
        getRoot().A(this);
        if (i11 >= 29) {
            c0.f2762a.a(this);
        }
        if (z11) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(k1.s.J, Boolean.TRUE);
            this.f2680t = view;
            addView(view);
        }
        this.f2656b1 = i11 >= 31 ? new p2.l() : null;
        this.f2660d1 = new n(this);
    }

    private final void A0(j2.n0 n0Var) {
        j2.__NativeAlias_z0_bf2635.H(this.f2670n0, n0Var, false, 2, null);
        z0.c cVarH0 = n0Var.H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            A0((j2.n0) objArr[i10]);
        }
    }

    private final boolean C0(MotionEvent motionEvent) {
        boolean z10 = (Float.floatToRawIntBits(motionEvent.getX()) & IntCompanionObject.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & IntCompanionObject.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & IntCompanionObject.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & IntCompanionObject.MAX_VALUE) >= 2139095040;
        if (!z10) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i10 = 1; i10 < pointerCount; i10++) {
                z10 = (Float.floatToRawIntBits(motionEvent.getX(i10)) & IntCompanionObject.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i10)) & IntCompanionObject.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !__NativeAlias_f3_7ca6ee.f2866a.a(motionEvent, i10));
                if (z10) {
                    break;
                }
            }
        }
        return z10;
    }

    private final boolean D0(MotionEvent motionEvent) {
        int actionMasked;
        return motionEvent.getButtonState() != 0 || (actionMasked = motionEvent.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6;
    }

    private final boolean E0(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        return 0.0f <= x10 && x10 <= ((float) getWidth()) && 0.0f <= y10 && y10 <= ((float) getHeight());
    }

    private final boolean F0(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.P0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    private final long H0(int i10, int i11) {
        return y8.h0.f(y8.h0.f(i11) | y8.h0.f(y8.h0.f(i10) << 32));
    }

    private final void I0() {
        if (this.f2683u0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f2681t0) {
            this.f2681t0 = jCurrentAnimationTimeMillis;
            K0();
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(this.f2673p0);
            int[] iArr = this.f2673p0;
            float f10 = iArr[0];
            float f11 = iArr[1];
            view.getLocationInWindow(iArr);
            int[] iArr2 = this.f2673p0;
            this.f2685v0 = q1.e.e((((long) Float.floatToRawIntBits(f10 - iArr2[0])) << 32) | (((long) Float.floatToRawIntBits(f11 - iArr2[1])) & 4294967295L));
        }
    }

    private final void J0(MotionEvent motionEvent) {
        this.f2681t0 = AnimationUtils.currentAnimationTimeMillis();
        K0();
        float[] fArr = this.f2677r0;
        float x10 = motionEvent.getX();
        long jF = r1.c3.f(fArr, q1.e.e((((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L) | (Float.floatToRawIntBits(x10) << 32)));
        this.f2685v0 = q1.e.e((((long) Float.floatToRawIntBits(motionEvent.getRawX() - Float.intBitsToFloat((int) (jF >> 32)))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getRawY() - Float.intBitsToFloat((int) (jF & 4294967295L)))) & 4294967295L));
    }

    private final void K0() {
        this.Z0.a(this, this.f2677r0);
        a3.a(this.f2677r0, this.f2679s0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(l9.a aVar) {
        Trace.beginSection("AndroidOwner:outOfFrameExecutor");
        try {
            aVar.b();
        } finally {
            Trace.endSection();
        }
    }

    private final void O0(j2.n0 n0Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (n0Var != null) {
            while (n0Var != null && n0Var.o0() == j2.n0.g.InMeasureBlock && n0(n0Var)) {
                n0Var = n0Var.z0();
            }
            if (n0Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    static /* synthetic */ void P0(AndroidComposeView androidComposeView, j2.n0 n0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            n0Var = null;
        }
        androidComposeView.O0(n0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(AndroidComposeView androidComposeView) {
        androidComposeView.X0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final void R0(AndroidComposeView androidComposeView) {
        androidComposeView.X0 = false;
        MotionEvent motionEvent = androidComposeView.P0;
        m9.t.b(motionEvent);
        if (motionEvent.getActionMasked() != 10) {
            throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
        }
        androidComposeView.S0(motionEvent);
    }

    private final int S0(MotionEvent motionEvent) {
        Object obj;
        if (this.f2654a1) {
            this.f2654a1 = false;
            this.B.c(d2.l0.b(motionEvent.getMetaState()));
        }
        d2.f0 f0VarC = this.W.c(motionEvent, this);
        if (f0VarC == null) {
            this.f2653a0.c();
            return d2.i0.a(false, false, false);
        }
        List listB = f0VarC.b();
        obj = null;
        for (int index = listB.size() - 1; index >= 0; index--) {
            Object candidate = listB.get(index);
            if (((d2.g0) candidate).b()) {
                obj = candidate;
                break;
            }
        }
        d2.g0 g0Var = (d2.g0) obj;
        if (g0Var != null) {
            this.f2672p = g0Var.f();
        }
        int iB = this.f2653a0.b(f0VarC, this, E0(motionEvent));
        f0VarC.c(null);
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || (iB & 1) != 0) {
            return iB;
        }
        this.W.e(motionEvent.getPointerId(motionEvent.getActionIndex()));
        return iB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T0(MotionEvent motionEvent, int i10, long j10, boolean z10) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i10 != 9 && i10 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i11 = 0; i11 < pointerCount; i11++) {
            pointerPropertiesArr[i11] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i12 = 0; i12 < pointerCount; i12++) {
            pointerCoordsArr[i12] = new MotionEvent.PointerCoords();
        }
        int i13 = 0;
        while (i13 < pointerCount) {
            int i14 = ((actionIndex < 0 || i13 < actionIndex) ? 0 : 1) + i13;
            motionEvent.getPointerProperties(i14, pointerPropertiesArr[i13]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i13];
            motionEvent.getPointerCoords(i14, pointerCoords);
            float f10 = pointerCoords.x;
            long jO = o(q1.e.e((((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32)));
            pointerCoords.x = Float.intBitsToFloat((int) (jO >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jO & 4294967295L));
            i13++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j10 : motionEvent.getDownTime(), j10, i10, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z10 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        d2.f0 f0VarC = this.W.c(motionEventObtain, this);
        m9.t.b(f0VarC);
        this.f2653a0.b(f0VarC, this, true);
        motionEventObtain.recycle();
    }

    static /* synthetic */ void U0(AndroidComposeView androidComposeView, MotionEvent motionEvent, int i10, long j10, boolean z10, int i11, Object obj) {
        androidComposeView.T0(motionEvent, i10, j10, (i11 & 8) != 0 ? true : z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean V0(n1.g gVar, long j10, l9.l lVar) {
        Resources resources = getContext().getResources();
        n1.a aVar = new n1.a(f3.g.a(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), j10, lVar, null);
        if (Build.VERSION.SDK_INT >= 24) {
            return d0.f2841a.a(this, gVar, aVar);
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W0(AndroidComposeView androidComposeView, boolean z10) {
        androidComposeView.M0.b(z10 ? z1.a.f24268b.b() : z1.a.f24268b.a());
    }

    private final void X0() {
        getLocationOnScreen(this.f2673p0);
        long j10 = this.f2671o0;
        int iG = f3.p.g(j10);
        int iH = f3.p.h(j10);
        int[] iArr = this.f2673p0;
        boolean z10 = false;
        int i10 = iArr[0];
        if (iG != i10 || iH != iArr[1] || this.f2681t0 < 0) {
            this.f2671o0 = f3.p.d((((long) i10) << 32) | (((long) iArr[1]) & 4294967295L));
            if (iG != Integer.MAX_VALUE && iH != Integer.MAX_VALUE) {
                getRoot().d0().v().M1();
                z10 = true;
            }
        }
        I0();
        View rootView = this.f2658c1;
        if (rootView == null) {
            rootView = getRootView();
            this.f2658c1 = rootView;
        }
        getRectManager().r(this.f2671o0, f3.q.c(this.f2685v0), this.f2677r0, rootView.getWidth(), rootView.getHeight());
        this.f2670n0.e(z10);
        if (k1.i.f13120b) {
            getRectManager().d();
        }
    }

    private final void Y0() {
        x0.g2 g2Var = d3.b(this.B);
        if (g2Var != null) {
            g2Var.setValue(f3.t.b(__NativeAlias_g1_7ca6ee.d(this)));
        }
    }

    @y8.e
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @y8.e
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b get_viewTreeOwners() {
        return (b) this.f2689x0.getValue();
    }

    private final boolean k0() {
        return Build.VERSION.SDK_INT >= 26;
    }

    private final boolean n0(j2.n0 n0Var) {
        if (this.f2669m0) {
            return true;
        }
        j2.n0 n0VarZ0 = n0Var.z0();
        return (n0VarZ0 == null || n0VarZ0.V()) ? false : true;
    }

    private final void o0(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).C();
            } else if (childAt instanceof ViewGroup) {
                o0((ViewGroup) childAt);
            }
        }
    }

    private final long p0(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            return H0(0, size);
        }
        if (mode == 0) {
            return H0(0, IntCompanionObject.MAX_VALUE);
        }
        if (mode == 1073741824) {
            return H0(size, size);
        }
        throw new IllegalStateException();
    }

    private final void q0() {
        if (this.V) {
            getViewTreeObserver().dispatchOnGlobalLayout();
            this.V = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View r0(int i10) {
        __NativeAlias_l2_7ca6ee l2VarA = __NativeAlias_l2_7ca6ee.f2971f.a();
        View viewD = this;
        while (viewD != null) {
            View rootView = getRootView();
            m9.t.c(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            viewD = l2VarA.d((ViewGroup) rootView, viewD, i10);
            if (viewD != null && !q0.e(this, viewD)) {
                return viewD;
            }
        }
        return null;
    }

    private final View s0(int i10, View view) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            Object invocationResult;
            try {
                invocationResult = declaredMethod.invoke(view, null);
            } catch (IllegalAccessException | java.lang.reflect.InvocationTargetException thrown) {
                kotlin.ResultKt.throwOnFailure(kotlin.ResultKt.createFailure(thrown));
                throw new AssertionError(thrown);
            }
            if (m9.t.a(invocationResult, Integer.valueOf(i10))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View viewS0 = s0(i10, viewGroup.getChildAt(i11));
                    if (viewS0 != null) {
                        return viewS0;
                    }
                }
            }
        }
        return null;
    }

    private void setDensity(f3.e eVar) {
        this.f2678s.setValue(eVar);
    }

    private void setFontFamilyResolver(x2.h.b bVar) {
        this.I0.setValue(bVar);
    }

    private void setLayoutDirection(f3.v vVar) {
        this.K0.setValue(vVar);
    }

    private final void set_viewTreeOwners(b bVar) {
        this.f2689x0.setValue(bVar);
    }

    private final int t0(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            return configuration.fontWeightAdjustment;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(AndroidComposeView androidComposeView) {
        androidComposeView.X0();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    private final int v0(MotionEvent motionEvent) {
        int i10;
        AndroidComposeView androidComposeView;
        removeCallbacks(this.V0);
        try {
            J0(motionEvent);
            boolean z10 = true;
            this.f2683u0 = true;
            a(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.P0;
                boolean z11 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                if (motionEvent2 != null) {
                    try {
                        if (x0(motionEvent, motionEvent2)) {
                            if (D0(motionEvent2)) {
                                this.f2653a0.c();
                            } else if (motionEvent2.getActionMasked() != 10 && z11) {
                                U0(this, motionEvent2, 10, motionEvent2.getEventTime(), false, 8, null);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        Trace.endSection();
                        throw th;
                    }
                }
                boolean z12 = motionEvent.getToolType(0) == 3;
                if (z11 || !z12 || actionMasked == 3 || actionMasked == 9 || !E0(motionEvent)) {
                    i10 = 9;
                    androidComposeView = this;
                } else {
                    androidComposeView = this;
                    i10 = 9;
                    U0(androidComposeView, motionEvent, 9, motionEvent.getEventTime(), false, 8, null);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = androidComposeView.P0;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = androidComposeView.P0;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    if (motionEvent.getAction() == i10 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            androidComposeView.W.e(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = androidComposeView.P0;
                        float x10 = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = androidComposeView.P0;
                        boolean z13 = (x10 == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = androidComposeView.P0;
                        if ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime()) {
                            z10 = false;
                        }
                        if (z13 || z10) {
                            if (pointerId >= 0) {
                                androidComposeView.W.e(pointerId);
                            }
                            androidComposeView.f2653a0.a();
                        }
                    }
                }
                this.P0 = MotionEvent.obtainNoHistory(motionEvent);
                int iS0 = S0(motionEvent);
                Trace.endSection();
                this.f2683u0 = false;
                return iS0;
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Throwable th3) {
            this.f2683u0 = false;
            kotlin.ResultKt.throwOnFailure(kotlin.ResultKt.createFailure(th3));
            throw new AssertionError(th3);
        }
    }

    private final boolean w0(MotionEvent motionEvent) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        float f10 = -motionEvent.getAxisValue(26);
        return getFocusOwner().g(new f2.b(f4.x0.j(viewConfiguration, getContext()) * f10, f10 * f4.x0.f(viewConfiguration, getContext()), motionEvent.getEventTime(), motionEvent.getDeviceId()), new k(this, motionEvent));
    }

    private final boolean x0(MotionEvent motionEvent, MotionEvent motionEvent2) {
        return (motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true;
    }

    private final void z0(j2.n0 n0Var) {
        n0Var.O0();
        z0.c cVarH0 = n0Var.H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            z0((j2.n0) objArr[i10]);
        }
    }

    @Override // j2.t1
    public void A(j2.n0 n0Var, boolean z10, boolean z11) {
        if (z10) {
            if (this.f2670n0.C(n0Var, z11)) {
                P0(this, null, 1, null);
            }
        } else if (this.f2670n0.F(n0Var, z11)) {
            P0(this, null, 1, null);
        }
    }

    @Override // j2.t1
    public void B(j2.n0 n0Var, int i10) {
        l1.g gVar;
        if (k0() && k1.i.f13121c && (gVar = this.f2659d0) != null) {
            gVar.j(n0Var, i10);
        }
        getRectManager().l(n0Var, true);
    }

    public final boolean B0() {
        return this.f2682u;
    }

    @Override // j2.t1
    public void C() {
        l1.g gVar;
        if (this.f2661e0) {
            getSnapshotObserver().a();
            this.f2661e0 = false;
        }
        d1 d1Var = this.f2666j0;
        if (d1Var != null) {
            o0(d1Var);
        }
        if (k0() && k1.i.f13121c && (gVar = this.f2659d0) != null) {
            gVar.g();
        }
        while (this.S0.h() && this.S0.d(0) != null) {
            int iE = this.S0.e();
            for (int i10 = 0; i10 < iE; i10++) {
                l9.a aVar = (l9.a) this.S0.d(i10);
                this.S0.F(i10, null);
                if (aVar != null) {
                    aVar.b();
                }
            }
            this.S0.C(0, iE);
        }
    }

    @Override // j2.t1
    public void D() {
        this.N.q0();
        this.O.A();
    }

    @Override // androidx.lifecycle.f
    public /* synthetic */ void E(androidx.lifecycle.p pVar) {
        androidx.lifecycle.e.e(this, pVar);
    }

    @Override // j2.t1
    public void F(j2.n0 n0Var) {
        this.f2670n0.E(n0Var);
        P0(this, null, 1, null);
    }

    @Override // j2.t1
    public void G(j2.n0 n0Var) {
        l1.g gVar;
        m0getLayoutNodes().o(n0Var.v());
        this.f2670n0.x(n0Var);
        M0();
        if (k1.i.f13120b) {
            getRectManager().o(n0Var);
        }
        if (k0() && k1.i.f13121c && (gVar = this.f2659d0) != null) {
            gVar.f(n0Var);
        }
    }

    public final void G0(j2.__NativeAlias_r1_bf2635 r1Var, boolean z10) {
        if (!z10) {
            if (this.U) {
                return;
            }
            this.S.remove(r1Var);
            List list = this.T;
            if (list != null) {
                list.remove(r1Var);
                return;
            }
            return;
        }
        if (!this.U) {
            this.S.add(r1Var);
            return;
        }
        List arrayList = this.T;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.T = arrayList;
        }
        arrayList.add(r1Var);
    }

    @Override // j2.t1
    public void H(j2.n0 n0Var, boolean z10) {
        this.f2670n0.j(n0Var, z10);
    }

    @Override // j2.t1
    public void I(j2.n0 n0Var) {
        l1.g gVar;
        if (k0() && k1.i.f13121c && (gVar = this.f2659d0) != null) {
            gVar.m(n0Var);
        }
    }

    @Override // j2.t1
    public void J(l9.a aVar) {
        if (this.S0.a(aVar)) {
            return;
        }
        this.S0.n(aVar);
    }

    public final boolean L0(j2.__NativeAlias_r1_bf2635 r1Var) {
        boolean z10 = this.f2667k0 == null || u4.H.b() || Build.VERSION.SDK_INT >= 23;
        if (z10) {
            this.R0.c(r1Var);
        }
        this.S.remove(r1Var);
        return z10;
    }

    public final void M0() {
        this.f2661e0 = true;
    }

    @Override // j2.t1
    public void a(boolean z10) {
        l9.a aVar;
        if (this.f2670n0.o() || this.f2670n0.p()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z10) {
                try {
                    aVar = this.Y0;
                } finally {
                    Trace.endSection();
                }
            } else {
                aVar = null;
            }
            if (this.f2670n0.u(aVar)) {
                requestLayout();
            }
            j2.__NativeAlias_z0_bf2635.f(this.f2670n0, false, 1, null);
            q0();
            y8.n0 n0Var = y8.n0.f23721a;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public void autofill(SparseArray sparseArray) {
        l1.g gVar;
        if (k0()) {
            if (k1.i.f13121c && (gVar = this.f2659d0) != null) {
                gVar.k(sparseArray);
            }
            l1.d dVar = this.f2657c0;
            if (dVar != null) {
                l1.i.a(dVar, sparseArray);
            }
        }
    }

    @Override // p1.s
    public boolean b(androidx.compose.ui.focus.d dVar, q1.g gVar) {
        Integer numC;
        if (isFocused() || hasFocus()) {
            return true;
        }
        return super.requestFocus((dVar == null || (numC = androidx.compose.ui.focus.f.c(dVar.o())) == null) ? 130 : numC.intValue(), gVar != null ? r1.p3.b(gVar) : null);
    }

    @Override // p1.s
    public void c() {
        if (isFocused() || (!k1.i.f13122d && hasFocus())) {
            super.clearFocus();
        } else if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            super.clearFocus();
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        return this.N.Q(false, i10, this.f2672p);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        return this.N.Q(true, i10, this.f2672p);
    }

    @Override // p1.s
    public boolean d(int i10) {
        d1 d1Var;
        Rect rectB = null;
        if (!k1.i.f13122d) {
            androidx.compose.ui.focus.d.a aVar = androidx.compose.ui.focus.d.f2344b;
            if (androidx.compose.ui.focus.d.l(i10, aVar.b()) || androidx.compose.ui.focus.d.l(i10, aVar.c())) {
                return false;
            }
            Integer numC = androidx.compose.ui.focus.f.c(i10);
            if (numC == null) {
                throw new IllegalStateException("Invalid focus direction");
            }
            int iIntValue = numC.intValue();
            q1.g embeddedViewFocusRect = getEmbeddedViewFocusRect();
            rectB = embeddedViewFocusRect != null ? r1.p3.b(embeddedViewFocusRect) : null;
            __NativeAlias_l2_7ca6ee l2VarA = __NativeAlias_l2_7ca6ee.f2971f.a();
            View viewD = rectB == null ? l2VarA.d(this, findFocus(), iIntValue) : l2VarA.f(this, rectB, iIntValue);
            if (viewD != null) {
                return androidx.compose.ui.focus.f.b(viewD, Integer.valueOf(iIntValue), rectB);
            }
            return false;
        }
        androidx.compose.ui.focus.d.a aVar2 = androidx.compose.ui.focus.d.f2344b;
        if (androidx.compose.ui.focus.d.l(i10, aVar2.b()) || androidx.compose.ui.focus.d.l(i10, aVar2.c()) || !hasFocus() || (d1Var = this.f2666j0) == null) {
            return false;
        }
        Integer numC2 = androidx.compose.ui.focus.f.c(i10);
        if (numC2 == null) {
            throw new IllegalStateException("Invalid focus direction");
        }
        int iIntValue2 = numC2.intValue();
        View rootView = getRootView();
        m9.t.c(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) rootView;
        View viewFindFocus = viewGroup.findFocus();
        if (viewFindFocus == null) {
            throw new IllegalStateException("view hasFocus but root can't find it");
        }
        View viewD2 = __NativeAlias_l2_7ca6ee.f2971f.a().d(viewGroup, viewFindFocus, iIntValue2);
        if (!androidx.compose.ui.focus.g.a(i10) || !d1Var.hasFocus()) {
            q1.g embeddedViewFocusRect2 = getEmbeddedViewFocusRect();
            rectB = embeddedViewFocusRect2 != null ? r1.p3.b(embeddedViewFocusRect2) : null;
            if (viewD2 != null && rectB != null) {
                viewGroup.offsetDescendantRectToMyCoords(this, rectB);
                viewGroup.offsetRectIntoDescendantCoords(viewD2, rectB);
            }
        }
        if (viewD2 == null || viewD2 == viewFindFocus) {
            return false;
        }
        View focusedChild = d1Var.getFocusedChild();
        ViewParent parent = viewD2.getParent();
        while (parent != null && parent != focusedChild) {
            parent = parent.getParent();
        }
        if (parent == null) {
            return false;
        }
        return androidx.compose.ui.focus.f.b(viewD2, Integer.valueOf(iIntValue2), rectB);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            z0(getRoot());
        }
        View view = null;
        j2.s1.c(this, false, 1, null);
        h1.l.f11412e.f();
        this.U = true;
        r1.h1 h1Var = this.F;
        Canvas canvasA = h1Var.a().a();
        h1Var.a().v(canvas);
        try {
            getRoot().I(h1Var.a(), null);
        } catch (Throwable thrown) {
            kotlin.ResultKt.throwOnFailure(kotlin.ResultKt.createFailure(thrown));
            throw new AssertionError(thrown);
        }
        h1Var.a().v(canvasA);
        if (!this.S.isEmpty()) {
            int size = this.S.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((j2.__NativeAlias_r1_bf2635) this.S.get(i10)).k();
            }
        }
        if (u4.H.b()) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.S.clear();
        this.U = false;
        List list = this.T;
        if (list != null) {
            m9.t.b(list);
            this.S.addAll(list);
            list.clear();
        }
        if (this.f2682u) {
            __NativeAlias_k1_7ca6ee.a(this, this.T0);
            View view2 = this.f2680t;
            if (view2 == null) {
                m9.t.r("frameRateCategoryView");
                view2 = null;
            }
            __NativeAlias_k1_7ca6ee.a(view2, this.U0);
            if (!Float.isNaN(this.U0)) {
                View view3 = this.f2680t;
                if (view3 == null) {
                    m9.t.r("frameRateCategoryView");
                    view3 = null;
                }
                view3.invalidate();
                View view4 = this.f2680t;
                if (view4 == null) {
                    m9.t.r("frameRateCategoryView");
                } else {
                    view = view4;
                }
                drawChild(canvas, view, getDrawingTime());
            }
            this.T0 = Float.NaN;
            this.U0 = Float.NaN;
        }
        if (k1.i.f13120b) {
            getRectManager().d();
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        if (this.X0) {
            removeCallbacks(this.W0);
            if (motionEvent.getActionMasked() == 8) {
                this.X0 = false;
            } else {
                this.W0.run();
            }
        }
        if (C0(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 8) {
            if (motionEvent.isFromSource(4194304)) {
                return w0(motionEvent);
            }
            return (v0(motionEvent) & 1) != 0;
        }
        if (motionEvent.isFromSource(2)) {
            motionEvent2 = motionEvent;
        } else {
            float x10 = motionEvent.getX();
            motionEvent2 = motionEvent;
            if (getFocusOwner().m(new a2.a(q1.e.e((((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L) | (((long) Float.floatToRawIntBits(x10)) << 32)), motionEvent.getEventTime(), a2.b.a(motionEvent.getActionMasked()), motionEvent2, null), new f(this, motionEvent2))) {
                return true;
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.X0) {
            removeCallbacks(this.W0);
            this.W0.run();
        }
        if (!C0(motionEvent) && isAttachedToWindow()) {
            this.N.Y(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && E0(motionEvent)) {
                    if (motionEvent.getToolType(0) == 3 && motionEvent.getButtonState() != 0) {
                        return false;
                    }
                    MotionEvent motionEvent2 = this.P0;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    this.P0 = MotionEvent.obtainNoHistory(motionEvent);
                    this.X0 = true;
                    postDelayed(this.W0, 8L);
                    return false;
                }
            } else if (!F0(motionEvent)) {
                return false;
            }
            if ((v0(motionEvent) & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return getFocusOwner().f(b2.b.b(keyEvent), new g(this, keyEvent));
        }
        this.B.c(d2.l0.b(keyEvent.getMetaState()));
        return p1.j.a(getFocusOwner(), b2.b.b(keyEvent), null, 2, null) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        return (isFocused() && getFocusOwner().q(b2.b.b(keyEvent))) || super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure viewStructure) {
        int i10 = Build.VERSION.SDK_INT;
        if (23 > i10 || i10 >= 28) {
            super.dispatchProvideStructure(viewStructure);
        } else {
            a0.f2736a.a(viewStructure, getView());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.X0) {
            removeCallbacks(this.W0);
            MotionEvent motionEvent2 = this.P0;
            m9.t.b(motionEvent2);
            if (motionEvent.getActionMasked() != 0 || x0(motionEvent, motionEvent2)) {
                this.W0.run();
            } else {
                this.X0 = false;
            }
        }
        if (C0(motionEvent) || !isAttachedToWindow() || (motionEvent.getActionMasked() == 2 && !F0(motionEvent))) {
            return false;
        }
        int iV0 = v0(motionEvent);
        if ((iV0 & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (iV0 & 1) != 0;
    }

    @Override // j2.t1
    public long e(long j10) {
        I0();
        return r1.c3.f(this.f2677r0, j10);
    }

    @Override // androidx.lifecycle.f
    public void f(androidx.lifecycle.p pVar) {
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(f2645e1.h());
        }
    }

    public final View findViewByAccessibilityIdTraversal(int i10) throws IllegalAccessException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return s0(i10, this);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i10));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        q1.g gVarA;
        if (view == null || this.f2670n0.n()) {
            return super.focusSearch(view, i10);
        }
        View viewD = __NativeAlias_l2_7ca6ee.f2971f.a().d(this, view, i10);
        if (view != this || (gVarA = getFocusOwner().n()) == null) {
            gVarA = androidx.compose.ui.focus.f.a(view, this);
        }
        androidx.compose.ui.focus.d dVarD = androidx.compose.ui.focus.f.d(i10);
        int iO = dVarD != null ? dVarD.o() : androidx.compose.ui.focus.d.f2344b.a();
        m9.o0 o0Var = new m9.o0();
        if (getFocusOwner().k(iO, gVarA, new i(o0Var)) != null) {
            if (o0Var.f14422p != null) {
                if (viewD != null) {
                    if (androidx.compose.ui.focus.g.a(iO)) {
                        return super.focusSearch(view, i10);
                    }
                    if (androidx.compose.ui.focus.w.m(androidx.compose.ui.focus.__NativeAlias_s_1c71e6.d((androidx.compose.ui.focus.q) o0Var.f14422p), androidx.compose.ui.focus.f.a(viewD, this), gVarA, iO)) {
                    }
                }
                return this;
            }
            if (viewD == null) {
            }
            return viewD;
        }
        return view;
    }

    @Override // androidx.lifecycle.f
    public /* synthetic */ void g(androidx.lifecycle.p pVar) {
        androidx.lifecycle.e.a(this, pVar);
    }

    public final d1 getAndroidViewsHandler$ui_release() {
        if (this.f2666j0 == null) {
            d1 d1Var = new d1(getContext());
            this.f2666j0 = d1Var;
            addView(d1Var);
            requestLayout();
        }
        d1 d1Var2 = this.f2666j0;
        m9.t.b(d1Var2);
        return d1Var2;
    }

    @Override // j2.t1
    public l1.l getAutofill() {
        return this.f2657c0;
    }

    @Override // j2.t1
    public l1.x0 getAutofillManager() {
        return this.f2659d0;
    }

    @Override // j2.t1
    public l1.y0 getAutofillTree() {
        return this.R;
    }

    public final l9.l getConfigurationChangeObserver() {
        return this.f2655b0;
    }

    public final m1.b getContentCaptureManager$ui_release() {
        return this.O;
    }

    @Override // j2.t1
    public c9.i getCoroutineContext() {
        return this.f2692z;
    }

    @Override // j2.t1
    public f3.e getDensity() {
        return (f3.e) this.f2678s.getValue();
    }

    @Override // p1.s
    public q1.g getEmbeddedViewFocusRect() {
        if (isFocused()) {
            return getFocusOwner().n();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return androidx.compose.ui.focus.f.a(viewFindFocus, this);
        }
        return null;
    }

    @Override // j2.t1
    public p1.k getFocusOwner() {
        return this.f2690y;
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        q1.g embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.h());
            rect.top = Math.round(embeddedViewFocusRect.k());
            rect.right = Math.round(embeddedViewFocusRect.i());
            rect.bottom = Math.round(embeddedViewFocusRect.e());
            return;
        }
        if (m9.t.a(getFocusOwner().k(androidx.compose.ui.focus.d.f2344b.a(), null, j.f2704q), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(IntCompanionObject.MIN_VALUE, IntCompanionObject.MIN_VALUE, IntCompanionObject.MIN_VALUE, IntCompanionObject.MIN_VALUE);
        }
    }

    @Override // j2.t1
    public x2.h.b getFontFamilyResolver() {
        return (x2.h.b) this.I0.getValue();
    }

    @Override // j2.t1
    public x2.g getFontLoader() {
        return this.H0;
    }

    @Override // j2.t1
    public r1.w2 getGraphicsContext() {
        return this.Q;
    }

    @Override // j2.t1
    public y1.a getHapticFeedBack() {
        return this.L0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f2670n0.o();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    @Override // j2.t1
    public z1.b getInputModeManager() {
        return this.M0;
    }

    public final androidx.compose.ui.layout.f getInsetsListener() {
        return this.H;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f2681t0;
    }

    @Override // j2.t1 enum-return source alias
    public f3.v getLayoutDirectionEnum() {
        return (f3.v) this.K0.getValue();
    }

    public long getMeasureIteration() {
        return this.f2670n0.r();
    }

    @Override // j2.t1
    public i2.f getModifierLocalManager() {
        return this.N0;
    }

    @Override // j2.t1
    public androidx.compose.ui.layout.s.a getPlacementScope() {
        return androidx.compose.ui.layout.t.b(this);
    }

    @Override // j2.t1
    public d2.a0 getPointerIconService() {
        return this.f2660d1;
    }

    @Override // j2.t1
    public r2.b getRectManager() {
        return this.K;
    }

    @Override // j2.t1
    public j2.n0 getRoot() {
        return this.I;
    }

    public j2.c2 getRootForTest() {
        return this.L;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        p2.l lVar;
        if (Build.VERSION.SDK_INT < 31 || (lVar = this.f2656b1) == null) {
            return false;
        }
        return lVar.c();
    }

    @Override // j2.t1
    public q2.u getSemanticsOwner() {
        return this.M;
    }

    @Override // j2.t1
    public j2.p0 getSharedDrawScope() {
        return this.f2676r;
    }

    @Override // j2.t1
    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? j1.f2962a.a(this) : this.f2665i0;
    }

    @Override // j2.t1
    public j2.v1 getSnapshotObserver() {
        return this.f2664h0;
    }

    @Override // j2.t1
    public k4 getSoftwareKeyboardController() {
        return this.G0;
    }

    @Override // j2.t1
    public y0 getTextInputService() {
        return this.E0;
    }

    @Override // j2.t1
    public m4 getTextToolbar() {
        return this.O0;
    }

    public final j2.c2.a getUncaughtExceptionHandler$ui_release() {
        return null;
    }

    public View getView() {
        return this;
    }

    @Override // j2.t1
    public t4 getViewConfiguration() {
        return this.G;
    }

    public final b getViewTreeOwners() {
        return (b) this.f2691y0.getValue();
    }

    @Override // j2.t1
    public c5 getWindowInfo() {
        return this.B;
    }

    public final l1.g get_autofillManager$ui_release() {
        return this.f2659d0;
    }

    @Override // j2.t1
    public long h(long j10) {
        I0();
        return r1.c3.f(this.f2679s0, j10);
    }

    @Override // j2.t1
    public void j(j2.n0 n0Var) {
        l1.g gVar;
        if (k1.i.f13120b) {
            getRectManager().o(n0Var);
        }
        if (k0() && k1.i.f13121c && (gVar = this.f2659d0) != null) {
            gVar.h(n0Var);
        }
    }

    @Override // j2.t1
    public void k(float f10) {
        if (this.f2682u) {
            if (f10 > 0.0f) {
                if (Float.isNaN(this.T0) || f10 > this.T0) {
                    this.T0 = f10;
                    return;
                }
                return;
            }
            if (f10 < 0.0f) {
                if (Float.isNaN(this.U0) || f10 < this.U0) {
                    this.U0 = f10;
                }
            }
        }
    }

    @Override // androidx.lifecycle.f
    public /* synthetic */ void l(androidx.lifecycle.p pVar) {
        androidx.lifecycle.e.c(this, pVar);
    }

    public final Object l0(c9.e eVar) {
        Object objP = this.N.P(eVar);
        return objP == d9.b.f() ? objP : y8.n0.f23721a;
    }

    @Override // j2.t1
    public j2.__NativeAlias_r1_bf2635 m(l9.p pVar, l9.a aVar, u1.c cVar) {
        if (cVar != null) {
            return new __NativeAlias_r2_7ca6ee(cVar, null, this, pVar, aVar);
        }
        j2.__NativeAlias_r1_bf2635 r1Var = (j2.__NativeAlias_r1_bf2635) this.R0.b();
        if (r1Var != null) {
            r1Var.d(pVar, aVar);
            return r1Var;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 23) {
            return new __NativeAlias_r2_7ca6ee(getGraphicsContext().b(), getGraphicsContext(), this, pVar, aVar);
        }
        if (isHardwareAccelerated() && i10 >= 23 && this.f2687w0) {
            try {
                return new c4(this, pVar, aVar);
            } catch (Throwable unused) {
                this.f2687w0 = false;
            }
        }
        if (this.f2667k0 == null) {
            u4.c cVar2 = u4.H;
            if (!cVar2.a()) {
                cVar2.d(new View(getContext()));
            }
            __NativeAlias_j2_7ca6ee j2Var = cVar2.b() ? new __NativeAlias_j2_7ca6ee(getContext()) : new v4(getContext());
            this.f2667k0 = j2Var;
            addView(j2Var);
        }
        __NativeAlias_j2_7ca6ee j2Var2 = this.f2667k0;
        m9.t.b(j2Var2);
        return new u4(this, j2Var2, pVar, aVar);
    }

    public final Object m0(c9.e eVar) {
        Object objD = this.O.d(eVar);
        return objD == d9.b.f() ? objD : y8.n0.f23721a;
    }

    @Override // j2.t1
    public void n(j2.n0 n0Var, int i10) {
        m0getLayoutNodes().o(i10);
        m0getLayoutNodes().r(n0Var.v(), n0Var);
    }

    @Override // d2.n0
    public long o(long j10) {
        I0();
        long jF = r1.c3.f(this.f2677r0, j10);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jF >> 32)) + Float.intBitsToFloat((int) (this.f2685v0 >> 32));
        return q1.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jF & 4294967295L)) + Float.intBitsToFloat((int) (this.f2685v0 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        androidx.lifecycle.p pVarA;
        androidx.lifecycle.l lVarW;
        androidx.lifecycle.p pVarA2;
        l1.d dVar;
        super.onAttachedToWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30) {
            setShowLayoutBounds(f2645e1.h());
        }
        if (k1.i.f13123e) {
            this.H.onViewAttachedToWindow(this);
        }
        f2645e1.e(this);
        this.B.e(hasWindowFocus());
        this.B.d(new m(this));
        Y0();
        A0(getRoot());
        z0(getRoot());
        getSnapshotObserver().j();
        if (k0() && (dVar = this.f2657c0) != null) {
            l1.w0.f13603a.a(dVar);
        }
        androidx.lifecycle.p pVarA3 = androidx.lifecycle.x0.a(this);
        z5.i iVarA = z5.m.a(this);
        b viewTreeOwners = getViewTreeOwners();
        androidx.lifecycle.l lVarW2 = null;
        if (viewTreeOwners == null || (pVarA3 != null && iVarA != null && (pVarA3 != viewTreeOwners.a() || iVarA != viewTreeOwners.a()))) {
            if (pVarA3 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (iVarA == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (pVarA = viewTreeOwners.a()) != null && (lVarW = pVarA.w()) != null) {
                lVarW.c(this);
            }
            pVarA3.w().a(this);
            b bVar = new b(pVarA3, iVarA);
            set_viewTreeOwners(bVar);
            l9.l lVar = this.f2693z0;
            if (lVar != null) {
                lVar.m(bVar);
            }
            this.f2693z0 = null;
        }
        this.M0.b(isInTouchMode() ? z1.a.f24268b.b() : z1.a.f24268b.a());
        b viewTreeOwners2 = getViewTreeOwners();
        if (viewTreeOwners2 != null && (pVarA2 = viewTreeOwners2.a()) != null) {
            lVarW2 = pVarA2.w();
        }
        if (lVarW2 == null) {
            g2.a.c("No lifecycle owner exists");
            throw new y8.k();
        }
        lVarW2.a(this);
        lVarW2.a(this.O);
        getViewTreeObserver().addOnGlobalLayoutListener(this.A0);
        getViewTreeObserver().addOnScrollChangedListener(this.B0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.C0);
        if (i10 >= 31) {
            i0.f2936a.b(this);
        }
        l1.g gVar = this.f2659d0;
        if (gVar != null) {
            getFocusOwner().t().n(gVar);
            getSemanticsOwner().b().n(gVar);
        }
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        t0 t0Var = (t0) k1.u.c(this.F0);
        return t0Var == null ? this.D0.r() : t0Var.e();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(f3.a.a(getContext()));
        Y0();
        if (t0(configuration) != this.J0) {
            this.J0 = t0(configuration);
            setFontFamilyResolver(x2.n.a(getContext()));
        }
        this.f2655b0.m(configuration);
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        t0 t0Var = (t0) k1.u.c(this.F0);
        return t0Var == null ? this.D0.o(editorInfo) : t0Var.d(editorInfo);
    }

    @Override // android.view.View
    public void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        this.O.x(jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        l1.d dVar;
        androidx.lifecycle.p pVarA;
        super.onDetachedFromWindow();
        if (k1.i.f13123e) {
            this.H.onViewDetachedFromWindow(this);
        }
        androidx.lifecycle.l lVarW = null;
        if (this.f2682u) {
            View view = this.f2680t;
            if (view == null) {
                m9.t.r("frameRateCategoryView");
                view = null;
            }
            removeView(view);
        }
        f2645e1.i(this);
        getSnapshotObserver().k();
        this.B.d(null);
        b viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null && (pVarA = viewTreeOwners.a()) != null) {
            lVarW = pVarA.w();
        }
        if (lVarW == null) {
            g2.a.c("No lifecycle owner exists");
            throw new y8.k();
        }
        lVarW.c(this.O);
        lVarW.c(this);
        if (k0() && (dVar = this.f2657c0) != null) {
            l1.w0.f13603a.b(dVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.A0);
        getViewTreeObserver().removeOnScrollChangedListener(this.B0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.C0);
        if (Build.VERSION.SDK_INT >= 31) {
            i0.f2936a.a(this);
        }
        l1.g gVar = this.f2659d0;
        if (gVar != null) {
            getSemanticsOwner().b().z(gVar);
            getFocusOwner().t().z(gVar);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (z10 || hasFocus()) {
            return;
        }
        getFocusOwner().r();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f2681t0 = 0L;
        this.f2670n0.u(this.Y0);
        this.f2668l0 = null;
        X0();
        if (this.f2666j0 != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                A0(getRoot());
            }
            long jP0 = p0(i10);
            int iF = (int) y8.h0.f(jP0 >>> 32);
            int iF2 = (int) y8.h0.f(jP0 & 4294967295L);
            long jP1 = p0(i11);
            long jA = f3.b.f9985b.a(iF, iF2, (int) y8.h0.f(jP1 >>> 32), (int) y8.h0.f(4294967295L & jP1));
            f3.b bVar = this.f2668l0;
            boolean zF = false;
            if (bVar == null) {
                this.f2668l0 = f3.b.a(jA);
                this.f2669m0 = false;
            } else {
                if (bVar != null) {
                    zF = f3.b.f(bVar.q(), jA);
                }
                if (!zF) {
                    this.f2669m0 = true;
                }
            }
            this.f2670n0.J(jA);
            this.f2670n0.v();
            setMeasuredDimension(getRoot().E0(), getRoot().W());
            if (this.f2666j0 != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().E0(), 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().W(), 1073741824));
            }
            y8.n0 n0Var = y8.n0.f23721a;
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i10) {
        l1.g gVar;
        if (!k0() || viewStructure == null) {
            return;
        }
        if (k1.i.f13121c && (gVar = this.f2659d0) != null) {
            gVar.l(viewStructure);
        }
        l1.d dVar = this.f2657c0;
        if (dVar != null) {
            l1.i.b(dVar, viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        d2.y yVarA;
        int toolType = motionEvent.getToolType(i10);
        return (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || !(toolType == 2 || toolType == 4) || (yVarA = getPointerIconService().a()) == null) ? super.onResolvePointerIcon(motionEvent, i10) : m0.f2992a.b(getContext(), yVarA);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        if (this.f2674q) {
            f3.v vVarF = androidx.compose.ui.focus.f.f(i10);
            if (vVarF == null) {
                vVarF = f3.v.Ltr;
            }
            setLayoutDirection(vVarF);
        }
    }

    @Override // android.view.View
    public void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        p2.l lVar;
        if (Build.VERSION.SDK_INT < 31 || (lVar = this.f2656b1) == null) {
            return;
        }
        lVar.d(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        m1.b bVar = this.O;
        bVar.C(bVar, longSparseArray);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        boolean zH;
        this.B.e(z10);
        this.f2654a1 = true;
        super.onWindowFocusChanged(z10);
        if (!z10 || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (zH = f2645e1.h())) {
            return;
        }
        setShowLayoutBounds(zH);
        y0();
    }

    @Override // j2.t1
    public void p(long j10) {
        f2645e1.g(getViewTreeObserver());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // j2.t1
    public Object q(l9.p pVar, c9.e eVar) {
        v vVar;
        if (eVar instanceof v) {
            vVar = (v) eVar;
            int i10 = vVar.f2724u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                vVar.f2724u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                vVar = new v(this, eVar);
            }
        } else {
            vVar = new v(this, eVar);
        }
        Object obj = vVar.f2722s;
        Object objF = d9.b.f();
        int i11 = vVar.f2724u;
        if (i11 == 0) {
            y8.y.b(obj);
            AtomicReference atomicReference = this.F0;
            w wVar = new w(this);
            vVar.f2724u = 1;
            if (k1.u.d(atomicReference, wVar, pVar, vVar) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
        }
        throw new y8.k();
    }

    @Override // j2.t1
    public void r(j2.n0 n0Var) {
        m0getLayoutNodes().r(n0Var.v(), n0Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        View viewR0;
        if (!k1.i.f13122d) {
            if (isFocused()) {
                return true;
            }
            if (getFocusOwner().l().a()) {
                return super.requestFocus(i10, rect);
            }
            androidx.compose.ui.focus.d dVarD = androidx.compose.ui.focus.f.d(i10);
            int iO = dVarD != null ? dVarD.o() : androidx.compose.ui.focus.d.f2344b.b();
            return m9.t.a(getFocusOwner().k(iO, rect != null ? r1.p3.e(rect) : null, new o(iO)), Boolean.TRUE);
        }
        if (isFocused()) {
            return true;
        }
        if (this.C) {
            return false;
        }
        androidx.compose.ui.focus.d dVarD2 = androidx.compose.ui.focus.f.d(i10);
        int iO2 = dVarD2 != null ? dVarD2.o() : androidx.compose.ui.focus.d.f2344b.b();
        if (hasFocus() && d(iO2)) {
            return true;
        }
        m9.k0 k0Var = new m9.k0();
        Boolean boolK = getFocusOwner().k(iO2, rect != null ? r1.p3.e(rect) : null, new q(k0Var, iO2));
        if (boolK == null) {
            return false;
        }
        if (boolK.booleanValue()) {
            return true;
        }
        if (k0Var.f14416p) {
            return false;
        }
        if ((rect != null && !hasFocus() && m9.t.a(getFocusOwner().k(iO2, null, new p(iO2)), Boolean.TRUE)) || (viewR0 = r0(i10)) == null || viewR0 == this) {
            return true;
        }
        this.C = true;
        boolean zRequestFocus = viewR0.requestFocus(i10);
        this.C = false;
        return zRequestFocus;
    }

    @Override // j2.t1
    public void s(j2.n0 n0Var) {
        l1.g gVar;
        if (k0() && k1.i.f13121c && (gVar = this.f2659d0) != null) {
            gVar.i(n0Var);
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long j10) {
        this.N.N0(j10);
    }

    public final void setConfigurationChangeObserver(l9.l lVar) {
        this.f2655b0 = lVar;
    }

    public final void setContentCaptureManager$ui_release(m1.b bVar) {
        this.O = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public void setCoroutineContext(c9.i context) {
        this.f2692z = context;
        j2.k rootNode = getRoot().s0().k();
        if (rootNode instanceof d2.s0) {
            ((d2.s0) rootNode).x1();
        }

        int mask = j2.__NativeAlias_j1_bf2635.a(16);
        k1.n.c rootModifier = rootNode.B();
        if (!rootModifier.I1()) {
            g2.a.b("visitSubtreeIf called on an unattached node");
        }

        z0.c pendingRoots = new z0.c(new k1.n.c[16], 0);
        k1.n.c firstChild = rootModifier.z1();
        if (firstChild == null) {
            j2.l.a(pendingRoots, rootModifier, false);
        } else {
            pendingRoots.b(firstChild);
        }

        while (pendingRoots.n() != 0) {
            k1.n.c root = (k1.n.c) pendingRoots.t(pendingRoots.n() - 1);
            if ((root.y1() & mask) != 0) {
                for (k1.n.c sibling = root; sibling != null; sibling = sibling.z1()) {
                    if ((sibling.D1() & mask) == 0) {
                        continue;
                    }

                    z0.c pendingNodes = null;
                    k1.n.c node = sibling;
                    while (node != null) {
                        if (node instanceof j2.a2) {
                            if (node instanceof d2.s0) {
                                ((d2.s0) node).x1();
                            }
                        } else if ((node.D1() & mask) != 0 && node instanceof j2.n) {
                            k1.n.c child = ((j2.n) node).f2();
                            int matchingChildren = 0;
                            while (child != null) {
                                if ((child.D1() & mask) != 0) {
                                    matchingChildren++;
                                    if (matchingChildren == 1) {
                                        node = child;
                                    } else {
                                        if (pendingNodes == null) {
                                            pendingNodes = new z0.c(new k1.n.c[16], 0);
                                        }
                                        if (node != null) {
                                            pendingNodes.b(node);
                                            node = null;
                                        }
                                        pendingNodes.b(child);
                                    }
                                }
                                child = child.z1();
                            }
                            if (matchingChildren == 1) {
                                continue;
                            }
                        }
                        node = j2.l.b(pendingNodes);
                    }
                }
            }
            j2.l.a(pendingRoots, root, false);
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j10) {
        this.f2681t0 = j10;
    }

    public final void setOnViewTreeOwnersAvailable(l9.l lVar) {
        b viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            lVar.m(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f2693z0 = lVar;
    }

    @Override // j2.t1
    public void setShowLayoutBounds(boolean z10) {
        this.f2665i0 = z10;
    }

    public void setUncaughtExceptionHandler(j2.c2.a aVar) {
        this.f2670n0.I(aVar);
    }

    public final void setUncaughtExceptionHandler$ui_release(j2.c2.a aVar) {
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // androidx.lifecycle.f
    public /* synthetic */ void t(androidx.lifecycle.p pVar) {
        androidx.lifecycle.e.f(this, pVar);
    }

    @Override // d2.i
    public void u(float[] fArr) {
        I0();
        r1.c3.l(fArr, this.f2677r0);
        q0.j(fArr, Float.intBitsToFloat((int) (this.f2685v0 >> 32)), Float.intBitsToFloat((int) (this.f2685v0 & 4294967295L)), this.f2675q0);
    }

    @Override // androidx.lifecycle.f
    public /* synthetic */ void v(androidx.lifecycle.p pVar) {
        androidx.lifecycle.e.b(this, pVar);
    }

    @Override // j2.t1
    public void w(j2.n0 n0Var, boolean z10, boolean z11, boolean z12) {
        if (z10) {
            if (this.f2670n0.D(n0Var, z11) && z12) {
                O0(n0Var);
                return;
            }
            return;
        }
        if (this.f2670n0.G(n0Var, z11) && z12) {
            O0(n0Var);
        }
    }

    @Override // j2.q1
    public void x(final l9.a aVar) {
        Handler handler = getHandler();
        if (handler == null) {
            throw new IllegalArgumentException("schedule is called when outOfFrameExecutor is not available (view is detached)");
        }
        handler.postAtFrontOfQueue(new Runnable() { // from class: androidx.compose.ui.platform.r
            @Override // java.lang.Runnable
            public final void run() {
                AndroidComposeView.N0(aVar);
            }
        });
    }

    @Override // d2.n0
    public long y(long j10) {
        I0();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (this.f2685v0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (this.f2685v0 & 4294967295L));
        return r1.c3.f(this.f2679s0, q1.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)))));
    }

    public void y0() {
        z0(getRoot());
    }

    @Override // j2.t1
    public void z(j2.n0 n0Var) {
        this.N.p0(n0Var);
        this.O.z();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        m9.t.b(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addView(view, i10, layoutParams);
    }

    @Override // j2.t1
    public androidx.compose.ui.platform.j getAccessibilityManager() {
        return this.P;
    }

    @Override // j2.t1
    public androidx.compose.ui.platform.k getClipboard() {
        return this.f2663g0;
    }

    @Override // j2.t1
    public androidx.compose.ui.platform.l getClipboardManager() {
        return this.f2662f0;
    }

    @Override // j2.t1
    public AndroidDragAndDropManager getDragAndDropManager() {
        return this.A;
    }

    /* JADX INFO: renamed from: getLayoutNodes, reason: merged with bridge method [inline-methods] */
    public f0 m0getLayoutNodes() {
        return this.J;
    }

    @Override // j2.t1
    public AndroidComposeView getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, int i11) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i10;
        layoutParamsGenerateDefaultLayoutParams.height = i11;
        y8.n0 n0Var = y8.n0.f23721a;
        addView(view, -1, layoutParamsGenerateDefaultLayoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addView(view, -1, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i10, layoutParams, true);
    }
}
