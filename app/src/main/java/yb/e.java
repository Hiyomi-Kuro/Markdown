package yb;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
class e implements l9.l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Collection f23885p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final t1 f23886q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final cc.s f23887r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final cc.j f23888s;

    public e(Collection collection, t1 t1Var, cc.s sVar, cc.j jVar) {
        this.f23885p = collection;
        this.f23886q = t1Var;
        this.f23887r = sVar;
        this.f23888s = jVar;
    }

    @Override // l9.l
    public Object m(Object obj) {
        return g.y(this.f23885p, this.f23886q, this.f23887r, this.f23888s, (t1.a) obj);
    }
}
