package qc;

import java.util.concurrent.CancellationException;
import oc.r1;
import oc.x1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends oc.a implements qc.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final qc.d f17090s;

    public e(c9.i iVar, qc.d dVar, boolean z10, boolean z11) {
        super(iVar, z10, z11);
        this.f17090s = dVar;
    }

    @Override // oc.x1
    public void c0(Throwable th) {
        CancellationException cancellationExceptionW0 = x1.W0(this, th, null, 1, null);
        this.f17090s.d(cancellationExceptionW0);
        a0(cancellationExceptionW0);
    }

    @Override // oc.x1, oc.q1
    public final void d(CancellationException cancellationException) {
        if (A0()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new r1(f0(), null, this);
        }
        c0(cancellationException);
    }

    @Override // qc.t
    public Object e(Object obj, c9.e eVar) {
        return this.f17090s.e(obj, eVar);
    }

    protected final qc.d h1() {
        return this.f17090s;
    }

    @Override // qc.s
    public f iterator() {
        return this.f17090s.iterator();
    }

    @Override // qc.s
    public Object j() {
        return this.f17090s.j();
    }

    @Override // qc.s
    public Object k(c9.e eVar) {
        return this.f17090s.k(eVar);
    }

    @Override // qc.t
    public boolean m(Throwable th) {
        return this.f17090s.m(th);
    }

    @Override // qc.t
    public Object n(Object obj) {
        return this.f17090s.n(obj);
    }
}
