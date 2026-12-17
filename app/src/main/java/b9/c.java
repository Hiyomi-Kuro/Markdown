package b9;

import java.util.Comparator;
import l9.l;
import m9.t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static int a(l[] selectors, Object first, Object second) {
        return c(selectors, first, second);
    }

    public static Comparator b(final l... lVarArr) {
        t.e(lVarArr, "selectors");
        if (lVarArr.length > 0) {
            return new Comparator() { // from class: b9.b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return c.a(lVarArr, obj, obj2);
                }
            };
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(l[] lVarArr, Object obj, Object obj2) {
        return e(obj, obj2, lVarArr);
    }

    public static int d(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    private static final int e(Object obj, Object obj2, l[] lVarArr) {
        for (l lVar : lVarArr) {
            int iD = d((Comparable) lVar.m(obj), (Comparable) lVar.m(obj2));
            if (iD != 0) {
                return iD;
            }
        }
        return 0;
    }
}
