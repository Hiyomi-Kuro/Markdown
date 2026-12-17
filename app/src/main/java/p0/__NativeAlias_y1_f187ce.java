package p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_y1_f187ce implements j1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f15761f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f15762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r0 f15765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p0 f15766e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public __NativeAlias_y1_f187ce(boolean z10, int i10, int i11, r0 r0Var, p0 p0Var) {
        this.f15762a = z10;
        this.f15763b = i10;
        this.f15764c = i11;
        this.f15765d = r0Var;
        this.f15766e = p0Var;
    }

    @Override // p0.j1
    public boolean a() {
        return this.f15762a;
    }

    @Override // p0.j1
    public p0 b() {
        return this.f15766e;
    }

    @Override // p0.j1
    public r0 c() {
        return this.f15765d;
    }

    @Override // p0.j1
    public p0 d() {
        return this.f15766e;
    }

    @Override // p0.j1
    public int e() {
        return this.f15764c;
    }

    @Override // p0.j1
    public p0 f() {
        return this.f15766e;
    }

    @Override // p0.j1
    public boolean g(j1 j1Var) {
        if (c() == null || j1Var == null || !(j1Var instanceof __NativeAlias_y1_f187ce)) {
            return true;
        }
        __NativeAlias_y1_f187ce y1Var = (__NativeAlias_y1_f187ce) j1Var;
        return (k() == y1Var.k() && e() == y1Var.e() && a() == y1Var.a() && !this.f15766e.m(y1Var.f15766e)) ? false : true;
    }

    @Override // p0.j1
    public m h() {
        if (k() < e()) {
            return m.NOT_CROSSED;
        }
        return k() > e() ? m.CROSSED : this.f15766e.d();
    }

    @Override // p0.j1
    public void i(l9.l lVar) {
    }

    @Override // p0.j1
    public p0 j() {
        return this.f15766e;
    }

    @Override // p0.j1
    public int k() {
        return this.f15763b;
    }

    @Override // p0.j1
    public int l() {
        return 1;
    }

    public String toString() {
        return "SingleSelectionLayout(isStartHandle=" + a() + ", crossed=" + h() + ", info=\n\t" + this.f15766e + ')';
    }
}
