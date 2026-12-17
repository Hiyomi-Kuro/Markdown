package va;

import l9.l;
import yb.c1;

/* JADX INFO: loaded from: classes2.dex */
class h implements l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ca.e f20885p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i f20886q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c1 f20887r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final a f20888s;

    public h(ca.e eVar, i iVar, c1 c1Var, a aVar) {
        this.f20885p = eVar;
        this.f20886q = iVar;
        this.f20887r = c1Var;
        this.f20888s = aVar;
    }

    @Override // l9.l
    public Object m(Object obj) {
        return i.k(this.f20885p, this.f20886q, this.f20887r, this.f20888s, (zb.g) obj);
    }
}
