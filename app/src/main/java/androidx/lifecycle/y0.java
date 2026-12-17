package androidx.lifecycle;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {
    public static final w0 a(View view) {
        m9.t.e(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(s5.c.f18183a);
            w0 w0Var = tag instanceof w0 ? (w0) tag : null;
            if (w0Var != null) {
                return w0Var;
            }
            Object objA = j4.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    public static final void b(View view, w0 w0Var) {
        m9.t.e(view, "<this>");
        view.setTag(s5.c.f18183a, w0Var);
    }
}
