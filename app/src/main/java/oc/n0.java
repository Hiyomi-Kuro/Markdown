package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n0 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(c9.e eVar) {
        Object objB;
        if (eVar instanceof tc.j) {
            return eVar.toString();
        }
        try {
            y8.x.a aVar = y8.x.f23732q;
            String formatted = new StringBuilder().append(eVar).append('@').append(b(eVar)).toString();
            objB = y8.x.b(formatted);
        } catch (Throwable th) {
            y8.x.a aVar2 = y8.x.f23732q;
            objB = y8.x.b(y8.y.a(th));
        }
        if (y8.x.e(objB) != null) {
            objB = eVar.getClass().getName() + '@' + b(eVar);
        }
        return (String) objB;
    }
}
