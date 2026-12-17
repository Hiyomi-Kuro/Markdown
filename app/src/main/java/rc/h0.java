package rc;

import java.util.concurrent.atomic.AtomicReference;
import s.e1;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class h0 extends sc.d<f0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f17456a = new AtomicReference(null);

    @Override // sc.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(f0 f0Var) {
        if (tc.e.a(this.f17456a) != null) {
            return false;
        }
        tc.e.b(this.f17456a, g0.b());
        return true;
    }

    public final Object e(c9.e eVar) {
        oc.n nVar = new oc.n(d9.b.c(eVar), 1);
        nVar.C();
        if (!e1.a(this.f17456a, g0.b(), nVar)) {
            y8.x.a aVar = y8.x.f23732q;
            nVar.o(y8.x.b(n0.f23721a));
        }
        Object objV = nVar.v();
        if (objV == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objV == d9.b.f() ? objV : n0.f23721a;
    }

    @Override // sc.d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c9.e[] b(f0 f0Var) {
        tc.e.b(this.f17456a, null);
        return sc.c.f18327a;
    }

    public final void g() {
        AtomicReference atomicReference = this.f17456a;
        while (true) {
            Object objA = tc.e.a(atomicReference);
            if (objA == null || objA == g0.c()) {
                return;
            }
            if (objA == g0.b()) {
                if (e1.a(this.f17456a, objA, g0.c())) {
                    return;
                }
            } else if (e1.a(this.f17456a, objA, g0.b())) {
                y8.x.a aVar = y8.x.f23732q;
                ((oc.n) objA).o(y8.x.b(n0.f23721a));
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = this.f17456a.getAndSet(g0.b());
        m9.t.b(andSet);
        return andSet == g0.c();
    }
}
