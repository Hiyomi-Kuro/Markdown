package w8;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f22121c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile c f22122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f22123b = f22121c;

    private a(c cVar) {
        this.f22122a = cVar;
    }

    private synchronized Object a() {
        Object obj;
        obj = this.f22123b;
        if (obj == f22121c) {
            obj = this.f22122a.get();
            this.f22123b = c(this.f22123b, obj);
            this.f22122a = null;
        }
        return obj;
    }

    public static c b(c cVar) {
        b.b(cVar);
        return cVar instanceof a ? cVar : new a(cVar);
    }

    private static Object c(Object obj, Object obj2) {
        if (obj == f22121c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // x8.a
    public Object get() {
        Object obj = this.f22123b;
        return obj == f22121c ? a() : obj;
    }
}
