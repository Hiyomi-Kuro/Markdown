package ia;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends h implements xa.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f11993c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(gb.f fVar, Object[] objArr) {
        super(fVar, null);
        m9.t.e(objArr, "values");
        this.f11993c = objArr;
    }

    @Override // xa.e
    public List e() {
        Object[] objArr = this.f11993c;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            h.a aVar = h.f11987b;
            m9.t.b(obj);
            arrayList.add(aVar.a(obj, null));
        }
        return arrayList;
    }
}
