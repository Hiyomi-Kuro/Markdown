package qa;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f16971a = new m();

    private m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(ca.b bVar) {
        m9.t.e(bVar, "it");
        return f16971a.d(bVar);
    }

    private final boolean e(ca.b bVar) {
        if (z8.u.V(j.f16913a.c(), ob.e.k(bVar)) && bVar.l().isEmpty()) {
            return true;
        }
        if (!z9.i.h0(bVar)) {
            return false;
        }
        Collection collectionF = bVar.f();
        m9.t.d(collectionF, "getOverriddenDescriptors(...)");
        Collection<ca.b> collection = collectionF;
        if (collection.isEmpty()) {
            return false;
        }
        for (ca.b bVar2 : collection) {
            m mVar = f16971a;
            m9.t.b(bVar2);
            if (mVar.d(bVar2)) {
                return true;
            }
        }
        return false;
    }

    public final String b(ca.b bVar) {
        gb.f fVar;
        m9.t.e(bVar, "<this>");
        z9.i.h0(bVar);
        ca.b bVarI = ob.e.i(ob.e.w(bVar), false, l.f16967p, 1, null);
        if (bVarI == null || (fVar = (gb.f) j.f16913a.a().get(ob.e.o(bVarI))) == null) {
            return null;
        }
        return fVar.f();
    }

    public final boolean d(ca.b bVar) {
        m9.t.e(bVar, "callableMemberDescriptor");
        if (j.f16913a.d().contains(bVar.getName())) {
            return e(bVar);
        }
        return false;
    }
}
