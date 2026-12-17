package qa;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e0 e0Var) {
        super(e0Var);
        m9.t.e(e0Var, "javaTypeEnhancementState");
    }

    private final List B(mb.g gVar) {
        if (!(gVar instanceof mb.b)) {
            return gVar instanceof mb.k ? z8.u.e(((mb.k) gVar).c().i()) : z8.u.l();
        }
        Iterable iterable = (Iterable) ((mb.b) gVar).b();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            z8.u.B(arrayList, B((mb.g) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */

    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    protected Iterable A(da.c cVar) {
        da.h annotations;
        m9.t.e(cVar, "<this>");
        ca.e eVarL = ob.e.l(cVar);
        return (eVarL == null || (annotations = eVarL.getAnnotations()) == null) ? z8.u.l() : annotations;
    }

    @Override // qa.b
    public Iterable m(Object obj) {
        return A((da.c) obj);
    }

    @Override // qa.b
    public boolean o() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */

    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    protected Iterable x(da.c cVar, boolean z10) {
        m9.t.e(cVar, "<this>");
        Map mapA = cVar.a();
        ArrayList arrayList = new ArrayList();
        for (Object entryObject : mapA.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            z8.u.B(arrayList, (!z10 || m9.t.a((gb.f) entry.getKey(), j0.f16921c)) ? B((mb.g) entry.getValue()) : z8.u.l());
        }
        return arrayList;
    }

    @Override // qa.b
    public Iterable c(Object obj, boolean z10) {
        return x((da.c) obj, z10);
    }

    /* JADX INFO: Access modifiers changed from: protected */

    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    protected gb.c y(da.c cVar) {
        m9.t.e(cVar, "<this>");
        return cVar.e();
    }

    @Override // qa.b
    public gb.c k(Object obj) {
        return y((da.c) obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */

    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    protected Object z(da.c cVar) {
        m9.t.e(cVar, "<this>");
        ca.e eVarL = ob.e.l(cVar);
        m9.t.b(eVarL);
        return eVarL;
    }

    @Override // qa.b
    public Object l(Object obj) {
        return z((da.c) obj);
    }
}
