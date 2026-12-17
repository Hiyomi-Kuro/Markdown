package e3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f9591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final h f9592e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9595c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0158a f9596b = new C0158a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final float f9597c = d(0.0f);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final float f9598d = d(0.5f);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final float f9599e = d(-1.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final float f9600f = d(1.0f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f9601a;

        /* JADX INFO: renamed from: e3.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0158a {
            public /* synthetic */ C0158a(m9.k kVar) {
                this();
            }

            public final float a() {
                return a.f9598d;
            }

            public final float b() {
                return a.f9599e;
            }

            private C0158a() {
            }
        }

        private /* synthetic */ a(float f10) {
            this.f9601a = f10;
        }

        public static final /* synthetic */ a c(float f10) {
            return new a(f10);
        }

        public static float d(float f10) {
            if (!((0.0f <= f10 && f10 <= 1.0f) || f10 == -1.0f)) {
                z2.a.c("topRatio should be in [0..1] range or -1");
            }
            return f10;
        }

        public static boolean e(float f10, Object obj) {
            return (obj instanceof a) && Float.compare(f10, ((a) obj).i()) == 0;
        }

        public static final boolean f(float f10, float f11) {
            return Float.compare(f10, f11) == 0;
        }

        public static int g(float f10) {
            return Float.floatToIntBits(f10);
        }

        public static String h(float f10) {
            if (f10 == f9597c) {
                return "LineHeightStyle.Alignment.Top";
            }
            if (f10 == f9598d) {
                return "LineHeightStyle.Alignment.Center";
            }
            if (f10 == f9599e) {
                return "LineHeightStyle.Alignment.Proportional";
            }
            if (f10 == f9600f) {
                return "LineHeightStyle.Alignment.Bottom";
            }
            return "LineHeightStyle.Alignment(topPercentage = " + f10 + ')';
        }

        public boolean equals(Object obj) {
            return e(this.f9601a, obj);
        }

        public int hashCode() {
            return g(this.f9601a);
        }

        public final /* synthetic */ float i() {
            return this.f9601a;
        }

        public String toString() {
            return h(this.f9601a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public final h a() {
            return h.f9592e;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f9602b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f9603c = d(0);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f9604d = d(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9605a;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {
            public /* synthetic */ a(m9.k kVar) {
                this();
            }

            public final int a() {
                return c.f9603c;
            }

            public final int b() {
                return c.f9604d;
            }

            private a() {
            }
        }

        private /* synthetic */ c(int i10) {
            this.f9605a = i10;
        }

        public static final /* synthetic */ c c(int i10) {
            return new c(i10);
        }

        private static int d(int i10) {
            return i10;
        }

        public static boolean e(int i10, Object obj) {
            return (obj instanceof c) && i10 == ((c) obj).i();
        }

        public static final boolean f(int i10, int i11) {
            return i10 == i11;
        }

        public static int g(int i10) {
            return i10;
        }

        public static String h(int i10) {
            return "Mode(value=" + i10 + ')';
        }

        public boolean equals(Object obj) {
            return e(this.f9605a, obj);
        }

        public int hashCode() {
            return g(this.f9605a);
        }

        public final /* synthetic */ int i() {
            return this.f9605a;
        }

        public String toString() {
            return h(this.f9605a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f9606b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f9607c = d(1);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f9608d = d(16);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f9609e = d(17);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f9610f = d(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9611a;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {
            public /* synthetic */ a(m9.k kVar) {
                this();
            }

            public final int a() {
                return d.f9609e;
            }

            public final int b() {
                return d.f9610f;
            }

            private a() {
            }
        }

        private /* synthetic */ d(int i10) {
            this.f9611a = i10;
        }

        public static final /* synthetic */ d c(int i10) {
            return new d(i10);
        }

        private static int d(int i10) {
            return i10;
        }

        public static boolean e(int i10, Object obj) {
            return (obj instanceof d) && i10 == ((d) obj).k();
        }

        public static final boolean f(int i10, int i11) {
            return i10 == i11;
        }

        public static int g(int i10) {
            return i10;
        }

        public static final boolean h(int i10) {
            return (i10 & 1) > 0;
        }

        public static final boolean i(int i10) {
            return (i10 & 16) > 0;
        }

        public static String j(int i10) {
            if (i10 == f9607c) {
                return "LineHeightStyle.Trim.FirstLineTop";
            }
            if (i10 == f9608d) {
                return "LineHeightStyle.Trim.LastLineBottom";
            }
            if (i10 == f9609e) {
                return "LineHeightStyle.Trim.Both";
            }
            return i10 == f9610f ? "LineHeightStyle.Trim.None" : "Invalid";
        }

        public boolean equals(Object obj) {
            return e(this.f9611a, obj);
        }

        public int hashCode() {
            return g(this.f9611a);
        }

        public final /* synthetic */ int k() {
            return this.f9611a;
        }

        public String toString() {
            return j(this.f9611a);
        }
    }

    static {
        m9.k kVar = null;
        f9591d = new b(kVar);
        f9592e = new h(a.f9596b.b(), d.f9606b.a(), c.f9602b.a(), kVar);
    }

    public /* synthetic */ h(float f10, int i10, int i11, m9.k kVar) {
        this(f10, i10, i11);
    }

    public final float b() {
        return this.f9593a;
    }

    public final int c() {
        return this.f9595c;
    }

    public final int d() {
        return this.f9594b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return a.f(this.f9593a, hVar.f9593a) && d.f(this.f9594b, hVar.f9594b) && c.f(this.f9595c, hVar.f9595c);
    }

    public int hashCode() {
        return (((a.g(this.f9593a) * 31) + d.g(this.f9594b)) * 31) + c.g(this.f9595c);
    }

    public String toString() {
        return "LineHeightStyle(alignment=" + ((Object) a.h(this.f9593a)) + ", trim=" + ((Object) d.j(this.f9594b)) + ",mode=" + ((Object) c.h(this.f9595c)) + ')';
    }

    public /* synthetic */ h(float f10, int i10, m9.k kVar) {
        this(f10, i10);
    }

    private h(float f10, int i10, int i11) {
        this.f9593a = f10;
        this.f9594b = i10;
        this.f9595c = i11;
    }

    private h(float f10, int i10) {
        this(f10, i10, c.f9602b.a(), null);
    }
}
