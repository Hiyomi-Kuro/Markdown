package rb;

import ca.f1;
import ca.y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends rb.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f17400d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f17402c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final k a(String str, Collection collection) {
            m9.t.e(str, "message");
            m9.t.e(collection, "types");
            Collection collection2 = collection;
            ArrayList arrayList = new ArrayList(z8.u.w(collection2, 10));
            Iterator it = collection2.iterator();
            while (it.hasNext()) {
                arrayList.add(((r0) it.next()).u());
            }
            ic.j jVarB = hc.a.b(arrayList);
            k kVarB = rb.b.f17335d.b(str, jVarB);
            return jVarB.size() <= 1 ? kVarB : new x(str, kVarB, null);
        }

        private a() {
        }
    }

    public /* synthetic */ x(String str, k kVar, m9.k kVar2) {
        this(str, kVar);
    }

    public static final k m(String str, Collection collection) {
        return f17400d.a(str, collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.a n(ca.a aVar) {
        m9.t.e(aVar, "$this$selectMostSpecificInEachOverridableGroup");
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.a o(f1 f1Var) {
        m9.t.e(f1Var, "$this$selectMostSpecificInEachOverridableGroup");
        return f1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.a p(y0 y0Var) {
        m9.t.e(y0Var, "$this$selectMostSpecificInEachOverridableGroup");
        return y0Var;
    }

    @Override // rb.a, rb.k
    public Collection b(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return kb.r.b(super.b(fVar, bVar), v.f17398p);
    }

    @Override // rb.a, rb.k
    public Collection d(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return kb.r.b(super.d(fVar, bVar), u.f17397p);
    }

    @Override // rb.a, rb.n
    public Collection f(d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        Collection collectionF = super.f(dVar, lVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionF) {
            if (((ca.m) obj) instanceof ca.a) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        y8.v vVar = new y8.v(arrayList, arrayList2);
        List list = (List) vVar.a();
        List list2 = (List) vVar.b();
        m9.t.c(list, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        return z8.u.u0(kb.r.b(list, w.f17399p), list2);
    }

    @Override // rb.a
    protected k i() {
        return this.f17402c;
    }

    private x(String str, k kVar) {
        this.f17401b = str;
        this.f17402c = kVar;
    }
}
