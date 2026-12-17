package l5;

import m9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f13800b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f13801c = d(400);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f13802d = d(500);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f13803e = d(700);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13804a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final int a() {
            return d.f13803e;
        }

        public final int b() {
            return d.f13802d;
        }

        private a() {
        }
    }

    private /* synthetic */ d(int i10) {
        this.f13804a = i10;
    }

    public static final /* synthetic */ d c(int i10) {
        return new d(i10);
    }

    private static int d(int i10) {
        return i10;
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof d) && i10 == ((d) obj).i();
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    public static int g(int i10) {
        return i10;
    }

    public static String h(int i10) {
        return "FontWeight(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f13804a, obj);
    }

    public int hashCode() {
        return g(this.f13804a);
    }

    public final /* synthetic */ int i() {
        return this.f13804a;
    }

    public String toString() {
        return h(this.f13804a);
    }
}
