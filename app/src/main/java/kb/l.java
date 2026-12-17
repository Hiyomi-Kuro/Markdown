package kb;

import ca.k1;
import ca.y0;
import ca.z;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class l implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f13407a = new l();

    private l() {
    }

    private static Integer b(ca.m mVar, ca.m mVar2) {
        int iC = c(mVar2) - c(mVar);
        if (iC != 0) {
            return Integer.valueOf(iC);
        }
        if (i.B(mVar) && i.B(mVar2)) {
            return 0;
        }
        int iCompareTo = mVar.getName().compareTo(mVar2.getName());
        if (iCompareTo != 0) {
            return Integer.valueOf(iCompareTo);
        }
        return null;
    }

    private static int c(ca.m mVar) {
        if (i.B(mVar)) {
            return 8;
        }
        if (mVar instanceof ca.l) {
            return 7;
        }
        if (mVar instanceof y0) {
            return ((y0) mVar).n0() == null ? 6 : 5;
        }
        if (mVar instanceof z) {
            return ((z) mVar).n0() == null ? 4 : 3;
        }
        if (mVar instanceof ca.e) {
            return 2;
        }
        return mVar instanceof k1 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int a(ca.m mVar, ca.m mVar2) {
        Integer numB = b(mVar, mVar2);
        if (numB != null) {
            return numB.intValue();
        }
        return 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return a((ca.m) obj, (ca.m) obj2);
    }
}
