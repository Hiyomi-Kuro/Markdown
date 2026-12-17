package z1;

import m9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0414a f24268b = new C0414a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f24269c = d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f24270d = d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24271a;

    /* JADX INFO: renamed from: z1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0414a {
        public /* synthetic */ C0414a(k kVar) {
            this();
        }

        public final int a() {
            return a.f24270d;
        }

        public final int b() {
            return a.f24269c;
        }

        private C0414a() {
        }
    }

    private /* synthetic */ a(int i10) {
        this.f24271a = i10;
    }

    public static final /* synthetic */ a c(int i10) {
        return new a(i10);
    }

    public static int d(int i10) {
        return i10;
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof a) && i10 == ((a) obj).i();
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    public static int g(int i10) {
        return i10;
    }

    public static String h(int i10) {
        if (f(i10, f24269c)) {
            return "Touch";
        }
        return f(i10, f24270d) ? "Keyboard" : "Error";
    }

    public boolean equals(Object obj) {
        return e(this.f24271a, obj);
    }

    public int hashCode() {
        return g(this.f24271a);
    }

    public final /* synthetic */ int i() {
        return this.f24271a;
    }

    public String toString() {
        return h(this.f24271a);
    }
}
