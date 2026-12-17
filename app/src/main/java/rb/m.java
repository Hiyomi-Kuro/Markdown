package rb;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m {
    public static final Set a(Iterable iterable) {
        m9.t.e(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set setG = ((k) it.next()).g();
            if (setG == null) {
                return null;
            }
            z8.u.B(hashSet, setG);
        }
        return hashSet;
    }
}
