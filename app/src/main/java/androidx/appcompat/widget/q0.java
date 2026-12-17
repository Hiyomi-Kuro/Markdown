package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f1909p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f1910q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f1911r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final View f1912s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Runnable f1913t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Runnable f1914u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1915v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1916w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int[] f1917x = new int[2];

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = q0.this.f1912s.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q0.this.e();
        }
    }

    public q0(View view) {
        this.f1912s = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1909p = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1910q = tapTimeout;
        this.f1911r = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f1914u;
        if (runnable != null) {
            this.f1912s.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1913t;
        if (runnable2 != null) {
            this.f1912s.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        o0 o0Var;
        View view = this.f1912s;
        androidx.appcompat.view.menu.p pVarB = b();
        if (pVarB != null && pVarB.a() && (o0Var = (o0) pVarB.j()) != null && o0Var.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            i(view, motionEventObtainNoHistory);
            j(o0Var, motionEventObtainNoHistory);
            boolean zE = o0Var.e(motionEventObtainNoHistory, this.f1916w);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z10 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zE && z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    private boolean g(MotionEvent motionEvent) {
        View view = this.f1912s;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1916w = motionEvent.getPointerId(0);
            if (this.f1913t == null) {
                this.f1913t = new a();
            }
            view.postDelayed(this.f1913t, this.f1910q);
            if (this.f1914u == null) {
                this.f1914u = new b();
            }
            view.postDelayed(this.f1914u, this.f1911r);
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f1916w);
            if (iFindPointerIndex >= 0 && !h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f1909p)) {
                a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            a();
        }
        return false;
    }

    private static boolean h(View view, float f10, float f11, float f12) {
        float f13 = -f12;
        return f10 >= f13 && f11 >= f13 && f10 < ((float) (view.getRight() - view.getLeft())) + f12 && f11 < ((float) (view.getBottom() - view.getTop())) + f12;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1917x;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f1917x;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    public abstract androidx.appcompat.view.menu.p b();

    protected abstract boolean c();

    protected boolean d() {
        androidx.appcompat.view.menu.p pVarB = b();
        if (pVarB == null || !pVarB.a()) {
            return true;
        }
        pVarB.dismiss();
        return true;
    }

    void e() {
        a();
        View view = this.f1912s;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f1915v = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = this.f1915v;
        if (z11) {
            z10 = f(motionEvent) || !d();
        } else {
            z10 = g(motionEvent) && c();
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1912s.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f1915v = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1915v = false;
        this.f1916w = -1;
        Runnable runnable = this.f1913t;
        if (runnable != null) {
            this.f1912s.removeCallbacks(runnable);
        }
    }
}
