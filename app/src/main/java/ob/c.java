package ob;

/* JADX INFO: loaded from: classes2.dex */
class c implements ic.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f14933a;

    public c(boolean z10) {
        this.f14933a = z10;
    }

    @Override // ic.b.c
    public Iterable a(Object obj) {
        return e.j(this.f14933a, (ca.b) obj);
    }
}
