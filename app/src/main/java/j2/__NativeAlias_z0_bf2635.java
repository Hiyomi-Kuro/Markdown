package j2;

import g2.__NativeProbeChecks;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_z0_bf2635 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n0 f12673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f12674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final __NativeAlias_p1_bf2635 f12677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final z0.c f12678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f12679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final z0.c f12680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f3.b f12681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final u0 f12682j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n0 f12683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f12684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f12685c;

        public a(n0 n0Var, boolean z10, boolean z11) {
            this.f12683a = n0Var;
            this.f12684b = z10;
            this.f12685c = z11;
        }

        public final n0 a() {
            return this.f12683a;
        }

        public final boolean b() {
            return this.f12685c;
        }

        public final boolean c() {
            return this.f12684b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12686a;

        static {
            int[] iArr = new int[n0.e.values().length];
            try {
                iArr[n0.e.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n0.e.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n0.e.LookaheadLayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n0.e.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[n0.e.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f12686a = iArr;
        }
    }

    public __NativeAlias_z0_bf2635(n0 n0Var) {
        this.f12673a = n0Var;
        __NativeAlias_t1_bf2635.a aVar = __NativeAlias_t1_bf2635.f12594g;
        q qVar = new q(aVar.a());
        this.f12674b = qVar;
        this.f12677e = new __NativeAlias_p1_bf2635();
        this.f12678f = new z0.c(new __NativeAlias_t1_bf2635.b[16], 0);
        this.f12679g = 1L;
        z0.c cVar = new z0.c(new a[16], 0);
        this.f12680h = cVar;
        this.f12682j = aVar.a() ? new u0(n0Var, qVar, cVar.j()) : null;
    }

    private final void A(n0 n0Var) {
        z0.c cVarH0 = n0Var.H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var2 = (n0) objArr[i10];
            if (t(n0Var2)) {
                if (t0.a(n0Var2)) {
                    B(n0Var2, true);
                } else {
                    A(n0Var2);
                }
            }
        }
    }

    private final void B(n0 n0Var, boolean z10) {
        f3.b bVar;
        if (n0Var.w()) {
            return;
        }
        if (n0Var == this.f12673a) {
            bVar = this.f12681i;
            m9.t.b(bVar);
        } else {
            bVar = null;
        }
        if (z10) {
            g(n0Var, bVar);
        } else {
            h(n0Var, bVar);
        }
    }

    public static /* synthetic */ boolean H(__NativeAlias_z0_bf2635 z0Var, n0 n0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return z0Var.G(n0Var, z10);
    }

    private final void d() {
        z0.c cVar = this.f12678f;
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        for (int i10 = 0; i10 < iN; i10++) {
            ((__NativeAlias_t1_bf2635.b) objArr[i10]).d();
        }
        this.f12678f.k();
    }

    public static /* synthetic */ void f(__NativeAlias_z0_bf2635 z0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        z0Var.e(z10);
    }

    private final boolean g(n0 n0Var, f3.b bVar) {
        if (n0Var.j0() == null) {
            return false;
        }
        boolean zY0 = bVar != null ? n0Var.Y0(bVar) : n0.Z0(n0Var, null, 1, null);
        n0 n0VarZ0 = n0Var.z0();
        if (zY0 && n0VarZ0 != null) {
            if (n0VarZ0.j0() == null) {
                n0.H1(n0VarZ0, false, false, false, 3, null);
                return zY0;
            }
            if (n0Var.p0() == n0.g.InMeasureBlock) {
                n0.D1(n0VarZ0, false, false, false, 3, null);
                return zY0;
            }
            if (n0Var.p0() == n0.g.InLayoutBlock) {
                n0.B1(n0VarZ0, false, 1, null);
            }
        }
        return zY0;
    }

    private final boolean h(n0 n0Var, f3.b bVar) {
        boolean zU1 = bVar != null ? n0Var.u1(bVar) : n0.v1(n0Var, null, 1, null);
        n0 n0VarZ0 = n0Var.z0();
        if (zU1 && n0VarZ0 != null) {
            if (n0Var.o0() == n0.g.InMeasureBlock) {
                n0.H1(n0VarZ0, false, false, false, 3, null);
                return zU1;
            }
            if (n0Var.o0() == n0.g.InLayoutBlock) {
                n0.F1(n0VarZ0, false, 1, null);
            }
        }
        return zU1;
    }

    private final void i() {
        if (this.f12680h.n() != 0) {
            z0.c cVar = this.f12680h;
            Object[] objArr = cVar.f24249p;
            int iN = cVar.n();
            for (int i10 = 0; i10 < iN; i10++) {
                a aVar = (a) objArr[i10];
                if (aVar.a().f()) {
                    if (aVar.c()) {
                        n0.D1(aVar.a(), aVar.b(), false, false, 2, null);
                    } else {
                        n0.H1(aVar.a(), aVar.b(), false, false, 2, null);
                    }
                }
            }
            this.f12680h.k();
        }
    }

    private final void k(n0 n0Var, boolean z10) {
        z0.c cVarH0 = n0Var.H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var2 = (n0) objArr[i10];
            if ((!z10 && t(n0Var2)) || (z10 && q(n0Var2))) {
                if (t0.a(n0Var2) && !z10) {
                    if (n0Var2.h0() && this.f12674b.f(n0Var2, true)) {
                        z(n0Var2, true, false);
                    } else {
                        j(n0Var2, true);
                    }
                }
                y(n0Var2, z10);
                if (!w(n0Var2, z10)) {
                    k(n0Var2, z10);
                }
            }
        }
        y(n0Var, z10);
    }

    private final boolean l(n0 n0Var) {
        j2.b bVarO;
        j2.a aVarH;
        if (n0Var.h0()) {
            return (n0Var.p0() == n0.g.NotUsed && ((bVarO = n0Var.d0().o()) == null || (aVarH = bVarO.h()) == null || !aVarH.k())) ? false : true;
        }
        return false;
    }

    private final boolean m(n0 n0Var) {
        return n0Var.m0() && s(n0Var);
    }

    private final boolean q(n0 n0Var) {
        j2.b bVarO;
        j2.a aVarH;
        return n0Var.p0() == n0.g.InMeasureBlock || !((bVarO = n0Var.d0().o()) == null || (aVarH = bVarO.h()) == null || !aVarH.k());
    }

    private final boolean s(n0 n0Var) {
        do {
            if (n0Var.o0() == n0.g.NotUsed && !n0Var.d0().b().h().k()) {
                n0 n0VarZ0 = n0Var.z0();
                if ((n0VarZ0 != null ? n0VarZ0.f0() : null) != n0.e.Measuring) {
                    return false;
                }
            }
            n0Var = n0Var.z0();
            if (n0Var == null) {
                return false;
            }
        } while (!n0Var.u());
        return true;
    }

    private final boolean t(n0 n0Var) {
        return n0Var.o0() == n0.g.InMeasureBlock || n0Var.d0().b().h().k();
    }

    private final boolean w(n0 n0Var, boolean z10) {
        return z10 ? n0Var.h0() : n0Var.m0();
    }

    private final void y(n0 n0Var, boolean z10) {
        if (w(n0Var, z10)) {
            z(n0Var, z10, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean z(n0 n0Var, boolean z10, boolean z11) {
        f3.b bVar;
        boolean zG;
        n0 n0VarZ0;
        if (n0Var.w()) {
            return false;
        }
        if (!n0Var.u() && !n0Var.V0() && !m(n0Var) && !m9.t.a(n0Var.W0(), Boolean.TRUE) && !l(n0Var) && !n0Var.K()) {
            return false;
        }
        if (n0Var == this.f12673a) {
            bVar = this.f12681i;
            m9.t.b(bVar);
        } else {
            bVar = null;
        }
        if (z10) {
            zG = n0Var.h0() ? g(n0Var, bVar) : false;
            if (z11 && ((zG || n0Var.g0()) && m9.t.a(n0Var.W0(), Boolean.TRUE))) {
                n0Var.a1();
            }
        } else {
            boolean zH = n0Var.m0() ? h(n0Var, bVar) : false;
            if (z11 && n0Var.e0() && (n0Var == this.f12673a || ((n0VarZ0 = n0Var.z0()) != null && n0VarZ0.u() && n0Var.V0()))) {
                if (n0Var == this.f12673a) {
                    n0Var.s1(0, 0);
                } else {
                    n0Var.y1();
                }
                this.f12677e.d(n0Var);
                r0.b(n0Var).getRectManager().j(n0Var);
                u0 u0Var = this.f12682j;
                if (u0Var != null) {
                    u0Var.a();
                }
            }
            zG = zH;
        }
        i();
        return zG;
    }

    public final boolean C(n0 n0Var, boolean z10) {
        int i10 = b.f12686a[n0Var.f0().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4 && i10 != 5) {
                        throw new y8.t();
                    }
                }
            }
            if ((n0Var.h0() || n0Var.g0()) && !z10) {
                u0 u0Var = this.f12682j;
                if (u0Var != null) {
                    u0Var.a();
                }
                return false;
            }
            n0Var.c1();
            n0Var.b1();
            if (n0Var.w()) {
                return false;
            }
            n0 n0VarZ0 = n0Var.z0();
            if (m9.t.a(n0Var.W0(), Boolean.TRUE) && ((n0VarZ0 == null || !n0VarZ0.h0()) && (n0VarZ0 == null || !n0VarZ0.g0()))) {
                this.f12674b.d(n0Var, d0.LookaheadPlacement);
            } else if (n0Var.u() && ((n0VarZ0 == null || !n0VarZ0.e0()) && (n0VarZ0 == null || !n0VarZ0.m0()))) {
                this.f12674b.d(n0Var, d0.Placement);
            }
            return !this.f12676d;
        }
        u0 u0Var2 = this.f12682j;
        if (u0Var2 != null) {
            u0Var2.a();
        }
        return false;
    }

    public final boolean D(n0 n0Var, boolean z10) {
        n0 n0VarZ0;
        n0 n0VarZ1;
        if (!(n0Var.j0() != null)) {
            __NativeProbeChecks.checkB("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i10 = b.f12686a[n0Var.f0().ordinal()];
        if (i10 != 1) {
            if (i10 != 2 && i10 != 3 && i10 != 4) {
                if (i10 != 5) {
                    throw new y8.t();
                }
                if (n0Var.h0() && !z10) {
                    return false;
                }
                n0Var.d1();
                n0Var.e1();
                if (n0Var.w()) {
                    return false;
                }
                if ((m9.t.a(n0Var.W0(), Boolean.TRUE) || l(n0Var)) && ((n0VarZ0 = n0Var.z0()) == null || !n0VarZ0.h0())) {
                    this.f12674b.d(n0Var, d0.LookaheadMeasurement);
                } else if ((n0Var.u() || m(n0Var)) && ((n0VarZ1 = n0Var.z0()) == null || !n0VarZ1.m0())) {
                    this.f12674b.d(n0Var, d0.Measurement);
                }
                return !this.f12676d;
            }
            this.f12680h.b(new a(n0Var, true, z10));
            u0 u0Var = this.f12682j;
            if (u0Var != null) {
                u0Var.a();
            }
        }
        return false;
    }

    public final void E(n0 n0Var) {
        this.f12677e.d(n0Var);
    }

    public final boolean F(n0 n0Var, boolean z10) {
        int i10 = b.f12686a[n0Var.f0().ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            u0 u0Var = this.f12682j;
            if (u0Var != null) {
                u0Var.a();
            }
            return false;
        }
        if (i10 != 5) {
            throw new y8.t();
        }
        n0 n0VarZ0 = n0Var.z0();
        boolean z11 = n0VarZ0 == null || n0VarZ0.u();
        if (!z10 && (n0Var.m0() || (n0Var.e0() && n0Var.u() == z11 && n0Var.u() == n0Var.V0()))) {
            u0 u0Var2 = this.f12682j;
            if (u0Var2 != null) {
                u0Var2.a();
            }
            return false;
        }
        n0Var.b1();
        if (!n0Var.w() && n0Var.V0() && z11) {
            if ((n0VarZ0 == null || !n0VarZ0.e0()) && (n0VarZ0 == null || !n0VarZ0.m0())) {
                this.f12674b.d(n0Var, d0.Placement);
            }
            if (!this.f12676d) {
                return true;
            }
        }
        return false;
    }

    public final boolean G(n0 n0Var, boolean z10) {
        int i10 = b.f12686a[n0Var.f0().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3 && i10 != 4) {
                if (i10 != 5) {
                    throw new y8.t();
                }
                if (n0Var.m0() && !z10) {
                    return false;
                }
                n0Var.e1();
                if (n0Var.w()) {
                    return false;
                }
                if (!n0Var.u() && !m(n0Var)) {
                    return false;
                }
                n0 n0VarZ0 = n0Var.z0();
                if (n0VarZ0 == null || !n0VarZ0.m0()) {
                    this.f12674b.d(n0Var, d0.Measurement);
                }
                return !this.f12676d;
            }
            this.f12680h.b(new a(n0Var, false, z10));
            u0 u0Var = this.f12682j;
            if (u0Var != null) {
                u0Var.a();
            }
        }
        return false;
    }

    public final void I(c2.a aVar) {
    }

    public final void J(long j10) {
        f3.b bVar = this.f12681i;
        if (bVar == null ? false : f3.b.f(bVar.q(), j10)) {
            return;
        }
        if (this.f12675c) {
            __NativeProbeChecks.checkA("updateRootConstraints called while measuring");
        }
        this.f12681i = f3.b.a(j10);
        if (this.f12673a.j0() != null) {
            this.f12673a.d1();
        }
        this.f12673a.e1();
        q qVar = this.f12674b;
        n0 n0Var = this.f12673a;
        qVar.d(n0Var, n0Var.j0() != null ? d0.LookaheadMeasurement : d0.Measurement);
    }

    public final void e(boolean z10) {
        if (z10) {
            this.f12677e.e(this.f12673a);
        }
        if (this.f12677e.c()) {
            this.f12677e.a();
        }
    }

    public final void j(n0 n0Var, boolean z10) {
        if (!this.f12675c) {
            __NativeProbeChecks.checkB("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (w(n0Var, z10)) {
            __NativeProbeChecks.checkA("node not yet measured");
        }
        k(n0Var, z10);
    }

    public final boolean n() {
        return this.f12675c;
    }

    public final boolean o() {
        return this.f12674b.i();
    }

    public final boolean p() {
        return this.f12677e.c();
    }

    public final long r() {
        if (!this.f12675c) {
            __NativeProbeChecks.checkA("measureIteration should be only used during the measure/layout pass");
        }
        return this.f12679g;
    }

    public final boolean u(l9.a aVar) {
        boolean z10;
        n0 n0VarD;
        boolean z11;
        boolean z12;
        if (!this.f12673a.f()) {
            __NativeProbeChecks.checkA("performMeasureAndLayout called with unattached root");
        }
        if (!this.f12673a.u()) {
            __NativeProbeChecks.checkA("performMeasureAndLayout called with unplaced root");
        }
        if (this.f12675c) {
            __NativeProbeChecks.checkA("performMeasureAndLayout called during measure layout");
        }
        boolean z13 = false;
        if (this.f12681i != null) {
            this.f12675c = true;
            this.f12676d = true;
            try {
                if (this.f12674b.i()) {
                    q qVar = this.f12674b;
                    z10 = false;
                    while (true) {
                        if (q.b(qVar).c()) {
                            if (!q.c(qVar).c()) {
                                n0VarD = q.c(qVar).d();
                                z11 = n0VarD.j0() != null;
                                z12 = true;
                            } else {
                                if (q.a(qVar).c()) {
                                    break;
                                }
                                n0VarD = q.a(qVar).d();
                                z11 = false;
                            }
                            z12 = true;
                        } else {
                            n0VarD = q.b(qVar).d();
                            z11 = n0VarD.j0() != null;
                            z12 = false;
                        }
                        boolean z14 = z(n0VarD, z11, z12);
                        if (!z12) {
                            if (n0VarD.g0()) {
                                this.f12674b.d(n0VarD, d0.LookaheadPlacement);
                            }
                            if (n0VarD.e0()) {
                                this.f12674b.d(n0VarD, d0.Placement);
                            }
                        }
                        if (n0VarD == this.f12673a && z14) {
                            z10 = true;
                        }
                    }
                    if (aVar != null) {
                        aVar.b();
                    }
                } else {
                    z10 = false;
                }
                this.f12675c = false;
                this.f12676d = false;
                u0 u0Var = this.f12682j;
                if (u0Var != null) {
                    u0Var.a();
                }
                z13 = z10;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.f12675c = false;
                    this.f12676d = false;
                    throw th2;
                }
            }
        }
        d();
        return z13;
    }

    public final void v() {
        if (this.f12674b.i()) {
            if (!this.f12673a.f()) {
                __NativeProbeChecks.checkA("performMeasureAndLayout called with unattached root");
            }
            if (!this.f12673a.u()) {
                __NativeProbeChecks.checkA("performMeasureAndLayout called with unplaced root");
            }
            if (this.f12675c) {
                __NativeProbeChecks.checkA("performMeasureAndLayout called during measure layout");
            }
            if (this.f12681i != null) {
                this.f12675c = true;
                this.f12676d = false;
                try {
                    if (this.f12674b.g()) {
                        if (this.f12673a.j0() != null) {
                            B(this.f12673a, true);
                        } else {
                            A(this.f12673a);
                        }
                    }
                    B(this.f12673a, false);
                    this.f12675c = false;
                    this.f12676d = false;
                    u0 u0Var = this.f12682j;
                    if (u0Var != null) {
                        u0Var.a();
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        this.f12675c = false;
                        this.f12676d = false;
                        throw th2;
                    }
                }
            }
        }
    }

    public final void x(n0 n0Var) {
        this.f12674b.j(n0Var);
        this.f12677e.f(n0Var);
    }
}
