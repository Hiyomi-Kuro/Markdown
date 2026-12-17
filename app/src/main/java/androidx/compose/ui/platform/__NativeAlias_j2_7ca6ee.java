package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class __NativeAlias_j2_7ca6ee extends ViewGroup {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2963p;

    public __NativeAlias_j2_7ca6ee(Context context) {
        super(context);
        setClipChildren(false);
        setTag(k1.s.J, Boolean.TRUE);
    }

    public final void a(r1.g1 g1Var, View view, long j10) {
        super.drawChild(r1.e0.d(g1Var), view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int childCount = super.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            m9.t.c(childAt, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            if (((u4) childAt).u()) {
                this.f2963p = true;
                try {
                    super.dispatchDraw(canvas);
                    return;
                } finally {
                    this.f2963p = false;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        if (this.f2963p) {
            return super.getChildCount();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }
}
