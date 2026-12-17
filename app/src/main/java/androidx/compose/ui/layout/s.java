package androidx.compose.ui.layout;

import j2.c1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s implements h2.h0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2624p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2625q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f2626r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f2627s = t.c();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f2628t = f3.p.f10005b.b();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a implements f3.e {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f2629p;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final void H(s sVar) {
            if (sVar instanceof c1) {
                ((c1) sVar).e0(this.f2629p);
            }
        }

        public static /* synthetic */ void K(a aVar, s sVar, int i10, int i11, float f10, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            aVar.J(sVar, i10, i11, f10);
        }

        public static /* synthetic */ void M(a aVar, s sVar, long j10, float f10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            aVar.L(sVar, j10, f10);
        }

        public static /* synthetic */ void P(a aVar, s sVar, int i10, int i11, float f10, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i12 & 4) != 0) {
                f10 = 0.0f;
            }
            aVar.N(sVar, i10, i11, f10);
        }

        public static /* synthetic */ void R(a aVar, s sVar, long j10, float f10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
            }
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            aVar.Q(sVar, j10, f10);
        }

        public static /* synthetic */ void T(a aVar, s sVar, int i10, int i11, float f10, l9.l lVar, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            float f11 = (i12 & 4) != 0 ? 0.0f : f10;
            if ((i12 & 8) != 0) {
                lVar = t.d();
            }
            aVar.S(sVar, i10, i11, f11, lVar);
        }

        public static /* synthetic */ void X(a aVar, s sVar, int i10, int i11, float f10, l9.l lVar, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            float f11 = (i12 & 4) != 0 ? 0.0f : f10;
            if ((i12 & 8) != 0) {
                lVar = t.d();
            }
            aVar.W(sVar, i10, i11, f11, lVar);
        }

        @Override // f3.e
        public /* synthetic */ float A0(int i10) {
            return f3.d.c(this, i10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public abstract int B();

        @Override // f3.e
        public /* synthetic */ float C0(float f10) {
            return f3.d.b(this, f10);
        }

        public final void J(s sVar, int i10, int i11, float f10) {
            long jD = f3.p.d((((long) i11) & 4294967295L) | (((long) i10) << 32));
            H(sVar);
            sVar.H0(f3.p.k(jD, sVar.f2628t), f10, null);
        }

        public final void L(s sVar, long j10, float f10) {
            H(sVar);
            sVar.H0(f3.p.k(j10, sVar.f2628t), f10, null);
        }

        public final void N(s sVar, int i10, int i11, float f10) {
            long jD = f3.p.d((((long) i10) << 32) | (((long) i11) & 4294967295L));
            if (y() == f3.v.Ltr || B() == 0) {
                H(sVar);
                sVar.H0(f3.p.k(jD, sVar.f2628t), f10, null);
            } else {
                long jD2 = f3.p.d((((long) ((B() - sVar.E0()) - f3.p.g(jD))) << 32) | (((long) f3.p.h(jD)) & 4294967295L));
                H(sVar);
                sVar.H0(f3.p.k(jD2, sVar.f2628t), f10, null);
            }
        }

        public final void Q(s sVar, long j10, float f10) {
            if (y() == f3.v.Ltr || B() == 0) {
                H(sVar);
                sVar.H0(f3.p.k(j10, sVar.f2628t), f10, null);
                return;
            }
            int iB = (B() - sVar.E0()) - f3.p.g(j10);
            long jD = f3.p.d((((long) f3.p.h(j10)) & 4294967295L) | (((long) iB) << 32));
            H(sVar);
            sVar.H0(f3.p.k(jD, sVar.f2628t), f10, null);
        }

        @Override // f3.e
        public /* synthetic */ float R0(float f10) {
            return f3.d.f(this, f10);
        }

        public final void S(s sVar, int i10, int i11, float f10, l9.l lVar) {
            long jD = f3.p.d((((long) i10) << 32) | (((long) i11) & 4294967295L));
            if (y() == f3.v.Ltr || B() == 0) {
                H(sVar);
                sVar.H0(f3.p.k(jD, sVar.f2628t), f10, lVar);
            } else {
                long jD2 = f3.p.d((((long) ((B() - sVar.E0()) - f3.p.g(jD))) << 32) | (((long) f3.p.h(jD)) & 4294967295L));
                H(sVar);
                sVar.H0(f3.p.k(jD2, sVar.f2628t), f10, lVar);
            }
        }

        public final void W(s sVar, int i10, int i11, float f10, l9.l lVar) {
            long jD = f3.p.d((((long) i11) & 4294967295L) | (((long) i10) << 32));
            H(sVar);
            sVar.H0(f3.p.k(jD, sVar.f2628t), f10, lVar);
        }

        public final void Y(s sVar, long j10, float f10, l9.l lVar) {
            H(sVar);
            sVar.H0(f3.p.k(j10, sVar.f2628t), f10, lVar);
        }

        @Override // f3.n
        public /* synthetic */ long Z(float f10) {
            return f3.m.b(this, f10);
        }

        @Override // f3.e
        public /* synthetic */ long a0(long j10) {
            return f3.d.d(this, j10);
        }

        public final void b0(s sVar, long j10, u1.c cVar, float f10) {
            H(sVar);
            sVar.I0(f3.p.k(j10, sVar.f2628t), f10, cVar);
        }

        @Override // f3.e
        public /* synthetic */ int b1(float f10) {
            return f3.d.a(this, f10);
        }

        public final void c0(l9.l lVar) {
            this.f2629p = true;
            lVar.m(this);
            this.f2629p = false;
        }

        @Override // f3.n
        public /* synthetic */ float j0(long j10) {
            return f3.m.a(this, j10);
        }

        @Override // f3.e
        public /* synthetic */ long k1(long j10) {
            return f3.d.g(this, j10);
        }

        @Override // f3.e
        public /* synthetic */ float o1(long j10) {
            return f3.d.e(this, j10);
        }

        public float u(y yVar, float f10) {
            return f10;
        }

        @Override // f3.e
        public /* synthetic */ long v0(float f10) {
            return f3.d.h(this, f10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public abstract f3.v y();
    }

    public s() {
        long j10 = 0;
        this.f2626r = f3.t.c((j10 & 4294967295L) | (j10 << 32));
    }

    private final void G0() {
        this.f2624p = s9.g.l((int) (this.f2626r >> 32), f3.b.n(this.f2627s), f3.b.l(this.f2627s));
        int iL = s9.g.l((int) (this.f2626r & 4294967295L), f3.b.m(this.f2627s), f3.b.k(this.f2627s));
        this.f2625q = iL;
        int i10 = this.f2624p;
        long j10 = this.f2626r;
        this.f2628t = f3.p.d((((long) ((i10 - ((int) (j10 >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iL - ((int) (j10 & 4294967295L))) / 2))));
    }

    public int B0() {
        return (int) (this.f2626r >> 32);
    }

    protected final long D0() {
        return this.f2627s;
    }

    public final int E0() {
        return this.f2624p;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void H0(long j10, float f10, l9.l lVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public void I0(long j10, float f10, u1.c cVar) {
        H0(j10, f10, null);
    }

    protected final void J0(long j10) {
        if (f3.t.e(this.f2626r, j10)) {
            return;
        }
        this.f2626r = j10;
        G0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void M0(long j10) {
        if (f3.b.f(this.f2627s, j10)) {
            return;
        }
        this.f2627s = j10;
        G0();
    }

    public /* synthetic */ Object Y() {
        return h2.g0.a(this);
    }

    protected final long u0() {
        return this.f2628t;
    }

    public final int w0() {
        return this.f2625q;
    }

    public int y0() {
        return (int) (this.f2626r & 4294967295L);
    }

    protected final long z0() {
        return this.f2626r;
    }
}
