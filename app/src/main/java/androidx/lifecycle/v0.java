package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f5070a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.f5070a.values().iterator();
        while (it.hasNext()) {
            ((q0) it.next()).c();
        }
        this.f5070a.clear();
    }

    public final q0 b(String str) {
        m9.t.e(str, "key");
        return (q0) this.f5070a.get(str);
    }

    public final Set c() {
        return new HashSet(this.f5070a.keySet());
    }

    public final void d(String str, q0 q0Var) {
        m9.t.e(str, "key");
        m9.t.e(q0Var, "viewModel");
        q0 q0Var2 = (q0) this.f5070a.put(str, q0Var);
        if (q0Var2 != null) {
            q0Var2.c();
        }
    }
}
