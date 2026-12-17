package q2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f16645b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f16646c = k(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f16647d = k(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f16648e = k(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f16649f = k(3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f16650g = k(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f16651h = k(5);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f16652i = k(6);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f16653j = k(7);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f16654k = k(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16655a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return f.f16646c;
        }

        public final int b() {
            return f.f16654k;
        }

        public final int c() {
            return f.f16647d;
        }

        public final int d() {
            return f.f16652i;
        }

        public final int e() {
            return f.f16651h;
        }

        public final int f() {
            return f.f16649f;
        }

        public final int g() {
            return f.f16648e;
        }

        public final int h() {
            return f.f16650g;
        }

        public final int i() {
            return f.f16653j;
        }

        private a() {
        }
    }

    private /* synthetic */ f(int i10) {
        this.f16655a = i10;
    }

    public static final /* synthetic */ f j(int i10) {
        return new f(i10);
    }

    private static int k(int i10) {
        return i10;
    }

    public static boolean l(int i10, Object obj) {
        return (obj instanceof f) && i10 == ((f) obj).p();
    }

    public static final boolean m(int i10, int i11) {
        return i10 == i11;
    }

    public static int n(int i10) {
        return i10;
    }

    public static String o(int i10) {
        if (m(i10, f16646c)) {
            return "Button";
        }
        if (m(i10, f16647d)) {
            return "Checkbox";
        }
        if (m(i10, f16648e)) {
            return "Switch";
        }
        if (m(i10, f16649f)) {
            return "RadioButton";
        }
        if (m(i10, f16650g)) {
            return "Tab";
        }
        if (m(i10, f16651h)) {
            return "Image";
        }
        if (m(i10, f16652i)) {
            return "DropdownList";
        }
        if (m(i10, f16653j)) {
            return "Picker";
        }
        return m(i10, f16654k) ? "Carousel" : "Unknown";
    }

    public boolean equals(Object obj) {
        return l(this.f16655a, obj);
    }

    public int hashCode() {
        return n(this.f16655a);
    }

    public final /* synthetic */ int p() {
        return this.f16655a;
    }

    public String toString() {
        return o(this.f16655a);
    }
}
