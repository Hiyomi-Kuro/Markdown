package p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f15689g = t2.s2.f19270g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f15690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t2.s2 f15695f;

    public p0(long j10, int i10, int i11, int i12, int i13, t2.s2 s2Var) {
        this.f15690a = j10;
        this.f15691b = i10;
        this.f15692c = i11;
        this.f15693d = i12;
        this.f15694e = i13;
        this.f15695f = s2Var;
    }

    private final e3.i b() {
        return i1.a(this.f15695f, this.f15693d);
    }

    private final e3.i j() {
        return i1.a(this.f15695f, this.f15692c);
    }

    public final r0.a a(int i10) {
        return new r0.a(i1.a(this.f15695f, i10), i10, this.f15690a);
    }

    public final String c() {
        return this.f15695f.l().j().h();
    }

    public final m d() {
        int i10 = this.f15692c;
        int i11 = this.f15693d;
        if (i10 < i11) {
            return m.NOT_CROSSED;
        }
        return i10 > i11 ? m.CROSSED : m.COLLAPSED;
    }

    public final int e() {
        return this.f15693d;
    }

    public final int f() {
        return this.f15694e;
    }

    public final int g() {
        return this.f15692c;
    }

    public final long h() {
        return this.f15690a;
    }

    public final int i() {
        return this.f15691b;
    }

    public final t2.s2 k() {
        return this.f15695f;
    }

    public final int l() {
        return c().length();
    }

    public final boolean m(p0 p0Var) {
        return (this.f15690a == p0Var.f15690a && this.f15692c == p0Var.f15692c && this.f15693d == p0Var.f15693d) ? false : true;
    }

    public String toString() {
        return "SelectionInfo(id=" + this.f15690a + ", range=(" + this.f15692c + '-' + j() + ',' + this.f15693d + '-' + b() + "), prevOffset=" + this.f15694e + ')';
    }
}
