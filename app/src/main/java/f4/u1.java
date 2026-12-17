package f4;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class u1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u1 f10157b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f10158a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Field f10159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Field f10160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Field f10161c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f10162d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f10159a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f10160b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f10161c = declaredField3;
                declaredField3.setAccessible(true);
                f10162d = true;
            } catch (ReflectiveOperationException e10) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e10.getMessage(), e10);
            }
        }

        public static u1 a(View view) {
            if (f10162d && view.isAttachedToWindow()) {
                try {
                    Object obj = f10159a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f10160b.get(obj);
                        Rect rect2 = (Rect) f10161c.get(obj);
                        if (rect != null && rect2 != null) {
                            u1 u1VarA = new b().c(u3.f.c(rect)).d(u3.f.c(rect2)).a();
                            u1VarA.u(u1VarA);
                            u1VarA.d(view.getRootView());
                            return u1VarA;
                        }
                    }
                } catch (IllegalAccessException e10) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e10.getMessage(), e10);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class e extends d {
        e() {
        }

        @Override // f4.u1.f
        void c(int i10, u3.f fVar) {
            this.f10170c.setInsets(n.a(i10), fVar.e());
        }

        e(u1 u1Var) {
            super(u1Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u1 f10171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        u3.f[] f10172b;

        f() {
            this(new u1((u1) null));
        }

        protected final void a() {
            u3.f[] fVarArr = this.f10172b;
            if (fVarArr != null) {
                u3.f fVarF = fVarArr[m.d(1)];
                u3.f fVarF2 = this.f10172b[m.d(2)];
                if (fVarF2 == null) {
                    fVarF2 = this.f10171a.f(2);
                }
                if (fVarF == null) {
                    fVarF = this.f10171a.f(1);
                }
                g(u3.f.a(fVarF, fVarF2));
                u3.f fVar = this.f10172b[m.d(16)];
                if (fVar != null) {
                    f(fVar);
                }
                u3.f fVar2 = this.f10172b[m.d(32)];
                if (fVar2 != null) {
                    d(fVar2);
                }
                u3.f fVar3 = this.f10172b[m.d(64)];
                if (fVar3 != null) {
                    h(fVar3);
                }
            }
        }

        abstract u1 b();

        void c(int i10, u3.f fVar) {
            if (this.f10172b == null) {
                this.f10172b = new u3.f[9];
            }
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f10172b[m.d(i11)] = fVar;
                }
            }
        }

        void d(u3.f fVar) {
        }

        abstract void e(u3.f fVar);

        void f(u3.f fVar) {
        }

        abstract void g(u3.f fVar);

        void h(u3.f fVar) {
        }

        f(u1 u1Var) {
            this.f10171a = u1Var;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class i extends h {
        i(u1 u1Var, WindowInsets windowInsets) {
            super(u1Var, windowInsets);
        }

        @Override // f4.u1.l
        u1 a() {
            return u1.x(this.f10178c.consumeDisplayCutout());
        }

        @Override // f4.u1.g, f4.u1.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f10178c, iVar.f10178c) && Objects.equals(this.f10182g, iVar.f10182g);
        }

        @Override // f4.u1.l
        r f() {
            return r.g(this.f10178c.getDisplayCutout());
        }

        @Override // f4.u1.l
        public int hashCode() {
            return this.f10178c.hashCode();
        }

        i(u1 u1Var, i iVar) {
            super(u1Var, iVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class k extends j {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final u1 f10187q = u1.x(WindowInsets.CONSUMED);

        k(u1 u1Var, WindowInsets windowInsets) {
            super(u1Var, windowInsets);
        }

        @Override // f4.u1.g, f4.u1.l
        final void d(View view) {
        }

        @Override // f4.u1.g, f4.u1.l
        public u3.f g(int i10) {
            return u3.f.d(this.f10178c.getInsets(n.a(i10)));
        }

        @Override // f4.u1.g, f4.u1.l
        public u3.f h(int i10) {
            return u3.f.d(this.f10178c.getInsetsIgnoringVisibility(n.a(i10)));
        }

        @Override // f4.u1.g, f4.u1.l
        public boolean q(int i10) {
            return this.f10178c.isVisible(n.a(i10));
        }

        k(u1 u1Var, k kVar) {
            super(u1Var, kVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final u1 f10188b = new b().a().a().b().c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final u1 f10189a;

        l(u1 u1Var) {
            this.f10189a = u1Var;
        }

        u1 a() {
            return this.f10189a;
        }

        u1 b() {
            return this.f10189a;
        }

        u1 c() {
            return this.f10189a;
        }

        void d(View view) {
        }

        void e(u1 u1Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return p() == lVar.p() && o() == lVar.o() && e4.c.a(l(), lVar.l()) && e4.c.a(j(), lVar.j()) && e4.c.a(f(), lVar.f());
        }

        r f() {
            return null;
        }

        u3.f g(int i10) {
            return u3.f.f20219e;
        }

        u3.f h(int i10) {
            if ((i10 & 8) == 0) {
                return u3.f.f20219e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return e4.c.b(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
        }

        u3.f i() {
            return l();
        }

        u3.f j() {
            return u3.f.f20219e;
        }

        u3.f k() {
            return l();
        }

        u3.f l() {
            return u3.f.f20219e;
        }

        u3.f m() {
            return l();
        }

        u1 n(int i10, int i11, int i12, int i13) {
            return f10188b;
        }

        boolean o() {
            return false;
        }

        boolean p() {
            return false;
        }

        boolean q(int i10) {
            return true;
        }

        public void r(u3.f[] fVarArr) {
        }

        void s(u3.f fVar) {
        }

        void t(u1 u1Var) {
        }

        public void u(u3.f fVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class m {
        public static int a() {
            return 4;
        }

        public static int b() {
            return Uuid.SIZE_BITS;
        }

        public static int c() {
            return 8;
        }

        static int d(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i10);
        }

        public static int e() {
            return 32;
        }

        public static int f() {
            return 2;
        }

        public static int g() {
            return 1;
        }

        public static int h() {
            return 7;
        }

        public static int i() {
            return 16;
        }

        public static int j() {
            return 64;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class n {
        static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    } else {
                        // The DEX default branch skips unmapped mask bits (including 0x100).
                        iStatusBars = 0;
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f10157b = k.f10187q;
        } else {
            f10157b = l.f10188b;
        }
    }

    private u1(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f10158a = new k(this, windowInsets);
            return;
        }
        if (i10 >= 29) {
            this.f10158a = new j(this, windowInsets);
        } else if (i10 >= 28) {
            this.f10158a = new i(this, windowInsets);
        } else {
            this.f10158a = new h(this, windowInsets);
        }
    }

    static u3.f o(u3.f fVar, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, fVar.f20220a - i10);
        int iMax2 = Math.max(0, fVar.f20221b - i11);
        int iMax3 = Math.max(0, fVar.f20222c - i12);
        int iMax4 = Math.max(0, fVar.f20223d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? fVar : u3.f.b(iMax, iMax2, iMax3, iMax4);
    }

    public static u1 x(WindowInsets windowInsets) {
        return y(windowInsets, null);
    }

    public static u1 y(WindowInsets windowInsets, View view) {
        u1 u1Var = new u1((WindowInsets) e4.h.g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            u1Var.u(u0.J(view));
            u1Var.d(view.getRootView());
        }
        return u1Var;
    }

    public u1 a() {
        return this.f10158a.a();
    }

    public u1 b() {
        return this.f10158a.b();
    }

    public u1 c() {
        return this.f10158a.c();
    }

    void d(View view) {
        this.f10158a.d(view);
    }

    public r e() {
        return this.f10158a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u1) {
            return e4.c.a(this.f10158a, ((u1) obj).f10158a);
        }
        return false;
    }

    public u3.f f(int i10) {
        return this.f10158a.g(i10);
    }

    public u3.f g(int i10) {
        return this.f10158a.h(i10);
    }

    public u3.f h() {
        return this.f10158a.j();
    }

    public int hashCode() {
        l lVar = this.f10158a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    public int i() {
        return this.f10158a.l().f20223d;
    }

    public int j() {
        return this.f10158a.l().f20220a;
    }

    public int k() {
        return this.f10158a.l().f20222c;
    }

    public int l() {
        return this.f10158a.l().f20221b;
    }

    public u1 m(int i10, int i11, int i12, int i13) {
        return this.f10158a.n(i10, i11, i12, i13);
    }

    public u1 n(u3.f fVar) {
        return m(fVar.f20220a, fVar.f20221b, fVar.f20222c, fVar.f20223d);
    }

    public boolean p() {
        return this.f10158a.o();
    }

    public boolean q(int i10) {
        return this.f10158a.q(i10);
    }

    public u1 r(int i10, int i11, int i12, int i13) {
        return new b(this).d(u3.f.b(i10, i11, i12, i13)).a();
    }

    void s(u3.f[] fVarArr) {
        this.f10158a.r(fVarArr);
    }

    void t(u3.f fVar) {
        this.f10158a.s(fVar);
    }

    void u(u1 u1Var) {
        this.f10158a.t(u1Var);
    }

    void v(u3.f fVar) {
        this.f10158a.u(fVar);
    }

    public WindowInsets w() {
        l lVar = this.f10158a;
        if (lVar instanceof g) {
            return ((g) lVar).f10178c;
        }
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Field f10164e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static boolean f10165f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static Constructor f10166g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f10167h;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WindowInsets f10168c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private u3.f f10169d;

        c() {
            this.f10168c = i();
        }

        private static WindowInsets i() {
            if (!f10165f) {
                try {
                    f10164e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e10);
                }
                f10165f = true;
            }
            Field field = f10164e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e11);
                }
            }
            if (!f10167h) {
                try {
                    f10166g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e12);
                }
                f10167h = true;
            }
            Constructor constructor = f10166g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e13) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e13);
                }
            }
            return null;
        }

        @Override // f4.u1.f
        u1 b() {
            a();
            u1 u1VarX = u1.x(this.f10168c);
            u1VarX.s(this.f10172b);
            u1VarX.v(this.f10169d);
            return u1VarX;
        }

        @Override // f4.u1.f
        void e(u3.f fVar) {
            this.f10169d = fVar;
        }

        @Override // f4.u1.f
        void g(u3.f fVar) {
            WindowInsets windowInsets = this.f10168c;
            if (windowInsets != null) {
                this.f10168c = windowInsets.replaceSystemWindowInsets(fVar.f20220a, fVar.f20221b, fVar.f20222c, fVar.f20223d);
            }
        }

        c(u1 u1Var) {
            super(u1Var);
            this.f10168c = u1Var.w();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f10170c;

        d() {
            this.f10170c = c4.j.a();
        }

        @Override // f4.u1.f
        u1 b() {
            a();
            u1 u1VarX = u1.x(this.f10170c.build());
            u1VarX.s(this.f10172b);
            return u1VarX;
        }

        @Override // f4.u1.f
        void d(u3.f fVar) {
            this.f10170c.setMandatorySystemGestureInsets(fVar.e());
        }

        @Override // f4.u1.f
        void e(u3.f fVar) {
            this.f10170c.setStableInsets(fVar.e());
        }

        @Override // f4.u1.f
        void f(u3.f fVar) {
            this.f10170c.setSystemGestureInsets(fVar.e());
        }

        @Override // f4.u1.f
        void g(u3.f fVar) {
            this.f10170c.setSystemWindowInsets(fVar.e());
        }

        @Override // f4.u1.f
        void h(u3.f fVar) {
            this.f10170c.setTappableElementInsets(fVar.e());
        }

        d(u1 u1Var) {
            super(u1Var);
            WindowInsets.Builder builderA;
            WindowInsets windowInsetsW = u1Var.w();
            if (windowInsetsW != null) {
                builderA = a2.a(windowInsetsW);
            } else {
                builderA = c4.j.a();
            }
            this.f10170c = builderA;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class h extends g {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private u3.f f10183m;

        h(u1 u1Var, WindowInsets windowInsets) {
            super(u1Var, windowInsets);
            this.f10183m = null;
        }

        @Override // f4.u1.l
        u1 b() {
            return u1.x(this.f10178c.consumeStableInsets());
        }

        @Override // f4.u1.l
        u1 c() {
            return u1.x(this.f10178c.consumeSystemWindowInsets());
        }

        @Override // f4.u1.l
        final u3.f j() {
            if (this.f10183m == null) {
                this.f10183m = u3.f.b(this.f10178c.getStableInsetLeft(), this.f10178c.getStableInsetTop(), this.f10178c.getStableInsetRight(), this.f10178c.getStableInsetBottom());
            }
            return this.f10183m;
        }

        @Override // f4.u1.l
        boolean o() {
            return this.f10178c.isConsumed();
        }

        @Override // f4.u1.l
        public void u(u3.f fVar) {
            this.f10183m = fVar;
        }

        h(u1 u1Var, h hVar) {
            super(u1Var, hVar);
            this.f10183m = null;
            this.f10183m = hVar.f10183m;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class g extends l {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f10173h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static Method f10174i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static Class f10175j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static Field f10176k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static Field f10177l;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets f10178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private u3.f[] f10179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private u3.f f10180e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private u1 f10181f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        u3.f f10182g;

        g(u1 u1Var, WindowInsets windowInsets) {
            super(u1Var);
            this.f10180e = null;
            this.f10178c = windowInsets;
        }

        private static void A() {
            try {
                f10174i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f10175j = cls;
                f10176k = cls.getDeclaredField("mVisibleInsets");
                f10177l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f10176k.setAccessible(true);
                f10177l.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
            f10173h = true;
        }

        private u3.f v(int i10, boolean z10) {
            u3.f fVarA = u3.f.f20219e;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    fVarA = u3.f.a(fVarA, w(i11, z10));
                }
            }
            return fVarA;
        }

        private u3.f x() {
            u1 u1Var = this.f10181f;
            return u1Var != null ? u1Var.h() : u3.f.f20219e;
        }

        private u3.f y(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f10173h) {
                A();
            }
            Method method = f10174i;
            if (method != null && f10175j != null && f10176k != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f10176k.get(f10177l.get(objInvoke));
                    if (rect != null) {
                        return u3.f.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e10) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                }
            }
            return null;
        }

        @Override // f4.u1.l
        void d(View view) {
            u3.f fVarY = y(view);
            if (fVarY == null) {
                fVarY = u3.f.f20219e;
            }
            s(fVarY);
        }

        @Override // f4.u1.l
        void e(u1 u1Var) {
            u1Var.u(this.f10181f);
            u1Var.t(this.f10182g);
        }

        @Override // f4.u1.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f10182g, ((g) obj).f10182g);
            }
            return false;
        }

        @Override // f4.u1.l
        public u3.f g(int i10) {
            return v(i10, false);
        }

        @Override // f4.u1.l
        public u3.f h(int i10) {
            return v(i10, true);
        }

        @Override // f4.u1.l
        final u3.f l() {
            if (this.f10180e == null) {
                this.f10180e = u3.f.b(this.f10178c.getSystemWindowInsetLeft(), this.f10178c.getSystemWindowInsetTop(), this.f10178c.getSystemWindowInsetRight(), this.f10178c.getSystemWindowInsetBottom());
            }
            return this.f10180e;
        }

        @Override // f4.u1.l
        u1 n(int i10, int i11, int i12, int i13) {
            b bVar = new b(u1.x(this.f10178c));
            bVar.d(u1.o(l(), i10, i11, i12, i13));
            bVar.c(u1.o(j(), i10, i11, i12, i13));
            return bVar.a();
        }

        @Override // f4.u1.l
        boolean p() {
            return this.f10178c.isRound();
        }

        @Override // f4.u1.l
        boolean q(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0 && !z(i11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // f4.u1.l
        public void r(u3.f[] fVarArr) {
            this.f10179d = fVarArr;
        }

        @Override // f4.u1.l
        void s(u3.f fVar) {
            this.f10182g = fVar;
        }

        @Override // f4.u1.l
        void t(u1 u1Var) {
            this.f10181f = u1Var;
        }

        protected u3.f w(int i10, boolean z10) {
            u3.f fVarH;
            int i11;
            if (i10 == 1) {
                return z10 ? u3.f.b(0, Math.max(x().f20221b, l().f20221b), 0, 0) : u3.f.b(0, l().f20221b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    u3.f fVarX = x();
                    u3.f fVarJ = j();
                    return u3.f.b(Math.max(fVarX.f20220a, fVarJ.f20220a), 0, Math.max(fVarX.f20222c, fVarJ.f20222c), Math.max(fVarX.f20223d, fVarJ.f20223d));
                }
                u3.f fVarL = l();
                u1 u1Var = this.f10181f;
                fVarH = u1Var != null ? u1Var.h() : null;
                int iMin = fVarL.f20223d;
                if (fVarH != null) {
                    iMin = Math.min(iMin, fVarH.f20223d);
                }
                return u3.f.b(fVarL.f20220a, 0, fVarL.f20222c, iMin);
            }
            if (i10 != 8) {
                if (i10 == 16) {
                    return k();
                }
                if (i10 == 32) {
                    return i();
                }
                if (i10 == 64) {
                    return m();
                }
                if (i10 != 128) {
                    return u3.f.f20219e;
                }
                u1 u1Var2 = this.f10181f;
                r rVarE = u1Var2 != null ? u1Var2.e() : f();
                return rVarE != null ? u3.f.b(rVarE.c(), rVarE.e(), rVarE.d(), rVarE.b()) : u3.f.f20219e;
            }
            u3.f[] fVarArr = this.f10179d;
            fVarH = fVarArr != null ? fVarArr[m.d(8)] : null;
            if (fVarH != null) {
                return fVarH;
            }
            u3.f fVarL2 = l();
            u3.f fVarX2 = x();
            int i12 = fVarL2.f20223d;
            if (i12 > fVarX2.f20223d) {
                return u3.f.b(0, 0, 0, i12);
            }
            u3.f fVar = this.f10182g;
            return (fVar == null || fVar.equals(u3.f.f20219e) || (i11 = this.f10182g.f20223d) <= fVarX2.f20223d) ? u3.f.f20219e : u3.f.b(0, 0, 0, i11);
        }

        protected boolean z(int i10) {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    return false;
                }
                if (i10 != 8 && i10 != 128) {
                    return true;
                }
            }
            return !w(i10, false).equals(u3.f.f20219e);
        }

        g(u1 u1Var, g gVar) {
            this(u1Var, new WindowInsets(gVar.f10178c));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class j extends i {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private u3.f f10184n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private u3.f f10185o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private u3.f f10186p;

        j(u1 u1Var, WindowInsets windowInsets) {
            super(u1Var, windowInsets);
            this.f10184n = null;
            this.f10185o = null;
            this.f10186p = null;
        }

        @Override // f4.u1.l
        u3.f i() {
            if (this.f10185o == null) {
                this.f10185o = u3.f.d(this.f10178c.getMandatorySystemGestureInsets());
            }
            return this.f10185o;
        }

        @Override // f4.u1.l
        u3.f k() {
            if (this.f10184n == null) {
                this.f10184n = u3.f.d(this.f10178c.getSystemGestureInsets());
            }
            return this.f10184n;
        }

        @Override // f4.u1.l
        u3.f m() {
            if (this.f10186p == null) {
                this.f10186p = u3.f.d(this.f10178c.getTappableElementInsets());
            }
            return this.f10186p;
        }

        @Override // f4.u1.g, f4.u1.l
        u1 n(int i10, int i11, int i12, int i13) {
            return u1.x(this.f10178c.inset(i10, i11, i12, i13));
        }

        @Override // f4.u1.h, f4.u1.l
        public void u(u3.f fVar) {
        }

        j(u1 u1Var, j jVar) {
            super(u1Var, jVar);
            this.f10184n = null;
            this.f10185o = null;
            this.f10186p = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f10163a;

        public b() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                this.f10163a = new e();
            } else if (i10 >= 29) {
                this.f10163a = new d();
            } else {
                this.f10163a = new c();
            }
        }

        public u1 a() {
            return this.f10163a.b();
        }

        public b b(int i10, u3.f fVar) {
            this.f10163a.c(i10, fVar);
            return this;
        }

        public b c(u3.f fVar) {
            this.f10163a.e(fVar);
            return this;
        }

        public b d(u3.f fVar) {
            this.f10163a.g(fVar);
            return this;
        }

        public b(u1 u1Var) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                this.f10163a = new e(u1Var);
            } else if (i10 >= 29) {
                this.f10163a = new d(u1Var);
            } else {
                this.f10163a = new c(u1Var);
            }
        }
    }

    public u1(u1 u1Var) {
        if (u1Var != null) {
            l lVar = u1Var.f10158a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30 && (lVar instanceof k)) {
                this.f10158a = new k(this, (k) lVar);
            } else if (i10 >= 29 && (lVar instanceof j)) {
                this.f10158a = new j(this, (j) lVar);
            } else if (i10 >= 28 && (lVar instanceof i)) {
                this.f10158a = new i(this, (i) lVar);
            } else if (lVar instanceof h) {
                this.f10158a = new h(this, (h) lVar);
            } else if (lVar instanceof g) {
                this.f10158a = new g(this, (g) lVar);
            } else {
                this.f10158a = new l(this);
            }
            lVar.e(this);
            return;
        }
        this.f10158a = new l(this);
    }
}
