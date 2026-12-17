package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import f4.u0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class u {
    private ColorStateList A;
    private Typeface B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TimeInterpolator f8410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f8411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TimeInterpolator f8412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f8413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TextInputLayout f8414h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f8415i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8416j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f8417k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Animator f8418l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f8419m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f8420n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f8421o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f8422p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f8423q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f8424r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f8425s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8426t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8427u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ColorStateList f8428v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CharSequence f8429w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f8430x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f8431y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f8432z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f8433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f8434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f8435c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f8436d;

        a(int i10, TextView textView, int i11, TextView textView2) {
            this.f8433a = i10;
            this.f8434b = textView;
            this.f8435c = i11;
            this.f8436d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.this.f8420n = this.f8433a;
            u.this.f8418l = null;
            TextView textView = this.f8434b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f8435c == 1 && u.this.f8424r != null) {
                    u.this.f8424r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f8436d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f8436d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f8436d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f8436d.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = u.this.f8414h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public u(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f8413g = context;
        this.f8414h = textInputLayout;
        this.f8419m = context.getResources().getDimensionPixelSize(p7.c.f16198e);
        this.f8407a = a8.a.f(context, p7.a.A, 217);
        this.f8408b = a8.a.f(context, p7.a.f16185x, 167);
        this.f8409c = a8.a.f(context, p7.a.A, 167);
        this.f8410d = a8.a.g(context, p7.a.B, q7.a.f16851d);
        int i10 = p7.a.B;
        TimeInterpolator timeInterpolator = q7.a.f16848a;
        this.f8411e = a8.a.g(context, i10, timeInterpolator);
        this.f8412f = a8.a.g(context, p7.a.D, timeInterpolator);
    }

    private void D(int i10, int i11) {
        TextView textViewM;
        TextView textViewM2;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (textViewM2 = m(i11)) != null) {
            textViewM2.setVisibility(0);
            textViewM2.setAlpha(1.0f);
        }
        if (i10 != 0 && (textViewM = m(i10)) != null) {
            textViewM.setVisibility(4);
            if (i10 == 1) {
                textViewM.setText((CharSequence) null);
            }
        }
        this.f8420n = i11;
    }

    private void M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void O(ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean P(TextView textView, CharSequence charSequence) {
        if (u0.T(this.f8414h) && this.f8414h.isEnabled()) {
            return (this.f8421o == this.f8420n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    private void S(int i10, int i11, boolean z10) {
        u uVar;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f8418l = animatorSet;
            ArrayList arrayList = new ArrayList();
            uVar = this;
            uVar.i(arrayList, this.f8430x, this.f8431y, 2, i10, i11);
            uVar.i(arrayList, uVar.f8423q, uVar.f8424r, 1, i10, i11);
            q7.b.a(animatorSet, arrayList);
            animatorSet.addListener(uVar.new a(i11, m(i10), i10, m(i11)));
            animatorSet.start();
        } else {
            uVar = this;
            D(i10, i11);
        }
        uVar.f8414h.l0();
        uVar.f8414h.p0(z10);
        uVar.f8414h.v0();
    }

    private boolean g() {
        return (this.f8415i == null || this.f8414h.getEditText() == null) ? false : true;
    }

    private void i(List list, boolean z10, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator objectAnimatorJ = j(textView, i12 == i10);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorJ.setStartDelay(this.f8409c);
            }
            list.add(objectAnimatorJ);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorK = k(textView);
            objectAnimatorK.setStartDelay(this.f8409c);
            list.add(objectAnimatorK);
        }
    }

    private ObjectAnimator j(TextView textView, boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, z10 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z10 ? this.f8408b : this.f8409c);
        objectAnimatorOfFloat.setInterpolator(z10 ? this.f8411e : this.f8412f);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, -this.f8419m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f8407a);
        objectAnimatorOfFloat.setInterpolator(this.f8410d);
        return objectAnimatorOfFloat;
    }

    private TextView m(int i10) {
        if (i10 == 1) {
            return this.f8424r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f8431y;
    }

    private int v(boolean z10, int i10, int i11) {
        return z10 ? this.f8413g.getResources().getDimensionPixelSize(i10) : i11;
    }

    private boolean y(int i10) {
        return (i10 != 1 || this.f8424r == null || TextUtils.isEmpty(this.f8422p)) ? false : true;
    }

    boolean A() {
        return this.f8423q;
    }

    boolean B() {
        return this.f8430x;
    }

    void C(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.f8415i == null) {
            return;
        }
        if (!z(i10) || (frameLayout = this.f8417k) == null) {
            this.f8415i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i11 = this.f8416j - 1;
        this.f8416j = i11;
        O(this.f8415i, i11);
    }

    void E(int i10) {
        this.f8426t = i10;
        TextView textView = this.f8424r;
        if (textView != null) {
            u0.q0(textView, i10);
        }
    }

    void F(CharSequence charSequence) {
        this.f8425s = charSequence;
        TextView textView = this.f8424r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    void G(boolean z10) {
        if (this.f8423q == z10) {
            return;
        }
        h();
        if (z10) {
            androidx.appcompat.widget.f0 f0Var = new androidx.appcompat.widget.f0(this.f8413g);
            this.f8424r = f0Var;
            f0Var.setId(p7.e.K);
            this.f8424r.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f8424r.setTypeface(typeface);
            }
            H(this.f8427u);
            I(this.f8428v);
            F(this.f8425s);
            E(this.f8426t);
            this.f8424r.setVisibility(4);
            e(this.f8424r, 0);
        } else {
            w();
            C(this.f8424r, 0);
            this.f8424r = null;
            this.f8414h.l0();
            this.f8414h.v0();
        }
        this.f8423q = z10;
    }

    void H(int i10) {
        this.f8427u = i10;
        TextView textView = this.f8424r;
        if (textView != null) {
            this.f8414h.Y(textView, i10);
        }
    }

    void I(ColorStateList colorStateList) {
        this.f8428v = colorStateList;
        TextView textView = this.f8424r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void J(int i10) {
        this.f8432z = i10;
        TextView textView = this.f8431y;
        if (textView != null) {
            androidx.core.widget.j.n(textView, i10);
        }
    }

    void K(boolean z10) {
        if (this.f8430x == z10) {
            return;
        }
        h();
        if (z10) {
            androidx.appcompat.widget.f0 f0Var = new androidx.appcompat.widget.f0(this.f8413g);
            this.f8431y = f0Var;
            f0Var.setId(p7.e.L);
            this.f8431y.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f8431y.setTypeface(typeface);
            }
            this.f8431y.setVisibility(4);
            u0.q0(this.f8431y, 1);
            J(this.f8432z);
            L(this.A);
            e(this.f8431y, 1);
            this.f8431y.setAccessibilityDelegate(new b());
        } else {
            x();
            C(this.f8431y, 1);
            this.f8431y = null;
            this.f8414h.l0();
            this.f8414h.v0();
        }
        this.f8430x = z10;
    }

    void L(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f8431y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void N(Typeface typeface) {
        if (typeface != this.B) {
            this.B = typeface;
            M(this.f8424r, typeface);
            M(this.f8431y, typeface);
        }
    }

    void Q(CharSequence charSequence) {
        h();
        this.f8422p = charSequence;
        this.f8424r.setText(charSequence);
        int i10 = this.f8420n;
        if (i10 != 1) {
            this.f8421o = 1;
        }
        S(i10, this.f8421o, P(this.f8424r, charSequence));
    }

    void R(CharSequence charSequence) {
        h();
        this.f8429w = charSequence;
        this.f8431y.setText(charSequence);
        int i10 = this.f8420n;
        if (i10 != 2) {
            this.f8421o = 2;
        }
        S(i10, this.f8421o, P(this.f8431y, charSequence));
    }

    void e(TextView textView, int i10) {
        if (this.f8415i == null && this.f8417k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f8413g);
            this.f8415i = linearLayout;
            linearLayout.setOrientation(0);
            this.f8414h.addView(this.f8415i, -1, -2);
            this.f8417k = new FrameLayout(this.f8413g);
            this.f8415i.addView(this.f8417k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f8414h.getEditText() != null) {
                f();
            }
        }
        if (z(i10)) {
            this.f8417k.setVisibility(0);
            this.f8417k.addView(textView);
        } else {
            this.f8415i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f8415i.setVisibility(0);
        this.f8416j++;
    }

    void f() {
        if (g()) {
            EditText editText = this.f8414h.getEditText();
            boolean zG = c8.c.g(this.f8413g);
            u0.D0(this.f8415i, v(zG, p7.c.f16215v, u0.I(editText)), v(zG, p7.c.f16216w, this.f8413g.getResources().getDimensionPixelSize(p7.c.f16214u)), v(zG, p7.c.f16215v, u0.H(editText)), 0);
        }
    }

    void h() {
        Animator animator = this.f8418l;
        if (animator != null) {
            animator.cancel();
        }
    }

    boolean l() {
        return y(this.f8421o);
    }

    int n() {
        return this.f8426t;
    }

    CharSequence o() {
        return this.f8425s;
    }

    CharSequence p() {
        return this.f8422p;
    }

    int q() {
        TextView textView = this.f8424r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    ColorStateList r() {
        TextView textView = this.f8424r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    CharSequence s() {
        return this.f8429w;
    }

    View t() {
        return this.f8431y;
    }

    int u() {
        TextView textView = this.f8431y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    void w() {
        this.f8422p = null;
        h();
        if (this.f8420n == 1) {
            if (!this.f8430x || TextUtils.isEmpty(this.f8429w)) {
                this.f8421o = 0;
            } else {
                this.f8421o = 2;
            }
        }
        S(this.f8420n, this.f8421o, P(this.f8424r, ""));
    }

    void x() {
        h();
        int i10 = this.f8420n;
        if (i10 == 2) {
            this.f8421o = 0;
        }
        S(i10, this.f8421o, P(this.f8431y, ""));
    }

    boolean z(int i10) {
        return i10 == 0 || i10 == 1;
    }
}
