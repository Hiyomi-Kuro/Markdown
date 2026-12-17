package z5;

import android.os.Bundle;
import java.util.List;
import java.util.Map;
import m9.t;
import z8.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static Bundle a(Bundle bundle) {
        t.e(bundle, "source");
        return bundle;
    }

    public static final boolean b(Bundle bundle, String str) {
        t.e(str, "key");
        return bundle.containsKey(str);
    }

    public static final Bundle c(Bundle bundle, String str) {
        t.e(str, "key");
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        d.a(str);
        throw new y8.k();
    }

    public static final Bundle d(Bundle bundle, String str) {
        t.e(str, "key");
        return bundle.getBundle(str);
    }

    public static final List e(Bundle bundle, String str) {
        t.e(str, "key");
        return bundle.getStringArrayList(str);
    }

    public static final boolean f(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static final Map g(Bundle bundle) {
        Map mapD = p0.d(bundle.size());
        for (String str : bundle.keySet()) {
            t.b(str);
            mapD.put(str, bundle.get(str));
        }
        return p0.b(mapD);
    }
}
