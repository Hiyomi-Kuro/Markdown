package f4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f10066a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class b {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        WindowInsets f10069p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f10070q;

        public b(int i10) {
            this.f10070q = i10;
        }

        public final int b() {
            return this.f10070q;
        }

        public void c(h1 h1Var) {
        }

        public void d(h1 h1Var) {
        }

        public abstract u1 e(u1 u1Var, List list);

        public a f(h1 h1Var, a aVar) {
            return aVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Interpolator f10071f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Interpolator f10072g = new o5.a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Interpolator f10073h = new DecelerateInterpolator();

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final h1.b f10074a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private u1 f10075b;

            /* JADX INFO: renamed from: f4.h1$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            class C0174a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ h1 f10076a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ u1 f10077b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ u1 f10078c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ int f10079d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ View f10080e;

                C0174a(h1 h1Var, u1 u1Var, u1 u1Var2, int i10, View view) {
                    this.f10076a = h1Var;
                    this.f10077b = u1Var;
                    this.f10078c = u1Var2;
                    this.f10079d = i10;
                    this.f10080e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f10076a.f(valueAnimator.getAnimatedFraction());
                    c.l(this.f10080e, c.p(this.f10077b, this.f10078c, this.f10076a.c(), this.f10079d), Collections.singletonList(this.f10076a));
                }
            }

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ h1 f10082a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f10083b;

                b(h1 h1Var, View view) {
                    this.f10082a = h1Var;
                    this.f10083b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f10082a.f(1.0f);
                    h1.c.j(this.f10083b, this.f10082a);
                }
            }

            /* JADX INFO: renamed from: f4.h1$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            class RunnableC0175c implements Runnable {

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ View f10085p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ h1 f10086q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ h1.a f10087r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ ValueAnimator f10088s;

                RunnableC0175c(View view, h1 h1Var, h1.a aVar, ValueAnimator valueAnimator) {
                    this.f10085p = view;
                    this.f10086q = h1Var;
                    this.f10087r = aVar;
                    this.f10088s = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.m(this.f10085p, this.f10086q, this.f10087r);
                    this.f10088s.start();
                }
            }

            a(View view, h1.b bVar) {
                this.f10074a = bVar;
                u1 u1VarJ = u0.J(view);
                this.f10075b = u1VarJ != null ? new u1.b(u1VarJ).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f10075b = u1.y(windowInsets, view);
                    return c.n(view, windowInsets);
                }
                u1 u1VarY = u1.y(windowInsets, view);
                if (this.f10075b == null) {
                    this.f10075b = u0.J(view);
                }
                if (this.f10075b == null) {
                    this.f10075b = u1VarY;
                    return c.n(view, windowInsets);
                }
                h1.b bVarO = c.o(view);
                if (bVarO != null && Objects.equals(bVarO.f10069p, windowInsets)) {
                    return c.n(view, windowInsets);
                }
                int iF = c.f(u1VarY, this.f10075b);
                if (iF == 0) {
                    return c.n(view, windowInsets);
                }
                u1 u1Var = this.f10075b;
                h1 h1Var = new h1(iF, c.h(iF, u1VarY, u1Var), 160L);
                h1Var.f(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(h1Var.b());
                h1.a aVarG = c.g(u1VarY, u1Var, iF);
                c.k(view, h1Var, windowInsets, false);
                duration.addUpdateListener(new C0174a(h1Var, u1VarY, u1Var, iF, view));
                duration.addListener(new b(h1Var, view));
                i0.a(view, new RunnableC0175c(view, h1Var, aVarG, duration));
                this.f10075b = u1VarY;
                return c.n(view, windowInsets);
            }
        }

        c(int i10, Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        static int f(u1 u1Var, u1 u1Var2) {
            int i10 = 0;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if (!u1Var.f(i11).equals(u1Var2.f(i11))) {
                    i10 |= i11;
                }
            }
            return i10;
        }

        static h1.a g(u1 u1Var, u1 u1Var2, int i10) {
            u3.f fVarF = u1Var.f(i10);
            u3.f fVarF2 = u1Var2.f(i10);
            return new h1.a(u3.f.b(Math.min(fVarF.f20220a, fVarF2.f20220a), Math.min(fVarF.f20221b, fVarF2.f20221b), Math.min(fVarF.f20222c, fVarF2.f20222c), Math.min(fVarF.f20223d, fVarF2.f20223d)), u3.f.b(Math.max(fVarF.f20220a, fVarF2.f20220a), Math.max(fVarF.f20221b, fVarF2.f20221b), Math.max(fVarF.f20222c, fVarF2.f20222c), Math.max(fVarF.f20223d, fVarF2.f20223d)));
        }

        static Interpolator h(int i10, u1 u1Var, u1 u1Var2) {
            if ((i10 & 8) != 0) {
                return u1Var.f(u1.m.c()).f20223d > u1Var2.f(u1.m.c()).f20223d ? f10071f : f10072g;
            }
            return f10073h;
        }

        private static View.OnApplyWindowInsetsListener i(View view, b bVar) {
            return new a(view, bVar);
        }

        static void j(View view, h1 h1Var) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.c(h1Var);
                if (bVarO.b() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    j(viewGroup.getChildAt(i10), h1Var);
                }
            }
        }

        static void k(View view, h1 h1Var, WindowInsets windowInsets, boolean z10) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.f10069p = windowInsets;
                if (!z10) {
                    bVarO.d(h1Var);
                    z10 = bVarO.b() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    k(viewGroup.getChildAt(i10), h1Var, windowInsets, z10);
                }
            }
        }

        static void l(View view, u1 u1Var, List list) {
            b bVarO = o(view);
            if (bVarO != null) {
                u1Var = bVarO.e(u1Var, list);
                if (bVarO.b() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    l(viewGroup.getChildAt(i10), u1Var, list);
                }
            }
        }

        static void m(View view, h1 h1Var, h1.a aVar) {
            b bVarO = o(view);
            if (bVarO != null) {
                bVarO.f(h1Var, aVar);
                if (bVarO.b() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m(viewGroup.getChildAt(i10), h1Var, aVar);
                }
            }
        }

        static WindowInsets n(View view, WindowInsets windowInsets) {
            return view.getTag(p3.b.L) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b o(View view) {
            Object tag = view.getTag(p3.b.S);
            if (tag instanceof a) {
                return ((a) tag).f10074a;
            }
            return null;
        }

        static u1 p(u1 u1Var, u1 u1Var2, float f10, int i10) {
            u1.b bVar = new u1.b(u1Var);
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    bVar.b(i11, u1Var.f(i11));
                } else {
                    u3.f fVarF = u1Var.f(i11);
                    u3.f fVarF2 = u1Var2.f(i11);
                    float f11 = 1.0f - f10;
                    bVar.b(i11, u1.o(fVarF, (int) (((double) ((fVarF.f20220a - fVarF2.f20220a) * f11)) + 0.5d), (int) (((double) ((fVarF.f20221b - fVarF2.f20221b) * f11)) + 0.5d), (int) (((double) ((fVarF.f20222c - fVarF2.f20222c) * f11)) + 0.5d), (int) (((double) ((fVarF.f20223d - fVarF2.f20223d) * f11)) + 0.5d)));
                }
            }
            return bVar.a();
        }

        static void q(View view, b bVar) {
            Object tag = view.getTag(p3.b.L);
            if (bVar == null) {
                view.setTag(p3.b.S, null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerI = i(view, bVar);
            view.setTag(p3.b.S, onApplyWindowInsetsListenerI);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerI);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f10096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Interpolator f10097c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f10098d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f10099e;

        e(int i10, Interpolator interpolator, long j10) {
            this.f10095a = i10;
            this.f10097c = interpolator;
            this.f10098d = j10;
        }

        public float a() {
            return this.f10099e;
        }

        public long b() {
            return this.f10098d;
        }

        public float c() {
            Interpolator interpolator = this.f10097c;
            return interpolator != null ? interpolator.getInterpolation(this.f10096b) : this.f10096b;
        }

        public int d() {
            return this.f10095a;
        }

        public void e(float f10) {
            this.f10096b = f10;
        }
    }

    public h1(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f10066a = new d(i10, interpolator, j10);
        } else {
            this.f10066a = new c(i10, interpolator, j10);
        }
    }

    static void e(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.i(view, bVar);
        } else {
            c.q(view, bVar);
        }
    }

    static h1 g(WindowInsetsAnimation windowInsetsAnimation) {
        return new h1(windowInsetsAnimation);
    }

    public float a() {
        return this.f10066a.a();
    }

    public long b() {
        return this.f10066a.b();
    }

    public float c() {
        return this.f10066a.c();
    }

    public int d() {
        return this.f10066a.d();
    }

    public void f(float f10) {
        this.f10066a.e(f10);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final WindowInsetsAnimation f10090f;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static class a extends WindowInsetsAnimation.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f10091a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List f10092b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ArrayList f10093c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final HashMap f10094d;

            a(b bVar) {
                super(bVar.b());
                this.f10094d = new HashMap();
                this.f10091a = bVar;
            }

            private h1 a(WindowInsetsAnimation windowInsetsAnimation) {
                h1 h1Var = (h1) this.f10094d.get(windowInsetsAnimation);
                if (h1Var != null) {
                    return h1Var;
                }
                h1 h1VarG = h1.g(windowInsetsAnimation);
                this.f10094d.put(windowInsetsAnimation, h1VarG);
                return h1VarG;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f10091a.c(a(windowInsetsAnimation));
                this.f10094d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f10091a.d(a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.f10093c;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.f10093c = arrayList2;
                    this.f10092b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationA = s1.a(list.get(size));
                    h1 h1VarA = a(windowInsetsAnimationA);
                    h1VarA.f(windowInsetsAnimationA.getFraction());
                    this.f10093c.add(h1VarA);
                }
                return this.f10091a.e(u1.x(windowInsets), this.f10092b).w();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f10091a.f(a(windowInsetsAnimation), h1.a.d(bounds)).c();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f10090f = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds f(f4.h1.a aVar) {
            r1.a();
            return q1.a(aVar.a().e(), aVar.b().e());
        }

        public static u3.f g(WindowInsetsAnimation.Bounds bounds) {
            return u3.f.d(bounds.getUpperBound());
        }

        public static u3.f h(WindowInsetsAnimation.Bounds bounds) {
            return u3.f.d(bounds.getLowerBound());
        }

        public static void i(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // f4.h1.e
        public long b() {
            return this.f10090f.getDurationMillis();
        }

        @Override // f4.h1.e
        public float c() {
            return this.f10090f.getInterpolatedFraction();
        }

        @Override // f4.h1.e
        public int d() {
            return this.f10090f.getTypeMask();
        }

        @Override // f4.h1.e
        public void e(float f10) {
            this.f10090f.setFraction(f10);
        }

        d(int i10, Interpolator interpolator, long j10) {
            this(p1.a(i10, interpolator, j10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u3.f f10067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u3.f f10068b;

        public a(u3.f fVar, u3.f fVar2) {
            this.f10067a = fVar;
            this.f10068b = fVar2;
        }

        public static a d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public u3.f a() {
            return this.f10067a;
        }

        public u3.f b() {
            return this.f10068b;
        }

        public WindowInsetsAnimation.Bounds c() {
            return d.f(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f10067a + " upper=" + this.f10068b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f10067a = d.h(bounds);
            this.f10068b = d.g(bounds);
        }
    }

    private h1(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f10066a = new d(windowInsetsAnimation);
        }
    }
}
