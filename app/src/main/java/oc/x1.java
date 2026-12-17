package oc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class x1 implements q1, u, g2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15043p = AtomicReferenceFieldUpdater.newUpdater(x1.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15044q = AtomicReferenceFieldUpdater.newUpdater(x1.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a extends n {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final x1 f15045x;

        public a(c9.e eVar, x1 x1Var) {
            super(eVar, 1);
            this.f15045x = x1Var;
        }

        @Override // oc.n
        protected String K() {
            return "AwaitContinuation";
        }

        @Override // oc.n
        public Throwable t(q1 q1Var) {
            Throwable thF;
            Object objT0 = this.f15045x.t0();
            if (!(objT0 instanceof c) || (thF = ((c) objT0).f()) == null) {
                return objT0 instanceof a0 ? ((a0) objT0).f14941a : q1Var.v();
            }
            return thF;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b extends w1 {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final x1 f15046t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final c f15047u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final t f15048v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final Object f15049w;

        public b(x1 x1Var, c cVar, t tVar, Object obj) {
            this.f15046t = x1Var;
            this.f15047u = cVar;
            this.f15048v = tVar;
            this.f15049w = obj;
        }

        @Override // oc.n1
        public void c(Throwable th) {
            this.f15046t.i0(this.f15047u, this.f15048v, this.f15049w);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c implements l1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f15050q = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f15051r = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f15052s = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final c2 f15053p;

        public c(c2 c2Var, boolean z10, Throwable th) {
            this.f15053p = c2Var;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        private final ArrayList c() {
            return new ArrayList(4);
        }

        private final Object e() {
            return f15052s.get(this);
        }

        private final void o(Object obj) {
            f15052s.set(this, obj);
        }

        public final void a(Throwable th) {
            Throwable thF = f();
            if (thF == null) {
                p(th);
                return;
            }
            if (th == thF) {
                return;
            }
            Object objE = e();
            if (objE == null) {
                o(th);
                return;
            }
            if (objE instanceof Throwable) {
                if (th == objE) {
                    return;
                }
                ArrayList arrayListC = c();
                arrayListC.add(objE);
                arrayListC.add(th);
                o(arrayListC);
                return;
            }
            if (objE instanceof ArrayList) {
                ((ArrayList) objE).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objE).toString());
        }

        @Override // oc.l1
        public boolean b() {
            return f() == null;
        }

        @Override // oc.l1
        public c2 d() {
            return this.f15053p;
        }

        public final Throwable f() {
            return (Throwable) f15051r.get(this);
        }

        public final boolean j() {
            return f() != null;
        }

        public final boolean k() {
            return f15050q.get(this) != 0;
        }

        public final boolean l() {
            return e() == y1.e();
        }

        public final List m(Throwable th) {
            ArrayList arrayListC;
            Object objE = e();
            if (objE == null) {
                arrayListC = c();
            } else if (objE instanceof Throwable) {
                ArrayList arrayListC2 = c();
                arrayListC2.add(objE);
                arrayListC = arrayListC2;
            } else {
                if (!(objE instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objE).toString());
                }
                arrayListC = (ArrayList) objE;
            }
            Throwable thF = f();
            if (thF != null) {
                arrayListC.add(0, thF);
            }
            if (th != null && !m9.t.a(th, thF)) {
                arrayListC.add(th);
            }
            o(y1.e());
            return arrayListC;
        }

        public final void n(boolean z10) {
            f15050q.set(this, z10 ? 1 : 0);
        }

        public final void p(Throwable th) {
            f15051r.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + j() + ", completing=" + k() + ", rootCause=" + f() + ", exceptions=" + e() + ", list=" + d() + ']';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends tc.q.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ x1 f15054d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f15055e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(tc.q qVar, x1 x1Var, Object obj) {
            super(qVar);
            this.f15054d = x1Var;
            this.f15055e = obj;
        }


        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Object g(tc.q qVar) {
            if (this.f15054d.t0() == this.f15055e) {
                return null;
            }
            return tc.p.a();
        }

        public Object e(Object obj) {
            return g((tc.q) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class e extends e9.k implements l9.p {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f15056r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f15057s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15058t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f15059u;

        e(c9.e eVar) {
            super(2, eVar);
        }


        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object C(kc.j jVar, c9.e eVar) {
            return ((e) a(jVar, eVar)).z(y8.n0.f23721a);
        }

        public Object u(Object obj, Object obj2) {
            return C((kc.j) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            e eVar2 = x1.this.new e(eVar);
            eVar2.f15059u = obj;
            return eVar2;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0069  */
        /* JADX WARN: Code duplicated, block: B:24:0x006d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006b -> B:27:0x0081). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:27:0x0081). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = d9.b.f()
                int r1 = r5.f15058t
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r5.f15057s
                tc.q r1 = (tc.q) r1
                java.lang.Object r3 = r5.f15056r
                tc.o r3 = (tc.o) r3
                java.lang.Object r4 = r5.f15059u
                kc.j r4 = (kc.j) r4
                y8.y.b(r6)
                goto L81
            L1e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L26:
                y8.y.b(r6)
                goto L86
            L2a:
                y8.y.b(r6)
                java.lang.Object r6 = r5.f15059u
                kc.j r6 = (kc.j) r6
                oc.x1 r1 = oc.x1.this
                java.lang.Object r1 = r1.t0()
                boolean r4 = r1 instanceof oc.t
                if (r4 == 0) goto L48
                oc.t r1 = (oc.t) r1
                oc.u r1 = r1.f15028t
                r5.f15058t = r3
                java.lang.Object r6 = r6.c(r1, r5)
                if (r6 != r0) goto L86
                goto L80
            L48:
                boolean r3 = r1 instanceof oc.l1
                if (r3 == 0) goto L86
                oc.l1 r1 = (oc.l1) r1
                oc.c2 r1 = r1.d()
                if (r1 == 0) goto L86
                java.lang.Object r3 = r1.l()
                java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
                m9.t.c(r3, r4)
                tc.q r3 = (tc.q) r3
                r4 = r3
                r3 = r1
                r1 = r4
                r4 = r6
            L63:
                boolean r6 = m9.t.a(r1, r3)
                if (r6 != 0) goto L86
                boolean r6 = r1 instanceof oc.t
                if (r6 == 0) goto L81
                r6 = r1
                oc.t r6 = (oc.t) r6
                oc.u r6 = r6.f15028t
                r5.f15059u = r4
                r5.f15056r = r3
                r5.f15057s = r1
                r5.f15058t = r2
                java.lang.Object r6 = r4.c(r6, r5)
                if (r6 != r0) goto L81
            L80:
                return r0
            L81:
                tc.q r1 = r1.m()
                goto L63
            L86:
                y8.n0 r6 = y8.n0.f23721a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: oc.x1.e.z(java.lang.Object):java.lang.Object");
        }
    }

    public x1(boolean z10) {
        this._state$volatile = z10 ? y1.c() : y1.d();
    }

    private final boolean C0() {
        Object objT0;
        do {
            objT0 = t0();
            if (!(objT0 instanceof l1)) {
                return false;
            }
        } while (T0(objT0) < 0);
        return true;
    }

    private final Object D0(c9.e eVar) {
        n nVar = new n(d9.b.c(eVar), 1);
        nVar.C();
        p.a(nVar, v1.m(this, false, false, new i2(nVar), 3, null));
        Object objV = nVar.v();
        if (objV == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objV == d9.b.f() ? objV : y8.n0.f23721a;
    }

    private final <T extends Throwable> Object E0(Object obj) throws T {
        Throwable thJ0 = null;
        while (true) {
            Object objT0 = t0();
            if (objT0 instanceof c) {
                synchronized (objT0) {
                    if (((c) objT0).l()) {
                        return y1.f();
                    }
                    boolean zJ = ((c) objT0).j();
                    if (obj != null || !zJ) {
                        if (thJ0 == null) {
                            thJ0 = j0(obj);
                        }
                        ((c) objT0).a(thJ0);
                    }
                    Throwable thF = zJ ? null : ((c) objT0).f();
                    if (thF != null) {
                        K0(((c) objT0).d(), thF);
                    }
                    return y1.a();
                }
            }
            if (!(objT0 instanceof l1)) {
                return y1.f();
            }
            if (thJ0 == null) {
                thJ0 = j0(obj);
            }
            l1 l1Var = (l1) objT0;
            if (!l1Var.b()) {
                Object objA1 = a1(objT0, new a0(thJ0, false, 2, null));
                if (objA1 == y1.a()) {
                    throw new IllegalStateException(("Cannot happen in " + objT0).toString());
                }
                if (objA1 != y1.b()) {
                    return objA1;
                }
            } else if (Z0(l1Var, thJ0)) {
                return y1.a();
            }
        }
    }

    private final Object G(c9.e eVar) {
        a aVar = new a(d9.b.c(eVar), this);
        aVar.C();
        p.a(aVar, v1.m(this, false, false, new h2(aVar), 3, null));
        Object objV = aVar.v();
        if (objV == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objV;
    }

    private final w1 H0(n1 n1Var, boolean z10) {
        w1 p1Var;
        if (z10) {
            p1Var = n1Var instanceof s1 ? (s1) n1Var : null;
            if (p1Var == null) {
                p1Var = new o1(n1Var);
            }
        } else {
            p1Var = n1Var instanceof w1 ? (w1) n1Var : null;
            if (p1Var == null) {
                p1Var = new p1(n1Var);
            }
        }
        p1Var.x(this);
        return p1Var;
    }

    private final t J0(tc.q qVar) {
        while (qVar.r()) {
            qVar = qVar.n();
        }
        while (true) {
            qVar = qVar.m();
            if (!qVar.r()) {
                if (qVar instanceof t) {
                    return (t) qVar;
                }
                if (qVar instanceof c2) {
                    return null;
                }
            }
        }
    }

    private final <T extends Throwable> void K0(c2 c2Var, Throwable th) throws T {
        M0(th);
        Object objL = c2Var.l();
        m9.t.c(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        c0 c0Var = null;
        for (tc.q qVarM = (tc.q) objL; !m9.t.a(qVarM, c2Var); qVarM = qVarM.m()) {
            if (qVarM instanceof s1) {
                w1 w1Var = (w1) qVarM;
                try {
                    w1Var.c(th);
                } catch (Throwable th2) {
                    if (c0Var != null) {
                        y8.g.a(c0Var, th2);
                    } else {
                        c0Var = new c0("Exception in completion handler " + w1Var + " for " + this, th2);
                        y8.n0 n0Var = y8.n0.f23721a;
                    }
                }
            }
        }
        if (c0Var != null) {
            x0(c0Var);
        }
        e0(th);
    }

    private final <T extends Throwable> void L0(c2 c2Var, Throwable th) throws T {
        Object objL = c2Var.l();
        m9.t.c(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        c0 c0Var = null;
        for (tc.q qVarM = (tc.q) objL; !m9.t.a(qVarM, c2Var); qVarM = qVarM.m()) {
            if (qVarM instanceof w1) {
                w1 w1Var = (w1) qVarM;
                try {
                    w1Var.c(th);
                } catch (Throwable th2) {
                    if (c0Var != null) {
                        y8.g.a(c0Var, th2);
                    } else {
                        c0Var = new c0("Exception in completion handler " + w1Var + " for " + this, th2);
                        y8.n0 n0Var = y8.n0.f23721a;
                    }
                }
            }
        }
        if (c0Var != null) {
            x0(c0Var);
        }
    }

    private final void P0(b1 b1Var) {
        c2 c2Var = new c2();
        Object k1Var = c2Var;
        if (!b1Var.b()) {
            k1Var = new k1(c2Var);
        }
        androidx.concurrent.futures.b.a(f15043p, this, b1Var, k1Var);
    }

    private final void Q0(w1 w1Var) {
        w1Var.h(new c2());
        androidx.concurrent.futures.b.a(f15043p, this, w1Var, w1Var.m());
    }

    private final int T0(Object obj) {
        if (obj instanceof b1) {
            if (((b1) obj).b()) {
                return 0;
            }
            if (!androidx.concurrent.futures.b.a(f15043p, this, obj, y1.c())) {
                return -1;
            }
            O0();
            return 1;
        }
        if (!(obj instanceof k1)) {
            return 0;
        }
        if (!androidx.concurrent.futures.b.a(f15043p, this, obj, ((k1) obj).d())) {
            return -1;
        }
        O0();
        return 1;
    }

    private final String U0(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof l1) {
                return ((l1) obj).b() ? "Active" : "New";
            }
            return obj instanceof a0 ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.j()) {
            return "Cancelling";
        }
        return cVar.k() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException W0(x1 x1Var, Throwable th, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return x1Var.V0(th, str);
    }

    private final <T extends Throwable> boolean Y0(l1 l1Var, Object obj) throws T {
        if (!androidx.concurrent.futures.b.a(f15043p, this, l1Var, y1.g(obj))) {
            return false;
        }
        M0(null);
        N0(obj);
        h0(l1Var, obj);
        return true;
    }

    private final <T extends Throwable> boolean Z0(l1 l1Var, Throwable th) throws T {
        c2 c2VarR0 = r0(l1Var);
        if (c2VarR0 == null) {
            return false;
        }
        if (!androidx.concurrent.futures.b.a(f15043p, this, l1Var, new c(c2VarR0, false, th))) {
            return false;
        }
        K0(c2VarR0, th);
        return true;
    }

    private final Object a1(Object obj, Object obj2) {
        if (!(obj instanceof l1)) {
            return y1.a();
        }
        if ((!(obj instanceof b1) && !(obj instanceof w1)) || (obj instanceof t) || (obj2 instanceof a0)) {
            return b1((l1) obj, obj2);
        }
        return Y0((l1) obj, obj2) ? obj2 : y1.b();
    }

    private final <T extends Throwable> Object b1(l1 l1Var, Object obj) throws T {
        c2 c2VarR0 = r0(l1Var);
        if (c2VarR0 == null) {
            return y1.b();
        }
        c cVar = l1Var instanceof c ? (c) l1Var : null;
        if (cVar == null) {
            cVar = new c(c2VarR0, false, null);
        }
        m9.o0 o0Var = new m9.o0();
        synchronized (cVar) {
            if (cVar.k()) {
                return y1.a();
            }
            cVar.n(true);
            if (cVar != l1Var && !androidx.concurrent.futures.b.a(f15043p, this, l1Var, cVar)) {
                return y1.b();
            }
            boolean zJ = cVar.j();
            a0 a0Var = obj instanceof a0 ? (a0) obj : null;
            if (a0Var != null) {
                cVar.a(a0Var.f14941a);
            }
            Throwable thF = zJ ? null : cVar.f();
            o0Var.f14422p = thF;
            y8.n0 n0Var = y8.n0.f23721a;
            if (thF != null) {
                K0(c2VarR0, thF);
            }
            t tVarL0 = l0(l1Var);
            return (tVarL0 == null || !c1(cVar, tVarL0, obj)) ? k0(cVar, obj) : y1.f15062b;
        }
    }

    private final boolean c1(c cVar, t tVar, Object obj) {
        while (v1.m(tVar.f15028t, false, false, new b(this, cVar, tVar, obj), 1, null) == e2.f14973p) {
            tVar = J0(tVar);
            if (tVar == null) {
                return false;
            }
        }
        return true;
    }

    private final Object d0(Object obj) {
        Object objA1;
        do {
            Object objT0 = t0();
            if (!(objT0 instanceof l1) || ((objT0 instanceof c) && ((c) objT0).k())) {
                return y1.a();
            }
            objA1 = a1(objT0, new a0(j0(obj), false, 2, null));
        } while (objA1 == y1.b());
        return objA1;
    }

    private final boolean e0(Throwable th) {
        if (B0()) {
            return true;
        }
        boolean z10 = th instanceof CancellationException;
        s sVarS0 = s0();
        if (sVarS0 == null || sVarS0 == e2.f14973p) {
            return z10;
        }
        return sVarS0.g(th) || z10;
    }

    private final <T extends Throwable> void h0(l1 l1Var, Object obj) throws T {
        s sVarS0 = s0();
        if (sVarS0 != null) {
            sVarS0.a();
            S0(e2.f14973p);
        }
        a0 a0Var = obj instanceof a0 ? (a0) obj : null;
        Throwable th = a0Var != null ? a0Var.f14941a : null;
        if (!(l1Var instanceof w1)) {
            c2 c2VarD = l1Var.d();
            if (c2VarD != null) {
                L0(c2VarD, th);
                return;
            }
            return;
        }
        try {
            ((w1) l1Var).c(th);
        } catch (Throwable th2) {
            x0(new c0("Exception in completion handler " + l1Var + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(c cVar, t tVar, Object obj) {
        t tVarJ0 = J0(tVar);
        if (tVarJ0 == null || !c1(cVar, tVarJ0, obj)) {
            C(k0(cVar, obj));
        }
    }

    private final Throwable j0(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new r1(f0(), null, this) : th;
        }
        m9.t.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((g2) obj).S();
    }

    private final <T extends Throwable> Object k0(c cVar, Object obj) throws T {
        boolean zJ;
        Throwable thO0;
        a0 a0Var = obj instanceof a0 ? (a0) obj : null;
        Throwable th = a0Var != null ? a0Var.f14941a : null;
        synchronized (cVar) {
            zJ = cVar.j();
            List listM = cVar.m(th);
            thO0 = o0(cVar, listM);
            if (thO0 != null) {
                z(thO0, listM);
            }
        }
        if (thO0 != null && thO0 != th) {
            obj = new a0(thO0, false, 2, null);
        }
        if (thO0 != null && (e0(thO0) || w0(thO0))) {
            m9.t.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((a0) obj).c();
        }
        if (!zJ) {
            M0(thO0);
        }
        N0(obj);
        androidx.concurrent.futures.b.a(f15043p, this, cVar, y1.g(obj));
        h0(cVar, obj);
        return obj;
    }

    private final t l0(l1 l1Var) {
        t tVar = l1Var instanceof t ? (t) l1Var : null;
        if (tVar != null) {
            return tVar;
        }
        c2 c2VarD = l1Var.d();
        if (c2VarD != null) {
            return J0(c2VarD);
        }
        return null;
    }

    private final Throwable n0(Object obj) {
        a0 a0Var = obj instanceof a0 ? (a0) obj : null;
        if (a0Var != null) {
            return a0Var.f14941a;
        }
        return null;
    }

    private final Throwable o0(c cVar, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.j()) {
                return new r1(f0(), null, this);
            }
            return null;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) list.get(0);
        if (th2 instanceof p2) {
            for (Object obj2 : list) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof p2)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final c2 r0(l1 l1Var) {
        c2 c2VarD = l1Var.d();
        if (c2VarD != null) {
            return c2VarD;
        }
        if (l1Var instanceof b1) {
            return new c2();
        }
        if (l1Var instanceof w1) {
            Q0((w1) l1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + l1Var).toString());
    }

    private final boolean x(Object obj, c2 c2Var, w1 w1Var) {
        int iV;
        d dVar = new d(w1Var, this, obj);
        do {
            iV = c2Var.n().v(w1Var, c2Var, dVar);
            if (iV == 1) {
                return true;
            }
        } while (iV != 2);
        return false;
    }

    private final void z(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                y8.g.a(th, th2);
            }
        }
    }

    public final boolean A0() {
        Object objT0 = t0();
        if (objT0 instanceof a0) {
            return true;
        }
        return (objT0 instanceof c) && ((c) objT0).j();
    }

    protected boolean B0() {
        return false;
    }

    protected void C(Object obj) {
    }

    protected final <T extends Throwable> Object D(c9.e eVar) throws T {
        Object objT0;
        do {
            objT0 = t0();
            if (!(objT0 instanceof l1)) {
                if (objT0 instanceof a0) {
                    throw (T) ((a0) objT0).f14941a;
                }
                return y1.h(objT0);
            }
        } while (T0(objT0) < 0);
        return G(eVar);
    }

    public final boolean F0(Object obj) {
        Object objA1;
        do {
            objA1 = a1(t0(), obj);
            if (objA1 == y1.a()) {
                return false;
            }
            if (objA1 == y1.f15062b) {
                return true;
            }
        } while (objA1 == y1.b());
        C(objA1);
        return true;
    }

    public final Object G0(Object obj) {
        Object objA1;
        do {
            objA1 = a1(t0(), obj);
            if (objA1 == y1.a()) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, n0(obj));
            }
        } while (objA1 == y1.b());
        return objA1;
    }

    public String I0() {
        return n0.a(this);
    }

    @Override // oc.u
    public final void M(g2 g2Var) {
        try {
            b0(g2Var);
        } catch (Throwable failure) {
            x1.<RuntimeException>sneakyThrow(failure);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void sneakyThrow(Throwable failure) throws T {
        throw (T) failure;
    }

    protected void M0(Throwable th) {
    }

    protected void N0(Object obj) {
    }

    protected void O0() {
    }

    @Override // c9.i
    public c9.i R(c9.i.c cVar) {
        return q1.a.d(this, cVar);
    }

    public final void R0(w1 w1Var) {
        Object objT0;
        do {
            objT0 = t0();
            if (!(objT0 instanceof w1)) {
                if (!(objT0 instanceof l1) || ((l1) objT0).d() == null) {
                    return;
                }
                w1Var.s();
                return;
            }
            if (objT0 != w1Var) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f15043p, this, objT0, y1.c()));
    }

    @Override // oc.g2
    public CancellationException S() {
        Throwable thF;
        Object objT0 = t0();
        if (objT0 instanceof c) {
            thF = ((c) objT0).f();
        } else if (objT0 instanceof a0) {
            thF = ((a0) objT0).f14941a;
        } else {
            if (objT0 instanceof l1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objT0).toString());
            }
            thF = null;
        }
        CancellationException cancellationException = thF instanceof CancellationException ? (CancellationException) thF : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new r1("Parent job is " + U0(objT0), thF, this);
    }

    public final void S0(s sVar) {
        f15044q.set(this, sVar);
    }

    @Override // c9.i
    public Object U(Object obj, l9.p pVar) {
        return q1.a.b(this, obj, pVar);
    }

    @Override // oc.q1
    public final y0 V(l9.l lVar) {
        return z0(false, true, new n1.a(lVar));
    }

    protected final CancellationException V0(Throwable th, String str) {
        CancellationException r1Var = th instanceof CancellationException ? (CancellationException) th : null;
        if (r1Var == null) {
            if (str == null) {
                str = f0();
            }
            r1Var = new r1(str, th, this);
        }
        return r1Var;
    }

    @Override // oc.q1
    public final Object X(c9.e eVar) {
        if (C0()) {
            Object objD0 = D0(eVar);
            return objD0 == d9.b.f() ? objD0 : y8.n0.f23721a;
        }
        u1.i(eVar.getContext());
        return y8.n0.f23721a;
    }

    public final String X0() {
        return I0() + '{' + U0(t0()) + '}';
    }

    public final boolean a0(Throwable th) {
        return b0(th);
    }

    @Override // oc.q1
    public boolean b() {
        Object objT0 = t0();
        return (objT0 instanceof l1) && ((l1) objT0).b();
    }

    public final <T extends Throwable> boolean b0(Object obj) throws T {
        Object objE0 = y1.a();
        if (q0() && (objE0 = d0(obj)) == y1.f15062b) {
            return true;
        }
        if (objE0 == y1.a()) {
            objE0 = E0(obj);
        }
        if (objE0 == y1.a() || objE0 == y1.f15062b) {
            return true;
        }
        if (objE0 == y1.f()) {
            return false;
        }
        C(objE0);
        return true;
    }

    @Override // c9.i.b, c9.i
    public c9.i.b c(c9.i.c cVar) {
        return q1.a.c(this, cVar);
    }

    public <T extends Throwable> void c0(Throwable th) throws T {
        b0(th);
    }

    @Override // oc.q1
    public void d(CancellationException cancellationException) {
        try {
            if (cancellationException == null) {
                cancellationException = new r1(f0(), null, this);
            }
            c0(cancellationException);
        } catch (Throwable failure) {
            x1.<RuntimeException>sneakyThrow(failure);
        }
    }

    @Override // oc.q1
    public final boolean f() {
        return !(t0() instanceof l1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String f0() {
        return "Job was cancelled";
    }

    public boolean g0(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return b0(th) && p0();
    }

    @Override // c9.i.b
    public final c9.i.c getKey() {
        return q1.f15017k;
    }

    @Override // oc.q1
    public q1 getParent() {
        s sVarS0 = s0();
        if (sVarS0 != null) {
            return sVarS0.getParent();
        }
        return null;
    }

    public final <T extends Throwable> Object m0() throws T {
        Object objT0 = t0();
        if (objT0 instanceof l1) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objT0 instanceof a0) {
            throw (T) ((a0) objT0).f14941a;
        }
        return y1.h(objT0);
    }

    public boolean p0() {
        return true;
    }

    @Override // oc.q1
    public final kc.h q() {
        return kc.k.b(new e(null));
    }

    public boolean q0() {
        return false;
    }

    @Override // oc.q1
    public final y0 r(boolean z10, boolean z11, l9.l lVar) {
        return z0(z10, z11, new n1.a(lVar));
    }

    public final s s0() {
        return (s) f15044q.get(this);
    }

    @Override // oc.q1
    public final boolean start() {
        int iT0;
        do {
            iT0 = T0(t0());
            if (iT0 == 0) {
                return false;
            }
        } while (iT0 != 1);
        return true;
    }

    @Override // oc.q1
    public final s t(u uVar) {
        y0 y0VarM = v1.m(this, true, false, new t(uVar), 2, null);
        m9.t.c(y0VarM, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (s) y0VarM;
    }

    public final Object t0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15043p;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof tc.y)) {
                return obj;
            }
            ((tc.y) obj).a(this);
        }
    }

    public String toString() {
        return X0() + '@' + n0.b(this);
    }

    @Override // oc.q1
    public final CancellationException v() {
        Object objT0 = t0();
        if (!(objT0 instanceof c)) {
            if (objT0 instanceof l1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objT0 instanceof a0) {
                return W0(this, ((a0) objT0).f14941a, null, 1, null);
            }
            return new r1(n0.a(this) + " has completed normally", null, this);
        }
        Throwable thF = ((c) objT0).f();
        if (thF != null) {
            CancellationException cancellationExceptionV0 = V0(thF, n0.a(this) + " is cancelling");
            if (cancellationExceptionV0 != null) {
                return cancellationExceptionV0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    protected boolean w0(Throwable th) {
        return false;
    }

    public <T extends Throwable> void x0(Throwable th) throws T {
        throw (T) th;
    }

    @Override // c9.i
    public c9.i y(c9.i iVar) {
        return q1.a.e(this, iVar);
    }

    protected final void y0(q1 q1Var) {
        if (q1Var == null) {
            S0(e2.f14973p);
            return;
        }
        q1Var.start();
        s sVarT = q1Var.t(this);
        S0(sVarT);
        if (f()) {
            sVarT.a();
            S0(e2.f14973p);
        }
    }

    public final y0 z0(boolean z10, boolean z11, n1 n1Var) {
        w1 w1VarH0 = H0(n1Var, z10);
        while (true) {
            Object objT0 = t0();
            if (objT0 instanceof b1) {
                b1 b1Var = (b1) objT0;
                if (!b1Var.b()) {
                    P0(b1Var);
                } else if (androidx.concurrent.futures.b.a(f15043p, this, objT0, w1VarH0)) {
                    break;
                }
            } else {
                Throwable thF = null;
                if (!(objT0 instanceof l1)) {
                    if (z11) {
                        a0 a0Var = objT0 instanceof a0 ? (a0) objT0 : null;
                        n1Var.c(a0Var != null ? a0Var.f14941a : null);
                    }
                    return e2.f14973p;
                }
                c2 c2VarD = ((l1) objT0).d();
                if (c2VarD == null) {
                    m9.t.c(objT0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    Q0((w1) objT0);
                } else {
                    y0 y0Var = e2.f14973p;
                    if (z10 && (objT0 instanceof c)) {
                        synchronized (objT0) {
                            try {
                                thF = ((c) objT0).f();
                                if (thF == null || ((n1Var instanceof t) && !((c) objT0).k())) {
                                    if (x(objT0, c2VarD, w1VarH0)) {
                                        if (thF == null) {
                                            return w1VarH0;
                                        }
                                        y0Var = w1VarH0;
                                    }
                                }
                                y8.n0 n0Var = y8.n0.f23721a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (thF != null) {
                        if (z11) {
                            n1Var.c(thF);
                        }
                        return y0Var;
                    }
                    if (x(objT0, c2VarD, w1VarH0)) {
                        break;
                    }
                }
            }
        }
        return w1VarH0;
    }
}
