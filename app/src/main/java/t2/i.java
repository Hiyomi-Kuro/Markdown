package t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f19198b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f19199c = e(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f19200d = e(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f19201e = e(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19202a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return i.f19201e;
        }

        public final int b() {
            return i.f19199c;
        }

        public final int c() {
            return i.f19200d;
        }

        private a() {
        }
    }

    private /* synthetic */ i(int i10) {
        this.f19202a = i10;
    }

    public static final /* synthetic */ i d(int i10) {
        return new i(i10);
    }

    private static int e(int i10) {
        return i10;
    }

    public static boolean f(int i10, Object obj) {
        return (obj instanceof i) && i10 == ((i) obj).j();
    }

    public static final boolean g(int i10, int i11) {
        return i10 == i11;
    }

    public static int h(int i10) {
        return i10;
    }

    public static String i(int i10) {
        if (i10 == f19199c) {
            return "EmojiSupportMatch.Default";
        }
        if (i10 == f19200d) {
            return "EmojiSupportMatch.None";
        }
        if (i10 == f19201e) {
            return "EmojiSupportMatch.All";
        }
        return "Invalid(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return f(this.f19202a, obj);
    }

    public int hashCode() {
        return h(this.f19202a);
    }

    public final /* synthetic */ int j() {
        return this.f19202a;
    }

    public String toString() {
        return i(this.f19202a);
    }
}
