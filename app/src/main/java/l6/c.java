package l6;

import androidx.lifecycle.x;
import k6.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f13824c = new x();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.c f13825d = androidx.work.impl.utils.futures.c.t();

    public c() {
        b(n.f13314b);
    }

    @Override // k6.n
    public m8.a a() {
        return this.f13825d;
    }

    public void b(n.b bVar) {
        this.f13824c.h(bVar);
        if (bVar instanceof n.b.c) {
            this.f13825d.p((n.b.c) bVar);
        } else if (bVar instanceof n.b.a) {
            this.f13825d.q(((n.b.a) bVar).a());
        }
    }
}
