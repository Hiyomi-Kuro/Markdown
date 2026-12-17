package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class f3 implements e3, g2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final /* synthetic */ g2 f22605p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c9.i f22606q;

    public f3(g2 g2Var, c9.i iVar) {
        this.f22605p = g2Var;
        this.f22606q = iVar;
    }

    @Override // oc.j0
    public c9.i getCoroutineContext() {
        return this.f22606q;
    }

    @Override // x0.g2, x0.n5
    public Object getValue() {
        return this.f22605p.getValue();
    }

    @Override // x0.g2
    public void setValue(Object obj) {
        this.f22605p.setValue(obj);
    }
}
