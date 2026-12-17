package ub;

import ca.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z0 {
    public static final q1 a(bb.c cVar, boolean z10, db.d dVar, db.h hVar, l9.l lVar, l9.l lVar2) {
        cc.j jVar;
        m9.t.e(cVar, "<this>");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(hVar, "typeTable");
        m9.t.e(lVar, "typeDeserializer");
        m9.t.e(lVar2, "typeOfPublicProperty");
        if (cVar.j1()) {
            gb.f fVarB = m0.b(dVar, cVar.L0());
            bb.r rVarI = db.g.i(cVar, hVar);
            if ((rVarI != null && (jVar = (cc.j) lVar.m(rVarI)) != null) || (jVar = (cc.j) lVar2.m(fVarB)) != null) {
                return new ca.a0(fVarB, jVar);
            }
            throw new IllegalStateException(("cannot determine underlying type for value class " + m0.b(dVar, cVar.H0()) + " with property " + fVarB).toString());
        }
        if (!z10 || !db.b.f9422k.d(cVar.G0()).booleanValue()) {
            return null;
        }
        List listW0 = cVar.w0();
        m9.t.d(listW0, "getConstructorList(...)");
        Iterator it = listW0.iterator();
        boolean z11 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z11) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (!db.b.f9425n.d(((bb.e) next).S()).booleanValue()) {
                if (!z11) {
                    z11 = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        bb.e eVar = (bb.e) obj;
        if (eVar == null) {
            return null;
        }
        List<bb.v> listV = eVar.V();
        m9.t.d(listV, "getValueParameterList(...)");
        ArrayList arrayList = new ArrayList(z8.u.w(listV, 10));
        for (bb.v vVar : listV) {
            gb.f fVarB2 = m0.b(dVar, vVar.S());
            m9.t.b(vVar);
            arrayList.add(y8.c0.a(fVarB2, lVar.m(db.g.r(vVar, hVar))));
        }
        return new ca.i0(arrayList);
    }
}
