package ba;

import ca.l1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import yb.c1;
import yb.v1;
import z8.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y {
    public static final v1 a(ca.e eVar, ca.e eVar2) {
        m9.t.e(eVar, "from");
        m9.t.e(eVar2, "to");
        eVar.z().size();
        eVar2.z().size();
        v1.a aVar = v1.f24021c;
        List listZ = eVar.z();
        m9.t.d(listZ, "getDeclaredTypeParameters(...)");
        ArrayList arrayList = new ArrayList(z8.u.w(listZ, 10));
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            arrayList.add(((l1) it.next()).o());
        }
        List listZ2 = eVar2.z();
        m9.t.d(listZ2, "getDeclaredTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(z8.u.w(listZ2, 10));
        Iterator it2 = listZ2.iterator();
        while (it2.hasNext()) {
            c1 c1VarW = ((l1) it2.next()).w();
            m9.t.d(c1VarW, "getDefaultType(...)");
            arrayList2.add(dc.d.d(c1VarW));
        }
        return v1.a.e(aVar, p0.r(z8.u.R0(arrayList, arrayList2)), false, 2, null);
    }
}
