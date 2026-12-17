package ca;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s0 {
    public static final void a(o0 o0Var, gb.c cVar, Collection collection) {
        m9.t.e(o0Var, "<this>");
        m9.t.e(cVar, "fqName");
        m9.t.e(collection, "packageFragments");
        if (o0Var instanceof t0) {
            ((t0) o0Var).a(cVar, collection);
        } else {
            collection.addAll(o0Var.b(cVar));
        }
    }

    public static final boolean b(o0 o0Var, gb.c cVar) {
        m9.t.e(o0Var, "<this>");
        m9.t.e(cVar, "fqName");
        return o0Var instanceof t0 ? ((t0) o0Var).c(cVar) : c(o0Var, cVar).isEmpty();
    }

    public static final List c(o0 o0Var, gb.c cVar) {
        m9.t.e(o0Var, "<this>");
        m9.t.e(cVar, "fqName");
        ArrayList arrayList = new ArrayList();
        a(o0Var, cVar, arrayList);
        return arrayList;
    }
}
