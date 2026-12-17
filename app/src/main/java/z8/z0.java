package z8;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z0 extends y0 {
    public static Set d() {
        return j0.f24333p;
    }

    public static LinkedHashSet e(Object... objArr) {
        m9.t.e(objArr, "elements");
        return (LinkedHashSet) s.u0(objArr, new LinkedHashSet(r0.e(objArr.length)));
    }

    public static final Set f(Set set) {
        m9.t.e(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : y0.c(set.iterator().next());
        }
        return d();
    }

    public static Set g(Object... objArr) {
        m9.t.e(objArr, "elements");
        return s.N0(objArr);
    }
}
