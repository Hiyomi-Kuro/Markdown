package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import f4.u0;
import p7.c;
import p7.e;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f8291p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Button f8292q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final TimeInterpolator f8293r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f8294s;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8293r = a8.a.g(context, p7.a.C, q7.a.f16849b);
    }

    private static void a(View view, int i10, int i11) {
        if (u0.V(view)) {
            u0.D0(view, u0.I(view), i10, u0.H(view), i11);
        } else {
            view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i11);
        }
    }

    private boolean b(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f8291p.getPaddingTop() == i11 && this.f8291p.getPaddingBottom() == i12) {
            return z10;
        }
        a(this.f8291p, i11, i12);
        return true;
    }

    public Button getActionView() {
        return this.f8292q;
    }

    public TextView getMessageView() {
        return this.f8291p;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f8291p = (TextView) findViewById(e.G);
        this.f8292q = (Button) findViewById(e.F);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(c.f16197d);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(c.f16196c);
        Layout layout = this.f8291p.getLayout();
        boolean z10 = layout != null && layout.getLineCount() > 1;
        if (!z10 || this.f8294s <= 0 || this.f8292q.getMeasuredWidth() <= this.f8294s) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!b(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!b(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f8294s = i10;
    }
}
