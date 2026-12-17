package w9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    static {
        Object objB;
        try {
            y8.x.a aVar = y8.x.f23732q;
            objB = y8.x.b(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            y8.x.a aVar2 = y8.x.f23732q;
            objB = y8.x.b(y8.y.a(th));
        }
        if (y8.x.h(objB)) {
            objB = Boolean.TRUE;
        }
        Object objB2 = y8.x.b(objB);
        Boolean bool = Boolean.FALSE;
        if (y8.x.g(objB2)) {
            objB2 = bool;
        }
        ((Boolean) objB2).getClass();
    }

    public static final b a(l9.l lVar) {
        m9.t.e(lVar, "compute");
        return new j(lVar);
    }
}
