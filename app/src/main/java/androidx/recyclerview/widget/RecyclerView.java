package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.appcompat.app.g0;
import f4.u0;
import f4.x0;
import g4.k0;
import java.util.Spliterator;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    private static final int[] L0 = {android.R.attr.nestedScrollingEnabled};
    static final boolean M0;
    static final boolean N0;
    static final boolean O0;
    static final boolean P0;
    private static final boolean Q0;
    private static final boolean R0;
    private static final Class[] S0;
    static final Interpolator T0;
    g A;
    private l.a A0;
    o B;
    boolean B0;
    final ArrayList C;
    androidx.recyclerview.widget.l C0;
    private final ArrayList D;
    private final int[] D0;
    private r E;
    private f4.b0 E0;
    boolean F;
    private final int[] F0;
    boolean G;
    private final int[] G0;
    boolean H;
    final int[] H0;
    boolean I;
    final List I0;
    private int J;
    private Runnable J0;
    boolean K;
    private final androidx.recyclerview.widget.q.b K0;
    boolean L;
    private boolean M;
    private int N;
    boolean O;
    private final AccessibilityManager P;
    private List Q;
    boolean R;
    boolean S;
    private int T;
    private int U;
    private k V;
    private EdgeEffect W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private EdgeEffect f5170a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private EdgeEffect f5171b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private EdgeEffect f5172c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    l f5173d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f5174e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f5175f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private VelocityTracker f5176g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f5177h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f5178i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f5179j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f5180k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f5181l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private q f5182m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final int f5183n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final int f5184o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final w f5185p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f5186p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final u f5187q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f5188q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private x f5189r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f5190r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    androidx.recyclerview.widget.a f5191s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    final b0 f5192s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    androidx.recyclerview.widget.b f5193t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    androidx.recyclerview.widget.e f5194t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final androidx.recyclerview.widget.q f5195u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    androidx.recyclerview.widget.e.b f5196u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f5197v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    final z f5198v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final Runnable f5199w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private s f5200w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final Rect f5201x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private List f5202x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Rect f5203y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    boolean f5204y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final RectF f5205z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    boolean f5206z0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.I || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.F) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.L) {
                recyclerView2.K = true;
            } else {
                recyclerView2.u();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a0 {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = RecyclerView.this.f5173d0;
            if (lVar != null) {
                lVar.u();
            }
            RecyclerView.this.B0 = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b0 implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f5209p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f5210q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        OverScroller f5211r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Interpolator f5212s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f5213t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f5214u;

        b0() {
            Interpolator interpolator = RecyclerView.T0;
            this.f5212s = interpolator;
            this.f5213t = false;
            this.f5214u = false;
            this.f5211r = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i10, int i11, int i12, int i13) {
            int iRound;
            int iAbs = Math.abs(i10);
            int iAbs2 = Math.abs(i11);
            boolean z10 = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt((i12 * i12) + (i13 * i13));
            int iSqrt2 = (int) Math.sqrt((i10 * i10) + (i11 * i11));
            RecyclerView recyclerView = RecyclerView.this;
            int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
            int i14 = width / 2;
            float f10 = width;
            float f11 = i14;
            float fB = f11 + (b(Math.min(1.0f, (iSqrt2 * 1.0f) / f10)) * f11);
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fB / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z10) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f10) + 1.0f) * 300.0f);
            }
            return Math.min(iRound, 2000);
        }

        private float b(float f10) {
            return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
        }

        private void d() {
            RecyclerView.this.removeCallbacks(this);
            u0.g0(RecyclerView.this, this);
        }

        public void c(int i10, int i11) {
            RecyclerView.this.setScrollState(2);
            this.f5210q = 0;
            this.f5209p = 0;
            Interpolator interpolator = this.f5212s;
            Interpolator interpolator2 = RecyclerView.T0;
            if (interpolator != interpolator2) {
                this.f5212s = interpolator2;
                this.f5211r = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f5211r.fling(0, 0, i10, i11, IntCompanionObject.MIN_VALUE, IntCompanionObject.MAX_VALUE, IntCompanionObject.MIN_VALUE, IntCompanionObject.MAX_VALUE);
            e();
        }

        void e() {
            if (this.f5213t) {
                this.f5214u = true;
            } else {
                d();
            }
        }

        public void f(int i10, int i11, int i12, Interpolator interpolator) {
            if (i12 == Integer.MIN_VALUE) {
                i12 = a(i10, i11, 0, 0);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.T0;
            }
            if (this.f5212s != interpolator) {
                this.f5212s = interpolator;
                this.f5211r = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f5210q = 0;
            this.f5209p = 0;
            RecyclerView.this.setScrollState(2);
            this.f5211r.startScroll(0, 0, i10, i11, i13);
            if (Build.VERSION.SDK_INT < 23) {
                this.f5211r.computeScrollOffset();
            }
            e();
        }

        public void g() {
            RecyclerView.this.removeCallbacks(this);
            this.f5211r.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            int i11;
            int i12;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.B == null) {
                g();
                return;
            }
            this.f5214u = false;
            this.f5213t = true;
            recyclerView.u();
            OverScroller overScroller = this.f5211r;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i13 = currX - this.f5209p;
                int i14 = currY - this.f5210q;
                this.f5209p = currX;
                this.f5210q = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.H0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.F(i13, i14, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.H0;
                    i13 -= iArr2[0];
                    i14 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.t(i13, i14);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.A != null) {
                    int[] iArr3 = recyclerView3.H0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.f1(i13, i14, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.H0;
                    int i15 = iArr4[0];
                    int i16 = iArr4[1];
                    i13 -= i15;
                    i14 -= i16;
                    y yVar = recyclerView4.B.f5257g;
                    if (yVar != null && !yVar.g() && yVar.h()) {
                        int iB = RecyclerView.this.f5198v0.b();
                        if (iB == 0) {
                            yVar.r();
                        } else if (yVar.f() >= iB) {
                            yVar.p(iB - 1);
                            yVar.j(i15, i16);
                        } else {
                            yVar.j(i15, i16);
                        }
                    }
                    i11 = i16;
                    i10 = i15;
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                int i17 = i13;
                int i18 = i14;
                if (!RecyclerView.this.C.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.H0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.G(i10, i11, i17, i18, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.H0;
                int i19 = i17 - iArr6[0];
                int i20 = i18 - iArr6[1];
                if (i10 != 0 || i11 != 0) {
                    recyclerView6.I(i10, i11);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i19 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i20 != 0));
                y yVar2 = RecyclerView.this.B.f5257g;
                if ((yVar2 == null || !yVar2.g()) && z10) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i19 < 0) {
                            i12 = -currVelocity;
                        } else {
                            i12 = i19 > 0 ? currVelocity : 0;
                        }
                        if (i20 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i20 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.a(i12, currVelocity);
                    }
                    if (RecyclerView.P0) {
                        RecyclerView.this.f5196u0.b();
                    }
                } else {
                    e();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.e eVar = recyclerView7.f5194t0;
                    if (eVar != null) {
                        eVar.f(recyclerView7, i10, i11);
                    }
                }
            }
            y yVar3 = RecyclerView.this.B.f5257g;
            if (yVar3 != null && yVar3.g()) {
                yVar3.j(0, 0);
            }
            this.f5213t = false;
            if (this.f5214u) {
                d();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.s1(1);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class c0 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final List f5216s = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f5217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        WeakReference f5218b;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f5226j;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        RecyclerView f5234r;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5219c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5220d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f5221e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f5222f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f5223g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        c0 f5224h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        c0 f5225i = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        List f5227k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List f5228l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f5229m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        u f5230n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f5231o = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f5232p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f5233q = -1;

        public c0(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f5217a = view;
        }

        private void g() {
            if (this.f5227k == null) {
                ArrayList arrayList = new ArrayList();
                this.f5227k = arrayList;
                this.f5228l = Collections.unmodifiableList(arrayList);
            }
        }

        void A(int i10, boolean z10) {
            if (this.f5220d == -1) {
                this.f5220d = this.f5219c;
            }
            if (this.f5223g == -1) {
                this.f5223g = this.f5219c;
            }
            if (z10) {
                this.f5223g += i10;
            }
            this.f5219c += i10;
            if (this.f5217a.getLayoutParams() != null) {
                ((p) this.f5217a.getLayoutParams()).f5277c = true;
            }
        }

        void B(RecyclerView recyclerView) {
            int i10 = this.f5233q;
            if (i10 != -1) {
                this.f5232p = i10;
            } else {
                this.f5232p = u0.B(this.f5217a);
            }
            recyclerView.i1(this, 4);
        }

        void C(RecyclerView recyclerView) {
            recyclerView.i1(this, this.f5232p);
            this.f5232p = 0;
        }

        void D() {
            this.f5226j = 0;
            this.f5219c = -1;
            this.f5220d = -1;
            this.f5221e = -1L;
            this.f5223g = -1;
            this.f5229m = 0;
            this.f5224h = null;
            this.f5225i = null;
            d();
            this.f5232p = 0;
            this.f5233q = -1;
            RecyclerView.r(this);
        }

        void E() {
            if (this.f5220d == -1) {
                this.f5220d = this.f5219c;
            }
        }

        void F(int i10, int i11) {
            this.f5226j = (i10 & i11) | (this.f5226j & (~i11));
        }

        public final void G(boolean z10) {
            int i10 = this.f5229m;
            int i11 = z10 ? i10 - 1 : i10 + 1;
            this.f5229m = i11;
            if (i11 < 0) {
                this.f5229m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z10 && i11 == 1) {
                this.f5226j |= 16;
            } else if (z10 && i11 == 0) {
                this.f5226j &= -17;
            }
        }

        void H(u uVar, boolean z10) {
            this.f5230n = uVar;
            this.f5231o = z10;
        }

        boolean I() {
            return (this.f5226j & 16) != 0;
        }

        boolean J() {
            return (this.f5226j & Uuid.SIZE_BITS) != 0;
        }

        void K() {
            this.f5230n.J(this);
        }

        boolean L() {
            return (this.f5226j & 32) != 0;
        }

        void a(Object obj) {
            if (obj == null) {
                b(Spliterator.IMMUTABLE);
            } else if ((1024 & this.f5226j) == 0) {
                g();
                this.f5227k.add(obj);
            }
        }

        void b(int i10) {
            this.f5226j = i10 | this.f5226j;
        }

        void c() {
            this.f5220d = -1;
            this.f5223g = -1;
        }

        void d() {
            List list = this.f5227k;
            if (list != null) {
                list.clear();
            }
            this.f5226j &= -1025;
        }

        void e() {
            this.f5226j &= -33;
        }

        void f() {
            this.f5226j &= -257;
        }

        boolean h() {
            return (this.f5226j & 16) == 0 && u0.Q(this.f5217a);
        }

        void i(int i10, int i11, boolean z10) {
            b(8);
            A(i11, z10);
            this.f5219c = i10;
        }

        public final int j() {
            RecyclerView recyclerView = this.f5234r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.b0(this);
        }

        public final long k() {
            return this.f5221e;
        }

        public final int l() {
            return this.f5222f;
        }

        public final int m() {
            int i10 = this.f5223g;
            return i10 == -1 ? this.f5219c : i10;
        }

        public final int n() {
            return this.f5220d;
        }

        List o() {
            if ((this.f5226j & Spliterator.IMMUTABLE) != 0) {
                return f5216s;
            }
            List list = this.f5227k;
            return (list == null || list.size() == 0) ? f5216s : this.f5228l;
        }

        boolean p(int i10) {
            return (i10 & this.f5226j) != 0;
        }

        boolean q() {
            return (this.f5226j & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 || t();
        }

        boolean r() {
            return (this.f5217a.getParent() == null || this.f5217a.getParent() == this.f5234r) ? false : true;
        }

        boolean s() {
            return (this.f5226j & 1) != 0;
        }

        boolean t() {
            return (this.f5226j & 4) != 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f5219c + " id=" + this.f5221e + ", oldPos=" + this.f5220d + ", pLpos:" + this.f5223g);
            if (w()) {
                sb2.append(" scrap ");
                sb2.append(this.f5231o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (t()) {
                sb2.append(" invalid");
            }
            if (!s()) {
                sb2.append(" unbound");
            }
            if (z()) {
                sb2.append(" update");
            }
            if (v()) {
                sb2.append(" removed");
            }
            if (J()) {
                sb2.append(" ignored");
            }
            if (x()) {
                sb2.append(" tmpDetached");
            }
            if (!u()) {
                sb2.append(" not recyclable(" + this.f5229m + ")");
            }
            if (q()) {
                sb2.append(" undefined adapter position");
            }
            if (this.f5217a.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }

        public final boolean u() {
            return (this.f5226j & 16) == 0 && !u0.Q(this.f5217a);
        }

        boolean v() {
            return (this.f5226j & 8) != 0;
        }

        boolean w() {
            return this.f5230n != null;
        }

        boolean x() {
            return (this.f5226j & Spliterator.NONNULL) != 0;
        }

        boolean y() {
            return (this.f5226j & 2) != 0;
        }

        boolean z() {
            return (this.f5226j & 2) != 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements androidx.recyclerview.widget.q.b {
        d() {
        }

        @Override // androidx.recyclerview.widget.q.b
        public void a(c0 c0Var) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.B.p1(c0Var.f5217a, recyclerView.f5187q);
        }

        @Override // androidx.recyclerview.widget.q.b
        public void b(c0 c0Var, l.b bVar, l.b bVar2) {
            RecyclerView.this.l(c0Var, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.q.b
        public void c(c0 c0Var, l.b bVar, l.b bVar2) {
            RecyclerView.this.f5187q.J(c0Var);
            RecyclerView.this.n(c0Var, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.q.b
        public void d(c0 c0Var, l.b bVar, l.b bVar2) {
            c0Var.G(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.R) {
                if (recyclerView.f5173d0.b(c0Var, c0Var, bVar, bVar2)) {
                    RecyclerView.this.L0();
                }
            } else if (recyclerView.f5173d0.d(c0Var, bVar, bVar2)) {
                RecyclerView.this.L0();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e implements androidx.recyclerview.widget.b.InterfaceC0083b {
        e() {
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0083b
        public View a(int i10) {
            return RecyclerView.this.getChildAt(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0083b
        public void b(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0 != null) {
                c0VarF0.B(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0083b
        public int c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0083b
        public void d() {
            int iC = c();
            for (int i10 = 0; i10 < iC; i10++) {
                View viewA = a(i10);
                RecyclerView.this.z(viewA);
                viewA.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0083b
        public int e(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0083b
        public c0 f(View view) {
            return RecyclerView.f0(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0083b
        public void g(int i10) {
            c0 c0VarF0;
            View viewA = a(i10);
            if (viewA != null && (c0VarF0 = RecyclerView.f0(viewA)) != null) {
                if (c0VarF0.x() && !c0VarF0.J()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + c0VarF0 + RecyclerView.this.P());
                }
                c0VarF0.b(Spliterator.NONNULL);
            }
            RecyclerView.this.detachViewFromParent(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0083b
        public void h(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0 != null) {
                c0VarF0.C(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0083b
        public void i(View view, int i10) {
            RecyclerView.this.addView(view, i10);
            RecyclerView.this.y(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0083b
        public void j(int i10) {
            View childAt = RecyclerView.this.getChildAt(i10);
            if (childAt != null) {
                RecyclerView.this.z(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0083b
        public void k(View view, int i10, ViewGroup.LayoutParams layoutParams) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0 != null) {
                if (!c0VarF0.x() && !c0VarF0.J()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + c0VarF0 + RecyclerView.this.P());
                }
                c0VarF0.f();
            }
            RecyclerView.this.attachViewToParent(view, i10, layoutParams);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class f implements androidx.recyclerview.widget.a.InterfaceC0082a {
        f() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0082a
        public void a(int i10, int i11) {
            RecyclerView.this.B0(i10, i11);
            RecyclerView.this.f5204y0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0082a
        public void b(androidx.recyclerview.widget.a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0082a
        public void c(int i10, int i11, Object obj) {
            RecyclerView.this.v1(i10, i11, obj);
            RecyclerView.this.f5206z0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0082a
        public void d(androidx.recyclerview.widget.a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0082a
        public c0 e(int i10) {
            c0 c0VarZ = RecyclerView.this.Z(i10, true);
            if (c0VarZ == null || RecyclerView.this.f5193t.n(c0VarZ.f5217a)) {
                return null;
            }
            return c0VarZ;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0082a
        public void f(int i10, int i11) {
            RecyclerView.this.C0(i10, i11, false);
            RecyclerView.this.f5204y0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0082a
        public void g(int i10, int i11) {
            RecyclerView.this.A0(i10, i11);
            RecyclerView.this.f5204y0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0082a
        public void h(int i10, int i11) {
            RecyclerView.this.C0(i10, i11, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f5204y0 = true;
            recyclerView.f5198v0.f5313d += i11;
        }

        void i(androidx.recyclerview.widget.a.b bVar) {
            int i10 = bVar.f5375a;
            if (i10 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.B.U0(recyclerView, bVar.f5376b, bVar.f5378d);
                return;
            }
            if (i10 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.B.X0(recyclerView2, bVar.f5376b, bVar.f5378d);
            } else if (i10 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.B.Z0(recyclerView3, bVar.f5376b, bVar.f5378d, bVar.f5377c);
            } else {
                if (i10 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.B.W0(recyclerView4, bVar.f5376b, bVar.f5378d, 1);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class g<VH extends c0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f5238a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5239b = false;

        public final void a(VH c0Var, int i10) {
            c0Var.f5219c = i10;
            if (g()) {
                c0Var.f5221e = d(i10);
            }
            c0Var.F(1, 519);
            z3.o.a("RV OnBindView");
            j(c0Var, i10, c0Var.o());
            c0Var.d();
            ViewGroup.LayoutParams layoutParams = c0Var.f5217a.getLayoutParams();
            if (layoutParams instanceof p) {
                ((p) layoutParams).f5277c = true;
            }
            z3.o.b();
        }

        public final VH b(ViewGroup viewGroup, int i10) {
            try {
                z3.o.a("RV CreateView");
                VH c0VarK = k(viewGroup, i10);
                if (c0VarK.f5217a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                c0VarK.f5222f = i10;
                z3.o.b();
                return c0VarK;
            } catch (Throwable th) {
                z3.o.b();
                throw th;
            }
        }

        public abstract int c();

        public long d(int i10) {
            return -1L;
        }

        public int e(int i10) {
            return 0;
        }

        public final boolean f() {
            return this.f5238a.a();
        }

        public final boolean g() {
            return this.f5239b;
        }

        public void h(RecyclerView recyclerView) {
        }

        public abstract void i(VH c0Var, int i10);

        public void j(VH c0Var, int i10, List list) {
            i(c0Var, i10);
        }

        public abstract VH k(ViewGroup viewGroup, int i10);

        public void l(RecyclerView recyclerView) {
        }

        public boolean m(VH c0Var) {
            return false;
        }

        public void n(VH c0Var) {
        }

        public void o(VH c0Var) {
        }

        public void p(VH c0Var) {
        }

        public void q(i iVar) {
            this.f5238a.registerObserver(iVar);
        }

        public void r(boolean z10) {
            if (f()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f5239b = z10;
        }

        public void s(i iVar) {
            this.f5238a.unregisterObserver(iVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class h extends Observable {
        h() {
        }

        public boolean a() {
            return !this.mObservers.isEmpty();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class i {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface j {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class k {
        protected EdgeEffect a(RecyclerView recyclerView, int i10) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f5240a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList f5241b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f5242c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f5243d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f5244e = 250;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f5245f = 250;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        interface a {
            void a(c0 c0Var);
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f5246a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f5247b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f5248c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f5249d;

            public b a(c0 c0Var) {
                return b(c0Var, 0);
            }

            public b b(c0 c0Var, int i10) {
                View view = c0Var.f5217a;
                this.f5246a = view.getLeft();
                this.f5247b = view.getTop();
                this.f5248c = view.getRight();
                this.f5249d = view.getBottom();
                return this;
            }
        }

        static int e(c0 c0Var) {
            int i10 = c0Var.f5226j;
            int i11 = i10 & 14;
            if (c0Var.t()) {
                return 4;
            }
            if ((i10 & 4) == 0) {
                int iN = c0Var.n();
                int iJ = c0Var.j();
                if (iN != -1 && iJ != -1 && iN != iJ) {
                    return i11 | 2048;
                }
            }
            return i11;
        }

        public abstract boolean a(c0 c0Var, b bVar, b bVar2);

        public abstract boolean b(c0 c0Var, c0 c0Var2, b bVar, b bVar2);

        public abstract boolean c(c0 c0Var, b bVar, b bVar2);

        public abstract boolean d(c0 c0Var, b bVar, b bVar2);

        public abstract boolean f(c0 c0Var);

        public boolean g(c0 c0Var, List list) {
            return f(c0Var);
        }

        public final void h(c0 c0Var) {
            r(c0Var);
            a aVar = this.f5240a;
            if (aVar != null) {
                aVar.a(c0Var);
            }
        }

        public final void i() {
            if (this.f5241b.size() <= 0) {
                this.f5241b.clear();
            } else {
                g0.a(this.f5241b.get(0));
                throw null;
            }
        }

        public abstract void j(c0 c0Var);

        public abstract void k();

        public long l() {
            return this.f5242c;
        }

        public long m() {
            return this.f5245f;
        }

        public long n() {
            return this.f5244e;
        }

        public long o() {
            return this.f5243d;
        }

        public abstract boolean p();

        public b q() {
            return new b();
        }

        public void r(c0 c0Var) {
        }

        public b s(z zVar, c0 c0Var) {
            return q().a(c0Var);
        }

        public b t(z zVar, c0 c0Var, int i10, List list) {
            return q().a(c0Var);
        }

        public abstract void u();

        void v(a aVar) {
            this.f5240a = aVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class m implements l.a {
        m() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l.a
        public void a(c0 c0Var) {
            c0Var.G(true);
            if (c0Var.f5224h != null && c0Var.f5225i == null) {
                c0Var.f5224h = null;
            }
            c0Var.f5225i = null;
            if (c0Var.I() || RecyclerView.this.U0(c0Var.f5217a) || !c0Var.x()) {
                return;
            }
            RecyclerView.this.removeDetachedView(c0Var.f5217a, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class n {
        public void d(Rect rect, int i10, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void e(Rect rect, View view, RecyclerView recyclerView, z zVar) {
            d(rect, ((p) view.getLayoutParams()).a(), recyclerView);
        }

        public void f(Canvas canvas, RecyclerView recyclerView) {
        }

        public void g(Canvas canvas, RecyclerView recyclerView, z zVar) {
            f(canvas, recyclerView);
        }

        public void h(Canvas canvas, RecyclerView recyclerView) {
        }

        public void i(Canvas canvas, RecyclerView recyclerView, z zVar) {
            h(canvas, recyclerView);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.recyclerview.widget.b f5251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView f5252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.recyclerview.widget.p.b f5253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.recyclerview.widget.p.b f5254d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.recyclerview.widget.p f5255e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        androidx.recyclerview.widget.p f5256f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        y f5257g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f5258h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f5259i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f5260j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f5261k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f5262l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f5263m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f5264n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f5265o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f5266p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f5267q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f5268r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a implements androidx.recyclerview.widget.p.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.p.b
            public View a(int i10) {
                return o.this.J(i10);
            }

            @Override // androidx.recyclerview.widget.p.b
            public int b(View view) {
                return o.this.R(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.p.b
            public int c() {
                return o.this.g0();
            }

            @Override // androidx.recyclerview.widget.p.b
            public int d() {
                return o.this.r0() - o.this.h0();
            }

            @Override // androidx.recyclerview.widget.p.b
            public int e(View view) {
                return o.this.U(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).rightMargin;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class b implements androidx.recyclerview.widget.p.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.p.b
            public View a(int i10) {
                return o.this.J(i10);
            }

            @Override // androidx.recyclerview.widget.p.b
            public int b(View view) {
                return o.this.V(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.p.b
            public int c() {
                return o.this.j0();
            }

            @Override // androidx.recyclerview.widget.p.b
            public int d() {
                return o.this.X() - o.this.e0();
            }

            @Override // androidx.recyclerview.widget.p.b
            public int e(View view) {
                return o.this.P(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).bottomMargin;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public interface c {
            void a(int i10, int i11);
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f5271a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f5272b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f5273c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f5274d;
        }

        public o() {
            a aVar = new a();
            this.f5253c = aVar;
            b bVar = new b();
            this.f5254d = bVar;
            this.f5255e = new androidx.recyclerview.widget.p(aVar);
            this.f5256f = new androidx.recyclerview.widget.p(bVar);
            this.f5258h = false;
            this.f5259i = false;
            this.f5260j = false;
            this.f5261k = true;
            this.f5262l = true;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001b  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int L(int i10, int i11, int i12, int i13, boolean z10) {
            int iMax = Math.max(0, i10 - i12);
            if (z10) {
                if (i13 >= 0) {
                    i11 = 1073741824;
                } else if (i13 != -1 || (i11 != Integer.MIN_VALUE && (i11 == 0 || i11 != 1073741824))) {
                    i11 = 0;
                    i13 = 0;
                } else {
                    i13 = iMax;
                }
            } else if (i13 >= 0) {
                i11 = 1073741824;
            } else {
                if (i13 != -1) {
                    if (i13 == -2) {
                        i11 = (i11 == Integer.MIN_VALUE || i11 == 1073741824) ? IntCompanionObject.MIN_VALUE : 0;
                    } else {
                        i11 = 0;
                        i13 = 0;
                    }
                }
                i13 = iMax;
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        private int[] M(View view, Rect rect) {
            int iG0 = g0();
            int iJ0 = j0();
            int iR0 = r0() - h0();
            int iX = X() - e0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i10 = left - iG0;
            int iMin = Math.min(0, i10);
            int i11 = top - iJ0;
            int iMin2 = Math.min(0, i11);
            int i12 = iWidth - iR0;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, iHeight - iX);
            if (a0() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i10, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i12);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i11, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        private void g(View view, int i10, boolean z10) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (z10 || c0VarF0.v()) {
                this.f5252b.f5195u.b(c0VarF0);
            } else {
                this.f5252b.f5195u.p(c0VarF0);
            }
            p pVar = (p) view.getLayoutParams();
            if (c0VarF0.L() || c0VarF0.w()) {
                if (c0VarF0.w()) {
                    c0VarF0.K();
                } else {
                    c0VarF0.e();
                }
                this.f5251a.c(view, i10, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f5252b) {
                int iM = this.f5251a.m(view);
                if (i10 == -1) {
                    i10 = this.f5251a.g();
                }
                if (iM == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f5252b.indexOfChild(view) + this.f5252b.P());
                }
                if (iM != i10) {
                    this.f5252b.B.E0(iM, i10);
                }
            } else {
                this.f5251a.a(view, i10, false);
                pVar.f5277c = true;
                y yVar = this.f5257g;
                if (yVar != null && yVar.h()) {
                    this.f5257g.k(view);
                }
            }
            if (pVar.f5278d) {
                c0VarF0.f5217a.invalidate();
                pVar.f5278d = false;
            }
        }

        public static d l0(Context context, AttributeSet attributeSet, int i10, int i11) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v5.c.f20845f, i10, i11);
            dVar.f5271a = typedArrayObtainStyledAttributes.getInt(v5.c.f20846g, 1);
            dVar.f5272b = typedArrayObtainStyledAttributes.getInt(v5.c.f20856q, 1);
            dVar.f5273c = typedArrayObtainStyledAttributes.getBoolean(v5.c.f20855p, false);
            dVar.f5274d = typedArrayObtainStyledAttributes.getBoolean(v5.c.f20857r, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        public static int o(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i11, i12) : size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        private boolean w0(RecyclerView recyclerView, int i10, int i11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iG0 = g0();
            int iJ0 = j0();
            int iR0 = r0() - h0();
            int iX = X() - e0();
            Rect rect = this.f5252b.f5201x;
            Q(focusedChild, rect);
            return rect.left - i10 < iR0 && rect.right - i10 > iG0 && rect.top - i11 < iX && rect.bottom - i11 > iJ0;
        }

        private void y1(u uVar, int i10, View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0.J()) {
                return;
            }
            if (c0VarF0.t() && !c0VarF0.v() && !this.f5252b.A.g()) {
                t1(i10);
                uVar.C(c0VarF0);
            } else {
                y(i10);
                uVar.D(view);
                this.f5252b.f5195u.k(c0VarF0);
            }
        }

        private void z(int i10, View view) {
            this.f5251a.d(i10);
        }

        private static boolean z0(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i10;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i10;
            }
            return true;
        }

        void A(RecyclerView recyclerView) {
            this.f5259i = true;
            J0(recyclerView);
        }

        public boolean A0() {
            y yVar = this.f5257g;
            return yVar != null && yVar.h();
        }

        public abstract void A1(int i10);

        void B(RecyclerView recyclerView, u uVar) {
            this.f5259i = false;
            L0(recyclerView, uVar);
        }

        public boolean B0(View view, boolean z10, boolean z11) {
            boolean z12 = this.f5255e.b(view, 24579) && this.f5256f.b(view, 24579);
            return z10 ? z12 : !z12;
        }

        public int B1(int i10, u uVar, z zVar) {
            return 0;
        }

        public View C(View view) {
            View viewR;
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView == null || (viewR = recyclerView.R(view)) == null || this.f5251a.n(viewR)) {
                return null;
            }
            return viewR;
        }

        public void C0(View view, int i10, int i11, int i12, int i13) {
            p pVar = (p) view.getLayoutParams();
            Rect rect = pVar.f5276b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) pVar).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) pVar).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) pVar).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
        }

        void C1(RecyclerView recyclerView) {
            D1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public View D(int i10) {
            int iK = K();
            for (int i11 = 0; i11 < iK; i11++) {
                View viewJ = J(i11);
                c0 c0VarF0 = RecyclerView.f0(viewJ);
                if (c0VarF0 != null && c0VarF0.m() == i10 && !c0VarF0.J() && (this.f5252b.f5198v0.e() || !c0VarF0.v())) {
                    return viewJ;
                }
            }
            return null;
        }

        public void D0(View view, int i10, int i11) {
            p pVar = (p) view.getLayoutParams();
            Rect rectJ0 = this.f5252b.j0(view);
            int i12 = i10 + rectJ0.left + rectJ0.right;
            int i13 = i11 + rectJ0.top + rectJ0.bottom;
            int iL = L(r0(), s0(), g0() + h0() + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin + i12, ((ViewGroup.MarginLayoutParams) pVar).width, l());
            int iL2 = L(X(), Y(), j0() + e0() + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) pVar).height, m());
            if (I1(view, iL, iL2, pVar)) {
                view.measure(iL, iL2);
            }
        }

        void D1(int i10, int i11) {
            this.f5267q = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f5265o = mode;
            if (mode == 0 && !RecyclerView.N0) {
                this.f5267q = 0;
            }
            this.f5268r = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f5266p = mode2;
            if (mode2 != 0 || RecyclerView.N0) {
                return;
            }
            this.f5268r = 0;
        }

        public abstract p E();

        public void E0(int i10, int i11) {
            View viewJ = J(i10);
            if (viewJ != null) {
                y(i10);
                i(viewJ, i11);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i10 + this.f5252b.toString());
            }
        }

        public void E1(int i10, int i11) {
            this.f5252b.setMeasuredDimension(i10, i11);
        }

        public p F(Context context, AttributeSet attributeSet) {
            return new p(context, attributeSet);
        }

        public void F0(int i10) {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView != null) {
                recyclerView.y0(i10);
            }
        }

        public void F1(Rect rect, int i10, int i11) {
            E1(o(i10, rect.width() + g0() + h0(), d0()), o(i11, rect.height() + j0() + e0(), c0()));
        }

        public p G(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof p) {
                return new p((p) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new p((ViewGroup.MarginLayoutParams) layoutParams) : new p(layoutParams);
        }

        public void G0(int i10) {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView != null) {
                recyclerView.z0(i10);
            }
        }

        void G1(int i10, int i11) {
            int iK = K();
            if (iK == 0) {
                this.f5252b.w(i10, i11);
                return;
            }
            int i12 = IntCompanionObject.MIN_VALUE;
            int i13 = IntCompanionObject.MIN_VALUE;
            int i14 = IntCompanionObject.MAX_VALUE;
            int i15 = IntCompanionObject.MAX_VALUE;
            for (int i16 = 0; i16 < iK; i16++) {
                View viewJ = J(i16);
                Rect rect = this.f5252b.f5201x;
                Q(viewJ, rect);
                int i17 = rect.left;
                if (i17 < i14) {
                    i14 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i15) {
                    i15 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i13) {
                    i13 = i20;
                }
            }
            this.f5252b.f5201x.set(i14, i15, i12, i13);
            F1(this.f5252b.f5201x, i10, i11);
        }

        public int H() {
            return -1;
        }

        public void H0(g gVar, g gVar2) {
        }

        void H1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f5252b = null;
                this.f5251a = null;
                this.f5267q = 0;
                this.f5268r = 0;
            } else {
                this.f5252b = recyclerView;
                this.f5251a = recyclerView.f5193t;
                this.f5267q = recyclerView.getWidth();
                this.f5268r = recyclerView.getHeight();
            }
            this.f5265o = 1073741824;
            this.f5266p = 1073741824;
        }

        public int I(View view) {
            return ((p) view.getLayoutParams()).f5276b.bottom;
        }

        public boolean I0(RecyclerView recyclerView, ArrayList arrayList, int i10, int i11) {
            return false;
        }

        boolean I1(View view, int i10, int i11, p pVar) {
            return (!view.isLayoutRequested() && this.f5261k && z0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) pVar).width) && z0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public View J(int i10) {
            androidx.recyclerview.widget.b bVar = this.f5251a;
            if (bVar != null) {
                return bVar.f(i10);
            }
            return null;
        }

        public void J0(RecyclerView recyclerView) {
        }

        boolean J1() {
            return false;
        }

        public int K() {
            androidx.recyclerview.widget.b bVar = this.f5251a;
            if (bVar != null) {
                return bVar.g();
            }
            return 0;
        }

        public void K0(RecyclerView recyclerView) {
        }

        boolean K1(View view, int i10, int i11, p pVar) {
            return (this.f5261k && z0(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) pVar).width) && z0(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public void L0(RecyclerView recyclerView, u uVar) {
            K0(recyclerView);
        }

        public abstract void L1(RecyclerView recyclerView, z zVar, int i10);

        public View M0(View view, int i10, u uVar, z zVar) {
            return null;
        }

        public void M1(y yVar) {
            y yVar2 = this.f5257g;
            if (yVar2 != null && yVar != yVar2 && yVar2.h()) {
                this.f5257g.r();
            }
            this.f5257g = yVar;
            yVar.q(this.f5252b, this);
        }

        public boolean N() {
            RecyclerView recyclerView = this.f5252b;
            return recyclerView != null && recyclerView.f5197v;
        }

        public void N0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f5252b;
            O0(recyclerView.f5187q, recyclerView.f5198v0, accessibilityEvent);
        }

        void N1() {
            y yVar = this.f5257g;
            if (yVar != null) {
                yVar.r();
            }
        }

        public int O(u uVar, z zVar) {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView == null || recyclerView.A == null || !l()) {
                return 1;
            }
            return this.f5252b.A.c();
        }

        public void O0(u uVar, z zVar, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z10 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f5252b.canScrollVertically(-1) && !this.f5252b.canScrollHorizontally(-1) && !this.f5252b.canScrollHorizontally(1)) {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            g gVar = this.f5252b.A;
            if (gVar != null) {
                accessibilityEvent.setItemCount(gVar.c());
            }
        }

        public boolean O1() {
            return false;
        }

        public int P(View view) {
            return view.getBottom() + I(view);
        }

        public void P0(u uVar, z zVar, k0 k0Var) {
            if (this.f5252b.canScrollVertically(-1) || this.f5252b.canScrollHorizontally(-1)) {
                k0Var.a(ConstantsKt.DEFAULT_BUFFER_SIZE);
                k0Var.N0(true);
            }
            if (this.f5252b.canScrollVertically(1) || this.f5252b.canScrollHorizontally(1)) {
                k0Var.a(4096);
                k0Var.N0(true);
            }
            k0Var.o0(k0.e.a(n0(uVar, zVar), O(uVar, zVar), y0(uVar, zVar), o0(uVar, zVar)));
        }

        public void Q(View view, Rect rect) {
            RecyclerView.g0(view, rect);
        }

        void Q0(k0 k0Var) {
            RecyclerView recyclerView = this.f5252b;
            P0(recyclerView.f5187q, recyclerView.f5198v0, k0Var);
        }

        public int R(View view) {
            return view.getLeft() - b0(view);
        }

        void R0(View view, k0 k0Var) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0 == null || c0VarF0.v() || this.f5251a.n(c0VarF0.f5217a)) {
                return;
            }
            RecyclerView recyclerView = this.f5252b;
            S0(recyclerView.f5187q, recyclerView.f5198v0, view, k0Var);
        }

        public int S(View view) {
            Rect rect = ((p) view.getLayoutParams()).f5276b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void S0(u uVar, z zVar, View view, k0 k0Var) {
            k0Var.p0(k0.f.a(m() ? k0(view) : 0, 1, l() ? k0(view) : 0, 1, false, false));
        }

        public int T(View view) {
            Rect rect = ((p) view.getLayoutParams()).f5276b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public View T0(View view, int i10) {
            return null;
        }

        public int U(View view) {
            return view.getRight() + m0(view);
        }

        public void U0(RecyclerView recyclerView, int i10, int i11) {
        }

        public int V(View view) {
            return view.getTop() - p0(view);
        }

        public void V0(RecyclerView recyclerView) {
        }

        public View W() {
            View focusedChild;
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f5251a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void W0(RecyclerView recyclerView, int i10, int i11, int i12) {
        }

        public int X() {
            return this.f5268r;
        }

        public void X0(RecyclerView recyclerView, int i10, int i11) {
        }

        public int Y() {
            return this.f5266p;
        }

        public void Y0(RecyclerView recyclerView, int i10, int i11) {
        }

        public int Z() {
            RecyclerView recyclerView = this.f5252b;
            g adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.c();
            }
            return 0;
        }

        public void Z0(RecyclerView recyclerView, int i10, int i11, Object obj) {
            Y0(recyclerView, i10, i11);
        }

        public int a0() {
            return u0.D(this.f5252b);
        }

        public abstract void a1(u uVar, z zVar);

        public int b0(View view) {
            return ((p) view.getLayoutParams()).f5276b.left;
        }

        public void b1(z zVar) {
        }

        public void c(View view) {
            d(view, -1);
        }

        public int c0() {
            return u0.E(this.f5252b);
        }

        public void c1(u uVar, z zVar, int i10, int i11) {
            this.f5252b.w(i10, i11);
        }

        public void d(View view, int i10) {
            g(view, i10, true);
        }

        public int d0() {
            return u0.F(this.f5252b);
        }

        public boolean d1(RecyclerView recyclerView, View view, View view2) {
            return A0() || recyclerView.t0();
        }

        public void e(View view) {
            f(view, -1);
        }

        public int e0() {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public boolean e1(RecyclerView recyclerView, z zVar, View view, View view2) {
            return d1(recyclerView, view, view2);
        }

        public void f(View view, int i10) {
            g(view, i10, false);
        }

        public int f0() {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView != null) {
                return u0.H(recyclerView);
            }
            return 0;
        }

        public void f1(Parcelable parcelable) {
        }

        public int g0() {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public Parcelable g1() {
            return null;
        }

        public void h(String str) {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView != null) {
                recyclerView.o(str);
            }
        }

        public int h0() {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public void h1(int i10) {
        }

        public void i(View view, int i10) {
            j(view, i10, (p) view.getLayoutParams());
        }

        public int i0() {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView != null) {
                return u0.I(recyclerView);
            }
            return 0;
        }

        void i1(y yVar) {
            if (this.f5257g == yVar) {
                this.f5257g = null;
            }
        }

        public void j(View view, int i10, p pVar) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0.v()) {
                this.f5252b.f5195u.b(c0VarF0);
            } else {
                this.f5252b.f5195u.p(c0VarF0);
            }
            this.f5251a.c(view, i10, pVar, c0VarF0.v());
        }

        public int j0() {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        boolean j1(int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f5252b;
            return k1(recyclerView.f5187q, recyclerView.f5198v0, i10, bundle);
        }

        public void k(View view, Rect rect) {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.j0(view));
            }
        }

        public int k0(View view) {
            return ((p) view.getLayoutParams()).a();
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0044 A[PHI: r8
  0x0044: PHI (r8v8 int) = (r8v4 int), (r8v12 int) binds: [B:24:0x0063, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean k1(u uVar, z zVar, int i10, Bundle bundle) {
            int iX;
            int iR0;
            int i11;
            int i12;
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView == null) {
                return false;
            }
            if (i10 == 4096) {
                iX = recyclerView.canScrollVertically(1) ? (X() - j0()) - e0() : 0;
                if (this.f5252b.canScrollHorizontally(1)) {
                    iR0 = (r0() - g0()) - h0();
                    i11 = iX;
                    i12 = iR0;
                } else {
                    i11 = iX;
                    i12 = 0;
                }
            } else if (i10 != 8192) {
                i12 = 0;
                i11 = 0;
            } else {
                iX = recyclerView.canScrollVertically(-1) ? -((X() - j0()) - e0()) : 0;
                if (this.f5252b.canScrollHorizontally(-1)) {
                    iR0 = -((r0() - g0()) - h0());
                    i11 = iX;
                    i12 = iR0;
                } else {
                    i11 = iX;
                    i12 = 0;
                }
            }
            if (i11 == 0 && i12 == 0) {
                return false;
            }
            this.f5252b.n1(i12, i11, null, IntCompanionObject.MIN_VALUE, true);
            return true;
        }

        public abstract boolean l();

        boolean l1(View view, int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f5252b;
            return m1(recyclerView.f5187q, recyclerView.f5198v0, view, i10, bundle);
        }

        public boolean m() {
            return false;
        }

        public int m0(View view) {
            return ((p) view.getLayoutParams()).f5276b.right;
        }

        public boolean m1(u uVar, z zVar, View view, int i10, Bundle bundle) {
            return false;
        }

        public boolean n(p pVar) {
            return pVar != null;
        }

        public int n0(u uVar, z zVar) {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView == null || recyclerView.A == null || !m()) {
                return 1;
            }
            return this.f5252b.A.c();
        }

        public void n1(u uVar) {
            for (int iK = K() - 1; iK >= 0; iK--) {
                if (!RecyclerView.f0(J(iK)).J()) {
                    q1(iK, uVar);
                }
            }
        }

        public int o0(u uVar, z zVar) {
            return 0;
        }

        void o1(u uVar) {
            int iJ = uVar.j();
            for (int i10 = iJ - 1; i10 >= 0; i10--) {
                View viewN = uVar.n(i10);
                c0 c0VarF0 = RecyclerView.f0(viewN);
                if (!c0VarF0.J()) {
                    c0VarF0.G(false);
                    if (c0VarF0.x()) {
                        this.f5252b.removeDetachedView(viewN, false);
                    }
                    l lVar = this.f5252b.f5173d0;
                    if (lVar != null) {
                        lVar.j(c0VarF0);
                    }
                    c0VarF0.G(true);
                    uVar.y(viewN);
                }
            }
            uVar.e();
            if (iJ > 0) {
                this.f5252b.invalidate();
            }
        }

        public void p(int i10, int i11, z zVar, c cVar) {
        }

        public int p0(View view) {
            return ((p) view.getLayoutParams()).f5276b.top;
        }

        public void p1(View view, u uVar) {
            s1(view);
            uVar.B(view);
        }

        public void q(int i10, c cVar) {
        }

        public void q0(View view, boolean z10, Rect rect) {
            Matrix matrix;
            if (z10) {
                Rect rect2 = ((p) view.getLayoutParams()).f5276b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f5252b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f5252b.f5205z;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void q1(int i10, u uVar) {
            View viewJ = J(i10);
            t1(i10);
            uVar.B(viewJ);
        }

        public abstract int r(z zVar);

        public int r0() {
            return this.f5267q;
        }

        public boolean r1(Runnable runnable) {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public abstract int s(z zVar);

        public int s0() {
            return this.f5265o;
        }

        public void s1(View view) {
            this.f5251a.p(view);
        }

        public abstract int t(z zVar);

        boolean t0() {
            int iK = K();
            for (int i10 = 0; i10 < iK; i10++) {
                ViewGroup.LayoutParams layoutParams = J(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void t1(int i10) {
            if (J(i10) != null) {
                this.f5251a.q(i10);
            }
        }

        public int u(z zVar) {
            return 0;
        }

        public boolean u0() {
            return this.f5259i;
        }

        public boolean u1(RecyclerView recyclerView, View view, Rect rect, boolean z10) {
            return v1(recyclerView, view, rect, z10, false);
        }

        public int v(z zVar) {
            return 0;
        }

        public boolean v0() {
            return this.f5260j;
        }

        public boolean v1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            int[] iArrM = M(view, rect);
            int i10 = iArrM[0];
            int i11 = iArrM[1];
            if ((z11 && !w0(recyclerView, i10, i11)) || (i10 == 0 && i11 == 0)) {
                return false;
            }
            if (z10) {
                recyclerView.scrollBy(i10, i11);
            } else {
                recyclerView.k1(i10, i11);
            }
            return true;
        }

        public int w(z zVar) {
            return 0;
        }

        public void w1() {
            RecyclerView recyclerView = this.f5252b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void x(u uVar) {
            for (int iK = K() - 1; iK >= 0; iK--) {
                y1(uVar, iK, J(iK));
            }
        }

        public final boolean x0() {
            return this.f5262l;
        }

        public void x1() {
            this.f5258h = true;
        }

        public void y(int i10) {
            z(i10, J(i10));
        }

        public boolean y0(u uVar, z zVar) {
            return false;
        }

        public abstract int z1(int i10, u uVar, z zVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class q {
        public abstract boolean a(int i10, int i11);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface r {
        void a(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(boolean z10);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class s {
        public void a(RecyclerView recyclerView, int i10) {
        }

        public abstract void b(RecyclerView recyclerView, int i10, int i11);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SparseArray f5279a = new SparseArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5280b = 0;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ArrayList f5281a = new ArrayList();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f5282b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f5283c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f5284d = 0;

            a() {
            }
        }

        private a g(int i10) {
            a aVar = (a) this.f5279a.get(i10);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f5279a.put(i10, aVar2);
            return aVar2;
        }

        void a() {
            this.f5280b++;
        }

        public void b() {
            for (int i10 = 0; i10 < this.f5279a.size(); i10++) {
                ((a) this.f5279a.valueAt(i10)).f5281a.clear();
            }
        }

        void c() {
            this.f5280b--;
        }

        void d(int i10, long j10) {
            a aVarG = g(i10);
            aVarG.f5284d = j(aVarG.f5284d, j10);
        }

        void e(int i10, long j10) {
            a aVarG = g(i10);
            aVarG.f5283c = j(aVarG.f5283c, j10);
        }

        public c0 f(int i10) {
            a aVar = (a) this.f5279a.get(i10);
            if (aVar == null || aVar.f5281a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = aVar.f5281a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!((c0) arrayList.get(size)).r()) {
                    return (c0) arrayList.remove(size);
                }
            }
            return null;
        }

        void h(g gVar, g gVar2, boolean z10) {
            if (gVar != null) {
                c();
            }
            if (!z10 && this.f5280b == 0) {
                b();
            }
            if (gVar2 != null) {
                a();
            }
        }

        public void i(c0 c0Var) {
            int iL = c0Var.l();
            ArrayList arrayList = g(iL).f5281a;
            if (((a) this.f5279a.get(iL)).f5282b <= arrayList.size()) {
                return;
            }
            c0Var.D();
            arrayList.add(c0Var);
        }

        long j(long j10, long j11) {
            return j10 == 0 ? j11 : ((j10 / 4) * 3) + (j11 / 4);
        }

        boolean k(int i10, long j10, long j11) {
            long j12 = g(i10).f5284d;
            return j12 == 0 || j10 + j12 < j11;
        }

        boolean l(int i10, long j10, long j11) {
            long j12 = g(i10).f5283c;
            return j12 == 0 || j10 + j12 < j11;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ArrayList f5285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList f5286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList f5287c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f5288d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5289e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f5290f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        t f5291g;

        public u() {
            ArrayList arrayList = new ArrayList();
            this.f5285a = arrayList;
            this.f5286b = null;
            this.f5287c = new ArrayList();
            this.f5288d = Collections.unmodifiableList(arrayList);
            this.f5289e = 2;
            this.f5290f = 2;
        }

        private boolean H(c0 c0Var, int i10, int i11, long j10) {
            c0Var.f5234r = RecyclerView.this;
            int iL = c0Var.l();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j10 != LongCompanionObject.MAX_VALUE && !this.f5291g.k(iL, nanoTime, j10)) {
                return false;
            }
            RecyclerView.this.A.a(c0Var, i10);
            this.f5291g.d(c0Var.l(), RecyclerView.this.getNanoTime() - nanoTime);
            b(c0Var);
            if (!RecyclerView.this.f5198v0.e()) {
                return true;
            }
            c0Var.f5223g = i11;
            return true;
        }

        private void b(c0 c0Var) {
            if (RecyclerView.this.s0()) {
                View view = c0Var.f5217a;
                if (u0.B(view) == 0) {
                    u0.y0(view, 1);
                }
                androidx.recyclerview.widget.l lVar = RecyclerView.this.C0;
                if (lVar == null) {
                    return;
                }
                f4.a aVarN = lVar.n();
                if (aVarN instanceof androidx.recyclerview.widget.l.a) {
                    ((androidx.recyclerview.widget.l.a) aVarN).o(view);
                }
                u0.o0(view, aVarN);
            }
        }

        private void q(ViewGroup viewGroup, boolean z10) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z10) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        private void r(c0 c0Var) {
            View view = c0Var.f5217a;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        void A(int i10) {
            a((c0) this.f5287c.get(i10), true);
            this.f5287c.remove(i10);
        }

        public void B(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0.x()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (c0VarF0.w()) {
                c0VarF0.K();
            } else if (c0VarF0.L()) {
                c0VarF0.e();
            }
            C(c0VarF0);
            if (RecyclerView.this.f5173d0 == null || c0VarF0.u()) {
                return;
            }
            RecyclerView.this.f5173d0.j(c0VarF0);
        }

        void C(c0 c0Var) {
            boolean z10;
            boolean z11 = false;
            boolean z12 = true;
            if (c0Var.w() || c0Var.f5217a.getParent() != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(c0Var.w());
                sb2.append(" isAttached:");
                sb2.append(c0Var.f5217a.getParent() != null);
                sb2.append(RecyclerView.this.P());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (c0Var.x()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + c0Var + RecyclerView.this.P());
            }
            if (c0Var.J()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.P());
            }
            boolean zH = c0Var.h();
            g gVar = RecyclerView.this.A;
            if ((gVar != null && zH && gVar.m(c0Var)) || c0Var.u()) {
                if (this.f5290f <= 0 || c0Var.p(526)) {
                    z10 = false;
                } else {
                    int size = this.f5287c.size();
                    if (size >= this.f5290f && size > 0) {
                        A(0);
                        size--;
                    }
                    if (RecyclerView.P0 && size > 0 && !RecyclerView.this.f5196u0.d(c0Var.f5219c)) {
                        int i10 = size - 1;
                        while (i10 >= 0) {
                            if (!RecyclerView.this.f5196u0.d(((c0) this.f5287c.get(i10)).f5219c)) {
                                break;
                            } else {
                                i10--;
                            }
                        }
                        size = i10 + 1;
                    }
                    this.f5287c.add(size, c0Var);
                    z10 = true;
                }
                if (z10) {
                    z11 = z10;
                    z12 = false;
                } else {
                    a(c0Var, true);
                    z11 = z10;
                }
            } else {
                z12 = false;
            }
            RecyclerView.this.f5195u.q(c0Var);
            if (z11 || z12 || !zH) {
                return;
            }
            c0Var.f5234r = null;
        }

        void D(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (!c0VarF0.p(12) && c0VarF0.y() && !RecyclerView.this.p(c0VarF0)) {
                if (this.f5286b == null) {
                    this.f5286b = new ArrayList();
                }
                c0VarF0.H(this, true);
                this.f5286b.add(c0VarF0);
                return;
            }
            if (!c0VarF0.t() || c0VarF0.v() || RecyclerView.this.A.g()) {
                c0VarF0.H(this, false);
                this.f5285a.add(c0VarF0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.P());
            }
        }

        void E(t tVar) {
            t tVar2 = this.f5291g;
            if (tVar2 != null) {
                tVar2.c();
            }
            this.f5291g = tVar;
            if (tVar == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f5291g.a();
        }

        void F(a0 a0Var) {
        }

        public void G(int i10) {
            this.f5289e = i10;
            K();
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:67:0x014a  */
        /* JADX WARN: Code duplicated, block: B:73:0x0176  */
        /* JADX WARN: Code duplicated, block: B:75:0x017c  */
        /* JADX WARN: Code duplicated, block: B:84:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:85:0x01af  */
        /* JADX WARN: Code duplicated, block: B:87:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:88:0x01c5  */
        /* JADX WARN: Code duplicated, block: B:91:0x01cb A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:93:0x01ce  */
        c0 I(int position, boolean dryRun, long deadline) {
            if (position < 0 || position >= RecyclerView.this.f5198v0.b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + position + "(" + position
                        + "). Item count:" + RecyclerView.this.f5198v0.b() + RecyclerView.this.P());
            }
            c0 holder = null;
            boolean fromScrap = false;
            if (RecyclerView.this.f5198v0.e()) {
                holder = h(position);
                fromScrap = holder != null;
                if (holder == null && (holder = m(position, dryRun)) != null) {
                    if (L(holder)) {
                        fromScrap = true;
                    } else {
                        if (!dryRun) {
                            holder.b(4);
                            if (holder.w()) {
                                RecyclerView.this.removeDetachedView(holder.f5217a, false);
                                holder.K();
                            } else if (holder.L()) {
                                holder.e();
                            }
                            C(holder);
                        }
                        holder = null;
                    }
                }
            }
            if (holder == null) {
                int offset = RecyclerView.this.f5191s.m(position);
                if (offset < 0 || offset >= RecyclerView.this.A.c()) {
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position "
                            + position + "(offset:" + offset + ").state:"
                            + RecyclerView.this.f5198v0.b() + RecyclerView.this.P());
                }
                int type = RecyclerView.this.A.e(offset);
                if (RecyclerView.this.A.g()) {
                    holder = l(RecyclerView.this.A.d(offset), type, dryRun);
                    if (holder != null) {
                        holder.f5219c = offset;
                        fromScrap = true;
                    }
                }
                if (holder == null) {
                    holder = i().f(type);
                    if (holder != null) {
                        holder.D();
                        if (RecyclerView.M0) r(holder);
                    }
                }
                if (holder == null) {
                    long start = RecyclerView.this.getNanoTime();
                    if (deadline != LongCompanionObject.MAX_VALUE && !this.f5291g.l(type, start, deadline)) {
                        return null;
                    }
                    RecyclerView view = RecyclerView.this;
                    holder = view.A.b(view, type);
                    if (RecyclerView.P0 && (view = RecyclerView.V(holder.f5217a)) != null) {
                        holder.f5218b = new WeakReference(view);
                    }
                    this.f5291g.e(type, RecyclerView.this.getNanoTime() - start);
                }
            }
            if (fromScrap && !RecyclerView.this.f5198v0.e() && holder.p(ConstantsKt.DEFAULT_BUFFER_SIZE)) {
                holder.F(0, ConstantsKt.DEFAULT_BUFFER_SIZE);
                if (RecyclerView.this.f5198v0.f5320k) {
                    int flags = l.e(holder) | 4096;
                    RecyclerView view = RecyclerView.this;
                    RecyclerView.this.Q0(holder, view.f5173d0.t(view.f5198v0, holder, flags, holder.o()));
                }
            }
            boolean bound = false;
            if (RecyclerView.this.f5198v0.e() && holder.s()) {
                holder.f5223g = position;
            } else if (!holder.s() || holder.z() || holder.t()) {
                bound = H(holder, RecyclerView.this.f5191s.m(position), position, deadline);
            }
            ViewGroup.LayoutParams params = holder.f5217a.getLayoutParams();
            p layout;
            if (params == null) {
                layout = (p) RecyclerView.this.generateDefaultLayoutParams();
                holder.f5217a.setLayoutParams(layout);
            } else if (!RecyclerView.this.checkLayoutParams(params)) {
                layout = (p) RecyclerView.this.generateLayoutParams(params);
                holder.f5217a.setLayoutParams(layout);
            } else {
                layout = (p) params;
            }
            layout.f5275a = holder;
            layout.f5278d = fromScrap && bound;
            return holder;
        }

        void J(c0 c0Var) {
            if (c0Var.f5231o) {
                this.f5286b.remove(c0Var);
            } else {
                this.f5285a.remove(c0Var);
            }
            c0Var.f5230n = null;
            c0Var.f5231o = false;
            c0Var.e();
        }

        void K() {
            o oVar = RecyclerView.this.B;
            this.f5290f = this.f5289e + (oVar != null ? oVar.f5263m : 0);
            for (int size = this.f5287c.size() - 1; size >= 0 && this.f5287c.size() > this.f5290f; size--) {
                A(size);
            }
        }

        boolean L(c0 c0Var) {
            if (c0Var.v()) {
                return RecyclerView.this.f5198v0.e();
            }
            int i10 = c0Var.f5219c;
            if (i10 >= 0 && i10 < RecyclerView.this.A.c()) {
                if (RecyclerView.this.f5198v0.e() || RecyclerView.this.A.e(c0Var.f5219c) == c0Var.l()) {
                    return !RecyclerView.this.A.g() || c0Var.k() == RecyclerView.this.A.d(c0Var.f5219c);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + c0Var + RecyclerView.this.P());
        }

        void M(int i10, int i11) {
            int i12;
            int i13 = i11 + i10;
            for (int size = this.f5287c.size() - 1; size >= 0; size--) {
                c0 c0Var = (c0) this.f5287c.get(size);
                if (c0Var != null && (i12 = c0Var.f5219c) >= i10 && i12 < i13) {
                    c0Var.b(2);
                    A(size);
                }
            }
        }

        void a(c0 c0Var, boolean z10) {
            RecyclerView.r(c0Var);
            View view = c0Var.f5217a;
            androidx.recyclerview.widget.l lVar = RecyclerView.this.C0;
            if (lVar != null) {
                f4.a aVarN = lVar.n();
                u0.o0(view, aVarN instanceof androidx.recyclerview.widget.l.a ? ((androidx.recyclerview.widget.l.a) aVarN).n(view) : null);
            }
            if (z10) {
                g(c0Var);
            }
            c0Var.f5234r = null;
            i().i(c0Var);
        }

        public void c() {
            this.f5285a.clear();
            z();
        }

        void d() {
            int size = this.f5287c.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((c0) this.f5287c.get(i10)).c();
            }
            int size2 = this.f5285a.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((c0) this.f5285a.get(i11)).c();
            }
            ArrayList arrayList = this.f5286b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    ((c0) this.f5286b.get(i12)).c();
                }
            }
        }

        void e() {
            this.f5285a.clear();
            ArrayList arrayList = this.f5286b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i10) {
            if (i10 >= 0 && i10 < RecyclerView.this.f5198v0.b()) {
                return !RecyclerView.this.f5198v0.e() ? i10 : RecyclerView.this.f5191s.m(i10);
            }
            throw new IndexOutOfBoundsException("invalid position " + i10 + ". State item count is " + RecyclerView.this.f5198v0.b() + RecyclerView.this.P());
        }

        void g(c0 c0Var) {
            RecyclerView.this.getClass();
            g gVar = RecyclerView.this.A;
            if (gVar != null) {
                gVar.p(c0Var);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f5198v0 != null) {
                recyclerView.f5195u.q(c0Var);
            }
        }

        c0 h(int i10) {
            int size;
            int iM;
            ArrayList arrayList = this.f5286b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    c0 c0Var = (c0) this.f5286b.get(i11);
                    if (!c0Var.L() && c0Var.m() == i10) {
                        c0Var.b(32);
                        return c0Var;
                    }
                }
                if (RecyclerView.this.A.g() && (iM = RecyclerView.this.f5191s.m(i10)) > 0 && iM < RecyclerView.this.A.c()) {
                    long jD = RecyclerView.this.A.d(iM);
                    for (int i12 = 0; i12 < size; i12++) {
                        c0 c0Var2 = (c0) this.f5286b.get(i12);
                        if (!c0Var2.L() && c0Var2.k() == jD) {
                            c0Var2.b(32);
                            return c0Var2;
                        }
                    }
                }
            }
            return null;
        }

        t i() {
            if (this.f5291g == null) {
                this.f5291g = new t();
            }
            return this.f5291g;
        }

        int j() {
            return this.f5285a.size();
        }

        public List k() {
            return this.f5288d;
        }

        c0 l(long j10, int i10, boolean z10) {
            for (int size = this.f5285a.size() - 1; size >= 0; size--) {
                c0 c0Var = (c0) this.f5285a.get(size);
                if (c0Var.k() == j10 && !c0Var.L()) {
                    if (i10 == c0Var.l()) {
                        c0Var.b(32);
                        if (c0Var.v() && !RecyclerView.this.f5198v0.e()) {
                            c0Var.F(2, 14);
                        }
                        return c0Var;
                    }
                    if (!z10) {
                        this.f5285a.remove(size);
                        RecyclerView.this.removeDetachedView(c0Var.f5217a, false);
                        y(c0Var.f5217a);
                    }
                }
            }
            int size2 = this.f5287c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                c0 c0Var2 = (c0) this.f5287c.get(size2);
                if (c0Var2.k() == j10 && !c0Var2.r()) {
                    if (i10 == c0Var2.l()) {
                        if (!z10) {
                            this.f5287c.remove(size2);
                        }
                        return c0Var2;
                    }
                    if (!z10) {
                        A(size2);
                        return null;
                    }
                }
            }
        }

        c0 m(int i10, boolean z10) {
            View viewE;
            int size = this.f5285a.size();
            for (int i11 = 0; i11 < size; i11++) {
                c0 c0Var = (c0) this.f5285a.get(i11);
                if (!c0Var.L() && c0Var.m() == i10 && !c0Var.t() && (RecyclerView.this.f5198v0.f5317h || !c0Var.v())) {
                    c0Var.b(32);
                    return c0Var;
                }
            }
            if (z10 || (viewE = RecyclerView.this.f5193t.e(i10)) == null) {
                int size2 = this.f5287c.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    c0 c0Var2 = (c0) this.f5287c.get(i12);
                    if (!c0Var2.t() && c0Var2.m() == i10 && !c0Var2.r()) {
                        if (!z10) {
                            this.f5287c.remove(i12);
                        }
                        return c0Var2;
                    }
                }
                return null;
            }
            c0 c0VarF0 = RecyclerView.f0(viewE);
            RecyclerView.this.f5193t.s(viewE);
            int iM = RecyclerView.this.f5193t.m(viewE);
            if (iM != -1) {
                RecyclerView.this.f5193t.d(iM);
                D(viewE);
                c0VarF0.b(8224);
                return c0VarF0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + c0VarF0 + RecyclerView.this.P());
        }

        View n(int i10) {
            return ((c0) this.f5285a.get(i10)).f5217a;
        }

        public View o(int i10) {
            return p(i10, false);
        }

        View p(int i10, boolean z10) {
            return I(i10, z10, LongCompanionObject.MAX_VALUE).f5217a;
        }

        void s() {
            int size = this.f5287c.size();
            for (int i10 = 0; i10 < size; i10++) {
                p pVar = (p) ((c0) this.f5287c.get(i10)).f5217a.getLayoutParams();
                if (pVar != null) {
                    pVar.f5277c = true;
                }
            }
        }

        void t() {
            int size = this.f5287c.size();
            for (int i10 = 0; i10 < size; i10++) {
                c0 c0Var = (c0) this.f5287c.get(i10);
                if (c0Var != null) {
                    c0Var.b(6);
                    c0Var.a(null);
                }
            }
            g gVar = RecyclerView.this.A;
            if (gVar == null || !gVar.g()) {
                z();
            }
        }

        void u(int i10, int i11) {
            int size = this.f5287c.size();
            for (int i12 = 0; i12 < size; i12++) {
                c0 c0Var = (c0) this.f5287c.get(i12);
                if (c0Var != null && c0Var.f5219c >= i10) {
                    c0Var.A(i11, true);
                }
            }
        }

        void v(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            if (i10 < i11) {
                i12 = -1;
                i14 = i10;
                i13 = i11;
            } else {
                i12 = 1;
                i13 = i10;
                i14 = i11;
            }
            int size = this.f5287c.size();
            for (int i16 = 0; i16 < size; i16++) {
                c0 c0Var = (c0) this.f5287c.get(i16);
                if (c0Var != null && (i15 = c0Var.f5219c) >= i14 && i15 <= i13) {
                    if (i15 == i10) {
                        c0Var.A(i11 - i10, false);
                    } else {
                        c0Var.A(i12, false);
                    }
                }
            }
        }

        void w(int i10, int i11, boolean z10) {
            int i12 = i10 + i11;
            for (int size = this.f5287c.size() - 1; size >= 0; size--) {
                c0 c0Var = (c0) this.f5287c.get(size);
                if (c0Var != null) {
                    int i13 = c0Var.f5219c;
                    if (i13 >= i12) {
                        c0Var.A(-i11, z10);
                    } else if (i13 >= i10) {
                        c0Var.b(8);
                        A(size);
                    }
                }
            }
        }

        void x(g gVar, g gVar2, boolean z10) {
            c();
            i().h(gVar, gVar2, z10);
        }

        void y(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            c0VarF0.f5230n = null;
            c0VarF0.f5231o = false;
            c0VarF0.e();
            C(c0VarF0);
        }

        void z() {
            for (int size = this.f5287c.size() - 1; size >= 0; size--) {
                A(size);
            }
            this.f5287c.clear();
            if (RecyclerView.P0) {
                RecyclerView.this.f5196u0.b();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface v {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class w extends i {
        w() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RecyclerView f5296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private o f5297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f5298d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5299e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f5300f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f5302h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f5295a = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final a f5301g = new a(0, 0);

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f5303a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f5304b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f5305c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f5306d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Interpolator f5307e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f5308f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f5309g;

            public a(int i10, int i11) {
                this(i10, i11, IntCompanionObject.MIN_VALUE, null);
            }

            private void e() {
                if (this.f5307e != null && this.f5305c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f5305c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.f5306d >= 0;
            }

            public void b(int i10) {
                this.f5306d = i10;
            }

            void c(RecyclerView recyclerView) {
                int i10 = this.f5306d;
                if (i10 >= 0) {
                    this.f5306d = -1;
                    recyclerView.v0(i10);
                    this.f5308f = false;
                } else {
                    if (!this.f5308f) {
                        this.f5309g = 0;
                        return;
                    }
                    e();
                    recyclerView.f5192s0.f(this.f5303a, this.f5304b, this.f5305c, this.f5307e);
                    int i11 = this.f5309g + 1;
                    this.f5309g = i11;
                    if (i11 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f5308f = false;
                }
            }

            public void d(int i10, int i11, int i12, Interpolator interpolator) {
                this.f5303a = i10;
                this.f5304b = i11;
                this.f5305c = i12;
                this.f5307e = interpolator;
                this.f5308f = true;
            }

            public a(int i10, int i11, int i12, Interpolator interpolator) {
                this.f5306d = -1;
                this.f5308f = false;
                this.f5309g = 0;
                this.f5303a = i10;
                this.f5304b = i11;
                this.f5305c = i12;
                this.f5307e = interpolator;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public interface b {
            PointF b(int i10);
        }

        public PointF a(int i10) {
            Object objE = e();
            if (objE instanceof b) {
                return ((b) objE).b(i10);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i10) {
            return this.f5296b.B.D(i10);
        }

        public int c() {
            return this.f5296b.B.K();
        }

        public int d(View view) {
            return this.f5296b.d0(view);
        }

        public o e() {
            return this.f5297c;
        }

        public int f() {
            return this.f5295a;
        }

        public boolean g() {
            return this.f5298d;
        }

        public boolean h() {
            return this.f5299e;
        }

        protected void i(PointF pointF) {
            float f10 = pointF.x;
            float f11 = pointF.y;
            float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        void j(int i10, int i11) {
            PointF pointFA;
            RecyclerView recyclerView = this.f5296b;
            if (this.f5295a == -1 || recyclerView == null) {
                r();
            }
            if (this.f5298d && this.f5300f == null && this.f5297c != null && (pointFA = a(this.f5295a)) != null) {
                float f10 = pointFA.x;
                if (f10 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.f1((int) Math.signum(f10), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f5298d = false;
            View view = this.f5300f;
            if (view != null) {
                if (d(view) == this.f5295a) {
                    o(this.f5300f, recyclerView.f5198v0, this.f5301g);
                    this.f5301g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f5300f = null;
                }
            }
            if (this.f5299e) {
                l(i10, i11, recyclerView.f5198v0, this.f5301g);
                boolean zA = this.f5301g.a();
                this.f5301g.c(recyclerView);
                if (zA && this.f5299e) {
                    this.f5298d = true;
                    recyclerView.f5192s0.e();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f5300f = view;
            }
        }

        protected abstract void l(int i10, int i11, z zVar, a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(View view, z zVar, a aVar);

        public void p(int i10) {
            this.f5295a = i10;
        }

        void q(RecyclerView recyclerView, o oVar) {
            recyclerView.f5192s0.g();
            if (this.f5302h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f5296b = recyclerView;
            this.f5297c = oVar;
            int i10 = this.f5295a;
            if (i10 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f5198v0.f5310a = i10;
            this.f5299e = true;
            this.f5298d = true;
            this.f5300f = b(f());
            m();
            this.f5296b.f5192s0.e();
            this.f5302h = true;
        }

        protected final void r() {
            if (this.f5299e) {
                this.f5299e = false;
                n();
                this.f5296b.f5198v0.f5310a = -1;
                this.f5300f = null;
                this.f5295a = -1;
                this.f5298d = false;
                this.f5297c.i1(this);
                this.f5297c = null;
                this.f5296b = null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray f5311b;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f5322m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        long f5323n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f5324o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f5325p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f5326q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5310a = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5312c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5313d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f5314e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f5315f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f5316g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f5317h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f5318i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f5319j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f5320k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f5321l = false;

        void a(int i10) {
            if ((this.f5314e & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f5314e));
        }

        public int b() {
            return this.f5317h ? this.f5312c - this.f5313d : this.f5315f;
        }

        public int c() {
            return this.f5310a;
        }

        public boolean d() {
            return this.f5310a != -1;
        }

        public boolean e() {
            return this.f5317h;
        }

        void f(g gVar) {
            this.f5314e = 1;
            this.f5315f = gVar.c();
            this.f5317h = false;
            this.f5318i = false;
            this.f5319j = false;
        }

        public boolean g() {
            return this.f5321l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f5310a + ", mData=" + this.f5311b + ", mItemCount=" + this.f5315f + ", mIsMeasuring=" + this.f5319j + ", mPreviousLayoutItemCount=" + this.f5312c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f5313d + ", mStructureChanged=" + this.f5316g + ", mInPreLayout=" + this.f5317h + ", mRunSimpleAnimations=" + this.f5320k + ", mRunPredictiveAnimations=" + this.f5321l + '}';
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        M0 = false;
        N0 = i10 >= 23;
        O0 = true;
        P0 = true;
        Q0 = false;
        R0 = false;
        Class cls = Integer.TYPE;
        S0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        T0 = new c();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, v5.a.f20836a);
    }

    private void A() {
        int i10 = this.N;
        this.N = 0;
        if (i10 == 0 || !s0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        g4.b.c(accessibilityEventObtain, i10);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void C() {
        this.f5198v0.a(1);
        Q(this.f5198v0);
        this.f5198v0.f5319j = false;
        p1();
        this.f5195u.f();
        F0();
        N0();
        c1();
        z zVar = this.f5198v0;
        zVar.f5318i = zVar.f5320k && this.f5206z0;
        this.f5206z0 = false;
        this.f5204y0 = false;
        zVar.f5317h = zVar.f5321l;
        zVar.f5315f = this.A.c();
        U(this.D0);
        if (this.f5198v0.f5320k) {
            int iG = this.f5193t.g();
            for (int i10 = 0; i10 < iG; i10++) {
                c0 c0VarF0 = f0(this.f5193t.f(i10));
                if (!c0VarF0.J() && (!c0VarF0.t() || this.A.g())) {
                    this.f5195u.e(c0VarF0, this.f5173d0.t(this.f5198v0, c0VarF0, l.e(c0VarF0), c0VarF0.o()));
                    if (this.f5198v0.f5318i && c0VarF0.y() && !c0VarF0.v() && !c0VarF0.J() && !c0VarF0.t()) {
                        this.f5195u.c(c0(c0VarF0), c0VarF0);
                    }
                }
            }
        }
        if (this.f5198v0.f5321l) {
            d1();
            z zVar2 = this.f5198v0;
            boolean z10 = zVar2.f5316g;
            zVar2.f5316g = false;
            this.B.a1(this.f5187q, zVar2);
            this.f5198v0.f5316g = z10;
            for (int i11 = 0; i11 < this.f5193t.g(); i11++) {
                c0 c0VarF1 = f0(this.f5193t.f(i11));
                if (!c0VarF1.J() && !this.f5195u.i(c0VarF1)) {
                    int iE = l.e(c0VarF1);
                    boolean zP = c0VarF1.p(ConstantsKt.DEFAULT_BUFFER_SIZE);
                    if (!zP) {
                        iE |= 4096;
                    }
                    l.b bVarT = this.f5173d0.t(this.f5198v0, c0VarF1, iE, c0VarF1.o());
                    if (zP) {
                        Q0(c0VarF1, bVarT);
                    } else {
                        this.f5195u.a(c0VarF1, bVarT);
                    }
                }
            }
            s();
        } else {
            s();
        }
        G0();
        r1(false);
        this.f5198v0.f5314e = 2;
    }

    private void D() {
        p1();
        F0();
        this.f5198v0.a(6);
        this.f5191s.j();
        this.f5198v0.f5315f = this.A.c();
        z zVar = this.f5198v0;
        zVar.f5313d = 0;
        zVar.f5317h = false;
        this.B.a1(this.f5187q, zVar);
        z zVar2 = this.f5198v0;
        zVar2.f5316g = false;
        this.f5189r = null;
        zVar2.f5320k = zVar2.f5320k && this.f5173d0 != null;
        zVar2.f5314e = 4;
        G0();
        r1(false);
    }

    private void E() {
        RecyclerView recyclerView;
        this.f5198v0.a(4);
        p1();
        F0();
        z zVar = this.f5198v0;
        zVar.f5314e = 1;
        if (zVar.f5320k) {
            for (int iG = this.f5193t.g() - 1; iG >= 0; iG--) {
                c0 c0VarF0 = f0(this.f5193t.f(iG));
                if (!c0VarF0.J()) {
                    long jC0 = c0(c0VarF0);
                    l.b bVarS = this.f5173d0.s(this.f5198v0, c0VarF0);
                    c0 c0VarG = this.f5195u.g(jC0);
                    if (c0VarG == null || c0VarG.J()) {
                        this.f5195u.d(c0VarF0, bVarS);
                    } else {
                        boolean zH = this.f5195u.h(c0VarG);
                        boolean zH2 = this.f5195u.h(c0VarF0);
                        if (zH && c0VarG == c0VarF0) {
                            this.f5195u.d(c0VarF0, bVarS);
                        } else {
                            l.b bVarN = this.f5195u.n(c0VarG);
                            this.f5195u.d(c0VarF0, bVarS);
                            l.b bVarM = this.f5195u.m(c0VarF0);
                            if (bVarN == null) {
                                k0(jC0, c0VarF0, c0VarG);
                            } else {
                                m(c0VarG, c0VarF0, bVarN, bVarM, zH, zH2);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.f5195u.o(recyclerView.K0);
        } else {
            recyclerView = this;
        }
        recyclerView.B.o1(recyclerView.f5187q);
        z zVar2 = recyclerView.f5198v0;
        zVar2.f5312c = zVar2.f5315f;
        recyclerView.R = false;
        recyclerView.S = false;
        zVar2.f5320k = false;
        zVar2.f5321l = false;
        recyclerView.B.f5258h = false;
        ArrayList arrayList = recyclerView.f5187q.f5286b;
        if (arrayList != null) {
            arrayList.clear();
        }
        o oVar = recyclerView.B;
        if (oVar.f5264n) {
            oVar.f5263m = 0;
            oVar.f5264n = false;
            recyclerView.f5187q.K();
        }
        recyclerView.B.b1(recyclerView.f5198v0);
        G0();
        r1(false);
        recyclerView.f5195u.f();
        int[] iArr = recyclerView.D0;
        if (x(iArr[0], iArr[1])) {
            I(0, 0);
        }
        R0();
        a1();
    }

    private void I0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f5175f0) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f5175f0 = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.f5179j0 = x10;
            this.f5177h0 = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.f5180k0 = y10;
            this.f5178i0 = y10;
        }
    }

    private boolean K(MotionEvent motionEvent) {
        r rVar = this.E;
        if (rVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return T(motionEvent);
        }
        rVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.E = null;
        }
        return true;
    }

    private boolean M0() {
        return this.f5173d0 != null && this.B.O1();
    }

    private void N0() {
        boolean z10;
        if (this.R) {
            this.f5191s.u();
            if (this.S) {
                this.B.V0(this);
            }
        }
        if (M0()) {
            this.f5191s.s();
        } else {
            this.f5191s.j();
        }
        boolean z11 = this.f5204y0 || this.f5206z0;
        this.f5198v0.f5320k = this.I && this.f5173d0 != null && ((z10 = this.R) || z11 || this.B.f5258h) && (!z10 || this.A.g());
        z zVar = this.f5198v0;
        zVar.f5321l = zVar.f5320k && z11 && !this.R && M0();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    private void P0(float x, float dx, float y, float dy) {
        boolean pulled = false;
        if (dx < 0.0f) {
            M();
            androidx.core.widget.d.c(this.W, -dx / getWidth(), 1.0f - y / getHeight());
            pulled = true;
        } else if (dx > 0.0f) {
            N();
            androidx.core.widget.d.c(this.f5171b0, dx / getWidth(), y / getHeight());
            pulled = true;
        }
        if (dy < 0.0f) {
            O();
            androidx.core.widget.d.c(this.f5170a0, -dy / getHeight(), x / getWidth());
        } else if (dy > 0.0f) {
            L();
            androidx.core.widget.d.c(this.f5172c0, dy / getHeight(), 1.0f - x / getWidth());
        } else if (!pulled) {
            return;
        }
        u0.f0(this);
    }

    private void R0() {
        View viewFindViewById;
        if (!this.f5190r0 || this.A == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!R0 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f5193t.n(focusedChild)) {
                    return;
                }
            } else if (this.f5193t.g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewW = null;
        c0 c0VarY = (this.f5198v0.f5323n == -1 || !this.A.g()) ? null : Y(this.f5198v0.f5323n);
        if (c0VarY != null && !this.f5193t.n(c0VarY.f5217a) && c0VarY.f5217a.hasFocusable()) {
            viewW = c0VarY.f5217a;
        } else if (this.f5193t.g() > 0) {
            viewW = W();
        }
        if (viewW != null) {
            int i10 = this.f5198v0.f5324o;
            if (i10 != -1 && (viewFindViewById = viewW.findViewById(i10)) != null && viewFindViewById.isFocusable()) {
                viewW = viewFindViewById;
            }
            viewW.requestFocus();
        }
    }

    private void S0() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.W;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.W.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f5170a0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f5170a0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f5171b0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f5171b0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f5172c0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f5172c0.isFinished();
        }
        if (zIsFinished) {
            u0.f0(this);
        }
    }

    private boolean T(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.D.size();
        for (int i10 = 0; i10 < size; i10++) {
            r rVar = (r) this.D.get(i10);
            if (rVar.b(this, motionEvent) && action != 3) {
                this.E = rVar;
                return true;
            }
        }
        return false;
    }

    private void U(int[] iArr) {
        int iG = this.f5193t.g();
        if (iG == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = IntCompanionObject.MAX_VALUE;
        int i11 = IntCompanionObject.MIN_VALUE;
        for (int i12 = 0; i12 < iG; i12++) {
            c0 c0VarF0 = f0(this.f5193t.f(i12));
            if (!c0VarF0.J()) {
                int iM = c0VarF0.m();
                if (iM < i10) {
                    i10 = iM;
                }
                if (iM > i11) {
                    i11 = iM;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    static RecyclerView V(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewV = V(viewGroup.getChildAt(i10));
            if (recyclerViewV != null) {
                return recyclerViewV;
            }
        }
        return null;
    }

    private View W() {
        c0 c0VarX;
        z zVar = this.f5198v0;
        int i10 = zVar.f5322m;
        if (i10 == -1) {
            i10 = 0;
        }
        int iB = zVar.b();
        for (int i11 = i10; i11 < iB; i11++) {
            c0 c0VarX2 = X(i11);
            if (c0VarX2 == null) {
                break;
            }
            if (c0VarX2.f5217a.hasFocusable()) {
                return c0VarX2.f5217a;
            }
        }
        int iMin = Math.min(iB, i10);
        do {
            iMin--;
            if (iMin < 0 || (c0VarX = X(iMin)) == null) {
                return null;
            }
        } while (!c0VarX.f5217a.hasFocusable());
        return c0VarX.f5217a;
    }

    private void Z0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f5201x.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof p) {
            p pVar = (p) layoutParams;
            if (!pVar.f5277c) {
                Rect rect = pVar.f5276b;
                Rect rect2 = this.f5201x;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f5201x);
            offsetRectIntoDescendantCoords(view, this.f5201x);
        }
        this.B.v1(this, view, this.f5201x, !this.I, view2 == null);
    }

    private void a1() {
        z zVar = this.f5198v0;
        zVar.f5323n = -1L;
        zVar.f5322m = -1;
        zVar.f5324o = -1;
    }

    private void b1() {
        VelocityTracker velocityTracker = this.f5176g0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        s1(0);
        S0();
    }

    private void c1() {
        int iJ;
        View focusedChild = (this.f5190r0 && hasFocus() && this.A != null) ? getFocusedChild() : null;
        c0 c0VarS = focusedChild != null ? S(focusedChild) : null;
        if (c0VarS == null) {
            a1();
            return;
        }
        this.f5198v0.f5323n = this.A.g() ? c0VarS.k() : -1L;
        z zVar = this.f5198v0;
        if (this.R) {
            iJ = -1;
        } else {
            iJ = c0VarS.v() ? c0VarS.f5220d : c0VarS.j();
        }
        zVar.f5322m = iJ;
        this.f5198v0.f5324o = h0(c0VarS.f5217a);
    }

    static c0 f0(View view) {
        if (view == null) {
            return null;
        }
        return ((p) view.getLayoutParams()).f5275a;
    }

    private void g(c0 c0Var) {
        View view = c0Var.f5217a;
        boolean z10 = view.getParent() == this;
        this.f5187q.J(e0(view));
        if (c0Var.x()) {
            this.f5193t.c(view, -1, view.getLayoutParams(), true);
        } else if (z10) {
            this.f5193t.k(view);
        } else {
            this.f5193t.b(view, true);
        }
    }

    static void g0(View view, Rect rect) {
        p pVar = (p) view.getLayoutParams();
        Rect rect2 = pVar.f5276b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) pVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) pVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) pVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
    }

    private f4.b0 getScrollingChildHelper() {
        if (this.E0 == null) {
            this.E0 = new f4.b0(this);
        }
        return this.E0;
    }

    private int h0(View view) {
        int id2 = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id2 = view.getId();
            }
        }
        return id2;
    }

    private void h1(g gVar, boolean z10, boolean z11) {
        g gVar2 = this.A;
        if (gVar2 != null) {
            gVar2.s(this.f5185p);
            this.A.l(this);
        }
        if (!z10 || z11) {
            T0();
        }
        this.f5191s.u();
        g gVar3 = this.A;
        this.A = gVar;
        if (gVar != null) {
            gVar.q(this.f5185p);
            gVar.h(this);
        }
        o oVar = this.B;
        if (oVar != null) {
            oVar.H0(gVar3, this.A);
        }
        this.f5187q.x(gVar3, this.A, z10);
        this.f5198v0.f5316g = true;
    }

    private String i0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private void k0(long j10, c0 c0Var, c0 c0Var2) {
        int iG = this.f5193t.g();
        for (int i10 = 0; i10 < iG; i10++) {
            c0 c0VarF0 = f0(this.f5193t.f(i10));
            if (c0VarF0 != c0Var && c0(c0VarF0) == j10) {
                g gVar = this.A;
                if (gVar == null || !gVar.g()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + c0VarF0 + " \n View Holder 2:" + c0Var + P());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + c0VarF0 + " \n View Holder 2:" + c0Var + P());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + c0Var2 + " cannot be found but it is necessary for " + c0Var + P());
    }

    private void m(c0 c0Var, c0 c0Var2, l.b bVar, l.b bVar2, boolean z10, boolean z11) {
        c0Var.G(false);
        if (z10) {
            g(c0Var);
        }
        if (c0Var != c0Var2) {
            if (z11) {
                g(c0Var2);
            }
            c0Var.f5224h = c0Var2;
            g(c0Var);
            this.f5187q.J(c0Var);
            c0Var2.G(false);
            c0Var2.f5225i = c0Var;
        }
        if (this.f5173d0.b(c0Var, c0Var2, bVar, bVar2)) {
            L0();
        }
    }

    private boolean m0() {
        int iG = this.f5193t.g();
        for (int i10 = 0; i10 < iG; i10++) {
            c0 c0VarF0 = f0(this.f5193t.f(i10));
            if (c0VarF0 != null && !c0VarF0.J() && c0VarF0.y()) {
                return true;
            }
        }
        return false;
    }

    private void o0() {
        if (u0.C(this) == 0) {
            u0.A0(this, 8);
        }
    }

    private void p0() {
        this.f5193t = new androidx.recyclerview.widget.b(new e());
    }

    private void q() {
        b1();
        setScrollState(0);
    }

    static void r(c0 c0Var) {
        WeakReference weakReference = c0Var.f5218b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == c0Var.f5217a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            c0Var.f5218b = null;
        }
    }

    private boolean u0(View view, View view2, int i10) {
        int i11;
        if (view2 == null || view2 == this || R(view2) == null) {
            return false;
        }
        if (view == null || R(view) == null) {
            return true;
        }
        this.f5201x.set(0, 0, view.getWidth(), view.getHeight());
        this.f5203y.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f5201x);
        offsetDescendantRectToMyCoords(view2, this.f5203y);
        byte b10 = -1;
        int i12 = this.B.a0() == 1 ? -1 : 1;
        Rect rect = this.f5201x;
        int i13 = rect.left;
        Rect rect2 = this.f5203y;
        int i14 = rect2.left;
        if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
            i11 = 1;
        } else {
            int i15 = rect.right;
            int i16 = rect2.right;
            i11 = ((i15 > i16 || i13 >= i16) && i13 > i14) ? -1 : 0;
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
            b10 = 1;
        } else {
            int i19 = rect.bottom;
            int i20 = rect2.bottom;
            if ((i19 <= i20 && i17 < i20) || i17 <= i18) {
                b10 = 0;
            }
        }
        if (i10 == 1) {
            return b10 < 0 || (b10 == 0 && i11 * i12 <= 0);
        }
        if (i10 == 2) {
            return b10 > 0 || (b10 == 0 && i11 * i12 >= 0);
        }
        if (i10 == 17) {
            return i11 < 0;
        }
        if (i10 == 33) {
            return b10 < 0;
        }
        if (i10 == 66) {
            return i11 > 0;
        }
        if (i10 == 130) {
            return b10 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i10 + P());
    }

    private void u1() {
        this.f5192s0.g();
        o oVar = this.B;
        if (oVar != null) {
            oVar.N1();
        }
    }

    private void v(Context context, String str, AttributeSet attributeSet, int i10, int i11) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strI0 = i0(context, strTrim);
            try {
                Class<? extends o> clsAsSubclass = Class.forName(strI0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(o.class);
                try {
                    constructor = clsAsSubclass.getConstructor(S0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i10), Integer.valueOf(i11)};
                } catch (NoSuchMethodException e10) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e11) {
                        e11.initCause(e10);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strI0, e11);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((o) constructor.newInstance(objArr));
            } catch (ClassCastException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strI0, e12);
            } catch (ClassNotFoundException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strI0, e13);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strI0, e14);
            } catch (InstantiationException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strI0, e15);
            } catch (InvocationTargetException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strI0, e16);
            }
        }
    }

    private boolean x(int i10, int i11) {
        U(this.D0);
        int[] iArr = this.D0;
        return (iArr[0] == i10 && iArr[1] == i11) ? false : true;
    }

    void A0(int i10, int i11) {
        int iJ = this.f5193t.j();
        for (int i12 = 0; i12 < iJ; i12++) {
            c0 c0VarF0 = f0(this.f5193t.i(i12));
            if (c0VarF0 != null && !c0VarF0.J() && c0VarF0.f5219c >= i10) {
                c0VarF0.A(i11, false);
                this.f5198v0.f5316g = true;
            }
        }
        this.f5187q.u(i10, i11);
        requestLayout();
    }

    void B() {
        if (this.A == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.B == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        z zVar = this.f5198v0;
        zVar.f5319j = false;
        if (zVar.f5314e == 1) {
            C();
            this.B.C1(this);
            D();
        } else if (!this.f5191s.q() && this.B.r0() == getWidth() && this.B.X() == getHeight()) {
            this.B.C1(this);
        } else {
            this.B.C1(this);
            D();
        }
        E();
    }

    void B0(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int iJ = this.f5193t.j();
        if (i10 < i11) {
            i14 = -1;
            i13 = i10;
            i12 = i11;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i16 = 0; i16 < iJ; i16++) {
            c0 c0VarF0 = f0(this.f5193t.i(i16));
            if (c0VarF0 != null && (i15 = c0VarF0.f5219c) >= i13 && i15 <= i12) {
                if (i15 == i10) {
                    c0VarF0.A(i11 - i10, false);
                } else {
                    c0VarF0.A(i14, false);
                }
                this.f5198v0.f5316g = true;
            }
        }
        this.f5187q.v(i10, i11);
        requestLayout();
    }

    void C0(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int iJ = this.f5193t.j();
        for (int i13 = 0; i13 < iJ; i13++) {
            c0 c0VarF0 = f0(this.f5193t.i(i13));
            if (c0VarF0 != null && !c0VarF0.J()) {
                int i14 = c0VarF0.f5219c;
                if (i14 >= i12) {
                    c0VarF0.A(-i11, z10);
                    this.f5198v0.f5316g = true;
                } else if (i14 >= i10) {
                    c0VarF0.i(i10 - 1, -i11, z10);
                    this.f5198v0.f5316g = true;
                }
            }
        }
        this.f5187q.w(i10, i11, z10);
        requestLayout();
    }

    public void D0(View view) {
    }

    public void E0(View view) {
    }

    public boolean F(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return getScrollingChildHelper().d(i10, i11, iArr, iArr2, i12);
    }

    void F0() {
        this.T++;
    }

    public final void G(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        getScrollingChildHelper().e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    void G0() {
        H0(true);
    }

    void H(int i10) {
        o oVar = this.B;
        if (oVar != null) {
            oVar.h1(i10);
        }
        J0(i10);
        s sVar = this.f5200w0;
        if (sVar != null) {
            sVar.a(this, i10);
        }
        List list = this.f5202x0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((s) this.f5202x0.get(size)).a(this, i10);
            }
        }
    }

    void H0(boolean z10) {
        int i10 = this.T - 1;
        this.T = i10;
        if (i10 < 1) {
            this.T = 0;
            if (z10) {
                A();
                J();
            }
        }
    }

    void I(int i10, int i11) {
        this.U++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        K0(i10, i11);
        s sVar = this.f5200w0;
        if (sVar != null) {
            sVar.b(this, i10, i11);
        }
        List list = this.f5202x0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((s) this.f5202x0.get(size)).b(this, i10, i11);
            }
        }
        this.U--;
    }

    void J() {
        int i10;
        for (int size = this.I0.size() - 1; size >= 0; size--) {
            c0 c0Var = (c0) this.I0.get(size);
            if (c0Var.f5217a.getParent() == this && !c0Var.J() && (i10 = c0Var.f5233q) != -1) {
                u0.y0(c0Var.f5217a, i10);
                c0Var.f5233q = -1;
            }
        }
        this.I0.clear();
    }

    public void J0(int i10) {
    }

    public void K0(int i10, int i11) {
    }

    void L() {
        if (this.f5172c0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.V.a(this, 3);
        this.f5172c0 = edgeEffectA;
        if (this.f5197v) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void L0() {
        if (this.B0 || !this.F) {
            return;
        }
        u0.g0(this, this.J0);
        this.B0 = true;
    }

    void M() {
        if (this.W != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.V.a(this, 0);
        this.W = edgeEffectA;
        if (this.f5197v) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void N() {
        if (this.f5171b0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.V.a(this, 2);
        this.f5171b0 = edgeEffectA;
        if (this.f5197v) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void O() {
        if (this.f5170a0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.V.a(this, 1);
        this.f5170a0 = edgeEffectA;
        if (this.f5197v) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void O0(boolean z10) {
        this.S = z10 | this.S;
        this.R = true;
        x0();
    }

    String P() {
        return " " + super.toString() + ", adapter:" + this.A + ", layout:" + this.B + ", context:" + getContext();
    }

    final void Q(z zVar) {
        if (getScrollState() != 2) {
            zVar.f5325p = 0;
            zVar.f5326q = 0;
        } else {
            OverScroller overScroller = this.f5192s0.f5211r;
            zVar.f5325p = overScroller.getFinalX() - overScroller.getCurrX();
            zVar.f5326q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    void Q0(c0 c0Var, l.b bVar) {
        c0Var.F(0, ConstantsKt.DEFAULT_BUFFER_SIZE);
        if (this.f5198v0.f5318i && c0Var.y() && !c0Var.v() && !c0Var.J()) {
            this.f5195u.c(c0(c0Var), c0Var);
        }
        this.f5195u.e(c0Var, bVar);
    }

    public View R(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = (View) parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public c0 S(View view) {
        View viewR = R(view);
        if (viewR == null) {
            return null;
        }
        return e0(viewR);
    }

    void T0() {
        l lVar = this.f5173d0;
        if (lVar != null) {
            lVar.k();
        }
        o oVar = this.B;
        if (oVar != null) {
            oVar.n1(this.f5187q);
            this.B.o1(this.f5187q);
        }
        this.f5187q.c();
    }

    boolean U0(View view) {
        p1();
        boolean zR = this.f5193t.r(view);
        if (zR) {
            c0 c0VarF0 = f0(view);
            this.f5187q.J(c0VarF0);
            this.f5187q.C(c0VarF0);
        }
        r1(!zR);
        return zR;
    }

    public void V0(n nVar) {
        o oVar = this.B;
        if (oVar != null) {
            oVar.h("Cannot remove item decoration during a scroll  or layout");
        }
        this.C.remove(nVar);
        if (this.C.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        w0();
        requestLayout();
    }

    public void W0(r rVar) {
        this.D.remove(rVar);
        if (this.E == rVar) {
            this.E = null;
        }
    }

    public c0 X(int i10) {
        c0 c0Var = null;
        if (this.R) {
            return null;
        }
        int iJ = this.f5193t.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            c0 c0VarF0 = f0(this.f5193t.i(i11));
            if (c0VarF0 != null && !c0VarF0.v() && b0(c0VarF0) == i10) {
                if (!this.f5193t.n(c0VarF0.f5217a)) {
                    return c0VarF0;
                }
                c0Var = c0VarF0;
            }
        }
        return c0Var;
    }

    public void X0(s sVar) {
        List list = this.f5202x0;
        if (list != null) {
            list.remove(sVar);
        }
    }

    public c0 Y(long j10) {
        g gVar = this.A;
        c0 c0Var = null;
        if (gVar != null && gVar.g()) {
            int iJ = this.f5193t.j();
            for (int i10 = 0; i10 < iJ; i10++) {
                c0 c0VarF0 = f0(this.f5193t.i(i10));
                if (c0VarF0 != null && !c0VarF0.v() && c0VarF0.k() == j10) {
                    if (!this.f5193t.n(c0VarF0.f5217a)) {
                        return c0VarF0;
                    }
                    c0Var = c0VarF0;
                }
            }
        }
        return c0Var;
    }

    void Y0() {
        c0 c0Var;
        int iG = this.f5193t.g();
        for (int i10 = 0; i10 < iG; i10++) {
            View viewF = this.f5193t.f(i10);
            c0 c0VarE0 = e0(viewF);
            if (c0VarE0 != null && (c0Var = c0VarE0.f5225i) != null) {
                View view = c0Var.f5217a;
                int left = viewF.getLeft();
                int top = viewF.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    c0 Z(int i10, boolean z10) {
        int iJ = this.f5193t.j();
        c0 c0Var = null;
        for (int i11 = 0; i11 < iJ; i11++) {
            c0 c0VarF0 = f0(this.f5193t.i(i11));
            if (c0VarF0 != null && !c0VarF0.v()) {
                if (z10) {
                    if (c0VarF0.f5219c != i10) {
                        continue;
                    } else {
                        if (this.f5193t.n(c0VarF0.f5217a)) {
                            return c0VarF0;
                        }
                        c0Var = c0VarF0;
                    }
                } else if (c0VarF0.m() != i10) {
                    continue;
                } else {
                    if (this.f5193t.n(c0VarF0.f5217a)) {
                        return c0VarF0;
                    }
                    c0Var = c0VarF0;
                }
            }
        }
        return c0Var;
    }

    void a(int i10, int i11) {
        if (i10 < 0) {
            M();
            if (this.W.isFinished()) {
                this.W.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            N();
            if (this.f5171b0.isFinished()) {
                this.f5171b0.onAbsorb(i10);
            }
        }
        if (i11 < 0) {
            O();
            if (this.f5170a0.isFinished()) {
                this.f5170a0.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            L();
            if (this.f5172c0.isFinished()) {
                this.f5172c0.onAbsorb(i11);
            }
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        u0.f0(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean a0(int i10, int i11) {
        o oVar = this.B;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.L) {
            return false;
        }
        boolean zL = oVar.l();
        boolean zM = this.B.m();
        if (!zL || Math.abs(i10) < this.f5183n0) {
            i10 = 0;
        }
        if (!zM || Math.abs(i11) < this.f5183n0) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return false;
        }
        float f10 = i10;
        float f11 = i11;
        if (!dispatchNestedPreFling(f10, f11)) {
            boolean z10 = zL || zM;
            dispatchNestedFling(f10, f11, z10);
            q qVar = this.f5182m0;
            if (qVar != null && qVar.a(i10, i11)) {
                return true;
            }
            if (z10) {
                int iFlag = zL ? 1 : 0;
                if (zM) {
                    iFlag |= 2;
                }
                q1(iFlag, 1);
                int i12 = this.f5184o0;
                int iMax = Math.max(-i12, Math.min(i10, i12));
                int i13 = this.f5184o0;
                this.f5192s0.c(iMax, Math.max(-i13, Math.min(i11, i13)));
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i10, int i11) {
        o oVar = this.B;
        if (oVar == null || !oVar.I0(this, arrayList, i10, i11)) {
            super.addFocusables(arrayList, i10, i11);
        }
    }

    int b0(c0 c0Var) {
        if (c0Var.p(524) || !c0Var.s()) {
            return -1;
        }
        return this.f5191s.e(c0Var.f5219c);
    }

    long c0(c0 c0Var) {
        return this.A.g() ? c0Var.k() : c0Var.f5219c;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof p) && this.B.n((p) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        o oVar = this.B;
        if (oVar != null && oVar.l()) {
            return this.B.r(this.f5198v0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        o oVar = this.B;
        if (oVar != null && oVar.l()) {
            return this.B.s(this.f5198v0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        o oVar = this.B;
        if (oVar != null && oVar.l()) {
            return this.B.t(this.f5198v0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        o oVar = this.B;
        if (oVar != null && oVar.m()) {
            return this.B.u(this.f5198v0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        o oVar = this.B;
        if (oVar != null && oVar.m()) {
            return this.B.v(this.f5198v0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        o oVar = this.B;
        if (oVar != null && oVar.m()) {
            return this.B.w(this.f5198v0);
        }
        return 0;
    }

    public int d0(View view) {
        c0 c0VarF0 = f0(view);
        if (c0VarF0 != null) {
            return c0VarF0.m();
        }
        return -1;
    }

    void d1() {
        int iJ = this.f5193t.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            c0 c0VarF0 = f0(this.f5193t.i(i10));
            if (!c0VarF0.J()) {
                c0VarF0.E();
            }
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        int size = this.C.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ((n) this.C.get(i10)).i(canvas, this, this.f5198v0);
        }
        EdgeEffect edgeEffect = this.W;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f5197v ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.W;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f5170a0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f5197v) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f5170a0;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f5171b0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f5197v ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f5171b0;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f5172c0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f5197v) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f5172c0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.f5173d0 == null || this.C.size() <= 0 || !this.f5173d0.p()) ? z10 : true) {
            u0.f0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    public c0 e0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return f0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    boolean e1(int i10, int i11, MotionEvent motionEvent) {
        int i12;
        int i13;
        int i14;
        int i15;
        u();
        if (this.A != null) {
            int[] iArr = this.H0;
            iArr[0] = 0;
            iArr[1] = 0;
            f1(i10, i11, iArr);
            int[] iArr2 = this.H0;
            int i16 = iArr2[0];
            int i17 = iArr2[1];
            i14 = i10 - i16;
            i15 = i11 - i17;
            i13 = i17;
            i12 = i16;
        } else {
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
        }
        if (!this.C.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.H0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        G(i12, i13, i14, i15, this.F0, 0, iArr3);
        int[] iArr4 = this.H0;
        int i18 = iArr4[0];
        int i19 = i14 - i18;
        int i20 = iArr4[1];
        int i21 = i15 - i20;
        boolean z10 = (i18 == 0 && i20 == 0) ? false : true;
        int i22 = this.f5179j0;
        int[] iArr5 = this.F0;
        int i23 = iArr5[0];
        this.f5179j0 = i22 - i23;
        int i24 = this.f5180k0;
        int i25 = iArr5[1];
        this.f5180k0 = i24 - i25;
        int[] iArr6 = this.G0;
        iArr6[0] = iArr6[0] + i23;
        iArr6[1] = iArr6[1] + i25;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !f4.a0.a(motionEvent, 8194)) {
                P0(motionEvent.getX(), i19, motionEvent.getY(), i21);
            }
            t(i10, i11);
        }
        if (i12 != 0 || i13 != 0) {
            I(i12, i13);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z10 && i12 == 0 && i13 == 0) ? false : true;
    }

    void f1(int i10, int i11, int[] iArr) {
        p1();
        F0();
        z3.o.a("RV Scroll");
        Q(this.f5198v0);
        int iZ1 = i10 != 0 ? this.B.z1(i10, this.f5187q, this.f5198v0) : 0;
        int iB1 = i11 != 0 ? this.B.B1(i11, this.f5187q, this.f5198v0) : 0;
        z3.o.b();
        Y0();
        G0();
        r1(false);
        if (iArr != null) {
            iArr[0] = iZ1;
            iArr[1] = iB1;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        View viewM0;
        boolean z10;
        View viewT0 = this.B.T0(view, i10);
        if (viewT0 != null) {
            return viewT0;
        }
        boolean z11 = (this.A == null || this.B == null || t0() || this.L) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z11 && (i10 == 2 || i10 == 1)) {
            if (this.B.m()) {
                int i11 = i10 == 2 ? 130 : 33;
                z10 = focusFinder.findNextFocus(this, view, i11) == null;
                if (Q0) {
                    i10 = i11;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.B.l()) {
                int i12 = (this.B.a0() == 1) ^ (i10 == 2) ? 66 : 17;
                boolean z12 = focusFinder.findNextFocus(this, view, i12) == null;
                if (Q0) {
                    i10 = i12;
                }
                z10 = z12;
            }
            if (z10) {
                u();
                if (R(view) == null) {
                    return null;
                }
                p1();
                this.B.M0(view, i10, this.f5187q, this.f5198v0);
                r1(false);
            }
            viewM0 = focusFinder.findNextFocus(this, view, i10);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (viewFindNextFocus == null && z11) {
                u();
                if (R(view) == null) {
                    return null;
                }
                p1();
                viewM0 = this.B.M0(view, i10, this.f5187q, this.f5198v0);
                r1(false);
            } else {
                viewM0 = viewFindNextFocus;
            }
        }
        if (viewM0 == null || viewM0.hasFocusable()) {
            return u0(view, viewM0, i10) ? viewM0 : super.focusSearch(view, i10);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i10);
        }
        Z0(viewM0, null);
        return view;
    }

    public void g1(int i10) {
        if (this.L) {
            return;
        }
        t1();
        o oVar = this.B;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.A1(i10);
            awakenScrollBars();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        o oVar = this.B;
        if (oVar != null) {
            return oVar.E();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        o oVar = this.B;
        if (oVar != null) {
            return oVar.F(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public g getAdapter() {
        return this.A;
    }

    @Override // android.view.View
    public int getBaseline() {
        o oVar = this.B;
        return oVar != null ? oVar.H() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        return super.getChildDrawingOrder(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f5197v;
    }

    public androidx.recyclerview.widget.l getCompatAccessibilityDelegate() {
        return this.C0;
    }

    public k getEdgeEffectFactory() {
        return this.V;
    }

    public l getItemAnimator() {
        return this.f5173d0;
    }

    public int getItemDecorationCount() {
        return this.C.size();
    }

    public o getLayoutManager() {
        return this.B;
    }

    public int getMaxFlingVelocity() {
        return this.f5184o0;
    }

    public int getMinFlingVelocity() {
        return this.f5183n0;
    }

    long getNanoTime() {
        if (P0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public q getOnFlingListener() {
        return this.f5182m0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f5190r0;
    }

    public t getRecycledViewPool() {
        return this.f5187q.i();
    }

    public int getScrollState() {
        return this.f5174e0;
    }

    public void h(n nVar) {
        i(nVar, -1);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public void i(n nVar, int i10) {
        o oVar = this.B;
        if (oVar != null) {
            oVar.h("Cannot add item decoration during a scroll  or layout");
        }
        if (this.C.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i10 < 0) {
            this.C.add(nVar);
        } else {
            this.C.add(i10, nVar);
        }
        w0();
        requestLayout();
    }

    boolean i1(c0 c0Var, int i10) {
        if (!t0()) {
            u0.y0(c0Var.f5217a, i10);
            return true;
        }
        c0Var.f5233q = i10;
        this.I0.add(c0Var);
        return false;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.F;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.L;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public void j(r rVar) {
        this.D.add(rVar);
    }

    Rect j0(View view) {
        p pVar = (p) view.getLayoutParams();
        if (!pVar.f5277c) {
            return pVar.f5276b;
        }
        if (this.f5198v0.e() && (pVar.b() || pVar.d())) {
            return pVar.f5276b;
        }
        Rect rect = pVar.f5276b;
        rect.set(0, 0, 0, 0);
        int size = this.C.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f5201x.set(0, 0, 0, 0);
            ((n) this.C.get(i10)).e(this.f5201x, view, this, this.f5198v0);
            int i11 = rect.left;
            Rect rect2 = this.f5201x;
            rect.left = i11 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        pVar.f5277c = false;
        return rect;
    }

    boolean j1(AccessibilityEvent accessibilityEvent) {
        if (!t0()) {
            return false;
        }
        int iA = accessibilityEvent != null ? g4.b.a(accessibilityEvent) : 0;
        this.N |= iA != 0 ? iA : 0;
        return true;
    }

    public void k(s sVar) {
        if (this.f5202x0 == null) {
            this.f5202x0 = new ArrayList();
        }
        this.f5202x0.add(sVar);
    }

    public void k1(int i10, int i11) {
        l1(i10, i11, null);
    }

    void l(c0 c0Var, l.b bVar, l.b bVar2) {
        c0Var.G(false);
        if (this.f5173d0.a(c0Var, bVar, bVar2)) {
            L0();
        }
    }

    public boolean l0() {
        return !this.I || this.R || this.f5191s.p();
    }

    public void l1(int i10, int i11, Interpolator interpolator) {
        m1(i10, i11, interpolator, IntCompanionObject.MIN_VALUE);
    }

    public void m1(int i10, int i11, Interpolator interpolator, int i12) {
        n1(i10, i11, interpolator, i12, false);
    }

    void n(c0 c0Var, l.b bVar, l.b bVar2) {
        g(c0Var);
        c0Var.G(false);
        if (this.f5173d0.c(c0Var, bVar, bVar2)) {
            L0();
        }
    }

    void n0() {
        this.f5191s = new androidx.recyclerview.widget.a(new f());
    }

    void n1(int i10, int i11, Interpolator interpolator, int i12, boolean z10) {
        o oVar = this.B;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.L) {
            return;
        }
        if (!oVar.l()) {
            i10 = 0;
        }
        if (!this.B.m()) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (i12 != Integer.MIN_VALUE && i12 <= 0) {
            scrollBy(i10, i11);
            return;
        }
        if (z10) {
            int i13 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i13 |= 2;
            }
            q1(i13, 1);
        }
        this.f5192s0.f(i10, i11, i12, interpolator);
    }

    void o(String str) {
        if (t0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + P());
        }
        if (this.U > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + P()));
        }
    }

    public void o1(int i10) {
        if (this.L) {
            return;
        }
        o oVar = this.B;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.L1(this, this.f5198v0, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.T = 0;
        this.F = true;
        this.I = this.I && !isLayoutRequested();
        o oVar = this.B;
        if (oVar != null) {
            oVar.A(this);
        }
        this.B0 = false;
        if (P0) {
            ThreadLocal threadLocal = androidx.recyclerview.widget.e.f5466t;
            androidx.recyclerview.widget.e eVar = (androidx.recyclerview.widget.e) threadLocal.get();
            this.f5194t0 = eVar;
            if (eVar == null) {
                this.f5194t0 = new androidx.recyclerview.widget.e();
                Display displayW = u0.w(this);
                if (isInEditMode() || displayW == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayW.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                androidx.recyclerview.widget.e eVar2 = this.f5194t0;
                eVar2.f5470r = (long) (1.0E9f / refreshRate);
                threadLocal.set(eVar2);
            }
            this.f5194t0.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.e eVar;
        super.onDetachedFromWindow();
        l lVar = this.f5173d0;
        if (lVar != null) {
            lVar.k();
        }
        t1();
        this.F = false;
        o oVar = this.B;
        if (oVar != null) {
            oVar.B(this, this.f5187q);
        }
        this.I0.clear();
        removeCallbacks(this.J0);
        this.f5195u.j();
        if (!P0 || (eVar = this.f5194t0) == null) {
            return;
        }
        eVar.j(this);
        this.f5194t0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.C.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((n) this.C.get(i10)).g(canvas, this, this.f5198v0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent event) {
        if (this.B == null || this.L || event.getAction() != MotionEvent.ACTION_SCROLL) return false;
        float vertical = 0.0f;
        float horizontal = 0.0f;
        if ((event.getSource() & 2) != 0) {
            if (this.B.m()) vertical = -event.getAxisValue(9);
            if (this.B.l()) horizontal = event.getAxisValue(10);
        } else if ((event.getSource() & 4194304) != 0) {
            float axis = event.getAxisValue(26);
            if (this.B.m()) vertical = -axis;
            else if (this.B.l()) horizontal = axis;
        }
        if (vertical != 0.0f || horizontal != 0.0f) {
            e1((int) (horizontal * this.f5186p0), (int) (vertical * this.f5188q0), event);
        }
        return false;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.L) {
            return false;
        }
        this.E = null;
        if (T(motionEvent)) {
            q();
            return true;
        }
        o oVar = this.B;
        if (oVar == null) {
            return false;
        }
        boolean zL = oVar.l();
        boolean zM = this.B.m();
        if (this.f5176g0 == null) {
            this.f5176g0 = VelocityTracker.obtain();
        }
        this.f5176g0.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.M) {
                this.M = false;
            }
            this.f5175f0 = motionEvent.getPointerId(0);
            int x10 = (int) (motionEvent.getX() + 0.5f);
            this.f5179j0 = x10;
            this.f5177h0 = x10;
            int y10 = (int) (motionEvent.getY() + 0.5f);
            this.f5180k0 = y10;
            this.f5178i0 = y10;
            if (this.f5174e0 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                s1(1);
            }
            int[] iArr = this.G0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i10 = zL ? 1 : 0;
            if (zM) {
                i10 |= 2;
            }
            q1(i10, 0);
        } else if (actionMasked == 1) {
            this.f5176g0.clear();
            s1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f5175f0);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f5175f0 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f5174e0 != 1) {
                int i11 = x11 - this.f5177h0;
                int i12 = y11 - this.f5178i0;
                if (!zL || Math.abs(i11) <= this.f5181l0) {
                    z10 = false;
                } else {
                    this.f5179j0 = x11;
                    z10 = true;
                }
                if (zM && Math.abs(i12) > this.f5181l0) {
                    this.f5180k0 = y11;
                    z10 = true;
                }
                if (z10) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            q();
        } else if (actionMasked == 5) {
            this.f5175f0 = motionEvent.getPointerId(actionIndex);
            int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f5179j0 = x12;
            this.f5177h0 = x12;
            int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f5180k0 = y12;
            this.f5178i0 = y12;
        } else if (actionMasked == 6) {
            I0(motionEvent);
        }
        return this.f5174e0 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        z3.o.a("RV OnLayout");
        B();
        z3.o.b();
        this.I = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        o oVar = this.B;
        if (oVar == null) {
            w(i10, i11);
            return;
        }
        if (oVar.v0()) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.B.c1(this.f5187q, this.f5198v0, i10, i11);
            if ((mode == 1073741824 && mode2 == 1073741824) || this.A == null) {
                return;
            }
            if (this.f5198v0.f5314e == 1) {
                C();
            }
            this.B.D1(i10, i11);
            this.f5198v0.f5319j = true;
            D();
            this.B.G1(i10, i11);
            if (this.B.J1()) {
                this.B.D1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f5198v0.f5319j = true;
                D();
                this.B.G1(i10, i11);
                return;
            }
            return;
        }
        if (this.G) {
            this.B.c1(this.f5187q, this.f5198v0, i10, i11);
            return;
        }
        if (this.O) {
            p1();
            F0();
            N0();
            G0();
            z zVar = this.f5198v0;
            if (zVar.f5321l) {
                zVar.f5317h = true;
            } else {
                this.f5191s.j();
                this.f5198v0.f5317h = false;
            }
            this.O = false;
            r1(false);
        } else if (this.f5198v0.f5321l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        g gVar = this.A;
        if (gVar != null) {
            this.f5198v0.f5315f = gVar.c();
        } else {
            this.f5198v0.f5315f = 0;
        }
        p1();
        this.B.c1(this.f5187q, this.f5198v0, i10, i11);
        r1(false);
        this.f5198v0.f5317h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (t0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof x)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        x xVar = (x) parcelable;
        this.f5189r = xVar;
        super.onRestoreInstanceState(xVar.a());
        o oVar = this.B;
        if (oVar == null || (parcelable2 = this.f5189r.f5294r) == null) {
            return;
        }
        oVar.f1(parcelable2);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        x xVar = new x(super.onSaveInstanceState());
        x xVar2 = this.f5189r;
        if (xVar2 != null) {
            xVar.b(xVar2);
            return xVar;
        }
        o oVar = this.B;
        if (oVar != null) {
            xVar.f5294r = oVar.g1();
            return xVar;
        }
        xVar.f5294r = null;
        return xVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        r0();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00df A[PHI: r1
  0x00df: PHI (r1v45 int) = (r1v26 int), (r1v49 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i10;
        boolean z10;
        if (this.L || this.M) {
            return false;
        }
        if (K(motionEvent)) {
            q();
            return true;
        }
        o oVar = this.B;
        if (oVar == null) {
            return false;
        }
        boolean zL = oVar.l();
        boolean zM = this.B.m();
        if (this.f5176g0 == null) {
            this.f5176g0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.G0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.G0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f5176g0.addMovement(motionEventObtain);
                this.f5176g0.computeCurrentVelocity(1000, this.f5184o0);
                float f10 = zL ? -this.f5176g0.getXVelocity(this.f5175f0) : 0.0f;
                float f11 = zM ? -this.f5176g0.getYVelocity(this.f5175f0) : 0.0f;
                if ((f10 == 0.0f && f11 == 0.0f) || !a0((int) f10, (int) f11)) {
                    setScrollState(0);
                }
                b1();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f5175f0);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f5175f0 + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x10 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y10 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.f5179j0 - x10;
                int iMax2 = this.f5180k0 - y10;
                if (this.f5174e0 != 1) {
                    if (zL) {
                        iMax = iMax > 0 ? Math.max(0, iMax - this.f5181l0) : Math.min(0, iMax + this.f5181l0);
                        if (iMax != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (zM) {
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.f5181l0) : Math.min(0, iMax2 + this.f5181l0);
                        if (iMax2 != 0) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        setScrollState(1);
                    }
                }
                int i11 = iMax;
                int i12 = iMax2;
                if (this.f5174e0 == 1) {
                    int[] iArr3 = this.H0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    if (F(zL ? i11 : 0, zM ? i12 : 0, iArr3, this.F0, 0)) {
                        int[] iArr4 = this.H0;
                        i11 -= iArr4[0];
                        i12 -= iArr4[1];
                        int[] iArr5 = this.G0;
                        int i13 = iArr5[0];
                        int[] iArr6 = this.F0;
                        iArr5[0] = i13 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.F0;
                    this.f5179j0 = x10 - iArr7[0];
                    this.f5180k0 = y10 - iArr7[1];
                    if (e1(zL ? i11 : 0, zM ? i12 : 0, motionEvent)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    androidx.recyclerview.widget.e eVar = this.f5194t0;
                    if (eVar != null && (i11 != 0 || i12 != 0)) {
                        eVar.f(this, i11, i12);
                    }
                }
            } else if (actionMasked == 3) {
                q();
            } else if (actionMasked == 5) {
                this.f5175f0 = motionEvent.getPointerId(actionIndex);
                int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f5179j0 = x11;
                this.f5177h0 = x11;
                int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f5180k0 = y11;
                this.f5178i0 = y11;
            } else if (actionMasked == 6) {
                I0(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.f5175f0 = motionEvent.getPointerId(0);
        int x12 = (int) (motionEvent.getX() + 0.5f);
        this.f5179j0 = x12;
        this.f5177h0 = x12;
        int y12 = (int) (motionEvent.getY() + 0.5f);
        this.f5180k0 = y12;
        this.f5178i0 = y12;
        i10 = zL ? 1 : 0;
        if (zM) {
            i10 |= 2;
        }
        q1(i10, 0);
        this.f5176g0.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    boolean p(c0 c0Var) {
        l lVar = this.f5173d0;
        return lVar == null || lVar.g(c0Var, c0Var.o());
    }

    void p1() {
        int i10 = this.J + 1;
        this.J = i10;
        if (i10 != 1 || this.L) {
            return;
        }
        this.K = false;
    }

    void q0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.d(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(v5.b.f20837a), resources.getDimensionPixelSize(v5.b.f20839c), resources.getDimensionPixelOffset(v5.b.f20838b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + P());
        }
    }

    public boolean q1(int i10, int i11) {
        return getScrollingChildHelper().p(i10, i11);
    }

    void r0() {
        this.f5172c0 = null;
        this.f5170a0 = null;
        this.f5171b0 = null;
        this.W = null;
    }

    void r1(boolean z10) {
        if (this.J < 1) {
            this.J = 1;
        }
        if (!z10 && !this.L) {
            this.K = false;
        }
        if (this.J == 1) {
            if (z10 && this.K && !this.L && this.B != null && this.A != null) {
                B();
            }
            if (!this.L) {
                this.K = false;
            }
        }
        this.J--;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z10) {
        c0 c0VarF0 = f0(view);
        if (c0VarF0 != null) {
            if (c0VarF0.x()) {
                c0VarF0.f();
            } else if (!c0VarF0.J()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + c0VarF0 + P());
            }
        }
        view.clearAnimation();
        z(view);
        super.removeDetachedView(view, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.B.e1(this, this.f5198v0, view, view2) && view2 != null) {
            Z0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.B.u1(this, view, rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.D.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((r) this.D.get(i10)).c(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.J != 0 || this.L) {
            this.K = true;
        } else {
            super.requestLayout();
        }
    }

    void s() {
        int iJ = this.f5193t.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            c0 c0VarF0 = f0(this.f5193t.i(i10));
            if (!c0VarF0.J()) {
                c0VarF0.c();
            }
        }
        this.f5187q.d();
    }

    boolean s0() {
        AccessibilityManager accessibilityManager = this.P;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public void s1(int i10) {
        getScrollingChildHelper().r(i10);
    }

    @Override // android.view.View
    public void scrollBy(int i10, int i11) {
        o oVar = this.B;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.L) {
            return;
        }
        boolean zL = oVar.l();
        boolean zM = this.B.m();
        if (zL || zM) {
            if (!zL) {
                i10 = 0;
            }
            if (!zM) {
                i11 = 0;
            }
            e1(i10, i11, null);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (j1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.l lVar) {
        this.C0 = lVar;
        u0.o0(this, lVar);
    }

    public void setAdapter(g gVar) {
        setLayoutFrozen(false);
        h1(gVar, false, true);
        O0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(j jVar) {
        if (jVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.f5197v) {
            r0();
        }
        this.f5197v = z10;
        super.setClipToPadding(z10);
        if (this.I) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(k kVar) {
        e4.h.g(kVar);
        this.V = kVar;
        r0();
    }

    public void setHasFixedSize(boolean z10) {
        this.G = z10;
    }

    public void setItemAnimator(l lVar) {
        l lVar2 = this.f5173d0;
        if (lVar2 != null) {
            lVar2.k();
            this.f5173d0.v(null);
        }
        this.f5173d0 = lVar;
        if (lVar != null) {
            lVar.v(this.A0);
        }
    }

    public void setItemViewCacheSize(int i10) {
        this.f5187q.G(i10);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(o oVar) {
        if (oVar == this.B) {
            return;
        }
        t1();
        if (this.B != null) {
            l lVar = this.f5173d0;
            if (lVar != null) {
                lVar.k();
            }
            this.B.n1(this.f5187q);
            this.B.o1(this.f5187q);
            this.f5187q.c();
            if (this.F) {
                this.B.B(this, this.f5187q);
            }
            this.B.H1(null);
            this.B = null;
        } else {
            this.f5187q.c();
        }
        this.f5193t.o();
        this.B = oVar;
        if (oVar != null) {
            if (oVar.f5252b != null) {
                throw new IllegalArgumentException("LayoutManager " + oVar + " is already attached to a RecyclerView:" + oVar.f5252b.P());
            }
            oVar.H1(this);
            if (this.F) {
                this.B.A(this);
            }
        }
        this.f5187q.K();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        getScrollingChildHelper().m(z10);
    }

    public void setOnFlingListener(q qVar) {
        this.f5182m0 = qVar;
    }

    @Deprecated
    public void setOnScrollListener(s sVar) {
        this.f5200w0 = sVar;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.f5190r0 = z10;
    }

    public void setRecycledViewPool(t tVar) {
        this.f5187q.E(tVar);
    }

    public void setRecyclerListener(v vVar) {
    }

    void setScrollState(int i10) {
        if (i10 == this.f5174e0) {
            return;
        }
        this.f5174e0 = i10;
        if (i10 != 2) {
            u1();
        }
        H(i10);
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 0) {
            if (i10 == 1) {
                this.f5181l0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i10 + "; using default value");
        }
        this.f5181l0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(a0 a0Var) {
        this.f5187q.F(a0Var);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().o(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.L) {
            o("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.L = true;
                this.M = true;
                t1();
                return;
            }
            this.L = false;
            if (this.K && this.B != null && this.A != null) {
                requestLayout();
            }
            this.K = false;
        }
    }

    void t(int i10, int i11) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.W;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            zIsFinished = false;
        } else {
            this.W.onRelease();
            zIsFinished = this.W.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f5171b0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.f5171b0.onRelease();
            zIsFinished |= this.f5171b0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f5170a0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.f5170a0.onRelease();
            zIsFinished |= this.f5170a0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f5172c0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.f5172c0.onRelease();
            zIsFinished |= this.f5172c0.isFinished();
        }
        if (zIsFinished) {
            u0.f0(this);
        }
    }

    public boolean t0() {
        return this.T > 0;
    }

    public void t1() {
        setScrollState(0);
        u1();
    }

    void u() {
        if (!this.I || this.R) {
            z3.o.a("RV FullInvalidate");
            B();
            z3.o.b();
            return;
        }
        if (this.f5191s.p()) {
            if (!this.f5191s.o(4) || this.f5191s.o(11)) {
                if (this.f5191s.p()) {
                    z3.o.a("RV FullInvalidate");
                    B();
                    z3.o.b();
                    return;
                }
                return;
            }
            z3.o.a("RV PartialInvalidate");
            p1();
            F0();
            this.f5191s.s();
            if (!this.K) {
                if (m0()) {
                    B();
                } else {
                    this.f5191s.i();
                }
            }
            r1(true);
            G0();
            z3.o.b();
        }
    }

    void v0(int i10) {
        if (this.B == null) {
            return;
        }
        setScrollState(2);
        this.B.A1(i10);
        awakenScrollBars();
    }

    void v1(int i10, int i11, Object obj) {
        int i12;
        int iJ = this.f5193t.j();
        int i13 = i10 + i11;
        for (int i14 = 0; i14 < iJ; i14++) {
            View viewI = this.f5193t.i(i14);
            c0 c0VarF0 = f0(viewI);
            if (c0VarF0 != null && !c0VarF0.J() && (i12 = c0VarF0.f5219c) >= i10 && i12 < i13) {
                c0VarF0.b(2);
                c0VarF0.a(obj);
                ((p) viewI.getLayoutParams()).f5277c = true;
            }
        }
        this.f5187q.M(i10, i11);
    }

    void w(int i10, int i11) {
        setMeasuredDimension(o.o(i10, getPaddingLeft() + getPaddingRight(), u0.F(this)), o.o(i11, getPaddingTop() + getPaddingBottom(), u0.E(this)));
    }

    void w0() {
        int iJ = this.f5193t.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((p) this.f5193t.i(i10).getLayoutParams()).f5277c = true;
        }
        this.f5187q.s();
    }

    void x0() {
        int iJ = this.f5193t.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            c0 c0VarF0 = f0(this.f5193t.i(i10));
            if (c0VarF0 != null && !c0VarF0.J()) {
                c0VarF0.b(6);
            }
        }
        w0();
        this.f5187q.t();
    }

    void y(View view) {
        int size;
        c0 c0VarF0 = f0(view);
        D0(view);
        g gVar = this.A;
        if (gVar != null && c0VarF0 != null) {
            gVar.n(c0VarF0);
        }
        List list = this.Q;
        if (list == null || (size = list.size() - 1) < 0) {
            return;
        }
        g0.a(this.Q.get(size));
        throw null;
    }

    public void y0(int i10) {
        int iG = this.f5193t.g();
        for (int i11 = 0; i11 < iG; i11++) {
            this.f5193t.f(i11).offsetLeftAndRight(i10);
        }
    }

    void z(View view) {
        int size;
        c0 c0VarF0 = f0(view);
        E0(view);
        g gVar = this.A;
        if (gVar != null && c0VarF0 != null) {
            gVar.o(c0VarF0);
        }
        List list = this.Q;
        if (list == null || (size = list.size() - 1) < 0) {
            return;
        }
        g0.a(this.Q.get(size));
        throw null;
    }

    public void z0(int i10) {
        int iG = this.f5193t.g();
        for (int i11 = 0; i11 < iG; i11++) {
            this.f5193t.f(i11).offsetTopAndBottom(i10);
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5185p = new w();
        this.f5187q = new u();
        this.f5195u = new androidx.recyclerview.widget.q();
        this.f5199w = new a();
        this.f5201x = new Rect();
        this.f5203y = new Rect();
        this.f5205z = new RectF();
        this.C = new ArrayList();
        this.D = new ArrayList();
        this.J = 0;
        this.R = false;
        this.S = false;
        this.T = 0;
        this.U = 0;
        this.V = new k();
        this.f5173d0 = new androidx.recyclerview.widget.c();
        this.f5174e0 = 0;
        this.f5175f0 = -1;
        this.f5186p0 = Float.MIN_VALUE;
        this.f5188q0 = Float.MIN_VALUE;
        this.f5190r0 = true;
        this.f5192s0 = new b0();
        this.f5196u0 = P0 ? new androidx.recyclerview.widget.e.b() : null;
        this.f5198v0 = new z();
        this.f5204y0 = false;
        this.f5206z0 = false;
        this.A0 = new m();
        this.B0 = false;
        this.D0 = new int[2];
        this.F0 = new int[2];
        this.G0 = new int[2];
        this.H0 = new int[2];
        this.I0 = new ArrayList();
        this.J0 = new b();
        this.K0 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f5181l0 = viewConfiguration.getScaledTouchSlop();
        this.f5186p0 = x0.f(viewConfiguration, context);
        this.f5188q0 = x0.j(viewConfiguration, context);
        this.f5183n0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f5184o0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f5173d0.v(this.A0);
        n0();
        p0();
        o0();
        if (u0.B(this) == 0) {
            u0.y0(this, 1);
        }
        this.P = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.l(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v5.c.f20845f, i10, 0);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            saveAttributeDataForStyleable(context, v5.c.f20845f, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(v5.c.f20854o);
        if (typedArrayObtainStyledAttributes.getInt(v5.c.f20848i, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f5197v = typedArrayObtainStyledAttributes.getBoolean(v5.c.f20847h, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(v5.c.f20849j, false);
        this.H = z10;
        if (z10) {
            q0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(v5.c.f20852m), typedArrayObtainStyledAttributes.getDrawable(v5.c.f20853n), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(v5.c.f20850k), typedArrayObtainStyledAttributes.getDrawable(v5.c.f20851l));
        }
        typedArrayObtainStyledAttributes.recycle();
        v(context, string, attributeSet, i10, 0);
        int[] iArr = L0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        if (i11 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i10, 0);
        }
        boolean z11 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class p extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c0 f5275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Rect f5276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f5277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f5278d;

        public p(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5276b = new Rect();
            this.f5277c = true;
            this.f5278d = false;
        }

        public int a() {
            return this.f5275a.m();
        }

        public boolean b() {
            return this.f5275a.y();
        }

        public boolean c() {
            return this.f5275a.v();
        }

        public boolean d() {
            return this.f5275a.t();
        }

        public p(int i10, int i11) {
            super(i10, i11);
            this.f5276b = new Rect();
            this.f5277c = true;
            this.f5278d = false;
        }

        public p(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5276b = new Rect();
            this.f5277c = true;
            this.f5278d = false;
        }

        public p(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5276b = new Rect();
            this.f5277c = true;
            this.f5278d = false;
        }

        public p(p pVar) {
            super((ViewGroup.LayoutParams) pVar);
            this.f5276b = new Rect();
            this.f5277c = true;
            this.f5278d = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class x extends m4.a {
        public static final Parcelable.Creator<x> CREATOR = new a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Parcelable f5294r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public x createFromParcel(Parcel parcel) {
                return new x(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public x createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new x(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public x[] newArray(int i10) {
                return new x[i10];
            }
        }

        x(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5294r = parcel.readParcelable(classLoader == null ? o.class.getClassLoader() : classLoader);
        }

        void b(x xVar) {
            this.f5294r = xVar.f5294r;
        }

        @Override // m4.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f5294r, 0);
        }

        x(Parcelable parcelable) {
            super(parcelable);
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        o oVar = this.B;
        if (oVar != null) {
            return oVar.G(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }
}
