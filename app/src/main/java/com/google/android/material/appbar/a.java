package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import f4.u0;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class a extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f7776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    OverScroller f7777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f7781i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private VelocityTracker f7782j;

    /* JADX INFO: renamed from: com.google.android.material.appbar.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class RunnableC0128a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final CoordinatorLayout f7783p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final View f7784q;

        RunnableC0128a(CoordinatorLayout coordinatorLayout, View view) {
            this.f7783p = coordinatorLayout;
            this.f7784q = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f7784q == null || (overScroller = a.this.f7777e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                a.this.M(this.f7783p, this.f7784q);
                return;
            }
            a aVar = a.this;
            aVar.O(this.f7783p, this.f7784q, aVar.f7777e.getCurrY());
            u0.g0(this.f7784q, this);
        }
    }

    public a() {
        this.f7779g = -1;
        this.f7781i = -1;
    }

    private void H() {
        if (this.f7782j == null) {
            this.f7782j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int action = motionEvent.getActionMasked();
        boolean handled = false;
        if (action == 1 || action == 3) {
            if (action == 1 && this.f7782j != null) {
                this.f7782j.addMovement(motionEvent);
                this.f7782j.computeCurrentVelocity(1000);
                float velocity = this.f7782j.getYVelocity(this.f7779g);
                I(coordinatorLayout, view, -K(view), 0, velocity);
                handled = true;
            }
            this.f7778f = false;
            this.f7779g = -1;
            if (this.f7782j != null) {
                this.f7782j.recycle();
                this.f7782j = null;
            }
        } else if (action == 2) {
            int index = motionEvent.findPointerIndex(this.f7779g);
            if (index == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(index);
            int delta = this.f7780h - y;
            this.f7780h = y;
            N(coordinatorLayout, view, delta, J(view), 0);
        } else if (action == 6) {
            int index = motionEvent.getActionIndex() == 0 ? 1 : 0;
            this.f7779g = motionEvent.getPointerId(index);
            this.f7780h = (int) (motionEvent.getY(index) + 0.5f);
        }
        if (this.f7782j != null) {
            this.f7782j.addMovement(motionEvent);
        }
        return this.f7778f || handled;
    }

    abstract boolean G(View view);

    final boolean I(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, float f10) {
        Runnable runnable = this.f7776d;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f7776d = null;
        }
        if (this.f7777e == null) {
            this.f7777e = new OverScroller(view.getContext());
        }
        this.f7777e.fling(0, E(), 0, Math.round(f10), 0, 0, i10, i11);
        if (!this.f7777e.computeScrollOffset()) {
            M(coordinatorLayout, view);
            return false;
        }
        RunnableC0128a runnableC0128a = new RunnableC0128a(coordinatorLayout, view);
        this.f7776d = runnableC0128a;
        u0.g0(view, runnableC0128a);
        return true;
    }

    abstract int J(View view);

    abstract int K(View view);

    abstract int L();

    abstract void M(CoordinatorLayout coordinatorLayout, View view);

    final int N(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        return P(coordinatorLayout, view, L() - i10, i11, i12);
    }

    int O(CoordinatorLayout coordinatorLayout, View view, int i10) {
        return P(coordinatorLayout, view, i10, IntCompanionObject.MIN_VALUE, IntCompanionObject.MAX_VALUE);
    }

    abstract int P(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f7781i < 0) {
            this.f7781i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f7778f) {
            int i10 = this.f7779g;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y10 - this.f7780h) > this.f7781i) {
                this.f7780h = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f7779g = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            boolean z10 = G(view) && coordinatorLayout.A(view, x10, y11);
            this.f7778f = z10;
            if (z10) {
                this.f7780h = y11;
                this.f7779g = motionEvent.getPointerId(0);
                H();
                OverScroller overScroller = this.f7777e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f7777e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f7782j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7779g = -1;
        this.f7781i = -1;
    }
}
