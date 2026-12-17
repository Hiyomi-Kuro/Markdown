package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.g0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.internal.m;
import f4.u0;
import f4.u1;
import f8.k;
import g4.k0;
import g4.n0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;
import p7.h;
import p7.i;
import p7.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.b {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final int f7838h0 = i.f16300c;
    private boolean A;
    private final g B;
    private ValueAnimator C;
    int D;
    int E;
    int F;
    float G;
    int H;
    float I;
    boolean J;
    private boolean K;
    private boolean L;
    int M;
    int N;
    n4.c O;
    private boolean P;
    private int Q;
    private boolean R;
    private float S;
    private int T;
    int U;
    int V;
    WeakReference W;
    WeakReference X;
    WeakReference Y;
    private final ArrayList Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7839a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private VelocityTracker f7840a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7841b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    int f7842b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7843c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f7844c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f7845d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    boolean f7846d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7847e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private Map f7848e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f7849f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    final SparseIntArray f7850f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7851g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final n4.c.AbstractC0283c f7852g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f7854i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f8.g f7855j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f7856k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f7857l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f7858m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f7859n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f7860o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f7861p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7862q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f7863r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f7864s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f7865t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f7866u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f7867v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f7868w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f7869x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f7870y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private k f7871z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ View f7872p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f7873q;

        a(View view, int i10) {
            this.f7872p = view;
            this.f7873q = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.S0(this.f7872p, this.f7873q, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f7855j != null) {
                BottomSheetBehavior.this.f7855j.S(fFloatValue);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements m.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f7876a;

        c(boolean z10) {
            this.f7876a = z10;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.m.d
        public u1 a(View view, u1 u1Var, m.e eVar) {
            boolean z10;
            u3.f fVarF = u1Var.f(u1.m.h());
            u3.f fVarF2 = u1Var.f(u1.m.e());
            BottomSheetBehavior.this.f7869x = fVarF.f20221b;
            boolean zE = m.e(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f7861p) {
                BottomSheetBehavior.this.f7868w = u1Var.i();
                paddingBottom = eVar.f8237d + BottomSheetBehavior.this.f7868w;
            }
            if (BottomSheetBehavior.this.f7862q) {
                paddingLeft = (zE ? eVar.f8236c : eVar.f8234a) + fVarF.f20220a;
            }
            if (BottomSheetBehavior.this.f7863r) {
                paddingRight = (zE ? eVar.f8234a : eVar.f8236c) + fVarF.f20222c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z11 = true;
            if (BottomSheetBehavior.this.f7865t) {
                int i10 = marginLayoutParams.leftMargin;
                int i11 = fVarF.f20220a;
                if (i10 != i11) {
                    marginLayoutParams.leftMargin = i11;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (BottomSheetBehavior.this.f7866u) {
                int i12 = marginLayoutParams.rightMargin;
                int i13 = fVarF.f20222c;
                if (i12 != i13) {
                    marginLayoutParams.rightMargin = i13;
                    z10 = true;
                }
            }
            if (BottomSheetBehavior.this.f7867v) {
                int i14 = marginLayoutParams.topMargin;
                int i15 = fVarF.f20221b;
                if (i14 != i15) {
                    marginLayoutParams.topMargin = i15;
                } else {
                    z11 = z10;
                }
            } else {
                z11 = z10;
            }
            if (z11) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f7876a) {
                BottomSheetBehavior.this.f7859n = fVarF2.f20223d;
            }
            if (!BottomSheetBehavior.this.f7861p && !this.f7876a) {
                return u1Var;
            }
            BottomSheetBehavior.this.X0(false);
            return u1Var;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d extends n4.c.AbstractC0283c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f7878a;

        d() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.V + bottomSheetBehavior.k0()) / 2;
        }

        @Override // n4.c.AbstractC0283c
        public int a(View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // n4.c.AbstractC0283c
        public int b(View view, int i10, int i11) {
            return x3.a.b(i10, BottomSheetBehavior.this.k0(), e(view));
        }

        @Override // n4.c.AbstractC0283c
        public int e(View view) {
            return BottomSheetBehavior.this.c0() ? BottomSheetBehavior.this.V : BottomSheetBehavior.this.H;
        }

        @Override // n4.c.AbstractC0283c
        public void j(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.L) {
                BottomSheetBehavior.this.L0(1);
            }
        }

        @Override // n4.c.AbstractC0283c
        public void k(View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.h0(i11);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // n4.c.AbstractC0283c
        public void l(View view, float f10, float f11) {
            int i10 = 6;
            if (f11 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.J && bottomSheetBehavior.P0(view, f11)) {
                    if ((Math.abs(f10) < Math.abs(f11) && f11 > BottomSheetBehavior.this.f7847e) || n(view)) {
                        i10 = 5;
                    } else if (BottomSheetBehavior.this.f7841b || Math.abs(view.getTop() - BottomSheetBehavior.this.k0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.F)) {
                        i10 = 3;
                    }
                } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.f7841b) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i11 = bottomSheetBehavior2.F;
                        if (top < i11) {
                            if (top < Math.abs(top - bottomSheetBehavior2.H)) {
                                i10 = 3;
                            } else if (BottomSheetBehavior.this.Q0()) {
                                i10 = 4;
                            }
                        } else if (Math.abs(top - i11) >= Math.abs(top - BottomSheetBehavior.this.H) || BottomSheetBehavior.this.Q0()) {
                            i10 = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.E) < Math.abs(top - BottomSheetBehavior.this.H)) {
                        i10 = 3;
                    } else {
                        i10 = 4;
                    }
                } else if (BottomSheetBehavior.this.f7841b) {
                    i10 = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.F) >= Math.abs(top2 - BottomSheetBehavior.this.H) || BottomSheetBehavior.this.Q0()) {
                        i10 = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.f7841b) {
                i10 = 3;
            } else {
                int top3 = view.getTop();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f7878a;
                if (BottomSheetBehavior.this.Q0()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.N0(jCurrentTimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.V)) {
                        i10 = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.F) {
                }
                i10 = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.S0(view, i10, bottomSheetBehavior4.R0());
        }

        @Override // n4.c.AbstractC0283c
        public boolean m(View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.M;
            if (i11 == 1 || bottomSheetBehavior.f7846d0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f7842b0 == i10) {
                WeakReference weakReference = bottomSheetBehavior.Y;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f7878a = System.currentTimeMillis();
            WeakReference weakReference2 = BottomSheetBehavior.this.W;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e implements n0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7880a;

        e(int i10) {
            this.f7880a = i10;
        }

        @Override // g4.n0
        public boolean a(View view, n0.a aVar) {
            BottomSheetBehavior.this.K0(this.f7880a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.f7839a = 0;
        this.f7841b = true;
        this.f7843c = false;
        this.f7857l = -1;
        this.f7858m = -1;
        this.B = new g(this, null);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = 4;
        this.N = 4;
        this.S = 0.1f;
        this.Z = new ArrayList();
        this.f7850f0 = new SparseIntArray();
        this.f7852g0 = new d();
    }

    private void M0(View view) {
        boolean z10 = (Build.VERSION.SDK_INT < 29 || o0() || this.f7851g) ? false : true;
        if (this.f7861p || this.f7862q || this.f7863r || this.f7865t || this.f7866u || this.f7867v || z10) {
            m.a(view, new c(z10));
        }
    }

    private boolean O0() {
        if (this.O != null) {
            return this.L || this.M == 1;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S0(View view, int i10, boolean z10) {
        int iL0 = l0(i10);
        n4.c cVar = this.O;
        if (cVar == null || (!z10 ? cVar.H(view, view.getLeft(), iL0) : cVar.F(view.getLeft(), iL0))) {
            L0(i10);
            return;
        }
        L0(2);
        V0(i10, true);
        this.B.c(i10);
    }

    private void T0() {
        WeakReference weakReference = this.W;
        if (weakReference != null) {
            U0((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.X;
        if (weakReference2 != null) {
            U0((View) weakReference2.get(), 1);
        }
    }

    private void U0(View view, int i10) {
        if (view == null) {
            return;
        }
        d0(view, i10);
        if (!this.f7841b && this.M != 6) {
            this.f7850f0.put(i10, X(view, h.f16275a, 6));
        }
        if (this.J && q0() && this.M != 5) {
            t0(view, k0.a.f10704y, 5);
        }
        int i11 = this.M;
        if (i11 == 3) {
            t0(view, k0.a.f10703x, this.f7841b ? 4 : 6);
            return;
        }
        if (i11 == 4) {
            t0(view, k0.a.f10702w, this.f7841b ? 3 : 6);
        } else {
            if (i11 != 6) {
                return;
            }
            t0(view, k0.a.f10703x, 4);
            t0(view, k0.a.f10702w, 3);
        }
    }

    private void V0(int i10, boolean z10) {
        boolean zN0;
        ValueAnimator valueAnimator;
        if (i10 == 2 || this.A == (zN0 = n0()) || this.f7855j == null) {
            return;
        }
        this.A = zN0;
        if (!z10 || (valueAnimator = this.C) == null) {
            ValueAnimator valueAnimator2 = this.C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.C.cancel();
            }
            this.f7855j.S(this.A ? 0.0f : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.C.reverse();
            return;
        }
        float f10 = zN0 ? 0.0f : 1.0f;
        this.C.setFloatValues(1.0f - f10, f10);
        this.C.start();
    }

    private void W0(boolean z10) {
        Map map;
        WeakReference weakReference = this.W;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f7848e0 != null) {
                    return;
                } else {
                    this.f7848e0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.W.get()) {
                    if (z10) {
                        this.f7848e0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f7843c) {
                            u0.y0(childAt, 4);
                        }
                    } else if (this.f7843c && (map = this.f7848e0) != null && map.containsKey(childAt)) {
                        u0.y0(childAt, ((Integer) this.f7848e0.get(childAt)).intValue());
                    }
                }
            }
            if (!z10) {
                this.f7848e0 = null;
            } else if (this.f7843c) {
                ((View) this.W.get()).sendAccessibilityEvent(8);
            }
        }
    }

    private int X(View view, int i10, int i11) {
        return u0.c(view, view.getResources().getString(i10), e0(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X0(boolean z10) {
        View view;
        if (this.W != null) {
            Y();
            if (this.M != 4 || (view = (View) this.W.get()) == null) {
                return;
            }
            if (z10) {
                K0(4);
            } else {
                view.requestLayout();
            }
        }
    }

    private void Y() {
        int iA0 = a0();
        if (this.f7841b) {
            this.H = Math.max(this.V - iA0, this.E);
        } else {
            this.H = this.V - iA0;
        }
    }

    private void Z() {
        this.F = (int) (this.V * (1.0f - this.G));
    }

    private int a0() {
        int i10;
        if (this.f7851g) {
            return Math.min(Math.max(this.f7853h, this.V - ((this.U * 9) / 16)), this.T) + this.f7868w;
        }
        return (this.f7860o || this.f7861p || (i10 = this.f7859n) <= 0) ? this.f7849f + this.f7868w : Math.max(this.f7849f, i10 + this.f7854i);
    }

    private float b0(int i10) {
        float f10;
        float fK0;
        int i11 = this.H;
        if (i10 > i11 || i11 == k0()) {
            int i12 = this.H;
            f10 = i12 - i10;
            fK0 = this.V - i12;
        } else {
            int i13 = this.H;
            f10 = i13 - i10;
            fK0 = i13 - k0();
        }
        return f10 / fK0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c0() {
        return p0() && q0();
    }

    private void d0(View view, int i10) {
        if (view == null) {
            return;
        }
        u0.i0(view, 524288);
        u0.i0(view, 262144);
        u0.i0(view, 1048576);
        int i11 = this.f7850f0.get(i10, -1);
        if (i11 != -1) {
            u0.i0(view, i11);
            this.f7850f0.delete(i10);
        }
    }

    private n0 e0(int i10) {
        return new e(i10);
    }

    private void f0(Context context) {
        if (this.f7871z == null) {
            return;
        }
        f8.g gVar = new f8.g(this.f7871z);
        this.f7855j = gVar;
        gVar.H(context);
        ColorStateList colorStateList = this.f7856k;
        if (colorStateList != null) {
            this.f7855j.R(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
        this.f7855j.setTint(typedValue.data);
    }

    private void g0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.C.addUpdateListener(new b());
    }

    private int j0(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, IntCompanionObject.MIN_VALUE);
    }

    private int l0(int i10) {
        if (i10 == 3) {
            return k0();
        }
        if (i10 == 4) {
            return this.H;
        }
        if (i10 == 5) {
            return this.V;
        }
        if (i10 == 6) {
            return this.F;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i10);
    }

    private float m0() {
        VelocityTracker velocityTracker = this.f7840a0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f7845d);
        return this.f7840a0.getYVelocity(this.f7842b0);
    }

    private boolean n0() {
        if (this.M == 3) {
            return this.f7870y || k0() == 0;
        }
        return false;
    }

    private boolean r0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && u0.S(view);
    }

    private void t0(View view, k0.a aVar, int i10) {
        u0.k0(view, aVar, null, e0(i10));
    }

    private void u0() {
        this.f7842b0 = -1;
        VelocityTracker velocityTracker = this.f7840a0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f7840a0 = null;
        }
    }

    private void v0(f fVar) {
        int i10 = this.f7839a;
        if (i10 == 0) {
            return;
        }
        if (i10 == -1 || (i10 & 1) == 1) {
            this.f7849f = fVar.f7883s;
        }
        if (i10 == -1 || (i10 & 2) == 2) {
            this.f7841b = fVar.f7884t;
        }
        if (i10 == -1 || (i10 & 4) == 4) {
            this.J = fVar.f7885u;
        }
        if (i10 == -1 || (i10 & 8) == 8) {
            this.K = fVar.f7886v;
        }
    }

    private void w0(View view, Runnable runnable) {
        if (r0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        this.Q = 0;
        this.R = false;
        return (i10 & 2) != 0;
    }

    public void A0(boolean z10) {
        this.f7860o = z10;
    }

    public void B0(float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.G = f10;
        if (this.W != null) {
            Z();
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void C(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
        WeakReference weakReference;
        int i11 = 3;
        if (view.getTop() == k0()) {
            L0(3);
            return;
        }
        if (!s0() || ((weakReference = this.Y) != null && view2 == weakReference.get() && this.R)) {
            if (this.Q > 0) {
                if (!this.f7841b && view.getTop() > this.F) {
                    i11 = 6;
                }
            } else if (this.J && P0(view, m0())) {
                i11 = 5;
            } else if (this.Q == 0) {
                int top = view.getTop();
                if (!this.f7841b) {
                    int i12 = this.F;
                    if (top < i12) {
                        if (top >= Math.abs(top - this.H)) {
                            if (Q0()) {
                                i11 = 4;
                            } else {
                                i11 = 6;
                            }
                        }
                    } else if (Math.abs(top - i12) < Math.abs(top - this.H)) {
                        i11 = 6;
                    } else {
                        i11 = 4;
                    }
                } else if (Math.abs(top - this.E) >= Math.abs(top - this.H)) {
                    i11 = 4;
                }
            } else {
                if (!this.f7841b) {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - this.F) < Math.abs(top2 - this.H)) {
                        i11 = 6;
                    }
                }
                i11 = 4;
            }
            S0(view, i11, false);
            this.R = false;
        }
    }

    public void C0(boolean z10) {
        if (this.J != z10) {
            this.J = z10;
            if (!z10 && this.M == 5) {
                K0(4);
            }
            T0();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.M == 1 && actionMasked == 0) {
            return true;
        }
        if (O0()) {
            this.O.z(motionEvent);
        }
        if (actionMasked == 0) {
            u0();
        }
        if (this.f7840a0 == null) {
            this.f7840a0 = VelocityTracker.obtain();
        }
        this.f7840a0.addMovement(motionEvent);
        if (O0() && actionMasked == 2 && !this.P && Math.abs(this.f7844c0 - motionEvent.getY()) > this.O.u()) {
            this.O.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.P;
    }

    public void D0(int i10) {
        this.f7858m = i10;
    }

    public void E0(int i10) {
        this.f7857l = i10;
    }

    public void F0(int i10) {
        G0(i10, false);
    }

    public final void G0(int i10, boolean z10) {
        if (i10 == -1) {
            if (this.f7851g) {
                return;
            } else {
                this.f7851g = true;
            }
        } else {
            if (!this.f7851g && this.f7849f == i10) {
                return;
            }
            this.f7851g = false;
            this.f7849f = Math.max(0, i10);
        }
        X0(z10);
    }

    public void H0(int i10) {
        this.f7839a = i10;
    }

    public void I0(int i10) {
        this.f7847e = i10;
    }

    public void J0(boolean z10) {
        this.K = z10;
    }

    public void K0(int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!this.J && i10 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
            return;
        }
        int i11 = (i10 == 6 && this.f7841b && l0(i10) <= this.E) ? 3 : i10;
        WeakReference weakReference = this.W;
        if (weakReference == null || weakReference.get() == null) {
            L0(i10);
        } else {
            View view = (View) this.W.get();
            w0(view, new a(view, i11));
        }
    }

    void L0(int i10) {
        if (this.M == i10) {
            return;
        }
        this.M = i10;
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.J && i10 == 5)) {
            this.N = i10;
        }
        WeakReference weakReference = this.W;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        if (i10 == 3) {
            W0(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            W0(false);
        }
        V0(i10, true);
        if (this.Z.size() <= 0) {
            T0();
        } else {
            g0.a(this.Z.get(0));
            throw null;
        }
    }

    public boolean N0(long j10, float f10) {
        return false;
    }

    boolean P0(View view, float f10) {
        if (this.K) {
            return true;
        }
        if (q0() && view.getTop() >= this.H) {
            return Math.abs((((float) view.getTop()) + (f10 * this.S)) - ((float) this.H)) / ((float) a0()) > 0.5f;
        }
        return false;
    }

    public boolean Q0() {
        return false;
    }

    public boolean R0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void g(CoordinatorLayout.e eVar) {
        super.g(eVar);
        this.W = null;
        this.O = null;
    }

    void h0(int i10) {
        if (((View) this.W.get()) == null || this.Z.isEmpty()) {
            return;
        }
        b0(i10);
        if (this.Z.size() <= 0) {
            return;
        }
        g0.a(this.Z.get(0));
        throw null;
    }

    View i0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (u0.U(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View viewI0 = i0(viewGroup.getChildAt(i10));
                if (viewI0 != null) {
                    return viewI0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void j() {
        super.j();
        this.W = null;
        this.O = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        n4.c cVar;
        if (!view.isShown() || !this.L) {
            this.P = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            u0();
        }
        if (this.f7840a0 == null) {
            this.f7840a0 = VelocityTracker.obtain();
        }
        this.f7840a0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            this.f7844c0 = (int) motionEvent.getY();
            if (this.M != 2) {
                WeakReference weakReference = this.Y;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.A(view2, x10, this.f7844c0)) {
                    this.f7842b0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f7846d0 = true;
                }
            }
            this.P = this.f7842b0 == -1 && !coordinatorLayout.A(view, x10, this.f7844c0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f7846d0 = false;
            this.f7842b0 = -1;
            if (this.P) {
                this.P = false;
                return false;
            }
        }
        if (!this.P && (cVar = this.O) != null && cVar.G(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.Y;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.P || this.M == 1 || coordinatorLayout.A(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.O == null || Math.abs(((float) this.f7844c0) - motionEvent.getY()) <= ((float) this.O.u())) ? false : true;
    }

    public int k0() {
        if (this.f7841b) {
            return this.E;
        }
        return Math.max(this.D, this.f7864s ? 0 : this.f7869x);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (u0.A(coordinatorLayout) && !u0.A(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.W == null) {
            this.f7853h = coordinatorLayout.getResources().getDimensionPixelSize(p7.c.f16194a);
            M0(view);
            u0.H0(view, new com.google.android.material.bottomsheet.a(view));
            this.W = new WeakReference(view);
            f8.g gVar = this.f7855j;
            if (gVar != null) {
                u0.s0(view, gVar);
                f8.g gVar2 = this.f7855j;
                float fX = this.I;
                if (fX == -1.0f) {
                    fX = u0.x(view);
                }
                gVar2.Q(fX);
            } else {
                ColorStateList colorStateList = this.f7856k;
                if (colorStateList != null) {
                    u0.t0(view, colorStateList);
                }
            }
            T0();
            if (u0.B(view) == 0) {
                u0.y0(view, 1);
            }
        }
        if (this.O == null) {
            this.O = n4.c.m(coordinatorLayout, this.f7852g0);
        }
        int top = view.getTop();
        coordinatorLayout.I(view, i10);
        this.U = coordinatorLayout.getWidth();
        this.V = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.T = height;
        int i11 = this.V;
        int i12 = i11 - height;
        int i13 = this.f7869x;
        if (i12 < i13) {
            if (this.f7864s) {
                this.T = i11;
            } else {
                this.T = i11 - i13;
            }
        }
        this.E = Math.max(0, i11 - this.T);
        Z();
        Y();
        int i14 = this.M;
        if (i14 == 3) {
            u0.Z(view, k0());
        } else if (i14 == 6) {
            u0.Z(view, this.F);
        } else if (this.J && i14 == 5) {
            u0.Z(view, this.V);
        } else if (i14 == 4) {
            u0.Z(view, this.H);
        } else if (i14 == 1 || i14 == 2) {
            u0.Z(view, top - view.getTop());
        }
        V0(this.M, false);
        this.Y = new WeakReference(i0(view));
        if (this.Z.size() <= 0) {
            return true;
        }
        g0.a(this.Z.get(0));
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(j0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f7857l, marginLayoutParams.width), j0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f7858m, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean o(CoordinatorLayout coordinatorLayout, View view, View view2, float f10, float f11) {
        WeakReference weakReference;
        return s0() && (weakReference = this.Y) != null && view2 == weakReference.get() && (this.M != 3 || super.o(coordinatorLayout, view, view2, f10, f11));
    }

    public boolean o0() {
        return this.f7860o;
    }

    public boolean p0() {
        return this.J;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 1) {
            return;
        }
        WeakReference weakReference = this.Y;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if (!s0() || view2 == view3) {
            int top = view.getTop();
            int i13 = top - i11;
            if (i11 > 0) {
                if (i13 < k0()) {
                    int iK0 = top - k0();
                    iArr[1] = iK0;
                    u0.Z(view, -iK0);
                    L0(3);
                } else {
                    if (!this.L) {
                        return;
                    }
                    iArr[1] = i11;
                    u0.Z(view, -i11);
                    L0(1);
                }
            } else if (i11 < 0 && !view2.canScrollVertically(-1)) {
                if (i13 > this.H && !c0()) {
                    int i14 = top - this.H;
                    iArr[1] = i14;
                    u0.Z(view, -i14);
                    L0(4);
                } else {
                    if (!this.L) {
                        return;
                    }
                    iArr[1] = i11;
                    u0.Z(view, -i11);
                    L0(1);
                }
            }
            h0(view.getTop());
            this.Q = i11;
            this.R = true;
        }
    }

    public boolean q0() {
        return true;
    }

    public boolean s0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        f fVar = (f) parcelable;
        super.x(coordinatorLayout, view, fVar.a());
        v0(fVar);
        int i10 = fVar.f7882r;
        if (i10 == 1 || i10 == 2) {
            this.M = 4;
            this.N = 4;
        } else {
            this.M = i10;
            this.N = i10;
        }
    }

    public void x0(boolean z10) {
        this.L = z10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new f(super.y(coordinatorLayout, view), this);
    }

    public void y0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.D = i10;
        V0(this.M, true);
    }

    public void z0(boolean z10) {
        if (this.f7841b == z10) {
            return;
        }
        this.f7841b = z10;
        if (this.W != null) {
            Y();
        }
        L0((this.f7841b && this.M == 6) ? 3 : this.M);
        V0(this.M, true);
        T0();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f7888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f7889c;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.f7888b = false;
                n4.c cVar = BottomSheetBehavior.this.O;
                if (cVar != null && cVar.k(true)) {
                    g gVar = g.this;
                    gVar.c(gVar.f7887a);
                    return;
                }
                g gVar2 = g.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.M == 2) {
                    bottomSheetBehavior.L0(gVar2.f7887a);
                }
            }
        }

        private g() {
            this.f7889c = new a();
        }

        void c(int i10) {
            WeakReference weakReference = BottomSheetBehavior.this.W;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f7887a = i10;
            if (this.f7888b) {
                return;
            }
            u0.g0((View) BottomSheetBehavior.this.W.get(), this.f7889c);
            this.f7888b = true;
        }

        /* synthetic */ g(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    protected static class f extends m4.a {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final int f7882r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f7883s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f7884t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f7885u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f7886v;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel parcel) {
                return new f(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new f(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public f[] newArray(int i10) {
                return new f[i10];
            }
        }

        public f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7882r = parcel.readInt();
            this.f7883s = parcel.readInt();
            this.f7884t = parcel.readInt() == 1;
            this.f7885u = parcel.readInt() == 1;
            this.f7886v = parcel.readInt() == 1;
        }

        @Override // m4.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f7882r);
            parcel.writeInt(this.f7883s);
            parcel.writeInt(this.f7884t ? 1 : 0);
            parcel.writeInt(this.f7885u ? 1 : 0);
            parcel.writeInt(this.f7886v ? 1 : 0);
        }

        public f(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f7882r = bottomSheetBehavior.M;
            this.f7883s = bottomSheetBehavior.f7849f;
            this.f7884t = bottomSheetBehavior.f7841b;
            this.f7885u = bottomSheetBehavior.J;
            this.f7886v = bottomSheetBehavior.K;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i10;
        this.f7839a = 0;
        this.f7841b = true;
        this.f7843c = false;
        this.f7857l = -1;
        this.f7858m = -1;
        this.B = new g(this, null);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = 4;
        this.N = 4;
        this.S = 0.1f;
        this.Z = new ArrayList();
        this.f7850f0 = new SparseIntArray();
        this.f7852g0 = new d();
        this.f7854i = context.getResources().getDimensionPixelSize(p7.c.N);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f16497x);
        if (typedArrayObtainStyledAttributes.hasValue(j.B)) {
            this.f7856k = c8.c.a(context, typedArrayObtainStyledAttributes, j.B);
        }
        if (typedArrayObtainStyledAttributes.hasValue(j.T)) {
            this.f7871z = k.e(context, attributeSet, p7.a.f16163b, f7838h0).m();
        }
        f0(context);
        g0();
        this.I = typedArrayObtainStyledAttributes.getDimension(j.A, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(j.f16505y)) {
            E0(typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f16505y, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(j.f16513z)) {
            D0(typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f16513z, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(j.H);
        if (typedValuePeekValue != null && (i10 = typedValuePeekValue.data) == -1) {
            F0(i10);
        } else {
            F0(typedArrayObtainStyledAttributes.getDimensionPixelSize(j.H, -1));
        }
        C0(typedArrayObtainStyledAttributes.getBoolean(j.G, false));
        A0(typedArrayObtainStyledAttributes.getBoolean(j.L, false));
        z0(typedArrayObtainStyledAttributes.getBoolean(j.E, true));
        J0(typedArrayObtainStyledAttributes.getBoolean(j.K, false));
        x0(typedArrayObtainStyledAttributes.getBoolean(j.C, true));
        H0(typedArrayObtainStyledAttributes.getInt(j.I, 0));
        B0(typedArrayObtainStyledAttributes.getFloat(j.F, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(j.D);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            y0(typedValuePeekValue2.data);
        } else {
            y0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(j.D, 0));
        }
        I0(typedArrayObtainStyledAttributes.getInt(j.J, 500));
        this.f7861p = typedArrayObtainStyledAttributes.getBoolean(j.P, false);
        this.f7862q = typedArrayObtainStyledAttributes.getBoolean(j.Q, false);
        this.f7863r = typedArrayObtainStyledAttributes.getBoolean(j.R, false);
        this.f7864s = typedArrayObtainStyledAttributes.getBoolean(j.S, true);
        this.f7865t = typedArrayObtainStyledAttributes.getBoolean(j.M, false);
        this.f7866u = typedArrayObtainStyledAttributes.getBoolean(j.N, false);
        this.f7867v = typedArrayObtainStyledAttributes.getBoolean(j.O, false);
        this.f7870y = typedArrayObtainStyledAttributes.getBoolean(j.U, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f7845d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
