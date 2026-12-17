package m;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final HashMap f14212t = new HashMap();

    public boolean contains(Object obj) {
        return this.f14212t.containsKey(obj);
    }

    @Override // m.b
    protected b.c h(Object obj) {
        return (b.c) this.f14212t.get(obj);
    }

    @Override // m.b
    public Object p(Object obj, Object obj2) {
        b.c cVarH = h(obj);
        if (cVarH != null) {
            return cVarH.f14218q;
        }
        this.f14212t.put(obj, m(obj, obj2));
        return null;
    }

    @Override // m.b
    public Object r(Object obj) {
        Object objR = super.r(obj);
        this.f14212t.remove(obj);
        return objR;
    }

    public Map.Entry s(Object obj) {
        if (contains(obj)) {
            return ((b.c) this.f14212t.get(obj)).f14220s;
        }
        return null;
    }
}
