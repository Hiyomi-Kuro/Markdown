package tc;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f19558a = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f19559b = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public d(d dVar) {
        this._prev$volatile = dVar;
    }

    private final d d() {
        d dVarH = h();
        while (dVarH != null && dVarH.k()) {
            dVarH = (d) f19559b.get(dVarH);
        }
        return dVarH;
    }

    private final d e() {
        d dVarF;
        d dVarF2 = f();
        m9.t.b(dVarF2);
        while (dVarF2.k() && (dVarF = dVarF2.f()) != null) {
            dVarF2 = dVarF;
        }
        return dVarF2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object g() {
        return f19558a.get(this);
    }

    public final void b() {
        f19559b.set(this, null);
    }

    public final d f() {
        Object objG = g();
        if (objG == c.a()) {
            return null;
        }
        return (d) objG;
    }

    public final d h() {
        return (d) f19559b.get(this);
    }

    public abstract boolean k();

    public final boolean l() {
        return f() == null;
    }

    public final boolean m() {
        return androidx.concurrent.futures.b.a(f19558a, this, null, c.a());
    }

    public final void n() {
        Object obj;
        if (l()) {
            return;
        }
        while (true) {
            d dVarD = d();
            d dVarE = e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f19559b;
            do {
                obj = atomicReferenceFieldUpdater.get(dVarE);
            } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, dVarE, obj, ((d) obj) == null ? null : dVarD));
            if (dVarD != null) {
                f19558a.set(dVarD, dVarE);
            }
            if (!dVarE.k() || dVarE.l()) {
                if (dVarD == null || !dVarD.k()) {
                    return;
                }
            }
        }
    }

    public final boolean o(d dVar) {
        return androidx.concurrent.futures.b.a(f19558a, this, null, dVar);
    }
}
