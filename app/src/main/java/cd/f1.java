package cd;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f1 {
    public static final int b(ad.f fVar, ad.f[] fVarArr) {
        m9.t.e(fVar, "<this>");
        m9.t.e(fVarArr, "typeParams");
        int iHashCode = (fVar.n().hashCode() * 31) + Arrays.hashCode(fVarArr);
        Iterable iterableA = ad.i.a(fVar);
        Iterator it = iterableA.iterator();
        int iHashCode2 = 1;
        int i10 = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i11 = i10 * 31;
            String strN = ((ad.f) it.next()).n();
            if (strN != null) {
                iHashCode3 = strN.hashCode();
            }
            i10 = i11 + iHashCode3;
        }
        Iterator it2 = iterableA.iterator();
        while (it2.hasNext()) {
            int i12 = iHashCode2 * 31;
            ad.l lVarK = ((ad.f) it2.next()).k();
            iHashCode2 = i12 + (lVarK != null ? lVarK.hashCode() : 0);
        }
        return (((iHashCode * 31) + i10) * 31) + iHashCode2;
    }

    public static final String c(final ad.f fVar) {
        m9.t.e(fVar, "<this>");
        return z8.u.k0(s9.g.p(0, fVar.q()), ", ", fVar.n() + '(', ")", 0, null, new l9.l() { // from class: cd.e1
            @Override // l9.l
            public final Object m(Object obj) {
                return f1.d(fVar, ((Integer) obj).intValue());
            }
        }, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(ad.f fVar, int i10) {
        return fVar.r(i10) + ": " + fVar.t(i10).n();
    }
}
