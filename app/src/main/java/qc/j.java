package qc;

import java.util.concurrent.atomic.AtomicReferenceArray;
import oc.v2;
import tc.c0;
import tc.x;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends c0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f17095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f17096f;

    public j(long j10, j jVar, b bVar, int i10) {
        super(j10, jVar, i10);
        this.f17095e = bVar;
        this.f17096f = new AtomicReferenceArray(c.f17068b * 2);
    }

    private final void E(int i10, Object obj) {
        z().set(i10 * 2, obj);
    }

    private final /* synthetic */ AtomicReferenceArray z() {
        return this.f17096f;
    }

    public final Object A(int i10) {
        return z().get(i10 * 2);
    }

    public final Object B(int i10) {
        return z().get((i10 * 2) + 1);
    }

    public final void C(int i10, boolean z10) {
        if (z10) {
            y().P0((this.f19557c * ((long) c.f17068b)) + ((long) i10));
        }
        t();
    }

    public final Object D(int i10) {
        Object objA = A(i10);
        w(i10);
        return objA;
    }

    public final void F(int i10, Object obj) {
        z().set((i10 * 2) + 1, obj);
    }

    public final void G(int i10, Object obj) {
        E(i10, obj);
    }

    @Override // tc.c0
    public int r() {
        return c.f17068b;
    }

    @Override // tc.c0
    public void s(int i10, Throwable th, c9.i iVar) {
        l9.l lVar;
        l9.l lVar2;
        int i11 = c.f17068b;
        boolean z10 = i10 >= i11;
        if (z10) {
            i10 -= i11;
        }
        Object objA = A(i10);
        while (true) {
            Object objB = B(i10);
            if ((objB instanceof v2) || (objB instanceof u)) {
                if (v(i10, objB, z10 ? c.j() : c.i())) {
                    w(i10);
                    C(i10, !z10);
                    if (!z10 || (lVar = y().f17059q) == null) {
                        return;
                    }
                    x.b(lVar, objA, iVar);
                    return;
                }
            } else {
                if (objB == c.j() || objB == c.i()) {
                    break;
                }
                if (objB != c.p() && objB != c.q()) {
                    if (objB == c.f() || objB == c.f17070d || objB == c.z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objB).toString());
                }
            }
        }
        w(i10);
        if (!z10 || (lVar2 = y().f17059q) == null) {
            return;
        }
        x.b(lVar2, objA, iVar);
    }

    public final boolean v(int i10, Object obj, Object obj2) {
        return i.a(z(), (i10 * 2) + 1, obj, obj2);
    }

    public final void w(int i10) {
        E(i10, null);
    }

    public final Object x(int i10, Object obj) {
        return z().getAndSet((i10 * 2) + 1, obj);
    }

    public final b y() {
        b bVar = this.f17095e;
        m9.t.b(bVar);
        return bVar;
    }
}
