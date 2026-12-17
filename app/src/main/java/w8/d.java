package w8;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f22124c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile c f22125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f22126b = f22124c;

    private d(c cVar) {
        this.f22125a = cVar;
    }

    public static c a(c cVar) {
        return ((cVar instanceof d) || (cVar instanceof a)) ? cVar : new d((c) b.b(cVar));
    }

    @Override // x8.a
    public Object get() {
        Object obj = this.f22126b;
        if (obj != f22124c) {
            return obj;
        }
        c cVar = this.f22125a;
        if (cVar == null) {
            return this.f22126b;
        }
        Object obj2 = cVar.get();
        this.f22126b = obj2;
        this.f22125a = null;
        return obj2;
    }
}
