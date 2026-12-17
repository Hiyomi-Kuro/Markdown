package d2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9118a;

    private /* synthetic */ l0(int i10) {
        this.f9118a = i10;
    }

    public static final /* synthetic */ l0 a(int i10) {
        return new l0(i10);
    }

    public static int b(int i10) {
        return i10;
    }

    public static boolean c(int i10, Object obj) {
        return (obj instanceof l0) && i10 == ((l0) obj).f();
    }

    public static int d(int i10) {
        return i10;
    }

    public static String e(int i10) {
        return "PointerKeyboardModifiers(packedValue=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f9118a, obj);
    }

    public final /* synthetic */ int f() {
        return this.f9118a;
    }

    public int hashCode() {
        return d(this.f9118a);
    }

    public String toString() {
        return e(this.f9118a);
    }
}
