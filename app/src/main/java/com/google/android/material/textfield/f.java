package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class f extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f8350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f8351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TimeInterpolator f8352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TimeInterpolator f8353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EditText f8354i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnClickListener f8355j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnFocusChangeListener f8356k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AnimatorSet f8357l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ValueAnimator f8358m;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f.this.f8404b.Z(true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f.this.f8404b.Z(false);
        }
    }

    f(r rVar) {
        super(rVar);
        this.f8355j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.v(f.this, view);
            }
        };
        this.f8356k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                f fVar = f.this;
                fVar.A(fVar.E());
            }
        };
        this.f8350e = a8.a.f(rVar.getContext(), p7.a.f16187z, 100);
        this.f8351f = a8.a.f(rVar.getContext(), p7.a.f16187z, 150);
        this.f8352g = a8.a.g(rVar.getContext(), p7.a.D, q7.a.f16848a);
        this.f8353h = a8.a.g(rVar.getContext(), p7.a.C, q7.a.f16851d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(boolean z10) {
        boolean z11 = this.f8404b.E() == z10;
        if (z10 && !this.f8357l.isRunning()) {
            this.f8358m.cancel();
            this.f8357l.start();
            if (z11) {
                this.f8357l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f8357l.cancel();
        this.f8358m.start();
        if (z11) {
            this.f8358m.end();
        }
    }

    private ValueAnimator B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f8352g);
        valueAnimatorOfFloat.setDuration(this.f8350e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.x(f.this, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private ValueAnimator C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f8353h);
        valueAnimatorOfFloat.setDuration(this.f8351f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.y(f.this, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void D() {
        ValueAnimator valueAnimatorC = C();
        ValueAnimator valueAnimatorB = B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f8357l = animatorSet;
        animatorSet.playTogether(valueAnimatorC, valueAnimatorB);
        this.f8357l.addListener(new a());
        ValueAnimator valueAnimatorB2 = B(1.0f, 0.0f);
        this.f8358m = valueAnimatorB2;
        valueAnimatorB2.addListener(new b());
    }

    private boolean E() {
        EditText editText = this.f8354i;
        if (editText != null) {
            return (editText.hasFocus() || this.f8406d.hasFocus()) && this.f8354i.getText().length() > 0;
        }
        return false;
    }

    public static /* synthetic */ void v(f fVar, View view) {
        EditText editText = fVar.f8354i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        fVar.r();
    }

    public static /* synthetic */ void x(f fVar, ValueAnimator valueAnimator) {
        fVar.getClass();
        fVar.f8406d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(f fVar, ValueAnimator valueAnimator) {
        fVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        fVar.f8406d.setScaleX(fFloatValue);
        fVar.f8406d.setScaleY(fFloatValue);
    }

    @Override // com.google.android.material.textfield.s
    void a(Editable editable) {
        if (this.f8404b.w() != null) {
            return;
        }
        A(E());
    }

    @Override // com.google.android.material.textfield.s
    int c() {
        return p7.h.f16279e;
    }

    @Override // com.google.android.material.textfield.s
    int d() {
        return p7.d.f16228i;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener e() {
        return this.f8356k;
    }

    @Override // com.google.android.material.textfield.s
    View.OnClickListener f() {
        return this.f8355j;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener g() {
        return this.f8356k;
    }

    @Override // com.google.android.material.textfield.s
    public void n(EditText editText) {
        this.f8354i = editText;
        this.f8403a.setEndIconVisible(E());
    }

    @Override // com.google.android.material.textfield.s
    void q(boolean z10) {
        if (this.f8404b.w() == null) {
            return;
        }
        A(z10);
    }

    @Override // com.google.android.material.textfield.s
    void s() {
        D();
    }

    @Override // com.google.android.material.textfield.s
    void u() {
        EditText editText = this.f8354i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.A(true);
                }
            });
        }
    }
}
