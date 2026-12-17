package androidx.compose.ui.window;

import android.R;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import androidx.compose.ui.platform.y4;
import androidx.compose.ui.platform.z4;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import f3.r;
import f3.s;
import f3.v;
import h1.h0;
import h2.q;
import java.util.UUID;
import k1.t;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;
import l9.p;
import x0.a0;
import x0.a5;
import x0.g2;
import x0.g4;
import x0.l3;
import x0.n5;
import x0.o;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends androidx.compose.ui.platform.a implements z4 {
    private static final c R = new c(null);
    public static final int S = 8;
    private static final l9.l T = b.f3277q;
    private final View A;
    private final androidx.compose.ui.window.h B;
    private final WindowManager C;
    private final WindowManager.LayoutParams D;
    private l E;
    private v F;
    private final g2 G;
    private final g2 H;
    private r I;
    private final n5 J;
    private final float K;
    private final Rect L;
    private final h0 M;
    private Object N;
    private final g2 O;
    private boolean P;
    private final int[] Q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private l9.a f3274x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private m f3275y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f3276z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f3277q = new b();

        b() {
            super(1);
        }

        public final void a(f fVar) {
            if (fVar.isAttachedToWindow()) {
                fVar.x();
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((f) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c {
        public /* synthetic */ c(m9.k kVar) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f3279r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(f fVar, int i10) {
            super(2);
            this.q = fVar;
            this.f3279r = i10;
        }

        public final void a(o oVar, int i10) {
            this.q.a(oVar, l3.a(this.f3279r | 1));
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3280a;

        static {
            int[] iArr = new int[v.values().length];
            try {
                iArr[v.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[v.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3280a = iArr;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.window.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0050f extends m9.v implements l9.a {
        final /* synthetic */ f q;

        C0050f(f fVar) {
            super(0);
            this.q = fVar;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            q parentLayoutCoordinates = this.q.getParentLayoutCoordinates();
            if (parentLayoutCoordinates == null || !parentLayoutCoordinates.f()) {
                parentLayoutCoordinates = null;
            }
            return Boolean.valueOf((parentLayoutCoordinates == null || this.q.m2getPopupContentSizebOM6tXw() == null) ? false : true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends m9.v implements l9.l {
        final /* synthetic */ f q;

        g(f fVar) {
            super(1);
            this.q = fVar;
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
                handler2.post(new Runnable() { // from class: androidx.compose.ui.window.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.f(aVar);
                    }
                });
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            c((l9.a) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ m9.n0 f3283q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ f f3284r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ r f3285s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ long f3286t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ long f3287u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(m9.n0 n0Var, f fVar, r rVar, long j10, long j11) {
            super(0);
            this.f3283q = n0Var;
            this.f3284r = fVar;
            this.f3285s = rVar;
            this.f3286t = j10;
            this.f3287u = j11;
        }

        public final void a() {
            this.f3283q.f14421p = this.f3284r.getPositionProvider().a(this.f3285s, this.f3286t, this.f3284r.getParentLayoutDirection(), this.f3287u);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return n0.f23721a;
        }
    }

    public /* synthetic */ f(l9.a aVar, m mVar, String str, View view, f3.e eVar, l lVar, UUID uuid, androidx.compose.ui.window.h hVar, int i10, m9.k kVar) {
        this(aVar, mVar, str, view, eVar, lVar, uuid, (i10 & Uuid.SIZE_BITS) != 0 ? (Build.VERSION.SDK_INT >= 29 ? new j() : new k()) : hVar);
    }

    private final p getContent() {
        return (p) this.O.getValue();
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q getParentLayoutCoordinates() {
        return (q) this.H.getValue();
    }

    private final r getVisibleDisplayBounds() {
        Rect rect = this.L;
        this.B.c(this.A, rect);
        return androidx.compose.ui.window.a.j(rect);
    }

    private final WindowManager.LayoutParams l() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.flags = androidx.compose.ui.window.a.h(this.f3275y, androidx.compose.ui.window.a.i(this.A));
        layoutParams.type = 1002;
        layoutParams.token = this.A.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(this.A.getContext().getResources().getString(t.f13183c));
        return layoutParams;
    }

    private final void n() {
        if (!this.f3275y.a() || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.N == null) {
            this.N = androidx.compose.ui.window.d.b(this.f3274x);
        }
        androidx.compose.ui.window.d.d(this, this.N);
    }

    private final void o() {
        if (Build.VERSION.SDK_INT >= 33) {
            androidx.compose.ui.window.d.e(this, this.N);
        }
        this.N = null;
    }

    private final void s(v vVar) {
        int i10 = e.f3280a[vVar.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new y8.t();
        }
        super.setLayoutDirection(i11);
    }

    private final void setContent(p pVar) {
        this.O.setValue(pVar);
    }

    private final void setParentLayoutCoordinates(q qVar) {
        this.H.setValue(qVar);
    }

    private final void w(m mVar) {
        if (m9.t.a(this.f3275y, mVar)) {
            return;
        }
        if (mVar.f() && !this.f3275y.f()) {
            WindowManager.LayoutParams layoutParams = this.D;
            layoutParams.width = -2;
            layoutParams.height = -2;
        }
        this.f3275y = mVar;
        this.D.flags = androidx.compose.ui.window.a.h(mVar, androidx.compose.ui.window.a.i(this.A));
        this.B.a(this.C, this, this.D);
    }

    @Override // androidx.compose.ui.platform.a
    public void a(o oVar, int i10) {
        int i11;
        o oVarP = oVar.p(-857613600);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.l(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (oVarP.C((i11 & 3) != 2, i11 & 1)) {
            if (y.L()) {
                y.U(-857613600, i11, -1, "androidx.compose.ui.window.PopupLayout.Content (AndroidPopup.android.kt:572)");
            }
            getContent().u(oVarP, 0);
            if (y.L()) {
                y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new d(this, i10));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f3275y.a()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                l9.a aVar = this.f3274x;
                if (aVar != null) {
                    aVar.b();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.compose.ui.platform.a
    public void g(boolean z10, int i10, int i11, int i12, int i13) {
        View childAt;
        super.g(z10, i10, i11, i12, i13);
        if (this.f3275y.f() || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.D.width = childAt.getMeasuredWidth();
        this.D.height = childAt.getMeasuredHeight();
        this.B.a(this.C, this, this.D);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.J.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.D;
    }

    public final v getParentLayoutDirection() {
        return this.F;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final f3.t m2getPopupContentSizebOM6tXw() {
        return (f3.t) this.G.getValue();
    }

    public final l getPositionProvider() {
        return this.E;
    }

    @Override // androidx.compose.ui.platform.a
    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.P;
    }

    public androidx.compose.ui.platform.a getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.f3276z;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return y4.a(this);
    }

    @Override // androidx.compose.ui.platform.a
    public void h(int i10, int i11) {
        if (this.f3275y.f()) {
            super.h(i10, i11);
        } else {
            r visibleDisplayBounds = getVisibleDisplayBounds();
            super.h(View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.j(), IntCompanionObject.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.e(), IntCompanionObject.MIN_VALUE));
        }
    }

    public final void m() {
        x0.b(this, null);
        this.C.removeViewImmediate(this);
    }

    @Override // androidx.compose.ui.platform.a, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M.p();
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M.q();
        this.M.f();
        o();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f3275y.b()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            l9.a aVar = this.f3274x;
            if (aVar != null) {
                aVar.b();
            }
            return true;
        }
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        }
        l9.a aVar2 = this.f3274x;
        if (aVar2 != null) {
            aVar2.b();
        }
        return true;
    }

    public final void p() {
        int[] iArr = this.Q;
        int i10 = iArr[0];
        int i11 = iArr[1];
        this.A.getLocationOnScreen(iArr);
        int[] iArr2 = this.Q;
        if (i10 == iArr2[0] && i11 == iArr2[1]) {
            return;
        }
        u();
    }

    public final void q(a0 a0Var, p pVar) {
        setParentCompositionContext(a0Var);
        setContent(pVar);
        this.P = true;
    }

    public final void r() {
        this.C.addView(this, this.D);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
    }

    public final void setParentLayoutDirection(v vVar) {
        this.F = vVar;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m3setPopupContentSizefhxjrPA(f3.t tVar) {
        this.G.setValue(tVar);
    }

    public final void setPositionProvider(l lVar) {
        this.E = lVar;
    }

    public final void setTestTag(String str) {
        this.f3276z = str;
    }

    public final void t(l9.a aVar, m mVar, String str, v vVar) {
        this.f3274x = aVar;
        this.f3276z = str;
        w(mVar);
        s(vVar);
    }

    public final void u() {
        q parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.f()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jA = parentLayoutCoordinates.a();
            long jF = h2.r.f(parentLayoutCoordinates);
            r rVarA = s.a(f3.p.d((((long) Math.round(Float.intBitsToFloat((int) (jF >> 32)))) << 32) | (4294967295L & ((long) Math.round(Float.intBitsToFloat((int) (jF & 4294967295L)))))), jA);
            if (m9.t.a(rVarA, this.I)) {
                return;
            }
            this.I = rVarA;
            x();
        }
    }

    public final void v(q qVar) {
        setParentLayoutCoordinates(qVar);
        u();
    }

    public final void x() {
        f3.t tVarM2getPopupContentSizebOM6tXw;
        r rVar = this.I;
        if (rVar == null || (tVarM2getPopupContentSizebOM6tXw = m2getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long jH = tVarM2getPopupContentSizebOM6tXw.h();
        r visibleDisplayBounds = getVisibleDisplayBounds();
        long jC = f3.t.c((((long) visibleDisplayBounds.j()) << 32) | (((long) visibleDisplayBounds.e()) & 4294967295L));
        m9.n0 n0Var = new m9.n0();
        n0Var.f14421p = f3.p.f10005b.b();
        this.M.j(this, T, new h(n0Var, this, rVar, jC, jH));
        this.D.x = f3.p.g(n0Var.f14421p);
        this.D.y = f3.p.h(n0Var.f14421p);
        if (this.f3275y.c()) {
            this.B.b(this, (int) (jC >> 32), (int) (jC & 4294967295L));
        }
        this.B.a(this.C, this, this.D);
    }

    public f(l9.a aVar, m mVar, String str, View view, f3.e eVar, l lVar, UUID uuid, androidx.compose.ui.window.h hVar) {
        super(view.getContext(), null, 0, 6, null);
        this.f3274x = aVar;
        this.f3275y = mVar;
        this.f3276z = str;
        this.A = view;
        this.B = hVar;
        Object systemService = view.getContext().getSystemService("window");
        m9.t.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.C = (WindowManager) systemService;
        this.D = l();
        this.E = lVar;
        this.F = v.Ltr;
        this.G = a5.g(null, null, 2, null);
        this.H = a5.g(null, null, 2, null);
        this.J = a5.c(new C0050f(this));
        float fM = f3.i.m(8);
        this.K = fM;
        this.L = new Rect();
        this.M = new h0(new g(this));
        setId(android.R.id.content);
        x0.b(this, x0.a(view));
        y0.b(this, y0.a(view));
        z5.m.b(this, z5.m.a(view));
        setTag(k1.s.H, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(eVar.R0(fM));
        setOutlineProvider(new a());
        this.O = a5.f(androidx.compose.ui.window.e.f3271a.a(), a5.n());
        this.Q = new int[2];
    }
}
