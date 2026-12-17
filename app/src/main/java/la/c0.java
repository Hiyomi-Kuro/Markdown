package la;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e0 f13961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d0 f13962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f13963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f13964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b0 f13965e;

    public final e0 a() {
        e0 e0Var = this.f13961a;
        if (e0Var != null) {
            return e0Var;
        }
        m9.t.r("kind");
        return null;
    }

    public final d0 b() {
        d0 d0Var = this.f13962b;
        if (d0Var != null) {
            return d0Var;
        }
        m9.t.r("level");
        return null;
    }

    public final b0 c() {
        b0 b0Var = this.f13965e;
        if (b0Var != null) {
            return b0Var;
        }
        m9.t.r("version");
        return null;
    }

    public final void d(Integer num) {
        this.f13963c = num;
    }

    public final void e(e0 e0Var) {
        m9.t.e(e0Var, "<set-?>");
        this.f13961a = e0Var;
    }

    public final void f(d0 d0Var) {
        m9.t.e(d0Var, "<set-?>");
        this.f13962b = d0Var;
    }

    public final void g(String str) {
        this.f13964d = str;
    }

    public final void h(b0 b0Var) {
        m9.t.e(b0Var, "<set-?>");
        this.f13965e = b0Var;
    }

    public String toString() {
        return "KmVersionRequirement(kind=" + a() + ", level=" + b() + ", version=" + c() + ", errorCode=" + this.f13963c + ", message=" + this.f13964d + ')';
    }
}
