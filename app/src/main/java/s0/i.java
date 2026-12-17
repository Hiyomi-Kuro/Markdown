package s0;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends View {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f17981u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f17982v = 8;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int[] f17983w = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int[] f17984x = new int[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private n f17985p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Boolean f17986q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Long f17987r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Runnable f17988s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private l9.a f17989t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public i(Context context) {
        super(context);
    }

    private final void c(boolean z10) {
        n nVar = new n(z10);
        setBackground(nVar);
        this.f17985p = nVar;
    }

    private final void setRippleState(boolean z10) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f17988s;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l10 = this.f17987r;
        long jLongValue = jCurrentAnimationTimeMillis - (l10 != null ? l10.longValue() : 0L);
        if (z10 || jLongValue >= 5) {
            int[] iArr = z10 ? f17983w : f17984x;
            n nVar = this.f17985p;
            if (nVar != null) {
                nVar.setState(iArr);
            }
        } else {
            Runnable runnable2 = new Runnable() { // from class: s0.h
                @Override // java.lang.Runnable
                public final void run() {
                    i.setRippleState$lambda$2(i.this);
                }
            };
            this.f17988s = runnable2;
            postDelayed(runnable2, 50L);
        }
        this.f17987r = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(i iVar) {
        n nVar = iVar.f17985p;
        if (nVar != null) {
            nVar.setState(f17984x);
        }
        iVar.f17988s = null;
    }

    public final void b(x.n.b bVar, boolean z10, long j10, int i10, long j11, float f10, l9.a aVar) {
        if (this.f17985p == null || !t.a(Boolean.valueOf(z10), this.f17986q)) {
            c(z10);
            this.f17986q = Boolean.valueOf(z10);
        }
        n nVar = this.f17985p;
        t.b(nVar);
        this.f17989t = aVar;
        f(j10, i10, j11, f10);
        if (z10) {
            nVar.setHotspot(q1.e.m(bVar.a()), q1.e.n(bVar.a()));
        } else {
            nVar.setHotspot(nVar.getBounds().centerX(), nVar.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void d() {
        this.f17989t = null;
        Runnable runnable = this.f17988s;
        if (runnable != null) {
            removeCallbacks(runnable);
            Runnable runnable2 = this.f17988s;
            t.b(runnable2);
            runnable2.run();
        } else {
            n nVar = this.f17985p;
            if (nVar != null) {
                nVar.setState(f17984x);
            }
        }
        n nVar2 = this.f17985p;
        if (nVar2 == null) {
            return;
        }
        nVar2.setVisible(false, false);
        unscheduleDrawable(nVar2);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            d();
        }
    }

    public final void e() {
        setRippleState(false);
    }

    public final void f(long j10, int i10, long j11, float f10) {
        n nVar = this.f17985p;
        if (nVar == null) {
            return;
        }
        nVar.c(i10);
        nVar.b(j11, f10);
        Rect rect = new Rect(0, 0, o9.a.b(q1.k.i(j10)), o9.a.b(q1.k.g(j10)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        nVar.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        l9.a aVar = this.f17989t;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void refreshDrawableState() {
    }
}
