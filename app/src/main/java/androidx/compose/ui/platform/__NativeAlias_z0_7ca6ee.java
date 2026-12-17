package androidx.compose.ui.platform;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_z0_7ca6ee implements t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewConfiguration f3225a;

    public __NativeAlias_z0_7ca6ee(ViewConfiguration viewConfiguration) {
        this.f3225a = viewConfiguration;
    }

    @Override // androidx.compose.ui.platform.t4
    public long a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // androidx.compose.ui.platform.t4
    public long b() {
        return 40L;
    }

    @Override // androidx.compose.ui.platform.t4
    public long c() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // androidx.compose.ui.platform.t4
    public float d() {
        return Build.VERSION.SDK_INT >= 34 ? c1.f2763a.b(this.f3225a) : s4.b(this);
    }

    @Override // androidx.compose.ui.platform.t4
    public /* synthetic */ long e() {
        return s4.d(this);
    }

    @Override // androidx.compose.ui.platform.t4
    public float f() {
        return this.f3225a.getScaledMaximumFlingVelocity();
    }

    @Override // androidx.compose.ui.platform.t4
    public float g() {
        return this.f3225a.getScaledTouchSlop();
    }

    @Override // androidx.compose.ui.platform.t4
    public float h() {
        return Build.VERSION.SDK_INT >= 34 ? c1.f2763a.a(this.f3225a) : s4.a(this);
    }
}
