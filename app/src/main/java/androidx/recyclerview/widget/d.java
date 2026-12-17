package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import f4.u0;
import kotlin.KotlinVersion;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class d extends RecyclerView.n implements RecyclerView.r {
    private static final int[] D = {R.attr.state_pressed};
    private static final int[] E = new int[0];
    int A;
    private final Runnable B;
    private final RecyclerView.s C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final StateListDrawable f5437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Drawable f5438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final StateListDrawable f5441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Drawable f5442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f5443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f5444j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f5445k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f5446l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f5447m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f5448n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f5449o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f5450p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RecyclerView f5453s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final ValueAnimator f5460z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f5451q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f5452r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f5454t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f5455u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f5456v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f5457w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int[] f5458x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f5459y = new int[2];

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.q(500);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends RecyclerView.s {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void b(RecyclerView recyclerView, int i10, int i11) {
            d.this.B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f5463a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5463a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f5463a) {
                this.f5463a = false;
                return;
            }
            if (((Float) d.this.f5460z.getAnimatedValue()).floatValue() == 0.0f) {
                d dVar = d.this;
                dVar.A = 0;
                dVar.y(0);
            } else {
                d dVar2 = d.this;
                dVar2.A = 2;
                dVar2.v();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class C0085d implements ValueAnimator.AnimatorUpdateListener {
        C0085d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            d.this.f5437c.setAlpha(iFloatValue);
            d.this.f5438d.setAlpha(iFloatValue);
            d.this.v();
        }
    }

    d(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f5460z = valueAnimatorOfFloat;
        this.A = 0;
        this.B = new a();
        this.C = new b();
        this.f5437c = stateListDrawable;
        this.f5438d = drawable;
        this.f5441g = stateListDrawable2;
        this.f5442h = drawable2;
        this.f5439e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f5440f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f5443i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f5444j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f5435a = i11;
        this.f5436b = i12;
        stateListDrawable.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        drawable.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new C0085d());
        j(recyclerView);
    }

    private void C(float f10) {
        int[] iArrP = p();
        float fMax = Math.max(iArrP[0], Math.min(iArrP[1], f10));
        if (Math.abs(this.f5446l - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f5447m, fMax, iArrP, this.f5453s.computeVerticalScrollRange(), this.f5453s.computeVerticalScrollOffset(), this.f5452r);
        if (iX != 0) {
            this.f5453s.scrollBy(0, iX);
        }
        this.f5447m = fMax;
    }

    private void k() {
        this.f5453s.removeCallbacks(this.B);
    }

    private void l() {
        this.f5453s.V0(this);
        this.f5453s.W0(this);
        this.f5453s.X0(this.C);
        k();
    }

    private void m(Canvas canvas) {
        int i10 = this.f5452r;
        int i11 = this.f5443i;
        int i12 = i10 - i11;
        int i13 = this.f5449o;
        int i14 = this.f5448n;
        int i15 = i13 - (i14 / 2);
        this.f5441g.setBounds(0, 0, i14, i11);
        this.f5442h.setBounds(0, 0, this.f5451q, this.f5444j);
        canvas.translate(0.0f, i12);
        this.f5442h.draw(canvas);
        canvas.translate(i15, 0.0f);
        this.f5441g.draw(canvas);
        canvas.translate(-i15, -i12);
    }

    private void n(Canvas canvas) {
        int i10 = this.f5451q;
        int i11 = this.f5439e;
        int i12 = i10 - i11;
        int i13 = this.f5446l;
        int i14 = this.f5445k;
        int i15 = i13 - (i14 / 2);
        this.f5437c.setBounds(0, 0, i11, i14);
        this.f5438d.setBounds(0, 0, this.f5440f, this.f5452r);
        if (!s()) {
            canvas.translate(i12, 0.0f);
            this.f5438d.draw(canvas);
            canvas.translate(0.0f, i15);
            this.f5437c.draw(canvas);
            canvas.translate(-i12, -i15);
            return;
        }
        this.f5438d.draw(canvas);
        canvas.translate(this.f5439e, i15);
        canvas.scale(-1.0f, 1.0f);
        this.f5437c.draw(canvas);
        canvas.scale(1.0f, 1.0f);
        canvas.translate(-this.f5439e, -i15);
    }

    private int[] o() {
        int[] iArr = this.f5459y;
        int i10 = this.f5436b;
        iArr[0] = i10;
        iArr[1] = this.f5451q - i10;
        return iArr;
    }

    private int[] p() {
        int[] iArr = this.f5458x;
        int i10 = this.f5436b;
        iArr[0] = i10;
        iArr[1] = this.f5452r - i10;
        return iArr;
    }

    private void r(float f10) {
        int[] iArrO = o();
        float fMax = Math.max(iArrO[0], Math.min(iArrO[1], f10));
        if (Math.abs(this.f5449o - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f5450p, fMax, iArrO, this.f5453s.computeHorizontalScrollRange(), this.f5453s.computeHorizontalScrollOffset(), this.f5451q);
        if (iX != 0) {
            this.f5453s.scrollBy(iX, 0);
        }
        this.f5450p = fMax;
    }

    private boolean s() {
        return u0.D(this.f5453s) == 1;
    }

    private void w(int i10) {
        k();
        this.f5453s.postDelayed(this.B, i10);
    }

    private int x(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    private void z() {
        this.f5453s.h(this);
        this.f5453s.j(this);
        this.f5453s.k(this.C);
    }

    public void A() {
        int i10 = this.A;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                this.f5460z.cancel();
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f5460z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f5460z.setDuration(500L);
        this.f5460z.setStartDelay(0L);
        this.f5460z.start();
    }

    void B(int i10, int i11) {
        int iComputeVerticalScrollRange = this.f5453s.computeVerticalScrollRange();
        int i12 = this.f5452r;
        this.f5454t = iComputeVerticalScrollRange - i12 > 0 && i12 >= this.f5435a;
        int iComputeHorizontalScrollRange = this.f5453s.computeHorizontalScrollRange();
        int i13 = this.f5451q;
        boolean z10 = iComputeHorizontalScrollRange - i13 > 0 && i13 >= this.f5435a;
        this.f5455u = z10;
        boolean z11 = this.f5454t;
        if (!z11 && !z10) {
            if (this.f5456v != 0) {
                y(0);
                return;
            }
            return;
        }
        if (z11) {
            float f10 = i12;
            this.f5446l = (int) ((f10 * (i11 + (f10 / 2.0f))) / iComputeVerticalScrollRange);
            this.f5445k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
        }
        if (this.f5455u) {
            float f11 = i13;
            this.f5449o = (int) ((f11 * (i10 + (f11 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f5448n = Math.min(i13, (i13 * i13) / iComputeHorizontalScrollRange);
        }
        int i14 = this.f5456v;
        if (i14 == 0 || i14 == 1) {
            y(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f5456v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zU = u(motionEvent.getX(), motionEvent.getY());
            boolean zT = t(motionEvent.getX(), motionEvent.getY());
            if (zU || zT) {
                if (zT) {
                    this.f5457w = 1;
                    this.f5450p = (int) motionEvent.getX();
                } else if (zU) {
                    this.f5457w = 2;
                    this.f5447m = (int) motionEvent.getY();
                }
                y(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f5456v == 2) {
            this.f5447m = 0.0f;
            this.f5450p = 0.0f;
            y(1);
            this.f5457w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f5456v == 2) {
            A();
            if (this.f5457w == 1) {
                r(motionEvent.getX());
            }
            if (this.f5457w == 2) {
                C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.f5456v;
        if (i10 != 1) {
            return i10 == 2;
        }
        boolean zU = u(motionEvent.getX(), motionEvent.getY());
        boolean zT = t(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zU && !zT)) {
            return false;
        }
        if (zT) {
            this.f5457w = 1;
            this.f5450p = (int) motionEvent.getX();
        } else if (zU) {
            this.f5457w = 2;
            this.f5447m = (int) motionEvent.getY();
        }
        y(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void c(boolean z10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.z zVar) {
        if (this.f5451q != this.f5453s.getWidth() || this.f5452r != this.f5453s.getHeight()) {
            this.f5451q = this.f5453s.getWidth();
            this.f5452r = this.f5453s.getHeight();
            y(0);
        } else if (this.A != 0) {
            if (this.f5454t) {
                n(canvas);
            }
            if (this.f5455u) {
                m(canvas);
            }
        }
    }

    public void j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f5453s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            l();
        }
        this.f5453s = recyclerView;
        if (recyclerView != null) {
            z();
        }
    }

    void q(int i10) {
        int i11 = this.A;
        if (i11 == 1) {
            this.f5460z.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.A = 3;
        ValueAnimator valueAnimator = this.f5460z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f5460z.setDuration(i10);
        this.f5460z.start();
    }

    boolean t(float f10, float f11) {
        if (f11 < this.f5452r - this.f5443i) {
            return false;
        }
        int i10 = this.f5449o;
        int i11 = this.f5448n;
        return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) (i10 + (i11 / 2)));
    }

    boolean u(float f10, float f11) {
        if (s()) {
            if (f10 > this.f5439e / 2) {
                return false;
            }
        } else if (f10 < this.f5451q - this.f5439e) {
            return false;
        }
        int i10 = this.f5446l;
        int i11 = this.f5445k;
        return f11 >= ((float) (i10 - (i11 / 2))) && f11 <= ((float) (i10 + (i11 / 2)));
    }

    void v() {
        this.f5453s.invalidate();
    }

    void y(int i10) {
        if (i10 == 2 && this.f5456v != 2) {
            this.f5437c.setState(D);
            k();
        }
        if (i10 == 0) {
            v();
        } else {
            A();
        }
        if (this.f5456v == 2 && i10 != 2) {
            this.f5437c.setState(E);
            w(1200);
        } else if (i10 == 1) {
            w(1500);
        }
        this.f5456v = i10;
    }
}
