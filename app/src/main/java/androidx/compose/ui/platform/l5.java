package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ViewGroup.LayoutParams f2991a = new ViewGroup.LayoutParams(-2, -2);

    public static final x0.a a(j2.n0 n0Var) {
        return new j2.p2(n0Var);
    }

    private static final x0.z b(AndroidComposeView androidComposeView, x0.a0 a0Var, l9.p pVar) {
        if (androidx.compose.ui.platform.__NativeProbePlatformX2.b() && androidComposeView.getTag(k1.s.K) == null) {
            androidComposeView.setTag(k1.s.K, Collections.newSetFromMap(new WeakHashMap()));
        }
        Object tag = androidComposeView.getView().getTag(k1.s.L);
        i5 i5Var = tag instanceof i5 ? (i5) tag : null;
        if (i5Var == null) {
            i5Var = new i5(androidComposeView, x0.e0.a(new j2.p2(androidComposeView.getRoot()), a0Var));
            androidComposeView.getView().setTag(k1.s.L, i5Var);
        }
        i5Var.s(pVar);
        if (!m9.t.a(androidComposeView.getCoroutineContext(), a0Var.j())) {
            androidComposeView.setCoroutineContext(a0Var.j());
        }
        return i5Var;
    }

    public static final x0.z c(a aVar, x0.a0 a0Var, l9.p pVar) {
        __NativeAlias_q2_7ca6ee.a.b();
        AndroidComposeView androidComposeView = null;
        if (aVar.getChildCount() > 0) {
            View childAt = aVar.getChildAt(0);
            if (childAt instanceof AndroidComposeView) {
                androidComposeView = (AndroidComposeView) childAt;
            }
        } else {
            aVar.removeAllViews();
        }
        if (androidComposeView == null) {
            androidComposeView = new AndroidComposeView(aVar.getContext(), a0Var.j());
            aVar.addView(androidComposeView.getView(), f2991a);
        }
        return b(androidComposeView, a0Var, pVar);
    }
}
