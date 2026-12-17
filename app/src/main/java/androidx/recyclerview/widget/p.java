package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f5515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f5516b = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5517a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5520d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f5521e;

        a() {
        }

        void a(int i10) {
            this.f5517a = i10 | this.f5517a;
        }

        boolean b() {
            int i10 = this.f5517a;
            if ((i10 & 7) != 0 && (i10 & c(this.f5520d, this.f5518b)) == 0) {
                return false;
            }
            int i11 = this.f5517a;
            if ((i11 & 112) != 0 && (i11 & (c(this.f5520d, this.f5519c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f5517a;
            if ((i12 & 1792) != 0 && (i12 & (c(this.f5521e, this.f5518b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f5517a;
            return (i13 & 28672) == 0 || (i13 & (c(this.f5521e, this.f5519c) << 12)) != 0;
        }

        int c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        void d() {
            this.f5517a = 0;
        }

        void e(int i10, int i11, int i12, int i13) {
            this.f5518b = i10;
            this.f5519c = i11;
            this.f5520d = i12;
            this.f5521e = i13;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface b {
        View a(int i10);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    p(b bVar) {
        this.f5515a = bVar;
    }

    View a(int i10, int i11, int i12, int i13) {
        int iC = this.f5515a.c();
        int iD = this.f5515a.d();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewA = this.f5515a.a(i10);
            this.f5516b.e(iC, iD, this.f5515a.b(viewA), this.f5515a.e(viewA));
            if (i12 != 0) {
                this.f5516b.d();
                this.f5516b.a(i12);
                if (this.f5516b.b()) {
                    return viewA;
                }
            }
            if (i13 != 0) {
                this.f5516b.d();
                this.f5516b.a(i13);
                if (this.f5516b.b()) {
                    view = viewA;
                }
            }
            i10 += i14;
        }
        return view;
    }

    boolean b(View view, int i10) {
        this.f5516b.e(this.f5515a.c(), this.f5515a.d(), this.f5515a.b(view), this.f5515a.e(view));
        if (i10 == 0) {
            return false;
        }
        this.f5516b.d();
        this.f5516b.a(i10);
        return this.f5516b.b();
    }
}
