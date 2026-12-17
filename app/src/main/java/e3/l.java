package e3;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9630b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f9631c = h(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f9632d = h(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f9633e = h(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f9634f = h(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f9635g = h(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f9636h = h(IntCompanionObject.MIN_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9637a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return l.f9633e;
        }

        public final int b() {
            return l.f9634f;
        }

        public final int c() {
            return l.f9635g;
        }

        public final int d() {
            return l.f9631c;
        }

        public final int e() {
            return l.f9632d;
        }

        public final int f() {
            return l.f9636h;
        }

        private a() {
        }
    }

    private /* synthetic */ l(int i10) {
        this.f9637a = i10;
    }

    public static final /* synthetic */ l g(int i10) {
        return new l(i10);
    }

    public static int h(int i10) {
        return i10;
    }

    public static boolean i(int i10, Object obj) {
        return (obj instanceof l) && i10 == ((l) obj).m();
    }

    public static final boolean j(int i10, int i11) {
        return i10 == i11;
    }

    public static int k(int i10) {
        return i10;
    }

    public static String l(int i10) {
        if (j(i10, f9631c)) {
            return "Ltr";
        }
        if (j(i10, f9632d)) {
            return "Rtl";
        }
        if (j(i10, f9633e)) {
            return "Content";
        }
        if (j(i10, f9634f)) {
            return "ContentOrLtr";
        }
        if (j(i10, f9635g)) {
            return "ContentOrRtl";
        }
        return j(i10, f9636h) ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return i(this.f9637a, obj);
    }

    public int hashCode() {
        return k(this.f9637a);
    }

    public final /* synthetic */ int m() {
        return this.f9637a;
    }

    public String toString() {
        return l(this.f9637a);
    }
}
