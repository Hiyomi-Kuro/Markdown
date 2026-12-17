package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_p2_7ca6ee {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f3026c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final __NativeAlias_p2_7ca6ee f3024a = new __NativeAlias_p2_7ca6ee();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p.l0 f3025b = new p.l0(0, 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f3027d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p.o0 f3028e = p.z0.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Comparator f3029f = new Comparator() { // from class: androidx.compose.ui.platform.n2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return __NativeAlias_p2_7ca6ee.e((View) obj, (View) obj2);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Comparator f3030g = new Comparator() { // from class: androidx.compose.ui.platform.o2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return __NativeAlias_p2_7ca6ee.c((View) obj, (View) obj2);
        }
    };

    private __NativeAlias_p2_7ca6ee() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(View view, View view2) {
        if (view == view2) {
            return 0;
        }
        p.o0 o0Var = f3028e;
        Object objE = o0Var.e(view);
        m9.t.b(objE);
        Rect rect = (Rect) objE;
        Object objE2 = o0Var.e(view2);
        m9.t.b(objE2);
        Rect rect2 = (Rect) objE2;
        int i10 = rect.left - rect2.left;
        return i10 == 0 ? (rect.right - rect2.right) * f3027d : i10 * f3027d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(View view, View view2) {
        if (view == view2) {
            return 0;
        }
        p.o0 o0Var = f3028e;
        Object objE = o0Var.e(view);
        m9.t.b(objE);
        Rect rect = (Rect) objE;
        Object objE2 = o0Var.e(view2);
        m9.t.b(objE2);
        Rect rect2 = (Rect) objE2;
        int i10 = rect.top - rect2.top;
        return i10 == 0 ? rect.bottom - rect2.bottom : i10;
    }

    public final void d(View[] viewArr, ViewGroup viewGroup, boolean z10) {
        int length = viewArr.length;
        if (length < 2) {
            return;
        }
        int iE = length - f3025b.e();
        for (int i10 = 0; i10 < iE; i10++) {
            f3025b.n(new Rect());
        }
        for (View view : viewArr) {
            p.l0 l0Var = f3025b;
            int i11 = f3026c;
            f3026c = i11 + 1;
            Rect rect = (Rect) l0Var.d(i11);
            view.getDrawingRect(rect);
            viewGroup.offsetDescendantRectToMyCoords(view, rect);
            f3028e.x(view, rect);
        }
        z8.n.C(viewArr, f3029f);
        Object objE = f3028e.e(viewArr[0]);
        m9.t.b(objE);
        int iMax = ((Rect) objE).bottom;
        f3027d = z10 ? -1 : 1;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            Object objE2 = f3028e.e(viewArr[i13]);
            m9.t.b(objE2);
            Rect rect2 = (Rect) objE2;
            if (rect2.top >= iMax) {
                if (i13 - i12 > 1) {
                    z8.n.D(viewArr, f3030g, i12, i13);
                }
                iMax = rect2.bottom;
                i12 = i13;
            } else {
                iMax = Math.max(iMax, rect2.bottom);
            }
        }
        if (length - i12 > 1) {
            z8.n.D(viewArr, f3030g, i12, length);
        }
        f3026c = 0;
        f3028e.k();
    }
}
