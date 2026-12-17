package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import f4.s;
import f4.u0;
import f4.u1;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class b extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Rect f7786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Rect f7787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f7788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7789g;

    public b() {
        this.f7786d = new Rect();
        this.f7787e = new Rect();
        this.f7788f = 0;
    }

    private static int L(int i10) {
        if (i10 == 0) {
            return 8388659;
        }
        return i10;
    }

    @Override // com.google.android.material.appbar.c
    protected void F(CoordinatorLayout coordinatorLayout, View view, int i10) {
        View viewG = G(coordinatorLayout.r(view));
        if (viewG == null) {
            super.F(coordinatorLayout, view, i10);
            this.f7788f = 0;
            return;
        }
        CoordinatorLayout.e eVar = (CoordinatorLayout.e) view.getLayoutParams();
        Rect rect = this.f7786d;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, viewG.getBottom() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin, ((coordinatorLayout.getHeight() + viewG.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        u1 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && u0.A(coordinatorLayout) && !u0.A(view)) {
            rect.left += lastWindowInsets.j();
            rect.right -= lastWindowInsets.k();
        }
        Rect rect2 = this.f7787e;
        s.a(L(eVar.f3804c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i10);
        int iH = H(viewG);
        view.layout(rect2.left, rect2.top - iH, rect2.right, rect2.bottom - iH);
        this.f7788f = rect2.top - viewG.getBottom();
    }

    abstract View G(List list);

    final int H(View view) {
        if (this.f7789g == 0) {
            return 0;
        }
        float fI = I(view);
        int i10 = this.f7789g;
        return x3.a.b((int) (fI * i10), 0, i10);
    }

    abstract float I(View view);

    int J(View view) {
        return view.getMeasuredHeight();
    }

    final int K() {
        return this.f7788f;
    }

    public final void M(int i10) {
        this.f7789g = i10;
    }

    protected boolean N() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        View viewG;
        u1 lastWindowInsets;
        int i14 = view.getLayoutParams().height;
        if ((i14 != -1 && i14 != -2) || (viewG = G(coordinatorLayout.r(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (u0.A(viewG) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.l() + lastWindowInsets.i();
        }
        int iJ = size + J(viewG);
        int measuredHeight = viewG.getMeasuredHeight();
        if (N()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iJ -= measuredHeight;
        }
        coordinatorLayout.J(view, i10, i11, View.MeasureSpec.makeMeasureSpec(iJ, i14 == -1 ? 1073741824 : IntCompanionObject.MIN_VALUE), i13);
        return true;
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7786d = new Rect();
        this.f7787e = new Rect();
        this.f7788f = 0;
    }
}
