package p4;

import java.util.List;
import oc.m2;
import oc.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f15948a = new j();

    private j() {
    }

    public static /* synthetic */ i c(j jVar, a0 a0Var, q4.b bVar, List list, oc.j0 j0Var, l9.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        if ((i10 & 4) != 0) {
            list = z8.u.l();
        }
        if ((i10 & 8) != 0) {
            j0Var = oc.k0.a(x0.b().y(m2.b(null, 1, null)));
        }
        return jVar.a(a0Var, bVar, list, j0Var, aVar);
    }

    public final i a(a0 a0Var, q4.b bVar, List list, oc.j0 j0Var, l9.a aVar) {
        m9.t.e(a0Var, "serializer");
        m9.t.e(list, "migrations");
        m9.t.e(j0Var, "scope");
        m9.t.e(aVar, "produceFile");
        return b(new o(a0Var, null, aVar, 2, null), bVar, list, j0Var);
    }

    public final i b(e0 e0Var, q4.b bVar, List list, oc.j0 j0Var) {
        m9.t.e(e0Var, "storage");
        m9.t.e(list, "migrations");
        m9.t.e(j0Var, "scope");
        e aVar = bVar;
        if (bVar == null) {
            aVar = new q4.a();
        }
        return new k(e0Var, z8.u.e(h.f15929a.b(list)), aVar, j0Var);
    }
}
