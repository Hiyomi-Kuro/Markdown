package com.google.android.material.transformation;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f8508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f8509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RectF f8510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f8511e;

    public FabTransformationBehavior() {
        this.f8508b = new Rect();
        this.f8509c = new RectF();
        this.f8510d = new RectF();
        this.f8511e = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() != 8) {
            return false;
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void g(CoordinatorLayout.e eVar) {
        if (eVar.f3809h == 0) {
            eVar.f3809h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8508b = new Rect();
        this.f8509c = new RectF();
        this.f8510d = new RectF();
        this.f8511e = new int[2];
    }
}
