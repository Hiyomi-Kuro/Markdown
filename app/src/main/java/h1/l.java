package h1;

import x0.a3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f11412e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f11413f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q f11414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f11415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11417d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(l9.p pVar) {
            synchronized (w.O()) {
                w.y(z8.u.r0(w.i(), pVar));
                y8.n0 n0Var = y8.n0.f23721a;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(l9.l lVar) {
            synchronized (w.O()) {
                w.z(z8.u.r0(w.l(), lVar));
                y8.n0 n0Var = y8.n0.f23721a;
            }
            w.G();
        }

        public static /* synthetic */ d o(a aVar, l9.l lVar, l9.l lVar2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                lVar = null;
            }
            if ((i10 & 2) != 0) {
                lVar2 = null;
            }
            return aVar.n(lVar, lVar2);
        }

        public final l c() {
            return w.M();
        }

        public final l d() {
            return (l) w.p().a();
        }

        public final l e(l lVar) {
            if (lVar instanceof q0) {
                q0 q0Var = (q0) lVar;
                if (q0Var.V() == f1.v.a()) {
                    q0Var.Y(null);
                    return lVar;
                }
            }
            if (lVar instanceof r0) {
                r0 r0Var = (r0) lVar;
                if (r0Var.C() == f1.v.a()) {
                    r0Var.F(null);
                    return lVar;
                }
            }
            l lVarJ = w.J(lVar, null, false, 6, null);
            lVarJ.l();
            return lVarJ;
        }

        public final void f() {
            w.M().o();
        }

        public final Object g(l9.l lVar, l9.l lVar2, l9.a aVar) {
            l q0Var;
            if (lVar == null && lVar2 == null) {
                return aVar.b();
            }
            l lVar3 = (l) w.p().a();
            if (lVar3 instanceof q0) {
                q0 q0Var2 = (q0) lVar3;
                if (q0Var2.V() == f1.v.a()) {
                    l9.l lVarG = q0Var2.g();
                    l9.l lVarK = q0Var2.k();
                    try {
                        ((q0) lVar3).Y(w.Q(lVar, lVarG, false, 4, null));
                        ((q0) lVar3).Z(w.S(lVar2, lVarK));
                        return aVar.b();
                    } finally {
                        q0Var2.Y(lVarG);
                        q0Var2.Z(lVarK);
                    }
                }
            }
            if (lVar3 == null || (lVar3 instanceof d)) {
                q0Var = new q0(lVar3 instanceof d ? (d) lVar3 : null, lVar, lVar2, true, false);
            } else {
                if (lVar == null) {
                    return aVar.b();
                }
                q0Var = lVar3.x(lVar);
            }
            try {
                l lVarL = q0Var.l();
                try {
                    Object objB = aVar.b();
                    q0Var.s(lVarL);
                    q0Var.d();
                    return objB;
                } catch (Throwable th) {
                    q0Var.s(lVarL);
                    throw th;
                }
            } catch (Throwable th2) {
                q0Var.d();
                throw th2;
            }
        }

        public final g h(final l9.p pVar) {
            w.F(w.j());
            synchronized (w.O()) {
                w.y(z8.u.v0(w.i(), pVar));
                y8.n0 n0Var = y8.n0.f23721a;
            }
            return new g() { // from class: h1.k
                @Override // h1.g
                public final void a() {
                    l.a.i(pVar);
                }
            };
        }

        public final g j(final l9.l lVar) {
            synchronized (w.O()) {
                w.z(z8.u.v0(w.l(), lVar));
                y8.n0 n0Var = y8.n0.f23721a;
            }
            w.G();
            return new g() { // from class: h1.j
                @Override // h1.g
                public final void a() {
                    l.a.k(lVar);
                }
            };
        }

        public final void l(l lVar, l lVar2, l9.l lVar3) {
            if (lVar != lVar2) {
                lVar2.s(lVar);
                lVar2.d();
            } else if (lVar instanceof q0) {
                ((q0) lVar).Y(lVar3);
            } else {
                if (lVar instanceof r0) {
                    ((r0) lVar).F(lVar3);
                    return;
                }
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + lVar).toString());
            }
        }

        public final void m() {
            boolean zI;
            synchronized (w.O()) {
                zI = w.k().I();
            }
            if (zI) {
                w.G();
            }
        }

        public final d n(l9.l lVar, l9.l lVar2) {
            d dVarR;
            l lVarM = w.M();
            d dVar = lVarM instanceof d ? (d) lVarM : null;
            if (dVar == null || (dVarR = dVar.R(lVar, lVar2)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            return dVarR;
        }

        public final l p(l9.l lVar) {
            return w.M().x(lVar);
        }

        private a() {
        }
    }

    public /* synthetic */ l(long j10, q qVar, m9.k kVar) {
        this(j10, qVar);
    }

    public final void b() {
        synchronized (w.O()) {
            c();
            r();
            y8.n0 n0Var = y8.n0.f23721a;
        }
    }

    public void c() {
        w.B(w.o().s(i()));
    }

    public void d() {
        this.f11416c = true;
        synchronized (w.O()) {
            q();
            y8.n0 n0Var = y8.n0.f23721a;
        }
    }

    public final boolean e() {
        return this.f11416c;
    }

    public q f() {
        return this.f11414a;
    }

    public abstract l9.l g();

    public abstract boolean h();

    public long i() {
        return this.f11415b;
    }

    public int j() {
        return 0;
    }

    public abstract l9.l k();

    public l l() {
        l lVar = (l) w.p().a();
        w.p().b(this);
        return lVar;
    }

    public abstract void m(l lVar);

    public abstract void n(l lVar);

    public abstract void o();

    public abstract void p(m0 m0Var);

    public final void q() {
        int i10 = this.f11417d;
        if (i10 >= 0) {
            w.f0(i10);
            this.f11417d = -1;
        }
    }

    public void r() {
        q();
    }

    public void s(l lVar) {
        w.p().b(lVar);
    }

    public final void t(boolean z10) {
        this.f11416c = z10;
    }

    public void u(q qVar) {
        this.f11414a = qVar;
    }

    public void v(long j10) {
        this.f11415b = j10;
    }

    public void w(int i10) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract l x(l9.l lVar);

    public final int y() {
        int i10 = this.f11417d;
        this.f11417d = -1;
        return i10;
    }

    public final void z() {
        if (this.f11416c) {
            a3.a("Cannot use a disposed snapshot");
        }
    }

    private l(long j10, q qVar) {
        this.f11414a = qVar;
        this.f11415b = j10;
        this.f11417d = j10 != w.m() ? w.k0(j10, f()) : -1;
    }

    public static final int a(l value) { return value.f11417d; }
}

