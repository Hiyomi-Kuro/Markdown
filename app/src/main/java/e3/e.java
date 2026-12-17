package e3;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9565b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f9566c = e(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f9567d = e(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f9568e = e(IntCompanionObject.MIN_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9569a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return e.f9567d;
        }

        public final int b() {
            return e.f9566c;
        }

        public final int c() {
            return e.f9568e;
        }

        private a() {
        }
    }

    private /* synthetic */ e(int i10) {
        this.f9569a = i10;
    }

    public static final /* synthetic */ e d(int i10) {
        return new e(i10);
    }

    private static int e(int i10) {
        return i10;
    }

    public static boolean f(int i10, Object obj) {
        return (obj instanceof e) && i10 == ((e) obj).j();
    }

    public static final boolean g(int i10, int i11) {
        return i10 == i11;
    }

    public static int h(int i10) {
        return i10;
    }

    public static String i(int i10) {
        if (g(i10, f9566c)) {
            return "Hyphens.None";
        }
        if (g(i10, f9567d)) {
            return "Hyphens.Auto";
        }
        return g(i10, f9568e) ? "Hyphens.Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return f(this.f9569a, obj);
    }

    public int hashCode() {
        return h(this.f9569a);
    }

    public final /* synthetic */ int j() {
        return this.f9569a;
    }

    public String toString() {
        return i(this.f9569a);
    }
}
