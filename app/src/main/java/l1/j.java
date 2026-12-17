package l1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class j implements z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13595b;

    private /* synthetic */ j(int i10) {
        this.f13595b = i10;
    }

    public static final /* synthetic */ j a(int i10) {
        return new j(i10);
    }

    public static int b(int i10) {
        return i10;
    }

    public static boolean c(int i10, Object obj) {
        return (obj instanceof j) && i10 == ((j) obj).f();
    }

    public static int d(int i10) {
        return i10;
    }

    public static String e(int i10) {
        return "AndroidContentDataType(androidAutofillType=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f13595b, obj);
    }

    public final /* synthetic */ int f() {
        return this.f13595b;
    }

    public int hashCode() {
        return d(this.f13595b);
    }

    public String toString() {
        return e(this.f13595b);
    }
}
