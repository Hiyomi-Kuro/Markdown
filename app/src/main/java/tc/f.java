package tc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements oc.j0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final c9.i f19563p;

    public f(c9.i iVar) {
        this.f19563p = iVar;
    }

    @Override // oc.j0
    public c9.i getCoroutineContext() {
        return this.f19563p;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }
}
