package androidx.compose.ui.platform;

import android.view.MotionEvent;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_f3_7ca6ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final __NativeAlias_f3_7ca6ee f2866a = new __NativeAlias_f3_7ca6ee();

    private __NativeAlias_f3_7ca6ee() {
    }

    public final boolean a(MotionEvent motionEvent, int i10) {
        return (Float.floatToRawIntBits(motionEvent.getRawX(i10)) & IntCompanionObject.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getRawY(i10)) & IntCompanionObject.MAX_VALUE) < 2139095040;
    }
}
