package androidx.lifecycle;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x0 {
    public static final p a(View view) {
        m9.t.e(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(r5.a.f17295a);
            p pVar = tag instanceof p ? (p) tag : null;
            if (pVar != null) {
                return pVar;
            }
            Object objA = j4.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    public static final void b(View view, p pVar) {
        m9.t.e(view, "<this>");
        view.setTag(r5.a.f17295a, pVar);
    }
}
