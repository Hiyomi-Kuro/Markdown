package d;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.__NativeAlias_b2_7ca6ee;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import c.__NativeAlias_j_84a516;
import l9.p;
import x0.a0;
import z5.m;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ViewGroup.LayoutParams f8515a = new ViewGroup.LayoutParams(-2, -2);

    public static final void a(__NativeAlias_j_84a516 jVar, a0 a0Var, p pVar) {
        View childAt = ((ViewGroup) jVar.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        __NativeAlias_b2_7ca6ee b2Var = childAt instanceof __NativeAlias_b2_7ca6ee ? (__NativeAlias_b2_7ca6ee) childAt : null;
        if (b2Var != null) {
            b2Var.setParentCompositionContext(a0Var);
            b2Var.setContent(pVar);
            return;
        }
        __NativeAlias_b2_7ca6ee b2Var2 = new __NativeAlias_b2_7ca6ee(jVar, null, 0, 6, null);
        b2Var2.setParentCompositionContext(a0Var);
        b2Var2.setContent(pVar);
        c(jVar);
        jVar.setContentView(b2Var2, f8515a);
    }

    // ABI lowering: restore original d/a.b name and synthetic flag after Javac.
    public static /* synthetic */ void setupQuickActionContent(__NativeAlias_j_84a516 jVar, a0 a0Var, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            a0Var = null;
        }
        a(jVar, a0Var, pVar);
    }

    private static final void c(__NativeAlias_j_84a516 jVar) {
        View decorView = jVar.getWindow().getDecorView();
        if (x0.a(decorView) == null) {
            x0.b(decorView, jVar);
        }
        if (y0.a(decorView) == null) {
            y0.b(decorView, jVar);
        }
        if (m.a(decorView) == null) {
            m.b(decorView, jVar);
        }
    }
}
