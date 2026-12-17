package j2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f12566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f12567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f12568c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12569a;

        static {
            int[] iArr = new int[d0.values().length];
            try {
                iArr[d0.LookaheadMeasurement.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d0.LookaheadPlacement.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d0.Measurement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d0.Placement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12569a = iArr;
        }
    }

    public q(boolean z10) {
        this.f12566a = new o(z10);
        this.f12567b = new o(z10);
        this.f12568c = new o(z10);
    }

    public final void d(n0 n0Var, d0 d0Var) {
        int i10 = a.f12569a[d0Var.ordinal()];
        if (i10 == 1) {
            this.f12566a.a(n0Var);
            this.f12568c.a(n0Var);
            return;
        }
        if (i10 == 2) {
            this.f12567b.a(n0Var);
            this.f12568c.a(n0Var);
            return;
        }
        if (i10 == 3) {
            if (n0Var.j0() != null) {
                this.f12568c.a(n0Var);
                return;
            } else {
                this.f12566a.a(n0Var);
                return;
            }
        }
        if (i10 != 4) {
            throw new y8.t();
        }
        if (n0Var.j0() != null) {
            this.f12568c.a(n0Var);
        } else {
            this.f12567b.a(n0Var);
        }
    }

    public final boolean e(n0 n0Var) {
        return this.f12566a.b(n0Var) || this.f12567b.b(n0Var) || this.f12568c.b(n0Var);
    }

    public final boolean f(n0 n0Var, boolean z10) {
        boolean z11 = n0Var.j0() == null;
        boolean z12 = this.f12566a.b(n0Var) || this.f12567b.b(n0Var);
        if (z10) {
            return !z11 && z12;
        }
        return (z11 && z12) || this.f12568c.b(n0Var);
    }

    public final boolean g() {
        return (this.f12568c.c() || this.f12566a.c()) ? false : true;
    }

    public final boolean h() {
        return this.f12566a.c() && this.f12568c.c() && this.f12567b.c();
    }

    public final boolean i() {
        return !h();
    }

    public final boolean j(n0 n0Var) {
        return this.f12568c.e(n0Var) || this.f12566a.e(n0Var) || this.f12567b.e(n0Var);
    }

    public static final o a(q qVar) {
        return qVar.f12568c;
    }

    public static final o b(q qVar) {
        return qVar.f12566a;
    }

    public static final o c(q qVar) {
        return qVar.f12567b;
    }

}
