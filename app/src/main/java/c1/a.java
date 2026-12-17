package c1;

import c.j0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends z8.j {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return h((Map.Entry) obj);
        }
        return false;
    }

    public final boolean h(Map.Entry entry) {
        if (j0.a(j0.a(entry) ? entry : null)) {
            return j(entry);
        }
        return false;
    }

    public abstract boolean j(Map.Entry entry);

    public final boolean m(Map.Entry entry) {
        if (j0.a(j0.a(entry) ? entry : null)) {
            return p(entry);
        }
        return false;
    }

    public abstract boolean p(Map.Entry entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return m((Map.Entry) obj);
        }
        return false;
    }
}
