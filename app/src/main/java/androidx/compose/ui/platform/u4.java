package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import java.util.Spliterator;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class u4 extends View implements j2.__NativeAlias_r1_bf2635 {
    public static final c H = new c(null);
    public static final int I = 8;
    private static final l9.p J = b.f3137q;
    private static final ViewOutlineProvider K = new a();
    private static Method L;
    private static Field M;
    private static boolean N;
    private static boolean O;
    private final c3 A;
    private float B;
    private boolean C;
    private long D;
    private boolean E;
    private final long F;
    private int G;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AndroidComposeView f3126p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final __NativeAlias_j2_7ca6ee f3127q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private l9.p f3128r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private l9.a f3129s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final __NativeAlias_h3_7ca6ee f3130t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f3131u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Rect f3132v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f3133w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private r1.g3 f3134x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f3135y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final r1.h1 f3136z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            m9.t.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            Outline outlineB = ((u4) view).f3130t.b();
            m9.t.b(outlineB);
            outline.set(outlineB);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f3137q = new b();

        b() {
            super(2);
        }

        public final void a(View view, Matrix matrix) {
            matrix.set(view.getMatrix());
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((View) obj, (Matrix) obj2);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c {
        public /* synthetic */ c(m9.k kVar) {
            this();
        }

        public final boolean a() {
            return u4.N;
        }

        public final boolean b() {
            return u4.O;
        }

        public final void c(boolean z10) {
            u4.O = z10;
        }

        public final void d(View view) {
            try {
                if (!a()) {
                    u4.N = true;
                    if (Build.VERSION.SDK_INT < 28) {
                        u4.L = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                        u4.M = View.class.getDeclaredField("mRecreateDisplayList");
                    } else {
                        u4.L = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                        u4.M = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                    }
                    Method method = u4.L;
                    if (method != null) {
                        method.setAccessible(true);
                    }
                    Field field = u4.M;
                    if (field != null) {
                        field.setAccessible(true);
                    }
                }
                Field field2 = u4.M;
                if (field2 != null) {
                    field2.setBoolean(view, true);
                }
                Method method2 = u4.L;
                if (method2 != null) {
                    method2.invoke(view, null);
                }
            } catch (Throwable unused) {
                c(true);
            }
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f3138a = new d();

        private d() {
        }

        public static final long a(View view) {
            return view.getUniqueDrawingId();
        }
    }

    public u4(AndroidComposeView androidComposeView, __NativeAlias_j2_7ca6ee j2Var, l9.p pVar, l9.a aVar) {
        super(androidComposeView.getContext());
        this.f3126p = androidComposeView;
        this.f3127q = j2Var;
        this.f3128r = pVar;
        this.f3129s = aVar;
        this.f3130t = new __NativeAlias_h3_7ca6ee();
        this.f3136z = new r1.h1();
        this.A = new c3(J);
        this.D = androidx.compose.ui.graphics.j.f2472a.a();
        this.E = true;
        setWillNotDraw(false);
        j2Var.addView(this);
        this.F = View.generateViewId();
    }

    private final r1.j3 getManualClipPath() {
        if (!getClipToOutline() || this.f3130t.e()) {
            return null;
        }
        return this.f3130t.d();
    }

    private final void setInvalidated(boolean z10) {
        if (z10 != this.f3133w) {
            this.f3133w = z10;
            this.f3126p.G0(this, z10);
        }
    }

    private final r1.g3 v() {
        r1.g3 g3Var = this.f3134x;
        if (g3Var != null) {
            return g3Var;
        }
        r1.g3 g3VarA = r1.q0.a();
        this.f3134x = g3VarA;
        return g3VarA;
    }

    private final void w() {
        Rect rect;
        if (this.f3131u) {
            Rect rect2 = this.f3132v;
            if (rect2 == null) {
                this.f3132v = new Rect(0, 0, getWidth(), getHeight());
            } else {
                m9.t.b(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f3132v;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    private final void x() {
        setOutlineProvider(this.f3130t.b() != null ? K : null);
    }

    @Override // j2.r1
    public void a(float[] fArr) {
        r1.c3.l(fArr, this.A.b(this));
    }

    @Override // j2.r1
    public void b(r1.g1 g1Var, u1.c cVar) {
        boolean z10 = getElevation() > 0.0f;
        this.f3135y = z10;
        if (z10) {
            g1Var.s();
        }
        this.f3127q.a(g1Var, this, getDrawingTime());
        if (this.f3135y) {
            g1Var.l();
        }
    }

    @Override // j2.r1
    public void c(q1.c cVar, boolean z10) {
        if (z10) {
            this.A.f(this, cVar);
        } else {
            this.A.d(this, cVar);
        }
    }

    @Override // j2.r1
    public void d(l9.p pVar, l9.a aVar) {
        if (Build.VERSION.SDK_INT >= 23 || O) {
            this.f3127q.addView(this);
        } else {
            setVisibility(0);
        }
        this.A.h();
        this.f3131u = false;
        this.f3135y = false;
        this.D = androidx.compose.ui.graphics.j.f2472a.a();
        this.f3128r = pVar;
        this.f3129s = aVar;
        setInvalidated(false);
    }

    @Override // j2.r1
    public void destroy() {
        setInvalidated(false);
        this.f3126p.M0();
        this.f3128r = null;
        this.f3129s = null;
        boolean zL0 = this.f3126p.L0(this);
        if (Build.VERSION.SDK_INT >= 23 || O || !zL0) {
            this.f3127q.removeViewInLayout(this);
        } else {
            setVisibility(8);
        }
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        boolean z10;
        r1.h1 h1Var = this.f3136z;
        Canvas canvasA = h1Var.a().a();
        h1Var.a().v(canvas);
        r1.d0 d0VarA = h1Var.a();
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z10 = false;
        } else {
            d0VarA.i();
            this.f3130t.a(d0VarA);
            z10 = true;
        }
        l9.p pVar = this.f3128r;
        if (pVar != null) {
            pVar.u(d0VarA, null);
        }
        if (z10) {
            d0VarA.q();
        }
        h1Var.a().v(canvasA);
        setInvalidated(false);
    }

    @Override // j2.r1
    public boolean e(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & j10));
        if (this.f3131u) {
            return 0.0f <= fIntBitsToFloat && fIntBitsToFloat < ((float) getWidth()) && 0.0f <= fIntBitsToFloat2 && fIntBitsToFloat2 < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.f3130t.f(j10);
        }
        return true;
    }

    @Override // j2.r1
    public void f(androidx.compose.ui.graphics.h hVar) {
        l9.a aVar;
        int iK = hVar.K() | this.G;
        if ((iK & 4096) != 0) {
            long jZ0 = hVar.Z0();
            this.D = jZ0;
            setPivotX(androidx.compose.ui.graphics.j.d(jZ0) * getWidth());
            setPivotY(androidx.compose.ui.graphics.j.e(this.D) * getHeight());
        }
        if ((iK & 1) != 0) {
            setScaleX(hVar.r());
        }
        if ((iK & 2) != 0) {
            setScaleY(hVar.I());
        }
        if ((iK & 4) != 0) {
            setAlpha(hVar.f());
        }
        if ((iK & 8) != 0) {
            setTranslationX(hVar.D());
        }
        if ((iK & 16) != 0) {
            setTranslationY(hVar.z());
        }
        if ((iK & 32) != 0) {
            setElevation(hVar.N());
        }
        if ((iK & Spliterator.IMMUTABLE) != 0) {
            setRotation(hVar.x());
        }
        if ((iK & Spliterator.NONNULL) != 0) {
            setRotationX(hVar.F());
        }
        if ((iK & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            setRotationY(hVar.w());
        }
        if ((iK & 2048) != 0) {
            setCameraDistancePx(hVar.C());
        }
        boolean z10 = false;
        boolean z11 = getManualClipPath() != null;
        boolean z12 = hVar.u() && hVar.P() != r1.q3.a();
        if ((iK & 24576) != 0) {
            this.f3131u = hVar.u() && hVar.P() == r1.q3.a();
            w();
            setClipToOutline(z12);
        }
        boolean zH = this.f3130t.h(hVar.L(), hVar.f(), z12, hVar.N(), hVar.c());
        if (this.f3130t.c()) {
            x();
        }
        boolean z13 = getManualClipPath() != null;
        if (z11 != z13 || (z13 && zH)) {
            invalidate();
        }
        if (!this.f3135y && getElevation() > 0.0f && (aVar = this.f3129s) != null) {
            aVar.b();
        }
        if ((iK & 7963) != 0) {
            this.A.c();
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            if ((iK & 64) != 0) {
                w4.f3161a.a(this, r1.p1.i(hVar.h()));
            }
            if ((iK & Uuid.SIZE_BITS) != 0) {
                w4.f3161a.b(this, r1.p1.i(hVar.Q()));
            }
        }
        Paint paintL = null;
        if (i10 >= 31 && (131072 & iK) != 0) {
            x4 x4Var = x4.f3219a;
            hVar.M();
            x4Var.a(this, null);
        }
        boolean z14 = ((262144 & iK) == 0 && (524288 & iK) == 0) ? false : true;
        if ((iK & 32768) != 0 || z14) {
            int iC = z14 ? androidx.compose.ui.graphics.e.f2454a.c() : hVar.B();
            androidx.compose.ui.graphics.e.a aVar2 = androidx.compose.ui.graphics.e.f2454a;
            if (androidx.compose.ui.graphics.e.e(iC, aVar2.c())) {
                if (z14) {
                    r1.g3 g3VarV = v();
                    g3VarV.d(hVar.y());
                    g3VarV.b(hVar.o());
                    paintL = g3VarV.l();
                }
                setLayerType(2, paintL);
            } else {
                if (androidx.compose.ui.graphics.e.e(iC, aVar2.b())) {
                    setLayerType(0, null);
                } else {
                    setLayerType(0, null);
                }
                this.E = z10;
            }
            z10 = true;
            this.E = z10;
        }
        this.G = hVar.K();
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    @Override // j2.r1
    public long g(long j10, boolean z10) {
        return z10 ? this.A.g(this, j10) : this.A.e(this, j10);
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final __NativeAlias_j2_7ca6ee getContainer() {
        return this.f3127q;
    }

    public float getFrameRate() {
        return this.B;
    }

    public long getLayerId() {
        return this.F;
    }

    public final AndroidComposeView getOwnerView() {
        return this.f3126p;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return d.a(this.f3126p);
        }
        return -1L;
    }

    @Override // j2.r1
    /* JADX INFO: renamed from: getUnderlyingMatrix-sQKQjiQ */
    public float[] mo1getUnderlyingMatrixsQKQjiQ() {
        return this.A.b(this);
    }

    @Override // j2.r1
    public void h(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (i10 == getWidth() && i11 == getHeight()) {
            return;
        }
        setPivotX(androidx.compose.ui.graphics.j.d(this.D) * i10);
        setPivotY(androidx.compose.ui.graphics.j.e(this.D) * i11);
        x();
        layout(getLeft(), getTop(), getLeft() + i10, getTop() + i11);
        w();
        this.A.c();
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.E;
    }

    @Override // j2.r1
    public void i(float[] fArr) {
        float[] fArrA = this.A.a(this);
        if (fArrA != null) {
            r1.c3.l(fArr, fArrA);
        }
    }

    @Override // android.view.View, j2.r1
    public void invalidate() {
        if (this.f3133w) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f3126p.invalidate();
    }

    @Override // j2.r1
    public void j(long j10) {
        int iG = f3.p.g(j10);
        if (iG != getLeft()) {
            offsetLeftAndRight(iG - getLeft());
            this.A.c();
        }
        int iH = f3.p.h(j10);
        if (iH != getTop()) {
            offsetTopAndBottom(iH - getTop());
            this.A.c();
        }
    }

    @Override // j2.r1
    public void k() {
        if (!this.f3133w || O) {
            return;
        }
        H.d(this);
        setInvalidated(false);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    public final void setCameraDistancePx(float f10) {
        setCameraDistance(f10 * getResources().getDisplayMetrics().densityDpi);
    }

    public void setFrameRate(float f10) {
        this.B = f10;
    }

    public void setFrameRateFromParent(boolean z10) {
        this.C = z10;
    }

    public final boolean u() {
        return this.f3133w;
    }
}
