package t5;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import m9.t;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f19367a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f19368b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f19369c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f19370d;

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                a4.f.a(autoCloseable);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final void d(AutoCloseable autoCloseable) {
        t.e(autoCloseable, "closeable");
        if (this.f19370d) {
            g(autoCloseable);
            return;
        }
        synchronized (this.f19367a) {
            this.f19369c.add(autoCloseable);
            n0 n0Var = n0.f23721a;
        }
    }

    public final void e(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        t.e(str, "key");
        t.e(autoCloseable, "closeable");
        if (this.f19370d) {
            g(autoCloseable);
            return;
        }
        synchronized (this.f19367a) {
            autoCloseable2 = (AutoCloseable) this.f19368b.put(str, autoCloseable);
        }
        g(autoCloseable2);
    }

    public final void f() {
        if (this.f19370d) {
            return;
        }
        this.f19370d = true;
        synchronized (this.f19367a) {
            try {
                Iterator it = this.f19368b.values().iterator();
                while (it.hasNext()) {
                    g((AutoCloseable) it.next());
                }
                Iterator it2 = this.f19369c.iterator();
                while (it2.hasNext()) {
                    g((AutoCloseable) it2.next());
                }
                this.f19369c.clear();
                n0 n0Var = n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final AutoCloseable h(String str) {
        AutoCloseable autoCloseable;
        t.e(str, "key");
        synchronized (this.f19367a) {
            autoCloseable = (AutoCloseable) this.f19368b.get(str);
        }
        return autoCloseable;
    }
}
