package t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l2 implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19231a;

    private /* synthetic */ l2(String str) {
        this.f19231a = str;
    }

    public static final /* synthetic */ l2 a(String str) {
        return new l2(str);
    }

    public static String b(String str) {
        return str;
    }

    public static boolean c(String str, Object obj) {
        return (obj instanceof l2) && m9.t.a(str, ((l2) obj).f());
    }

    public static int d(String str) {
        return str.hashCode();
    }

    public static String e(String str) {
        return "StringAnnotation(value=" + str + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f19231a, obj);
    }

    public final /* synthetic */ String f() {
        return this.f19231a;
    }

    public int hashCode() {
        return d(this.f19231a);
    }

    public String toString() {
        return e(this.f19231a);
    }
}
