package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.k;
import com.google.android.material.internal.l;
import f4.u0;
import f8.g;
import f8.h;
import p7.i;
import p7.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final int f7769q0 = p7.i.f16312o;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final ImageView.ScaleType[] f7770r0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Integer f7771l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f7772m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f7773n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private ImageView.ScaleType f7774o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Boolean f7775p0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p7.a.M);
    }

    private Pair T(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i10 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i10 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i10 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    private void U(Context context) {
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            f8.g gVar = new f8.g();
            gVar.R(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            gVar.H(context);
            gVar.Q(u0.x(this));
            u0.s0(this, gVar);
        }
    }

    private void V(View view, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i10 += iMax;
            i11 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i10, view.getTop(), i11, view.getBottom());
    }

    private void W() {
        if (this.f7772m0 || this.f7773n0) {
            TextView textViewE = l.e(this);
            TextView textViewC = l.c(this);
            if (textViewE == null && textViewC == null) {
                return;
            }
            Pair pairT = T(textViewE, textViewC);
            if (this.f7772m0 && textViewE != null) {
                V(textViewE, pairT);
            }
            if (!this.f7773n0 || textViewC == null) {
                return;
            }
            V(textViewC, pairT);
        }
    }

    private Drawable X(Drawable drawable) {
        if (drawable == null || this.f7771l0 == null) {
            return drawable;
        }
        Drawable drawableR = v3.a.r(drawable.mutate());
        v3.a.n(drawableR, this.f7771l0.intValue());
        return drawableR;
    }

    private void Y() {
        ImageView imageViewB = l.b(this);
        if (imageViewB != null) {
            Boolean bool = this.f7775p0;
            if (bool != null) {
                imageViewB.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f7774o0;
            if (scaleType != null) {
                imageViewB.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f7774o0;
    }

    public Integer getNavigationIconTint() {
        return this.f7771l0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        f8.h.e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        W();
        Y();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        f8.h.d(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z10) {
        Boolean bool = this.f7775p0;
        if (bool == null || bool.booleanValue() != z10) {
            this.f7775p0 = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f7774o0 != scaleType) {
            this.f7774o0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(X(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f7771l0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z10) {
        if (this.f7773n0 != z10) {
            this.f7773n0 = z10;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z10) {
        if (this.f7772m0 != z10) {
            this.f7772m0 = z10;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void z(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof androidx.appcompat.view.menu.g;
        if (z10) {
            ((androidx.appcompat.view.menu.g) menu).d0();
        }
        super.z(i10);
        if (z10) {
            ((androidx.appcompat.view.menu.g) menu).c0();
        }
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet, int i10) {
        super(i8.a.c(context, attributeSet, i10, f7769q0), attributeSet, i10);
        int i11 = f7769q0;
        Context context2 = getContext();
        TypedArray typedArrayI = k.i(context2, attributeSet, j.f16493w3, i10, i11, new int[0]);
        if (typedArrayI.hasValue(j.f16517z3)) {
            setNavigationIconTint(typedArrayI.getColor(j.f16517z3, -1));
        }
        this.f7772m0 = typedArrayI.getBoolean(j.B3, false);
        this.f7773n0 = typedArrayI.getBoolean(j.A3, false);
        int i12 = typedArrayI.getInt(j.f16509y3, -1);
        if (i12 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f7770r0;
            if (i12 < scaleTypeArr.length) {
                this.f7774o0 = scaleTypeArr[i12];
            }
        }
        if (typedArrayI.hasValue(j.f16501x3)) {
            this.f7775p0 = Boolean.valueOf(typedArrayI.getBoolean(j.f16501x3, false));
        }
        typedArrayI.recycle();
        U(context2);
    }
}
