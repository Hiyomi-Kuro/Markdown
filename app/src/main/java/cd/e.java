package cd;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ad.f f7275b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(yc.b bVar) {
        super(bVar);
        m9.t.e(bVar, "element");
        this.f7275b = new d(bVar.a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected List A(ArrayList arrayList) {
        m9.t.e(arrayList, "<this>");
        return arrayList;
    }

    @Override
    public Object q(Object value) {
        return A((ArrayList) value);
    }

    @Override // cd.p, yc.b, yc.j, yc.a
    public ad.f a() {
        return this.f7275b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public ArrayList f() {
        return new ArrayList();
    }

    protected int w(ArrayList arrayList) {
        m9.t.e(arrayList, "<this>");
        return arrayList.size();
    }

    public int g(Object value) {
        return w((ArrayList) value);
    }

    protected void x(ArrayList arrayList, int i10) {
        m9.t.e(arrayList, "<this>");
        arrayList.ensureCapacity(i10);
    }

    public void h(Object value, int size) {
        x((ArrayList) value, size);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected void y(ArrayList arrayList, int i10, Object obj) {
        m9.t.e(arrayList, "<this>");
        arrayList.add(i10, obj);
    }

    @Override
    public void s(Object value, int index, Object element) {
        y((ArrayList) value, index, element);
    }



    /* JADX INFO: Access modifiers changed from: protected */
    protected ArrayList z(List list) {
        m9.t.e(list, "<this>");
        ArrayList arrayList = list instanceof ArrayList ? (ArrayList) list : null;
        return arrayList == null ? new ArrayList(list) : arrayList;
    }

    @Override
    public Object p(Object value) {
        return z((List) value);
    }
}
