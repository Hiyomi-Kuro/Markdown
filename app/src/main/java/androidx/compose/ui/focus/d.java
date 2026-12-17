package androidx.compose.ui.focus;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2344b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2345c = j(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2346d = j(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f2347e = j(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f2348f = j(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f2349g = j(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f2350h = j(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f2351i = j(7);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f2352j = j(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2353a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return d.f2350h;
        }

        public final int b() {
            return d.f2351i;
        }

        public final int c() {
            return d.f2352j;
        }

        public final int d() {
            return d.f2347e;
        }

        public final int e() {
            return d.f2345c;
        }

        public final int f() {
            return d.f2346d;
        }

        public final int g() {
            return d.f2348f;
        }

        public final int h() {
            return d.f2349g;
        }

        private a() {
        }
    }

    private /* synthetic */ d(int i10) {
        this.f2353a = i10;
    }

    public static final /* synthetic */ d i(int i10) {
        return new d(i10);
    }

    public static int j(int i10) {
        return i10;
    }

    public static boolean k(int i10, Object obj) {
        return (obj instanceof d) && i10 == ((d) obj).o();
    }

    public static final boolean l(int i10, int i11) {
        return i10 == i11;
    }

    public static int m(int i10) {
        return i10;
    }

    public static String n(int i10) {
        if (l(i10, f2345c)) {
            return "Next";
        }
        if (l(i10, f2346d)) {
            return "Previous";
        }
        if (l(i10, f2347e)) {
            return "Left";
        }
        if (l(i10, f2348f)) {
            return "Right";
        }
        if (l(i10, f2349g)) {
            return "Up";
        }
        if (l(i10, f2350h)) {
            return "Down";
        }
        if (l(i10, f2351i)) {
            return "Enter";
        }
        return l(i10, f2352j) ? "Exit" : "Invalid FocusDirection";
    }

    public boolean equals(Object obj) {
        return k(this.f2353a, obj);
    }

    public int hashCode() {
        return m(this.f2353a);
    }

    public final /* synthetic */ int o() {
        return this.f2353a;
    }

    public String toString() {
        return n(this.f2353a);
    }
}
