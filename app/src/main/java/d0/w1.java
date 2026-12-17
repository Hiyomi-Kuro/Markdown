package d0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8982b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f8983c = c(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8984a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return w1.f8983c;
        }

        private a() {
        }
    }

    private /* synthetic */ w1(int i10) {
        this.f8984a = i10;
    }

    public static final /* synthetic */ w1 b(int i10) {
        return new w1(i10);
    }

    private static int c(int i10) {
        return i10;
    }

    public static int d(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return c((z10 ? 1 : 0) | (z11 ? 2 : 0) | (z12 ? 4 : 0) | (z13 ? 8 : 0) | (z14 ? 16 : 0));
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof w1) && i10 == ((w1) obj).m();
    }

    public static final boolean f(int i10) {
        return (i10 & 16) == 16;
    }

    public static final boolean g(int i10) {
        return (i10 & 1) == 1;
    }

    public static final boolean h(int i10) {
        return (i10 & 4) == 4;
    }

    public static final boolean i(int i10) {
        return (i10 & 2) == 2;
    }

    public static final boolean j(int i10) {
        return (i10 & 8) == 8;
    }

    public static int k(int i10) {
        return i10;
    }

    public static String l(int i10) {
        return "MenuItemsAvailability(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f8984a, obj);
    }

    public int hashCode() {
        return k(this.f8984a);
    }

    public final /* synthetic */ int m() {
        return this.f8984a;
    }

    public String toString() {
        return l(this.f8984a);
    }
}
