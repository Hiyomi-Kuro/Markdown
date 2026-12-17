package androidx.compose.ui.platform;

import android.R;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;

import java.util.Spliterator;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;

import java.util.Spliterator;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class x extends f4.a {
    public static final d S = new d(null);
    public static final int T = 8;
    private static final p.k U = p.l.a(k1.s.f13155a, k1.s.f13156b, k1.s.f13167m, k1.s.f13178x, k1.s.A, k1.s.B, k1.s.C, k1.s.D, k1.s.E, k1.s.F, k1.s.f13157c, k1.s.f13158d, k1.s.f13159e, k1.s.f13160f, k1.s.f13161g, k1.s.f13162h, k1.s.f13163i, k1.s.f13164j, k1.s.f13165k, k1.s.f13166l, k1.s.f13168n, k1.s.f13169o, k1.s.f13170p, k1.s.f13171q, k1.s.f13172r, k1.s.f13173s, k1.s.f13174t, k1.s.f13175u, k1.s.f13176v, k1.s.f13177w, k1.s.f13179y, k1.s.f13180z);
    private final p.b A;
    private final qc.d B;
    private boolean C;
    private f D;
    private p.m E;
    private p.g0 F;
    private p.d0 G;
    private p.d0 H;
    private final String I;
    private final String J;
    private final b3.u K;
    private p.f0 L;
    private h4 M;
    private boolean N;
    private final p.d0 O;
    private final Runnable P;
    private final List Q;
    private final l9.l R;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AndroidComposeView f3162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3163e = IntCompanionObject.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l9.l f3164f = new h(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AccessibilityManager f3165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f3167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AccessibilityManager.AccessibilityStateChangeListener f3168j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AccessibilityManager.TouchExplorationStateChangeListener f3169k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List f3170l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Boolean f3171m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Handler f3172n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private e f3173o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3174p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3175q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private g4.k0 f3176r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private g4.k0 f3177s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f3178t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p.f0 f3179u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p.f0 f3180v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p.f1 f3181w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p.f1 f3182x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f3183y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Integer f3184z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements View.OnAttachStateChangeListener {
        final x p;

        a(x owner) {
            this.p = owner;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AccessibilityManager accessibilityManager = this.p.f3165g;
            x xVar = this.p;
            xVar.f3170l = xVar.f3165g.getEnabledAccessibilityServiceList(-1);
            accessibilityManager.addAccessibilityStateChangeListener(xVar.f3168j);
            accessibilityManager.addTouchExplorationStateChangeListener(xVar.f3169k);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.p.f3172n.removeCallbacks(this.p.P);
            AccessibilityManager accessibilityManager = this.p.f3165g;
            x xVar = this.p;
            accessibilityManager.removeAccessibilityStateChangeListener(xVar.f3168j);
            accessibilityManager.removeTouchExplorationStateChangeListener(xVar.f3169k);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f3186a = new b();

        private b() {
        }

        public static final void a(g4.k0 k0Var, q2.r rVar) {
            q2.a aVar;
            if (!y.n(rVar) || (aVar = (q2.a) q2.l.a(rVar.y(), q2.j.f16671a.w())) == null) {
                return;
            }
            k0Var.b(new g4.k0.a(android.R.id.accessibilityActionSetProgress, aVar.b()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f3187a = new c();

        private c() {
        }

        public static final void a(g4.k0 k0Var, q2.r rVar) {
            q2.f fVar = (q2.f) q2.l.a(rVar.y(), q2.w.f16720a.B());
            if (y.n(rVar)) {
                if (fVar == null ? false : q2.f.m(fVar.p(), q2.f.f16645b.b())) {
                    return;
                }
                q2.k kVarY = rVar.y();
                q2.j jVar = q2.j.f16671a;
                q2.a aVar = (q2.a) q2.l.a(kVarY, jVar.r());
                if (aVar != null) {
                    k0Var.b(new g4.k0.a(android.R.id.accessibilityActionPageUp, aVar.b()));
                }
                q2.a aVar2 = (q2.a) q2.l.a(rVar.y(), jVar.o());
                if (aVar2 != null) {
                    k0Var.b(new g4.k0.a(android.R.id.accessibilityActionPageDown, aVar2.b()));
                }
                q2.a aVar3 = (q2.a) q2.l.a(rVar.y(), jVar.p());
                if (aVar3 != null) {
                    k0Var.b(new g4.k0.a(android.R.id.accessibilityActionPageLeft, aVar3.b()));
                }
                q2.a aVar4 = (q2.a) q2.l.a(rVar.y(), jVar.q());
                if (aVar4 != null) {
                    k0Var.b(new g4.k0.a(android.R.id.accessibilityActionPageRight, aVar4.b()));
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d {
        public /* synthetic */ d(m9.k kVar) {
            this();
        }

        private d() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class e extends g4.l0 {
        public e() {
        }

        @Override // g4.l0
        public void a(int i10, g4.k0 k0Var, String str, Bundle bundle) {
            x.this.N(i10, k0Var, str, bundle);
        }

        @Override // g4.l0
        public g4.k0 b(int i10) {
            g4.k0 k0VarV = x.this.V(i10);
            x xVar = x.this;
            if (xVar.f3178t) {
                if (i10 == xVar.f3174p) {
                    xVar.f3176r = k0VarV;
                }
                if (i10 == xVar.f3175q) {
                    xVar.f3177s = k0VarV;
                }
            }
            return k0VarV;
        }

        @Override // g4.l0
        public g4.k0 d(int i10) {
            if (i10 == 1) {
                if (x.this.f3175q == Integer.MIN_VALUE) {
                    return null;
                }
                return b(x.this.f3175q);
            }
            if (i10 == 2) {
                return b(x.this.f3174p);
            }
            throw new IllegalArgumentException("Unknown focus type: " + i10);
        }

        @Override // g4.l0
        public boolean f(int i10, int i11, Bundle bundle) {
            return x.this.r0(i10, i11, bundle);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q2.r f3189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f3192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f3193e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f3194f;

        public f(q2.r rVar, int i10, int i11, int i12, int i13, long j10) {
            this.f3189a = rVar;
            this.f3190b = i10;
            this.f3191c = i11;
            this.f3192d = i12;
            this.f3193e = i13;
            this.f3194f = j10;
        }

        public final int a() {
            return this.f3190b;
        }

        public final int b() {
            return this.f3192d;
        }

        public final int c() {
            return this.f3191c;
        }

        public final q2.r d() {
            return this.f3189a;
        }

        public final int e() {
            return this.f3193e;
        }

        public final long f() {
            return this.f3194f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f3195s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f3196t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f3197u;

        final x v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f3199w;

        g(x owner, c9.e eVar) {
            super(eVar);
            this.v = owner;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f3197u = obj;
            this.f3199w |= IntCompanionObject.MIN_VALUE;
            return this.v.P(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends m9.v implements l9.l {
        final x q;

        h(x owner) {
            super(1);
            this.q = owner;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean a(AccessibilityEvent accessibilityEvent) {
            return Boolean.valueOf(this.q.h0().getParent().requestSendAccessibilityEvent(this.q.h0(), accessibilityEvent));
        }

        @Override
        public Object m(Object obj) {
            return a((AccessibilityEvent) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class i extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_g4_7ca6ee f3201q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ x f3202r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(__NativeAlias_g4_7ca6ee g4Var, x xVar) {
            super(0);
            this.f3201q = g4Var;
            this.f3202r = xVar;
        }

        public final void a() {
            q2.r rVarB;
            j2.n0 n0VarS;
            q2.h hVarA = this.f3201q.a();
            q2.h hVarE = this.f3201q.e();
            Float fB = this.f3201q.b();
            Float fC = this.f3201q.c();
            float fFloatValue = (hVarA == null || fB == null) ? 0.0f : ((Number) hVarA.c().b()).floatValue() - fB.floatValue();
            float fFloatValue2 = (hVarE == null || fC == null) ? 0.0f : ((Number) hVarE.c().b()).floatValue() - fC.floatValue();
            if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                int iB0 = this.f3202r.B0(this.f3201q.d());
                q2.t tVar = (q2.t) this.f3202r.d0().b(this.f3202r.f3174p);
                if (tVar != null) {
                    x xVar = this.f3202r;
                    try {
                        g4.k0 k0Var = xVar.f3176r;
                        if (k0Var != null) {
                            k0Var.j0(xVar.O(tVar));
                            y8.n0 n0Var = y8.n0.f23721a;
                        }
                    } catch (IllegalStateException unused) {
                        y8.n0 n0Var2 = y8.n0.f23721a;
                    }
                }
                q2.t tVar2 = (q2.t) this.f3202r.d0().b(this.f3202r.f3175q);
                if (tVar2 != null) {
                    x xVar2 = this.f3202r;
                    try {
                        g4.k0 k0Var2 = xVar2.f3177s;
                        if (k0Var2 != null) {
                            k0Var2.j0(xVar2.O(tVar2));
                            y8.n0 n0Var3 = y8.n0.f23721a;
                        }
                    } catch (IllegalStateException unused2) {
                        y8.n0 n0Var4 = y8.n0.f23721a;
                    }
                }
                this.f3202r.h0().invalidate();
                q2.t tVar3 = (q2.t) this.f3202r.d0().b(iB0);
                if (tVar3 != null && (rVarB = tVar3.b()) != null && (n0VarS = rVarB.s()) != null) {
                    x xVar3 = this.f3202r;
                    if (hVarA != null) {
                        xVar3.f3179u.r(iB0, hVarA);
                    }
                    if (hVarE != null) {
                        xVar3.f3180v.r(iB0, hVarE);
                    }
                    xVar3.o0(n0VarS);
                }
            }
            if (hVarA != null) {
                this.f3201q.g((Float) hVarA.c().b());
            }
            if (hVarE != null) {
                this.f3201q.h((Float) hVarE.c().b());
            }
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class j extends m9.v implements l9.l {
        final x q;

        j(x owner) {
            super(1);
            this.q = owner;
        }

        public final void a(__NativeAlias_g4_7ca6ee g4Var) {
            this.q.z0(g4Var);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((__NativeAlias_g4_7ca6ee) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class k extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final k f3204q = new k();

        k() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean a(j2.n0 n0Var) {
            q2.k kVarC = n0Var.c();
            boolean z10 = false;
            if (kVarC != null && kVarC.x()) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
        @Override
        public Object m(Object obj) {
            return a((j2.n0) obj);
        }

    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class l extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final l f3205q = new l();

        l() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean a(j2.n0 n0Var) {
            return Boolean.valueOf(n0Var.s0().p(j2.__NativeAlias_j1_bf2635.a(8)));
        }
        @Override
        public Object m(Object obj) {
            return a((j2.n0) obj);
        }

    }

    public x(AndroidComposeView androidComposeView) {
        this.f3162d = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        m9.t.c(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f3165g = accessibilityManager;
        this.f3167i = 100L;
        this.f3168j = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: androidx.compose.ui.platform.u
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z10) {
                x.a0(x.this, z10);
            }
        };
        this.f3169k = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: androidx.compose.ui.platform.v
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                x.V0(x.this, z10);
            }
        };
        this.f3170l = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f3172n = new Handler(Looper.getMainLooper());
        this.f3173o = new e();
        this.f3174p = IntCompanionObject.MIN_VALUE;
        this.f3175q = IntCompanionObject.MIN_VALUE;
        this.f3179u = new p.f0(0, 1, null);
        this.f3180v = new p.f0(0, 1, null);
        this.f3181w = new p.f1(0, 1, null);
        this.f3182x = new p.f1(0, 1, null);
        this.f3183y = -1;
        this.A = new p.b(0, 1, null);
        this.B = qc.g.b(1, null, null, 6, null);
        this.C = true;
        this.E = p.n.b();
        this.F = new p.g0(0, 1, null);
        this.G = new p.d0(0, 1, null);
        this.H = new p.d0(0, 1, null);
        this.I = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.J = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.K = new b3.u();
        this.L = p.n.c();
        this.M = new h4(androidComposeView.getSemanticsOwner().d(), p.n.b());
        this.O = p.j.a();
        androidComposeView.addOnAttachStateChangeListener(new a(this));
        this.P = new Runnable() { // from class: androidx.compose.ui.platform.w
            @Override // java.lang.Runnable
            public final void run() {
                x.A0(x.this);
            }
        };
        this.Q = new ArrayList();
        this.R = new j(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(x xVar) {
        Trace.beginSection("measureAndLayout");
        try {
            j2.s1.c(xVar.f3162d, false, 1, null);
            y8.n0 n0Var = y8.n0.f23721a;
            Trace.endSection();
            Trace.beginSection("checkForSemanticsChanges");
            try {
                xVar.S();
                Trace.endSection();
                xVar.N = false;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B0(int i10) {
        if (i10 == this.f3162d.getSemanticsOwner().d().q()) {
            return -1;
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0094 A[LOOP:1: B:15:0x0054->B:28:0x0094, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0097 A[EDGE_INSN: B:44:0x0097->B:29:0x0097 BREAK  A[LOOP:1: B:15:0x0054->B:28:0x0094], SYNTHETIC] */
    private final void C0(q2.r rVar, h4 h4Var) {
        p.g0 g0VarB = p.p.b();
        List listV = rVar.v();
        int size = listV.size();
        for (int i10 = 0; i10 < size; i10++) {
            q2.r rVar2 = (q2.r) listV.get(i10);
            if (d0().a(rVar2.q())) {
                if (!h4Var.a().a(rVar2.q())) {
                    o0(rVar.s());
                    return;
                }
                g0VarB.g(rVar2.q());
            }
        }
        p.g0 g0VarA = h4Var.a();
        int[] iArr = g0VarA.f15345b;
        long[] jArr = g0VarA.f15344a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i11 != length) {
                        break;
                    }
                    i11++;
                } else {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128 && !g0VarB.a(iArr[(i11 << 3) + i13])) {
                            o0(rVar.s());
                            return;
                        }
                        j10 >>= 8;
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
        }
        List listV2 = rVar.v();
        int size2 = listV2.size();
        for (int i14 = 0; i14 < size2; i14++) {
            q2.r rVar3 = (q2.r) listV2.get(i14);
            h4 h4Var2 = (h4) this.L.b(rVar3.q());
            if (h4Var2 != null && d0().a(rVar3.q())) {
                C0(rVar3, h4Var2);
            }
        }
    }

    private final boolean D0(AccessibilityEvent accessibilityEvent) {
        if (!l0()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f3178t = true;
        }
        try {
            return ((Boolean) this.f3164f.m(accessibilityEvent)).booleanValue();
        } finally {
            this.f3178t = false;
        }
    }

    private final boolean E0(int i10, int i11, Integer num, List list) {
        if (i10 == Integer.MIN_VALUE || !l0()) {
            return false;
        }
        AccessibilityEvent accessibilityEventU = U(i10, i11);
        if (num != null) {
            accessibilityEventU.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventU.setContentDescription(h3.a.d(list, ",", null, null, 0, null, null, 62, null));
        }
        return D0(accessibilityEventU);
    }

    static /* synthetic */ boolean F0(x xVar, int i10, int i11, Integer num, List list, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            num = null;
        }
        if ((i12 & 8) != 0) {
            list = null;
        }
        return xVar.E0(i10, i11, num, list);
    }

    private final void G0(int i10, int i11, String str) {
        AccessibilityEvent accessibilityEventU = U(B0(i10), 32);
        accessibilityEventU.setContentChangeTypes(i11);
        if (str != null) {
            accessibilityEventU.getText().add(str);
        }
        D0(accessibilityEventU);
    }

    private final void H0(int i10) {
        f fVar = this.D;
        if (fVar != null) {
            if (i10 != fVar.d().q()) {
                return;
            }
            if (SystemClock.uptimeMillis() - fVar.f() <= 1000) {
                AccessibilityEvent accessibilityEventU = U(B0(fVar.d().q()), 131072);
                accessibilityEventU.setFromIndex(fVar.b());
                accessibilityEventU.setToIndex(fVar.e());
                accessibilityEventU.setAction(fVar.a());
                accessibilityEventU.setMovementGranularity(fVar.c());
                accessibilityEventU.getText().add(e0(fVar.d()));
                D0(accessibilityEventU);
            }
        }
        this.D = null;
    }

    /* JADX WARN: Code duplicated, block: B:204:0x0654  */
    /*  JADX ERROR: NullPointerException in pass: ProcessVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getUseList()" because "ssaVar" is null
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:93)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    private final void I0(p.m r53) {
        /*
            Method dump skipped, instruction units count: 1708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x.I0(p.m):void");
    }

    private final void J0(j2.n0 n0Var, p.g0 g0Var) {
        q2.k kVarC;
        j2.n0 n0VarP;
        if (n0Var.f() && !this.f3162d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(n0Var)) {
            if (!n0Var.s0().p(j2.__NativeAlias_j1_bf2635.a(8))) {
                n0Var = y.p(n0Var, l.f3205q);
            }
            if (n0Var == null || (kVarC = n0Var.c()) == null) {
                return;
            }
            if (!kVarC.x() && (n0VarP = y.p(n0Var, k.f3204q)) != null) {
                n0Var = n0VarP;
            }
            int iV = n0Var.v();
            if (g0Var.g(iV)) {
                F0(this, B0(iV), 2048, 1, null, 8, null);
            }
        }
    }

    private final void K0(j2.n0 n0Var) {
        if (n0Var.f() && !this.f3162d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(n0Var)) {
            int iV = n0Var.v();
            q2.h hVar = (q2.h) this.f3179u.b(iV);
            q2.h hVar2 = (q2.h) this.f3180v.b(iV);
            if (hVar == null && hVar2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventU = U(iV, 4096);
            if (hVar != null) {
                accessibilityEventU.setScrollX((int) ((Number) hVar.c().b()).floatValue());
                accessibilityEventU.setMaxScrollX((int) ((Number) hVar.a().b()).floatValue());
            }
            if (hVar2 != null) {
                accessibilityEventU.setScrollY((int) ((Number) hVar2.c().b()).floatValue());
                accessibilityEventU.setMaxScrollY((int) ((Number) hVar2.a().b()).floatValue());
            }
            D0(accessibilityEventU);
        }
    }

    private final boolean L0(q2.r rVar, int i10, int i11, boolean z10) {
        String strE0;
        q2.k kVarY = rVar.y();
        q2.j jVar = q2.j.f16671a;
        if (kVarY.j(jVar.x()) && y.n(rVar)) {
            l9.q qVar = (l9.q) ((q2.a) rVar.y().r(jVar.x())).a();
            if (qVar != null) {
                return ((Boolean) qVar.l(Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10))).booleanValue();
            }
            return false;
        }
        if ((i10 == i11 && i11 == this.f3183y) || (strE0 = e0(rVar)) == null) {
            return false;
        }
        if (i10 < 0 || i10 != i11 || i11 > strE0.length()) {
            i10 = -1;
        }
        this.f3183y = i10;
        boolean z11 = strE0.length() > 0;
        D0(X(B0(rVar.q()), z11 ? Integer.valueOf(this.f3183y) : null, z11 ? Integer.valueOf(this.f3183y) : null, z11 ? Integer.valueOf(strE0.length()) : null, strE0));
        H0(rVar.q());
        return true;
    }

    private final void M0(q2.r rVar, g4.k0 k0Var) {
        q2.k kVarY = rVar.y();
        q2.w wVar = q2.w.f16720a;
        if (kVarY.j(wVar.h())) {
            k0Var.r0(true);
            k0Var.v0((CharSequence) q2.l.a(rVar.y(), wVar.h()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(int i10, g4.k0 k0Var, String str, Bundle bundle) {
        q2.r rVarB;
        Region regionS0;
        float[] fArrR0;
        Rect rectQ0;
        q2.t tVar = (q2.t) d0().b(i10);
        if (tVar == null || (rVarB = tVar.b()) == null) {
            return;
        }
        String strE0 = e0(rVarB);
        if (m9.t.a(str, this.I)) {
            int iE = this.G.e(i10, -1);
            if (iE != -1) {
                k0Var.u().putInt(str, iE);
                return;
            }
            return;
        }
        if (m9.t.a(str, this.J)) {
            int iE2 = this.H.e(i10, -1);
            if (iE2 != -1) {
                k0Var.u().putInt(str, iE2);
                return;
            }
            return;
        }
        if (rVarB.y().j(q2.j.f16671a.i()) && bundle != null && m9.t.a(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i11 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i12 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i12 > 0 && i11 >= 0) {
                if (i11 < (strE0 != null ? strE0.length() : IntCompanionObject.MAX_VALUE)) {
                    t2.s2 s2VarC = i4.c(rVarB.y());
                    if (s2VarC == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i13 = 0; i13 < i12; i13++) {
                        int i14 = i11 + i13;
                        if (i14 >= s2VarC.l().j().length()) {
                            arrayList.add(null);
                        } else {
                            arrayList.add(T0(rVarB, s2VarC.d(i14)));
                        }
                    }
                    k0Var.u().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        q2.k kVarY = rVarB.y();
        q2.w wVar = q2.w.f16720a;
        if (kVarY.j(wVar.G()) && bundle != null && m9.t.a(str, "androidx.compose.ui.semantics.testTag")) {
            String str2 = (String) q2.l.a(rVarB.y(), wVar.G());
            if (str2 != null) {
                k0Var.u().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (m9.t.a(str, "androidx.compose.ui.semantics.id")) {
            k0Var.u().putInt(str, rVarB.q());
            return;
        }
        if (m9.t.a(str, "androidx.compose.ui.semantics.shapeType")) {
            r1.v3 v3Var = (r1.v3) q2.l.a(rVarB.y(), wVar.E());
            if (v3Var != null) {
                r1.e3 e3VarW = W(v3Var, rVarB);
                if (e3VarW instanceof r1.e3.b) {
                    k0Var.u().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    k0Var.u().putParcelable("androidx.compose.ui.semantics.shapeRect", Q0(e3VarW));
                    return;
                } else if (e3VarW instanceof r1.e3.c) {
                    k0Var.u().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    k0Var.u().putParcelable("androidx.compose.ui.semantics.shapeRect", Q0(e3VarW));
                    k0Var.u().putFloatArray("androidx.compose.ui.semantics.shapeCorners", R0(e3VarW));
                    return;
                } else {
                    if (!(e3VarW instanceof r1.e3.a)) {
                        throw new y8.t();
                    }
                    k0Var.u().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    k0Var.u().putParcelable("androidx.compose.ui.semantics.shapeRegion", S0(e3VarW));
                    return;
                }
            }
            return;
        }
        if (m9.t.a(str, "androidx.compose.ui.semantics.shapeRect")) {
            r1.v3 v3Var2 = (r1.v3) q2.l.a(rVarB.y(), wVar.E());
            if (v3Var2 == null || (rectQ0 = Q0(W(v3Var2, rVarB))) == null) {
                return;
            }
            k0Var.u().putParcelable("androidx.compose.ui.semantics.shapeRect", rectQ0);
            return;
        }
        if (m9.t.a(str, "androidx.compose.ui.semantics.shapeCorners")) {
            r1.v3 v3Var3 = (r1.v3) q2.l.a(rVarB.y(), wVar.E());
            if (v3Var3 == null || (fArrR0 = R0(W(v3Var3, rVarB))) == null) {
                return;
            }
            k0Var.u().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrR0);
            return;
        }
        if (m9.t.a(str, "androidx.compose.ui.semantics.shapeRegion")) {
            r1.v3 v3Var4 = (r1.v3) q2.l.a(rVarB.y(), wVar.E());
            if (v3Var4 == null || (regionS0 = S0(W(v3Var4, rVarB))) == null) {
                return;
            }
            k0Var.u().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionS0);
            return;
        }
        p.a1 a1VarS = rVarB.y().s();
        if (a1VarS == null) {
            return;
        }
        Object[] objArr = a1VarS.f15256b;
        long[] jArr = a1VarS.f15255a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j10 = jArr[i15];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i16 = 8 - ((~(i15 - length)) >>> 31);
                for (int i17 = 0; i17 < i16; i17++) {
                    if ((255 & j10) < 128) {
                        q2.a0 a0Var = (q2.a0) objArr[(i15 << 3) + i17];
                        String strA = a0Var.a();
                        if (m9.t.a(strA, str)) {
                            Object objA = q2.l.a(rVarB.y(), a0Var);
                            if (objA instanceof Serializable) {
                                k0Var.u().putSerializable(strA, (Serializable) objA);
                            } else {
                                if (!(objA instanceof Parcelable)) {
                                    throw new IllegalStateException("Accessibility extra values must be either Serializable or Parcelable.");
                                }
                                k0Var.u().putParcelable(strA, (Parcelable) objA);
                            }
                        } else {
                            continue;
                        }
                    }
                    j10 >>= 8;
                }
                if (i16 != 8) {
                    return;
                }
            }
            if (i15 == length) {
                return;
            } else {
                i15++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect O(q2.t tVar) {
        f3.r rVarA = tVar.a();
        AndroidComposeView androidComposeView = this.f3162d;
        float f10 = rVarA.f();
        long jO = androidComposeView.o(q1.e.e((((long) Float.floatToRawIntBits(rVarA.h())) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32)));
        long jO2 = this.f3162d.o(q1.e.e((((long) Float.floatToRawIntBits(rVarA.g())) << 32) | (((long) Float.floatToRawIntBits(rVarA.d())) & 4294967295L)));
        int i10 = (int) (jO >> 32);
        int i11 = (int) (jO2 >> 32);
        int i12 = (int) (jO & 4294967295L);
        int i13 = (int) (jO2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.floor(Math.min(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))));
    }

    private final void O0(q2.r rVar, g4.k0 k0Var) {
        t2.e eVarS = y.s(rVar);
        k0Var.S0(eVarS != null ? U0(eVarS) : null);
    }

    private final Rect P0(q1.g gVar) {
        return new Rect((int) gVar.h(), (int) gVar.k(), (int) gVar.i(), (int) gVar.e());
    }

    private final Rect Q0(r1.e3 e3Var) {
        if ((e3Var instanceof r1.e3.b) || (e3Var instanceof r1.e3.c)) {
            return P0(e3Var.a());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    private final boolean R(p.m mVar, boolean z10, int i10, long j10) {
        q2.a0 a0VarL;
        q2.h hVar;
        if (q1.e.j(j10, q1.e.f16606b.b()) || (((9223372034707292159L & j10) + 36028792732385279L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        if (z10) {
            a0VarL = q2.w.f16720a.M();
        } else {
            if (z10) {
                throw new y8.t();
            }
            a0VarL = q2.w.f16720a.l();
        }
        Object[] objArr = mVar.f15327c;
        long[] jArr = mVar.f15325a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i11 = 0;
        boolean z11 = false;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((j11 & 255) < 128) {
                        q2.t tVar = (q2.t) objArr[(i11 << 3) + i13];
                        if (f3.s.c(tVar.a()).b(j10) && (hVar = (q2.h) q2.l.a(tVar.b().y(), a0VarL)) != null) {
                            int i14 = hVar.b() ? -i10 : i10;
                            if (i10 == 0 && hVar.b()) {
                                i14 = -1;
                            }
                            if (i14 < 0) {
                                if (((Number) hVar.c().b()).floatValue() > 0.0f) {
                                    z11 = true;
                                }
                            } else if (((Number) hVar.c().b()).floatValue() < ((Number) hVar.a().b()).floatValue()) {
                                z11 = true;
                            }
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return z11;
                }
            }
            if (i11 == length) {
                return z11;
            }
            i11++;
        }
    }

    private final float[] R0(r1.e3 e3Var) {
        if (!(e3Var instanceof r1.e3.c)) {
            return null;
        }
        r1.e3.c cVar = (r1.e3.c) e3Var;
        return new float[]{Float.intBitsToFloat((int) (cVar.b().h() >> 32)), Float.intBitsToFloat((int) (cVar.b().h() & 4294967295L)), Float.intBitsToFloat((int) (cVar.b().i() >> 32)), Float.intBitsToFloat((int) (cVar.b().i() & 4294967295L)), Float.intBitsToFloat((int) (cVar.b().c() >> 32)), Float.intBitsToFloat((int) (cVar.b().c() & 4294967295L)), Float.intBitsToFloat((int) (cVar.b().b() >> 32)), Float.intBitsToFloat((int) (cVar.b().b() & 4294967295L))};
    }

    private final void S() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (l0()) {
                C0(this.f3162d.getSemanticsOwner().d(), this.M);
            }
            y8.n0 n0Var = y8.n0.f23721a;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                I0(d0());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    Z0();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    private final Region S0(r1.e3 e3Var) {
        if (!(e3Var instanceof r1.e3.a)) {
            return null;
        }
        r1.e3.a aVar = (r1.e3.a) e3Var;
        Region region = new Region(P0(aVar.a()));
        Region region2 = new Region();
        Object j3VarB = aVar.a();
        if (!(j3VarB instanceof r1.r0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        region2.setPath(((r1.r0) j3VarB).r(), region);
        return region2;
    }

    private final boolean T(int i10) {
        if (!j0(i10)) {
            return false;
        }
        this.f3174p = IntCompanionObject.MIN_VALUE;
        this.f3176r = null;
        this.f3162d.invalidate();
        F0(this, i10, Character.MIN_SUPPLEMENTARY_CODE_POINT, null, null, 12, null);
        return true;
    }

    private final RectF T0(q2.r rVar, q1.g gVar) {
        if (rVar == null) {
            return null;
        }
        q1.g gVarR = gVar.r(rVar.u());
        q1.g gVarK = rVar.k();
        q1.g gVarN = gVarR.p(gVarK) ? gVarR.n(gVarK) : null;
        if (gVarN == null) {
            return null;
        }
        AndroidComposeView androidComposeView = this.f3162d;
        float fH = gVarN.h();
        long jO = androidComposeView.o(q1.e.e((((long) Float.floatToRawIntBits(gVarN.k())) & 4294967295L) | (((long) Float.floatToRawIntBits(fH)) << 32)));
        long jO2 = this.f3162d.o(q1.e.e((((long) Float.floatToRawIntBits(gVarN.i())) << 32) | (((long) Float.floatToRawIntBits(gVarN.e())) & 4294967295L)));
        int i10 = (int) (jO >> 32);
        int i11 = (int) (jO2 >> 32);
        int i12 = (int) (jO & 4294967295L);
        int i13 = (int) (jO2 & 4294967295L);
        return new RectF(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), Math.min(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13)), Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), Math.max(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13)));
    }

    private final AccessibilityEvent U(int i10, int i11) {
        q2.t tVar;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        accessibilityEventObtain.setPackageName(this.f3162d.getContext().getPackageName());
        accessibilityEventObtain.setSource(this.f3162d, i10);
        if (l0() && (tVar = (q2.t) d0().b(i10)) != null) {
            q2.k kVarY = tVar.b().y();
            q2.w wVar = q2.w.f16720a;
            accessibilityEventObtain.setPassword(kVarY.j(wVar.z()));
            g4.b.b(accessibilityEventObtain, m9.t.a(q2.l.a(tVar.b().y(), wVar.s()), Boolean.TRUE));
        }
        return accessibilityEventObtain;
    }

    private final SpannableString U0(t2.e eVar) {
        return (SpannableString) X0(b3.a.b(eVar, this.f3162d.getDensity(), this.f3162d.getFontFamilyResolver(), this.K), 100000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final g4.k0 V(int i10) {
        androidx.lifecycle.p pVarA;
        androidx.lifecycle.l lVarW;
        AndroidComposeView.b viewTreeOwners = this.f3162d.getViewTreeOwners();
        if (((viewTreeOwners == null || (pVarA = viewTreeOwners.a()) == null || (lVarW = pVarA.w()) == null) ? null : lVarW.b()) == androidx.lifecycle.l.b.DESTROYED) {
            return Z();
        }
        q2.t tVar = (q2.t) d0().b(i10);
        if (tVar == null) {
            return Z();
        }
        q2.r rVarB = tVar.b();
        boolean zA = m9.t.a(q2.l.a(rVarB.p(), q2.w.f16720a.s()), Boolean.TRUE);
        if (zA && !m0()) {
            return null;
        }
        g4.k0 k0VarY = g4.k0.Y();
        k0VarY.e0(zA);
        if (i10 == -1) {
            ViewParent parentForAccessibility = this.f3162d.getParentForAccessibility();
            k0VarY.H0(parentForAccessibility instanceof View ? (View) parentForAccessibility : null);
        } else {
            q2.r rVarT = rVarB.t();
            Integer numValueOf = rVarT != null ? Integer.valueOf(rVarT.q()) : null;
            if (numValueOf == null) {
                g2.a.c("semanticsNode " + i10 + " has null parent");
                throw new y8.k();
            }
            int iIntValue = numValueOf.intValue();
            k0VarY.I0(this.f3162d, iIntValue != this.f3162d.getSemanticsOwner().d().q() ? iIntValue : -1);
        }
        k0VarY.Q0(this.f3162d, i10);
        k0VarY.j0(O(tVar));
        u0(i10, k0VarY, rVarB);
        return k0VarY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V0(x xVar, boolean z10) {
        xVar.f3170l = xVar.f3165g.getEnabledAccessibilityServiceList(-1);
    }

    private final r1.e3 W(r1.v3 v3Var, q2.r rVar) {
        return v3Var.a(f3.u.c(rVar.w()), rVar.r().getLayoutDirection(), this.f3162d.getDensity());
    }

    private final boolean W0(q2.r rVar, int i10, boolean z10, boolean z11) {
        int iC0;
        int i11;
        int iQ = rVar.q();
        Integer num = this.f3184z;
        if (num == null || iQ != num.intValue()) {
            this.f3183y = -1;
            this.f3184z = Integer.valueOf(rVar.q());
        }
        String strE0 = e0(rVar);
        boolean z12 = false;
        if (strE0 != null && strE0.length() != 0) {
            androidx.compose.ui.platform.g gVarF0 = f0(rVar, i10);
            if (gVarF0 == null) {
                return false;
            }
            int iB0 = b0(rVar);
            if (iB0 == -1) {
                iB0 = z10 ? 0 : strE0.length();
            }
            int[] iArrA = z10 ? gVarF0.a(iB0) : gVarF0.b(iB0);
            if (iArrA == null) {
                return false;
            }
            int i12 = iArrA[0];
            z12 = true;
            int i13 = iArrA[1];
            if (z11 && k0(rVar)) {
                iC0 = c0(rVar);
                if (iC0 == -1) {
                    iC0 = z10 ? i12 : i13;
                }
                i11 = z10 ? i13 : i12;
            } else {
                iC0 = z10 ? i13 : i12;
                i11 = iC0;
            }
            this.D = new f(rVar, z10 ? Spliterator.NONNULL : ConstantsKt.MINIMUM_BLOCK_SIZE, i10, i12, i13, SystemClock.uptimeMillis());
            L0(rVar, iC0, i11, true);
        }
        return z12;
    }

    private final AccessibilityEvent X(int i10, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventU = U(i10, ConstantsKt.DEFAULT_BUFFER_SIZE);
        if (num != null) {
            accessibilityEventU.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventU.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventU.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventU.getText().add(charSequence);
        }
        return accessibilityEventU;
    }

    private final CharSequence X0(CharSequence charSequence, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("size should be greater than 0");
        }
        if (charSequence == null || charSequence.length() == 0 || charSequence.length() <= i10) {
            return charSequence;
        }
        int i11 = i10 - 1;
        if (Character.isHighSurrogate(charSequence.charAt(i11)) && Character.isLowSurrogate(charSequence.charAt(i10))) {
            i10 = i11;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(0, i10);
        m9.t.c(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return charSequenceSubSequence;
    }

    private final void Y0(int i10) {
        int i11 = this.f3163e;
        if (i11 == i10) {
            return;
        }
        this.f3163e = i10;
        F0(this, i10, Uuid.SIZE_BITS, null, null, 12, null);
        F0(this, i11, Spliterator.NONNULL, null, null, 12, null);
    }

    private final g4.k0 Z() {
        if (this.f3165g.isEnabled()) {
            return null;
        }
        return g4.k0.Y();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0150 A[LOOP:2: B:39:0x00da->B:54:0x0150, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0159 A[EDGE_INSN: B:64:0x0159->B:55:0x0159 BREAK  A[LOOP:2: B:39:0x00da->B:54:0x0150], SYNTHETIC] */
    private final void Z0() {
        long j10;
        long j11;
        long j12;
        long j13;
        q2.k kVarB;
        p.g0 g0Var = new p.g0(0, 1, null);
        p.g0 g0Var2 = this.F;
        int[] iArr = g0Var2.f15345b;
        long[] jArr = g0Var2.f15344a;
        int length = jArr.length - 2;
        long j14 = 128;
        long j15 = 255;
        char c10 = 7;
        long j16 = -9187201950435737472L;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j17 = jArr[i10];
                int[] iArr2 = iArr;
                if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j17 & j15) < j14) {
                            j12 = j14;
                            int i13 = iArr2[(i10 << 3) + i12];
                            q2.t tVar = (q2.t) d0().b(i13);
                            q2.r rVarB = tVar != null ? tVar.b() : null;
                            if (rVarB != null) {
                                j13 = j15;
                                if (!rVarB.y().j(q2.w.f16720a.y())) {
                                }
                            } else {
                                j13 = j15;
                            }
                            g0Var.g(i13);
                            h4 h4Var = (h4) this.L.b(i13);
                            G0(i13, 32, (h4Var == null || (kVarB = h4Var.b()) == null) ? null : (String) q2.l.a(kVarB, q2.w.f16720a.y()));
                        } else {
                            j12 = j14;
                            j13 = j15;
                        }
                        j17 >>= 8;
                        i12++;
                        j14 = j12;
                        j15 = j13;
                    }
                    j10 = j14;
                    j11 = j15;
                    if (i11 != 8) {
                        break;
                    }
                } else {
                    j10 = j14;
                    j11 = j15;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                iArr = iArr2;
                j14 = j10;
                j15 = j11;
            }
        } else {
            j10 = 128;
            j11 = 255;
        }
        this.F.s(g0Var);
        this.L.g();
        p.m mVarD0 = d0();
        int[] iArr3 = mVarD0.f15326b;
        Object[] objArr = mVarD0.f15327c;
        long[] jArr2 = mVarD0.f15325a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i14 = 0;
            while (true) {
                long j18 = jArr2[i14];
                if ((((~j18) << c10) & j18 & j16) != j16) {
                    int i15 = 8 - ((~(i14 - length2)) >>> 31);
                    for (int i16 = 0; i16 < i15; i16++) {
                        if ((j18 & j11) < j10) {
                            int i17 = (i14 << 3) + i16;
                            int i18 = iArr3[i17];
                            q2.t tVar2 = (q2.t) objArr[i17];
                            q2.k kVarY = tVar2.b().y();
                            q2.w wVar = q2.w.f16720a;
                            if (kVarY.j(wVar.y()) && this.F.g(i18)) {
                                G0(i18, 16, (String) tVar2.b().y().r(wVar.y()));
                            }
                            this.L.r(i18, new h4(tVar2.b(), d0()));
                        }
                        j18 >>= 8;
                    }
                    if (i15 != 8) {
                        break;
                    }
                    if (i14 != length2) {
                        break;
                    }
                    i14++;
                    c10 = 7;
                    j16 = -9187201950435737472L;
                } else if (i14 != length2) {
                    break;
                } else {
                    i14++;
                    c10 = 7;
                    j16 = -9187201950435737472L;
                }
            }
        }
        this.M = new h4(this.f3162d.getSemanticsOwner().d(), d0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(x xVar, boolean z10) {
        xVar.f3170l = z10 ? xVar.f3165g.getEnabledAccessibilityServiceList(-1) : z8.u.l();
    }

    private final int b0(q2.r rVar) {
        q2.k kVarY = rVar.y();
        q2.w wVar = q2.w.f16720a;
        return (kVarY.j(wVar.d()) || !rVar.y().j(wVar.I())) ? this.f3183y : t2.v2.i(((t2.v2) rVar.y().r(wVar.I())).r());
    }

    private final int c0(q2.r rVar) {
        q2.k kVarY = rVar.y();
        q2.w wVar = q2.w.f16720a;
        return (kVarY.j(wVar.d()) || !rVar.y().j(wVar.I())) ? this.f3183y : t2.v2.n(((t2.v2) rVar.y().r(wVar.I())).r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p.m d0() {
        if (this.C) {
            this.C = false;
            this.E = q2.v.a(this.f3162d.getSemanticsOwner(), -1);
            if (l0()) {
                y.w(this.E, this.G, this.H, this.f3162d.getContext().getResources());
            }
        }
        return this.E;
    }

    private final String e0(q2.r rVar) {
        t2.e eVar;
        if (rVar == null) {
            return null;
        }
        q2.k kVarY = rVar.y();
        q2.w wVar = q2.w.f16720a;
        if (kVarY.j(wVar.d())) {
            return h3.a.d((List) rVar.y().r(wVar.d()), ",", null, null, 0, null, null, 62, null);
        }
        if (rVar.y().j(wVar.g())) {
            t2.e eVarG0 = g0(rVar.y());
            if (eVarG0 != null) {
                return eVarG0.h();
            }
            return null;
        }
        List list = (List) q2.l.a(rVar.y(), wVar.H());
        if (list == null || (eVar = (t2.e) z8.u.d0(list)) == null) {
            return null;
        }
        return eVar.h();
    }

    private final androidx.compose.ui.platform.g f0(q2.r rVar, int i10) {
        String strE0;
        t2.s2 s2VarC;
        if (rVar == null || (strE0 = e0(rVar)) == null || strE0.length() == 0) {
            return null;
        }
        if (i10 == 1) {
            androidx.compose.ui.platform.c cVarA = androidx.compose.ui.platform.c.f2758d.a(this.f3162d.getContext().getResources().getConfiguration().locale);
            cVarA.e(strE0);
            return cVarA;
        }
        if (i10 == 2) {
            androidx.compose.ui.platform.h hVarA = androidx.compose.ui.platform.h.f2886d.a(this.f3162d.getContext().getResources().getConfiguration().locale);
            hVarA.e(strE0);
            return hVarA;
        }
        if (i10 != 4) {
            if (i10 == 8) {
                androidx.compose.ui.platform.f fVarA = androidx.compose.ui.platform.f.f2863c.a();
                fVarA.e(strE0);
                return fVarA;
            }
            if (i10 != 16) {
                return null;
            }
        }
        if (!rVar.y().j(q2.j.f16671a.i()) || (s2VarC = i4.c(rVar.y())) == null) {
            return null;
        }
        if (i10 == 4) {
            androidx.compose.ui.platform.d dVarA = androidx.compose.ui.platform.d.f2835d.a();
            dVarA.j(strE0, s2VarC);
            return dVarA;
        }
        androidx.compose.ui.platform.e eVarA = androidx.compose.ui.platform.e.f2851f.a();
        eVarA.j(strE0, s2VarC, rVar);
        return eVarA;
    }

    private final t2.e g0(q2.k kVar) {
        return (t2.e) q2.l.a(kVar, q2.w.f16720a.g());
    }

    private final boolean j0(int i10) {
        return this.f3174p == i10;
    }

    private final boolean k0(q2.r rVar) {
        q2.k kVarY = rVar.y();
        q2.w wVar = q2.w.f16720a;
        return !kVarY.j(wVar.d()) && rVar.y().j(wVar.g());
    }

    private final boolean m0() {
        Boolean bool = this.f3171m;
        if (m9.t.a(bool, Boolean.TRUE)) {
            return true;
        }
        if (m9.t.a(bool, Boolean.FALSE)) {
            return false;
        }
        return g4.c.b(this.f3165g);
    }

    private final boolean n0() {
        if (this.f3166h) {
            return true;
        }
        return this.f3165g.isEnabled() && this.f3165g.isTouchExplorationEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o0(j2.n0 n0Var) {
        if (this.A.add(n0Var)) {
            this.B.n(y8.n0.f23721a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x01b6 -> B:100:0x01b7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:100:0x01b7
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final boolean r0(int r20, int r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instruction units count: 1972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x.r0(int, int, android.os.Bundle):boolean");
    }

    private static final boolean s0(q2.h hVar, float f10) {
        if (f10 >= 0.0f || ((Number) hVar.c().b()).floatValue() <= 0.0f) {
            return f10 > 0.0f && ((Number) hVar.c().b()).floatValue() < ((Number) hVar.a().b()).floatValue();
        }
        return true;
    }

    private static final float t0(float f10, float f11) {
        if (Math.signum(f10) == Math.signum(f11)) {
            return Math.abs(f10) < Math.abs(f11) ? f10 : f11;
        }
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x035f  */
    /* JADX WARN: Code duplicated, block: B:229:0x05bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:230:0x05c1 A[LOOP:2: B:215:0x0575->B:230:0x05c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:359:0x05c6 A[EDGE_INSN: B:359:0x05c6->B:231:0x05c6 BREAK  A[LOOP:2: B:215:0x0575->B:230:0x05c1], SYNTHETIC] */
    private final void u0(int i10, g4.k0 k0Var, q2.r rVar) {
        View viewD;
        String strA;
        boolean z10;
        boolean zBooleanValue;
        q2.r rVarB;
        q2.k kVarP;
        Resources resources = this.f3162d.getContext().getResources();
        k0Var.m0("android.view.View");
        q2.k kVarY = rVar.y();
        q2.w wVar = q2.w.f16720a;
        if (kVarY.j(wVar.g())) {
            k0Var.m0("android.widget.EditText");
        }
        if (rVar.y().j(wVar.H())) {
            k0Var.m0("android.widget.TextView");
        }
        q2.f fVar = (q2.f) q2.l.a(rVar.y(), wVar.B());
        if (fVar != null) {
            fVar.p();
            if (rVar.z() || rVar.v().isEmpty()) {
                q2.f.a aVar = q2.f.f16645b;
                if (q2.f.m(fVar.p(), aVar.h())) {
                    k0Var.L0(resources.getString(k1.t.f13192l));
                } else if (q2.f.m(fVar.p(), aVar.g())) {
                    k0Var.L0(resources.getString(k1.t.f13191k));
                } else {
                    String strE = i4.e(fVar.p());
                    if (!q2.f.m(fVar.p(), aVar.e()) || rVar.C() || rVar.y().x()) {
                        k0Var.m0(strE);
                    }
                }
            }
            y8.n0 n0Var = y8.n0.f23721a;
        }
        k0Var.F0(this.f3162d.getContext().getPackageName());
        k0Var.A0(q2.v.d(rVar));
        boolean zM0 = m0();
        List listV = rVar.v();
        int size = listV.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            q2.r rVar2 = (q2.r) listV.get(i12);
            if (d0().a(rVar2.q())) {
                androidx.appcompat.app.g0.a(this.f3162d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(rVar2.s()));
                if (rVar2.q() != -1) {
                    q2.t tVar = (q2.t) d0().b(rVar2.q());
                    boolean zA = (tVar == null || (rVarB = tVar.b()) == null || (kVarP = rVarB.p()) == null) ? false : m9.t.a(q2.l.a(kVarP, q2.w.f16720a.s()), Boolean.TRUE);
                    if (zM0 || !zA) {
                        k0Var.c(this.f3162d, rVar2.q());
                    }
                    this.O.p(rVar2.q(), i11);
                    i11++;
                }
            }
        }
        if (i10 == this.f3174p) {
            k0Var.f0(true);
            k0Var.b(g4.k0.a.f10691l);
        } else {
            k0Var.f0(false);
            k0Var.b(g4.k0.a.f10690k);
        }
        O0(rVar, k0Var);
        M0(rVar, k0Var);
        k0Var.R0(y.r(rVar, resources));
        k0Var.k0(y.q(rVar));
        q2.k kVarY2 = rVar.y();
        q2.w wVar2 = q2.w.f16720a;
        s2.a aVar2 = (s2.a) q2.l.a(kVarY2, wVar2.K());
        if (aVar2 != null) {
            if (aVar2 == s2.a.On) {
                k0Var.l0(true);
            } else if (aVar2 == s2.a.Off) {
                k0Var.l0(false);
            }
            y8.n0 n0Var2 = y8.n0.f23721a;
        }
        Boolean bool = (Boolean) q2.l.a(rVar.y(), wVar2.D());
        if (bool != null) {
            boolean zBooleanValue2 = bool.booleanValue();
            if (fVar == null ? false : q2.f.m(fVar.p(), q2.f.f16645b.h())) {
                k0Var.O0(zBooleanValue2);
            } else {
                k0Var.l0(zBooleanValue2);
            }
            y8.n0 n0Var3 = y8.n0.f23721a;
        }
        if (!rVar.y().x() || rVar.v().isEmpty()) {
            List list = (List) q2.l.a(rVar.y(), wVar2.d());
            k0Var.q0(list != null ? (String) z8.u.d0(list) : null);
        }
        String str = (String) q2.l.a(rVar.y(), wVar2.G());
        if (str != null) {
            q2.r rVarT = rVar;
            while (true) {
                if (rVarT == null) {
                    zBooleanValue = false;
                    break;
                }
                q2.k kVarY3 = rVarT.y();
                q2.x xVar = q2.x.f16760a;
                if (kVarY3.j(xVar.b())) {
                    zBooleanValue = ((Boolean) rVarT.y().r(xVar.b())).booleanValue();
                    break;
                }
                rVarT = rVarT.t();
            }
            if (zBooleanValue) {
                k0Var.X0(str);
            }
        }
        q2.k kVarY4 = rVar.y();
        q2.w wVar3 = q2.w.f16720a;
        if (((y8.n0) q2.l.a(kVarY4, wVar3.j())) != null) {
            k0Var.y0(true);
            y8.n0 n0Var4 = y8.n0.f23721a;
        }
        if (i10 != -1) {
            int iE = this.O.e(rVar.q(), -1);
            if (iE != -1) {
                k0Var.s0(iE);
                y8.n0 n0Var5 = y8.n0.f23721a;
            } else {
                Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
            }
        }
        k0Var.J0(rVar.y().j(wVar3.z()));
        k0Var.t0(rVar.y().j(wVar3.q()));
        Integer num = (Integer) q2.l.a(rVar.y(), wVar3.x());
        k0Var.D0(num != null ? num.intValue() : -1);
        k0Var.u0(y.n(rVar));
        k0Var.w0(rVar.y().j(wVar3.i()));
        if (k0Var.N()) {
            k0Var.x0(((Boolean) rVar.y().r(wVar3.i())).booleanValue());
            if (k0Var.O()) {
                k0Var.a(2);
                this.f3175q = i10;
            } else {
                k0Var.a(1);
            }
        }
        k0Var.Y0(!q2.v.c(rVar));
        androidx.appcompat.app.g0.a(q2.l.a(rVar.y(), wVar3.w()));
        k0Var.n0(false);
        q2.k kVarY5 = rVar.y();
        q2.j jVar = q2.j.f16671a;
        q2.a aVar3 = (q2.a) q2.l.a(kVarY5, jVar.l());
        if (aVar3 != null) {
            boolean zA2 = m9.t.a(q2.l.a(rVar.y(), wVar3.D()), Boolean.TRUE);
            q2.f.a aVar4 = q2.f.f16645b;
            if (fVar == null ? false : q2.f.m(fVar.p(), aVar4.h())) {
                z10 = true;
            } else if (fVar == null ? false : q2.f.m(fVar.p(), aVar4.f())) {
                z10 = true;
            } else {
                z10 = false;
            }
            k0Var.n0(!z10 || (z10 && !zA2));
            if (y.n(rVar) && k0Var.K()) {
                k0Var.b(new g4.k0.a(16, aVar3.b()));
            }
            y8.n0 n0Var6 = y8.n0.f23721a;
        }
        k0Var.C0(false);
        q2.a aVar5 = (q2.a) q2.l.a(rVar.y(), jVar.n());
        if (aVar5 != null) {
            k0Var.C0(true);
            if (y.n(rVar)) {
                k0Var.b(new g4.k0.a(32, aVar5.b()));
            }
            y8.n0 n0Var7 = y8.n0.f23721a;
        }
        q2.a aVar6 = (q2.a) q2.l.a(rVar.y(), jVar.c());
        if (aVar6 != null) {
            k0Var.b(new g4.k0.a(Spliterator.SUBSIZED, aVar6.b()));
            y8.n0 n0Var8 = y8.n0.f23721a;
        }
        if (y.n(rVar)) {
            q2.a aVar7 = (q2.a) q2.l.a(rVar.y(), jVar.y());
            if (aVar7 != null) {
                k0Var.b(new g4.k0.a(2097152, aVar7.b()));
                y8.n0 n0Var9 = y8.n0.f23721a;
            }
            q2.a aVar8 = (q2.a) q2.l.a(rVar.y(), jVar.m());
            if (aVar8 != null) {
                k0Var.b(new g4.k0.a(android.R.id.accessibilityActionImeEnter, aVar8.b()));
                y8.n0 n0Var10 = y8.n0.f23721a;
            }
            q2.a aVar9 = (q2.a) q2.l.a(rVar.y(), jVar.e());
            if (aVar9 != null) {
                k0Var.b(new g4.k0.a(Character.MIN_SUPPLEMENTARY_CODE_POINT, aVar9.b()));
                y8.n0 n0Var11 = y8.n0.f23721a;
            }
            q2.a aVar10 = (q2.a) q2.l.a(rVar.y(), jVar.s());
            if (aVar10 != null) {
                if (k0Var.O() && this.f3162d.getClipboardManager().b()) {
                    k0Var.b(new g4.k0.a(32768, aVar10.b()));
                }
                y8.n0 n0Var12 = y8.n0.f23721a;
            }
        }
        String strE0 = e0(rVar);
        if (!(strE0 == null || strE0.length() == 0)) {
            k0Var.T0(c0(rVar), b0(rVar));
            q2.a aVar11 = (q2.a) q2.l.a(rVar.y(), jVar.x());
            k0Var.b(new g4.k0.a(131072, aVar11 != null ? aVar11.b() : null));
            k0Var.a(Spliterator.NONNULL);
            k0Var.a(ConstantsKt.MINIMUM_BLOCK_SIZE);
            k0Var.E0(11);
            List list2 = (List) q2.l.a(rVar.y(), wVar3.d());
            if ((list2 == null || list2.isEmpty()) && rVar.y().j(jVar.i()) && !y.o(rVar)) {
                k0Var.E0(k0Var.w() | 20);
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("androidx.compose.ui.semantics.id");
            CharSequence charSequenceB = k0Var.B();
            if (!(charSequenceB == null || charSequenceB.length() == 0) && rVar.y().j(jVar.i())) {
                arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
            }
            if (rVar.y().j(wVar3.G())) {
                arrayList.add("androidx.compose.ui.semantics.testTag");
            }
            if (rVar.y().j(wVar3.E())) {
                arrayList.add("androidx.compose.ui.semantics.shapeType");
                arrayList.add("androidx.compose.ui.semantics.shapeRect");
                arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                arrayList.add("androidx.compose.ui.semantics.shapeRegion");
            }
            p.a1 a1VarS = rVar.y().s();
            if (a1VarS != null) {
                Object[] objArr = a1VarS.f15256b;
                long[] jArr = a1VarS.f15255a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i13 = 0;
                    while (true) {
                        long j10 = jArr[i13];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i13 != length) {
                                break;
                            }
                            i13++;
                        } else {
                            int i14 = 8 - ((~(i13 - length)) >>> 31);
                            for (int i15 = 0; i15 < i14; i15++) {
                                if (((j10 & 255) < 128) && (strA = ((q2.a0) objArr[(i13 << 3) + i15]).a()) != null) {
                                    arrayList.add(strA);
                                    y8.n0 n0Var13 = y8.n0.f23721a;
                                }
                                j10 >>= 8;
                            }
                            if (i14 != 8) {
                                break;
                            } else if (i13 != length) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                    }
                }
                y8.n0 n0Var14 = y8.n0.f23721a;
            }
            k0Var.g0(arrayList);
        }
        q2.k kVarY6 = rVar.y();
        q2.w wVar4 = q2.w.f16720a;
        q2.e eVar = (q2.e) q2.l.a(kVarY6, wVar4.A());
        if (eVar != null) {
            q2.k kVarY7 = rVar.y();
            q2.j jVar2 = q2.j.f16671a;
            if (kVarY7.j(jVar2.w())) {
                k0Var.m0("android.widget.SeekBar");
            } else {
                k0Var.m0("android.widget.ProgressBar");
            }
            if (eVar != q2.e.f16639d.a()) {
                k0Var.K0(g4.k0.g.a(1, ((Number) eVar.c().p()).floatValue(), ((Number) eVar.c().e()).floatValue(), eVar.b()));
            }
            if (rVar.y().j(jVar2.w()) && y.n(rVar)) {
                if (eVar.b() < s9.g.d(((Number) eVar.c().e()).floatValue(), ((Number) eVar.c().p()).floatValue())) {
                    k0Var.b(g4.k0.a.f10696q);
                }
                if (eVar.b() > s9.g.g(((Number) eVar.c().p()).floatValue(), ((Number) eVar.c().e()).floatValue())) {
                    k0Var.b(g4.k0.a.f10697r);
                }
            }
        }
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 24) {
            b.a(k0Var, rVar);
        }
        k2.a.c(rVar, k0Var);
        k2.a.d(rVar, k0Var);
        q2.h hVar = (q2.h) q2.l.a(rVar.y(), wVar4.l());
        q2.k kVarY8 = rVar.y();
        q2.j jVar3 = q2.j.f16671a;
        q2.a aVar12 = (q2.a) q2.l.a(kVarY8, jVar3.u());
        if (hVar != null && aVar12 != null) {
            if (!k2.a.b(rVar)) {
                k0Var.m0("android.widget.HorizontalScrollView");
            }
            if (((Number) hVar.a().b()).floatValue() > 0.0f) {
                k0Var.N0(true);
            }
            if (y.n(rVar)) {
                if (w0(hVar)) {
                    k0Var.b(g4.k0.a.f10696q);
                    k0Var.b(!y.t(rVar) ? g4.k0.a.F : g4.k0.a.D);
                }
                if (v0(hVar)) {
                    k0Var.b(g4.k0.a.f10697r);
                    k0Var.b(!y.t(rVar) ? g4.k0.a.D : g4.k0.a.F);
                }
            }
        }
        q2.h hVar2 = (q2.h) q2.l.a(rVar.y(), wVar4.M());
        if (hVar2 != null && aVar12 != null) {
            if (!k2.a.b(rVar)) {
                k0Var.m0("android.widget.ScrollView");
            }
            if (((Number) hVar2.a().b()).floatValue() > 0.0f) {
                k0Var.N0(true);
            }
            if (y.n(rVar)) {
                if (w0(hVar2)) {
                    k0Var.b(g4.k0.a.f10696q);
                    k0Var.b(g4.k0.a.E);
                }
                if (v0(hVar2)) {
                    k0Var.b(g4.k0.a.f10697r);
                    k0Var.b(g4.k0.a.C);
                }
            }
        }
        if (i16 >= 29) {
            c.a(k0Var, rVar);
        }
        k0Var.G0((CharSequence) q2.l.a(rVar.y(), wVar4.y()));
        if (y.n(rVar)) {
            q2.a aVar13 = (q2.a) q2.l.a(rVar.y(), jVar3.g());
            if (aVar13 != null) {
                k0Var.b(new g4.k0.a(262144, aVar13.b()));
                y8.n0 n0Var15 = y8.n0.f23721a;
            }
            q2.a aVar14 = (q2.a) q2.l.a(rVar.y(), jVar3.b());
            if (aVar14 != null) {
                k0Var.b(new g4.k0.a(524288, aVar14.b()));
                y8.n0 n0Var16 = y8.n0.f23721a;
            }
            q2.a aVar15 = (q2.a) q2.l.a(rVar.y(), jVar3.f());
            if (aVar15 != null) {
                k0Var.b(new g4.k0.a(1048576, aVar15.b()));
                y8.n0 n0Var17 = y8.n0.f23721a;
            }
            if (rVar.y().j(jVar3.d())) {
                List list3 = (List) rVar.y().r(jVar3.d());
                int size2 = list3.size();
                p.k kVar = U;
                if (size2 >= kVar.f15315b) {
                    throw new IllegalStateException("Can't have more than " + kVar.f15315b + " custom actions for one widget");
                }
                p.f1 f1Var = new p.f1(0, 1, null);
                p.k0 k0VarB = p.s0.b();
                if (this.f3182x.d(i10)) {
                    p.k0 k0Var2 = (p.k0) this.f3182x.f(i10);
                    p.e0 e0Var = new p.e0(0, 1, null);
                    int[] iArr = kVar.f15314a;
                    int i17 = kVar.f15315b;
                    for (int i18 = 0; i18 < i17; i18++) {
                        e0Var.i(iArr[i18]);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (list3.size() > 0) {
                        androidx.appcompat.app.g0.a(list3.get(0));
                        m9.t.b(k0Var2);
                        throw null;
                    }
                    if (arrayList2.size() > 0) {
                        androidx.appcompat.app.g0.a(arrayList2.get(0));
                        e0Var.d(0);
                        throw null;
                    }
                } else if (list3.size() > 0) {
                    androidx.appcompat.app.g0.a(list3.get(0));
                    kVar.d(0);
                    throw null;
                }
                this.f3181w.l(i10, f1Var);
                this.f3182x.l(i10, k0VarB);
            }
        }
        k0Var.M0(y.u(rVar, resources));
        int iE2 = this.G.e(i10, -1);
        if (iE2 != -1) {
            View viewD2 = i4.d(this.f3162d.getAndroidViewsHandler$ui_release(), iE2);
            if (viewD2 != null) {
                k0Var.V0(viewD2);
            } else {
                k0Var.W0(this.f3162d, iE2);
            }
            N(i10, k0Var, this.I, null);
        }
        int iE3 = this.H.e(i10, -1);
        if (iE3 != -1 && (viewD = i4.d(this.f3162d.getAndroidViewsHandler$ui_release(), iE3)) != null) {
            k0Var.U0(viewD);
            N(i10, k0Var, this.J, null);
        }
        String str2 = (String) q2.l.a(rVar.y(), q2.x.f16760a.a());
        if (str2 != null) {
            k0Var.m0(str2);
            y8.n0 n0Var18 = y8.n0.f23721a;
        }
    }

    private static final boolean v0(q2.h hVar) {
        if (((Number) hVar.c().b()).floatValue() <= 0.0f || hVar.b()) {
            return ((Number) hVar.c().b()).floatValue() < ((Number) hVar.a().b()).floatValue() && hVar.b();
        }
        return true;
    }

    private static final boolean w0(q2.h hVar) {
        if (((Number) hVar.c().b()).floatValue() >= ((Number) hVar.a().b()).floatValue() || hVar.b()) {
            return ((Number) hVar.c().b()).floatValue() > 0.0f && hVar.b();
        }
        return true;
    }

    private final boolean x0(int i10, List list) {
        boolean z10;
        __NativeAlias_g4_7ca6ee g4VarA = i4.a(list, i10);
        if (g4VarA != null) {
            z10 = false;
        } else {
            __NativeAlias_g4_7ca6ee g4Var = new __NativeAlias_g4_7ca6ee(i10, this.Q, null, null, null, null);
            z10 = true;
            g4VarA = g4Var;
        }
        this.Q.add(g4VarA);
        return z10;
    }

    private final boolean y0(int i10) {
        if (!n0() || j0(i10)) {
            return false;
        }
        int i11 = this.f3174p;
        if (i11 != Integer.MIN_VALUE) {
            F0(this, i11, Character.MIN_SUPPLEMENTARY_CODE_POINT, null, null, 12, null);
        }
        this.f3174p = i10;
        this.f3162d.invalidate();
        F0(this, i10, 32768, null, null, 12, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0(__NativeAlias_g4_7ca6ee g4Var) {
        if (g4Var.c0()) {
            this.f3162d.getSnapshotObserver().h(g4Var, this.R, new i(g4Var, this));
        }
    }

    public final void N0(long j10) {
        this.f3167i = j10;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007d A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[Catch: all -> 0x0036, LOOP:0: B:33:0x0084->B:34:0x0086, LOOP_END, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c2, code lost:
    
        if (oc.t0.b(r7, r0) == r1) goto L40;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00c2 -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object P(c9.e eVar) {
        g gVar;
        p.g0 g0Var;
        qc.f it;
        p.g0 g0Var2;
        int size;
        int i10;
        Object objB;
        if (eVar instanceof g) {
            gVar = (g) eVar;
            int i11 = gVar.f3199w;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                gVar.f3199w = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                gVar = new g(this, eVar);
            }
        } else {
            gVar = new g(this, eVar);
        }
        Object obj = gVar.f3197u;
        Object objF = d9.b.f();
        int i12 = gVar.f3199w;
        try {
            if (i12 == 0) {
                y8.y.b(obj);
                g0Var = new p.g0(0, 1, null);
                it = this.B.iterator();
                gVar.f3195s = g0Var;
                gVar.f3196t = it;
                gVar.f3199w = 1;
                objB = it.b(gVar);
                if (objB == objF) {
                    g0Var2 = g0Var;
                    obj = objB;
                    if (!((Boolean) obj).booleanValue()) {
                        this.A.clear();
                        return y8.n0.f23721a;
                    }
                    it.next();
                    if (l0()) {
                        size = this.A.size();
                        for (i10 = 0; i10 < size; i10++) {
                            j2.n0 n0Var = (j2.n0) this.A.v(i10);
                            J0(n0Var, g0Var2);
                            K0(n0Var);
                        }
                        g0Var2.i();
                        if (!this.N) {
                            this.N = true;
                            this.f3172n.post(this.P);
                        }
                    }
                    this.A.clear();
                    this.f3179u.g();
                    this.f3180v.g();
                    long j10 = this.f3167i;
                    gVar.f3195s = g0Var2;
                    gVar.f3196t = it;
                    gVar.f3199w = 2;
                }
                return objF;
            }
            if (i12 == 1) {
                it = (qc.f) gVar.f3196t;
                g0Var2 = (p.g0) gVar.f3195s;
                y8.y.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    this.A.clear();
                    return y8.n0.f23721a;
                }
                it.next();
                if (l0()) {
                    size = this.A.size();
                    i10 = 0;
                    while (i10 < size) {
                        j2.n0 n0Var2 = (j2.n0) this.A.v(i10);
                        J0(n0Var2, g0Var2);
                        K0(n0Var2);
                    }
                    g0Var2.i();
                    if (!this.N) {
                        this.N = true;
                        this.f3172n.post(this.P);
                    }
                }
                this.A.clear();
                this.f3179u.g();
                this.f3180v.g();
                long j11 = this.f3167i;
                gVar.f3195s = g0Var2;
                gVar.f3196t = it;
                gVar.f3199w = 2;
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (qc.f) gVar.f3196t;
                g0Var2 = (p.g0) gVar.f3195s;
                y8.y.b(obj);
            }
            g0Var = g0Var2;
            gVar.f3195s = g0Var;
            gVar.f3196t = it;
            gVar.f3199w = 1;
            objB = it.b(gVar);
            if (objB == objF) {
                g0Var2 = g0Var;
                obj = objB;
                if (!((Boolean) obj).booleanValue()) {
                    this.A.clear();
                    return y8.n0.f23721a;
                }
                it.next();
                if (l0()) {
                    size = this.A.size();
                    i10 = 0;
                    while (i10 < size) {
                        j2.n0 n0Var3 = (j2.n0) this.A.v(i10);
                        J0(n0Var3, g0Var2);
                        K0(n0Var3);
                    }
                    g0Var2.i();
                    if (!this.N) {
                        this.N = true;
                        this.f3172n.post(this.P);
                    }
                }
                this.A.clear();
                this.f3179u.g();
                this.f3180v.g();
                long j12 = this.f3167i;
                gVar.f3195s = g0Var2;
                gVar.f3196t = it;
                gVar.f3199w = 2;
            }
            return objF;
        } catch (Throwable th) {
            this.A.clear();
            throw th;
        }
    }

    public final boolean Q(boolean z10, int i10, long j10) {
        if (m9.t.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return R(d0(), z10, i10, j10);
        }
        return false;
    }

    public final boolean Y(MotionEvent motionEvent) {
        if (!n0()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iI0 = i0(motionEvent.getX(), motionEvent.getY());
            boolean zDispatchGenericMotionEvent = this.f3162d.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
            Y0(iI0);
            if (iI0 == Integer.MIN_VALUE) {
                return zDispatchGenericMotionEvent;
            }
            return true;
        }
        if (action != 10) {
            return false;
        }
        if (this.f3163e == Integer.MIN_VALUE) {
            return this.f3162d.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
        }
        Y0(IntCompanionObject.MIN_VALUE);
        return true;
    }

    @Override // f4.a
    public g4.l0 b(View view) {
        return this.f3173o;
    }

    public final AndroidComposeView h0() {
        return this.f3162d;
    }

    public final int i0(float f10, float f11) {
        j2.s1.c(this.f3162d, false, 1, null);
        j2.y yVar = new j2.y();
        j2.n0.L0(this.f3162d.getRoot(), q1.e.e((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32)), yVar, 0, false, 12, null);
        for (int iN = z8.u.n(yVar); -1 < iN; iN--) {
            j2.n0 n0VarP = j2.l.p(yVar.get(iN));
            androidx.appcompat.app.g0.a(this.f3162d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(n0VarP));
            if (n0VarP.s0().p(j2.__NativeAlias_j1_bf2635.a(8))) {
                int iB0 = B0(n0VarP.v());
                q2.r rVarA = q2.s.a(n0VarP, false);
                if (q2.v.d(rVarA) && !rVarA.p().j(q2.w.f16720a.v())) {
                    return iB0;
                }
            }
        }
        return IntCompanionObject.MIN_VALUE;
    }

    public final boolean l0() {
        if (this.f3166h) {
            return true;
        }
        return this.f3165g.isEnabled() && !this.f3170l.isEmpty();
    }

    public final void p0(j2.n0 n0Var) {
        this.C = true;
        if (l0()) {
            o0(n0Var);
        }
    }

    public final void q0() {
        this.C = true;
        if (!l0() || this.N) {
            return;
        }
        this.N = true;
        this.f3172n.post(this.P);
    }
}
