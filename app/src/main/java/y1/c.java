package y1;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f23397a;

    public c(View view) {
        this.f23397a = view;
    }

    @Override // y1.a
    public void a(int i10) {
        b.a aVar = b.f23396a;
        if (b.b(i10, aVar.a())) {
            this.f23397a.performHapticFeedback(16);
            return;
        }
        if (b.b(i10, aVar.b())) {
            this.f23397a.performHapticFeedback(6);
            return;
        }
        if (b.b(i10, aVar.c())) {
            this.f23397a.performHapticFeedback(13);
            return;
        }
        if (b.b(i10, aVar.d())) {
            this.f23397a.performHapticFeedback(23);
            return;
        }
        if (b.b(i10, aVar.e())) {
            this.f23397a.performHapticFeedback(3);
            return;
        }
        if (b.b(i10, aVar.f())) {
            this.f23397a.performHapticFeedback(0);
            return;
        }
        if (b.b(i10, aVar.g())) {
            this.f23397a.performHapticFeedback(17);
            return;
        }
        if (b.b(i10, aVar.h())) {
            this.f23397a.performHapticFeedback(27);
            return;
        }
        if (b.b(i10, aVar.i())) {
            this.f23397a.performHapticFeedback(26);
            return;
        }
        if (b.b(i10, aVar.j())) {
            this.f23397a.performHapticFeedback(9);
            return;
        }
        if (b.b(i10, aVar.k())) {
            this.f23397a.performHapticFeedback(22);
        } else if (b.b(i10, aVar.l())) {
            this.f23397a.performHapticFeedback(21);
        } else if (b.b(i10, aVar.m())) {
            this.f23397a.performHapticFeedback(1);
        }
    }
}
