package z8;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a0 extends z {
    public static void A(List list, Comparator comparator) {
        m9.t.e(list, "<this>");
        m9.t.e(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }

    public static final void z(List list) {
        m9.t.e(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }
}
