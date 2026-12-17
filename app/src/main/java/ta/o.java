package ta;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public pb.c f19533a;

    @Override // ta.n
    public ca.e a(xa.g gVar) {
        t.e(gVar, "javaClass");
        return b().b(gVar);
    }

    public final pb.c b() {
        pb.c cVar = this.f19533a;
        if (cVar != null) {
            return cVar;
        }
        t.r("resolver");
        return null;
    }

    public final void c(pb.c cVar) {
        t.e(cVar, "<set-?>");
        this.f19533a = cVar;
    }
}
