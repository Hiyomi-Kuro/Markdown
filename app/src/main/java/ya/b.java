package ya;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class b implements l9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f23748p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e f23749q;

    public b(List list, e eVar) {
        this.f23748p = list;
        this.f23749q = eVar;
    }

    @Override // l9.a
    public Object b() {
        return e.a(this.f23748p, this.f23749q);
    }
}
