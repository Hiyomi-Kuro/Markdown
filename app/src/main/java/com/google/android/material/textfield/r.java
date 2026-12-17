package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.e1;
import com.google.android.material.internal.CheckableImageButton;
import f4.u0;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class r extends LinearLayout {
    private PorterDuff.Mode A;
    private int B;
    private ImageView.ScaleType C;
    private View.OnLongClickListener D;
    private CharSequence E;
    private final TextView F;
    private boolean G;
    private EditText H;
    private final AccessibilityManager I;
    private g4.c.b J;
    private final TextWatcher K;
    private final TextInputLayout.g L;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final TextInputLayout f8385p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final FrameLayout f8386q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final CheckableImageButton f8387r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorStateList f8388s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private PorterDuff.Mode f8389t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View.OnLongClickListener f8390u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final CheckableImageButton f8391v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final d f8392w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f8393x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final LinkedHashSet f8394y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f8395z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends com.google.android.material.internal.j {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            r.this.m().a(editable);
        }

        @Override // com.google.android.material.internal.j, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            r.this.m().b(charSequence, i10, i11, i12);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements TextInputLayout.g {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout) {
            if (r.this.H == textInputLayout.getEditText()) {
                return;
            }
            if (r.this.H != null) {
                r.this.H.removeTextChangedListener(r.this.K);
                if (r.this.H.getOnFocusChangeListener() == r.this.m().e()) {
                    r.this.H.setOnFocusChangeListener(null);
                }
            }
            r.this.H = textInputLayout.getEditText();
            if (r.this.H != null) {
                r.this.H.addTextChangedListener(r.this.K);
            }
            r.this.m().n(r.this.H);
            r rVar = r.this;
            rVar.g0(rVar.m());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            r.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            r.this.L();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray f8399a = new SparseArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r f8400b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f8401c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f8402d;

        d(r rVar, e1 e1Var) {
            this.f8400b = rVar;
            this.f8401c = e1Var.n(p7.j.J5, 0);
            this.f8402d = e1Var.n(p7.j.f16376h6, 0);
        }

        private s b(int i10) {
            if (i10 == -1) {
                return new g(this.f8400b);
            }
            if (i10 == 0) {
                return new w(this.f8400b);
            }
            if (i10 == 1) {
                return new y(this.f8400b, this.f8402d);
            }
            if (i10 == 2) {
                return new f(this.f8400b);
            }
            if (i10 == 3) {
                return new p(this.f8400b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i10);
        }

        s c(int i10) {
            s sVar = (s) this.f8399a.get(i10);
            if (sVar != null) {
                return sVar;
            }
            s sVarB = b(i10);
            this.f8399a.append(i10, sVarB);
            return sVarB;
        }
    }

    r(TextInputLayout textInputLayout, e1 e1Var) {
        super(textInputLayout.getContext());
        this.f8393x = 0;
        this.f8394y = new LinkedHashSet();
        this.K = new a();
        b bVar = new b();
        this.L = bVar;
        this.I = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f8385p = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f8386q = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonI = i(this, layoutInflaterFrom, p7.e.I);
        this.f8387r = checkableImageButtonI;
        CheckableImageButton checkableImageButtonI2 = i(frameLayout, layoutInflaterFrom, p7.e.H);
        this.f8391v = checkableImageButtonI2;
        this.f8392w = new d(this, e1Var);
        androidx.appcompat.widget.f0 f0Var = new androidx.appcompat.widget.f0(getContext());
        this.F = f0Var;
        B(e1Var);
        A(e1Var);
        C(e1Var);
        frameLayout.addView(checkableImageButtonI2);
        addView(f0Var);
        addView(frameLayout);
        addView(checkableImageButtonI);
        textInputLayout.h(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void A(e1 e1Var) {
        if (!e1Var.s(p7.j.f16384i6)) {
            if (e1Var.s(p7.j.N5)) {
                this.f8395z = c8.c.b(getContext(), e1Var, p7.j.N5);
            }
            if (e1Var.s(p7.j.O5)) {
                this.A = com.google.android.material.internal.m.f(e1Var.k(p7.j.O5, -1), null);
            }
        }
        if (e1Var.s(p7.j.L5)) {
            T(e1Var.k(p7.j.L5, 0));
            if (e1Var.s(p7.j.I5)) {
                P(e1Var.p(p7.j.I5));
            }
            N(e1Var.a(p7.j.H5, true));
        } else if (e1Var.s(p7.j.f16384i6)) {
            if (e1Var.s(p7.j.f16392j6)) {
                this.f8395z = c8.c.b(getContext(), e1Var, p7.j.f16392j6);
            }
            if (e1Var.s(p7.j.f16400k6)) {
                this.A = com.google.android.material.internal.m.f(e1Var.k(p7.j.f16400k6, -1), null);
            }
            T(e1Var.a(p7.j.f16384i6, false) ? 1 : 0);
            P(e1Var.p(p7.j.f16368g6));
        }
        S(e1Var.f(p7.j.K5, getResources().getDimensionPixelSize(p7.c.N)));
        if (e1Var.s(p7.j.M5)) {
            W(t.b(e1Var.k(p7.j.M5, -1)));
        }
    }

    private void B(e1 e1Var) {
        if (e1Var.s(p7.j.T5)) {
            this.f8388s = c8.c.b(getContext(), e1Var, p7.j.T5);
        }
        if (e1Var.s(p7.j.U5)) {
            this.f8389t = com.google.android.material.internal.m.f(e1Var.k(p7.j.U5, -1), null);
        }
        if (e1Var.s(p7.j.S5)) {
            b0(e1Var.g(p7.j.S5));
        }
        this.f8387r.setContentDescription(getResources().getText(p7.h.f16280f));
        u0.y0(this.f8387r, 2);
        this.f8387r.setClickable(false);
        this.f8387r.setPressable(false);
        this.f8387r.setFocusable(false);
    }

    private void C(e1 e1Var) {
        this.F.setVisibility(8);
        this.F.setId(p7.e.O);
        this.F.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        u0.q0(this.F, 1);
        p0(e1Var.n(p7.j.f16520z6, 0));
        if (e1Var.s(p7.j.A6)) {
            q0(e1Var.c(p7.j.A6));
        }
        o0(e1Var.p(p7.j.f16512y6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        AccessibilityManager accessibilityManager;
        g4.c.b bVar = this.J;
        if (bVar == null || (accessibilityManager = this.I) == null) {
            return;
        }
        g4.c.c(accessibilityManager, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.J == null || this.I == null || !u0.S(this)) {
            return;
        }
        g4.c.a(this.I, this.J);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(s sVar) {
        if (this.H == null) {
            return;
        }
        if (sVar.e() != null) {
            this.H.setOnFocusChangeListener(sVar.e());
        }
        if (sVar.g() != null) {
            this.f8391v.setOnFocusChangeListener(sVar.g());
        }
    }

    private CheckableImageButton i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(p7.g.f16258b, viewGroup, false);
        checkableImageButton.setId(i10);
        t.e(checkableImageButton);
        if (c8.c.g(getContext())) {
            f4.v.d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    private void j(int i10) {
        Iterator it = this.f8394y.iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.g0.a(it.next());
            throw null;
        }
    }

    private void r0(s sVar) {
        sVar.s();
        this.J = sVar.h();
        g();
    }

    private void s0(s sVar) {
        L();
        this.J = null;
        sVar.u();
    }

    private int t(s sVar) {
        int i10 = this.f8392w.f8401c;
        return i10 == 0 ? sVar.d() : i10;
    }

    private void t0(boolean z10) {
        if (!z10 || n() == null) {
            t.a(this.f8385p, this.f8391v, this.f8395z, this.A);
            return;
        }
        Drawable drawableMutate = v3.a.r(n()).mutate();
        v3.a.n(drawableMutate, this.f8385p.getErrorCurrentTextColors());
        this.f8391v.setImageDrawable(drawableMutate);
    }

    private void u0() {
        this.f8386q.setVisibility((this.f8391v.getVisibility() != 0 || F()) ? 8 : 0);
        setVisibility((E() || F() || ((this.E == null || this.G) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    private void v0() {
        this.f8387r.setVisibility(s() != null && this.f8385p.M() && this.f8385p.Z() ? 0 : 8);
        u0();
        w0();
        if (z()) {
            return;
        }
        this.f8385p.k0();
    }

    private void x0() {
        int visibility = this.F.getVisibility();
        int i10 = (this.E == null || this.G) ? 8 : 0;
        if (visibility != i10) {
            m().q(i10 == 0);
        }
        u0();
        this.F.setVisibility(i10);
        this.f8385p.k0();
    }

    boolean D() {
        return z() && this.f8391v.isChecked();
    }

    boolean E() {
        return this.f8386q.getVisibility() == 0 && this.f8391v.getVisibility() == 0;
    }

    boolean F() {
        return this.f8387r.getVisibility() == 0;
    }

    void G(boolean z10) {
        this.G = z10;
        x0();
    }

    void H() {
        v0();
        J();
        I();
        if (m().t()) {
            t0(this.f8385p.Z());
        }
    }

    void I() {
        t.d(this.f8385p, this.f8391v, this.f8395z);
    }

    void J() {
        t.d(this.f8385p, this.f8387r, this.f8388s);
    }

    void K(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean zIsChecked;
        s sVarM = m();
        boolean z12 = true;
        if (!sVarM.l() || (zIsChecked = this.f8391v.isChecked()) == sVarM.m()) {
            z11 = false;
        } else {
            this.f8391v.setChecked(!zIsChecked);
            z11 = true;
        }
        if (!sVarM.j() || (zIsActivated = this.f8391v.isActivated()) == sVarM.k()) {
            z12 = z11;
        } else {
            M(!zIsActivated);
        }
        if (z10 || z12) {
            I();
        }
    }

    void M(boolean z10) {
        this.f8391v.setActivated(z10);
    }

    void N(boolean z10) {
        this.f8391v.setCheckable(z10);
    }

    void O(int i10) {
        P(i10 != 0 ? getResources().getText(i10) : null);
    }

    void P(CharSequence charSequence) {
        if (l() != charSequence) {
            this.f8391v.setContentDescription(charSequence);
        }
    }

    void Q(int i10) {
        R(i10 != 0 ? i.a.b(getContext(), i10) : null);
    }

    void R(Drawable drawable) {
        this.f8391v.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f8385p, this.f8391v, this.f8395z, this.A);
            I();
        }
    }

    void S(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != this.B) {
            this.B = i10;
            t.g(this.f8391v, i10);
            t.g(this.f8387r, i10);
        }
    }

    void T(int i10) {
        if (this.f8393x == i10) {
            return;
        }
        s0(m());
        int i11 = this.f8393x;
        this.f8393x = i10;
        j(i11);
        Z(i10 != 0);
        s sVarM = m();
        Q(t(sVarM));
        O(sVarM.c());
        N(sVarM.l());
        if (!sVarM.i(this.f8385p.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f8385p.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        r0(sVarM);
        U(sVarM.f());
        EditText editText = this.H;
        if (editText != null) {
            sVarM.n(editText);
            g0(sVarM);
        }
        t.a(this.f8385p, this.f8391v, this.f8395z, this.A);
        K(true);
    }

    void U(View.OnClickListener onClickListener) {
        t.h(this.f8391v, onClickListener, this.D);
    }

    void V(View.OnLongClickListener onLongClickListener) {
        this.D = onLongClickListener;
        t.i(this.f8391v, onLongClickListener);
    }

    void W(ImageView.ScaleType scaleType) {
        this.C = scaleType;
        t.j(this.f8391v, scaleType);
        t.j(this.f8387r, scaleType);
    }

    void X(ColorStateList colorStateList) {
        if (this.f8395z != colorStateList) {
            this.f8395z = colorStateList;
            t.a(this.f8385p, this.f8391v, colorStateList, this.A);
        }
    }

    void Y(PorterDuff.Mode mode) {
        if (this.A != mode) {
            this.A = mode;
            t.a(this.f8385p, this.f8391v, this.f8395z, mode);
        }
    }

    void Z(boolean z10) {
        if (E() != z10) {
            this.f8391v.setVisibility(z10 ? 0 : 8);
            u0();
            w0();
            this.f8385p.k0();
        }
    }

    void a0(int i10) {
        b0(i10 != 0 ? i.a.b(getContext(), i10) : null);
        J();
    }

    void b0(Drawable drawable) {
        this.f8387r.setImageDrawable(drawable);
        v0();
        t.a(this.f8385p, this.f8387r, this.f8388s, this.f8389t);
    }

    void c0(View.OnClickListener onClickListener) {
        t.h(this.f8387r, onClickListener, this.f8390u);
    }

    void d0(View.OnLongClickListener onLongClickListener) {
        this.f8390u = onLongClickListener;
        t.i(this.f8387r, onLongClickListener);
    }

    void e0(ColorStateList colorStateList) {
        if (this.f8388s != colorStateList) {
            this.f8388s = colorStateList;
            t.a(this.f8385p, this.f8387r, colorStateList, this.f8389t);
        }
    }

    void f0(PorterDuff.Mode mode) {
        if (this.f8389t != mode) {
            this.f8389t = mode;
            t.a(this.f8385p, this.f8387r, this.f8388s, mode);
        }
    }

    void h() {
        this.f8391v.performClick();
        this.f8391v.jumpDrawablesToCurrentState();
    }

    void h0(int i10) {
        i0(i10 != 0 ? getResources().getText(i10) : null);
    }

    void i0(CharSequence charSequence) {
        this.f8391v.setContentDescription(charSequence);
    }

    void j0(int i10) {
        k0(i10 != 0 ? i.a.b(getContext(), i10) : null);
    }

    CheckableImageButton k() {
        if (F()) {
            return this.f8387r;
        }
        if (z() && E()) {
            return this.f8391v;
        }
        return null;
    }

    void k0(Drawable drawable) {
        this.f8391v.setImageDrawable(drawable);
    }

    CharSequence l() {
        return this.f8391v.getContentDescription();
    }

    void l0(boolean z10) {
        if (z10 && this.f8393x != 1) {
            T(1);
        } else {
            if (z10) {
                return;
            }
            T(0);
        }
    }

    s m() {
        return this.f8392w.c(this.f8393x);
    }

    void m0(ColorStateList colorStateList) {
        this.f8395z = colorStateList;
        t.a(this.f8385p, this.f8391v, colorStateList, this.A);
    }

    Drawable n() {
        return this.f8391v.getDrawable();
    }

    void n0(PorterDuff.Mode mode) {
        this.A = mode;
        t.a(this.f8385p, this.f8391v, this.f8395z, mode);
    }

    int o() {
        return this.B;
    }

    void o0(CharSequence charSequence) {
        this.E = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.F.setText(charSequence);
        x0();
    }

    int p() {
        return this.f8393x;
    }

    void p0(int i10) {
        androidx.core.widget.j.n(this.F, i10);
    }

    ImageView.ScaleType q() {
        return this.C;
    }

    void q0(ColorStateList colorStateList) {
        this.F.setTextColor(colorStateList);
    }

    CheckableImageButton r() {
        return this.f8391v;
    }

    Drawable s() {
        return this.f8387r.getDrawable();
    }

    CharSequence u() {
        return this.f8391v.getContentDescription();
    }

    Drawable v() {
        return this.f8391v.getDrawable();
    }

    CharSequence w() {
        return this.E;
    }

    void w0() {
        if (this.f8385p.f8322s == null) {
            return;
        }
        u0.D0(this.F, getContext().getResources().getDimensionPixelSize(p7.c.f16217x), this.f8385p.f8322s.getPaddingTop(), (E() || F()) ? 0 : u0.H(this.f8385p.f8322s), this.f8385p.f8322s.getPaddingBottom());
    }

    ColorStateList x() {
        return this.F.getTextColors();
    }

    TextView y() {
        return this.F;
    }

    boolean z() {
        return this.f8393x != 0;
    }
}
