package cd;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q extends p {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(yc.b bVar) {
        super(bVar, null);
        m9.t.e(bVar, "element");
    }

    protected Iterator t(Collection collection) {
        m9.t.e(collection, "<this>");
        return collection.iterator();
    }

public Iterator i(Object value) {
        return t((Collection) value);
    }

    protected int u(Collection collection) {
        m9.t.e(collection, "<this>");
        return collection.size();
    }

public int j(Object value) {
        return u((Collection) value);
    }
}
