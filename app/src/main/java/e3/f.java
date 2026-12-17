package e3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9570b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f9571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f9572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f9573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f9574f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9575a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return f.f9571c;
        }

        public final int b() {
            return f.f9574f;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9576a = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f9577b = d(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f9578c = d(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f9579d = d(3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f9580e = d(0);

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {
            public /* synthetic */ a(m9.k kVar) {
                this();
            }

            public final int a() {
                return b.f9579d;
            }

            public final int b() {
                return b.f9578c;
            }

            public final int c() {
                return b.f9577b;
            }

            private a() {
            }
        }

        public static int d(int i10) {
            return i10;
        }

        public static final boolean e(int i10, int i11) {
            return i10 == i11;
        }

        public static String f(int i10) {
            if (e(i10, f9577b)) {
                return "Strategy.Simple";
            }
            if (e(i10, f9578c)) {
                return "Strategy.HighQuality";
            }
            if (e(i10, f9579d)) {
                return "Strategy.Balanced";
            }
            return e(i10, f9580e) ? "Strategy.Unspecified" : "Invalid";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9581a = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f9582b = e(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f9583c = e(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f9584d = e(3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f9585e = e(4);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f9586f = e(0);

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {
            public /* synthetic */ a(m9.k kVar) {
                this();
            }

            public final int a() {
                return c.f9582b;
            }

            public final int b() {
                return c.f9583c;
            }

            public final int c() {
                return c.f9584d;
            }

            public final int d() {
                return c.f9585e;
            }

            private a() {
            }
        }

        public static int e(int i10) {
            return i10;
        }

        public static final boolean f(int i10, int i11) {
            return i10 == i11;
        }

        public static String g(int i10) {
            if (f(i10, f9582b)) {
                return "Strictness.None";
            }
            if (f(i10, f9583c)) {
                return "Strictness.Loose";
            }
            if (f(i10, f9584d)) {
                return "Strictness.Normal";
            }
            if (f(i10, f9585e)) {
                return "Strictness.Strict";
            }
            return f(i10, f9586f) ? "Strictness.Unspecified" : "Invalid";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9587a = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f9588b = c(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f9589c = c(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f9590d = c(0);

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {
            public /* synthetic */ a(m9.k kVar) {
                this();
            }

            public final int a() {
                return d.f9588b;
            }

            public final int b() {
                return d.f9589c;
            }

            private a() {
            }
        }

        public static int c(int i10) {
            return i10;
        }

        public static final boolean d(int i10, int i11) {
            return i10 == i11;
        }

        public static String e(int i10) {
            if (d(i10, f9588b)) {
                return "WordBreak.None";
            }
            if (d(i10, f9589c)) {
                return "WordBreak.Phrase";
            }
            return d(i10, f9590d) ? "WordBreak.Unspecified" : "Invalid";
        }
    }

    static {
        b.a aVar = b.f9576a;
        int iC = aVar.c();
        c.a aVar2 = c.f9581a;
        int iC2 = aVar2.c();
        d.a aVar3 = d.f9587a;
        f9571c = d(g.e(iC, iC2, aVar3.a()));
        f9572d = d(g.e(aVar.a(), aVar2.b(), aVar3.b()));
        f9573e = d(g.e(aVar.b(), aVar2.d(), aVar3.a()));
        f9574f = d(0);
    }

    private /* synthetic */ f(int i10) {
        this.f9575a = i10;
    }

    public static final /* synthetic */ f c(int i10) {
        return new f(i10);
    }

    public static int d(int i10) {
        return i10;
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof f) && i10 == ((f) obj).l();
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    public static final int g(int i10) {
        return b.d(g.f(i10));
    }

    public static final int h(int i10) {
        return c.e(g.g(i10));
    }

    public static final int i(int i10) {
        return d.c(g.h(i10));
    }

    public static int j(int i10) {
        return i10;
    }

    public static String k(int i10) {
        return "LineBreak(strategy=" + ((Object) b.f(g(i10))) + ", strictness=" + ((Object) c.g(h(i10))) + ", wordBreak=" + ((Object) d.e(i(i10))) + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f9575a, obj);
    }

    public int hashCode() {
        return j(this.f9575a);
    }

    public final /* synthetic */ int l() {
        return this.f9575a;
    }

    public String toString() {
        return k(this.f9575a);
    }
}
