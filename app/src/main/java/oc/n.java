package oc;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class n extends v0 implements m, e9.e, v2 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f14999u = AtomicIntegerFieldUpdater.newUpdater(n.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15000v = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15001w = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final c9.e f15002s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c9.i f15003t;

    public n(c9.e eVar, int i10) {
        super(i10);
        this.f15002s = eVar;
        this.f15003t = eVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = d.f14950a;
    }

    private final y0 D() {
        q1 q1Var = (q1) getContext().c(q1.f15017k);
        if (q1Var == null) {
            return null;
        }
        y0 y0VarM = v1.m(q1Var, true, false, new r(this), 2, null);
        androidx.concurrent.futures.b.a(f15001w, this, null, y0VarM);
        return y0VarM;
    }

    private final void E(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15000v;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof d)) {
                if (obj2 instanceof l ? true : obj2 instanceof tc.c0) {
                    I(obj, obj2);
                } else {
                    if (obj2 instanceof a0) {
                        a0 a0Var = (a0) obj2;
                        if (!a0Var.c()) {
                            I(obj, obj2);
                        }
                        if (obj2 instanceof q) {
                            Throwable th = a0Var.f14941a;
                            if (obj instanceof l) {
                                l((l) obj, th);
                                return;
                            } else {
                                m9.t.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                                n((tc.c0) obj, th);
                                return;
                            }
                        }
                        return;
                    }
                    if (obj2 instanceof z) {
                        z zVar = (z) obj2;
                        if (zVar.f15069b != null) {
                            I(obj, obj2);
                        }
                        if (obj instanceof tc.c0) {
                            return;
                        }
                        m9.t.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        l lVar = (l) obj;
                        if (zVar.c()) {
                            l(lVar, zVar.f15072e);
                            return;
                        } else {
                            if (androidx.concurrent.futures.b.a(f15000v, this, obj2, z.b(zVar, null, lVar, null, null, null, 29, null))) {
                                return;
                            }
                        }
                    } else {
                        if (obj instanceof tc.c0) {
                            return;
                        }
                        m9.t.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        if (androidx.concurrent.futures.b.a(f15000v, this, obj2, new z(obj2, (l) obj, null, null, null, 28, null))) {
                            return;
                        }
                    }
                }
            } else if (androidx.concurrent.futures.b.a(f15000v, this, obj2, obj)) {
                return;
            }
        }
    }

    private final boolean G() {
        if (!w0.c(this.f15035r)) {
            return false;
        }
        c9.e eVar = this.f15002s;
        m9.t.c(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((tc.j) eVar).q();
    }

    private final void I(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    private final void O(Object obj, int i10, l9.l lVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15000v;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof f2)) {
                Object obj3 = obj;
                l9.l lVar2 = lVar;
                if (obj2 instanceof q) {
                    q qVar = (q) obj2;
                    if (qVar.e()) {
                        if (lVar2 != null) {
                            m(lVar2, qVar.f14941a);
                            return;
                        }
                        return;
                    }
                }
                k(obj3);
                throw new y8.k();
            }
            Object obj4 = obj;
            int i11 = i10;
            l9.l lVar3 = lVar;
            if (androidx.concurrent.futures.b.a(f15000v, this, obj2, R((f2) obj2, obj4, i11, lVar3, null))) {
                r();
                s(i11);
                return;
            } else {
                obj = obj4;
                i10 = i11;
                lVar = lVar3;
            }
        }
    }

    static /* synthetic */ void P(n nVar, Object obj, int i10, l9.l lVar, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        nVar.O(obj, i10, lVar);
    }

    private final Object R(f2 f2Var, Object obj, int i10, l9.l lVar, Object obj2) {
        if (obj instanceof a0) {
            return obj;
        }
        if ((w0.b(i10) || obj2 != null) && !(lVar == null && !(f2Var instanceof l) && obj2 == null)) {
            return new z(obj, f2Var instanceof l ? (l) f2Var : null, lVar, obj2, null, 16, null);
        }
        return obj;
    }

    private final boolean S() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f14999u;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f14999u.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    private final tc.f0 T(Object obj, Object obj2, l9.l lVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15000v;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof f2)) {
                Object obj4 = obj2;
                if ((obj3 instanceof z) && obj4 != null && ((z) obj3).f15071d == obj4) {
                    return o.f15005a;
                }
                return null;
            }
            Object obj5 = obj;
            Object obj6 = obj2;
            l9.l lVar2 = lVar;
            if (androidx.concurrent.futures.b.a(f15000v, this, obj3, R((f2) obj3, obj5, this.f15035r, lVar2, obj6))) {
                r();
                return o.f15005a;
            }
            obj = obj5;
            lVar = lVar2;
            obj2 = obj6;
        }
    }

    private final boolean U() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f14999u;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f14999u.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    private final Void k(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void n(tc.c0 c0Var, Throwable th) {
        int i10 = f14999u.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            c0Var.s(i10, th, getContext());
        } catch (Throwable th2) {
            h0.a(getContext(), new c0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean p(Throwable th) {
        if (!G()) {
            return false;
        }
        c9.e eVar = this.f15002s;
        m9.t.c(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((tc.j) eVar).r(th);
    }

    private final void r() {
        if (G()) {
            return;
        }
        q();
    }

    private final void s(int i10) {
        if (S()) {
            return;
        }
        w0.a(this, i10);
    }

    private final y0 u() {
        return (y0) f15001w.get(this);
    }

    private final String x() {
        Object objW = w();
        if (objW instanceof f2) {
            return "Active";
        }
        return objW instanceof q ? "Cancelled" : "Completed";
    }

    @Override // oc.m
    public void B(f0 f0Var, Object obj) {
        c9.e eVar = this.f15002s;
        tc.j jVar = eVar instanceof tc.j ? (tc.j) eVar : null;
        P(this, obj, (jVar != null ? jVar.f19569s : null) == f0Var ? 4 : this.f15035r, null, 4, null);
    }

    public void C() {
        y0 y0VarD = D();
        if (y0VarD != null && f()) {
            y0VarD.a();
            f15001w.set(this, e2.f14973p);
        }
    }

    public final void F(l lVar) {
        E(lVar);
    }

    @Override // oc.m
    public void H(Object obj, l9.l lVar) {
        O(obj, this.f15035r, lVar);
    }

    @Override // oc.m
    public Object J(Throwable th) {
        return T(new a0(th, false, 2, null), null, null);
    }

    protected String K() {
        return "CancellableContinuation";
    }

    public final void L(Throwable th) {
        if (p(th)) {
            return;
        }
        Q(th);
        r();
    }

    public final void M() {
        Throwable thT;
        c9.e eVar = this.f15002s;
        tc.j jVar = eVar instanceof tc.j ? (tc.j) eVar : null;
        if (jVar == null || (thT = jVar.t(this)) == null) {
            return;
        }
        q();
        Q(thT);
    }

    public final boolean N() {
        Object obj = f15000v.get(this);
        if ((obj instanceof z) && ((z) obj).f15071d != null) {
            q();
            return false;
        }
        f14999u.set(this, 536870911);
        f15000v.set(this, d.f14950a);
        return true;
    }

    @Override // oc.m
    public boolean Q(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15000v;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof f2)) {
                return false;
            }
        } while (!androidx.concurrent.futures.b.a(f15000v, this, obj, new q(this, th, (obj instanceof l) || (obj instanceof tc.c0))));
        f2 f2Var = (f2) obj;
        if (f2Var instanceof l) {
            l((l) obj, th);
        } else if (f2Var instanceof tc.c0) {
            n((tc.c0) obj, th);
        }
        r();
        s(this.f15035r);
        return true;
    }

    @Override // oc.m
    public Object W(Object obj, Object obj2, l9.l lVar) {
        return T(obj, obj2, lVar);
    }

    @Override // oc.m
    public void Y(Object obj) {
        s(this.f15035r);
    }

    @Override // oc.v2
    public void a(tc.c0 c0Var, int i10) {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f14999u;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        E(c0Var);
    }

    @Override // oc.v0
    public void b(Object obj, Throwable th) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15000v;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof f2) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof a0) {
                return;
            }
            if (obj2 instanceof z) {
                z zVar = (z) obj2;
                if (zVar.c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = th;
                th2 = th3;
                if (androidx.concurrent.futures.b.a(f15000v, this, obj2, z.b(zVar, null, null, null, null, th3, 15, null))) {
                    zVar.d(this, th2);
                    return;
                }
            } else {
                th2 = th;
                if (androidx.concurrent.futures.b.a(f15000v, this, obj2, new z(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // oc.v0
    public final c9.e c() {
        return this.f15002s;
    }

    @Override // oc.v0
    public Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // oc.v0
    public Object e(Object obj) {
        return obj instanceof z ? ((z) obj).f15068a : obj;
    }

    @Override // oc.m
    public boolean f() {
        return !(w() instanceof f2);
    }

    @Override // e9.e
    public e9.e g() {
        c9.e eVar = this.f15002s;
        if (eVar instanceof e9.e) {
            return (e9.e) eVar;
        }
        return null;
    }

    @Override // c9.e
    public c9.i getContext() {
        return this.f15003t;
    }

    @Override // oc.m
    public void h(l9.l lVar) {
        p.c(this, new l.a(lVar));
    }

    @Override // oc.v0
    public Object j() {
        return w();
    }

    public final void l(l lVar, Throwable th) {
        try {
            lVar.c(th);
        } catch (Throwable th2) {
            h0.a(getContext(), new c0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void m(l9.l lVar, Throwable th) {
        try {
            lVar.m(th);
        } catch (Throwable th2) {
            h0.a(getContext(), new c0("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // c9.e
    public void o(Object obj) {
        P(this, d0.c(obj, this), this.f15035r, null, 4, null);
    }

    public final void q() {
        y0 y0VarU = u();
        if (y0VarU == null) {
            return;
        }
        y0VarU.a();
        f15001w.set(this, e2.f14973p);
    }

    public Throwable t(q1 q1Var) {
        return q1Var.v();
    }

    public String toString() {
        return K() + '(' + n0.c(this.f15002s) + "){" + x() + "}@" + n0.b(this);
    }

    public final <T extends Throwable> Object v() throws T {
        q1 q1Var;
        boolean zG = G();
        if (U()) {
            if (u() == null) {
                D();
            }
            if (zG) {
                M();
            }
            return d9.b.f();
        }
        if (zG) {
            M();
        }
        Object objW = w();
        if (objW instanceof a0) {
            throw (T) ((a0) objW).f14941a;
        }
        if (!w0.b(this.f15035r) || (q1Var = (q1) getContext().c(q1.f15017k)) == null || q1Var.b()) {
            return e(objW);
        }
        CancellationException cancellationExceptionV = q1Var.v();
        b(objW, cancellationExceptionV);
        throw cancellationExceptionV;
    }

    public final Object w() {
        return f15000v.get(this);
    }
}
