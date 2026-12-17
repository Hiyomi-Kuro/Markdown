package f4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f10046a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d1 f10047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f10048b;

        a(d1 d1Var, View view) {
            this.f10047a = d1Var;
            this.f10048b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f10047a.a(this.f10048b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f10047a.b(this.f10048b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f10047a.c(this.f10048b);
        }
    }

    c1(View view) {
        this.f10046a = new WeakReference(view);
    }

    private void h(View view, d1 d1Var) {
        if (d1Var != null) {
            view.animate().setListener(new a(d1Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public c1 b(float f10) {
        View view = (View) this.f10046a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    public void c() {
        View view = (View) this.f10046a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = (View) this.f10046a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public c1 e(long j10) {
        View view = (View) this.f10046a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    public c1 f(Interpolator interpolator) {
        View view = (View) this.f10046a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public c1 g(d1 d1Var) {
        View view = (View) this.f10046a.get();
        if (view != null) {
            h(view, d1Var);
        }
        return this;
    }

    public c1 i(long j10) {
        View view = (View) this.f10046a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    public c1 j(final f1 f1Var) {
        final View view = (View) this.f10046a.get();
        if (view != null) {
            view.animate().setUpdateListener(f1Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: f4.b1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    f1Var.a(view);
                }
            } : null);
        }
        return this;
    }

    public void k() {
        View view = (View) this.f10046a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public c1 l(float f10) {
        View view = (View) this.f10046a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }
}
