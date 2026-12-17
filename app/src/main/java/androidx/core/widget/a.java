package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import f4.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {
    private static final int G = ViewConfiguration.getTapTimeout();
    private boolean A;
    boolean B;
    boolean C;
    boolean D;
    private boolean E;
    private boolean F;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final View f3882r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Runnable f3883s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3886v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f3887w;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final C0057a f3880p = new C0057a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Interpolator f3881q = new AccelerateInterpolator();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float[] f3884t = {0.0f, 0.0f};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float[] f3885u = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float[] f3888x = {0.0f, 0.0f};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float[] f3889y = {0.0f, 0.0f};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float[] f3890z = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class C0057a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f3893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f3894d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f3900j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f3901k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f3895e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f3899i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f3896f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f3897g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f3898h = 0;

        C0057a() {
        }

        private float e(long j10) {
            long j11 = this.f3895e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f3899i;
            if (j12 < 0 || j10 < j12) {
                return a.e((j10 - j11) / this.f3891a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f3900j;
            return (1.0f - f10) + (f10 * a.e((j10 - j12) / this.f3901k, 0.0f, 1.0f));
        }

        private float g(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        public void a() {
            if (this.f3896f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j10 = jCurrentAnimationTimeMillis - this.f3896f;
            this.f3896f = jCurrentAnimationTimeMillis;
            float f10 = j10 * fG;
            this.f3897g = (int) (this.f3893c * f10);
            this.f3898h = (int) (f10 * this.f3894d);
        }

        public int b() {
            return this.f3897g;
        }

        public int c() {
            return this.f3898h;
        }

        public int d() {
            float f10 = this.f3893c;
            return (int) (f10 / Math.abs(f10));
        }

        public int f() {
            float f10 = this.f3894d;
            return (int) (f10 / Math.abs(f10));
        }

        public boolean h() {
            return this.f3899i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f3899i + ((long) this.f3901k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3901k = a.f((int) (jCurrentAnimationTimeMillis - this.f3895e), 0, this.f3892b);
            this.f3900j = e(jCurrentAnimationTimeMillis);
            this.f3899i = jCurrentAnimationTimeMillis;
        }

        public void j(int i10) {
            this.f3892b = i10;
        }

        public void k(int i10) {
            this.f3891a = i10;
        }

        public void l(float f10, float f11) {
            this.f3893c = f10;
            this.f3894d = f11;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3895e = jCurrentAnimationTimeMillis;
            this.f3899i = -1L;
            this.f3896f = jCurrentAnimationTimeMillis;
            this.f3900j = 0.5f;
            this.f3897g = 0;
            this.f3898h = 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.D) {
                if (aVar.B) {
                    aVar.B = false;
                    aVar.f3880p.m();
                }
                C0057a c0057a = a.this.f3880p;
                if (c0057a.h() || !a.this.u()) {
                    a.this.D = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.C) {
                    aVar2.C = false;
                    aVar2.c();
                }
                c0057a.a();
                a.this.j(c0057a.b(), c0057a.c());
                u0.g0(a.this.f3882r, this);
            }
        }
    }

    public a(View view) {
        this.f3882r = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        o(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        p(f12, f12);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(G);
        r(500);
        q(500);
    }

    private float d(int i10, float f10, float f11, float f12) {
        float fH = h(this.f3884t[i10], f11, this.f3885u[i10], f10);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f13 = this.f3888x[i10];
        float f14 = this.f3889y[i10];
        float f15 = this.f3890z[i10];
        float f16 = f13 * f12;
        return fH > 0.0f ? e(fH * f16, f14, f15) : -e((-fH) * f16, f14, f15);
    }

    static float e(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    static int f(int i10, int i11, int i12) {
        if (i10 > i12) {
            return i12;
        }
        return i10 < i11 ? i11 : i10;
    }

    private float g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f3886v;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.D && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    private float h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float fE = e(f10 * f11, 0.0f, f12);
        float fG = g(f11 - f13, fE) - g(f13, fE);
        if (fG < 0.0f) {
            interpolation = -this.f3881q.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f3881q.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.B) {
            this.D = false;
        } else {
            this.f3880p.i();
        }
    }

    private void v() {
        int i10;
        if (this.f3883s == null) {
            this.f3883s = new b();
        }
        this.D = true;
        this.B = true;
        if (this.A || (i10 = this.f3887w) <= 0) {
            this.f3883s.run();
        } else {
            u0.h0(this.f3882r, this.f3883s, i10);
        }
        this.A = true;
    }

    public abstract boolean a(int i10);

    public abstract boolean b(int i10);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f3882r.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract void j(int i10, int i11);

    public a k(int i10) {
        this.f3887w = i10;
        return this;
    }

    public a l(int i10) {
        this.f3886v = i10;
        return this;
    }

    public a m(boolean z10) {
        if (this.E && !z10) {
            i();
        }
        this.E = z10;
        return this;
    }

    public a n(float f10, float f11) {
        float[] fArr = this.f3885u;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a o(float f10, float f11) {
        float[] fArr = this.f3890z;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.E) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.C = true;
            this.A = false;
        }
        if (actionMasked == 0 || actionMasked == 2) {
            this.f3880p.l(d(0, motionEvent.getX(), view.getWidth(), this.f3882r.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f3882r.getHeight()));
            if (!this.D && u()) {
                v();
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            i();
        }
        return this.F && this.D;
    }

    public a p(float f10, float f11) {
        float[] fArr = this.f3889y;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public a q(int i10) {
        this.f3880p.j(i10);
        return this;
    }

    public a r(int i10) {
        this.f3880p.k(i10);
        return this;
    }

    public a s(float f10, float f11) {
        float[] fArr = this.f3884t;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a t(float f10, float f11) {
        float[] fArr = this.f3888x;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    boolean u() {
        C0057a c0057a = this.f3880p;
        int iF = c0057a.f();
        int iD = c0057a.d();
        if (iF == 0 || !b(iF)) {
            return iD != 0 && a(iD);
        }
        return true;
    }
}
