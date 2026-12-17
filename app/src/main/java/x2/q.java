package x2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f23066b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f23067c = d(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f23068d = d(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23069a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return q.f23068d;
        }

        public final int b() {
            return q.f23067c;
        }

        private a() {
        }
    }

    private /* synthetic */ q(int i10) {
        this.f23069a = i10;
    }

    public static final /* synthetic */ q c(int i10) {
        return new q(i10);
    }

    public static int d(int i10) {
        return i10;
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof q) && i10 == ((q) obj).i();
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    public static int g(int i10) {
        return i10;
    }

    public static String h(int i10) {
        if (f(i10, f23067c)) {
            return "Normal";
        }
        return f(i10, f23068d) ? "Italic" : "Invalid";
    }

    public boolean equals(Object obj) {
        return e(this.f23069a, obj);
    }

    public int hashCode() {
        return g(this.f23069a);
    }

    public final /* synthetic */ int i() {
        return this.f23069a;
    }

    public String toString() {
        return h(this.f23069a);
    }
}
