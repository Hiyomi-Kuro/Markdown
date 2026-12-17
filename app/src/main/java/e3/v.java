package e3;

import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final v f9652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final v f9653e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9655b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final v a() {
            return v.f9652d;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f9656b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f9657c = e(1);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f9658d = e(2);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f9659e = e(3);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9660a;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {
            public /* synthetic */ a(m9.k kVar) {
                this();
            }

            public final int a() {
                return b.f9658d;
            }

            public final int b() {
                return b.f9657c;
            }

            public final int c() {
                return b.f9659e;
            }

            private a() {
            }
        }

        private /* synthetic */ b(int i10) {
            this.f9660a = i10;
        }

        public static final /* synthetic */ b d(int i10) {
            return new b(i10);
        }

        private static int e(int i10) {
            return i10;
        }

        public static boolean f(int i10, Object obj) {
            return (obj instanceof b) && i10 == ((b) obj).j();
        }

        public static final boolean g(int i10, int i11) {
            return i10 == i11;
        }

        public static int h(int i10) {
            return i10;
        }

        public static String i(int i10) {
            if (g(i10, f9657c)) {
                return "Linearity.Linear";
            }
            if (g(i10, f9658d)) {
                return "Linearity.FontHinting";
            }
            return g(i10, f9659e) ? "Linearity.None" : "Invalid";
        }

        public boolean equals(Object obj) {
            return f(this.f9660a, obj);
        }

        public int hashCode() {
            return h(this.f9660a);
        }

        public final /* synthetic */ int j() {
            return this.f9660a;
        }

        public String toString() {
            return i(this.f9660a);
        }
    }

    static {
        m9.k kVar = null;
        f9651c = new a(kVar);
        b.a aVar = b.f9656b;
        f9652d = new v(aVar.a(), false, kVar);
        f9653e = new v(aVar.b(), true, kVar);
    }

    public /* synthetic */ v(int i10, boolean z10, m9.k kVar) {
        this(i10, z10);
    }

    public final int b() {
        return this.f9654a;
    }

    public final boolean c() {
        return this.f9655b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return b.g(this.f9654a, vVar.f9654a) && this.f9655b == vVar.f9655b;
    }

    public int hashCode() {
        return (b.h(this.f9654a) * 31) + __NativeAlias_w_51e698.a(this.f9655b);
    }

    public String toString() {
        if (m9.t.a(this, f9652d)) {
            return "TextMotion.Static";
        }
        return m9.t.a(this, f9653e) ? "TextMotion.Animated" : "Invalid";
    }

    private v(int i10, boolean z10) {
        this.f9654a = i10;
        this.f9655b = z10;
    }
}
