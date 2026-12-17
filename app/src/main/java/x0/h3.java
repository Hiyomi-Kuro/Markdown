package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f22623i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f0 f22624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z4 f22626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g2 f22627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l9.l f22628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f22629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f22630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22631h = true;

    public h3(f0 f0Var, Object obj, boolean z10, z4 z4Var, g2 g2Var, l9.l lVar, boolean z11) {
        this.f22624a = f0Var;
        this.f22625b = z10;
        this.f22626c = z4Var;
        this.f22627d = g2Var;
        this.f22628e = lVar;
        this.f22629f = z11;
        this.f22630g = obj;
    }

    public final boolean a() {
        return this.f22631h;
    }

    public final f0 b() {
        return this.f22624a;
    }

    public final l9.l c() {
        return this.f22628e;
    }

    public final Object d() {
        if (this.f22625b) {
            return null;
        }
        g2 g2Var = this.f22627d;
        if (g2Var != null) {
            return g2Var.getValue();
        }
        Object obj = this.f22630g;
        if (obj != null) {
            return obj;
        }
        y.u("Unexpected form of a provided value");
        throw new y8.k();
    }

    public final z4 e() {
        return this.f22626c;
    }

    public final g2 f() {
        return this.f22627d;
    }

    public final Object g() {
        return this.f22630g;
    }

    public final h3 h() {
        this.f22631h = false;
        return this;
    }

    public final boolean i() {
        return this.f22629f;
    }

    public final boolean j() {
        return (this.f22625b || g() != null) && !this.f22629f;
    }
}
