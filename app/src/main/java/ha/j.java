package ha;

import java.util.List;
import m9.t;
import ub.w;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f11657b = new j();

    private j() {
    }

    @Override // ub.w
    public void a(ca.b bVar) {
        t.e(bVar, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + bVar);
    }

    @Override // ub.w
    public void b(ca.e eVar, List list) {
        t.e(eVar, "descriptor");
        t.e(list, "unresolvedSuperClasses");
        throw new IllegalStateException("Incomplete hierarchy for class " + eVar.getName() + ", unresolved classes " + list);
    }
}
