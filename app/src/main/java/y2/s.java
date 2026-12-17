package y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f23512b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f23513c = k(-1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f23514d = k(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f23515e = k(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f23516f = k(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f23517g = k(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f23518h = k(4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f23519i = k(5);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f23520j = k(6);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f23521k = k(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23522a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return s.f23514d;
        }

        public final int b() {
            return s.f23521k;
        }

        public final int c() {
            return s.f23516f;
        }

        public final int d() {
            return s.f23520j;
        }

        public final int e() {
            return s.f23515e;
        }

        public final int f() {
            return s.f23519i;
        }

        public final int g() {
            return s.f23517g;
        }

        public final int h() {
            return s.f23518h;
        }

        public final int i() {
            return s.f23513c;
        }

        private a() {
        }
    }

    private /* synthetic */ s(int i10) {
        this.f23522a = i10;
    }

    public static final /* synthetic */ s j(int i10) {
        return new s(i10);
    }

    private static int k(int i10) {
        return i10;
    }

    public static boolean l(int i10, Object obj) {
        return (obj instanceof s) && i10 == ((s) obj).p();
    }

    public static final boolean m(int i10, int i11) {
        return i10 == i11;
    }

    public static int n(int i10) {
        return i10;
    }

    public static String o(int i10) {
        if (m(i10, f23513c)) {
            return "Unspecified";
        }
        if (m(i10, f23515e)) {
            return "None";
        }
        if (m(i10, f23514d)) {
            return "Default";
        }
        if (m(i10, f23516f)) {
            return "Go";
        }
        if (m(i10, f23517g)) {
            return "Search";
        }
        if (m(i10, f23518h)) {
            return "Send";
        }
        if (m(i10, f23519i)) {
            return "Previous";
        }
        if (m(i10, f23520j)) {
            return "Next";
        }
        return m(i10, f23521k) ? "Done" : "Invalid";
    }

    public boolean equals(Object obj) {
        return l(this.f23522a, obj);
    }

    public int hashCode() {
        return n(this.f23522a);
    }

    public final /* synthetic */ int p() {
        return this.f23522a;
    }

    public String toString() {
        return o(this.f23522a);
    }
}
