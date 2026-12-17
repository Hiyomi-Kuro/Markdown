package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import f4.u0;
import g4.k0;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class p extends s {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final boolean f8369s = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f8370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f8371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TimeInterpolator f8372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AutoCompleteTextView f8373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View.OnClickListener f8374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnFocusChangeListener f8375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g4.c.b f8376k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f8377l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f8378m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f8379n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f8380o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AccessibilityManager f8381p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ValueAnimator f8382q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueAnimator f8383r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p.this.r();
            p.this.f8383r.start();
        }
    }

    p(r rVar) {
        super(rVar);
        this.f8374i = new View.OnClickListener() { // from class: com.google.android.material.textfield.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p.this.J();
            }
        };
        this.f8375j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                p.y(p.this, view, z10);
            }
        };
        this.f8376k = new g4.c.b() { // from class: com.google.android.material.textfield.n
            @Override // g4.c.b
            public final void onTouchExplorationStateChanged(boolean z10) {
                p.w(p.this, z10);
            }
        };
        this.f8380o = LongCompanionObject.MAX_VALUE;
        this.f8371f = a8.a.f(rVar.getContext(), p7.a.f16187z, 67);
        this.f8370e = a8.a.f(rVar.getContext(), p7.a.f16187z, 50);
        this.f8372g = a8.a.g(rVar.getContext(), p7.a.D, q7.a.f16848a);
    }

    public static /* synthetic */ void A(p pVar) {
        pVar.K();
        pVar.H(false);
    }

    private static AutoCompleteTextView D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator E(int i10, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f8372g);
        valueAnimatorOfFloat.setDuration(i10);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                p.x(p.this, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void F() {
        this.f8383r = E(this.f8371f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorE = E(this.f8370e, 1.0f, 0.0f);
        this.f8382q = valueAnimatorE;
        valueAnimatorE.addListener(new a());
    }

    private boolean G() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f8380o;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    private void H(boolean z10) {
        if (this.f8379n != z10) {
            this.f8379n = z10;
            this.f8383r.cancel();
            this.f8382q.start();
        }
    }

    private void I() {
        this.f8373h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return p.z(p.this, view, motionEvent);
            }
        });
        if (f8369s) {
            this.f8373h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.k
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    p.A(p.this);
                }
            });
        }
        this.f8373h.setThreshold(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (this.f8373h == null) {
            return;
        }
        if (G()) {
            this.f8378m = false;
        }
        if (this.f8378m) {
            this.f8378m = false;
            return;
        }
        if (f8369s) {
            H(!this.f8379n);
        } else {
            this.f8379n = !this.f8379n;
            r();
        }
        if (!this.f8379n) {
            this.f8373h.dismissDropDown();
        } else {
            this.f8373h.requestFocus();
            this.f8373h.showDropDown();
        }
    }

    private void K() {
        this.f8378m = true;
        this.f8380o = System.currentTimeMillis();
    }

    public static /* synthetic */ void v(p pVar) {
        boolean zIsPopupShowing = pVar.f8373h.isPopupShowing();
        pVar.H(zIsPopupShowing);
        pVar.f8378m = zIsPopupShowing;
    }

    public static /* synthetic */ void w(p pVar, boolean z10) {
        AutoCompleteTextView autoCompleteTextView = pVar.f8373h;
        if (autoCompleteTextView == null || q.a(autoCompleteTextView)) {
            return;
        }
        u0.y0(pVar.f8406d, z10 ? 2 : 1);
    }

    public static /* synthetic */ void x(p pVar, ValueAnimator valueAnimator) {
        pVar.getClass();
        pVar.f8406d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(p pVar, View view, boolean z10) {
        pVar.f8377l = z10;
        pVar.r();
        if (z10) {
            return;
        }
        pVar.H(false);
        pVar.f8378m = false;
    }

    public static /* synthetic */ boolean z(p pVar, View view, MotionEvent motionEvent) {
        pVar.getClass();
        if (motionEvent.getAction() == 1) {
            if (pVar.G()) {
                pVar.f8378m = false;
            }
            pVar.J();
            pVar.K();
        }
        return false;
    }

    @Override // com.google.android.material.textfield.s
    public void a(Editable editable) {
        if (this.f8381p.isTouchExplorationEnabled() && q.a(this.f8373h) && !this.f8406d.hasFocus()) {
            this.f8373h.dismissDropDown();
        }
        this.f8373h.post(new Runnable() { // from class: com.google.android.material.textfield.o
            @Override // java.lang.Runnable
            public final void run() {
                p.v(p.this);
            }
        });
    }

    @Override // com.google.android.material.textfield.s
    int c() {
        return p7.h.f16281g;
    }

    @Override // com.google.android.material.textfield.s
    int d() {
        return f8369s ? p7.d.f16226g : p7.d.f16227h;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener e() {
        return this.f8375j;
    }

    @Override // com.google.android.material.textfield.s
    View.OnClickListener f() {
        return this.f8374i;
    }

    @Override // com.google.android.material.textfield.s
    public g4.c.b h() {
        return this.f8376k;
    }

    @Override // com.google.android.material.textfield.s
    boolean i(int i10) {
        return i10 != 0;
    }

    @Override // com.google.android.material.textfield.s
    boolean j() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    boolean k() {
        return this.f8377l;
    }

    @Override // com.google.android.material.textfield.s
    boolean l() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    boolean m() {
        return this.f8379n;
    }

    @Override // com.google.android.material.textfield.s
    public void n(EditText editText) {
        this.f8373h = D(editText);
        I();
        this.f8403a.setErrorIconDrawable((Drawable) null);
        if (!q.a(editText) && this.f8381p.isTouchExplorationEnabled()) {
            u0.y0(this.f8406d, 2);
        }
        this.f8403a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.s
    public void o(View view, k0 k0Var) {
        if (!q.a(this.f8373h)) {
            k0Var.m0(Spinner.class.getName());
        }
        if (k0Var.V()) {
            k0Var.z0(null);
        }
    }

    @Override // com.google.android.material.textfield.s
    public void p(View view, AccessibilityEvent accessibilityEvent) {
        if (!this.f8381p.isEnabled() || q.a(this.f8373h)) {
            return;
        }
        boolean z10 = accessibilityEvent.getEventType() == 32768 && this.f8379n && !this.f8373h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            J();
            K();
        }
    }

    @Override // com.google.android.material.textfield.s
    void s() {
        F();
        this.f8381p = (AccessibilityManager) this.f8405c.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.s
    boolean t() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    void u() {
        AutoCompleteTextView autoCompleteTextView = this.f8373h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f8369s) {
                this.f8373h.setOnDismissListener(null);
            }
        }
    }
}
