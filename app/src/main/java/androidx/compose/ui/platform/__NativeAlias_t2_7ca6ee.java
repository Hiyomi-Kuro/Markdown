package androidx.compose.ui.platform;

import android.content.Context;
import android.os.Build;
import android.os.Vibrator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_t2_7ca6ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final __NativeAlias_t2_7ca6ee f3117a = new __NativeAlias_t2_7ca6ee();

    private __NativeAlias_t2_7ca6ee() {
    }

    public final boolean a(Context context) {
        return Build.VERSION.SDK_INT >= 31 && ((Vibrator) context.getSystemService(Vibrator.class)).areAllPrimitivesSupported(1, 7, 2);
    }
}
