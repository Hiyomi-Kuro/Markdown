package e9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j extends a {
    public j(c9.e eVar) {
        super(eVar);
        if (eVar != null && eVar.getContext() != c9.j.f7120p) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // c9.e
    public c9.i getContext() {
        return c9.j.f7120p;
    }
}
