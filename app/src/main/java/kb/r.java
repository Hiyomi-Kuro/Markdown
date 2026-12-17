package kb;

import java.util.Collection;
import java.util.LinkedList;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r {
    public static final Collection b(Collection collection, l9.l lVar) {
        m9.t.e(collection, "<this>");
        m9.t.e(lVar, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        ic.k kVarA = ic.k.f12172r.a();
        while (!linkedList.isEmpty()) {
            Object objB0 = z8.u.b0(linkedList);
            ic.k kVarA2 = ic.k.f12172r.a();
            Collection collectionQ = o.q(objB0, linkedList, lVar, new q(kVarA2));
            m9.t.d(collectionQ, "extractMembersOverridableInBothWays(...)");
            if (collectionQ.size() == 1 && kVarA2.isEmpty()) {
                Object objW0 = z8.u.w0(collectionQ);
                m9.t.d(objW0, "single(...)");
                kVarA.add(objW0);
            } else {
                Object objL = o.L(collectionQ, lVar);
                ca.a aVar = (ca.a) lVar.m(objL);
                for (Object obj : collectionQ) {
                    m9.t.b(obj);
                    if (!o.B(aVar, (ca.a) lVar.m(obj))) {
                        kVarA2.add(obj);
                    }
                }
                if (!kVarA2.isEmpty()) {
                    kVarA.addAll(kVarA2);
                }
                kVarA.add(objL);
            }
        }
        return kVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 c(ic.k kVar, Object obj) {
        m9.t.b(obj);
        kVar.add(obj);
        return n0.f23721a;
    }
}
