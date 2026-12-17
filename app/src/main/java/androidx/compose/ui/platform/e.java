package androidx.compose.ui.platform;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static e f2853h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t2.s2 f2856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q2.r f2857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Rect f2858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f2851f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f2852g = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final e3.i f2854i = e3.i.Rtl;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final e3.i f2855j = e3.i.Ltr;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final e a() {
            if (e.f2853h == null) {
                e.f2853h = new e(null);
            }
            e eVar = e.f2853h;
            m9.t.c(eVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
            return eVar;
        }

        private a() {
        }
    }

    public /* synthetic */ e(m9.k kVar) {
        this();
    }

    private final int i(int i10, e3.i iVar) {
        t2.s2 s2Var = this.f2856c;
        t2.s2 s2Var2 = null;
        if (s2Var == null) {
            m9.t.r("layoutResult");
            s2Var = null;
        }
        int iU = s2Var.u(i10);
        t2.s2 s2Var3 = this.f2856c;
        if (s2Var3 == null) {
            m9.t.r("layoutResult");
            s2Var3 = null;
        }
        if (iVar != s2Var3.y(iU)) {
            t2.s2 s2Var4 = this.f2856c;
            if (s2Var4 == null) {
                m9.t.r("layoutResult");
            } else {
                s2Var2 = s2Var4;
            }
            return s2Var2.u(i10);
        }
        t2.s2 s2Var5 = this.f2856c;
        if (s2Var5 == null) {
            m9.t.r("layoutResult");
            s2Var5 = null;
        }
        return t2.s2.p(s2Var5, i10, false, 2, null) - 1;
    }

    @Override // androidx.compose.ui.platform.g
    public int[] a(int i10) {
        int iN;
        t2.s2 s2Var = null;
        if (d().length() <= 0 || i10 >= d().length()) {
            return null;
        }
        try {
            q2.r rVar = this.f2857d;
            if (rVar == null) {
                m9.t.r("node");
                rVar = null;
            }
            q1.g gVarK = rVar.k();
            int iRound = Math.round(gVarK.e() - gVarK.k());
            int iE = s9.g.e(0, i10);
            t2.s2 s2Var2 = this.f2856c;
            if (s2Var2 == null) {
                m9.t.r("layoutResult");
                s2Var2 = null;
            }
            int iQ = s2Var2.q(iE);
            t2.s2 s2Var3 = this.f2856c;
            if (s2Var3 == null) {
                m9.t.r("layoutResult");
                s2Var3 = null;
            }
            float fV = s2Var3.v(iQ) + iRound;
            t2.s2 s2Var4 = this.f2856c;
            if (s2Var4 == null) {
                m9.t.r("layoutResult");
                s2Var4 = null;
            }
            t2.s2 s2Var5 = this.f2856c;
            if (s2Var5 == null) {
                m9.t.r("layoutResult");
                s2Var5 = null;
            }
            if (fV < s2Var4.v(s2Var5.n() - 1)) {
                t2.s2 s2Var6 = this.f2856c;
                if (s2Var6 == null) {
                    m9.t.r("layoutResult");
                } else {
                    s2Var = s2Var6;
                }
                iN = s2Var.r(fV);
            } else {
                t2.s2 s2Var7 = this.f2856c;
                if (s2Var7 == null) {
                    m9.t.r("layoutResult");
                } else {
                    s2Var = s2Var7;
                }
                iN = s2Var.n();
            }
            return c(iE, i(iN - 1, f2855j) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // androidx.compose.ui.platform.g
    public int[] b(int i10) {
        int iR;
        t2.s2 s2Var = null;
        if (d().length() <= 0 || i10 <= 0) {
            return null;
        }
        try {
            q2.r rVar = this.f2857d;
            if (rVar == null) {
                m9.t.r("node");
                rVar = null;
            }
            q1.g gVarK = rVar.k();
            int iRound = Math.round(gVarK.e() - gVarK.k());
            int iH = s9.g.h(d().length(), i10);
            t2.s2 s2Var2 = this.f2856c;
            if (s2Var2 == null) {
                m9.t.r("layoutResult");
                s2Var2 = null;
            }
            int iQ = s2Var2.q(iH);
            t2.s2 s2Var3 = this.f2856c;
            if (s2Var3 == null) {
                m9.t.r("layoutResult");
                s2Var3 = null;
            }
            float fV = s2Var3.v(iQ) - iRound;
            if (fV > 0.0f) {
                t2.s2 s2Var4 = this.f2856c;
                if (s2Var4 == null) {
                    m9.t.r("layoutResult");
                } else {
                    s2Var = s2Var4;
                }
                iR = s2Var.r(fV);
            } else {
                iR = 0;
            }
            if (iH == d().length() && iR < iQ) {
                iR++;
            }
            return c(i(iR, f2854i), iH);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final void j(String str, t2.s2 s2Var, q2.r rVar) {
        f(str);
        this.f2856c = s2Var;
        this.f2857d = rVar;
    }

    private e() {
        this.f2858e = new Rect();
    }
}
