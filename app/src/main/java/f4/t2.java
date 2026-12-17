package f4;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f10130a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Window f10131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k0 f10132b;

        a(Window window, k0 k0Var) {
            this.f10131a = window;
            this.f10132b = k0Var;
        }

        private void f(int i10) {
            if (i10 == 1) {
                g(4);
            } else if (i10 == 2) {
                g(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f10132b.a();
            }
        }

        private void i(int i10) {
            if (i10 == 1) {
                j(4);
                k(Spliterator.IMMUTABLE);
            } else if (i10 == 2) {
                j(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f10132b.b();
            }
        }

        @Override // f4.t2.g
        void a(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    f(i11);
                }
            }
        }

        @Override // f4.t2.g
        void e(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    i(i11);
                }
            }
        }

        protected void g(int i10) {
            View decorView = this.f10131a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void h(int i10) {
            this.f10131a.addFlags(i10);
        }

        protected void j(int i10) {
            View decorView = this.f10131a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        protected void k(int i10) {
            this.f10131a.clearFlags(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b extends a {
        b(Window window, k0 k0Var) {
            super(window, k0Var);
        }

        @Override // f4.t2.g
        public boolean b() {
            return (this.f10131a.getDecorView().getSystemUiVisibility() & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0;
        }

        @Override // f4.t2.g
        public void d(boolean z10) {
            if (!z10) {
                j(ConstantsKt.DEFAULT_BUFFER_SIZE);
                return;
            }
            k(67108864);
            h(IntCompanionObject.MIN_VALUE);
            g(ConstantsKt.DEFAULT_BUFFER_SIZE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c extends b {
        c(Window window, k0 k0Var) {
            super(window, k0Var);
        }

        @Override // f4.t2.g
        public void c(boolean z10) {
            if (!z10) {
                j(16);
                return;
            }
            k(134217728);
            h(IntCompanionObject.MIN_VALUE);
            g(16);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class e extends d {
        e(Window window, t2 t2Var, k0 k0Var) {
            super(window, t2Var, k0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class f extends e {
        f(Window window, t2 t2Var, k0 k0Var) {
            super(window, t2Var, k0Var);
        }

        @Override // f4.t2.d, f4.t2.g
        public boolean b() {
            return (this.f10134b.getSystemBarsAppearance() & 8) != 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private abstract static class g {
        g() {
        }

        abstract void a(int i10);

        public boolean b() {
            return false;
        }

        public void c(boolean z10) {
        }

        public void d(boolean z10) {
        }

        abstract void e(int i10);
    }

    public t2(Window window, View view) {
        k0 k0Var = new k0(view);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            this.f10130a = new f(window, this, k0Var);
            return;
        }
        if (i10 >= 30) {
            this.f10130a = new d(window, this, k0Var);
            return;
        }
        if (i10 >= 26) {
            this.f10130a = new c(window, k0Var);
        } else if (i10 >= 23) {
            this.f10130a = new b(window, k0Var);
        } else {
            this.f10130a = new a(window, k0Var);
        }
    }

    public void a(int i10) {
        this.f10130a.a(i10);
    }

    public boolean b() {
        return this.f10130a.b();
    }

    public void c(boolean z10) {
        this.f10130a.c(z10);
    }

    public void d(boolean z10) {
        this.f10130a.d(z10);
    }

    public void e(int i10) {
        this.f10130a.e(i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final t2 f10133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsetsController f10134b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final k0 f10135c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p.e1 f10136d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected Window f10137e;

        d(Window window, t2 t2Var, k0 k0Var) {
            this(window.getInsetsController(), t2Var, k0Var);
            this.f10137e = window;
        }

        @Override // f4.t2.g
        void a(int i10) {
            if ((i10 & 8) != 0) {
                this.f10135c.a();
            }
            this.f10134b.hide(i10 & (-9));
        }

        @Override // f4.t2.g
        public boolean b() {
            this.f10134b.setSystemBarsAppearance(0, 0);
            return (this.f10134b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // f4.t2.g
        public void c(boolean z10) {
            if (z10) {
                if (this.f10137e != null) {
                    f(16);
                }
                this.f10134b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f10137e != null) {
                    g(16);
                }
                this.f10134b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // f4.t2.g
        public void d(boolean z10) {
            if (z10) {
                if (this.f10137e != null) {
                    f(ConstantsKt.DEFAULT_BUFFER_SIZE);
                }
                this.f10134b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f10137e != null) {
                    g(ConstantsKt.DEFAULT_BUFFER_SIZE);
                }
                this.f10134b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // f4.t2.g
        void e(int i10) {
            if ((i10 & 8) != 0) {
                this.f10135c.b();
            }
            this.f10134b.show(i10 & (-9));
        }

        protected void f(int i10) {
            View decorView = this.f10137e.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void g(int i10) {
            View decorView = this.f10137e.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, t2 t2Var, k0 k0Var) {
            this.f10136d = new p.e1();
            this.f10134b = windowInsetsController;
            this.f10133a = t2Var;
            this.f10135c = k0Var;
        }
    }
}
