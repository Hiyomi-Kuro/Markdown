package kb;

import ca.e0;
import ca.k1;
import ca.n0;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13385a = new a();

    /* JADX INFO: renamed from: kb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0247a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return b9.a.d(ob.e.o((ca.e) obj).a(), ob.e.o((ca.e) obj2).a());
        }
    }

    private a() {
    }

    private static final void b(ca.e eVar, LinkedHashSet linkedHashSet, rb.k kVar, boolean z10) {
        for (ca.m mVar : (java.lang.Iterable<ca.m>) rb.n.a.a(kVar, rb.d.f17358t, null, 2, null)) {
            if (mVar instanceof ca.e) {
                ca.e eVarV = (ca.e) mVar;
                if (eVarV.O()) {
                    gb.f name = eVarV.getName();
                    m9.t.d(name, "getName(...)");
                    ca.h hVarE = kVar.e(name, ka.d.WHEN_GET_ALL_DESCRIPTORS);
                    eVarV = hVarE instanceof ca.e ? (ca.e) hVarE : hVarE instanceof k1 ? ((k1) hVarE).v() : null;
                }
                if (eVarV != null) {
                    if (i.z(eVarV, eVar)) {
                        linkedHashSet.add(eVarV);
                    }
                    if (z10) {
                        rb.k kVarE0 = eVarV.E0();
                        m9.t.d(kVarE0, "getUnsubstitutedInnerClassesScope(...)");
                        b(eVar, linkedHashSet, kVarE0, z10);
                    }
                }
            }
        }
    }

    public Collection a(ca.e eVar, boolean z10) {
        Object next;
        ca.m mVarB;
        m9.t.e(eVar, "sealedClass");
        if (eVar.q() != e0.SEALED) {
            return z8.u.l();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z10) {
            Iterator it = ob.e.u(eVar).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((ca.m) next) instanceof n0));
            mVarB = (ca.m) next;
        } else {
            mVarB = eVar.b();
        }
        if (mVarB instanceof n0) {
            b(eVar, linkedHashSet, ((n0) mVarB).u(), z10);
        }
        rb.k kVarE0 = eVar.E0();
        m9.t.d(kVarE0, "getUnsubstitutedInnerClassesScope(...)");
        b(eVar, linkedHashSet, kVarE0, true);
        return z8.u.C0(linkedHashSet, new C0247a());
    }
}
