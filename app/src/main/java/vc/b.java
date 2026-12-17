package vc;

import java.util.concurrent.Executor;
import oc.f0;
import oc.i1;
import tc.g0;
import tc.i0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends i1 implements Executor {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final vc.b f20925s = new vc.b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final f0 f20926t = m.f20946r.d0(i0.e("kotlinx.coroutines.io.parallelism", s9.g.e(64, g0.a()), 0, 0, 12, null));

    private b() {
    }

    @Override // oc.f0
    public void a0(c9.i iVar, Runnable runnable) {
        f20926t.a0(iVar, runnable);
    }

    @Override // oc.f0
    public void b0(c9.i iVar, Runnable runnable) {
        f20926t.b0(iVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        a0(c9.j.f7120p, runnable);
    }

    @Override // oc.f0
    public String toString() {
        return "Dispatchers.IO";
    }
}
