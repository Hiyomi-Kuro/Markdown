package vc;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.uuid.Uuid;
import m9.o0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f20947b = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f20948c = AtomicIntegerFieldUpdater.newUpdater(n.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f20949d = AtomicIntegerFieldUpdater.newUpdater(n.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f20950e = AtomicIntegerFieldUpdater.newUpdater(n.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray f20951a = new AtomicReferenceArray(Uuid.SIZE_BITS);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    private final h b(h hVar) {
        if (e() == 127) {
            return hVar;
        }
        if (hVar.f20935q.b() == 1) {
            f20950e.incrementAndGet(this);
        }
        int i10 = f20948c.get(this) & 127;
        while (this.f20951a.get(i10) != null) {
            Thread.yield();
        }
        this.f20951a.lazySet(i10, hVar);
        f20948c.incrementAndGet(this);
        return null;
    }

    private final void c(h hVar) {
        if (hVar == null || hVar.f20935q.b() != 1) {
            return;
        }
        f20950e.decrementAndGet(this);
    }

    private final int e() {
        return f20948c.get(this) - f20949d.get(this);
    }

    private final h m() {
        h hVar;
        while (true) {
            int i10 = f20949d.get(this);
            if (i10 - f20948c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (f20949d.compareAndSet(this, i10, i10 + 1) && (hVar = (h) this.f20951a.getAndSet(i11, null)) != null) {
                c(hVar);
                return hVar;
            }
        }
    }

    private final boolean n(d dVar) {
        h hVarM = m();
        if (hVarM == null) {
            return false;
        }
        dVar.a(hVarM);
        return true;
    }

    private final h o(boolean z10) {
        while (true) {
            h hVar = (h) f20947b.get(this);
            if (hVar != null && (hVar.f20935q.b() == 1) == z10) {
                if (androidx.concurrent.futures.b.a(f20947b, this, hVar, null)) {
                    return hVar;
                }
                continue;
            }
            int i10 = f20949d.get(this);
            int i11 = f20948c.get(this);
            while (i10 != i11) {
                if (z10 && f20950e.get(this) == 0) {
                    return null;
                }
                i11--;
                h hVarQ = q(i11, z10);
                if (hVarQ != null) {
                    return hVarQ;
                }
            }
            return null;
        }
    }

    private final h p(int i10) {
        int i11 = f20949d.get(this);
        int i12 = f20948c.get(this);
        boolean z10 = i10 == 1;
        while (i11 != i12) {
            if (z10 && f20950e.get(this) == 0) {
                return null;
            }
            int i13 = i11 + 1;
            h hVarQ = q(i11, z10);
            if (hVarQ != null) {
                return hVarQ;
            }
            i11 = i13;
        }
        return null;
    }

    private final h q(int i10, boolean z10) {
        int i11 = i10 & 127;
        h hVar = (h) this.f20951a.get(i11);
        if (hVar != null) {
            if ((hVar.f20935q.b() == 1) == z10 && qc.i.a(this.f20951a, i11, hVar, null)) {
                if (z10) {
                    f20950e.decrementAndGet(this);
                }
                return hVar;
            }
        }
        return null;
    }

    private final long s(int i10, o0 o0Var) {
        h hVar;
        do {
            hVar = (h) f20947b.get(this);
            if (hVar == null) {
                return -2L;
            }
            if (((hVar.f20935q.b() != 1 ? 2 : 1) & i10) == 0) {
                return -2L;
            }
            long jA = l.f20943f.a() - hVar.f20934p;
            long j10 = l.f20939b;
            if (jA < j10) {
                return j10 - jA;
            }
        } while (!androidx.concurrent.futures.b.a(f20947b, this, hVar, null));
        o0Var.f14422p = hVar;
        return -1L;
    }

    public final h a(h hVar, boolean z10) {
        if (z10) {
            return b(hVar);
        }
        h hVar2 = (h) f20947b.getAndSet(this, hVar);
        if (hVar2 == null) {
            return null;
        }
        return b(hVar2);
    }

    public final int i() {
        return f20947b.get(this) != null ? e() + 1 : e();
    }

    public final void j(d dVar) {
        h hVar = (h) f20947b.getAndSet(this, null);
        if (hVar != null) {
            dVar.a(hVar);
        }
        while (n(dVar)) {
        }
    }

    public final h k() {
        h hVar = (h) f20947b.getAndSet(this, null);
        return hVar == null ? m() : hVar;
    }

    public final h l() {
        return o(true);
    }

    public final long r(int i10, o0 o0Var) {
        h hVarM = i10 == 3 ? m() : p(i10);
        if (hVarM == null) {
            return s(i10, o0Var);
        }
        o0Var.f14422p = hVarM;
        return -1L;
    }
}
