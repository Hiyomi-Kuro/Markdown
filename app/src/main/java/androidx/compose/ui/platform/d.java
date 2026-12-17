package androidx.compose.ui.platform;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static d f2837f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t2.s2 f2840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f2835d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f2836e = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final e3.i f2838g = e3.i.Rtl;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final e3.i f2839h = e3.i.Ltr;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final d a() {
            if (d.f2837f == null) {
                d.f2837f = new d(null);
            }
            d dVar = d.f2837f;
            m9.t.c(dVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
            return dVar;
        }

        private a() {
        }
    }

    public /* synthetic */ d(m9.k kVar) {
        this();
    }

    private final int i(int i10, e3.i iVar) {
        t2.s2 s2Var = this.f2840c;
        t2.s2 s2Var2 = null;
        if (s2Var == null) {
            m9.t.r("layoutResult");
            s2Var = null;
        }
        int iU = s2Var.u(i10);
        t2.s2 s2Var3 = this.f2840c;
        if (s2Var3 == null) {
            m9.t.r("layoutResult");
            s2Var3 = null;
        }
        if (iVar != s2Var3.y(iU)) {
            t2.s2 s2Var4 = this.f2840c;
            if (s2Var4 == null) {
                m9.t.r("layoutResult");
            } else {
                s2Var2 = s2Var4;
            }
            return s2Var2.u(i10);
        }
        t2.s2 s2Var5 = this.f2840c;
        if (s2Var5 == null) {
            m9.t.r("layoutResult");
            s2Var5 = null;
        }
        return t2.s2.p(s2Var5, i10, false, 2, null) - 1;
    }

    @Override // androidx.compose.ui.platform.g
    public int[] a(int i10) {
        int iQ;
        if (d().length() <= 0 || i10 >= d().length()) {
            return null;
        }
        if (i10 < 0) {
            t2.s2 s2Var = this.f2840c;
            if (s2Var == null) {
                m9.t.r("layoutResult");
                s2Var = null;
            }
            iQ = s2Var.q(0);
        } else {
            t2.s2 s2Var2 = this.f2840c;
            if (s2Var2 == null) {
                m9.t.r("layoutResult");
                s2Var2 = null;
            }
            int iQ2 = s2Var2.q(i10);
            iQ = i(iQ2, f2838g) == i10 ? iQ2 : iQ2 + 1;
        }
        t2.s2 s2Var3 = this.f2840c;
        if (s2Var3 == null) {
            m9.t.r("layoutResult");
            s2Var3 = null;
        }
        if (iQ >= s2Var3.n()) {
            return null;
        }
        return c(i(iQ, f2838g), i(iQ, f2839h) + 1);
    }

    @Override // androidx.compose.ui.platform.g
    public int[] b(int i10) {
        int iQ;
        if (d().length() <= 0 || i10 <= 0) {
            return null;
        }
        if (i10 > d().length()) {
            t2.s2 s2Var = this.f2840c;
            if (s2Var == null) {
                m9.t.r("layoutResult");
                s2Var = null;
            }
            iQ = s2Var.q(d().length());
        } else {
            t2.s2 s2Var2 = this.f2840c;
            if (s2Var2 == null) {
                m9.t.r("layoutResult");
                s2Var2 = null;
            }
            int iQ2 = s2Var2.q(i10);
            iQ = i(iQ2, f2839h) + 1 == i10 ? iQ2 : iQ2 - 1;
        }
        if (iQ < 0) {
            return null;
        }
        return c(i(iQ, f2838g), i(iQ, f2839h) + 1);
    }

    public final void j(String str, t2.s2 s2Var) {
        f(str);
        this.f2840c = s2Var;
    }

    private d() {
    }
}
