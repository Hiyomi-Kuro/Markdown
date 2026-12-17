package d0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f8941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f8942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Long f8944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f8945f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f8946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private y2.w0 f8947b;

        public a(a aVar, y2.w0 w0Var) {
            this.f8946a = aVar;
            this.f8947b = w0Var;
        }

        public final a a() {
            return this.f8946a;
        }

        public final y2.w0 b() {
            return this.f8947b;
        }

        public final void c(a aVar) {
            this.f8946a = aVar;
        }

        public final void d(y2.w0 w0Var) {
            this.f8947b = w0Var;
        }
    }

    public u3(int i10) {
        this.f8940a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    private final void d() {
        a aVarA;
        a aVarA2 = this.f8941b;
        if ((aVarA2 != null ? aVarA2.a() : null) == null) {
            return;
        }
        while (true) {
            if (aVarA2 == null) {
                aVarA = null;
            } else {
                a aVarA3 = aVarA2.a();
                if (aVarA3 != null) {
                    aVarA = aVarA3.a();
                } else {
                    aVarA = null;
                }
            }
            if (aVarA == null) {
                break;
            } else {
                aVarA2 = aVarA2.a();
            }
        }
        if (aVarA2 != null) {
            aVarA2.c(null);
        }
    }

    public static /* synthetic */ void f(u3 u3Var, y2.w0 w0Var, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = w3.a();
        }
        u3Var.e(w0Var, j10);
    }

    public final void a() {
        this.f8945f = true;
    }

    public final void b(y2.w0 w0Var) {
        y2.w0 w0VarB;
        this.f8945f = false;
        a aVar = this.f8941b;
        if (m9.t.a(w0Var, aVar != null ? aVar.b() : null)) {
            return;
        }
        String strL = w0Var.l();
        a aVar2 = this.f8941b;
        if (m9.t.a(strL, (aVar2 == null || (w0VarB = aVar2.b()) == null) ? null : w0VarB.l())) {
            a aVar3 = this.f8941b;
            if (aVar3 != null) {
                aVar3.d(w0Var);
                return;
            }
            return;
        }
        this.f8941b = new a(this.f8941b, w0Var);
        this.f8942c = null;
        int length = this.f8943d + w0Var.l().length();
        this.f8943d = length;
        if (length > this.f8940a) {
            d();
        }
    }

    public final y2.w0 c() {
        a aVar = this.f8942c;
        if (aVar == null) {
            return null;
        }
        this.f8942c = aVar.a();
        this.f8941b = new a(this.f8941b, aVar.b());
        this.f8943d += aVar.b().l().length();
        return aVar.b();
    }

    public final void e(y2.w0 w0Var, long j10) {
        if (!this.f8945f) {
            Long l10 = this.f8944e;
            if (j10 <= (l10 != null ? l10.longValue() : 0L) + ((long) v3.a())) {
                return;
            }
        }
        this.f8944e = Long.valueOf(j10);
        b(w0Var);
    }

    public final y2.w0 g() {
        a aVarA;
        a aVar = this.f8941b;
        if (aVar == null || (aVarA = aVar.a()) == null) {
            return null;
        }
        this.f8941b = aVarA;
        this.f8943d -= aVar.b().l().length();
        this.f8942c = new a(this.f8942c, aVar.b());
        return aVarA.b();
    }

    public /* synthetic */ u3(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? 100000 : i10);
    }
}
