package androidx.lifecycle;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t5.g f5032a = new t5.g();

    public /* synthetic */ void a(Closeable closeable) {
        m9.t.e(closeable, "closeable");
        t5.g gVar = this.f5032a;
        if (gVar != null) {
            gVar.d(closeable);
        }
    }

    public final void b(String str, AutoCloseable autoCloseable) {
        m9.t.e(str, "key");
        m9.t.e(autoCloseable, "closeable");
        t5.g gVar = this.f5032a;
        if (gVar != null) {
            gVar.e(str, autoCloseable);
        }
    }

    public final void c() {
        t5.g gVar = this.f5032a;
        if (gVar != null) {
            gVar.f();
        }
        e();
    }

    public final AutoCloseable d(String str) {
        m9.t.e(str, "key");
        t5.g gVar = this.f5032a;
        if (gVar != null) {
            return gVar.h(str);
        }
        return null;
    }

    protected void e() {
    }
}
