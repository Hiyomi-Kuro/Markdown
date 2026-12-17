package za;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f24616a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f24617b = new d(pb.e.BOOLEAN);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f24618c = new d(pb.e.CHAR);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d f24619d = new d(pb.e.BYTE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final d f24620e = new d(pb.e.SHORT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d f24621f = new d(pb.e.INT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final d f24622g = new d(pb.e.FLOAT);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final d f24623h = new d(pb.e.LONG);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final d f24624i = new d(pb.e.DOUBLE);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends s {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final s f24625j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(s sVar) {
            super(null);
            m9.t.e(sVar, "elementType");
            this.f24625j = sVar;
        }

        public final s i() {
            return this.f24625j;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public final d a() {
            return s.f24617b;
        }

        public final d b() {
            return s.f24619d;
        }

        public final d c() {
            return s.f24618c;
        }

        public final d d() {
            return s.f24624i;
        }

        public final d e() {
            return s.f24622g;
        }

        public final d f() {
            return s.f24621f;
        }

        public final d g() {
            return s.f24623h;
        }

        public final d h() {
            return s.f24620e;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends s {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f24626j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(null);
            m9.t.e(str, "internalName");
            this.f24626j = str;
        }

        public final String i() {
            return this.f24626j;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends s {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final pb.e f24627j;

        public d(pb.e eVar) {
            super(null);
            this.f24627j = eVar;
        }

        public final pb.e i() {
            return this.f24627j;
        }
    }

    public /* synthetic */ s(m9.k kVar) {
        this();
    }

    public String toString() {
        return u.f24628a.a(this);
    }

    private s() {
    }
}
