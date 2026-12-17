package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.app.g0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f7800j = p7.a.f16184w;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f7801k = p7.a.f16185x;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f7802l = p7.a.C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet f7803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeInterpolator f7806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimeInterpolator f7807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f7808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ViewPropertyAnimator f7811i;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f7811i = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.f7803a = new LinkedHashSet();
        this.f7808f = 0;
        this.f7809g = 2;
        this.f7810h = 0;
    }

    private void F(View view, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f7811i = view.animate().translationY(i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new a());
    }

    private void M(View view, int i10) {
        this.f7809g = i10;
        Iterator it = this.f7803a.iterator();
        if (it.hasNext()) {
            g0.a(it.next());
            throw null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        return i10 == 2;
    }

    public boolean G() {
        return this.f7809g == 1;
    }

    public boolean H() {
        return this.f7809g == 2;
    }

    public void I(View view) {
        J(view, true);
    }

    public void J(View view, boolean z10) {
        if (G()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f7811i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        M(view, 1);
        int i10 = this.f7808f + this.f7810h;
        if (z10) {
            F(view, i10, this.f7805c, this.f7807e);
        } else {
            view.setTranslationY(i10);
        }
    }

    public void K(View view) {
        L(view, true);
    }

    public void L(View view, boolean z10) {
        if (H()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f7811i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        M(view, 2);
        if (z10) {
            F(view, 0, this.f7804b, this.f7806d);
        } else {
            view.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        this.f7808f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f7804b = a8.a.f(view.getContext(), f7800j, 225);
        this.f7805c = a8.a.f(view.getContext(), f7801k, 175);
        Context context = view.getContext();
        int i11 = f7802l;
        this.f7806d = a8.a.g(context, i11, q7.a.f16851d);
        this.f7807e = a8.a.g(view.getContext(), i11, q7.a.f16850c);
        return super.l(coordinatorLayout, view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i11 > 0) {
            I(view);
        } else if (i11 < 0) {
            K(view);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7803a = new LinkedHashSet();
        this.f7808f = 0;
        this.f7809g = 2;
        this.f7810h = 0;
    }
}
