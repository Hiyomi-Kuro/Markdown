package z;

import h1.l;

import android.view.View;
import android.view.WindowInsets;
import f4.u1;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_k1_395df8 {
    private static boolean A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f24132x = new a(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f24133y = 8;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final WeakHashMap f24134z = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f24135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f24136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f24137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f24138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f24139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f24140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f24141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f24142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f24143i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final h1 f24144j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final i1 f24145k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final i1 f24146l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final i1 f24147m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final h1 f24148n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final h1 f24149o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final h1 f24150p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h1 f24151q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final h1 f24152r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final h1 f24153s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final h1 f24154t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f24155u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f24156v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final c0 f24157w;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: z.k1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0412a implements x0.__NativeAlias_x0_2c7c1a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ __NativeAlias_k1_395df8 f24158a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f24159b;

            public C0412a(__NativeAlias_k1_395df8 k1Var, View view) {
                this.f24158a = k1Var;
                this.f24159b = view;
            }


            public void a() {
                this.f24158a.b(this.f24159b);
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x0.__NativeAlias_x0_2c7c1a e(__NativeAlias_k1_395df8 k1Var, View view, x0.__NativeAlias_y0_2c7c1a y0Var) {
            k1Var.f(view);
            return new C0412a(k1Var, view);
        }

        private final __NativeAlias_k1_395df8 f(View view) {
            __NativeAlias_k1_395df8 k1Var;
            synchronized (__NativeAlias_k1_395df8.f24134z) {
                try {
                    WeakHashMap weakHashMap = __NativeAlias_k1_395df8.f24134z;
                    Object obj = weakHashMap.get(view);
                    Object obj2 = obj;
                    if (obj == null) {
                        __NativeAlias_k1_395df8 k1Var2 = new __NativeAlias_k1_395df8(null, view, null);
                        weakHashMap.put(view, k1Var2);
                        obj2 = k1Var2;
                    }
                    k1Var = (__NativeAlias_k1_395df8) obj2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return k1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final b g(u1 u1Var, int i10, String str) {
            b bVar = new b(i10, str);
            if (u1Var != null) {
                bVar.h(u1Var, i10);
            }
            return bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final h1 h(u1 u1Var, int i10, String str) {
            u3.f fVarG;
            if (u1Var == null || (fVarG = u1Var.g(i10)) == null) {
                fVarG = u3.f.f20219e;
            }
            return p1.a(fVarG, str);
        }

        public final __NativeAlias_k1_395df8 d(x0.o oVar, int i10) {
            if (x0.y.L()) {
                x0.y.U(-1366542614, i10, -1, "androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current (WindowInsets.android.kt:549)");
            }
            final View view = (View) oVar.A(androidx.compose.ui.platform.r0.k());
            final __NativeAlias_k1_395df8 k1VarF = f(view);
            boolean zL = oVar.l(k1VarF) | oVar.l(view);
            Object objG = oVar.g();
            if (zL || objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: z.j1
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return __NativeAlias_k1_395df8.a.e(k1VarF, view, (x0.__NativeAlias_y0_2c7c1a) obj);
                    }
                };
                oVar.L(objG);
            }
            x0.b1.b(k1VarF, (l9.l) objG, oVar, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
            return k1VarF;
        }

        private a() {
        }
    }

    public /* synthetic */ __NativeAlias_k1_395df8(u1 u1Var, View view, m9.k kVar) {
        this(u1Var, view);
    }

    public static /* synthetic */ void h(__NativeAlias_k1_395df8 k1Var, u1 u1Var, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        k1Var.g(u1Var, i10);
    }

    public final void b(View view) {
        int i10 = this.f24156v - 1;
        this.f24156v = i10;
        if (i10 == 0) {
            f4.u0.C0(view, null);
            f4.u0.H0(view, null);
            view.removeOnAttachStateChangeListener(this.f24157w);
        }
    }

    public final boolean c() {
        return this.f24155u;
    }

    public final b d() {
        return this.f24136b;
    }

    public final b e() {
        return this.f24141g;
    }

    public final void f(View view) {
        if (this.f24156v == 0) {
            f4.u0.C0(view, this.f24157w);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(this.f24157w);
            f4.u0.H0(view, this.f24157w);
        }
        this.f24156v++;
    }

    public final void g(u1 u1Var, int i10) {
        if (A) {
            WindowInsets windowInsetsW = u1Var.w();
            m9.t.b(windowInsetsW);
            u1Var = u1.x(windowInsetsW);
        }
        this.f24135a.h(u1Var, i10);
        this.f24137c.h(u1Var, i10);
        this.f24136b.h(u1Var, i10);
        this.f24139e.h(u1Var, i10);
        this.f24140f.h(u1Var, i10);
        this.f24141g.h(u1Var, i10);
        this.f24142h.h(u1Var, i10);
        this.f24143i.h(u1Var, i10);
        this.f24138d.h(u1Var, i10);
        if (i10 == 0) {
            this.f24148n.f(p1.d(u1Var.g(u1.m.a())));
            this.f24149o.f(p1.d(u1Var.g(u1.m.f())));
            this.f24150p.f(p1.d(u1Var.g(u1.m.g())));
            this.f24151q.f(p1.d(u1Var.g(u1.m.h())));
            this.f24152r.f(p1.d(u1Var.g(u1.m.j())));
            f4.r rVarE = u1Var.e();
            if (rVarE != null) {
                this.f24144j.f(p1.d(rVarE.f()));
            }
        }
        l.f11412e.m();
    }

    public final void i(u1 u1Var) {
        this.f24154t.f(p1.d(u1Var.f(u1.m.c())));
    }

    public final void j(u1 u1Var) {
        this.f24153s.f(p1.d(u1Var.f(u1.m.c())));
    }

    private __NativeAlias_k1_395df8(u1 u1Var, View view) {
        f4.r rVarE;
        u3.f fVarF;
        a aVar = f24132x;
        this.f24135a = aVar.g(u1Var, u1.m.a(), "captionBar");
        b bVarG = aVar.g(u1Var, u1.m.b(), "displayCutout");
        this.f24136b = bVarG;
        b bVarG2 = aVar.g(u1Var, u1.m.c(), "ime");
        this.f24137c = bVarG2;
        b bVarG3 = aVar.g(u1Var, u1.m.e(), "mandatorySystemGestures");
        this.f24138d = bVarG3;
        this.f24139e = aVar.g(u1Var, u1.m.f(), "navigationBars");
        this.f24140f = aVar.g(u1Var, u1.m.g(), "statusBars");
        b bVarG4 = aVar.g(u1Var, u1.m.h(), "systemBars");
        this.f24141g = bVarG4;
        b bVarG5 = aVar.g(u1Var, u1.m.i(), "systemGestures");
        this.f24142h = bVarG5;
        b bVarG6 = aVar.g(u1Var, u1.m.j(), "tappableElement");
        this.f24143i = bVarG6;
        h1 h1VarA = p1.a((u1Var == null || (rVarE = u1Var.e()) == null || (fVarF = rVarE.f()) == null) ? u3.f.f20219e : fVarF, "waterfall");
        this.f24144j = h1VarA;
        i1 i1VarG = l1.g(l1.g(bVarG4, bVarG2), bVarG);
        this.f24145k = i1VarG;
        i1 i1VarG2 = l1.g(l1.g(l1.g(bVarG6, bVarG3), bVarG5), h1VarA);
        this.f24146l = i1VarG2;
        this.f24147m = l1.g(i1VarG, i1VarG2);
        this.f24148n = aVar.h(u1Var, u1.m.a(), "captionBarIgnoringVisibility");
        this.f24149o = aVar.h(u1Var, u1.m.f(), "navigationBarsIgnoringVisibility");
        this.f24150p = aVar.h(u1Var, u1.m.g(), "statusBarsIgnoringVisibility");
        this.f24151q = aVar.h(u1Var, u1.m.h(), "systemBarsIgnoringVisibility");
        this.f24152r = aVar.h(u1Var, u1.m.j(), "tappableElementIgnoringVisibility");
        this.f24153s = aVar.h(u1Var, u1.m.c(), "imeAnimationTarget");
        this.f24154t = aVar.h(u1Var, u1.m.c(), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(k1.s.I) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f24155u = bool != null ? bool.booleanValue() : !u.f24224b;
        this.f24157w = new c0(this);
    }
}
