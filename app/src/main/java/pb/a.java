package pb;

import fa.k0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import m9.t;
import ta.k;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f16551b;

    public a(List list) {
        t.e(list, "inner");
        this.f16551b = list;
    }

    @Override // pb.f
    public void a(ca.e eVar, gb.f fVar, Collection collection, k kVar) {
        t.e(eVar, "thisDescriptor");
        t.e(fVar, "name");
        t.e(collection, "result");
        t.e(kVar, "c");
        Iterator it = this.f16551b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(eVar, fVar, collection, kVar);
        }
    }

    @Override // pb.f
    public void b(ca.e eVar, gb.f fVar, Collection collection, k kVar) {
        t.e(eVar, "thisDescriptor");
        t.e(fVar, "name");
        t.e(collection, "result");
        t.e(kVar, "c");
        Iterator it = this.f16551b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).b(eVar, fVar, collection, kVar);
        }
    }

    @Override // pb.f
    public List c(ca.e eVar, k kVar) {
        t.e(eVar, "thisDescriptor");
        t.e(kVar, "c");
        List list = this.f16551b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u.B(arrayList, ((f) it.next()).c(eVar, kVar));
        }
        return arrayList;
    }

    @Override // pb.f
    public List d(ca.e eVar, k kVar) {
        t.e(eVar, "thisDescriptor");
        t.e(kVar, "c");
        List list = this.f16551b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u.B(arrayList, ((f) it.next()).d(eVar, kVar));
        }
        return arrayList;
    }

    @Override // pb.f
    public void e(ca.e eVar, List list, k kVar) {
        t.e(eVar, "thisDescriptor");
        t.e(list, "result");
        t.e(kVar, "c");
        Iterator it = this.f16551b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).e(eVar, list, kVar);
        }
    }

    @Override // pb.f
    public k0 f(ca.e eVar, k0 k0Var, k kVar) {
        t.e(eVar, "thisDescriptor");
        t.e(k0Var, "propertyDescriptor");
        t.e(kVar, "c");
        Iterator it = this.f16551b.iterator();
        while (it.hasNext()) {
            k0Var = ((f) it.next()).f(eVar, k0Var, kVar);
        }
        return k0Var;
    }

    @Override // pb.f
    public List g(ca.e eVar, k kVar) {
        t.e(eVar, "thisDescriptor");
        t.e(kVar, "c");
        List list = this.f16551b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u.B(arrayList, ((f) it.next()).g(eVar, kVar));
        }
        return arrayList;
    }

    @Override // pb.f
    public void h(ca.e eVar, gb.f fVar, List list, k kVar) {
        t.e(eVar, "thisDescriptor");
        t.e(fVar, "name");
        t.e(list, "result");
        t.e(kVar, "c");
        Iterator it = this.f16551b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).h(eVar, fVar, list, kVar);
        }
    }
}
