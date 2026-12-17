package q;

import java.util.LinkedHashMap;
import java.util.Set;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f16596a;

    public c(int i10, float f10) {
        this.f16596a = new LinkedHashMap(i10, f10, true);
    }

    public final Object a(Object obj) {
        t.e(obj, "key");
        return this.f16596a.get(obj);
    }

    public final Set b() {
        Set setEntrySet = this.f16596a.entrySet();
        t.d(setEntrySet, "<get-entries>(...)");
        return setEntrySet;
    }

    public final boolean c() {
        return this.f16596a.isEmpty();
    }

    public final Object d(Object obj, Object obj2) {
        t.e(obj, "key");
        t.e(obj2, "value");
        return this.f16596a.put(obj, obj2);
    }

    public final Object e(Object obj) {
        t.e(obj, "key");
        return this.f16596a.remove(obj);
    }
}
