package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class c0 implements n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f4968p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c.a f4969q;

    c0(Object obj) {
        this.f4968p = obj;
        this.f4969q = c.f4961c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.n
    public void i(p pVar, l.a aVar) {
        this.f4969q.a(pVar, aVar, this.f4968p);
    }
}
