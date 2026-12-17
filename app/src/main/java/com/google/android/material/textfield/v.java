package com.google.android.material.textfield;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.s0;
import f4.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class v extends androidx.appcompat.widget.d {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final s0 f8439t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AccessibilityManager f8440u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Rect f8441v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f8442w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float f8443x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f8444y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f8445z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            v vVar = v.this;
            v.this.j(i10 < 0 ? vVar.f8439t.v() : vVar.getAdapter().getItem(i10));
            AdapterView.OnItemClickListener onItemClickListener = v.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = v.this.f8439t.y();
                    i10 = v.this.f8439t.x();
                    j10 = v.this.f8439t.w();
                }
                onItemClickListener.onItemClick(v.this.f8439t.j(), view, i10, j10);
            }
            v.this.f8439t.dismiss();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b extends ArrayAdapter {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private ColorStateList f8447p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private ColorStateList f8448q;

        b(Context context, int i10, String[] strArr) {
            super(context, i10, strArr);
            f();
        }

        private ColorStateList a() {
            if (!c() || !d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{u7.a.i(v.this.f8444y, v.this.f8445z.getColorForState(iArr2, 0)), u7.a.i(v.this.f8444y, v.this.f8445z.getColorForState(iArr, 0)), v.this.f8444y});
        }

        private Drawable b() {
            if (!c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(v.this.f8444y);
            if (this.f8448q == null) {
                return colorDrawable;
            }
            v3.a.o(colorDrawable, this.f8447p);
            return new RippleDrawable(this.f8448q, colorDrawable, null);
        }

        private boolean c() {
            return v.this.f8444y != 0;
        }

        private boolean d() {
            return v.this.f8445z != null;
        }

        private ColorStateList e() {
            if (!d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{v.this.f8445z.getColorForState(iArr, 0), 0});
        }

        void f() {
            this.f8448q = e();
            this.f8447p = a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                u0.s0(textView, v.this.getText().toString().contentEquals(textView.getText()) ? b() : null);
            }
            return view2;
        }
    }

    public v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p7.a.f16162a);
    }

    private TextInputLayout f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    private boolean g() {
        AccessibilityManager accessibilityManager = this.f8440u;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    private int h() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutF = f();
        int i10 = 0;
        if (adapter == null || textInputLayoutF == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f8439t.x()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutF);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableH = this.f8439t.h();
        if (drawableH != null) {
            drawableH.getPadding(this.f8441v);
            Rect rect = this.f8441v;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutF.getEndIconView().getMeasuredWidth();
    }

    private void i() {
        TextInputLayout textInputLayoutF = f();
        if (textInputLayoutF != null) {
            textInputLayoutF.m0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (g()) {
            this.f8439t.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutF = f();
        return (textInputLayoutF == null || !textInputLayoutF.P()) ? super.getHint() : textInputLayoutF.getHint();
    }

    public float getPopupElevation() {
        return this.f8443x;
    }

    public int getSimpleItemSelectedColor() {
        return this.f8444y;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f8445z;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutF = f();
        if (textInputLayoutF != null && textInputLayoutF.P() && super.getHint() == null && com.google.android.material.internal.e.a()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f8439t.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), h()), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z10) {
        if (g()) {
            return;
        }
        super.onWindowFocusChanged(z10);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t10) {
        super.setAdapter(t10);
        this.f8439t.p(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        s0 s0Var = this.f8439t;
        if (s0Var != null) {
            s0Var.k(drawable);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f8439t.M(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        i();
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.f8444y = i10;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f8445z = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (g()) {
            this.f8439t.b();
        } else {
            super.showDropDown();
        }
    }

    public v(Context context, AttributeSet attributeSet, int i10) {
        super(i8.a.c(context, attributeSet, i10, 0), attributeSet, i10);
        this.f8441v = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayI = com.google.android.material.internal.k.i(context2, attributeSet, p7.j.R1, i10, p7.i.f16299b, new int[0]);
        if (typedArrayI.hasValue(p7.j.S1) && typedArrayI.getInt(p7.j.S1, 0) == 0) {
            setKeyListener(null);
        }
        this.f8442w = typedArrayI.getResourceId(p7.j.U1, p7.g.f16266j);
        this.f8443x = typedArrayI.getDimensionPixelOffset(p7.j.T1, p7.c.L);
        this.f8444y = typedArrayI.getColor(p7.j.V1, 0);
        this.f8445z = c8.c.a(context2, typedArrayI, p7.j.W1);
        this.f8440u = (AccessibilityManager) context2.getSystemService("accessibility");
        s0 s0Var = new s0(context2);
        this.f8439t = s0Var;
        s0Var.J(true);
        s0Var.D(this);
        s0Var.I(2);
        s0Var.p(getAdapter());
        s0Var.L(new a());
        if (typedArrayI.hasValue(p7.j.X1)) {
            setSimpleItems(typedArrayI.getResourceId(p7.j.X1, 0));
        }
        typedArrayI.recycle();
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new b(getContext(), this.f8442w, strArr));
    }
}
