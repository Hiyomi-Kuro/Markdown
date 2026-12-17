package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f9816a;

    public static final int a() {
        return f9816a;
    }

    static {
        Object objB;
        try {
            y8.x.a aVar = y8.x.f23732q;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            objB = y8.x.b(property != null ? lc.p.t(property) : null);
        } catch (Throwable th) {
            y8.x.a aVar2 = y8.x.f23732q;
            objB = y8.x.b(y8.y.a(th));
        }
        Integer num = (Integer) (y8.x.g(objB) ? null : objB);
        f9816a = num != null ? num.intValue() : 2097152;
    }
}
