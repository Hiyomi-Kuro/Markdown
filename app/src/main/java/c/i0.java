package c;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f6858b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l9.a f6859c;

    public i0(boolean z10) {
        this.f6857a = z10;
    }

    public final void a(__NativeAlias_c_84a516 cVar) {
        m9.t.e(cVar, "cancellable");
        this.f6858b.add(cVar);
    }

    public final l9.a b() {
        return this.f6859c;
    }

    public void c() {
    }

    public abstract void d();

    public void e(b bVar) {
        m9.t.e(bVar, "backEvent");
    }

    public void f(b bVar) {
        m9.t.e(bVar, "backEvent");
    }

    public final boolean g() {
        return this.f6857a;
    }

    public final void h() {
        Iterator it = this.f6858b.iterator();
        while (it.hasNext()) {
            ((__NativeAlias_c_84a516) it.next()).cancel();
        }
    }

    public final void i(__NativeAlias_c_84a516 cVar) {
        m9.t.e(cVar, "cancellable");
        this.f6858b.remove(cVar);
    }

    public final void j(boolean z10) {
        this.f6857a = z10;
        l9.a aVar = this.f6859c;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final void k(l9.a aVar) {
        this.f6859c = aVar;
    }
}
