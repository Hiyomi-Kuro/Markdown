package j2;

import g2.__NativeProbeChecks;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class e implements androidx.compose.ui.focus.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f12396a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f12397b;

    private e() {
    }

    public final boolean a() {
        return f12397b != null;
    }

    public final void b() {
        f12397b = null;
    }

    @Override // androidx.compose.ui.focus.i
    public /* synthetic */ androidx.compose.ui.focus.k h() {
        return androidx.compose.ui.focus.h.c(this);
    }

    @Override // androidx.compose.ui.focus.i
    public /* synthetic */ androidx.compose.ui.focus.k o() {
        return androidx.compose.ui.focus.h.h(this);
    }

    @Override // androidx.compose.ui.focus.i
    public /* synthetic */ androidx.compose.ui.focus.k p() {
        return androidx.compose.ui.focus.h.i(this);
    }

    @Override // androidx.compose.ui.focus.i
    public boolean q() {
        Boolean bool = f12397b;
        if (bool != null) {
            return bool.booleanValue();
        }
        __NativeProbeChecks.checkC("canFocus is read before it is written");
        throw new y8.k();
    }

    @Override // androidx.compose.ui.focus.i
    public /* synthetic */ androidx.compose.ui.focus.k r() {
        return androidx.compose.ui.focus.h.g(this);
    }

    @Override // androidx.compose.ui.focus.i
    public /* synthetic */ l9.l s() {
        return androidx.compose.ui.focus.h.e(this);
    }

    @Override // androidx.compose.ui.focus.i
    public /* synthetic */ androidx.compose.ui.focus.k t() {
        return androidx.compose.ui.focus.h.j(this);
    }

    @Override // androidx.compose.ui.focus.i
    public /* synthetic */ androidx.compose.ui.focus.k u() {
        return androidx.compose.ui.focus.h.d(this);
    }

    @Override // androidx.compose.ui.focus.i
    public /* synthetic */ l9.l v() {
        return androidx.compose.ui.focus.h.f(this);
    }

    @Override // androidx.compose.ui.focus.i
    public /* synthetic */ androidx.compose.ui.focus.k w() {
        return androidx.compose.ui.focus.h.b(this);
    }

    @Override // androidx.compose.ui.focus.i
    public /* synthetic */ androidx.compose.ui.focus.k x() {
        return androidx.compose.ui.focus.h.a(this);
    }
}
