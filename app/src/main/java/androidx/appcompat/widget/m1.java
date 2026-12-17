package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class m1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    private static m1 A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static m1 f1856z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final View f1857p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CharSequence f1858q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f1859r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Runnable f1860s = new Runnable() { // from class: androidx.appcompat.widget.k1
        @Override // java.lang.Runnable
        public final void run() {
            m1.this.h(false);
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Runnable f1861t = new Runnable() { // from class: androidx.appcompat.widget.l1
        @Override // java.lang.Runnable
        public final void run() {
            m1.this.d();
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1862u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f1863v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private n1 f1864w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1865x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f1866y;

    private m1(View view, CharSequence charSequence) {
        this.f1857p = view;
        this.f1858q = charSequence;
        this.f1859r = f4.x0.g(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f1857p.removeCallbacks(this.f1860s);
    }

    private void c() {
        this.f1866y = true;
    }

    private void e() {
        this.f1857p.postDelayed(this.f1860s, ViewConfiguration.getLongPressTimeout());
    }

    private static void f(m1 m1Var) {
        m1 m1Var2 = f1856z;
        if (m1Var2 != null) {
            m1Var2.b();
        }
        f1856z = m1Var;
        if (m1Var != null) {
            m1Var.e();
        }
    }

    public static void g(View view, CharSequence charSequence) {
        m1 m1Var = f1856z;
        if (m1Var != null && m1Var.f1857p == view) {
            f(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new m1(view, charSequence);
            return;
        }
        m1 m1Var2 = A;
        if (m1Var2 != null && m1Var2.f1857p == view) {
            m1Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean i(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (!this.f1866y && Math.abs(x10 - this.f1862u) <= this.f1859r && Math.abs(y10 - this.f1863v) <= this.f1859r) {
            return false;
        }
        this.f1862u = x10;
        this.f1863v = y10;
        this.f1866y = false;
        return true;
    }

    void d() {
        if (A == this) {
            A = null;
            n1 n1Var = this.f1864w;
            if (n1Var != null) {
                n1Var.c();
                this.f1864w = null;
                c();
                this.f1857p.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1856z == this) {
            f(null);
        }
        this.f1857p.removeCallbacks(this.f1861t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z10) {
        long longPressTimeout;
        long j10;
        long j11;
        if (f4.u0.S(this.f1857p)) {
            f(null);
            m1 m1Var = A;
            if (m1Var != null) {
                m1Var.d();
            }
            A = this;
            this.f1865x = z10;
            n1 n1Var = new n1(this.f1857p.getContext());
            this.f1864w = n1Var;
            n1Var.e(this.f1857p, this.f1862u, this.f1863v, this.f1865x, this.f1858q);
            this.f1857p.addOnAttachStateChangeListener(this);
            if (this.f1865x) {
                j11 = 2500;
            } else {
                if ((f4.u0.M(this.f1857p) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 15000;
                }
                j11 = j10 - longPressTimeout;
            }
            this.f1857p.removeCallbacks(this.f1861t);
            this.f1857p.postDelayed(this.f1861t, j11);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1864w != null && this.f1865x) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1857p.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f1857p.isEnabled() && this.f1864w == null && i(motionEvent)) {
            f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1862u = view.getWidth() / 2;
        this.f1863v = view.getHeight() / 2;
        h(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }
}
