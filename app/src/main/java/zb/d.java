package zb;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import yb.c1;
import yb.e0;
import yb.i0;
import yb.l0;
import yb.l2;
import yb.u0;
import yb.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static final l2 a(Collection collection) {
        c1 c1VarB1;
        m9.t.e(collection, "types");
        int size = collection.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (l2) z8.u.w0(collection);
        }
        Collection<l2> collection2 = collection;
        ArrayList arrayList = new ArrayList(z8.u.w(collection2, 10));
        boolean z10 = false;
        boolean z11 = false;
        for (l2 l2Var : collection2) {
            z10 = z10 || v0.a(l2Var);
            if (l2Var instanceof c1) {
                c1VarB1 = (c1) l2Var;
            } else {
                if (!(l2Var instanceof i0)) {
                    throw new y8.t();
                }
                if (e0.a(l2Var)) {
                    return l2Var;
                }
                c1VarB1 = ((i0) l2Var).b1();
                z11 = true;
            }
            arrayList.add(c1VarB1);
        }
        if (z10) {
            return ac.l.d(ac.k.J0, collection.toString());
        }
        if (!z11) {
            return z.f24671a.d(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(z8.u.w(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList2.add(l0.d((l2) it.next()));
        }
        z zVar = z.f24671a;
        return u0.e(zVar.d(arrayList), zVar.d(arrayList2));
    }
}
