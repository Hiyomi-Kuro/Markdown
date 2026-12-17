package qa;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f16908a = new i0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gb.c f16909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gb.b f16910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gb.b f16911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final gb.b f16912e;

    static {
        gb.c cVar = new gb.c("kotlin.jvm.JvmField");
        f16909b = cVar;
        gb.b.a aVar = gb.b.f10911d;
        f16910c = aVar.c(cVar);
        f16911d = aVar.c(new gb.c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f16912e = gb.b.a.b(aVar, "kotlin/jvm/internal/RepeatableContainer", false, 2, null);
    }

    private i0() {
    }

    public static final String b(String str) {
        m9.t.e(str, "propertyName");
        if (f(str)) {
            return str;
        }
        return "get" + gc.a.a(str);
    }

    public static final boolean c(String str) {
        m9.t.e(str, "name");
        return lc.p.O(str, "get", false, 2, null) || lc.p.O(str, "is", false, 2, null);
    }

    public static final boolean d(String str) {
        m9.t.e(str, "name");
        return lc.p.O(str, "set", false, 2, null);
    }

    public static final String e(String str) {
        String strA;
        m9.t.e(str, "propertyName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("set");
        if (f(str)) {
            strA = str.substring(2);
            m9.t.d(strA, "substring(...)");
        } else {
            strA = gc.a.a(str);
        }
        sb2.append(strA);
        return sb2.toString();
    }

    public static final boolean f(String str) {
        m9.t.e(str, "name");
        if (!lc.p.O(str, "is", false, 2, null) || str.length() == 2) {
            return false;
        }
        char cCharAt = str.charAt(2);
        return m9.t.g(97, cCharAt) > 0 || m9.t.g(cCharAt, 122) > 0;
    }

    public final gb.b a() {
        return f16912e;
    }
}
