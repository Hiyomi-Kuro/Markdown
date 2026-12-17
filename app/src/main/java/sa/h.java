package sa;

import ca.g1;
import ca.s1;
import fa.u0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import m9.t;
import rb.k;
import ua.z0;
import y8.v;
import yb.r0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public static final List a(Collection collection, Collection collection2, ca.a aVar) {
        t.e(collection, "newValueParameterTypes");
        t.e(collection2, "oldValueParameters");
        ca.a aVar2 = aVar;
        t.e(aVar2, "newOwner");
        collection.size();
        collection2.size();
        List<v> listR0 = u.R0(collection, collection2);
        ArrayList arrayList = new ArrayList(u.w(listR0, 10));
        for (v vVar : listR0) {
            r0 r0Var = (r0) vVar.a();
            s1 s1Var = (s1) vVar.b();
            int index = s1Var.getIndex();
            da.h annotations = s1Var.getAnnotations();
            gb.f name = s1Var.getName();
            t.d(name, "getName(...)");
            boolean zY0 = s1Var.y0();
            boolean zD0 = s1Var.d0();
            boolean zB0 = s1Var.b0();
            r0 r0VarK = s1Var.m0() != null ? ob.e.s(aVar2).i().k(r0Var) : null;
            g1 g1VarN = s1Var.n();
            t.d(g1VarN, "getSource(...)");
            arrayList.add(new u0(aVar2, null, index, annotations, name, r0Var, zY0, zD0, zB0, r0VarK, g1VarN));
            aVar2 = aVar;
        }
        return arrayList;
    }

    public static final z0 b(ca.e eVar) {
        t.e(eVar, "<this>");
        ca.e eVarX = ob.e.x(eVar);
        if (eVarX == null) {
            return null;
        }
        k kVarV = eVarX.V();
        z0 z0Var = kVarV instanceof z0 ? (z0) kVarV : null;
        return z0Var == null ? b(eVarX) : z0Var;
    }
}
