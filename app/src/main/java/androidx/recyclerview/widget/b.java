package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC0083b f5379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f5380b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List f5381c = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f5382a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f5383b;

        a() {
        }

        private void c() {
            if (this.f5383b == null) {
                this.f5383b = new a();
            }
        }

        void a(int i10) {
            if (i10 < 64) {
                this.f5382a &= ~(1 << i10);
                return;
            }
            a aVar = this.f5383b;
            if (aVar != null) {
                aVar.a(i10 - 64);
            }
        }

        int b(int i10) {
            a aVar = this.f5383b;
            if (aVar == null) {
                return i10 >= 64 ? Long.bitCount(this.f5382a) : Long.bitCount(this.f5382a & ((1 << i10) - 1));
            }
            return i10 < 64 ? Long.bitCount(this.f5382a & ((1 << i10) - 1)) : aVar.b(i10 - 64) + Long.bitCount(this.f5382a);
        }

        boolean d(int i10) {
            if (i10 < 64) {
                return (this.f5382a & (1 << i10)) != 0;
            }
            c();
            return this.f5383b.d(i10 - 64);
        }

        void e(int i10, boolean z10) {
            if (i10 >= 64) {
                c();
                this.f5383b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f5382a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f5382a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f5383b != null) {
                c();
                this.f5383b.e(0, z11);
            }
        }

        boolean f(int i10) {
            if (i10 >= 64) {
                c();
                return this.f5383b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f5382a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f5382a = j12;
            long j13 = j10 - 1;
            this.f5382a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f5383b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f5383b.f(0);
            }
            return z10;
        }

        void g() {
            this.f5382a = 0L;
            a aVar = this.f5383b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i10) {
            if (i10 < 64) {
                this.f5382a |= 1 << i10;
            } else {
                c();
                this.f5383b.h(i10 - 64);
            }
        }

        public String toString() {
            if (this.f5383b == null) {
                return Long.toBinaryString(this.f5382a);
            }
            return this.f5383b.toString() + "xx" + Long.toBinaryString(this.f5382a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface InterfaceC0083b {
        View a(int i10);

        void b(View view);

        int c();

        void d();

        int e(View view);

        RecyclerView.c0 f(View view);

        void g(int i10);

        void h(View view);

        void i(View view, int i10);

        void j(int i10);

        void k(View view, int i10, ViewGroup.LayoutParams layoutParams);
    }

    b(InterfaceC0083b interfaceC0083b) {
        this.f5379a = interfaceC0083b;
    }

    private int h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int iC = this.f5379a.c();
        int i11 = i10;
        while (i11 < iC) {
            int iB = i10 - (i11 - this.f5380b.b(i11));
            if (iB == 0) {
                while (this.f5380b.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iB;
        }
        return -1;
    }

    private void l(View view) {
        this.f5381c.add(view);
        this.f5379a.b(view);
    }

    private boolean t(View view) {
        if (!this.f5381c.remove(view)) {
            return false;
        }
        this.f5379a.h(view);
        return true;
    }

    void a(View view, int i10, boolean z10) {
        int iC = i10 < 0 ? this.f5379a.c() : h(i10);
        this.f5380b.e(iC, z10);
        if (z10) {
            l(view);
        }
        this.f5379a.i(view, iC);
    }

    void b(View view, boolean z10) {
        a(view, -1, z10);
    }

    void c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int iC = i10 < 0 ? this.f5379a.c() : h(i10);
        this.f5380b.e(iC, z10);
        if (z10) {
            l(view);
        }
        this.f5379a.k(view, iC, layoutParams);
    }

    void d(int i10) {
        int iH = h(i10);
        this.f5380b.f(iH);
        this.f5379a.g(iH);
    }

    View e(int i10) {
        int size = this.f5381c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) this.f5381c.get(i11);
            RecyclerView.c0 c0VarF = this.f5379a.f(view);
            if (c0VarF.m() == i10 && !c0VarF.t() && !c0VarF.v()) {
                return view;
            }
        }
        return null;
    }

    View f(int i10) {
        return this.f5379a.a(h(i10));
    }

    int g() {
        return this.f5379a.c() - this.f5381c.size();
    }

    View i(int i10) {
        return this.f5379a.a(i10);
    }

    int j() {
        return this.f5379a.c();
    }

    void k(View view) {
        int iE = this.f5379a.e(view);
        if (iE >= 0) {
            this.f5380b.h(iE);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int iE = this.f5379a.e(view);
        if (iE == -1 || this.f5380b.d(iE)) {
            return -1;
        }
        return iE - this.f5380b.b(iE);
    }

    boolean n(View view) {
        return this.f5381c.contains(view);
    }

    void o() {
        this.f5380b.g();
        for (int size = this.f5381c.size() - 1; size >= 0; size--) {
            this.f5379a.h((View) this.f5381c.get(size));
            this.f5381c.remove(size);
        }
        this.f5379a.d();
    }

    void p(View view) {
        int iE = this.f5379a.e(view);
        if (iE < 0) {
            return;
        }
        if (this.f5380b.f(iE)) {
            t(view);
        }
        this.f5379a.j(iE);
    }

    void q(int i10) {
        int iH = h(i10);
        View viewA = this.f5379a.a(iH);
        if (viewA == null) {
            return;
        }
        if (this.f5380b.f(iH)) {
            t(viewA);
        }
        this.f5379a.j(iH);
    }

    boolean r(View view) {
        int iE = this.f5379a.e(view);
        if (iE == -1) {
            t(view);
            return true;
        }
        if (!this.f5380b.d(iE)) {
            return false;
        }
        this.f5380b.f(iE);
        t(view);
        this.f5379a.j(iE);
        return true;
    }

    void s(View view) {
        int iE = this.f5379a.e(view);
        if (iE < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f5380b.d(iE)) {
            this.f5380b.a(iE);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f5380b.toString() + ", hidden list:" + this.f5381c.size();
    }
}
