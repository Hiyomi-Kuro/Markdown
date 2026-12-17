package androidx.compose.ui.platform;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_m1_7ca6ee implements __NativeAlias_l1_7ca6ee {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final __NativeAlias_m1_7ca6ee f2993b = new __NativeAlias_m1_7ca6ee();

    private __NativeAlias_m1_7ca6ee() {
    }

    @Override // androidx.compose.ui.platform.l1
    public Rect a(Activity activity) {
        int i10;
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        Rect rect = new Rect();
        int i11 = point.x;
        if (i11 == 0 || (i10 = point.y) == 0) {
            defaultDisplay.getRectSize(rect);
            return rect;
        }
        rect.right = i11;
        rect.bottom = i10;
        return rect;
    }
}
