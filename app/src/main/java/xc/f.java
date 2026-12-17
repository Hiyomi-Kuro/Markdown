package xc;

import c9.i;
import java.util.concurrent.atomic.AtomicReferenceArray;
import tc.c0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class f extends c0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f23257e;

    public f(long j10, f fVar, int i10) {
        super(j10, fVar, i10);
        this.f23257e = new AtomicReferenceArray(e.f());
    }

    @Override // tc.c0
    public int r() {
        return e.f();
    }

    @Override // tc.c0
    public void s(int i10, Throwable th, i iVar) {
        v().set(i10, e.c());
        t();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.f19557c + ", hashCode=" + hashCode() + ']';
    }

    public final /* synthetic */ AtomicReferenceArray v() {
        return this.f23257e;
    }
}
