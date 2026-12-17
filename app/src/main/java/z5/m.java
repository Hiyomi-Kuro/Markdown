package z5;

import android.view.View;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final i a(View view) {
        t.e(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(a.f24306a);
            i iVar = tag instanceof i ? (i) tag : null;
            if (iVar != null) {
                return iVar;
            }
            Object objA = j4.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    public static final void b(View view, i iVar) {
        t.e(view, "<this>");
        view.setTag(a.f24306a, iVar);
    }
}
