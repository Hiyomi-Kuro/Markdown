package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.j1;
import androidx.appcompat.widget.r0;
import f4.u0;
import g4.k0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class NavigationMenuItemView extends d implements androidx.appcompat.view.menu.n.a {
    private static final int[] U = {android.R.attr.state_checked};
    private int K;
    private boolean L;
    boolean M;
    private final CheckedTextView N;
    private FrameLayout O;
    private androidx.appcompat.view.menu.i P;
    private ColorStateList Q;
    private boolean R;
    private Drawable S;
    private final f4.a T;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends f4.a {
        a() {
        }

        @Override // f4.a
        public void g(View view, k0 k0Var) {
            super.g(view, k0Var);
            k0Var.k0(NavigationMenuItemView.this.M);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private StateListDrawable A() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(migration.probe.alias.__NativeAliasRootH.navigationMenuItemStyle(), typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(U, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private boolean B() {
        return this.P.getTitle() == null && this.P.getIcon() == null && this.P.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.O == null) {
                this.O = (FrameLayout) ((ViewStub) findViewById(p7.e.f16234e)).inflate();
            }
            this.O.removeAllViews();
            this.O.addView(view);
        }
    }

    private void z() {
        if (B()) {
            this.N.setVisibility(8);
            FrameLayout frameLayout = this.O;
            if (frameLayout != null) {
                r0.a aVar = (r0.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.O.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.N.setVisibility(0);
        FrameLayout frameLayout2 = this.O;
        if (frameLayout2 != null) {
            r0.a aVar2 = (r0.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.O.setLayoutParams(aVar2);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void d(androidx.appcompat.view.menu.i iVar, int i10) {
        this.P = iVar;
        if (iVar.getItemId() > 0) {
            setId(iVar.getItemId());
        }
        setVisibility(iVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            u0.s0(this, A());
        }
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setTitle(iVar.getTitle());
        setIcon(iVar.getIcon());
        setActionView(iVar.getActionView());
        setContentDescription(iVar.getContentDescription());
        j1.a(this, iVar.getTooltipText());
        z();
    }

    @Override // androidx.appcompat.view.menu.n.a
    public androidx.appcompat.view.menu.i getItemData() {
        return this.P;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        androidx.appcompat.view.menu.i iVar = this.P;
        if (iVar != null && iVar.isCheckable() && this.P.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, U);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.M != z10) {
            this.M = z10;
            this.T.l(this.N, 2048);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        this.N.setChecked(z10);
        CheckedTextView checkedTextView = this.N;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), z10 ? 1 : 0);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.R) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = v3.a.r(drawable).mutate();
                v3.a.o(drawable, this.Q);
            }
            int i10 = this.K;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.L) {
            if (this.S == null) {
                Drawable drawableE = t3.h.e(getResources(), p7.d.f16229j, getContext().getTheme());
                this.S = drawableE;
                if (drawableE != null) {
                    int i11 = this.K;
                    drawableE.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.S;
        }
        androidx.core.widget.j.i(this.N, drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.N.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.K = i10;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.Q = colorStateList;
        this.R = colorStateList != null;
        androidx.appcompat.view.menu.i iVar = this.P;
        if (iVar != null) {
            setIcon(iVar.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.N.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.L = z10;
    }

    public void setTextAppearance(int i10) {
        androidx.core.widget.j.n(this.N, i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.N.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.N.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a();
        this.T = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(p7.g.f16257a, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(p7.c.f16195b));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(p7.e.f16235f);
        this.N = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        u0.o0(checkedTextView, aVar);
    }
}
