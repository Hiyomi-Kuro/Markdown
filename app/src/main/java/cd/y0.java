package cd;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ad.f[] f7381a = new ad.f[0];

    public static final Set a(ad.f fVar) {
        m9.t.e(fVar, "<this>");
        if (fVar instanceof l) {
            return ((l) fVar).a();
        }
        HashSet hashSet = new HashSet(fVar.q());
        int iQ = fVar.q();
        for (int i10 = 0; i10 < iQ; i10++) {
            hashSet.add(fVar.r(i10));
        }
        return hashSet;
    }

    public static final ad.f[] b(List list) {
        ad.f[] fVarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (fVarArr = (ad.f[]) list.toArray(new ad.f[0])) == null) ? f7381a : fVarArr;
    }
}
