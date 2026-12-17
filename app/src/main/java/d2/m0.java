package d2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f9120a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f9121b = f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f9122c = f(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f9123d = f(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f9124e = f(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f9125f = f(4);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return m0.f9125f;
        }

        public final int b() {
            return m0.f9123d;
        }

        public final int c() {
            return m0.f9124e;
        }

        public final int d() {
            return m0.f9122c;
        }

        public final int e() {
            return m0.f9121b;
        }

        private a() {
        }
    }

    private static int f(int i10) {
        return i10;
    }

    public static final boolean g(int i10, int i11) {
        return i10 == i11;
    }

    public static int h(int i10) {
        return i10;
    }

    public static String i(int i10) {
        if (i10 == 1) {
            return "Touch";
        }
        if (i10 == 2) {
            return "Mouse";
        }
        if (i10 != 3) {
            return i10 != 4 ? "Unknown" : "Eraser";
        }
        return "Stylus";
    }
}
