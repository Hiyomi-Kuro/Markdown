package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import f4.u0;
import g4.k0;
import g4.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    n4.c f7813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7815c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7817e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f7816d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f7818f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f7819g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f7820h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f7821i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final n4.c.AbstractC0283c f7822j = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends n4.c.AbstractC0283c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7824b = -1;

        a() {
        }

        private boolean n(View view, float f10) {
            if (f10 == 0.0f) {
                return Math.abs(view.getLeft() - this.f7823a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f7819g);
            }
            boolean z10 = u0.D(view) == 1;
            int i10 = SwipeDismissBehavior.this.f7818f;
            if (i10 == 2) {
                return true;
            }
            if (i10 == 0) {
                if (z10) {
                    return f10 < 0.0f;
                }
                return f10 > 0.0f;
            }
            if (i10 == 1) {
                if (z10) {
                    return f10 > 0.0f;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // n4.c.AbstractC0283c
        public int a(View view, int i10, int i11) {
            int width;
            int width2;
            int width3;
            boolean z10 = u0.D(view) == 1;
            int i12 = SwipeDismissBehavior.this.f7818f;
            if (i12 == 0) {
                if (z10) {
                    width = this.f7823a - view.getWidth();
                    width2 = this.f7823a;
                } else {
                    width = this.f7823a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i12 != 1) {
                width = this.f7823a - view.getWidth();
                width2 = view.getWidth() + this.f7823a;
            } else if (z10) {
                width = this.f7823a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f7823a - view.getWidth();
                width2 = this.f7823a;
            }
            return SwipeDismissBehavior.H(width, i10, width2);
        }

        @Override // n4.c.AbstractC0283c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // n4.c.AbstractC0283c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // n4.c.AbstractC0283c
        public void i(View view, int i10) {
            this.f7824b = i10;
            this.f7823a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f7815c = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f7815c = false;
            }
        }

        @Override // n4.c.AbstractC0283c
        public void j(int i10) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // n4.c.AbstractC0283c
        public void k(View view, int i10, int i11, int i12, int i13) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f7820h;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f7821i;
            float fAbs = Math.abs(i10 - this.f7823a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.G(0.0f, 1.0f - SwipeDismissBehavior.J(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // n4.c.AbstractC0283c
        public void l(View view, float f10, float f11) {
            int i10;
            boolean z10;
            this.f7824b = -1;
            int width = view.getWidth();
            if (n(view, f10)) {
                if (f10 >= 0.0f) {
                    int left = view.getLeft();
                    int i11 = this.f7823a;
                    if (left < i11) {
                        i10 = this.f7823a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f7823a - width;
                }
                z10 = true;
            } else {
                i10 = this.f7823a;
                z10 = false;
            }
            if (SwipeDismissBehavior.this.f7813a.F(i10, view.getTop())) {
                u0.g0(view, new c(view, z10));
            } else if (z10) {
                SwipeDismissBehavior.this.getClass();
            }
        }

        @Override // n4.c.AbstractC0283c
        public boolean m(View view, int i10) {
            int i11 = this.f7824b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.F(view);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements n0 {
        b() {
        }

        @Override // g4.n0
        public boolean a(View view, n0.a aVar) {
            if (!SwipeDismissBehavior.this.F(view)) {
                return false;
            }
            boolean z10 = u0.D(view) == 1;
            int i10 = SwipeDismissBehavior.this.f7818f;
            u0.Y(view, (!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            SwipeDismissBehavior.this.getClass();
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class c implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final View f7827p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f7828q;

        c(View view, boolean z10) {
            this.f7827p = view;
            this.f7828q = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            n4.c cVar = SwipeDismissBehavior.this.f7813a;
            if (cVar != null && cVar.k(true)) {
                u0.g0(this.f7827p, this);
            } else if (this.f7828q) {
                SwipeDismissBehavior.this.getClass();
            }
        }
    }

    static float G(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    static int H(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    private void I(ViewGroup viewGroup) {
        if (this.f7813a == null) {
            this.f7813a = this.f7817e ? n4.c.l(viewGroup, this.f7816d, this.f7822j) : n4.c.m(viewGroup, this.f7822j);
        }
    }

    static float J(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    private void N(View view) {
        u0.i0(view, 1048576);
        if (F(view)) {
            u0.k0(view, k0.a.f10704y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f7813a == null) {
            return false;
        }
        if (this.f7815c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f7813a.z(motionEvent);
        return true;
    }

    public boolean F(View view) {
        return true;
    }

    public void K(float f10) {
        this.f7821i = G(0.0f, f10, 1.0f);
    }

    public void L(float f10) {
        this.f7820h = G(0.0f, f10, 1.0f);
    }

    public void M(int i10) {
        this.f7818f = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zA = this.f7814b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zA = coordinatorLayout.A(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f7814b = zA;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f7814b = false;
        }
        if (zA) {
            I(coordinatorLayout);
            if (!this.f7815c && this.f7813a.G(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        boolean zL = super.l(coordinatorLayout, view, i10);
        if (u0.B(view) == 0) {
            u0.y0(view, 1);
            N(view);
        }
        return zL;
    }
}
