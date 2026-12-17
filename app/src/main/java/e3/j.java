package e3;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9616b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f9617c = i(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f9618d = i(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f9619e = i(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f9620f = i(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f9621g = i(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f9622h = i(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f9623i = i(IntCompanionObject.MIN_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9624a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return j.f9619e;
        }

        public final int b() {
            return j.f9622h;
        }

        public final int c() {
            return j.f9620f;
        }

        public final int d() {
            return j.f9617c;
        }

        public final int e() {
            return j.f9618d;
        }

        public final int f() {
            return j.f9621g;
        }

        public final int g() {
            return j.f9623i;
        }

        private a() {
        }
    }

    private /* synthetic */ j(int i10) {
        this.f9624a = i10;
    }

    public static final /* synthetic */ j h(int i10) {
        return new j(i10);
    }

    public static int i(int i10) {
        return i10;
    }

    public static boolean j(int i10, Object obj) {
        return (obj instanceof j) && i10 == ((j) obj).n();
    }

    public static final boolean k(int i10, int i11) {
        return i10 == i11;
    }

    public static int l(int i10) {
        return i10;
    }

    public static String m(int i10) {
        if (k(i10, f9617c)) {
            return "Left";
        }
        if (k(i10, f9618d)) {
            return "Right";
        }
        if (k(i10, f9619e)) {
            return "Center";
        }
        if (k(i10, f9620f)) {
            return "Justify";
        }
        if (k(i10, f9621g)) {
            return "Start";
        }
        if (k(i10, f9622h)) {
            return "End";
        }
        return k(i10, f9623i) ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return j(this.f9624a, obj);
    }

    public int hashCode() {
        return l(this.f9624a);
    }

    public final /* synthetic */ int n() {
        return this.f9624a;
    }

    public String toString() {
        return m(this.f9624a);
    }
}
