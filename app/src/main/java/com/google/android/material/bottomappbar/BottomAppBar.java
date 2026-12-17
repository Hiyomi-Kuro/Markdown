package com.google.android.material.bottomappbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.g0;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import f4.u0;
import java.lang.ref.WeakReference;
import p7.a;
import p7.i;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BottomAppBar extends Toolbar {

    protected BottomAppBar(android.content.Context context, android.util.AttributeSet attrs) {
        super(context, attrs);
    }

    protected BottomAppBar(android.content.Context context) {
        super(context, null);
    }


    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final int f7830l0 = p7.i.f16304g;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final int f7831m0 = a.f16184w;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final int f7832n0 = a.C;

    static /* synthetic */ void T(BottomAppBar bottomAppBar) {
        throw null;
    }

    static /* synthetic */ View U(BottomAppBar bottomAppBar) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void W(BottomAppBar bottomAppBar, View view) {
        ((CoordinatorLayout.e) view.getLayoutParams()).f3805d = 17;
        throw null;
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Rect f7833m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private WeakReference f7834n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f7835o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final View.OnLayoutChangeListener f7836p;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a implements View.OnLayoutChangeListener {
            a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                g0.a(Behavior.this.f7834n.get());
                view.removeOnLayoutChangeListener(this);
            }
        }

        public Behavior() {
            this.f7836p = new a();
            this.f7833m = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public /* bridge */ /* synthetic */ boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            g0.a(view);
            return P(coordinatorLayout, null, view2, view3, i10, i11);
        }

        public boolean O(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i10) {
            this.f7834n = new WeakReference(bottomAppBar);
            View viewU = BottomAppBar.U(bottomAppBar);
            if (viewU != null && !u0.T(viewU)) {
                BottomAppBar.W(bottomAppBar, viewU);
                this.f7835o = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.e) viewU.getLayoutParams())).bottomMargin;
                viewU.addOnLayoutChangeListener(this.f7836p);
                BottomAppBar.T(bottomAppBar);
            }
            coordinatorLayout.I(bottomAppBar, i10);
            return super.l(coordinatorLayout, bottomAppBar, i10);
        }

        public boolean P(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i10, int i11) {
            throw null;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            g0.a(view);
            return O(coordinatorLayout, null, i10);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7836p = new a();
            this.f7833m = new Rect();
        }
    }
}
