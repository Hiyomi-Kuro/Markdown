package androidx.compose.ui.platform;

import android.app.Activity;
import android.graphics.Rect;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_q1_7ca6ee implements __NativeAlias_l1_7ca6ee {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final __NativeAlias_q1_7ca6ee f3034b = new __NativeAlias_q1_7ca6ee();

    private __NativeAlias_q1_7ca6ee() {
    }

    @Override // androidx.compose.ui.platform.l1
    public Rect a(Activity activity) {
        return ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
    }
}
