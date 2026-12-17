package androidx.compose.ui.platform;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_d2_7ca6ee implements y1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f2844a;

    public __NativeAlias_d2_7ca6ee(View view) {
        this.f2844a = view;
    }


    public void a(int i10) {
        y1.b.a aVar = y1.b.f23396a;
        if (y1.b.b(i10, aVar.a())) {
            this.f2844a.performHapticFeedback(16);
            return;
        }
        if (y1.b.b(i10, aVar.b())) {
            this.f2844a.performHapticFeedback(6);
            return;
        }
        if (y1.b.b(i10, aVar.c())) {
            this.f2844a.performHapticFeedback(13);
            return;
        }
        if (y1.b.b(i10, aVar.d())) {
            this.f2844a.performHapticFeedback(23);
            return;
        }
        if (y1.b.b(i10, aVar.e())) {
            this.f2844a.performHapticFeedback(3);
            return;
        }
        if (y1.b.b(i10, aVar.f())) {
            this.f2844a.performHapticFeedback(0);
            return;
        }
        if (y1.b.b(i10, aVar.g())) {
            this.f2844a.performHapticFeedback(17);
            return;
        }
        if (y1.b.b(i10, aVar.h())) {
            this.f2844a.performHapticFeedback(27);
            return;
        }
        if (y1.b.b(i10, aVar.i())) {
            this.f2844a.performHapticFeedback(26);
            return;
        }
        if (y1.b.b(i10, aVar.j())) {
            this.f2844a.performHapticFeedback(9);
            return;
        }
        if (y1.b.b(i10, aVar.k())) {
            this.f2844a.performHapticFeedback(22);
        } else if (y1.b.b(i10, aVar.l())) {
            this.f2844a.performHapticFeedback(21);
        } else if (y1.b.b(i10, aVar.m())) {
            this.f2844a.performHapticFeedback(1);
        }
    }
}
