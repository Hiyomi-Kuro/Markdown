package y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f23553b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f23554c = l(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f23555d = l(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f23556e = l(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f23557f = l(3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f23558g = l(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f23559h = l(5);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f23560i = l(6);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f23561j = l(7);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f23562k = l(8);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f23563l = l(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23564a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return z.f23556e;
        }

        public final int b() {
            return z.f23563l;
        }

        public final int c() {
            return z.f23560i;
        }

        public final int d() {
            return z.f23557f;
        }

        public final int e() {
            return z.f23562k;
        }

        public final int f() {
            return z.f23561j;
        }

        public final int g() {
            return z.f23558g;
        }

        public final int h() {
            return z.f23555d;
        }

        public final int i() {
            return z.f23554c;
        }

        public final int j() {
            return z.f23559h;
        }

        private a() {
        }
    }

    private /* synthetic */ z(int i10) {
        this.f23564a = i10;
    }

    public static final /* synthetic */ z k(int i10) {
        return new z(i10);
    }

    private static int l(int i10) {
        return i10;
    }

    public static boolean m(int i10, Object obj) {
        return (obj instanceof z) && i10 == ((z) obj).q();
    }

    public static final boolean n(int i10, int i11) {
        return i10 == i11;
    }

    public static int o(int i10) {
        return i10;
    }

    public static String p(int i10) {
        if (n(i10, f23554c)) {
            return "Unspecified";
        }
        if (n(i10, f23555d)) {
            return "Text";
        }
        if (n(i10, f23556e)) {
            return "Ascii";
        }
        if (n(i10, f23557f)) {
            return "Number";
        }
        if (n(i10, f23558g)) {
            return "Phone";
        }
        if (n(i10, f23559h)) {
            return "Uri";
        }
        if (n(i10, f23560i)) {
            return "Email";
        }
        if (n(i10, f23561j)) {
            return "Password";
        }
        if (n(i10, f23562k)) {
            return "NumberPassword";
        }
        return n(i10, f23563l) ? "Decimal" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m(this.f23564a, obj);
    }

    public int hashCode() {
        return o(this.f23564a);
    }

    public final /* synthetic */ int q() {
        return this.f23564a;
    }

    public String toString() {
        return p(this.f23564a);
    }
}
