package t5;

import c9.i;
import m9.t;
import oc.j0;
import oc.v1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements AutoCloseable, j0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final i f19364p;

    public b(i iVar) {
        t.e(iVar, "coroutineContext");
        this.f19364p = iVar;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        v1.e(getCoroutineContext(), null, 1, null);
    }

    @Override // oc.j0
    public i getCoroutineContext() {
        return this.f19364p;
    }
}
