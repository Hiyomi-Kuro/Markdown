package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements n, AutoCloseable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f4980p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f0 f4981q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f4982r;

    public h0(String str, f0 f0Var) {
        m9.t.e(str, "key");
        m9.t.e(f0Var, "handle");
        this.f4980p = str;
        this.f4981q = f0Var;
    }

    public final void a(z5.f fVar, l lVar) {
        m9.t.e(fVar, "registry");
        m9.t.e(lVar, "lifecycle");
        if (this.f4982r) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f4982r = true;
        lVar.a(this);
        fVar.c(this.f4980p, this.f4981q.a());
    }

    public final f0 b() {
        return this.f4981q;
    }

    public final boolean c() {
        return this.f4982r;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }

    @Override // androidx.lifecycle.n
    public void i(p pVar, l.a aVar) {
        m9.t.e(pVar, "source");
        m9.t.e(aVar, "event");
        if (aVar == l.a.ON_DESTROY) {
            this.f4982r = false;
            pVar.w().c(this);
        }
    }
}
