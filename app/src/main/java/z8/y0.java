package z8;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {
    public static Set a(Set set) {
        m9.t.e(set, "builder");
        return ((a9.h) set).h();
    }

    public static Set b() {
        return new a9.h();
    }

    public static Set c(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        m9.t.d(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
