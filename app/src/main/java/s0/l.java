package s0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import r1.__NativeAlias_q1_5573e3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    /* JADX INFO: Access modifiers changed from: private */
    public static final e c(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof e) {
                return (e) childAt;
            }
        }
        e eVar = new e(viewGroup.getContext());
        viewGroup.addView(eVar);
        return eVar;
    }

    public static final j2.k d(x.j jVar, boolean z10, float f10, __NativeAlias_q1_5573e3 q1Var, l9.a aVar) {
        return new b(jVar, z10, f10, q1Var, aVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewGroup e(View view) {
        Object obj = view;
        while (!(obj instanceof ViewGroup)) {
            ViewParent parent = ((View) obj).getParent();
            if (!(parent instanceof View)) {
                throw new IllegalArgumentException(("Couldn't find a valid parent for " + obj + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
            }
            obj = parent;
        }
        return (ViewGroup) obj;
    }
}
