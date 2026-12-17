package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.e1;
import androidx.appcompat.widget.n0;
import com.google.android.material.internal.CheckableImageButton;
import f4.u0;
import g4.k0;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    private static final int N0 = p7.i.f16302e;
    private static final int[][] O0 = {new int[]{android.R.attr.state_pressed}, new int[0]};
    private int A;
    private ColorStateList A0;
    private boolean B;
    private int B0;
    private f C;
    private int C0;
    private TextView D;
    private int D0;
    private int E;
    private int E0;
    private int F;
    private int F0;
    private CharSequence G;
    private boolean G0;
    private boolean H;
    final com.google.android.material.internal.a H0;
    private TextView I;
    private boolean I0;
    private ColorStateList J;
    private boolean J0;
    private int K;
    private ValueAnimator K0;
    private g6.d L;
    private boolean L0;
    private g6.d M;
    private boolean M0;
    private ColorStateList N;
    private ColorStateList O;
    private boolean P;
    private CharSequence Q;
    private boolean R;
    private f8.g S;
    private f8.g T;
    private StateListDrawable U;
    private boolean V;
    private f8.g W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private f8.g f8301a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private f8.k f8302b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f8303c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final int f8304d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f8305e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f8306f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f8307g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f8308h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f8309i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f8310j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f8311k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final Rect f8312l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final Rect f8313m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final RectF f8314n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private Typeface f8315o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final FrameLayout f8316p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Drawable f8317p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final z f8318q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f8319q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final r f8320r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final LinkedHashSet f8321r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    EditText f8322s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Drawable f8323s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f8324t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f8325t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8326u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Drawable f8327u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f8328v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private ColorStateList f8329v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f8330w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private ColorStateList f8331w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f8332x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f8333x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final u f8334y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f8335y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f8336z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f8337z0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.p0(!textInputLayout.M0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f8336z) {
                textInputLayout2.g0(editable);
            }
            if (TextInputLayout.this.H) {
                TextInputLayout.this.t0(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f8320r.h();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f8322s.requestLayout();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.H0.c0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class e extends f4.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TextInputLayout f8342d;

        public e(TextInputLayout textInputLayout) {
            this.f8342d = textInputLayout;
        }

        @Override // f4.a
        public void g(View view, k0 k0Var) {
            super.g(view, k0Var);
            EditText editText = this.f8342d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f8342d.getHint();
            CharSequence error = this.f8342d.getError();
            CharSequence placeholderText = this.f8342d.getPlaceholderText();
            int counterMaxLength = this.f8342d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f8342d.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zO = this.f8342d.O();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z10 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.f8342d.f8318q.z(k0Var);
            if (!zIsEmpty) {
                k0Var.S0(text);
            } else if (!TextUtils.isEmpty(string)) {
                k0Var.S0(string);
                if (!zO && placeholderText != null) {
                    k0Var.S0(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                k0Var.S0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    k0Var.z0(string);
                } else {
                    if (!zIsEmpty) {
                        string = ((Object) text) + ", " + string;
                    }
                    k0Var.S0(string);
                }
                k0Var.P0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            k0Var.D0(counterMaxLength);
            if (z10) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                k0Var.v0(error);
            }
            View viewT = this.f8342d.f8334y.t();
            if (viewT != null) {
                k0Var.B0(viewT);
            }
            this.f8342d.f8320r.m().o(view, k0Var);
        }

        @Override // f4.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            this.f8342d.f8320r.m().p(view, accessibilityEvent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface f {
        int a(Editable editable);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface g {
        void a(TextInputLayout textInputLayout);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class h extends m4.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        CharSequence f8343r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f8344s;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i10) {
                return new h[i10];
            }
        }

        h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f8343r) + "}";
        }

        @Override // m4.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f8343r, parcel, i10);
            parcel.writeInt(this.f8344s ? 1 : 0);
        }

        h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8343r = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f8344s = parcel.readInt() == 1;
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p7.a.K);
    }

    private boolean A() {
        return this.P && !TextUtils.isEmpty(this.Q) && (this.S instanceof com.google.android.material.textfield.h);
    }

    private void B() {
        Iterator it = this.f8321r0.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(this);
        }
    }

    private void C(Canvas canvas) {
        f8.g gVar;
        if (this.f8301a0 == null || (gVar = this.W) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.f8322s.isFocused()) {
            Rect bounds = this.f8301a0.getBounds();
            Rect bounds2 = this.W.getBounds();
            float fX = this.H0.x();
            int iCenterX = bounds2.centerX();
            bounds.left = q7.a.c(iCenterX, bounds2.left, fX);
            bounds.right = q7.a.c(iCenterX, bounds2.right, fX);
            this.f8301a0.draw(canvas);
        }
    }

    private void D(Canvas canvas) {
        if (this.P) {
            this.H0.l(canvas);
        }
    }

    private void E(boolean z10) {
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.K0.cancel();
        }
        if (z10 && this.J0) {
            k(0.0f);
        } else {
            this.H0.c0(0.0f);
        }
        if (A() && ((com.google.android.material.textfield.h) this.S).f0()) {
            x();
        }
        this.G0 = true;
        K();
        this.f8318q.k(true);
        this.f8320r.G(true);
    }

    private f8.g F(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(p7.c.O);
        float f10 = z10 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f8322s;
        float popupElevation = editText instanceof v ? ((v) editText).getPopupElevation() : getResources().getDimensionPixelOffset(p7.c.f16203j);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(p7.c.M);
        f8.k kVarM = f8.k.a().A(f10).E(f10).s(dimensionPixelOffset).w(dimensionPixelOffset).m();
        f8.g gVarM = f8.g.m(getContext(), popupElevation);
        gVarM.setShapeAppearanceModel(kVarM);
        gVarM.T(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return gVarM;
    }

    private static Drawable G(f8.g gVar, int i10, int i11, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{u7.a.j(i11, i10, 0.1f), i10}), gVar, gVar);
    }

    private int H(int i10, boolean z10) {
        int compoundPaddingLeft = i10 + this.f8322s.getCompoundPaddingLeft();
        return (getPrefixText() == null || z10) ? compoundPaddingLeft : (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth()) + getPrefixTextView().getPaddingLeft();
    }

    private int I(int i10, boolean z10) {
        int compoundPaddingRight = i10 - this.f8322s.getCompoundPaddingRight();
        return (getPrefixText() == null || !z10) ? compoundPaddingRight : compoundPaddingRight + (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight());
    }

    private static Drawable J(Context context, f8.g gVar, int i10, int[][] iArr) {
        int iC = u7.a.c(context, p7.a.f16172k, "TextInputLayout");
        f8.g gVar2 = new f8.g(gVar.z());
        int iJ = u7.a.j(i10, iC, 0.1f);
        gVar2.R(new ColorStateList(iArr, new int[]{iJ, 0}));
        gVar2.setTint(iC);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iJ, iC});
        f8.g gVar3 = new f8.g(gVar.z());
        gVar3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar2, gVar3), gVar});
    }

    private void K() {
        TextView textView = this.I;
        if (textView == null || !this.H) {
            return;
        }
        textView.setText((CharSequence) null);
        g6.n.a(this.f8316p, this.M);
        this.I.setVisibility(4);
    }

    private boolean Q() {
        return this.f8305e0 == 1 && this.f8322s.getMinLines() <= 1;
    }

    private void R() {
        o();
        m0();
        v0();
        d0();
        j();
        if (this.f8305e0 != 0) {
            o0();
        }
        X();
    }

    private void S() {
        if (A()) {
            RectF rectF = this.f8314n0;
            this.H0.o(rectF, this.f8322s.getWidth(), this.f8322s.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            n(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f8307g0);
            ((com.google.android.material.textfield.h) this.S).i0(rectF);
        }
    }

    private void T() {
        if (!A() || this.G0) {
            return;
        }
        x();
        S();
    }

    private static void U(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                U((ViewGroup) childAt, z10);
            }
        }
    }

    private void W() {
        TextView textView = this.I;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void X() {
        EditText editText = this.f8322s;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i10 = this.f8305e0;
                if (i10 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i10 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public static /* synthetic */ int a(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private boolean a0() {
        return (this.f8320r.F() || ((this.f8320r.z() && L()) || this.f8320r.w() != null)) && this.f8320r.getMeasuredWidth() > 0;
    }

    private boolean b0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f8318q.getMeasuredWidth() > 0;
    }

    private void c0() {
        if (this.I == null || !this.H || TextUtils.isEmpty(this.G)) {
            return;
        }
        this.I.setText(this.G);
        g6.n.a(this.f8316p, this.L);
        this.I.setVisibility(0);
        this.I.bringToFront();
        announceForAccessibility(this.G);
    }

    private void d0() {
        if (this.f8305e0 == 1) {
            if (c8.c.h(getContext())) {
                this.f8306f0 = getResources().getDimensionPixelSize(p7.c.f16213t);
            } else if (c8.c.g(getContext())) {
                this.f8306f0 = getResources().getDimensionPixelSize(p7.c.f16212s);
            }
        }
    }

    private void e0(Rect rect) {
        f8.g gVar = this.W;
        if (gVar != null) {
            int i10 = rect.bottom;
            gVar.setBounds(rect.left, i10 - this.f8308h0, rect.right, i10);
        }
        f8.g gVar2 = this.f8301a0;
        if (gVar2 != null) {
            int i11 = rect.bottom;
            gVar2.setBounds(rect.left, i11 - this.f8309i0, rect.right, i11);
        }
    }

    private void f0() {
        if (this.D != null) {
            EditText editText = this.f8322s;
            g0(editText == null ? null : editText.getText());
        }
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f8322s;
        if (!(editText instanceof AutoCompleteTextView) || q.a(editText)) {
            return this.S;
        }
        int iD = u7.a.d(this.f8322s, p7.a.f16167f);
        int i10 = this.f8305e0;
        if (i10 == 2) {
            return J(getContext(), this.S, iD, O0);
        }
        if (i10 == 1) {
            return G(this.S, this.f8311k0, iD, O0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.U == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.U = stateListDrawable;
            stateListDrawable.addState(new int[]{android.R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.U.addState(new int[0], F(false));
        }
        return this.U;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.T == null) {
            this.T = F(true);
        }
        return this.T;
    }

    private static void h0(Context context, TextView textView, int i10, int i11, boolean z10) {
        textView.setContentDescription(context.getString(z10 ? p7.h.f16277c : p7.h.f16276b, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    private void i() {
        TextView textView = this.I;
        if (textView != null) {
            this.f8316p.addView(textView);
            this.I.setVisibility(0);
        }
    }

    private void i0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.D;
        if (textView != null) {
            Y(textView, this.B ? this.E : this.F);
            if (!this.B && (colorStateList2 = this.N) != null) {
                this.D.setTextColor(colorStateList2);
            }
            if (!this.B || (colorStateList = this.O) == null) {
                return;
            }
            this.D.setTextColor(colorStateList);
        }
    }

    private void j() {
        if (this.f8322s == null || this.f8305e0 != 1) {
            return;
        }
        if (c8.c.h(getContext())) {
            EditText editText = this.f8322s;
            u0.D0(editText, u0.I(editText), getResources().getDimensionPixelSize(p7.c.f16211r), u0.H(this.f8322s), getResources().getDimensionPixelSize(p7.c.f16210q));
        } else if (c8.c.g(getContext())) {
            EditText editText2 = this.f8322s;
            u0.D0(editText2, u0.I(editText2), getResources().getDimensionPixelSize(p7.c.f16209p), u0.H(this.f8322s), getResources().getDimensionPixelSize(p7.c.f16208o));
        }
    }

    private void j0(boolean z10) {
        ColorStateList colorStateListG = u7.a.g(getContext(), p7.a.f16166e);
        EditText editText = this.f8322s;
        if (editText == null || editText.getTextCursorDrawable() == null || colorStateListG == null) {
            return;
        }
        Drawable textCursorDrawable = this.f8322s.getTextCursorDrawable();
        if (z10) {
            ColorStateList colorStateListValueOf = this.A0;
            if (colorStateListValueOf == null) {
                colorStateListValueOf = ColorStateList.valueOf(this.f8310j0);
            }
            colorStateListG = colorStateListValueOf;
        }
        v3.a.o(textCursorDrawable, colorStateListG);
    }

    private void l() {
        f8.g gVar = this.S;
        if (gVar == null) {
            return;
        }
        f8.k kVarZ = gVar.z();
        f8.k kVar = this.f8302b0;
        if (kVarZ != kVar) {
            this.S.setShapeAppearanceModel(kVar);
        }
        if (v()) {
            this.S.V(this.f8307g0, this.f8310j0);
        }
        int iP = p();
        this.f8311k0 = iP;
        this.S.R(ColorStateList.valueOf(iP));
        m();
        m0();
    }

    private void m() {
        if (this.W == null || this.f8301a0 == null) {
            return;
        }
        if (w()) {
            this.W.R(this.f8322s.isFocused() ? ColorStateList.valueOf(this.f8333x0) : ColorStateList.valueOf(this.f8310j0));
            this.f8301a0.R(ColorStateList.valueOf(this.f8310j0));
        }
        invalidate();
    }

    private void n(RectF rectF) {
        float f10 = rectF.left;
        int i10 = this.f8304d0;
        rectF.left = f10 - i10;
        rectF.right += i10;
    }

    private boolean n0() {
        int iMax;
        if (this.f8322s == null || this.f8322s.getMeasuredHeight() >= (iMax = Math.max(this.f8320r.getMeasuredHeight(), this.f8318q.getMeasuredHeight()))) {
            return false;
        }
        this.f8322s.setMinimumHeight(iMax);
        return true;
    }

    private void o() {
        int i10 = this.f8305e0;
        if (i10 == 0) {
            this.S = null;
            this.W = null;
            this.f8301a0 = null;
            return;
        }
        if (i10 == 1) {
            this.S = new f8.g(this.f8302b0);
            this.W = new f8.g();
            this.f8301a0 = new f8.g();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(this.f8305e0 + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.P || (this.S instanceof com.google.android.material.textfield.h)) {
                this.S = new f8.g(this.f8302b0);
            } else {
                this.S = com.google.android.material.textfield.h.e0(this.f8302b0);
            }
            this.W = null;
            this.f8301a0 = null;
        }
    }

    private void o0() {
        if (this.f8305e0 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f8316p.getLayoutParams();
            int iU = u();
            if (iU != layoutParams.topMargin) {
                layoutParams.topMargin = iU;
                this.f8316p.requestLayout();
            }
        }
    }

    private int p() {
        return this.f8305e0 == 1 ? u7.a.i(u7.a.e(this, p7.a.f16172k, 0), this.f8311k0) : this.f8311k0;
    }

    private Rect q(Rect rect) {
        if (this.f8322s == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f8313m0;
        boolean zE = com.google.android.material.internal.m.e(this);
        rect2.bottom = rect.bottom;
        int i10 = this.f8305e0;
        if (i10 == 1) {
            rect2.left = H(rect.left, zE);
            rect2.top = rect.top + this.f8306f0;
            rect2.right = I(rect.right, zE);
            return rect2;
        }
        if (i10 != 2) {
            rect2.left = H(rect.left, zE);
            rect2.top = getPaddingTop();
            rect2.right = I(rect.right, zE);
            return rect2;
        }
        rect2.left = rect.left + this.f8322s.getPaddingLeft();
        rect2.top = rect.top - u();
        rect2.right = rect.right - this.f8322s.getPaddingRight();
        return rect2;
    }

    private void q0(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f8322s;
        boolean z12 = false;
        boolean z13 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f8322s;
        if (editText2 != null && editText2.hasFocus()) {
            z12 = true;
        }
        ColorStateList colorStateList2 = this.f8329v0;
        if (colorStateList2 != null) {
            this.H0.M(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f8329v0;
            this.H0.M(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.F0) : this.F0));
        } else if (Z()) {
            this.H0.M(this.f8334y.r());
        } else if (this.B && (textView = this.D) != null) {
            this.H0.M(textView.getTextColors());
        } else if (z12 && (colorStateList = this.f8331w0) != null) {
            this.H0.R(colorStateList);
        }
        if (z13 || !this.I0 || (isEnabled() && z12)) {
            if (z11 || this.G0) {
                y(z10);
                return;
            }
            return;
        }
        if (z11 || !this.G0) {
            E(z10);
        }
    }

    private int r(Rect rect, Rect rect2, float f10) {
        return Q() ? (int) (rect2.top + f10) : rect.bottom - this.f8322s.getCompoundPaddingBottom();
    }

    private void r0() {
        EditText editText;
        if (this.I == null || (editText = this.f8322s) == null) {
            return;
        }
        this.I.setGravity(editText.getGravity());
        this.I.setPadding(this.f8322s.getCompoundPaddingLeft(), this.f8322s.getCompoundPaddingTop(), this.f8322s.getCompoundPaddingRight(), this.f8322s.getCompoundPaddingBottom());
    }

    private int s(Rect rect, float f10) {
        return Q() ? (int) (rect.centerY() - (f10 / 2.0f)) : rect.top + this.f8322s.getCompoundPaddingTop();
    }

    private void s0() {
        EditText editText = this.f8322s;
        t0(editText == null ? null : editText.getText());
    }

    private void setEditText(EditText editText) {
        if (this.f8322s != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f8322s = editText;
        int i10 = this.f8326u;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f8330w);
        }
        int i11 = this.f8328v;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f8332x);
        }
        this.V = false;
        R();
        setTextInputAccessibilityDelegate(new e(this));
        this.H0.i0(this.f8322s.getTypeface());
        this.H0.a0(this.f8322s.getTextSize());
        this.H0.X(this.f8322s.getLetterSpacing());
        int gravity = this.f8322s.getGravity();
        this.H0.S((gravity & (-113)) | 48);
        this.H0.Z(gravity);
        this.f8322s.addTextChangedListener(new a());
        if (this.f8329v0 == null) {
            this.f8329v0 = this.f8322s.getHintTextColors();
        }
        if (this.P) {
            if (TextUtils.isEmpty(this.Q)) {
                CharSequence hint = this.f8322s.getHint();
                this.f8324t = hint;
                setHint(hint);
                this.f8322s.setHint((CharSequence) null);
            }
            this.R = true;
        }
        if (this.D != null) {
            g0(this.f8322s.getText());
        }
        l0();
        this.f8334y.f();
        this.f8318q.bringToFront();
        this.f8320r.bringToFront();
        B();
        this.f8320r.w0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        q0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.Q)) {
            return;
        }
        this.Q = charSequence;
        this.H0.g0(charSequence);
        if (this.G0) {
            return;
        }
        S();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.H == z10) {
            return;
        }
        if (z10) {
            i();
        } else {
            W();
            this.I = null;
        }
        this.H = z10;
    }

    private Rect t(Rect rect) {
        if (this.f8322s == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f8313m0;
        float fW = this.H0.w();
        rect2.left = rect.left + this.f8322s.getCompoundPaddingLeft();
        rect2.top = s(rect, fW);
        rect2.right = rect.right - this.f8322s.getCompoundPaddingRight();
        rect2.bottom = r(rect, rect2, fW);
        return rect2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(Editable editable) {
        if (this.C.a(editable) != 0 || this.G0) {
            K();
        } else {
            c0();
        }
    }

    private int u() {
        float fQ;
        if (!this.P) {
            return 0;
        }
        int i10 = this.f8305e0;
        if (i10 == 0) {
            fQ = this.H0.q();
        } else {
            if (i10 != 2) {
                return 0;
            }
            fQ = this.H0.q() / 2.0f;
        }
        return (int) fQ;
    }

    private void u0(boolean z10, boolean z11) {
        int defaultColor = this.A0.getDefaultColor();
        int colorForState = this.A0.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.A0.getColorForState(new int[]{android.R.attr.state_activated, android.R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.f8310j0 = colorForState2;
        } else if (z11) {
            this.f8310j0 = colorForState;
        } else {
            this.f8310j0 = defaultColor;
        }
    }

    private boolean v() {
        return this.f8305e0 == 2 && w();
    }

    private boolean w() {
        return this.f8307g0 > -1 && this.f8310j0 != 0;
    }

    private void x() {
        if (A()) {
            ((com.google.android.material.textfield.h) this.S).g0();
        }
    }

    private void y(boolean z10) {
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.K0.cancel();
        }
        if (z10 && this.J0) {
            k(1.0f);
        } else {
            this.H0.c0(1.0f);
        }
        this.G0 = false;
        if (A()) {
            S();
        }
        s0();
        this.f8318q.k(false);
        this.f8320r.G(false);
    }

    private g6.d z() {
        g6.d dVar = new g6.d();
        dVar.W(a8.a.f(getContext(), p7.a.f16186y, 87));
        dVar.Y(a8.a.g(getContext(), p7.a.D, q7.a.f16848a));
        return dVar;
    }

    public boolean L() {
        return this.f8320r.E();
    }

    public boolean M() {
        return this.f8334y.A();
    }

    public boolean N() {
        return this.f8334y.B();
    }

    final boolean O() {
        return this.G0;
    }

    public boolean P() {
        return this.R;
    }

    public void V() {
        this.f8318q.l();
    }

    void Y(TextView textView, int i10) {
        try {
            androidx.core.widget.j.n(textView, i10);
            if (Build.VERSION.SDK_INT < 23 || textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        androidx.core.widget.j.n(textView, p7.i.f16298a);
        textView.setTextColor(r3.a.b(getContext(), p7.b.f16188a));
    }

    boolean Z() {
        return this.f8334y.l();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f8316p.addView(view, layoutParams2);
        this.f8316p.setLayoutParams(layoutParams);
        o0();
        setEditText((EditText) view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.f8322s;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f8324t != null) {
            boolean z10 = this.R;
            this.R = false;
            CharSequence hint = editText.getHint();
            this.f8322s.setHint(this.f8324t);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f8322s.setHint(hint);
                this.R = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        viewStructure.setChildCount(this.f8316p.getChildCount());
        for (int i11 = 0; i11 < this.f8316p.getChildCount(); i11++) {
            View childAt = this.f8316p.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.f8322s) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.M0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.M0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        D(canvas);
        C(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.L0) {
            return;
        }
        this.L0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.H0;
        boolean zF0 = aVar != null ? aVar.f0(drawableState) : false;
        if (this.f8322s != null) {
            p0(u0.T(this) && isEnabled());
        }
        l0();
        v0();
        if (zF0) {
            invalidate();
        }
        this.L0 = false;
    }

    void g0(Editable editable) {
        int iA = this.C.a(editable);
        boolean z10 = this.B;
        int i10 = this.A;
        if (i10 == -1) {
            this.D.setText(String.valueOf(iA));
            this.D.setContentDescription(null);
            this.B = false;
        } else {
            this.B = iA > i10;
            h0(getContext(), this.D, iA, this.A, this.B);
            if (z10 != this.B) {
                i0();
            }
            this.D.setText(d4.a.c().j(getContext().getString(p7.h.f16278d, Integer.valueOf(iA), Integer.valueOf(this.A))));
        }
        if (this.f8322s == null || z10 == this.B) {
            return;
        }
        p0(false);
        v0();
        l0();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f8322s;
        return editText != null ? editText.getBaseline() + getPaddingTop() + u() : super.getBaseline();
    }

    f8.g getBoxBackground() {
        int i10 = this.f8305e0;
        if (i10 == 1 || i10 == 2) {
            return this.S;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f8311k0;
    }

    public int getBoxBackgroundMode() {
        return this.f8305e0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f8306f0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return com.google.android.material.internal.m.e(this) ? this.f8302b0.j().a(this.f8314n0) : this.f8302b0.l().a(this.f8314n0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return com.google.android.material.internal.m.e(this) ? this.f8302b0.l().a(this.f8314n0) : this.f8302b0.j().a(this.f8314n0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return com.google.android.material.internal.m.e(this) ? this.f8302b0.r().a(this.f8314n0) : this.f8302b0.t().a(this.f8314n0);
    }

    public float getBoxCornerRadiusTopStart() {
        return com.google.android.material.internal.m.e(this) ? this.f8302b0.t().a(this.f8314n0) : this.f8302b0.r().a(this.f8314n0);
    }

    public int getBoxStrokeColor() {
        return this.f8337z0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.A0;
    }

    public int getBoxStrokeWidth() {
        return this.f8308h0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f8309i0;
    }

    public int getCounterMaxLength() {
        return this.A;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f8336z && this.B && (textView = this.D) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.O;
    }

    public ColorStateList getCounterTextColor() {
        return this.N;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f8329v0;
    }

    public EditText getEditText() {
        return this.f8322s;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f8320r.l();
    }

    public Drawable getEndIconDrawable() {
        return this.f8320r.n();
    }

    public int getEndIconMinSize() {
        return this.f8320r.o();
    }

    public int getEndIconMode() {
        return this.f8320r.p();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f8320r.q();
    }

    CheckableImageButton getEndIconView() {
        return this.f8320r.r();
    }

    public CharSequence getError() {
        if (this.f8334y.A()) {
            return this.f8334y.p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f8334y.n();
    }

    public CharSequence getErrorContentDescription() {
        return this.f8334y.o();
    }

    public int getErrorCurrentTextColors() {
        return this.f8334y.q();
    }

    public Drawable getErrorIconDrawable() {
        return this.f8320r.s();
    }

    public CharSequence getHelperText() {
        if (this.f8334y.B()) {
            return this.f8334y.s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f8334y.u();
    }

    public CharSequence getHint() {
        if (this.P) {
            return this.Q;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.H0.q();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.H0.t();
    }

    public ColorStateList getHintTextColor() {
        return this.f8331w0;
    }

    public f getLengthCounter() {
        return this.C;
    }

    public int getMaxEms() {
        return this.f8328v;
    }

    public int getMaxWidth() {
        return this.f8332x;
    }

    public int getMinEms() {
        return this.f8326u;
    }

    public int getMinWidth() {
        return this.f8330w;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f8320r.u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f8320r.v();
    }

    public CharSequence getPlaceholderText() {
        if (this.H) {
            return this.G;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.K;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.J;
    }

    public CharSequence getPrefixText() {
        return this.f8318q.a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f8318q.b();
    }

    public TextView getPrefixTextView() {
        return this.f8318q.c();
    }

    public f8.k getShapeAppearanceModel() {
        return this.f8302b0;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f8318q.d();
    }

    public Drawable getStartIconDrawable() {
        return this.f8318q.e();
    }

    public int getStartIconMinSize() {
        return this.f8318q.f();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f8318q.g();
    }

    public CharSequence getSuffixText() {
        return this.f8320r.w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f8320r.x();
    }

    public TextView getSuffixTextView() {
        return this.f8320r.y();
    }

    public Typeface getTypeface() {
        return this.f8315o0;
    }

    public void h(g gVar) {
        this.f8321r0.add(gVar);
        if (this.f8322s != null) {
            gVar.a(this);
        }
    }

    void k(float f10) {
        if (this.H0.x() == f10) {
            return;
        }
        if (this.K0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.K0 = valueAnimator;
            valueAnimator.setInterpolator(a8.a.g(getContext(), p7.a.C, q7.a.f16849b));
            this.K0.setDuration(a8.a.f(getContext(), p7.a.f16185x, 167));
            this.K0.addUpdateListener(new d());
        }
        this.K0.setFloatValues(this.H0.x(), f10);
        this.K0.start();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    boolean k0() {
        boolean z10;
        if (this.f8322s == null) {
            return false;
        }
        boolean z11 = true;
        if (b0()) {
            int measuredWidth = this.f8318q.getMeasuredWidth() - this.f8322s.getPaddingLeft();
            if (this.f8317p0 == null || this.f8319q0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f8317p0 = colorDrawable;
                this.f8319q0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrA = androidx.core.widget.j.a(this.f8322s);
            Drawable drawable = drawableArrA[0];
            Drawable drawable2 = this.f8317p0;
            if (drawable != drawable2) {
                androidx.core.widget.j.i(this.f8322s, drawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f8317p0 != null) {
            Drawable[] drawableArrA2 = androidx.core.widget.j.a(this.f8322s);
            androidx.core.widget.j.i(this.f8322s, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
            this.f8317p0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        if (a0()) {
            int measuredWidth2 = this.f8320r.y().getMeasuredWidth() - this.f8322s.getPaddingRight();
            CheckableImageButton checkableImageButtonK = this.f8320r.k();
            if (checkableImageButtonK != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonK.getMeasuredWidth() + f4.v.b((ViewGroup.MarginLayoutParams) checkableImageButtonK.getLayoutParams());
            }
            Drawable[] drawableArrA3 = androidx.core.widget.j.a(this.f8322s);
            Drawable drawable3 = this.f8323s0;
            if (drawable3 != null && this.f8325t0 != measuredWidth2) {
                this.f8325t0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.j.i(this.f8322s, drawableArrA3[0], drawableArrA3[1], this.f8323s0, drawableArrA3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f8323s0 = colorDrawable2;
                this.f8325t0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = drawableArrA3[2];
            Drawable drawable5 = this.f8323s0;
            if (drawable4 != drawable5) {
                this.f8327u0 = drawable4;
                androidx.core.widget.j.i(this.f8322s, drawableArrA3[0], drawableArrA3[1], drawable5, drawableArrA3[3]);
                return true;
            }
        } else if (this.f8323s0 != null) {
            Drawable[] drawableArrA4 = androidx.core.widget.j.a(this.f8322s);
            if (drawableArrA4[2] == this.f8323s0) {
                androidx.core.widget.j.i(this.f8322s, drawableArrA4[0], drawableArrA4[1], this.f8327u0, drawableArrA4[3]);
            } else {
                z11 = z10;
            }
            this.f8323s0 = null;
            return z11;
        }
        return z10;
    }

    void l0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f8322s;
        if (editText == null || this.f8305e0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (n0.a(background)) {
            background = background.mutate();
        }
        if (Z()) {
            background.setColorFilter(androidx.appcompat.widget.k.e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.B && (textView = this.D) != null) {
            background.setColorFilter(androidx.appcompat.widget.k.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            v3.a.c(background);
            this.f8322s.refreshDrawableState();
        }
    }

    void m0() {
        EditText editText = this.f8322s;
        if (editText == null || this.S == null) {
            return;
        }
        if ((this.V || editText.getBackground() == null) && this.f8305e0 != 0) {
            u0.s0(this.f8322s, getEditTextBoxBackground());
            this.V = true;
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.H0.H(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f8322s;
        if (editText != null) {
            Rect rect = this.f8312l0;
            com.google.android.material.internal.b.a(this, editText, rect);
            e0(rect);
            if (this.P) {
                this.H0.a0(this.f8322s.getTextSize());
                int gravity = this.f8322s.getGravity();
                this.H0.S((gravity & (-113)) | 48);
                this.H0.Z(gravity);
                this.H0.O(q(rect));
                this.H0.W(t(rect));
                this.H0.J();
                if (!A() || this.G0) {
                    return;
                }
                S();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        boolean zN0 = n0();
        boolean zK0 = k0();
        if (zN0 || zK0) {
            this.f8322s.post(new c());
        }
        r0();
        this.f8320r.w0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.a());
        setError(hVar.f8343r);
        if (hVar.f8344s) {
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = i10 == 1;
        if (z10 != this.f8303c0) {
            float fA = this.f8302b0.r().a(this.f8314n0);
            float fA2 = this.f8302b0.t().a(this.f8314n0);
            f8.k kVarM = f8.k.a().z(this.f8302b0.s()).D(this.f8302b0.q()).r(this.f8302b0.k()).v(this.f8302b0.i()).A(fA2).E(fA).s(this.f8302b0.l().a(this.f8314n0)).w(this.f8302b0.j().a(this.f8314n0)).m();
            this.f8303c0 = z10;
            setShapeAppearanceModel(kVarM);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (Z()) {
            hVar.f8343r = getError();
        }
        hVar.f8344s = this.f8320r.D();
        return hVar;
    }

    void p0(boolean z10) {
        q0(z10, false);
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f8311k0 != i10) {
            this.f8311k0 = i10;
            this.B0 = i10;
            this.D0 = i10;
            this.E0 = i10;
            l();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(r3.a.b(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.B0 = defaultColor;
        this.f8311k0 = defaultColor;
        this.C0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.D0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        this.E0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
        l();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.f8305e0) {
            return;
        }
        this.f8305e0 = i10;
        if (this.f8322s != null) {
            R();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f8306f0 = i10;
    }

    public void setBoxCornerFamily(int i10) {
        this.f8302b0 = this.f8302b0.v().y(i10, this.f8302b0.r()).C(i10, this.f8302b0.t()).q(i10, this.f8302b0.j()).u(i10, this.f8302b0.l()).m();
        l();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f8337z0 != i10) {
            this.f8337z0 = i10;
            v0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f8333x0 = colorStateList.getDefaultColor();
            this.F0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f8335y0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            this.f8337z0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        } else if (this.f8337z0 != colorStateList.getDefaultColor()) {
            this.f8337z0 = colorStateList.getDefaultColor();
        }
        v0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.A0 != colorStateList) {
            this.A0 = colorStateList;
            v0();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f8308h0 = i10;
        v0();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f8309i0 = i10;
        v0();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f8336z != z10) {
            if (z10) {
                androidx.appcompat.widget.f0 f0Var = new androidx.appcompat.widget.f0(getContext());
                this.D = f0Var;
                f0Var.setId(p7.e.J);
                Typeface typeface = this.f8315o0;
                if (typeface != null) {
                    this.D.setTypeface(typeface);
                }
                this.D.setMaxLines(1);
                this.f8334y.e(this.D, 2);
                f4.v.d((ViewGroup.MarginLayoutParams) this.D.getLayoutParams(), getResources().getDimensionPixelOffset(p7.c.T));
                i0();
                f0();
            } else {
                this.f8334y.C(this.D, 2);
                this.D = null;
            }
            this.f8336z = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.A != i10) {
            if (i10 > 0) {
                this.A = i10;
            } else {
                this.A = -1;
            }
            if (this.f8336z) {
                f0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.E != i10) {
            this.E = i10;
            i0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.O != colorStateList) {
            this.O = colorStateList;
            i0();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.F != i10) {
            this.F = i10;
            i0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.N != colorStateList) {
            this.N = colorStateList;
            i0();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f8329v0 = colorStateList;
        this.f8331w0 = colorStateList;
        if (this.f8322s != null) {
            p0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        U(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f8320r.M(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f8320r.N(z10);
    }

    public void setEndIconContentDescription(int i10) {
        this.f8320r.O(i10);
    }

    public void setEndIconDrawable(int i10) {
        this.f8320r.Q(i10);
    }

    public void setEndIconMinSize(int i10) {
        this.f8320r.S(i10);
    }

    public void setEndIconMode(int i10) {
        this.f8320r.T(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f8320r.U(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f8320r.V(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.f8320r.W(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f8320r.X(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f8320r.Y(mode);
    }

    public void setEndIconVisible(boolean z10) {
        this.f8320r.Z(z10);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f8334y.A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f8334y.w();
        } else {
            this.f8334y.Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        this.f8334y.E(i10);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f8334y.F(charSequence);
    }

    public void setErrorEnabled(boolean z10) {
        this.f8334y.G(z10);
    }

    public void setErrorIconDrawable(int i10) {
        this.f8320r.a0(i10);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f8320r.c0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f8320r.d0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f8320r.e0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f8320r.f0(mode);
    }

    public void setErrorTextAppearance(int i10) {
        this.f8334y.H(i10);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f8334y.I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.I0 != z10) {
            this.I0 = z10;
            p0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (N()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!N()) {
                setHelperTextEnabled(true);
            }
            this.f8334y.R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f8334y.L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        this.f8334y.K(z10);
    }

    public void setHelperTextTextAppearance(int i10) {
        this.f8334y.J(i10);
    }

    public void setHint(CharSequence charSequence) {
        if (this.P) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.J0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.P) {
            this.P = z10;
            if (z10) {
                CharSequence hint = this.f8322s.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.Q)) {
                        setHint(hint);
                    }
                    this.f8322s.setHint((CharSequence) null);
                }
                this.R = true;
            } else {
                this.R = false;
                if (!TextUtils.isEmpty(this.Q) && TextUtils.isEmpty(this.f8322s.getHint())) {
                    this.f8322s.setHint(this.Q);
                }
                setHintInternal(null);
            }
            if (this.f8322s != null) {
                o0();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        this.H0.P(i10);
        this.f8331w0 = this.H0.p();
        if (this.f8322s != null) {
            p0(false);
            o0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f8331w0 != colorStateList) {
            if (this.f8329v0 == null) {
                this.H0.R(colorStateList);
            }
            this.f8331w0 = colorStateList;
            if (this.f8322s != null) {
                p0(false);
            }
        }
    }

    public void setLengthCounter(f fVar) {
        this.C = fVar;
    }

    public void setMaxEms(int i10) {
        this.f8328v = i10;
        EditText editText = this.f8322s;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.f8332x = i10;
        EditText editText = this.f8322s;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f8326u = i10;
        EditText editText = this.f8322s;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.f8330w = i10;
        EditText editText = this.f8322s;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        this.f8320r.h0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        this.f8320r.j0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        this.f8320r.l0(z10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f8320r.m0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f8320r.n0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.I == null) {
            androidx.appcompat.widget.f0 f0Var = new androidx.appcompat.widget.f0(getContext());
            this.I = f0Var;
            f0Var.setId(p7.e.M);
            u0.y0(this.I, 2);
            g6.d dVarZ = z();
            this.L = dVarZ;
            dVarZ.b0(67L);
            this.M = z();
            setPlaceholderTextAppearance(this.K);
            setPlaceholderTextColor(this.J);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.H) {
                setPlaceholderTextEnabled(true);
            }
            this.G = charSequence;
        }
        s0();
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.K = i10;
        TextView textView = this.I;
        if (textView != null) {
            androidx.core.widget.j.n(textView, i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.J != colorStateList) {
            this.J = colorStateList;
            TextView textView = this.I;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f8318q.m(charSequence);
    }

    public void setPrefixTextAppearance(int i10) {
        this.f8318q.n(i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f8318q.o(colorStateList);
    }

    public void setShapeAppearanceModel(f8.k kVar) {
        f8.g gVar = this.S;
        if (gVar == null || gVar.z() == kVar) {
            return;
        }
        this.f8302b0 = kVar;
        l();
    }

    public void setStartIconCheckable(boolean z10) {
        this.f8318q.p(z10);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? i.a.b(getContext(), i10) : null);
    }

    public void setStartIconMinSize(int i10) {
        this.f8318q.s(i10);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f8318q.t(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f8318q.u(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.f8318q.v(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f8318q.w(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f8318q.x(mode);
    }

    public void setStartIconVisible(boolean z10) {
        this.f8318q.y(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f8320r.o0(charSequence);
    }

    public void setSuffixTextAppearance(int i10) {
        this.f8320r.p0(i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f8320r.q0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f8322s;
        if (editText != null) {
            u0.o0(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f8315o0) {
            this.f8315o0 = typeface;
            this.H0.i0(typeface);
            this.f8334y.N(typeface);
            TextView textView = this.D;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void v0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.S == null || this.f8305e0 == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f8322s) != null && editText2.hasFocus());
        boolean z12 = isHovered() || ((editText = this.f8322s) != null && editText.isHovered());
        if (Z() || (this.D != null && this.B)) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.f8310j0 = this.F0;
        } else if (Z()) {
            if (this.A0 != null) {
                u0(z11, z12);
            } else {
                this.f8310j0 = getErrorCurrentTextColors();
            }
        } else if (!this.B || (textView = this.D) == null) {
            if (z11) {
                this.f8310j0 = this.f8337z0;
            } else if (z12) {
                this.f8310j0 = this.f8335y0;
            } else {
                this.f8310j0 = this.f8333x0;
            }
        } else if (this.A0 != null) {
            u0(z11, z12);
        } else {
            this.f8310j0 = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            j0(z10);
        }
        this.f8320r.H();
        V();
        if (this.f8305e0 == 2) {
            int i10 = this.f8307g0;
            if (z11 && isEnabled()) {
                this.f8307g0 = this.f8309i0;
            } else {
                this.f8307g0 = this.f8308h0;
            }
            if (this.f8307g0 != i10) {
                T();
            }
        }
        if (this.f8305e0 == 1) {
            if (!isEnabled()) {
                this.f8311k0 = this.C0;
            } else if (z12 && !z11) {
                this.f8311k0 = this.E0;
            } else if (z11) {
                this.f8311k0 = this.D0;
            } else {
                this.f8311k0 = this.B0;
            }
        }
        l();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        super(i8.a.c(context, attributeSet, i10, N0), attributeSet, i10);
        int i11 = N0;
        this.f8326u = -1;
        this.f8328v = -1;
        this.f8330w = -1;
        this.f8332x = -1;
        this.f8334y = new u(this);
        this.C = new f() { // from class: com.google.android.material.textfield.i0
            @Override // com.google.android.material.textfield.TextInputLayout.f
            public final int a(Editable editable) {
                return TextInputLayout.a(editable);
            }
        };
        this.f8312l0 = new Rect();
        this.f8313m0 = new Rect();
        this.f8314n0 = new RectF();
        this.f8321r0 = new LinkedHashSet();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.H0 = aVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f8316p = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = q7.a.f16848a;
        aVar.h0(timeInterpolator);
        aVar.e0(timeInterpolator);
        aVar.S(8388659);
        e1 e1VarJ = com.google.android.material.internal.k.j(context2, attributeSet, p7.j.f16383i5, i10, i11, p7.j.F5, p7.j.D5, p7.j.V5, p7.j.f16320a6, p7.j.f16352e6);
        z zVar = new z(this, e1VarJ);
        this.f8318q = zVar;
        this.P = e1VarJ.a(p7.j.f16344d6, true);
        setHint(e1VarJ.p(p7.j.f16423n5));
        this.J0 = e1VarJ.a(p7.j.f16336c6, true);
        this.I0 = e1VarJ.a(p7.j.X5, true);
        if (e1VarJ.s(p7.j.f16439p5)) {
            setMinEms(e1VarJ.k(p7.j.f16439p5, -1));
        } else if (e1VarJ.s(p7.j.f16415m5)) {
            setMinWidth(e1VarJ.f(p7.j.f16415m5, -1));
        }
        if (e1VarJ.s(p7.j.f16431o5)) {
            setMaxEms(e1VarJ.k(p7.j.f16431o5, -1));
        } else if (e1VarJ.s(p7.j.f16407l5)) {
            setMaxWidth(e1VarJ.f(p7.j.f16407l5, -1));
        }
        this.f8302b0 = f8.k.e(context2, attributeSet, i10, i11).m();
        this.f8304d0 = context2.getResources().getDimensionPixelOffset(p7.c.Q);
        this.f8306f0 = e1VarJ.e(p7.j.f16463s5, 0);
        this.f8308h0 = e1VarJ.f(p7.j.f16519z5, context2.getResources().getDimensionPixelSize(p7.c.R));
        this.f8309i0 = e1VarJ.f(p7.j.A5, context2.getResources().getDimensionPixelSize(p7.c.S));
        this.f8307g0 = this.f8308h0;
        float fD = e1VarJ.d(p7.j.f16495w5, -1.0f);
        float fD2 = e1VarJ.d(p7.j.f16487v5, -1.0f);
        float fD3 = e1VarJ.d(p7.j.f16471t5, -1.0f);
        float fD4 = e1VarJ.d(p7.j.f16479u5, -1.0f);
        f8.k.b bVarV = this.f8302b0.v();
        if (fD >= 0.0f) {
            bVarV.A(fD);
        }
        if (fD2 >= 0.0f) {
            bVarV.E(fD2);
        }
        if (fD3 >= 0.0f) {
            bVarV.w(fD3);
        }
        if (fD4 >= 0.0f) {
            bVarV.s(fD4);
        }
        this.f8302b0 = bVarV.m();
        ColorStateList colorStateListB = c8.c.b(context2, e1VarJ, p7.j.f16447q5);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.B0 = defaultColor;
            this.f8311k0 = defaultColor;
            if (colorStateListB.isStateful()) {
                this.C0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.D0 = colorStateListB.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
                this.E0 = colorStateListB.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            } else {
                this.D0 = this.B0;
                ColorStateList colorStateListA = i.a.a(context2, p7.b.f16190c);
                this.C0 = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                this.E0 = colorStateListA.getColorForState(new int[]{android.R.attr.state_hovered}, -1);
            }
        } else {
            this.f8311k0 = 0;
            this.B0 = 0;
            this.C0 = 0;
            this.D0 = 0;
            this.E0 = 0;
        }
        if (e1VarJ.s(p7.j.f16399k5)) {
            ColorStateList colorStateListC = e1VarJ.c(p7.j.f16399k5);
            this.f8331w0 = colorStateListC;
            this.f8329v0 = colorStateListC;
        }
        ColorStateList colorStateListB2 = c8.c.b(context2, e1VarJ, p7.j.f16503x5);
        this.f8337z0 = e1VarJ.b(p7.j.f16503x5, 0);
        this.f8333x0 = r3.a.b(context2, p7.b.f16191d);
        this.F0 = r3.a.b(context2, p7.b.f16192e);
        this.f8335y0 = r3.a.b(context2, p7.b.f16193f);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        if (e1VarJ.s(p7.j.f16511y5)) {
            setBoxStrokeErrorColor(c8.c.b(context2, e1VarJ, p7.j.f16511y5));
        }
        if (e1VarJ.n(p7.j.f16352e6, -1) != -1) {
            setHintTextAppearance(e1VarJ.n(p7.j.f16352e6, 0));
        }
        int iN = e1VarJ.n(p7.j.V5, 0);
        CharSequence charSequenceP = e1VarJ.p(p7.j.Q5);
        int iK = e1VarJ.k(p7.j.P5, 1);
        boolean zA = e1VarJ.a(p7.j.R5, false);
        int iN2 = e1VarJ.n(p7.j.f16320a6, 0);
        boolean zA2 = e1VarJ.a(p7.j.Z5, false);
        CharSequence charSequenceP2 = e1VarJ.p(p7.j.Y5);
        int iN3 = e1VarJ.n(p7.j.f16416m6, 0);
        CharSequence charSequenceP3 = e1VarJ.p(p7.j.f16408l6);
        boolean zA3 = e1VarJ.a(p7.j.B5, false);
        setCounterMaxLength(e1VarJ.k(p7.j.C5, -1));
        this.F = e1VarJ.n(p7.j.F5, 0);
        this.E = e1VarJ.n(p7.j.D5, 0);
        setBoxBackgroundMode(e1VarJ.k(p7.j.f16455r5, 0));
        setErrorContentDescription(charSequenceP);
        setErrorAccessibilityLiveRegion(iK);
        setCounterOverflowTextAppearance(this.E);
        setHelperTextTextAppearance(iN2);
        setErrorTextAppearance(iN);
        setCounterTextAppearance(this.F);
        setPlaceholderText(charSequenceP3);
        setPlaceholderTextAppearance(iN3);
        if (e1VarJ.s(p7.j.W5)) {
            setErrorTextColor(e1VarJ.c(p7.j.W5));
        }
        if (e1VarJ.s(p7.j.f16328b6)) {
            setHelperTextColor(e1VarJ.c(p7.j.f16328b6));
        }
        if (e1VarJ.s(p7.j.f16360f6)) {
            setHintTextColor(e1VarJ.c(p7.j.f16360f6));
        }
        if (e1VarJ.s(p7.j.G5)) {
            setCounterTextColor(e1VarJ.c(p7.j.G5));
        }
        if (e1VarJ.s(p7.j.E5)) {
            setCounterOverflowTextColor(e1VarJ.c(p7.j.E5));
        }
        if (e1VarJ.s(p7.j.f16424n6)) {
            setPlaceholderTextColor(e1VarJ.c(p7.j.f16424n6));
        }
        r rVar = new r(this, e1VarJ);
        this.f8320r = rVar;
        boolean zA4 = e1VarJ.a(p7.j.f16391j5, true);
        e1VarJ.w();
        u0.y0(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            u0.A0(this, 1);
        }
        frameLayout.addView(zVar);
        frameLayout.addView(rVar);
        addView(frameLayout);
        setEnabled(zA4);
        setHelperTextEnabled(zA2);
        setErrorEnabled(zA);
        setCounterEnabled(zA3);
        setHelperText(charSequenceP2);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f8320r.P(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f8320r.R(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f8320r.b0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f8320r.i0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f8320r.k0(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f8318q.q(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f8318q.r(drawable);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }
}
