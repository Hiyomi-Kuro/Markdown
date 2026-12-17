package z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f24191a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f24192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f24193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f24194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f24195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f24196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f24197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f24198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f24199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f24200j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f24201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f24202l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f24203m;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return o1.f24192b;
        }

        public final int b() {
            return o1.f24194d;
        }

        public final int c() {
            return o1.f24193c;
        }

        public final int d() {
            return o1.f24195e;
        }

        public final int e() {
            return o1.f24199i;
        }

        public final int f() {
            return o1.f24202l;
        }

        public final int g() {
            return o1.f24198h;
        }

        private a() {
        }
    }

    static {
        int iH = h(8);
        f24192b = iH;
        int iH2 = h(4);
        f24193c = iH2;
        int iH3 = h(2);
        f24194d = iH3;
        int iH4 = h(1);
        f24195e = iH4;
        f24196f = l(iH, iH4);
        f24197g = l(iH2, iH3);
        int iH5 = h(16);
        f24198h = iH5;
        int iH6 = h(32);
        f24199i = iH6;
        int iL = l(iH, iH3);
        f24200j = iL;
        int iL2 = l(iH2, iH4);
        f24201k = iL2;
        f24202l = l(iL, iL2);
        f24203m = l(iH5, iH6);
    }

    private static int h(int i10) {
        return i10;
    }

    public static final boolean i(int i10, int i11) {
        return i10 == i11;
    }

    public static final boolean j(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public static int k(int i10) {
        return i10;
    }

    public static final int l(int i10, int i11) {
        return h(i10 | i11);
    }

    public static String m(int i10) {
        return "WindowInsetsSides(" + n(i10) + ')';
    }

    private static final String n(int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = f24196f;
        if ((i10 & i11) == i11) {
            o(sb2, "Start");
        }
        int i12 = f24200j;
        if ((i10 & i12) == i12) {
            o(sb2, "Left");
        }
        int i13 = f24198h;
        if ((i10 & i13) == i13) {
            o(sb2, "Top");
        }
        int i14 = f24197g;
        if ((i10 & i14) == i14) {
            o(sb2, "End");
        }
        int i15 = f24201k;
        if ((i10 & i15) == i15) {
            o(sb2, "Right");
        }
        int i16 = f24199i;
        if ((i10 & i16) == i16) {
            o(sb2, "Bottom");
        }
        String string = sb2.toString();
        m9.t.d(string, "toString(...)");
        return string;
    }

    private static final void o(StringBuilder sb2, String str) {
        if (sb2.length() > 0) {
            sb2.append('+');
        }
        sb2.append(str);
    }
}
